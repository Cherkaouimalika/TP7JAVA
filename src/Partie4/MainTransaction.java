package Partie4;

public class MainTransaction {

	public static void main(String[] args) {
		try {
			double [] table = { 9.3 , 5.9 ,4.2, 7.3};
			double valeur =Transaction.LireTransaction(table,3);
			System.out.println(+ valeur);
		}
	     catch(ArrayIndexOutOfBoundsException exp) {
	      System.out.println("erreur d'index");
	}
	 catch (NullPointerException exp) {
		System.out.println("erreur de tableau");
	
	}

	}}
