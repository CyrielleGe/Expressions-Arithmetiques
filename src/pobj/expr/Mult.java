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
	
	@Override
	public<T> T accept(IVisitor<T> visitor) {
		return visitor.visit(this);
	}
}
