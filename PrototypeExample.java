import java.util.*;

public class PrototypeExample {
    static class Document {
        private final List<String> sections;
        Document() { sections = new ArrayList<>(); }
        private Document(Document original) { sections = new ArrayList<>(original.sections); }
        Document copy() { return new Document(this); }
        void append(String section) { sections.add(section); }
        String render() { return String.join(", ", sections); }
    }

    public static void main(String[] args) throws Exception {
        Document template = new Document();
        template.append("Introduction");
        Document proposal = template.copy();
        proposal.append("Budget");
        System.out.println(proposal.render());
    }
}
