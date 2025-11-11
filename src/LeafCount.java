
public class LeafCount implements PlantVisitor {
    @Override
    public void visit(Flower flower) {
        System.out.println("flower has 50 leaves");
    }
    @Override
    public void visit(Tree tree) {
        System.out.println("tree has 200 leaves");
    }
    @Override
    public void visit(Bush bush) {
        System.out.println("bush has 350 leaves");
    }

}
