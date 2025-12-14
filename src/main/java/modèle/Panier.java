package modèle;

import java.util.LinkedList;
import java.util.List;

public class Panier {

	private Tomates ListeTomates = OutilsBaseDonneesTomates
			.générationBaseDeTomates(".\\src\\main\\resources\\data\\tomates.json");
	private List<LigneCommande> lignes;
	private float sous_total;

	public Panier() {
		this.lignes = new LinkedList<LigneCommande>();
		this.sous_total = 0.0F;
	}

	public List<LigneCommande> getLignes() {
		return this.lignes;
	}

	public void addLigneCommande(LigneCommande ligne) {
		this.lignes.add(ligne);
	}

	public void editLigneCommande(Tomate t, float value) {
		for (LigneCommande ligne : this.lignes) {
			if (t.getDésignation().equals(ligne.getTomate().getDésignation())) {
				ligne.setQuantite(ligne.getQuantite() + value);
			}
		}
		this.recalculerPanier();
	}

	public float getSousTotal() {
		return this.sous_total;
	}

	public float getPrixTotal() {
		if (this.getSousTotal() != 0.0F) {
			return this.getSousTotal() + 5.50F;
		}
		return 0.0F;
	}

	public boolean estTomatePresent(Tomate t) {
		for (LigneCommande ligne : this.lignes) {
			if (t.getDésignation().equals(ligne.getTomate().getDésignation())) {
				return true;
			}
		}
		return false;
	}

	public void faireVidagePanier() {
		this.ListeTomates = OutilsBaseDonneesTomates.générationBaseDeTomates("src/main/resources/data/tomates.json");
		for (LigneCommande ligne : this.lignes) {
			this.ListeTomates.getTomate(ligne.getTomate().getDésignation())
					.setStock((this.ListeTomates.getTomate(ligne.getTomate().getDésignation()).getStock()
							+ Math.round(ligne.getQuantite())));
		}
		OutilsBaseDonneesTomates.sauvegarderBaseDeTomates(this.ListeTomates, "src/main/resources/data/tomates.json");
		this.lignes.clear();
		this.sous_total = 0.0F;
	}

	public void recalculerPanier() {
		this.sous_total = 0.0F;
		for (LigneCommande ligne : this.lignes) {
			this.sous_total += ligne.getPrix();
		}
		for (LigneCommande ligne : this.lignes) {
			if (ligne.getQuantite() == 0.0F) {
				this.lignes.remove(ligne);
			}
		}
	}

}
