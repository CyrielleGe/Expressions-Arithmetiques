package pobj.expr;

/**
 * TME 8 : Visiteur de simplification symbolique (retourne Expression)
 * Implémente l'évaluation des constantes, des variables, la gestion des éléments neutres (0, 1) et de l'élément absorbant (0)
 */
public class VisitorSimplify implements IVisitor<Expression> {

	@Override
	public Expression visit(Constant c) {
		return c;
	}

	/**
	 * Simplifie une addition
	 * Elément neutre : e + 0 -> e et 0 + e -> e
	 * Evaluation constante : si les deux sous-expressions simplifiées sont constantes, le résultat est évalué en un seul noeud Constant
	 * @param e L'expression Add à visiter
	 * @return Une nouvelle Expression simplifiée
	 */
	@Override
	public Expression visit(Add e) {
		Expression el = e.getLeft().accept(this);
		Expression er = e.getRight().accept(this);
		Constant c0 = new Constant(0);
		
		// Elément neutre : 
		if(el.equals(c0)) return er;
		if(er.equals(c0)) return el;
		
		// Evaluation si expression constante
		Expression res = new Add(el, er);
		if(Question10.isConstant(res)) {
			int val = Question10.evalConstantExpression(res);
			return new Constant(val);
		}
		
		return res;
	}

	/**
	 * Simplifie une multiplication
	 * Elément absorbant : e * 0 -> 0 et 0 * e -> 0
	 * Elément neutre : e * 1 -> e et 1 * e -> e
	 * Evaluation constante : si les deux sous-expressions simplifiées sont constantes, le résultat est évalué en un seul noeud Constant
	 * @param e L'expression Mult à visiter
	 * @return Une nouvelle Expression simplifiée
	 */
	@Override
	public Expression visit(Mult e) {
		Expression el = e.getLeft().accept(this);
		Expression er = e.getRight().accept(this);
		Constant c0 = new Constant(0);
		Constant c1 = new Constant(1);
		
		// Elément absorbant
		if(el.equals(c0) || er.equals(c0)) return c0;
		
		// Elément neutre
		if(el.equals(c1)) return er;
		if(er.equals(c1)) return el;
		
		// Evaluation si expression constante
		Expression res = new Mult(el, er);
		if(Question10.isConstant(res)) {
			int val = Question10.evalConstantExpression(res);
			return new Constant(val);
		}
		
		return res;
	}

	@Override
	public Expression visit(Var v) {
		return v;
	}

}
