package Print;

import SAlgo.AST;
import SAlgo.Visitor;

public class SAlgoPrinter extends Visitor<String> {

	private SAlgoPrinter() { }

	public static String print(AST.Node n) {
		// TODO Remove this line and uncomment
		throw new UnsupportedOperationException();

		// SAlgoPrinter printer = new SAlgoPrinter();
		// return printer.visit(n);
	}

	protected String visit(AST.Program n) {
		String res = "";

		for (AST.Function function : n.functions) {
			res += visit(function) + "\n";
		}

		return res;
	}

	// TODO
}
