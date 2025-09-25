package Typecheck;

import Algo.AST;
import Algo.Visitor;

public class Typechecker extends Visitor<AST.TypeNode> {

	public static void typecheck(AST.Node n) throws AlgoError.LocationError {
		// TODO Remove this line and uncomment
		throw new UnsupportedOperationException();

		// Typechecker typechecker = new Typechecker();
		// typechecker.visit(n);
	}

	private Typechecker() { }

	// TODO
}
