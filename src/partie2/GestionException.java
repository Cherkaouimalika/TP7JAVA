package partie2;

	public class GestionException {

	public static double LireMontant(String valeur) {
		try {
			double montant=Double.parseDouble(valeur);
			if( montant < 0) {
				 throw new IllegalArgumentException(" le montant introuvable");
			}
				 return montant;
			}
				 
			catch (NumberFormatException exp) {
			 System.err.println("erreur numérique");
			
			 return 0;
		 }
		 catch (IllegalArgumentException exp) {
		
		System.out.println("erreur:"+exp.getMessage());
				return 0;
		}
	}
				 
}
