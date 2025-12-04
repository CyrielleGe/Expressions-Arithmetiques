package pobj.expr;

/**
 * TME 7 : Représente une variable (par son nom String) dans l'arbre d'expression
 */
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
	
	/**
	 * Lève une exception car l'évaluation n'est pas possible sans environnement
	 */
	@Override
	public int eval() {
		throw new UnsupportedOperationException("Contient des variables");
	}
	
	@Override
	public<T> T accept(IVisitor<T> visitor) {
		return visitor.visit(this);
	}
}
