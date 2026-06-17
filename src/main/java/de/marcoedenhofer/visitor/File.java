package de.marcoedenhofer.visitor;

public final class File implements FileSystemEntry {
    private final String name;
    private final long sizeInBytes;

    public File(String name, long sizeInBytes) {
        this.name = name;
        this.sizeInBytes = sizeInBytes;
    }

    public String name() {
        return name;
    }

    public long sizeInBytes() {
        return sizeInBytes;
    }

    @Override
    public <T> T accept(FileSystemVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
