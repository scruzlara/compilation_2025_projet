package Translate;

import java.util.ArrayList;
import java.util.List;

import SAlgo.AST.Instruction;

public abstract class Translator {

	public static SAlgo.AST.Program translate(Algo.AST.Algo n) throws AlgoError.LocationError {
		// TODO Remove this line and uncomment
		throw new UnsupportedOperationException();

		// return TranslateAlgo.translate(n);
	}

	private static class TranslateAlgo extends Algo.Visitor<SAlgo.AST.Program> {

		private static SAlgo.AST.Program translate(Algo.AST.Algo n) throws AlgoError.LocationError {
			TranslateAlgo translator = new TranslateAlgo();

			return translator.visit(n);
		}

		@Override
		protected SAlgo.AST.Program visit(Algo.AST.Algo n) throws AlgoError.LocationError {
			List<SAlgo.AST.Function> functions = new ArrayList<SAlgo.AST.Function>();

			for (Algo.AST.FunctionDeclaration function : n.functions) {
				// TODO
			}

			return new SAlgo.AST.Program(functions);
		}
	}

	// TODO
}
