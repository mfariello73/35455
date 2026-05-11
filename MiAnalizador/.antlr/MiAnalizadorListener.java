// Generated from c://MiAnalizador//MiAnalizador.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link MiAnalizadorParser}.
 */
public interface MiAnalizadorListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link MiAnalizadorParser#prog}.
	 * @param ctx the parse tree
	 */
	void enterProg(MiAnalizadorParser.ProgContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiAnalizadorParser#prog}.
	 * @param ctx the parse tree
	 */
	void exitProg(MiAnalizadorParser.ProgContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiAnalizadorParser#stat}.
	 * @param ctx the parse tree
	 */
	void enterStat(MiAnalizadorParser.StatContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiAnalizadorParser#stat}.
	 * @param ctx the parse tree
	 */
	void exitStat(MiAnalizadorParser.StatContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiAnalizadorParser#decl}.
	 * @param ctx the parse tree
	 */
	void enterDecl(MiAnalizadorParser.DeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiAnalizadorParser#decl}.
	 * @param ctx the parse tree
	 */
	void exitDecl(MiAnalizadorParser.DeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiAnalizadorParser#assign}.
	 * @param ctx the parse tree
	 */
	void enterAssign(MiAnalizadorParser.AssignContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiAnalizadorParser#assign}.
	 * @param ctx the parse tree
	 */
	void exitAssign(MiAnalizadorParser.AssignContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Number}
	 * labeled alternative in {@link MiAnalizadorParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterNumber(MiAnalizadorParser.NumberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Number}
	 * labeled alternative in {@link MiAnalizadorParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitNumber(MiAnalizadorParser.NumberContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MulDiv}
	 * labeled alternative in {@link MiAnalizadorParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterMulDiv(MiAnalizadorParser.MulDivContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MulDiv}
	 * labeled alternative in {@link MiAnalizadorParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitMulDiv(MiAnalizadorParser.MulDivContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AddSub}
	 * labeled alternative in {@link MiAnalizadorParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterAddSub(MiAnalizadorParser.AddSubContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AddSub}
	 * labeled alternative in {@link MiAnalizadorParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitAddSub(MiAnalizadorParser.AddSubContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Parens}
	 * labeled alternative in {@link MiAnalizadorParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterParens(MiAnalizadorParser.ParensContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Parens}
	 * labeled alternative in {@link MiAnalizadorParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitParens(MiAnalizadorParser.ParensContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Id}
	 * labeled alternative in {@link MiAnalizadorParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterId(MiAnalizadorParser.IdContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Id}
	 * labeled alternative in {@link MiAnalizadorParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitId(MiAnalizadorParser.IdContext ctx);
}