package ast;

public class ShowCommandNode extends CommandNode {
    public final String id;

    public ShowCommandNode(String id) {
        this.id = id;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitShowCommand(this);
    }
}
