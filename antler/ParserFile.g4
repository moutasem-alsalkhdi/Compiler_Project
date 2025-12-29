parser grammar ParserFile;

options {
    tokenVocab = LexerFile;
}

/* =====================================================
 *                     PROGRAM
 * ===================================================== */

program
    : statement* EOF                        #programNode
    ;

/* =====================================================
 *                   STATEMENTS
 * ===================================================== */

statement
    : commandStmt                           #commandStatement
    | pythonStmt                            #pythonStatement
    | jinjaStmt                             #jinjaStatement
    | htmlStmt                              #htmlStatement
    ;

/* =====================================================
 *                PROJECT COMMANDS
 * ===================================================== */

commandStmt
    : addStmt                               #addCommand
    | deleteStmt                            #deleteCommand
    | listStmt                              #listCommand
    | showStmt                              #showCommand
    ;

addStmt
    : ADD PRODUCT LBRACE fieldList RBRACE   #addStatement
    ;

deleteStmt
    : DELETE PRODUCT ID                    #deleteStatement
    ;

listStmt
    : LIST PRODUCTS                        #listStatement
    ;

showStmt
    : SHOW PRODUCT ID                      #showStatement
    ;

fieldList
    : field (COMMA field)*                 #fieldList1
    ;

field
    : ID ASSIGN value                      #field1
    ;

value
    : STRING                               #stringValue
    | NUMBER                               #numberValue
    | ID                                   #idValue
    ;

/* =====================================================
 *                  PYTHON (SIMPLIFIED)
 * ===================================================== */

pythonStmt
    : IF expr COLON NEWLINE INDENT pythonStmt+ DEDENT
                                            #ifPythonStmt
    | PRINT LPAREN expr RPAREN              #printPythonStmt
    | assignment                            #assignPythonStmt
    ;

assignment
    : ID ASSIGN expr                       #assignment1
    ;

expr
    : expr op=(PLUS|MINUS|STAR|SLASH) expr #binaryExpr
    | NUMBER                               #numberExpr
    | STRING                               #stringExpr
    | ID                                   #idExpr
    ;

/* =====================================================
 *                    JINJA
 * ===================================================== */

jinjaStmt
    : JINJA_EXPR_OPEN expr JINJA_EXPR_CLOSE
                                            #jinjaExprStmt
    | JINJA_STMT_OPEN jinjaControl JINJA_STMT_CLOSE
                                            #jinjaCtrlStmt
    ;

jinjaControl
    : IF expr                              #jinjaIf
    | FOR ID IN expr                       #jinjaFor
    ;

/* =====================================================
 *                     HTML
 * ===================================================== */

htmlStmt
    : HTML_OPEN_TAG HTML_TAG_END htmlStmt* HTML_CLOSE_TAG
                                            #htmlTagStmt
    | HTML_TEXT                            #htmlTextStmt
    ;
