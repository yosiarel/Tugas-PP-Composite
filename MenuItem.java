import javax.swing.tree.DefaultMutableTreeNode;

public class MenuItem extends MenuComponent {
    String name;
    String description;
    boolean vegetarian;
    double price;

    public MenuItem(String name, String description, boolean vegetarian, double price) {
        this.name = name;
        this.description = description;
        this.vegetarian = vegetarian;
        this.price = price;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public boolean isVegetarian() { return vegetarian; }

    @Override
    public void print(StringBuilder sb) {
        sb.append("  ").append(getName());
        if (isVegetarian()) { sb.append(" (Vegan)"); }
        sb.append(", Rp").append(String.format("%,.0f", getPrice())).append("\n");
        sb.append("     -- ").append(getDescription()).append("\n");
    }

    @Override
    public DefaultMutableTreeNode toTreeNode() {
        String nodeText = getName();
        if (isVegetarian()) {
            nodeText += " (Vegan)";
        }
        nodeText += " - Rp" + String.format("%,.0f", getPrice());
        nodeText += " (" + getDescription() + ")";
        
        return new DefaultMutableTreeNode(nodeText);
    }
}