package printer;

import ast.*;

import java.util.List;
import java.util.Map;

public class ASTPrinter implements ASTVisitor<Void> {

    private int indent = 0;

    private void printIndent() {
        for (int i = 0; i < indent; i++) System.out.print("  ");
    }

    private void println(String s) {
        printIndent();
        System.out.println(s);
    }

    private void withIndent(Runnable r) {
        indent++;
        r.run();
        indent--;
    }

    /* ================= PROGRAM ================= */
    @Override
    public Void visitProgram(ProgramNode node) {
        println("Program");
        withIndent(() -> node.statements.forEach(s -> s.accept(this)));
        return null;
    }

    /* ================= COMMANDS ================= */
    @Override
    public Void visitAddCommand(AddCommandNode node) {
        println("AddCommand");
        withIndent(() -> {
            for (Map.Entry<String, ValueNode> entry : node.fields.entrySet()) {
                println(entry.getKey() + " :");
                withIndent(() -> entry.getValue().accept(this));
            }
        });
        return null;
    }

    @Override
    public Void visitDeleteCommand(DeleteCommandNode node) {
        println("DeleteCommand id=" + node.id);
        return null;
    }

    @Override
    public Void visitListCommand(ListCommandNode node) {
        println("ListCommand");
        return null;
    }

    @Override
    public Void visitShowCommand(ShowCommandNode node) {
        println("ShowCommand id=" + node.id);
        return null;
    }

    /* ================= PYTHON ================= */
    @Override
    public Void visitIfPython(IfPythonNode node) {
        println("IfPython");
        withIndent(() -> {
            println("Condition:");
            withIndent(() -> node.condition.accept(this));
            println("Body:");
            withIndent(() -> node.body.forEach(s -> s.accept(this)));
        });
        return null;
    }

    @Override
    public Void visitPrintPython(PrintPythonNode node) {
        println("PrintPython");
        withIndent(() -> node.expr.accept(this));
        return null;
    }

    @Override
    public Void visitAssignPython(AssignPythonNode node) {
        println("AssignPython " + node.name);
        withIndent(() -> node.value.accept(this));
        return null;
    }

    /* ================= EXPRESSIONS ================= */
    @Override
    public Void visitBinaryExpr(BinaryExprNode node) {
        println("BinaryExpr op=" + node.op);
        withIndent(() -> {
            println("Left:");
            withIndent(() -> node.left.accept(this));
            println("Right:");
            withIndent(() -> node.right.accept(this));
        });
        return null;
    }

    @Override
    public Void visitNumber(NumberNode node) {
        println("Number " + node.value);
        return null;
    }

    @Override
    public Void visitString(StringNode node) {
        println("String " + node.value);
        return null;
    }

    @Override
    public Void visitId(IdNode node) {
        println("Id " + node.name);
        return null;
    }

    /* ================= VALUES ================= */
    @Override
    public Void visitStringValue(StringValueNode node) {
        println("StringValue " + node.value);
        return null;
    }

    @Override
    public Void visitNumberValue(NumberValueNode node) {
        println("NumberValue " + node.value);
        return null;
    }

    @Override
    public Void visitIdValue(IdValueNode node) {
        println("IdValue " + node.name);
        return null;
    }
}