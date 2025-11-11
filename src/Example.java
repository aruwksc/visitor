public class Example {
    public static void main(String[] args) {
        Plant flower = new Flower();
        Plant tree =  new Tree();
        Plant bush = new Bush();
        PlantVisitor healthVisitor = new HealthAssessment();
        PlantVisitor leafVisitor = new LeafCount();
        PlantVisitor growVisitor = new GrowthResearch();
        System.out.println("health assessment:");
        flower.accept(healthVisitor);
        tree.accept(healthVisitor);
        tree.accept(healthVisitor);
        System.out.println("leaf count:");
        flower.accept(leafVisitor);
        tree.accept(leafVisitor);
        tree.accept(leafVisitor);
        System.out.println("growth research:");
        flower.accept(growVisitor);
        tree.accept(growVisitor);
        bush.accept(growVisitor);
    }
}
