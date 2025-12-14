package modèle;

import static org.junit.Assert.assertEquals;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class LigneCommandeTest {

	private static Tomates ListeTomates = OutilsBaseDonneesTomates
			.générationBaseDeTomates(".\\src\\main\\resources\\data\\tomates.json");
	LigneCommande ligne;

	@Before
	public void setUp() throws Exception {
		this.ligne = new LigneCommande(ListeTomates.getTomate("Tomate Russian Persimmon"), 4);
	}

	@After
	public void tearDown() throws Exception {
		this.ligne = null;
	}

	@Test
	public void testGetTomate() {
		Tomate tomate = ListeTomates.getTomate("Tomate Russian Persimmon");
		assertEquals(tomate, this.ligne.getTomate());
	}

	@Test
	public void testGetQuantite() {
		float quantite = 4.0F;
		assertEquals(quantite, this.ligne.getQuantite(), 1);
	}

	@Test
	public void testSetQuantite() {
		float quantite = 8.0F;
		this.ligne.setQuantite(8);
		assertEquals(quantite, this.ligne.getQuantite(), 1);
	}

	@Test
	public void testGetPrix() {
		Tomate tomate = ListeTomates.getTomate("Tomate Russian Persimmon");
		float prix = tomate.getPrixTTC() * 4.0F;
		assertEquals(prix, this.ligne.getPrix(), 1);
	}

}
