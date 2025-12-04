package pobj.expr;

/**
 * TME 8 : Visiteur pour déterminer si une expression est constante (retourne Boolean)
 */
public class VisitorConstant implements IVisitor<Boolean> {

	@Override
	public Boolean visit(Constant c) {
		return true;
	}

	/**
	 * L'expression est constante ssi les deux sous-expressions le sont
	 */
	@Override
	public Boolean visit(Add e) {
		return e.getLeft().accept(this) && e.getRight().accept(this);
	}

	/**
	 * L'expression est constante ssi les deux sous-expressions le sont
	 */
	@Override
	public Boolean visit(Mult e) {
		return e.getLeft().accept(this) && e.getRight().accept(this);
	}

	@Override
	public Boolean visit(Var v) {
		return false;
	}

}
