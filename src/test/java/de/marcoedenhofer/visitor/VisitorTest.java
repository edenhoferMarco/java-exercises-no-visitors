package de.marcoedenhofer.visitor;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class VisitorTest {

    @Test
    void calculateTotalSize() {
        var tree = SampleTree.create();
        var size = tree.accept(new SizeVisitor());
        assertThat(size).isEqualTo(1100);
    }

    @Test
    void countEntries() {
        var tree = SampleTree.create();
        var count = tree.accept(new CountVisitor());
        assertThat(count).isEqualTo(6);
    }

    @Test
    void printTree() {
        var tree = SampleTree.create();
        var printed = tree.accept(new PrintVisitor());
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
        var results = tree.accept(new SearchVisitor("main"));
        assertThat(results)
                .hasSize(1)
                .allMatch(f -> f.name().equals("main.java"));
    }

    @Test
    void searchByExtension() {
        var tree = SampleTree.create();
        var results = tree.accept(new SearchVisitor(".java"));
        assertThat(results)
                .hasSize(2)
                .extracting(File::name)
                .containsExactlyInAnyOrder("main.java", "test.java");
    }

    @Test
    void searchNoMatch() {
        var tree = SampleTree.create();
        var results = tree.accept(new SearchVisitor("nonexistent"));
        assertThat(results).isEmpty();
    }

    @Test
    void emptyDirectory() {
        var empty = new Directory("empty", List.of());
        assertThat(empty.accept(new SizeVisitor())).isZero();
        assertThat(empty.accept(new CountVisitor())).isEqualTo(1);
        assertThat(empty.accept(new PrintVisitor())).isEqualTo("- empty/");
    }

    @Test
    void searchWithEmptyQuery() {
        var tree = SampleTree.create();
        var results = tree.accept(new SearchVisitor(""));
        assertThat(results).hasSize(4);
    }
}
