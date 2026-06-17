package de.marcoedenhofer.visitor;

public interface FileSystemVisitor<T> {
    T visit(File file);
    T visit(Directory directory);
}
