package pobj.expr;

/**
 * TME 7 : Représente une constante entière dans l'arbre d'expression
 * Implémente l'évaluation et la prise en charge du Visiteur
 */
public class Constant implements Expression {
	private int value;
	
	public Constant(int v) {
		value = v;
	}
	
	public Constant() {
		value = 0;
	}
	
	public int getValue() {
		return value;
	}
	
	@Override
	public String toString() {
		return "" + value;
	}
	
	@Override
	public boolean equals(Object o) {
		if(o == this) return true;
		if(!(o instanceof Constant)) return false;
		Constant c = (Constant) o;
		return c.value == value;
	}
	
	@Override
	public int eval() {
		return value;
	}
	
	@Override
	public<T> T accept(IVisitor<T> visitor) {
		return visitor.visit(this);
	}
}
