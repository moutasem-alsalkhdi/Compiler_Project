package ast;

import java.util.Map;

public class AddCommandNode extends CommandNode {
    public final Map<String, ValueNode> fields;

    public AddCommandNode(Map<String, ValueNode> fields) {
        this.fields = fields;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitAddCommand(this);
    }
}
