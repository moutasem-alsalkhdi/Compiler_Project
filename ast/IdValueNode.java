package ast;

public class IdValueNode extends ValueNode {
    public final String name;

    public IdValueNode(String name) {
        this.name = name;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitIdValue(this);
    }
}
