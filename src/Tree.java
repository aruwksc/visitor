public class Tree implements Plant{
    @Override
    public void accept(PlantVisitor visitor) {
        visitor.visit(this);
    }
}
