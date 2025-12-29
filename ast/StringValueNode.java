package ast;

public class StringValueNode extends ValueNode {
    public final String value;

    public StringValueNode(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitStringValue(this);
    }
}
