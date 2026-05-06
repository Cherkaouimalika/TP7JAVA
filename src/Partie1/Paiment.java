package Partie1;

public class Paiment {

public  double  effectuerPaiement(double montant,double solde) {
	if (montant<=0) {
		
	throw new IllegalArgumentException("le montant n'est pas logique");
  }
	if (montant > solde) {
	  throw new IllegalStateException("solde insuffisant");
	}
		
		return solde=solde-montant;
	}
	
}

