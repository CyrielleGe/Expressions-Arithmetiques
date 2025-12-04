package pobj.expr;

/**
 * TME 7 : Classe qui définit des expressions de test
 */
public class Question4 {
	
	public static Expression e1() {
		Add add = new Add(new Constant(2), new Constant(3));
		Mult mult = new Mult(add, new Constant(4));
		return mult;
	}
	
	public static Expression e2() {
		Add addl = new Add(new Var("x"), new Constant(3));
		Add addr = new Add(new Var("x"), new Constant(4));
		return new Mult(addl, addr);
	}
	
	public static Expression e3() {
		Add addl = new Add(new Var("x"), new Constant(10));
		Add addr = new Add(new Var("y"), new Constant(-8));
		return new Mult(addl, addr);
	}
}
