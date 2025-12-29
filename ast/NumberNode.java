package ast;

public class NumberNode extends ExprNode {
    public final String value;

    public NumberNode(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitNumber(this);
    }
}
