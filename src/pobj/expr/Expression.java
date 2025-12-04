package pobj.expr;

/**
 * TME 7 : Interface principale pour toutes les expressions arithmétiques
 * Elle définit l'évaluation sans variable (eval()) et la prise en charge du motif Visiteur (accept())
 */
public interface Expression {
	
	int eval();
	
	public<T> T accept(IVisitor<T> visitor);
}
