import java.util.ArrayList;
import java.util.Iterator;
import javax.swing.tree.DefaultMutableTreeNode;

public class Menu extends MenuComponent {
    ArrayList<MenuComponent> menuComponents = new ArrayList<>();
    String name;
    String description;

    public Menu(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public void add(MenuComponent menuComponent) { menuComponents.add(menuComponent); }
    public void remove(MenuComponent menuComponent) { menuComponents.remove(menuComponent); }
    public MenuComponent getChild(int i) { return menuComponents.get(i); }
    public String getName() { return name; }
    public String getDescription() { return description; }

    @Override
    public void print(StringBuilder sb) {
        sb.append("\n=== ").append(getName()).append(" ===\n");
        sb.append("    ").append(getDescription()).append("\n");
        sb.append("--------------------------------------------------\n");

        Iterator<MenuComponent> iterator = menuComponents.iterator();
        while (iterator.hasNext()) {
            MenuComponent menuComponent = iterator.next();
            menuComponent.print(sb);
        }
    }

    @Override
    public DefaultMutableTreeNode toTreeNode() {
        DefaultMutableTreeNode rootNode = new DefaultMutableTreeNode(getName() + " (" + getDescription() + ")");
        for (MenuComponent component : menuComponents) {
            rootNode.add(component.toTreeNode());
        }
        return rootNode;
    }
}