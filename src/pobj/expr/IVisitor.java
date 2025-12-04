package pobj.expr;

/**
 * TME 7 : Interface du motif Visiteur
 * Elle permet de définir des opérations sur les expressions sans modifier les classes Expression
 * @param <T> Type de retour
 */
public interface IVisitor<T> {
    T visit(Constant c);
    T visit(Add e);
    T visit(Mult e);
    T visit(Var v);
}
