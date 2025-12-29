import antler.LexerFile;
import antler.ParserFile;
import ast.ProgramNode;
import visitor.ASTBuilder;
import printer.ASTPrinter;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import java.io.IOException;

public class Main {

    public static void main(String[] args) {

//        if (args.length == 0) {
//            System.out.println("Usage: java Main <input-file>");
//            return;
//        }

        String fileName = "test.prog";

        try {
            // 1️⃣ قراءة الملف كـ CharStream
            CharStream input = CharStreams.fromFileName(fileName);

            // 2️⃣ إنشاء Lexer
            LexerFile lexer = new LexerFile(input);

            // 3️⃣ إنشاء CommonTokenStream من Lexer
            CommonTokenStream tokens = new CommonTokenStream(lexer);

            // 4️⃣ إنشاء Parser من الـ TokenStream
            ParserFile parser = new ParserFile(tokens);

            // 5️⃣ parse القاعدة الرئيسية
            ParserFile.ProgramContext tree = parser.program();

            // 6️⃣ بناء AST
            ASTBuilder builder = new ASTBuilder();
            ProgramNode ast = (ProgramNode) builder.visit(tree);

            // 7️⃣ طباعة AST
            ASTPrinter printer = new ASTPrinter();
            ast.accept(printer);

        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Parsing error: " + e.getMessage());
        }
    }
}