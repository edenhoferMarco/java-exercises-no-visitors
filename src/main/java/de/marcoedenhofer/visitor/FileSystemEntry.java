package de.marcoedenhofer.visitor;

public interface FileSystemEntry {
    <T> T accept(FileSystemVisitor<T> visitor);
}
