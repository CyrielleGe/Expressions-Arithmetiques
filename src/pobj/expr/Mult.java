package pobj.expr;

public class Mult extends BinOp {

	public Mult(Expression l, Expression r) {
		super(l, r);
	}
	
	@Override
	public String toString() {
		return getLeft() + " * " + getRight();
	}
	
	@Override
	public int eval() {
		return getLeft().eval() * getRight().eval();
	}
}
