package ast;

import java.util.List;

public class IfPythonNode extends PythonStmtNode {
    public final ExprNode condition;
    public final List<PythonStmtNode> body;

    public IfPythonNode(ExprNode condition, List<PythonStmtNode> body) {
        this.condition = condition;
        this.body = body;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitIfPython(this);
    }
}
