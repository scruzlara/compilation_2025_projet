package Bind;

import Algo.AST;
import Algo.Visitor;

public class Binder extends Visitor<Void> {

	private Environment<AST.VariableDeclaration> variables;
	private Environment<AST.FunctionDeclaration> functions;

	// TODO

	public static void bind(AST.Node n) throws AlgoError.LocationError {
		// TODO Remove this line and uncomment
		throw new UnsupportedOperationException();

		// Binder binder = new Binder();
		// binder.visit(n);
	}

	private Binder() {
		this.variables = new Environment<AST.VariableDeclaration>();
		this.functions = new Environment<AST.FunctionDeclaration>();
	}

	// TODO
}
