lexer grammar EqBoolLexer;

COMMANDE_EQ_CIRCUIT: 'eq_circuit';
RETURNS: 'returns';
COMMANDE_DESCR: 'descr';
COMMANDE_EVAL: 'eval';
END: 'end';


BOOL: 'true' | 'false';
OR: '|';
AND: '&';
NOT: '!';
LPAR: '(';
RPAR: ')';
VIRGULE: ',';
EGAL: '=';
POINT_VIRG: ';';

IDENTIFIANT: [A-Za-z0-9_][A-Za-z0-9_]*;

WS: [ \t\r\n]+ -> skip;
