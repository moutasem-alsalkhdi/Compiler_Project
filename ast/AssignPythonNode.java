package ast;

public class AssignPythonNode extends PythonStmtNode {
    public final String name;
    public final ExprNode value;

    public AssignPythonNode(String name, ExprNode value) {
        this.name = name;
        this.value = value;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitAssignPython(this);
    }
}
