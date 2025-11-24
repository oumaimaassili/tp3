package metier;
import model.Resultat;

public class Calculatrice implements ICalculatrice {
    @Override
    public double somme(double a, double b) {
        return a + b;
    }

    public Resultat calculerSomme(double a, double b) {
        return new Resultat(a, b, "somme", a + b);
    }
}
