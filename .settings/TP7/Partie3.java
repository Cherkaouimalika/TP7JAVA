package TP7;

public class Partie3 {
public  double LireMontant(String valeur)throws NumberFormatException,IllegalArgumentException{
	double montant = Double.parseDouble(valeur);
	if(montant < 0) {
		throw new IllegalArgumentException("le montant introuvable");
	}
	return montant;
	}
}

