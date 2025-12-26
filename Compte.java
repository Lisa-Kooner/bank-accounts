import java.io.Serializable;

public class Compte implements Serializable {
	
	// Propriétés de la classe Compte
	private static int count = 0;
	private int numeroCompte;
	private String code;
	private String nom;
	private String prenom;
	private float solde = 0;
	private float decouvertMax = 800;
	private float debitMax = 1000;
	
	//Constructeur vide par défaut, pour que les objets soient sérialisables
	public Compte(){}
	
	//Constructeur de la classe, ayant les informations d'un compte bancaire en tant que paramètres
	public Compte(String nom, String prenom, String code, float solde){ 		
		this.nom = nom;
		this.prenom = prenom;
		this.code = code;
		this.solde = solde;
		this.numeroCompte = ++count; //incrémente le numéro de compte par un, à chaque fois qu'un compte est créé
	}
	
	//Méthodes get() pour les propriétés de la classe
	public int getNumeroCompte() {
		return numeroCompte;
	}
	
	public String getCode() {
		return code;
	}
	
	public String getNom() {
		return nom;
	}
	
	public String getPrenom() {
		return prenom;
	}
	public float getSolde() {
		return solde;
	}
	public float getDecouvertMax() {
		return decouvertMax;
	}
	public float getDebitMax() {
		return debitMax;
	}

	//Méthodes set() pour les propriétés de la classe
	public void setNumeroCompte(int numeroCompte) {
		this.numeroCompte = numeroCompte;
	}
		
	public void setCode(String code) {
		this.code = code;
	}
		
	public void setNom(String nom) {
		this.nom = nom;
	}
	
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	public void setSolde(float solde) {
		this.solde = solde;
		}

	public void setDecouvertMax(float decouvertMax) {
		this.decouvertMax = decouvertMax;
	}
	public void setDebitMax(float debitMax) {
		this.debitMax = debitMax;
	}
	
	//Méthode de type void, qui permet d'ajouter un montant d'argent à un compte bancaire
	public void crediter(float montantACrediter, boolean afficherMessage) {
		
		if (montantACrediter > 0) {		//condition imposée pour ajouter l'argent
			solde += montantACrediter;
			if(afficherMessage) {	//ceci permet d'afficher le message que lorsqu'il y a un ajout d'argent
				System.out.println("MESSAGE : Le montant d'argent a été ajouté au compte avec succès!");
			}
		}
		else {		//message pour l'utilisateur afin qu'il écrit un montant valide
			System.out.println("ATTENTION : Il faut que vous ajouter un montant positif au compte. Essayez encore.");
		}
	}
	
	//Méthode de type void, qui permet d'enlever un montant d'argent d'un compte bancaire
	public void debiter(float montantADebiter, boolean afficherMessage) {
		
		//Conditions imposées pour enlever l'argent
		if(montantADebiter > 0 && montantADebiter <= debitMax && (solde-montantADebiter) >= -decouvertMax) {
			solde -= montantADebiter;
			if(afficherMessage) {  	//ceci permet d'afficher le message que lorsqu'on retire l'argent
			 System.out.println("MESSAGE : Le montant d'argent a été retiré du compte avec succès!");
			}
		}
		 
		//Messages précis pour l'utilisateur afin qu'il écrit un montant valide, en fonction de l'erreur commise
		else if ((solde-montantADebiter) < -decouvertMax){
			System.out.println("ATTENTION : En faisant ce débit, le montant d'argent resté dans le compte serait "
					+ "\ninférieur à -800$, qui est la limite imposée par le découvert maximal. Donc, essayez "
					+ "\nd'enlever un montant d'argent tout en respectant le découvert maximal.");
		}
		else if (montantADebiter > debitMax){
			System.out.println("ATTENTION : Ceci dépasse la limite imposée par le débit maximal autorisé. Essayez "
					+ "d'enlever \nun montant d'argent tout en respectant le débit maximal, qui est de 1000$.");
		}
		else {
			System.out.println("ATTENTION : Il faut que vous enlever un montant positif du compte. Essayez encore.");
		}
	}
	
	// Méthode toString() pour retourner les informations d'un compte bancaire
	@Override
	public String toString() {
		return String.format("%-10d%-10s%-10s%-10s%-20.2f", numeroCompte, code, nom, prenom, solde);
	}
}
