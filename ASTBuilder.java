package visitor;

import ast.*;
import antler.ParserFile;
import antler.ParserFileBaseVisitor;

import java.util.*;

public class ASTBuilder extends ParserFileBaseVisitor<ASTNode> {

    /* ================= PROGRAM ================= */

    @Override
    public ASTNode visitProgramNode(ParserFile.ProgramNodeContext ctx) {
        List<ASTNode> statements = new ArrayList<>();

        for (ParserFile.StatementContext s : ctx.statement()) {
            ASTNode stmt = visit(s);
            if (stmt != null) {
                statements.add(stmt);
            }
        }

        return new ProgramNode(statements);
    }

    /* ================= STATEMENTS ================= */

    @Override
    public ASTNode visitCommandStatement(ParserFile.CommandStatementContext ctx) {
        return visit(ctx.commandStmt());
    }

    @Override
    public ASTNode visitPythonStatement(ParserFile.PythonStatementContext ctx) {
        return visit(ctx.pythonStmt());
    }

    /* ================= COMMANDS ================= */

    @Override
    public ASTNode visitAddCommand(ParserFile.AddCommandContext ctx) {
        return visit(ctx.addStmt());
    }

    @Override
    public ASTNode visitDeleteCommand(ParserFile.DeleteCommandContext ctx) {
        return visit(ctx.deleteStmt());
    }

    @Override
    public ASTNode visitListCommand(ParserFile.ListCommandContext ctx) {
        return visit(ctx.listStmt());
    }

    @Override
    public ASTNode visitShowCommand(ParserFile.ShowCommandContext ctx) {
        return visit(ctx.showStmt());
    }

    @Override
    public ASTNode visitAddStatement(ParserFile.AddStatementContext ctx) {

        Map<String, ValueNode> fields = new LinkedHashMap<>();

        // نمر على جميع children
        for (int i = 0; i < ctx.getChildCount(); i++) {

            if (ctx.getChild(i) instanceof ParserFile.ValueContext) {

                String key = ctx.getChild(i - 2).getText(); // الاسم
                ValueNode value = (ValueNode) visit(ctx.getChild(i));

                fields.put(key, value);
            }
        }

        return new AddCommandNode(fields);
    }


    @Override
    public ASTNode visitDeleteStatement(ParserFile.DeleteStatementContext ctx) {
        return new DeleteCommandNode(ctx.ID().getText());
    }

    @Override
    public ASTNode visitListStatement(ParserFile.ListStatementContext ctx) {
        return new ListCommandNode();
    }

    @Override
    public ASTNode visitShowStatement(ParserFile.ShowStatementContext ctx) {
        return new ShowCommandNode(ctx.ID().getText());
    }

    /* ================= PYTHON ================= */

    @Override
    public ASTNode visitIfPythonStmt(ParserFile.IfPythonStmtContext ctx) {

        ExprNode condition = (ExprNode) visit(ctx.expr());
        List<PythonStmtNode> body = new ArrayList<>();

        for (ParserFile.PythonStmtContext p : ctx.pythonStmt()) {
            body.add((PythonStmtNode) visit(p));
        }

        return new IfPythonNode(condition, body);
    }

    @Override
    public ASTNode visitPrintPythonStmt(ParserFile.PrintPythonStmtContext ctx) {
        return new PrintPythonNode((ExprNode) visit(ctx.expr()));
    }

    @Override
    public ASTNode visitAssignPythonStmt(ParserFile.AssignPythonStmtContext ctx) {

        String varName = ctx.getChild(0).getText();
        ExprNode expr = (ExprNode) visit(ctx.getChild(2));

        return new AssignPythonNode(varName, expr);
    }


    /* ================= EXPRESSIONS ================= */

    @Override
    public ASTNode visitBinaryExpr(ParserFile.BinaryExprContext ctx) {
        return new BinaryExprNode(
                (ExprNode) visit(ctx.expr(0)),
                ctx.op.getText(),
                (ExprNode) visit(ctx.expr(1))
        );
    }

    @Override
    public ASTNode visitNumberExpr(ParserFile.NumberExprContext ctx) {
        return new NumberNode(ctx.NUMBER().getText());
    }

    @Override
    public ASTNode visitStringExpr(ParserFile.StringExprContext ctx) {
        return new StringNode(ctx.STRING().getText());
    }

    @Override
    public ASTNode visitIdExpr(ParserFile.IdExprContext ctx) {
        return new IdNode(ctx.ID().getText());
    }

    /* ================= VALUES ================= */

    @Override
    public ASTNode visitStringValue(ParserFile.StringValueContext ctx) {
        return new StringValueNode(ctx.STRING().getText());
    }

    @Override
    public ASTNode visitNumberValue(ParserFile.NumberValueContext ctx) {
        return new NumberValueNode(ctx.NUMBER().getText());
    }

    @Override
    public ASTNode visitIdValue(ParserFile.IdValueContext ctx) {
        return new IdValueNode(ctx.ID().getText());
    }
}
