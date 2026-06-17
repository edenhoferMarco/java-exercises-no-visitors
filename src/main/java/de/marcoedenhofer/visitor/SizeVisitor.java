package de.marcoedenhofer.visitor;

public class SizeVisitor implements FileSystemVisitor<Long> {
    @Override
    public Long visit(File file) {
        return file.sizeInBytes();
    }

    @Override
    public Long visit(Directory directory) {
        return directory.children().stream()
                .mapToLong(child -> child.accept(this))
                .sum();
    }
}
