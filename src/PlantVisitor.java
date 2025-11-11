public interface PlantVisitor {
    void visit(Flower flower);
    void visit(Tree tree);
    void visit(Bush bush);
}
