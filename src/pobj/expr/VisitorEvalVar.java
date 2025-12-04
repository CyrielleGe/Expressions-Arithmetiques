package pobj.expr;

import java.util.*;

/**
 * TME 8 : Visiteur d'évaluation d'une expression avec variables (retourne Integer)
 */
public class VisitorEvalVar extends VisitorEval {
	private Map<String,Integer> map;
	
	public VisitorEvalVar(Map<String,Integer> map) {
		this.map = map;
	}
	
	/**
	 * Surcharge pour utiliser un Map (environnement) et éviter les exceptions
	 */
	@Override
	public Integer visit(Var v) {
		return map.get(v.getName());
	}
}
