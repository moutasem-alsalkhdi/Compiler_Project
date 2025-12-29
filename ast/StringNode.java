package ast;

public class StringNode extends ExprNode {
    public final String value;

    public StringNode(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitString(this);
    }
}
