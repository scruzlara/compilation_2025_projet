package Drive;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

import Algo.AST;

public class Driver {

	public static void drive(String[] args) throws Exception {
		try {
			String input_file = null;
			String output_file = null;

			for (int i = 0 ; i < args.length ; i++) {
				String arg = args[i];

				if (arg.equals("-o")) {
					i++;
					if (i < args.length) {
						arg = args[i];
						if (output_file == null) {
							output_file = arg;
						} else {
							throw new Errors.OptionUsedTwice("-o");
						}
					}
					else {
						throw new Errors.OptionMissingArgument("-o");
					}
				} else if (arg.startsWith("-")) {
					throw new Errors.InvalidOption(arg);
				} else {
					if (input_file == null) {
						input_file = arg;
					} else {
						throw new Errors.MultipleInputFiles();
					}
				}
			}

			if (input_file == null) {
				throw new Errors.MissingInputFile();
			}

			// Step 1
			Parse.AlgoLexer lexer;
			try {
				lexer = new Parse.AlgoLexer(CharStreams.fromFileName(input_file));
			} catch (IOException e) {
				throw new Errors.CantOpenFile(input_file);
			}
			CommonTokenStream tokens = new CommonTokenStream(lexer);
			Parse.AlgoParser parser = new Parse.AlgoParser(tokens);

			ParseTree tree = parser.algo();

			// Uncomment to print the CST for testing
			// System.out.println(tree.toStringTree(parser));

			// Step 2
			AST.Algo ast = Parse.ASTBuilder.build(tree);

			// Uncomment to print the AST for testing
			// System.out.println(ast);

			// Step 3
			Bind.Binder.bind(ast);

			// Step 4
			Typecheck.Typechecker.typecheck(ast);

			// Step 5
			SAlgo.AST.Program program = Translate.Translator.translate(ast);

			BufferedWriter writer;

			if (output_file == null) {
				writer = new BufferedWriter(new OutputStreamWriter(System.out));
			} else {
				try {
					writer = new BufferedWriter(new FileWriter(output_file));
				} catch (IOException e) {
					throw new Errors.CantOpenFile(output_file);
				}
			} 

			writer.write(program.toString());

			writer.close();

		} catch (AlgoError.Error e) {
			System.err.println(e);
			System.exit(1);
		}
	}
}
