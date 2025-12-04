package pobj.expr;

/**
 * TME 8 : Classe pour la composition de visiteurs 
 * Permet de chaîner des opérations comme la dérivation suivie de la simplification 
 */
public class Question13 {
	/**
	 * Calcule la compostion des deux visiteurs g puis f sur l'expression e
	 * Le visiteur g est appliqué en premier et doit retourner une Expression que le visiteur f visite ensuite
	 * @param <T> Type de retour final du visiteur f
	 * @param f Visiteur appliqué en second
	 * @param g Visiteur appliqué en premier
	 * @param e Expression initiale
	 * @return Le résultat simplifié, de type T
	 */
	public static <T> T compose(IVisitor<T> f, IVisitor<Expression> g, Expression e) {
		Expression res_inter = e.accept(g);
		return res_inter.accept(f);
	}
}
