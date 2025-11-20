parser grammar EqBoolParser;
options {tokenVocab=EqBoolLexer;}

@header {import circuits.*;
		import java.util.*;}

@members {LinkedHashMap<String,Circuit> stringToCircuits;
		EquationCircuit circCourant = new EquationCircuit();}

programme : liste_circuit_eq liste_commandes EOF;

liste_circuit_eq : circuit_eq liste_circuit_eq
					| circuit_eq
					;


circuit_eq :
			id=IDENTIFIANT
			{EquationCircuit circ = new EquationCircuit();
			circCourant = circ;
			stringToCircuits.put($id.text,circ);
            }

			COMMANDE_EQ_CIRCUIT LPAR in_ident_list=ident_list RPAR
			{circCourant.setInputs($in_ident_list.names);}
			RETURNS LPAR out_ident_list=ident_list RPAR
			{circCourant.setOutputs($out_ident_list.names);}
			liste_eq END;

liste_commandes : commande liste_commandes
				| commande
				;

commande : COMMANDE_DESCR LPAR id=IDENTIFIANT RPAR {(stringToCircuits.get($id.text)).descr();}
			| COMMANDE_EVAL LPAR id=IDENTIFIANT VIRGULE vs=liste_bool RPAR {(stringToCircuits.get($id.text)).eval($vs.vs);}
			;

liste_bool returns [ List<Boolean> vs ] :
			e=BOOL VIRGULE lb=liste_bool
			{$lb.vs.add($e.text.equalsIgnoreCase("true"));
			$vs = $lb.vs;}
			| e=BOOL
			{$vs = new ArrayList<>();
			$vs.add($e.text.equalsIgnoreCase("true"));}
			;

ident_list returns [ List<String> names ]:
			id=IDENTIFIANT VIRGULE ident_list
			{$ident_list.names.add($id.text);
			$names = $ident_list.names;}
			| id=IDENTIFIANT
			{$names = new ArrayList<>();
			$names.add($id.text);}
			;


liste_eq :  equation liste_eq
			| equation
			;

equation : id=IDENTIFIANT EGAL expr=expression POINT_VIRG {
			Vanne output = circCourant.getOutput($id.text);
			if (output == null)
				output = circCourant.addLocal($id.text);
			output.setIn($expr.comp);
			}
			;

expression returns [Composant comp]:
			id=IDENTIFIANT {
			$comp = circCourant.getInput($id.text);
			if ($comp==null)
				$comp = circCourant.getLocal($id.text);
			}
			| expr1=expression OR expr2=expression{
			Or PorteOu = new Or();
			PorteOu.setIn1($expr1.comp);
			PorteOu.setIn2($expr2.comp);
			$comp = PorteOu;
			}

			| expr1=expression AND expr2=expression{
			And PorteAnd = new And();
			PorteAnd.setIn1($expr1.comp);
			PorteAnd.setIn2($expr2.comp);
			$comp = PorteAnd;
			}

			| LPAR expr=expression RPAR {$comp = $expr.comp;}

			| NOT expr=expression {
			Composant PorteNon = new Not();
			((Not)PorteNon).setIn($expr.comp);
			$comp = PorteNon;
			}

			| e=BOOL {
			Composant Porte = new Interrupteur();
			if ($e.text.equalsIgnoreCase("true"))
				((Interrupteur)Porte).on();
			else
				((Interrupteur)Porte).off();
			$comp = Porte;}
			;
