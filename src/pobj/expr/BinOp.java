package pobj.expr;

/**
 * TME 7 : Classe abstraite pour les opérations binaires (Add et Mult)
 * Elle stocke les deux sous-expression gauche et droite
 */
public abstract class BinOp implements Expression {
	private final Expression left;
	private final Expression right;
	
	public BinOp(Expression l, Expression r) {
		left = l;
		right = r;
	}
	
	public Expression getLeft() {
		return left;
	}
	
	public Expression getRight() {
		return right;
	}
}
