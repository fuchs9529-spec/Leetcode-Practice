import java.util.ArrayList;
import java.util.List;

public class ifif {
    public List<String> ifIf(int n) {
        List<List<IfNode>> forests = generateForests(n);
        List<String> result = new ArrayList<>();
        for (List<IfNode> forest : forests) {
            StringBuilder sb = new StringBuilder();
            printForest(forest, 0, sb);
            result.add(sb.toString());
        }
        return result;
    }

    private List<List<IfNode>> generateForests(int n) {
        List<List<IfNode>> result = new ArrayList<>();
        if (n == 0) {
            result.add(new ArrayList<>());
            return result;
        }
        for (int k = 0; k <= n - 1; k++) {
            List<List<IfNode>> childOptions = generateForests(k);
            List<List<IfNode>> restOptions = generateForests(n - 1 - k);
            for (List<IfNode> children : childOptions) {
                for (List<IfNode> rest : restOptions) {
                    IfNode root = new IfNode();
                    root.children = children;
                    List<IfNode> forest = new ArrayList<>();
                    forest.add(root);
                    forest.addAll(rest);
                    result.add(forest);
                }
            }
        }
        return result;
    }

    private void printForest(List<IfNode> forest, int level, StringBuilder sb) {
        for (IfNode node : forest) {
            appendIndent(sb, level);
            sb.append("if {\n");
            printForest(node.children, level + 1, sb);
            appendIndent(sb, level);
            sb.append("}\n");
        }
    }

    private void appendIndent(StringBuilder sb, int level) {
        for (int i = 0; i < level; i++) {
            sb.append("  ");
        }
    }
}
