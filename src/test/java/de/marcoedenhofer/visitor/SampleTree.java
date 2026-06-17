package de.marcoedenhofer.visitor;

import java.util.List;

public class SampleTree {
    public static Directory create() {
        var readme = new File("readme.md", 100);
        var logo = new File("logo.png", 500);
        var main = new File("main.java", 200);
        var test = new File("test.java", 300);
        var src = new Directory("src", List.of(main, test));
        return new Directory("root", List.of(readme, logo, src));
    }
}
