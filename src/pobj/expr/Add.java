package pobj.expr;

public class Add extends BinOp {
	
	public Add(Expression l, Expression r) {
		super(l, r);
	}
	
	@Override
	public String toString() {
		return "( " + getLeft() + " + " + getRight() + " )";
	}
	
	@Override
	public int eval() {
		if(getLeft() instanceof BinOp || getRight() instanceof BinOp) {
			return eval();
		}
		
	}
}
