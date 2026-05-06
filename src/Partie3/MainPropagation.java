package Partie3;
public class MainPropagation {

public static void main(String[] args) {
	
		try {
			double montant =Progration.LireMontant("44");
			System.out.println("le montant :"+montant);
		}
	     catch (NumberFormatException exp) {
	    	 System.err.println("erreur numérique");
	     }
		catch(IllegalArgumentException exp ) {
			System.out.println("erreur :" +exp.getMessage());
	     }
	
				
	}

}
