package ast;

public class BinaryExprNode extends ExprNode {
    public final ExprNode left;
    public final String op;
    public final ExprNode right;

    public BinaryExprNode(ExprNode left, String op, ExprNode right) {
        this.left = left;
        this.op = op;
        this.right = right;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitBinaryExpr(this);
    }
}
