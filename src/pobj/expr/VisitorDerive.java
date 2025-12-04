package pobj.expr;

/**
 * TME 8 : Visiteur de dérivation par rapport à une variable donnée (retourne Expression)
 */
public class VisitorDerive implements IVisitor<Expression> {
	private final Var x;
	private final Constant c0 = new Constant(0);
	private final Constant c1 = new Constant(1);
	
	public VisitorDerive(Var variable) {
		x = variable;
	}

	/**
	 * Dérive une constante
	 * Règle : (c)' = 0
	 * @param c La constante à dériver
	 * @return La constante 0
	 */
	@Override
	public Expression visit(Constant c) {
		return c0;
	}

	/**
	 * Dérive une addition
	 * Règle : (el + er)' = (el)' + (er)'
	 * @param e L'addition à dériver
	 * @return Une nouvelle addition des dérivées des opérandes
	 */
	@Override
	public Expression visit(Add e) {
		Expression el = e.getLeft().accept(this);
		Expression er = e.getRight().accept(this);
		return new Add(el, er);
	}

	/**
	 * Dérive une multiplication
	 * Règle : (el * er)' = (el * (er)') + ((el)' + er)
	 * @param La multiplication à dériver
	 * @return Une nouvelle addition des deux termes de la règle
	 */
	@Override
	public Expression visit(Mult e) {
		Expression el = e.getLeft();
		Expression el_derive = e.getLeft().accept(this);
		Expression er = e.getRight();
		Expression er_derive = e.getRight().accept(this);
		
		Mult ml = new Mult(el, er_derive);
		Mult mr = new Mult(el_derive, er);
		
		return new Add(ml, mr);
	}

	/**
	 * Dérive une variable
	 * Règle : (v)' = 1 si v = x, (v)' = 0 sinon
	 */
	@Override
	public Expression visit(Var v) {
		if(v.equals(x)) return c1;
		return c0;
	}

}
