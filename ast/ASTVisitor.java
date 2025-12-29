package ast;

public interface ASTVisitor<T> {
    T visitProgram(ProgramNode node);

    T visitAddCommand(AddCommandNode node);
    T visitDeleteCommand(DeleteCommandNode node);
    T visitListCommand(ListCommandNode node);
    T visitShowCommand(ShowCommandNode node);

    T visitIfPython(IfPythonNode node);
    T visitPrintPython(PrintPythonNode node);
    T visitAssignPython(AssignPythonNode node);

    T visitBinaryExpr(BinaryExprNode node);
    T visitNumber(NumberNode node);
    T visitString(StringNode node);
    T visitId(IdNode node);

    T visitStringValue(StringValueNode node);
    T visitNumberValue(NumberValueNode node);
    T visitIdValue(IdValueNode node);
}
