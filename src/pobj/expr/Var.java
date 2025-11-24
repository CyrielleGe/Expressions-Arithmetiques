package pobj.expr;

public class Var implements Expression {
	private final String nom;
	
	public Var(String s) {
		nom = s;
	}
	
	public String getName() {
		return nom;
	}
	
	@Override
	public boolean equals(Object o) {
		if(this == o) return true;
		if(!(o instanceof Var)) return false;
		Var v = (Var) o;
		return v.nom == nom;
	}
	
	@Override
	public String toString() {
		return nom;
	}
	
	@Override
	public int eval() {
		throw new UnsupportedOperationException("Contient des variables");
	}
	
	@Override
	public<T> T accept(IVisitor<T> visitor) {
		return visitor.visit(this);
	}
}
