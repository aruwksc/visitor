public class GrowthResearch implements PlantVisitor {
    @Override
    public void visit(Flower flower) {
        System.out.println("flower grows slowly");
    }
    @Override
    public void visit(Tree tree) {
        System.out.println("tree grows quickly but needs more water");
    }
    @Override
    public void visit(Bush bush) {
        System.out.println("bush grows normally");
    }
}
