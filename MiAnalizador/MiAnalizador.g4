grammar MiAnalizador;

prog: declaraciones EOF;
declaraciones: declaracion*;

declaracion: tipo identificador ABRE_PARENTESIS parametros? CIERRA_PARENTESIS ABRE_LLAVE cuerpo CIERRA_LLAVE;
tipo: INT | FLOAT | CHAR;

parametros: parametro (COMA parametro)*;
parametro: tipo identificador;

cuerpo: instruccion*;
instruccion: retorno;
retorno: RETURN expresion PUNTOYCOMA;

expresion: expresion (MAS | MENOS) termino | termino;
termino: termino (MULTIPL | DIV) factor | factor;
factor: ABRE_PARENTESIS expresion CIERRA_PARENTESIS | identificador | DIGITO;

identificador: LETRA (LETRA | DIGITO)*;

// Tokens
INT: 'int';
FLOAT: 'float';
CHAR: 'char';
LETRA: [a-zA-Z];
DIGITO: [0-9];
ABRE_PARENTESIS: '(';
CIERRA_PARENTESIS: ')';
ABRE_LLAVE: '{';
CIERRA_LLAVE: '}';
MAS: '+';
MENOS: '-';
MULTIPL: '*';
DIV: '/';
COMA: ',';
PUNTOYCOMA: ';';
RETURN: 'return';



WS: [ \t\r\n]+ -> skip;
