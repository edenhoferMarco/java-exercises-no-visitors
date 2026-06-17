package de.marcoedenhofer.modern;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Disabled("TODO: implement the modern solution")
class ModernTest {

    @Test
    void calculateTotalSize() {
        var tree = SampleTree.create();
        var size = FileSystemOperations.calculateSize(tree);
        assertThat(size).isEqualTo(1100);
    }

    @Test
    void countEntries() {
        var tree = SampleTree.create();
        var count = FileSystemOperations.countEntries(tree);
        assertThat(count).isEqualTo(6);
    }

    @Test
    void printTree() {
        var tree = SampleTree.create();
        var printed = FileSystemOperations.printTree(tree);
        assertThat(printed).isEqualTo("""
                - root/
                  - readme.md
                  - logo.png
                  - src/
                    - main.java
                    - test.java""");
    }

    @Test
    void searchByName() {
        var tree = SampleTree.create();
        var results = FileSystemOperations.findByName(tree, "main");
        assertThat(results)
                .hasSize(1)
                .allMatch(f -> f.name().equals("main.java"));
    }

    @Test
    void searchByExtension() {
        var tree = SampleTree.create();
        var results = FileSystemOperations.findByName(tree, ".java");
        assertThat(results)
                .hasSize(2)
                .extracting(File::name)
                .containsExactlyInAnyOrder("main.java", "test.java");
    }

    @Test
    void searchNoMatch() {
        var tree = SampleTree.create();
        var results = FileSystemOperations.findByName(tree, "nonexistent");
        assertThat(results).isEmpty();
    }

    @Test
    void emptyDirectory() {
        var empty = new Directory("empty", List.of());
        assertThat(FileSystemOperations.calculateSize(empty)).isZero();
        assertThat(FileSystemOperations.countEntries(empty)).isEqualTo(1);
        assertThat(FileSystemOperations.printTree(empty)).isEqualTo("- empty/");
    }

    @Test
    void searchWithEmptyQuery() {
        var tree = SampleTree.create();
        var results = FileSystemOperations.findByName(tree, "");
        assertThat(results).hasSize(4);
    }
}
