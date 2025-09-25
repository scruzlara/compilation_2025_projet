package Parse;

import java.util.List;
import java.util.ArrayList;

import org.antlr.v4.runtime.tree.ParseTree;

import Algo.AST;
import AlgoError.Location;

public class ASTBuilder {

	public static AST.Algo build(ParseTree tree) {
		// TODO Remove this line and uncomment
		throw new UnsupportedOperationException();

		// return BuildAlgo.build(tree);
	}

	private static class BuildAlgo extends AlgoBaseVisitor<AST.Algo> {

		private static AST.Algo build(ParseTree tree) {
			BuildAlgo builder = new BuildAlgo();

			return builder.visit(tree);
		}

		@Override
		public AST.Algo visitAlgo(AlgoParser.AlgoContext ctx) {
			List<AST.FunctionDeclaration> functions = new ArrayList<AST.FunctionDeclaration>();
			for (AlgoParser.FunctionContext function : ctx.function()) {
				functions.add(BuildFunctionDeclaration.build(function));
			}

			return new AST.Algo(new Location(ctx), functions);
		}
	}

	private static class BuildFunctionDeclaration extends AlgoBaseVisitor<AST.FunctionDeclaration> {

		private static AST.FunctionDeclaration build(ParseTree tree) {
			BuildFunctionDeclaration builder = new BuildFunctionDeclaration();

			return builder.visit(tree);
		}

		@Override
		public AST.FunctionDeclaration visitFunction(AlgoParser.FunctionContext ctx) {
			// TODO
			throw new UnsupportedOperationException();
		}
	}

	// TODO
}
