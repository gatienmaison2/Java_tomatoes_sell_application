package modèle;

import javax.swing.ImageIcon;

public class LigneCommande {

	private Tomate tomate;
	private float quantite;
	private ImageIcon image;

	public LigneCommande(Tomate tomate, float quantite) {
		this.tomate = tomate;
		this.quantite = quantite;
		this.image = new ImageIcon(
				this.getClass().getResource("/images/Tomates40x40/" + tomate.getNomImage() + ".jpg"));
	}

	public ImageIcon getImage() {
		return this.image;
	}

	public Tomate getTomate() {
		return this.tomate;
	}

	public float getQuantite() {
		return this.quantite;
	}

	public void setQuantite(float quantite) {
		this.quantite = quantite;
	}

	public float getPrix() {
		return this.tomate.getPrixTTC() * this.quantite;
	}
}
