package visitor;

import ast.*;
import antler.ParserFileBaseVisitor;
import antler.ParserFile;

import java.util.*;

public class ASTBuilder extends ParserFileBaseVisitor<ASTNode> {

    /* ================= PROGRAM ================= */

    @Override
    public ASTNode visitProgramNode(ParserFile.ProgramNodeContext ctx) {
        List<ASTNode> statements = new ArrayList<>();

        for (ParserFile.StatementContext s : ctx.statement()) {
            statements.add(visit(s));
        }

        return new ProgramNode(statements);
    }

    /* ================= COMMANDS ================= */

    @Override
    public ASTNode visitAddStatement(ParserFile.AddStatementContext ctx) {

        Map<String, ValueNode> fields = new HashMap<>();

        ParserFile.FieldListContext fl = ctx.fieldList();

        for (ParserFile.FieldContext f : fl.getRuleContexts(ParserFile.FieldContext.class)) {
            ParserFile.Field1Context field = (ParserFile.Field1Context) f;

            String key = field.ID().getText();
            ValueNode value = (ValueNode) visit(field.value());

            fields.put(key, value);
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
}