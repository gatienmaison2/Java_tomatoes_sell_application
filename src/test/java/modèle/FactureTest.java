package modèle;

import static org.junit.Assert.assertEquals;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class FactureTest {

	Facture facture;
	Panier panier;
	private Tomates ListeTomates = OutilsBaseDonneesTomates
			.générationBaseDeTomates(".\\src\\main\\resources\\data\\tomates.json");

	@Before
	public void setUp() throws Exception {
		this.panier = new Panier();
		LigneCommande ligne1 = new LigneCommande(this.ListeTomates.getTomate("Tomate Russian Persimmon"), 4);
		LigneCommande ligne2 = new LigneCommande(this.ListeTomates.getTomate("Tomate Joie de la Table"), 6);
		LigneCommande ligne3 = new LigneCommande(this.ListeTomates.getTomate("Tomate Ananas"), 2);
		this.panier.addLigneCommande(ligne1);
		this.panier.addLigneCommande(ligne2);
		this.panier.addLigneCommande(ligne3);
		this.facture = new Facture("Truc", "Machin", "130 Rue Exemple", "Apprtement 3", "31400", "Toulouse",
				"0505050505", "email@exemple.com", "Carte de crédit", this.panier);
	}

	@After
	public void tearDown() throws Exception {
		this.panier = null;
		this.facture = null;
	}

	@Test
	public void testGetNom() {
		assertEquals("Truc", this.facture.getNom());
	}

	@Test
	public void testGetPrénom() {
		assertEquals("Machin", this.facture.getPrenom());
	}

	@Test
	public void testAdresse1() {
		assertEquals("130 Rue Exemple", this.facture.getAdresse1());
	}

	@Test
	public void testGetAdresse2() {
		assertEquals("Apprtement 3", this.facture.getAdresse2());
	}

	@Test
	public void testGetCodePostal() {
		assertEquals("31400", this.facture.getCodePostal());
	}

	@Test
	public void testGetVille() {
		assertEquals("Toulouse", this.facture.getVille());
	}

	@Test
	public void testGetTéléphone() {
		assertEquals("0505050505", this.facture.getTéléphone());
	}

	@Test
	public void testGetMail() {
		assertEquals("email@exemple.com", this.facture.getMail());
	}

	@Test
	public void testGetMoyenPaiement() {
		assertEquals("Carte de crédit", this.facture.getMoyenPaiement());
	}

	@Test
	public void testGetPanier() {
		assertEquals(this.panier, this.facture.getPanier());
	}

}
