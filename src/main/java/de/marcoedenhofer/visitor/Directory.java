package de.marcoedenhofer.visitor;

import java.util.List;

public final class Directory implements FileSystemEntry {
    private final String name;
    private final List<FileSystemEntry> children;

    public Directory(String name, List<FileSystemEntry> children) {
        this.name = name;
        this.children = List.copyOf(children);
    }

    public String name() {
        return name;
    }

    public List<FileSystemEntry> children() {
        return children;
    }

    @Override
    public <T> T accept(FileSystemVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
