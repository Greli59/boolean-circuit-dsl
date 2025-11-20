// Generated from EqBoolParser.g4 by ANTLR 4.9
import circuits.*;
		import java.util.*;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link EqBoolParser}.
 */
public interface EqBoolParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link EqBoolParser#programme}.
	 * @param ctx the parse tree
	 */
	void enterProgramme(EqBoolParser.ProgrammeContext ctx);
	/**
	 * Exit a parse tree produced by {@link EqBoolParser#programme}.
	 * @param ctx the parse tree
	 */
	void exitProgramme(EqBoolParser.ProgrammeContext ctx);
	/**
	 * Enter a parse tree produced by {@link EqBoolParser#liste_circuit_eq}.
	 * @param ctx the parse tree
	 */
	void enterListe_circuit_eq(EqBoolParser.Liste_circuit_eqContext ctx);
	/**
	 * Exit a parse tree produced by {@link EqBoolParser#liste_circuit_eq}.
	 * @param ctx the parse tree
	 */
	void exitListe_circuit_eq(EqBoolParser.Liste_circuit_eqContext ctx);
	/**
	 * Enter a parse tree produced by {@link EqBoolParser#circuit_eq}.
	 * @param ctx the parse tree
	 */
	void enterCircuit_eq(EqBoolParser.Circuit_eqContext ctx);
	/**
	 * Exit a parse tree produced by {@link EqBoolParser#circuit_eq}.
	 * @param ctx the parse tree
	 */
	void exitCircuit_eq(EqBoolParser.Circuit_eqContext ctx);
	/**
	 * Enter a parse tree produced by {@link EqBoolParser#liste_commandes}.
	 * @param ctx the parse tree
	 */
	void enterListe_commandes(EqBoolParser.Liste_commandesContext ctx);
	/**
	 * Exit a parse tree produced by {@link EqBoolParser#liste_commandes}.
	 * @param ctx the parse tree
	 */
	void exitListe_commandes(EqBoolParser.Liste_commandesContext ctx);
	/**
	 * Enter a parse tree produced by {@link EqBoolParser#commande}.
	 * @param ctx the parse tree
	 */
	void enterCommande(EqBoolParser.CommandeContext ctx);
	/**
	 * Exit a parse tree produced by {@link EqBoolParser#commande}.
	 * @param ctx the parse tree
	 */
	void exitCommande(EqBoolParser.CommandeContext ctx);
	/**
	 * Enter a parse tree produced by {@link EqBoolParser#liste_bool}.
	 * @param ctx the parse tree
	 */
	void enterListe_bool(EqBoolParser.Liste_boolContext ctx);
	/**
	 * Exit a parse tree produced by {@link EqBoolParser#liste_bool}.
	 * @param ctx the parse tree
	 */
	void exitListe_bool(EqBoolParser.Liste_boolContext ctx);
	/**
	 * Enter a parse tree produced by {@link EqBoolParser#ident_list}.
	 * @param ctx the parse tree
	 */
	void enterIdent_list(EqBoolParser.Ident_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link EqBoolParser#ident_list}.
	 * @param ctx the parse tree
	 */
	void exitIdent_list(EqBoolParser.Ident_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link EqBoolParser#liste_eq}.
	 * @param ctx the parse tree
	 */
	void enterListe_eq(EqBoolParser.Liste_eqContext ctx);
	/**
	 * Exit a parse tree produced by {@link EqBoolParser#liste_eq}.
	 * @param ctx the parse tree
	 */
	void exitListe_eq(EqBoolParser.Liste_eqContext ctx);
	/**
	 * Enter a parse tree produced by {@link EqBoolParser#equation}.
	 * @param ctx the parse tree
	 */
	void enterEquation(EqBoolParser.EquationContext ctx);
	/**
	 * Exit a parse tree produced by {@link EqBoolParser#equation}.
	 * @param ctx the parse tree
	 */
	void exitEquation(EqBoolParser.EquationContext ctx);
	/**
	 * Enter a parse tree produced by {@link EqBoolParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(EqBoolParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link EqBoolParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(EqBoolParser.ExpressionContext ctx);
}