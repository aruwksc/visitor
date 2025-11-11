
public class HealthAssessment implements PlantVisitor {
    @Override
    public void visit(Flower flower) {
        System.out.println("health assessment of the flower:everything is good");
    }
    @Override
    public void visit(Tree tree) {
        System.out.println("health assessment of the tree:needs water");
    }
    @Override
    public void visit(Bush bush) {
        System.out.println("health assessment of the bush:exellent");
    }
}
