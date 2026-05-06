package Partie1;

public class MainPaiment {
	public static void main(String[] args) {
		Paiment pai = new Paiment();
	    double solde = 5000 ;
		double montant= 660;
				

	try {
		double nouvsolde = pai.effectuerPaiement(montant , solde);
	    System.out.println("paiment en succés");
		System.out.println("le nouveau solde est"+nouvsolde);
		}
		catch (IllegalArgumentException  exp) {
		System.out.println("erreur :" +exp.getMessage());
		}
		catch (IllegalStateException exp) {
		System.out.println("erreur:" + exp.getMessage());
		}
			
		System.out.println("fin de programme ");
	}
}
			
			

	


