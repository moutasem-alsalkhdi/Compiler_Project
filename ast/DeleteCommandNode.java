package ast;

public class DeleteCommandNode extends CommandNode {
    public final String id;

    public DeleteCommandNode(String id) {
        this.id = id;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitDeleteCommand(this);
    }
}
