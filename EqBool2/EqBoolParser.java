// Generated from EqBoolParser.g4 by ANTLR 4.9
import circuits.*;
		import java.util.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast"})
public class EqBoolParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.9", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		COMMANDE_EQ_CIRCUIT=1, RETURNS=2, COMMANDE_DESCR=3, COMMANDE_EVAL=4, END=5, 
		BOOL=6, OR=7, AND=8, NOT=9, LPAR=10, RPAR=11, VIRGULE=12, EGAL=13, POINT_VIRG=14, 
		IDENTIFIANT=15, WS=16;
	public static final int
		RULE_programme = 0, RULE_liste_circuit_eq = 1, RULE_circuit_eq = 2, RULE_liste_commandes = 3, 
		RULE_commande = 4, RULE_liste_bool = 5, RULE_ident_list = 6, RULE_liste_eq = 7, 
		RULE_equation = 8, RULE_expression = 9;
	private static String[] makeRuleNames() {
		return new String[] {
			"programme", "liste_circuit_eq", "circuit_eq", "liste_commandes", "commande", 
			"liste_bool", "ident_list", "liste_eq", "equation", "expression"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'eq_circuit'", "'returns'", "'descr'", "'eval'", "'end'", null, 
			"'|'", "'&'", "'!'", "'('", "')'", "','", "'='", "';'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "COMMANDE_EQ_CIRCUIT", "RETURNS", "COMMANDE_DESCR", "COMMANDE_EVAL", 
			"END", "BOOL", "OR", "AND", "NOT", "LPAR", "RPAR", "VIRGULE", "EGAL", 
			"POINT_VIRG", "IDENTIFIANT", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "EqBoolParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	LinkedHashMap<String,Circuit> stringToCircuits;
			EquationCircuit circCourant = new EquationCircuit();
	public EqBoolParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	public static class ProgrammeContext extends ParserRuleContext {
		public Liste_circuit_eqContext liste_circuit_eq() {
			return getRuleContext(Liste_circuit_eqContext.class,0);
		}
		public Liste_commandesContext liste_commandes() {
			return getRuleContext(Liste_commandesContext.class,0);
		}
		public TerminalNode EOF() { return getToken(EqBoolParser.EOF, 0); }
		public ProgrammeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_programme; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).enterProgramme(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).exitProgramme(this);
		}
	}

	public final ProgrammeContext programme() throws RecognitionException {
		ProgrammeContext _localctx = new ProgrammeContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_programme);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(20);
			liste_circuit_eq();
			setState(21);
			liste_commandes();
			setState(22);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Liste_circuit_eqContext extends ParserRuleContext {
		public Circuit_eqContext circuit_eq() {
			return getRuleContext(Circuit_eqContext.class,0);
		}
		public Liste_circuit_eqContext liste_circuit_eq() {
			return getRuleContext(Liste_circuit_eqContext.class,0);
		}
		public Liste_circuit_eqContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_liste_circuit_eq; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).enterListe_circuit_eq(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).exitListe_circuit_eq(this);
		}
	}

	public final Liste_circuit_eqContext liste_circuit_eq() throws RecognitionException {
		Liste_circuit_eqContext _localctx = new Liste_circuit_eqContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_liste_circuit_eq);
		try {
			setState(28);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,0,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(24);
				circuit_eq();
				setState(25);
				liste_circuit_eq();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(27);
				circuit_eq();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Circuit_eqContext extends ParserRuleContext {
		public Token id;
		public Ident_listContext in_ident_list;
		public Ident_listContext out_ident_list;
		public TerminalNode COMMANDE_EQ_CIRCUIT() { return getToken(EqBoolParser.COMMANDE_EQ_CIRCUIT, 0); }
		public List<TerminalNode> LPAR() { return getTokens(EqBoolParser.LPAR); }
		public TerminalNode LPAR(int i) {
			return getToken(EqBoolParser.LPAR, i);
		}
		public List<TerminalNode> RPAR() { return getTokens(EqBoolParser.RPAR); }
		public TerminalNode RPAR(int i) {
			return getToken(EqBoolParser.RPAR, i);
		}
		public TerminalNode RETURNS() { return getToken(EqBoolParser.RETURNS, 0); }
		public Liste_eqContext liste_eq() {
			return getRuleContext(Liste_eqContext.class,0);
		}
		public TerminalNode END() { return getToken(EqBoolParser.END, 0); }
		public TerminalNode IDENTIFIANT() { return getToken(EqBoolParser.IDENTIFIANT, 0); }
		public List<Ident_listContext> ident_list() {
			return getRuleContexts(Ident_listContext.class);
		}
		public Ident_listContext ident_list(int i) {
			return getRuleContext(Ident_listContext.class,i);
		}
		public Circuit_eqContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_circuit_eq; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).enterCircuit_eq(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).exitCircuit_eq(this);
		}
	}

	public final Circuit_eqContext circuit_eq() throws RecognitionException {
		Circuit_eqContext _localctx = new Circuit_eqContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_circuit_eq);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(30);
			((Circuit_eqContext)_localctx).id = match(IDENTIFIANT);
			EquationCircuit circ = new EquationCircuit();
						circCourant = circ;
						stringToCircuits.put((((Circuit_eqContext)_localctx).id!=null?((Circuit_eqContext)_localctx).id.getText():null),circ);
			            
			setState(32);
			match(COMMANDE_EQ_CIRCUIT);
			setState(33);
			match(LPAR);
			setState(34);
			((Circuit_eqContext)_localctx).in_ident_list = ident_list();
			setState(35);
			match(RPAR);
			circCourant.setInputs(((Circuit_eqContext)_localctx).in_ident_list.names);
			setState(37);
			match(RETURNS);
			setState(38);
			match(LPAR);
			setState(39);
			((Circuit_eqContext)_localctx).out_ident_list = ident_list();
			setState(40);
			match(RPAR);
			circCourant.setOutputs(((Circuit_eqContext)_localctx).out_ident_list.names);
			setState(42);
			liste_eq();
			setState(43);
			match(END);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Liste_commandesContext extends ParserRuleContext {
		public CommandeContext commande() {
			return getRuleContext(CommandeContext.class,0);
		}
		public Liste_commandesContext liste_commandes() {
			return getRuleContext(Liste_commandesContext.class,0);
		}
		public Liste_commandesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_liste_commandes; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).enterListe_commandes(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).exitListe_commandes(this);
		}
	}

	public final Liste_commandesContext liste_commandes() throws RecognitionException {
		Liste_commandesContext _localctx = new Liste_commandesContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_liste_commandes);
		try {
			setState(49);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,1,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(45);
				commande();
				setState(46);
				liste_commandes();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(48);
				commande();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class CommandeContext extends ParserRuleContext {
		public Token id;
		public Liste_boolContext vs;
		public TerminalNode COMMANDE_DESCR() { return getToken(EqBoolParser.COMMANDE_DESCR, 0); }
		public TerminalNode LPAR() { return getToken(EqBoolParser.LPAR, 0); }
		public TerminalNode RPAR() { return getToken(EqBoolParser.RPAR, 0); }
		public TerminalNode IDENTIFIANT() { return getToken(EqBoolParser.IDENTIFIANT, 0); }
		public TerminalNode COMMANDE_EVAL() { return getToken(EqBoolParser.COMMANDE_EVAL, 0); }
		public TerminalNode VIRGULE() { return getToken(EqBoolParser.VIRGULE, 0); }
		public Liste_boolContext liste_bool() {
			return getRuleContext(Liste_boolContext.class,0);
		}
		public CommandeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_commande; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).enterCommande(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).exitCommande(this);
		}
	}

	public final CommandeContext commande() throws RecognitionException {
		CommandeContext _localctx = new CommandeContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_commande);
		try {
			setState(64);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case COMMANDE_DESCR:
				enterOuterAlt(_localctx, 1);
				{
				setState(51);
				match(COMMANDE_DESCR);
				setState(52);
				match(LPAR);
				setState(53);
				((CommandeContext)_localctx).id = match(IDENTIFIANT);
				setState(54);
				match(RPAR);
				(stringToCircuits.get((((CommandeContext)_localctx).id!=null?((CommandeContext)_localctx).id.getText():null))).descr();
				}
				break;
			case COMMANDE_EVAL:
				enterOuterAlt(_localctx, 2);
				{
				setState(56);
				match(COMMANDE_EVAL);
				setState(57);
				match(LPAR);
				setState(58);
				((CommandeContext)_localctx).id = match(IDENTIFIANT);
				setState(59);
				match(VIRGULE);
				setState(60);
				((CommandeContext)_localctx).vs = liste_bool();
				setState(61);
				match(RPAR);
				(stringToCircuits.get((((CommandeContext)_localctx).id!=null?((CommandeContext)_localctx).id.getText():null))).eval(((CommandeContext)_localctx).vs.vs);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Liste_boolContext extends ParserRuleContext {
		public List<Boolean> vs;
		public Token e;
		public Liste_boolContext lb;
		public TerminalNode VIRGULE() { return getToken(EqBoolParser.VIRGULE, 0); }
		public TerminalNode BOOL() { return getToken(EqBoolParser.BOOL, 0); }
		public Liste_boolContext liste_bool() {
			return getRuleContext(Liste_boolContext.class,0);
		}
		public Liste_boolContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_liste_bool; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).enterListe_bool(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).exitListe_bool(this);
		}
	}

	public final Liste_boolContext liste_bool() throws RecognitionException {
		Liste_boolContext _localctx = new Liste_boolContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_liste_bool);
		try {
			setState(73);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(66);
				((Liste_boolContext)_localctx).e = match(BOOL);
				setState(67);
				match(VIRGULE);
				setState(68);
				((Liste_boolContext)_localctx).lb = liste_bool();
				((Liste_boolContext)_localctx).lb.vs.add((((Liste_boolContext)_localctx).e!=null?((Liste_boolContext)_localctx).e.getText():null).equalsIgnoreCase("true"));
							((Liste_boolContext)_localctx).vs =  ((Liste_boolContext)_localctx).lb.vs;
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(71);
				((Liste_boolContext)_localctx).e = match(BOOL);
				((Liste_boolContext)_localctx).vs =  new ArrayList<>();
							_localctx.vs.add((((Liste_boolContext)_localctx).e!=null?((Liste_boolContext)_localctx).e.getText():null).equalsIgnoreCase("true"));
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Ident_listContext extends ParserRuleContext {
		public List<String> names;
		public Token id;
		public Ident_listContext ident_list;
		public TerminalNode VIRGULE() { return getToken(EqBoolParser.VIRGULE, 0); }
		public Ident_listContext ident_list() {
			return getRuleContext(Ident_listContext.class,0);
		}
		public TerminalNode IDENTIFIANT() { return getToken(EqBoolParser.IDENTIFIANT, 0); }
		public Ident_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ident_list; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).enterIdent_list(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).exitIdent_list(this);
		}
	}

	public final Ident_listContext ident_list() throws RecognitionException {
		Ident_listContext _localctx = new Ident_listContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_ident_list);
		try {
			setState(82);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(75);
				((Ident_listContext)_localctx).id = match(IDENTIFIANT);
				setState(76);
				match(VIRGULE);
				setState(77);
				((Ident_listContext)_localctx).ident_list = ident_list();
				((Ident_listContext)_localctx).ident_list.names.add((((Ident_listContext)_localctx).id!=null?((Ident_listContext)_localctx).id.getText():null));
							((Ident_listContext)_localctx).names =  ((Ident_listContext)_localctx).ident_list.names;
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(80);
				((Ident_listContext)_localctx).id = match(IDENTIFIANT);
				((Ident_listContext)_localctx).names =  new ArrayList<>();
							_localctx.names.add((((Ident_listContext)_localctx).id!=null?((Ident_listContext)_localctx).id.getText():null));
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Liste_eqContext extends ParserRuleContext {
		public EquationContext equation() {
			return getRuleContext(EquationContext.class,0);
		}
		public Liste_eqContext liste_eq() {
			return getRuleContext(Liste_eqContext.class,0);
		}
		public Liste_eqContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_liste_eq; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).enterListe_eq(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).exitListe_eq(this);
		}
	}

	public final Liste_eqContext liste_eq() throws RecognitionException {
		Liste_eqContext _localctx = new Liste_eqContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_liste_eq);
		try {
			setState(88);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(84);
				equation();
				setState(85);
				liste_eq();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(87);
				equation();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class EquationContext extends ParserRuleContext {
		public Token id;
		public ExpressionContext expr;
		public TerminalNode EGAL() { return getToken(EqBoolParser.EGAL, 0); }
		public TerminalNode POINT_VIRG() { return getToken(EqBoolParser.POINT_VIRG, 0); }
		public TerminalNode IDENTIFIANT() { return getToken(EqBoolParser.IDENTIFIANT, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public EquationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_equation; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).enterEquation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).exitEquation(this);
		}
	}

	public final EquationContext equation() throws RecognitionException {
		EquationContext _localctx = new EquationContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_equation);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(90);
			((EquationContext)_localctx).id = match(IDENTIFIANT);
			setState(91);
			match(EGAL);
			setState(92);
			((EquationContext)_localctx).expr = expression(0);
			setState(93);
			match(POINT_VIRG);

						Vanne output = circCourant.getOutput((((EquationContext)_localctx).id!=null?((EquationContext)_localctx).id.getText():null));
						if (output == null)
							output = circCourant.addLocal((((EquationContext)_localctx).id!=null?((EquationContext)_localctx).id.getText():null));
						output.setIn(((EquationContext)_localctx).expr.comp);
						
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ExpressionContext extends ParserRuleContext {
		public Composant comp;
		public ExpressionContext expr1;
		public Token id;
		public ExpressionContext expr;
		public Token e;
		public ExpressionContext expr2;
		public TerminalNode IDENTIFIANT() { return getToken(EqBoolParser.IDENTIFIANT, 0); }
		public TerminalNode LPAR() { return getToken(EqBoolParser.LPAR, 0); }
		public TerminalNode RPAR() { return getToken(EqBoolParser.RPAR, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode NOT() { return getToken(EqBoolParser.NOT, 0); }
		public TerminalNode BOOL() { return getToken(EqBoolParser.BOOL, 0); }
		public TerminalNode OR() { return getToken(EqBoolParser.OR, 0); }
		public TerminalNode AND() { return getToken(EqBoolParser.AND, 0); }
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EqBoolParserListener ) ((EqBoolParserListener)listener).exitExpression(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 18;
		enterRecursionRule(_localctx, 18, RULE_expression, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(110);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIANT:
				{
				setState(97);
				((ExpressionContext)_localctx).id = match(IDENTIFIANT);

							((ExpressionContext)_localctx).comp =  circCourant.getInput((((ExpressionContext)_localctx).id!=null?((ExpressionContext)_localctx).id.getText():null));
							if (_localctx.comp==null)
								((ExpressionContext)_localctx).comp =  circCourant.getLocal((((ExpressionContext)_localctx).id!=null?((ExpressionContext)_localctx).id.getText():null));
							
				}
				break;
			case LPAR:
				{
				setState(99);
				match(LPAR);
				setState(100);
				((ExpressionContext)_localctx).expr = expression(0);
				setState(101);
				match(RPAR);
				((ExpressionContext)_localctx).comp =  ((ExpressionContext)_localctx).expr.comp;
				}
				break;
			case NOT:
				{
				setState(104);
				match(NOT);
				setState(105);
				((ExpressionContext)_localctx).expr = expression(2);

							Composant PorteNon = new Not();
							((Not)PorteNon).setIn(((ExpressionContext)_localctx).expr.comp);
							((ExpressionContext)_localctx).comp =  PorteNon;
							
				}
				break;
			case BOOL:
				{
				setState(108);
				((ExpressionContext)_localctx).e = match(BOOL);

							Composant Porte = new Interrupteur();
							if ((((ExpressionContext)_localctx).e!=null?((ExpressionContext)_localctx).e.getText():null).equalsIgnoreCase("true"))
								((Interrupteur)Porte).on();
							else
								((Interrupteur)Porte).off();
							((ExpressionContext)_localctx).comp =  Porte;
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(124);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,8,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(122);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
					case 1:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.expr1 = _prevctx;
						_localctx.expr1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(112);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(113);
						match(OR);
						setState(114);
						((ExpressionContext)_localctx).expr2 = expression(6);

						          			Or PorteOu = new Or();
						          			PorteOu.setIn1(((ExpressionContext)_localctx).expr1.comp);
						          			PorteOu.setIn2(((ExpressionContext)_localctx).expr2.comp);
						          			((ExpressionContext)_localctx).comp =  PorteOu;
						          			
						}
						break;
					case 2:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.expr1 = _prevctx;
						_localctx.expr1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(117);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(118);
						match(AND);
						setState(119);
						((ExpressionContext)_localctx).expr2 = expression(5);

						          			And PorteAnd = new And();
						          			PorteAnd.setIn1(((ExpressionContext)_localctx).expr1.comp);
						          			PorteAnd.setIn2(((ExpressionContext)_localctx).expr2.comp);
						          			((ExpressionContext)_localctx).comp =  PorteAnd;
						          			
						}
						break;
					}
					} 
				}
				setState(126);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,8,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 9:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 5);
		case 1:
			return precpred(_ctx, 4);
		}
		return true;
	}

	public static final String _serializedATN =
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\3\22\u0082\4\2\t\2"+
		"\4\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13"+
		"\t\13\3\2\3\2\3\2\3\2\3\3\3\3\3\3\3\3\5\3\37\n\3\3\4\3\4\3\4\3\4\3\4\3"+
		"\4\3\4\3\4\3\4\3\4\3\4\3\4\3\4\3\4\3\4\3\5\3\5\3\5\3\5\5\5\64\n\5\3\6"+
		"\3\6\3\6\3\6\3\6\3\6\3\6\3\6\3\6\3\6\3\6\3\6\3\6\5\6C\n\6\3\7\3\7\3\7"+
		"\3\7\3\7\3\7\3\7\5\7L\n\7\3\b\3\b\3\b\3\b\3\b\3\b\3\b\5\bU\n\b\3\t\3\t"+
		"\3\t\3\t\5\t[\n\t\3\n\3\n\3\n\3\n\3\n\3\n\3\13\3\13\3\13\3\13\3\13\3\13"+
		"\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\5\13q\n\13\3\13\3\13\3\13\3\13"+
		"\3\13\3\13\3\13\3\13\3\13\3\13\7\13}\n\13\f\13\16\13\u0080\13\13\3\13"+
		"\2\3\24\f\2\4\6\b\n\f\16\20\22\24\2\2\2\u0082\2\26\3\2\2\2\4\36\3\2\2"+
		"\2\6 \3\2\2\2\b\63\3\2\2\2\nB\3\2\2\2\fK\3\2\2\2\16T\3\2\2\2\20Z\3\2\2"+
		"\2\22\\\3\2\2\2\24p\3\2\2\2\26\27\5\4\3\2\27\30\5\b\5\2\30\31\7\2\2\3"+
		"\31\3\3\2\2\2\32\33\5\6\4\2\33\34\5\4\3\2\34\37\3\2\2\2\35\37\5\6\4\2"+
		"\36\32\3\2\2\2\36\35\3\2\2\2\37\5\3\2\2\2 !\7\21\2\2!\"\b\4\1\2\"#\7\3"+
		"\2\2#$\7\f\2\2$%\5\16\b\2%&\7\r\2\2&\'\b\4\1\2\'(\7\4\2\2()\7\f\2\2)*"+
		"\5\16\b\2*+\7\r\2\2+,\b\4\1\2,-\5\20\t\2-.\7\7\2\2.\7\3\2\2\2/\60\5\n"+
		"\6\2\60\61\5\b\5\2\61\64\3\2\2\2\62\64\5\n\6\2\63/\3\2\2\2\63\62\3\2\2"+
		"\2\64\t\3\2\2\2\65\66\7\5\2\2\66\67\7\f\2\2\678\7\21\2\289\7\r\2\29C\b"+
		"\6\1\2:;\7\6\2\2;<\7\f\2\2<=\7\21\2\2=>\7\16\2\2>?\5\f\7\2?@\7\r\2\2@"+
		"A\b\6\1\2AC\3\2\2\2B\65\3\2\2\2B:\3\2\2\2C\13\3\2\2\2DE\7\b\2\2EF\7\16"+
		"\2\2FG\5\f\7\2GH\b\7\1\2HL\3\2\2\2IJ\7\b\2\2JL\b\7\1\2KD\3\2\2\2KI\3\2"+
		"\2\2L\r\3\2\2\2MN\7\21\2\2NO\7\16\2\2OP\5\16\b\2PQ\b\b\1\2QU\3\2\2\2R"+
		"S\7\21\2\2SU\b\b\1\2TM\3\2\2\2TR\3\2\2\2U\17\3\2\2\2VW\5\22\n\2WX\5\20"+
		"\t\2X[\3\2\2\2Y[\5\22\n\2ZV\3\2\2\2ZY\3\2\2\2[\21\3\2\2\2\\]\7\21\2\2"+
		"]^\7\17\2\2^_\5\24\13\2_`\7\20\2\2`a\b\n\1\2a\23\3\2\2\2bc\b\13\1\2cd"+
		"\7\21\2\2dq\b\13\1\2ef\7\f\2\2fg\5\24\13\2gh\7\r\2\2hi\b\13\1\2iq\3\2"+
		"\2\2jk\7\13\2\2kl\5\24\13\4lm\b\13\1\2mq\3\2\2\2no\7\b\2\2oq\b\13\1\2"+
		"pb\3\2\2\2pe\3\2\2\2pj\3\2\2\2pn\3\2\2\2q~\3\2\2\2rs\f\7\2\2st\7\t\2\2"+
		"tu\5\24\13\buv\b\13\1\2v}\3\2\2\2wx\f\6\2\2xy\7\n\2\2yz\5\24\13\7z{\b"+
		"\13\1\2{}\3\2\2\2|r\3\2\2\2|w\3\2\2\2}\u0080\3\2\2\2~|\3\2\2\2~\177\3"+
		"\2\2\2\177\25\3\2\2\2\u0080~\3\2\2\2\13\36\63BKTZp|~";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}