import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreePath;
import java.awt.*;
import java.util.Enumeration;

public class RestoGUI extends JFrame {
    private JTree menuTree; 
    private MenuComponent allMenus; 

    public RestoGUI(MenuComponent allMenus) {
        this.allMenus = allMenus;
        initUI();
    }

    private void initUI() {
        setTitle("Menu Khas Indonesia (Composite Pattern)");
        setSize(600, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(255, 165, 0));
        JLabel titleLabel = new JLabel("Warung Nusantara", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);

        DefaultMutableTreeNode root = allMenus.toTreeNode(); 
        menuTree = new JTree(root);
        menuTree.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        menuTree.setRowHeight(28); 

        menuTree.setShowsRootHandles(true); 
        menuTree.setToggleClickCount(1); 

        expandAllNodes(menuTree, true);

        JScrollPane scrollPane = new JScrollPane(menuTree);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);

        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(240, 240, 240));
        
        JButton expandAllButton = new JButton("Expand Semua");
        JButton collapseAllButton = new JButton("Collapse Semua");


        expandAllButton.setBackground(new Color(46, 204, 113));
        expandAllButton.setForeground(Color.WHITE);
        collapseAllButton.setBackground(new Color(231, 76, 60));
        collapseAllButton.setForeground(Color.WHITE);

        expandAllButton.addActionListener(e -> expandAllNodes(menuTree, true));
        collapseAllButton.addActionListener(e -> expandAllNodes(menuTree, false));
        
        footerPanel.add(expandAllButton);
        footerPanel.add(collapseAllButton);
        add(footerPanel, BorderLayout.SOUTH);
    }

    private void expandAllNodes(JTree tree, boolean expand) {
        DefaultMutableTreeNode root = (DefaultMutableTreeNode) tree.getModel().getRoot();
        expandAll(tree, new TreePath(root), expand);
    }

    private void expandAll(JTree tree, TreePath parent, boolean expand) {
        DefaultMutableTreeNode node = (DefaultMutableTreeNode) parent.getLastPathComponent();
        
        if (node.getChildCount() >= 0) {
            for (Enumeration<?> e = node.children(); e.hasMoreElements(); ) {
                DefaultMutableTreeNode n = (DefaultMutableTreeNode) e.nextElement();
                TreePath path = parent.pathByAddingChild(n);
                expandAll(tree, path, expand);
            }
        }

        if (parent.getPathCount() > 1 || expand) { 
            if (expand) {
                tree.expandPath(parent);
            } else {
                tree.collapsePath(parent);
            }
        }
    }
}