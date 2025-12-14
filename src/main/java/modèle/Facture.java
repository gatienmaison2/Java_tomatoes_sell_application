package modèle;

public class Facture {

	private String nom;
	private String prenom;
	private String adresse1;
	private String adresse2;
	private String codePostal;
	private String ville;
	private String téléphone;
	private String mail;
	private String moyenPaiement;
	private Panier panier;

	public Facture(String nom, String prenom, String adresse1, String adresse2, String codePostal, String ville,
			String téléphone, String mail, String moyenPaiement, Panier panier) {
		this.nom = nom;
		this.prenom = prenom;
		this.adresse1 = adresse1;
		this.adresse2 = adresse2;
		this.codePostal = codePostal;
		this.ville = ville;
		this.téléphone = téléphone;
		this.mail = mail;
		this.moyenPaiement = moyenPaiement;
		this.panier = panier;
	}

	public String getNom() {
		return this.nom;
	}

	public String getPrenom() {
		return this.prenom;
	}

	public String getAdresse1() {
		return this.adresse1;
	}

	public String getAdresse2() {
		return this.adresse2;
	}

	public String getCodePostal() {
		return this.codePostal;
	}

	public String getVille() {
		return this.ville;
	}

	public String getTéléphone() {
		return this.téléphone;
	}

	public String getMail() {
		return this.mail;
	}

	public String getMoyenPaiement() {
		return this.moyenPaiement;
	}

	public Panier getPanier() {
		return this.panier;
	}
}
