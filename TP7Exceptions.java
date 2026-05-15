package tp7;


public class TP7Exceptions {

 
 // Partie 1 : Gestion paiement
 
 public static double effectuerPaiement(double montant, double solde) {

     if (montant <= 0) {
         throw new IllegalArgumentException("Le montant doit être supérieur à zéro");
     }

     if (montant > solde) {
         throw new ArithmeticException("Solde insuffisant");
     }

     return solde - montant;
 }

 // Partie 2 : Gestion locale
 
 public static double lireMontantLocal(String valeur) {

     try {

         double montant = Double.parseDouble(valeur);

         if (montant < 0) {
             throw new IllegalArgumentException("Montant négatif interdit");
         }

         return montant;

     } catch (NumberFormatException e) {

         System.out.println("Erreur : valeur non numérique");

     } catch (IllegalArgumentException e) {

         System.out.println("Erreur : " + e.getMessage());
     }

     return 0;
 }

 
 // Partie 3 : Propagation

 public static double lireMontant(String valeur)
         throws NumberFormatException, IllegalArgumentException {

     double montant = Double.parseDouble(valeur);

     if (montant < 0) {
         throw new IllegalArgumentException("Montant négatif interdit");
     }

     return montant;
 }

 
 // Partie 4 : Tableau
 
 public static double lireTransaction(double[] tab, int index) {

     return tab[index];
 }

 