lexer grammar LexerFile;
@members {

    // نخزن مستوى الـ indentation السابق
    private int lastIndent = 0;

    @Override
    public Token nextToken() {

        Token token = super.nextToken();

        // نتحقق فقط عند السطر الجديد
        if (token.getType() == NEWLINE) {

            int spaces = 0;
            int la = _input.LA(1);

            // حساب عدد المسافات في بداية السطر
            while (la == ' ') {
                spaces++;
                _input.consume();
                la = _input.LA(1);
            }

            // مقارنة مع السطر السابق
            if (spaces > lastIndent) {
                lastIndent = spaces;
                return new org.antlr.v4.runtime.CommonToken(INDENT, "<INDENT>");
            }

            if (spaces < lastIndent) {
                lastIndent = spaces;
                return new org.antlr.v4.runtime.CommonToken(DEDENT, "<DEDENT>");
            }
        }

        return token;
    }
}

INDENT  : '<INDENT>';
DEDENT  : '<DEDENT>';


// -------- KEYWORDS --------
PRODUCT : 'product';
ADD     : 'add';
LIST    : 'list';
SHOW    : 'show';
DELETE  : 'delete';
PRODUCTS: 'products';


/* ===== Python Keywords ===== */

IF      : 'if';
FOR     : 'for';
WHILE   : 'while';
ELSE    : 'else';
IN      : 'in';
PRINT   : 'print';
TRUE    : 'True';
FALSE   : 'False';
NONE    : 'None';

/* =====================================================
 *                   JINJA2 TOKENS
 * ===================================================== */

/* Expressions {{ ... }} */
JINJA_EXPR_OPEN   : '{{';
JINJA_EXPR_CLOSE  : '}}';

/* Statements {% ... %} */
JINJA_STMT_OPEN   : '{%';
JINJA_STMT_CLOSE  : '%}';

///* Jinja keywords */
//JINJA_IF          : 'if';
//JINJA_ENDIF       : 'endif';
//JINJA_FOR         : 'for';
//JINJA_ENDFOR      : 'endfor';
//JINJA_ELSE        : 'else';

/* =====================================================
 *                   HTML TOKENS
 * ===================================================== */

HTML_DOCTYPE
    : '<!DOCTYPE' .*? '>'
    ;

HTML_OPEN_TAG
    : '<' [a-zA-Z][a-zA-Z0-9]*
    ;

HTML_CLOSE_TAG
    : '</' [a-zA-Z][a-zA-Z0-9]* '>'
    ;

HTML_TAG_END
    : '>'
    ;

HTML_SELF_CLOSE
    : '/>'
    ;

HTML_ATTR_NAME
    : [a-zA-Z_:][a-zA-Z0-9_:\\-]*
    ;

HTML_ATTR_EQ
    : '='
    ;

HTML_ATTR_VALUE
    : '"' .*? '"'
    | '\'' .*? '\''
    ;

HTML_TEXT
    : ~[<]+
    ;

/* =====================================================
 *                   CSS TOKENS
 * ===================================================== */

CSS_SELECTOR
    : [.#]?[a-zA-Z_][a-zA-Z0-9_-]*
    ;

CSS_LBRACE
    : '{'
    ;

CSS_RBRACE
    : '}'
    ;

CSS_COLON
    : ':'
    ;

CSS_SEMI
    : ';'
    ;

CSS_VALUE
    : [a-zA-Z0-9#.%_-]+
    ;


/* ===== Operators ===== */

ASSIGN  : '=';
PLUS    : '+';
MINUS   : '-';
STAR    : '*';
SLASH   : '/';

EQ      : '==';
NEQ     : '!=';
LT      : '<';
GT      : '>';
LTE     : '<=';
GTE     : '>=';

/* ===== Symbols ===== */

LPAREN  : '(';
RPAREN  : ')';
COLON   : ':';

/* ===== Literals ===== */

INT     : [0-9]+;
FLOAT   : [0-9]+ '.' [0-9]+;
//STRING  : '"' .*? '"' | '\'' .*? '\'';

// -------- FIELD NAMES --------
NAME    : 'name';
PRICE   : 'price';
IMAGE   : 'image';
IDFIELD : 'id';   // لاحظ: سميناه IDFIELD حتى لا يتعارض مع ID

// -------- TOKENS --------
ID      : [a-zA-Z_][a-zA-Z0-9_]* ;
STRING  : '"' (~["\\] | '\\' .)* '"' ;
NUMBER  : [0-9]+ ('.' [0-9]+)? ;

COMMA   : ',' ;
SEMI    : ';' ;
LBRACE  : '{' ;
RBRACE  : '}' ;

// -------- SKIPPED --------
LINE_COMMENT : '//' ~[\r\n]* -> skip ;
PY_COMMENT   : '#'  ~[\r\n]* -> skip ;
HTML_COMMENT : '<!--' .*? '-->' -> skip ;
WS      : [ \t]+ -> skip ;
NEWLINE   : '\r'? '\n';
