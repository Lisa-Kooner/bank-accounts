import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;


public class Main {

	private static ArrayList<Compte> liste = new ArrayList<>();
	
	public static void main(String[] args) {
		recupererComptes(); //appel de la méthode de la désérialisation
		
		Scanner input = new Scanner(System.in);
		int option;	
		
		//Utilisation de la boucle do-while, pour le programme s'execute au moins une fois
		do {
			System.out.println("\nVeuillez choisir une des options suivantes :");
			System.out.println("1. Créer un compte et le mettre dans la liste.\n2. Créditer une somme d'argent "
					+ "dans un compte.\n3. Débiter une somme d'argent dans un compte.\n4. Transférer une somme "
					+ "d'argent d'un compte vers un autre compte." + "\n5. Afficher les informations de toutes "
					+ "les comptes.\n6. Quitter le programme.");
			option = input.nextInt();
			input.nextLine();
			
			//Création d'un nouveau compte bancaire, si l'option choisie par l'utilisateur est égale à "1"
			if(option ==1) {				
				System.out.println("\nEntrez le nom du client :");
				String nom = input.nextLine();
				System.out.println("Entrez le prénom du client :");
				String prenom = input.nextLine();
				System.out.println("Créer un code PIN pour le compte, à 4 chiffres :"); 
				String code = input.nextLine();							
				
				//Boucle for pour vérifier si le code, écrit par l'utilisation, existe déjà
				for(Compte c : liste) {
					while(c.getCode().equals(code)) {
						if(c.getCode().equals(code)) {
							System.out.println("Entrez un autre code s'il-vous-plaît :");;
							code = input.nextLine();
						}
					}
				}
				
				System.out.println("Entrer le montant d'argent : ");
				float solde = input.nextFloat();
				System.out.println("MESSAGE : Le compte a été créé avec succès! Il faut que vous sachiez que "
						+ "\nle découvert maximal autorisé est de 800 $ et le débit maximal autorisé est de 1000 $.");
				liste.add(new Compte(nom, prenom, code, solde)); //ajout d'un compte bancaire dans la liste des comptes
			}
			
			//Ajout d'un montant d'argent à un compte, si l'option choisie par l'utilisateur est égale à "2"
			if(option ==2) {
				System.out.println("\nEntrez le code PIN du compte :");
				String code = input.nextLine();
				System.out.println("Quel est le montant d'argent que vous voulez ajouter à ce compte ?");
				float montantACrediter = input.nextFloat();
				
				for(Compte c : liste) {
					if(c.getCode().equals(code)) {
						c.crediter(montantACrediter, true);
					}
				}
			}
			
			//Retirer un montant d'argent d'un compte, si l'option choisie par l'utilisateur est égale à "3"
			if(option ==3) {
				System.out.println("\nEntrez le code PIN du compte :");
				String code = input.nextLine();
				System.out.println("Quel est le montant d'argent que vous voulez enlever de ce compte ?");
				float montantADebiter = input.nextFloat();
				
				for(Compte c : liste) {
					if(c.getCode().equals(code)) {
						c.debiter(montantADebiter, true);
					}
				}
			}
			
			//Transfert d'argent d'un compte vers un autre compte, si l'option choisie par l'utilisateur est égale à "4"
			if(option ==4){
				System.out.println("\nEntrez le code PIN du compte, depuis lequel, vous voulez enlever le montant d'argent :");
				String code1 = input.nextLine();
				System.out.println("Entrez le code PIN du compte, auquel vous voulez ajouter le montant d'argent :");
				String code2 = input.nextLine();
				System.out.println("Quel est le montant d'argent que vous voulez transférer :");
				float montantATransferer = input.nextFloat();
				
				for(Compte c : liste) {
					if(c.getCode().equals(code1)) {
						c.debiter(montantATransferer, false);
					}
					if(c.getCode().equals(code2)) {
						c.crediter(montantATransferer, false);
					}
				}
				System.out.println("MESSAGE : Le montant d'argent a été transféré avec succès!");
			}
			
			//Affichage des informations des comptes créés, si l'option choisie par l'utilisateur est égale à "5"
			if(option ==5) {
				System.out.printf("\n%-10s%-10s%-10s%-10s%-20s\n", "#Compte", "PIN", "Nom", "Prénom", "Argent ($)");
				for(Compte c : liste) {
						System.out.println(c);
				}
			}

		} while(option != 6); //la boucle s'excéute à mesure que l'option choisie par l'utilisation n'est pas égale à 6
		//Si l'utilisation choisi l'option 6, alors il y l'enregistrement des données dans un fichier texte puis on quitte.
		enregistrerComptes();  //appel de la méthode de la séréalisation
		System.exit(0); 	//quitter le programme
	}
	
	//Méthode de type void, qui permet de récupérer les objets contenus dans le fichier texte (Désérialisation)
	public static void recupererComptes() {
		ObjectInputStream input = null;  //initialisation du variable
		//Ouverture du fichier
		try {
			FileInputStream fis = new FileInputStream("comptes.txt");
			input = new ObjectInputStream(fis);
			liste = (ArrayList<Compte>) input.readObject();
		} 
		//Capturer les erreurs lors de la manipulation du fichier texte
		catch (EOFException e) {
			System.out.println("Bienvenue au programme des comptes bancaires !");
		} 
		catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
		}
		//Fermeture du fichier
		finally {
			if(input != null) {
				try {
					input.close();
				} 
				catch (IOException e) {
					System.err.println("Erreur à fermer le fichier.");
				}
			}
		}
	}
	
	//Méthode de type void, qui permet de sauvegarder les objets dans le fichier texte (Sérialisation)
	public static void enregistrerComptes() {
		ObjectOutputStream output = null;	//initialisation du variable
		//Ouverture du fichier
		try {
			FileOutputStream fos = new FileOutputStream("comptes.txt");
			output = new ObjectOutputStream(fos);
			output.writeObject(liste);
		} 
		//Capturer les erreurs lors de la manipulation du fichier texte
		catch (IOException e) {
			e.printStackTrace();
		} 
		//Fermeture du fichier
		finally {
			if (output != null) {
				try {
					output.close();
				} 
				catch (IOException e) {
					System.err.println("Erreur à fermer le fichier. Le programme se termine.");
				}
			}
		}
	}
}