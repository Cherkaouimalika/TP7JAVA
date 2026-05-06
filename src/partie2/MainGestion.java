package partie2;

public class MainGestion {
	public static void main(String[] args) {
	
	double montant =GestionException.LireMontant("888");
		System.out.println(montant);
	
		double montant1 =GestionException.LireMontant("856");
		System.out.println(montant1);
		
		double montant2 =GestionException.LireMontant("DF");
		System.out.println(montant2);
	}
}
