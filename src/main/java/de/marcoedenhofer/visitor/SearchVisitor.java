package de.marcoedenhofer.visitor;

import java.util.List;

public class SearchVisitor implements FileSystemVisitor<List<File>> {
    private final String query;

    public SearchVisitor(String query) {
        this.query = query;
    }

    @Override
    public List<File> visit(File file) {
        if (file.name().contains(query)) {
            return List.of(file);
        }
        return List.of();
    }

    @Override
    public List<File> visit(Directory directory) {
        return directory.children().stream()
                .flatMap(child -> child.accept(this).stream())
                .toList();
    }
}
