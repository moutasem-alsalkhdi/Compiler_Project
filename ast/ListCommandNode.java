package ast;

public class ListCommandNode extends CommandNode {
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitListCommand(this);
    }
}
