import java.nio.charset.MalformedInputException;
import javax.lang.model.SourceVersion;

void main(String... args) throws IOException {
    if (args.length != 4) fail("""
            Usage: java Setup.java <mod id> <package> <name> <author>
            For example: java Setup.java coolmod dev.me.coolmod "Cool Mod" "Me\"""");
    String id = args[0], packageName = args[1], name = args[2], author = args[3];
    String type = name.replaceAll("[^A-Za-z0-9]", "");
    if (!id.matches("[a-z][a-z0-9_]{1,63}"))
        fail("The mod id takes 2 to 64 lower-case letters, digits and underscores, and starts with a letter.");
    if (!packageName.matches("[a-z][a-z0-9_]*(\\.[a-z][a-z0-9_]*)+") || !SourceVersion.isName(packageName))
        fail(packageName + " isn't a package name such as dev.me.coolmod.");
    if (!SourceVersion.isName(type)) fail("The name needs to start with a letter from A to Z.");
    if ((name + author).matches(".*[$\"\\\\\\p{Cntrl}].*"))
        fail("The name and author can't hold quotes, backslashes or dollar signs.");

    Map<String, String> replacements = Map.of(
            "com.example.examplemod", packageName,
            "com\\.example\\.examplemod", packageName.replace(".", "\\."),
            "com/example/examplemod", packageName.replace('.', '/'),
            "Example Mod", name,
            "ExampleMod", type,
            "examplemod", id,
            "Example Author", author,
            "Neil-001", author);
    Pattern placeholder = Pattern.compile(replacements.keySet().stream()
            .sorted(Comparator.comparingInt(String::length).reversed())
            .map(Pattern::quote)
            .collect(Collectors.joining("|")));
    UnaryOperator<String> fill =
            text -> placeholder.matcher(text).replaceAll(m -> Matcher.quoteReplacement(replacements.get(m.group())));

    Map<Path, String> texts = new HashMap<>();
    try (Stream<Path> found = Files.walk(Path.of(""))) {
        for (Path file : found.filter(Files::isRegularFile)
                .filter(file -> !file.toString().matches("(.*[/\\\\])?(\\.git|\\.gradle|bin|build|out|run|wrapper)[/\\\\].*"))
                .toList()) {
            try {
                texts.put(file, Files.readString(file));
            } catch (MalformedInputException _) {
                IO.println("Left " + file + " alone, because it isn't text.");
            }
        }
    }
    texts.remove(Path.of("Setup.java"));
    texts.put(Path.of("README.md"), "# Example Mod\n");
    texts.computeIfPresent(Path.of(".github/workflows/build.yml"), (_, text) ->
            text.replaceFirst("(?s)\n      - name: Set up a mod from the template.*?\n(?=\n)", ""));

    for (Path file : texts.keySet()) {
        Files.writeString(file, fill.apply(texts.get(file)));
        Path target = Path.of(fill.apply(file.toString().replace('\\', '/')));
        if (target.equals(file)) continue;
        Files.createDirectories(target.getParent());
        Files.move(file, target);
        for (Path folder = file.getParent(); isEmpty(folder); folder = folder.getParent()) Files.delete(folder);
    }
    Files.delete(Path.of("Setup.java"));
    IO.println("Set up " + name + ". Run ./gradlew spotlessApply build next.");
}

boolean isEmpty(Path folder) throws IOException {
    try (Stream<Path> inside = Files.list(folder)) {
        return inside.findAny().isEmpty();
    }
}

void fail(String message) {
    IO.println(message);
    System.exit(1);
}
