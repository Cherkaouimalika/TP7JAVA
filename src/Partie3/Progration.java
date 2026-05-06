package Partie3;

public class Progration {
 public static double LireMontant(String valu) throws NumberFormatException, IllegalArgumentException{
	double montant=Double.parseDouble("123");
	  if(montant  < 0) {
		throw new IllegalArgumentException("montant introuvable");
		}
	
	  return montant;
	
	}

}
