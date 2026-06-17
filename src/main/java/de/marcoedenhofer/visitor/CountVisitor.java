package de.marcoedenhofer.visitor;

public class CountVisitor implements FileSystemVisitor<Integer> {
    @Override
    public Integer visit(File file) {
        return 1;
    }

    @Override
    public Integer visit(Directory directory) {
        return 1 + directory.children().stream()
                .mapToInt(child -> child.accept(this))
                .sum();
    }
}
