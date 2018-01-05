public class PatternTest extends PrototypeExample {
    public static void main(String[] args) throws Exception {
        Document template = new Document(); template.append("Intro");
        Document first = template.copy(); first.append("Costs");
        assert template.render().equals("Intro");
        assert first.render().equals("Intro, Costs");
        System.out.println("Tests passed");
    }
}
