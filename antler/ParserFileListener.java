// Generated from C:/Users/user/IdeaProjects/Compiler_Project/src/antler/ParserFile.g4 by ANTLR 4.13.2
package antler;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link ParserFile}.
 */
public interface ParserFileListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by the {@code programNode}
	 * labeled alternative in {@link ParserFile#program}.
	 * @param ctx the parse tree
	 */
	void enterProgramNode(ParserFile.ProgramNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code programNode}
	 * labeled alternative in {@link ParserFile#program}.
	 * @param ctx the parse tree
	 */
	void exitProgramNode(ParserFile.ProgramNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code commandStatement}
	 * labeled alternative in {@link ParserFile#statement}.
	 * @param ctx the parse tree
	 */
	void enterCommandStatement(ParserFile.CommandStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code commandStatement}
	 * labeled alternative in {@link ParserFile#statement}.
	 * @param ctx the parse tree
	 */
	void exitCommandStatement(ParserFile.CommandStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code pythonStatement}
	 * labeled alternative in {@link ParserFile#statement}.
	 * @param ctx the parse tree
	 */
	void enterPythonStatement(ParserFile.PythonStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code pythonStatement}
	 * labeled alternative in {@link ParserFile#statement}.
	 * @param ctx the parse tree
	 */
	void exitPythonStatement(ParserFile.PythonStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code jinjaStatement}
	 * labeled alternative in {@link ParserFile#statement}.
	 * @param ctx the parse tree
	 */
	void enterJinjaStatement(ParserFile.JinjaStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code jinjaStatement}
	 * labeled alternative in {@link ParserFile#statement}.
	 * @param ctx the parse tree
	 */
	void exitJinjaStatement(ParserFile.JinjaStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code htmlStatement}
	 * labeled alternative in {@link ParserFile#statement}.
	 * @param ctx the parse tree
	 */
	void enterHtmlStatement(ParserFile.HtmlStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code htmlStatement}
	 * labeled alternative in {@link ParserFile#statement}.
	 * @param ctx the parse tree
	 */
	void exitHtmlStatement(ParserFile.HtmlStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code addCommand}
	 * labeled alternative in {@link ParserFile#commandStmt}.
	 * @param ctx the parse tree
	 */
	void enterAddCommand(ParserFile.AddCommandContext ctx);
	/**
	 * Exit a parse tree produced by the {@code addCommand}
	 * labeled alternative in {@link ParserFile#commandStmt}.
	 * @param ctx the parse tree
	 */
	void exitAddCommand(ParserFile.AddCommandContext ctx);
	/**
	 * Enter a parse tree produced by the {@code deleteCommand}
	 * labeled alternative in {@link ParserFile#commandStmt}.
	 * @param ctx the parse tree
	 */
	void enterDeleteCommand(ParserFile.DeleteCommandContext ctx);
	/**
	 * Exit a parse tree produced by the {@code deleteCommand}
	 * labeled alternative in {@link ParserFile#commandStmt}.
	 * @param ctx the parse tree
	 */
	void exitDeleteCommand(ParserFile.DeleteCommandContext ctx);
	/**
	 * Enter a parse tree produced by the {@code listCommand}
	 * labeled alternative in {@link ParserFile#commandStmt}.
	 * @param ctx the parse tree
	 */
	void enterListCommand(ParserFile.ListCommandContext ctx);
	/**
	 * Exit a parse tree produced by the {@code listCommand}
	 * labeled alternative in {@link ParserFile#commandStmt}.
	 * @param ctx the parse tree
	 */
	void exitListCommand(ParserFile.ListCommandContext ctx);
	/**
	 * Enter a parse tree produced by the {@code showCommand}
	 * labeled alternative in {@link ParserFile#commandStmt}.
	 * @param ctx the parse tree
	 */
	void enterShowCommand(ParserFile.ShowCommandContext ctx);
	/**
	 * Exit a parse tree produced by the {@code showCommand}
	 * labeled alternative in {@link ParserFile#commandStmt}.
	 * @param ctx the parse tree
	 */
	void exitShowCommand(ParserFile.ShowCommandContext ctx);
	/**
	 * Enter a parse tree produced by the {@code addStatement}
	 * labeled alternative in {@link ParserFile#addStmt}.
	 * @param ctx the parse tree
	 */
	void enterAddStatement(ParserFile.AddStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code addStatement}
	 * labeled alternative in {@link ParserFile#addStmt}.
	 * @param ctx the parse tree
	 */
	void exitAddStatement(ParserFile.AddStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code deleteStatement}
	 * labeled alternative in {@link ParserFile#deleteStmt}.
	 * @param ctx the parse tree
	 */
	void enterDeleteStatement(ParserFile.DeleteStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code deleteStatement}
	 * labeled alternative in {@link ParserFile#deleteStmt}.
	 * @param ctx the parse tree
	 */
	void exitDeleteStatement(ParserFile.DeleteStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code listStatement}
	 * labeled alternative in {@link ParserFile#listStmt}.
	 * @param ctx the parse tree
	 */
	void enterListStatement(ParserFile.ListStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code listStatement}
	 * labeled alternative in {@link ParserFile#listStmt}.
	 * @param ctx the parse tree
	 */
	void exitListStatement(ParserFile.ListStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code showStatement}
	 * labeled alternative in {@link ParserFile#showStmt}.
	 * @param ctx the parse tree
	 */
	void enterShowStatement(ParserFile.ShowStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code showStatement}
	 * labeled alternative in {@link ParserFile#showStmt}.
	 * @param ctx the parse tree
	 */
	void exitShowStatement(ParserFile.ShowStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code fieldList1}
	 * labeled alternative in {@link ParserFile#fieldList}.
	 * @param ctx the parse tree
	 */
	void enterFieldList1(ParserFile.FieldList1Context ctx);
	/**
	 * Exit a parse tree produced by the {@code fieldList1}
	 * labeled alternative in {@link ParserFile#fieldList}.
	 * @param ctx the parse tree
	 */
	void exitFieldList1(ParserFile.FieldList1Context ctx);
	/**
	 * Enter a parse tree produced by the {@code field1}
	 * labeled alternative in {@link ParserFile#field}.
	 * @param ctx the parse tree
	 */
	void enterField1(ParserFile.Field1Context ctx);
	/**
	 * Exit a parse tree produced by the {@code field1}
	 * labeled alternative in {@link ParserFile#field}.
	 * @param ctx the parse tree
	 */
	void exitField1(ParserFile.Field1Context ctx);
	/**
	 * Enter a parse tree produced by the {@code stringValue}
	 * labeled alternative in {@link ParserFile#value}.
	 * @param ctx the parse tree
	 */
	void enterStringValue(ParserFile.StringValueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code stringValue}
	 * labeled alternative in {@link ParserFile#value}.
	 * @param ctx the parse tree
	 */
	void exitStringValue(ParserFile.StringValueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code numberValue}
	 * labeled alternative in {@link ParserFile#value}.
	 * @param ctx the parse tree
	 */
	void enterNumberValue(ParserFile.NumberValueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code numberValue}
	 * labeled alternative in {@link ParserFile#value}.
	 * @param ctx the parse tree
	 */
	void exitNumberValue(ParserFile.NumberValueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code idValue}
	 * labeled alternative in {@link ParserFile#value}.
	 * @param ctx the parse tree
	 */
	void enterIdValue(ParserFile.IdValueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code idValue}
	 * labeled alternative in {@link ParserFile#value}.
	 * @param ctx the parse tree
	 */
	void exitIdValue(ParserFile.IdValueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ifPythonStmt}
	 * labeled alternative in {@link ParserFile#pythonStmt}.
	 * @param ctx the parse tree
	 */
	void enterIfPythonStmt(ParserFile.IfPythonStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ifPythonStmt}
	 * labeled alternative in {@link ParserFile#pythonStmt}.
	 * @param ctx the parse tree
	 */
	void exitIfPythonStmt(ParserFile.IfPythonStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code printPythonStmt}
	 * labeled alternative in {@link ParserFile#pythonStmt}.
	 * @param ctx the parse tree
	 */
	void enterPrintPythonStmt(ParserFile.PrintPythonStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code printPythonStmt}
	 * labeled alternative in {@link ParserFile#pythonStmt}.
	 * @param ctx the parse tree
	 */
	void exitPrintPythonStmt(ParserFile.PrintPythonStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code assignPythonStmt}
	 * labeled alternative in {@link ParserFile#pythonStmt}.
	 * @param ctx the parse tree
	 */
	void enterAssignPythonStmt(ParserFile.AssignPythonStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code assignPythonStmt}
	 * labeled alternative in {@link ParserFile#pythonStmt}.
	 * @param ctx the parse tree
	 */
	void exitAssignPythonStmt(ParserFile.AssignPythonStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code assignment1}
	 * labeled alternative in {@link ParserFile#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment1(ParserFile.Assignment1Context ctx);
	/**
	 * Exit a parse tree produced by the {@code assignment1}
	 * labeled alternative in {@link ParserFile#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment1(ParserFile.Assignment1Context ctx);
	/**
	 * Enter a parse tree produced by the {@code stringExpr}
	 * labeled alternative in {@link ParserFile#expr}.
	 * @param ctx the parse tree
	 */
	void enterStringExpr(ParserFile.StringExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code stringExpr}
	 * labeled alternative in {@link ParserFile#expr}.
	 * @param ctx the parse tree
	 */
	void exitStringExpr(ParserFile.StringExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code numberExpr}
	 * labeled alternative in {@link ParserFile#expr}.
	 * @param ctx the parse tree
	 */
	void enterNumberExpr(ParserFile.NumberExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code numberExpr}
	 * labeled alternative in {@link ParserFile#expr}.
	 * @param ctx the parse tree
	 */
	void exitNumberExpr(ParserFile.NumberExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code binaryExpr}
	 * labeled alternative in {@link ParserFile#expr}.
	 * @param ctx the parse tree
	 */
	void enterBinaryExpr(ParserFile.BinaryExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code binaryExpr}
	 * labeled alternative in {@link ParserFile#expr}.
	 * @param ctx the parse tree
	 */
	void exitBinaryExpr(ParserFile.BinaryExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code idExpr}
	 * labeled alternative in {@link ParserFile#expr}.
	 * @param ctx the parse tree
	 */
	void enterIdExpr(ParserFile.IdExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code idExpr}
	 * labeled alternative in {@link ParserFile#expr}.
	 * @param ctx the parse tree
	 */
	void exitIdExpr(ParserFile.IdExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code jinjaExprStmt}
	 * labeled alternative in {@link ParserFile#jinjaStmt}.
	 * @param ctx the parse tree
	 */
	void enterJinjaExprStmt(ParserFile.JinjaExprStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code jinjaExprStmt}
	 * labeled alternative in {@link ParserFile#jinjaStmt}.
	 * @param ctx the parse tree
	 */
	void exitJinjaExprStmt(ParserFile.JinjaExprStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code jinjaCtrlStmt}
	 * labeled alternative in {@link ParserFile#jinjaStmt}.
	 * @param ctx the parse tree
	 */
	void enterJinjaCtrlStmt(ParserFile.JinjaCtrlStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code jinjaCtrlStmt}
	 * labeled alternative in {@link ParserFile#jinjaStmt}.
	 * @param ctx the parse tree
	 */
	void exitJinjaCtrlStmt(ParserFile.JinjaCtrlStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code jinjaIf}
	 * labeled alternative in {@link ParserFile#jinjaControl}.
	 * @param ctx the parse tree
	 */
	void enterJinjaIf(ParserFile.JinjaIfContext ctx);
	/**
	 * Exit a parse tree produced by the {@code jinjaIf}
	 * labeled alternative in {@link ParserFile#jinjaControl}.
	 * @param ctx the parse tree
	 */
	void exitJinjaIf(ParserFile.JinjaIfContext ctx);
	/**
	 * Enter a parse tree produced by the {@code jinjaFor}
	 * labeled alternative in {@link ParserFile#jinjaControl}.
	 * @param ctx the parse tree
	 */
	void enterJinjaFor(ParserFile.JinjaForContext ctx);
	/**
	 * Exit a parse tree produced by the {@code jinjaFor}
	 * labeled alternative in {@link ParserFile#jinjaControl}.
	 * @param ctx the parse tree
	 */
	void exitJinjaFor(ParserFile.JinjaForContext ctx);
	/**
	 * Enter a parse tree produced by the {@code htmlTagStmt}
	 * labeled alternative in {@link ParserFile#htmlStmt}.
	 * @param ctx the parse tree
	 */
	void enterHtmlTagStmt(ParserFile.HtmlTagStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code htmlTagStmt}
	 * labeled alternative in {@link ParserFile#htmlStmt}.
	 * @param ctx the parse tree
	 */
	void exitHtmlTagStmt(ParserFile.HtmlTagStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code htmlTextStmt}
	 * labeled alternative in {@link ParserFile#htmlStmt}.
	 * @param ctx the parse tree
	 */
	void enterHtmlTextStmt(ParserFile.HtmlTextStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code htmlTextStmt}
	 * labeled alternative in {@link ParserFile#htmlStmt}.
	 * @param ctx the parse tree
	 */
	void exitHtmlTextStmt(ParserFile.HtmlTextStmtContext ctx);
}