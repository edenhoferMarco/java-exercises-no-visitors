package de.marcoedenhofer.visitor;

import java.util.stream.Collectors;

public class PrintVisitor implements FileSystemVisitor<String> {
    private final int depth;

    public PrintVisitor() {
        this(0);
    }

    private PrintVisitor(int depth) {
        this.depth = depth;
    }

    @Override
    public String visit(File file) {
        return "  ".repeat(depth) + "- " + file.name();
    }

    @Override
    public String visit(Directory directory) {
        var indent = "  ".repeat(depth);
        var sb = new StringBuilder();
        sb.append(indent).append("- ").append(directory.name()).append("/");
        var childrenOutput = directory.children().stream()
                .map(child -> child.accept(new PrintVisitor(depth + 1)))
                .collect(Collectors.joining("\n"));
        if (!childrenOutput.isEmpty()) {
            sb.append("\n").append(childrenOutput);
        }
        return sb.toString();
    }
}
