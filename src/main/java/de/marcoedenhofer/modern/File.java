package de.marcoedenhofer.modern;

public record File(String name, long sizeInBytes) implements FileSystemEntry {
}
