package ast;

public class PrintPythonNode extends PythonStmtNode {
    public final ExprNode expr;

    public PrintPythonNode(ExprNode expr) {
        this.expr = expr;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitPrintPython(this);
    }
}
