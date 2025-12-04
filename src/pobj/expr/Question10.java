package pobj.expr;

/**
 * TME 8 : Classe qui vérifie si une expression est constante et si elle vaut toujours 0 ou 1
 */
public class Question10 {
	
	/**
	 * Indique si l'arbre d'expression est constant (ne contient aucune variable)
	 * @param e 
	 * @return Retourne true si e est un arbre d'expression constant, false sinon 
	 */
	public static boolean isConstant(Expression e) {
		VisitorConstant visitor = new VisitorConstant();
		return e.accept(visitor);
	}
	
	// retourne la valeur d'une expression constante
	// signale une exception si l'expression n'est pas constante
	public static int evalConstantExpression(Expression e) {
		if(!isConstant(e)) {
			throw new UnsupportedOperationException("L'expression n'est pas constante et ne peut pas être évaluée.");
		}
		VisitorEval visitor = new VisitorEval();
		return e.accept(visitor);
	}
}
