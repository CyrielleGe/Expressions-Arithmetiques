package pobj.expr;

/**
 * TME 7 : Visiteur d'évaluation d'une expression constante (retourne Integer)
 */
public class VisitorEval implements IVisitor<Integer> {

	@Override
	public Integer visit(Constant c) {
		return c.getValue();
	}

	@Override
	public Integer visit(Add e) {
		return e.getLeft().accept(this) + e.getRight().accept(this);
	}

	@Override
	public Integer visit(Mult e) {
		return e.getLeft().accept(this) * e.getRight().accept(this);
	}

	/**
	 * Lève une exception si une variable est rencontrée
	 */
	@Override
	public Integer visit(Var v) {
		throw new UnsupportedOperationException("Un visiteur rencontre une instance de Var");
	}

}
