package pobj.expr;

import java.util.*;

/**
 * TME 8 : Classe qui construit des environnements (avec Map) nécessaires à l'évaluation des expressions avec variables
 */
public class Question8 {
	/**
	 * Construit et retourne l'environnement vide (env1)
	 * @return Map<String, Integer> l'environnement vide
	 */
	public static Map<String,Integer> env1() {
		// Crée une nouvelle instance de HashMap vide
		Map<String,Integer> res = new HashMap<String,Integer>();
		return res;
	}
	
	/**
	 * Construit et retourne l'environnement qui associe 10 à "x" et 20 à "y" (env2)
	 * @return Map<String, Integer> l'environnement avec x=10 et y=20
	 */
	public static Map<String,Integer> env2() {
		// Crée une nouvelle instance de HashMap
		Map<String,Integer> res = new HashMap<String,Integer>();
		
		// Ajoute les couples (variable, valeur)
		res.put("x", 10);
		res.put("y", 20);
		
		return res;
	}
	
	/**
	 * Construit et retourne l'environnement qui associe 9 à "z" (env3)
	 * @return Map<String, Integer> l'environnement avec z=9
	 */
	public static Map<String,Integer> env3() {
		// Crée une nouvelle instance de HashMap
		Map<String,Integer> res = new HashMap<String,Integer>();
		
		// Ajoute le couple (variable, valeur)
		res.put("z", 9);
		
		return res;
	}
}
