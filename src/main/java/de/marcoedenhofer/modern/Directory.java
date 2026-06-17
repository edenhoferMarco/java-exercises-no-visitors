package de.marcoedenhofer.modern;

import java.util.List;

public record Directory(String name, List<FileSystemEntry> children) implements FileSystemEntry {
    public Directory {
        children = List.copyOf(children);
    }
}
