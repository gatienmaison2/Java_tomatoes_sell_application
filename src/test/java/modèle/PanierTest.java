package modèle;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.LinkedList;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class PanierTest {

	private static Tomates ListeTomates = OutilsBaseDonneesTomates
			.générationBaseDeTomates(".\\src\\main\\resources\\data\\tomates.json");
	Panier panier;
	List<LigneCommande> lignes;

	@Before
	public void setUp() throws Exception {
		this.panier = new Panier();
		LigneCommande ligne1 = new LigneCommande(ListeTomates.getTomate("Tomate Russian Persimmon"), 4);
		LigneCommande ligne2 = new LigneCommande(ListeTomates.getTomate("Tomate Joie de la Table"), 6);
		LigneCommande ligne3 = new LigneCommande(ListeTomates.getTomate("Tomate Ananas"), 2);
		this.lignes = new LinkedList<LigneCommande>();
		this.lignes.add(ligne1);
		this.lignes.add(ligne2);
		this.lignes.add(ligne3);
		this.panier.addLigneCommande(ligne1);
		this.panier.addLigneCommande(ligne2);
		this.panier.addLigneCommande(ligne3);
	}

	@After
	public void tearDown() throws Exception {
		this.panier = null;
	}

	@Test
	public void testGetLignes() {
		assertEquals(this.lignes, this.panier.getLignes());
	}

	@Test
	public void testAddLigneCommande() {
		LigneCommande ligne4 = new LigneCommande(ListeTomates.getTomate("Tomate Brandywine"), 10);
		this.lignes.add(ligne4);
		this.panier.getLignes().add(ligne4);
		assertEquals(this.lignes, this.panier.getLignes());
	}

	@Test
	public void testEditLigneCommande() {
		this.lignes.get(2).setQuantite(8);
		this.panier.editLigneCommande(ListeTomates.getTomate("Tomate Ananas"), 8);
		assertEquals(this.lignes, this.panier.getLignes());
	}

	public void testGetSousTotal() {
		assertEquals(75.0F, this.panier.getSousTotal(), 1);
	}

	public void testGetPrixTotal() {
		assertEquals(80.5F, this.panier.getSousTotal(), 1);
	}

	public void testEstTomatePrésent() {
		assertTrue(this.panier.estTomatePresent(ListeTomates.getTomate("Tomate Joie de la Table")));
		assert (this.panier.estTomatePresent(ListeTomates.getTomate("Tomate Brandywine")));
	}

	public void testFaireVidagePanier() {
		this.lignes.clear();
		this.panier.faireVidagePanier();
		assertEquals(this.lignes, this.panier.getLignes());
	}

	public void testRecalculerPanier() {
		LigneCommande ligne4 = new LigneCommande(ListeTomates.getTomate("Tomate Brandywine"), 10);
		this.panier.getLignes().add(ligne4);
		assertEquals(90.8F, this.panier.getSousTotal(), 1);
	}

}
