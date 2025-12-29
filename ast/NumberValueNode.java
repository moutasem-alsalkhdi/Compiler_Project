package ast;

public class NumberValueNode extends ValueNode {
    public final String value;

    public NumberValueNode(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitNumberValue(this);
    }
}
