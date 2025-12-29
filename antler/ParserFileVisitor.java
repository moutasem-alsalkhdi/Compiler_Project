// Generated from C:/Users/user/IdeaProjects/Compiler_Project/src/antler/ParserFile.g4 by ANTLR 4.13.2
package antler;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link ParserFile}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface ParserFileVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by the {@code programNode}
	 * labeled alternative in {@link ParserFile#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgramNode(ParserFile.ProgramNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code commandStatement}
	 * labeled alternative in {@link ParserFile#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCommandStatement(ParserFile.CommandStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code pythonStatement}
	 * labeled alternative in {@link ParserFile#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPythonStatement(ParserFile.PythonStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code jinjaStatement}
	 * labeled alternative in {@link ParserFile#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJinjaStatement(ParserFile.JinjaStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code htmlStatement}
	 * labeled alternative in {@link ParserFile#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlStatement(ParserFile.HtmlStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code addCommand}
	 * labeled alternative in {@link ParserFile#commandStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddCommand(ParserFile.AddCommandContext ctx);
	/**
	 * Visit a parse tree produced by the {@code deleteCommand}
	 * labeled alternative in {@link ParserFile#commandStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeleteCommand(ParserFile.DeleteCommandContext ctx);
	/**
	 * Visit a parse tree produced by the {@code listCommand}
	 * labeled alternative in {@link ParserFile#commandStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListCommand(ParserFile.ListCommandContext ctx);
	/**
	 * Visit a parse tree produced by the {@code showCommand}
	 * labeled alternative in {@link ParserFile#commandStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShowCommand(ParserFile.ShowCommandContext ctx);
	/**
	 * Visit a parse tree produced by the {@code addStatement}
	 * labeled alternative in {@link ParserFile#addStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddStatement(ParserFile.AddStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code deleteStatement}
	 * labeled alternative in {@link ParserFile#deleteStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeleteStatement(ParserFile.DeleteStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code listStatement}
	 * labeled alternative in {@link ParserFile#listStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListStatement(ParserFile.ListStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code showStatement}
	 * labeled alternative in {@link ParserFile#showStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShowStatement(ParserFile.ShowStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code fieldList1}
	 * labeled alternative in {@link ParserFile#fieldList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFieldList1(ParserFile.FieldList1Context ctx);
	/**
	 * Visit a parse tree produced by the {@code field1}
	 * labeled alternative in {@link ParserFile#field}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitField1(ParserFile.Field1Context ctx);
	/**
	 * Visit a parse tree produced by the {@code stringValue}
	 * labeled alternative in {@link ParserFile#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringValue(ParserFile.StringValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code numberValue}
	 * labeled alternative in {@link ParserFile#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumberValue(ParserFile.NumberValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code idValue}
	 * labeled alternative in {@link ParserFile#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdValue(ParserFile.IdValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ifPythonStmt}
	 * labeled alternative in {@link ParserFile#pythonStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfPythonStmt(ParserFile.IfPythonStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code printPythonStmt}
	 * labeled alternative in {@link ParserFile#pythonStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrintPythonStmt(ParserFile.PrintPythonStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code assignPythonStmt}
	 * labeled alternative in {@link ParserFile#pythonStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignPythonStmt(ParserFile.AssignPythonStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code assignment1}
	 * labeled alternative in {@link ParserFile#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment1(ParserFile.Assignment1Context ctx);
	/**
	 * Visit a parse tree produced by the {@code stringExpr}
	 * labeled alternative in {@link ParserFile#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringExpr(ParserFile.StringExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code numberExpr}
	 * labeled alternative in {@link ParserFile#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumberExpr(ParserFile.NumberExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code binaryExpr}
	 * labeled alternative in {@link ParserFile#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBinaryExpr(ParserFile.BinaryExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code idExpr}
	 * labeled alternative in {@link ParserFile#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdExpr(ParserFile.IdExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code jinjaExprStmt}
	 * labeled alternative in {@link ParserFile#jinjaStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJinjaExprStmt(ParserFile.JinjaExprStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code jinjaCtrlStmt}
	 * labeled alternative in {@link ParserFile#jinjaStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJinjaCtrlStmt(ParserFile.JinjaCtrlStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code jinjaIf}
	 * labeled alternative in {@link ParserFile#jinjaControl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJinjaIf(ParserFile.JinjaIfContext ctx);
	/**
	 * Visit a parse tree produced by the {@code jinjaFor}
	 * labeled alternative in {@link ParserFile#jinjaControl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJinjaFor(ParserFile.JinjaForContext ctx);
	/**
	 * Visit a parse tree produced by the {@code htmlTagStmt}
	 * labeled alternative in {@link ParserFile#htmlStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlTagStmt(ParserFile.HtmlTagStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code htmlTextStmt}
	 * labeled alternative in {@link ParserFile#htmlStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlTextStmt(ParserFile.HtmlTextStmtContext ctx);
}