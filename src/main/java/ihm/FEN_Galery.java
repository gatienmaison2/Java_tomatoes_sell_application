package ihm;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.LinkedList;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

import modèle.Couleur;
import modèle.OutilsBaseDonneesTomates;
import modèle.Panier;
import modèle.Tomate;
import modèle.Tomates;
import modèle.TypeTomate;

public class FEN_Galery extends JFrame {

	private static Tomates ListeTomates = OutilsBaseDonneesTomates
			.générationBaseDeTomates(".\\src\\main\\resources\\data\\tomates.json");

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {
				try {
					FEN_Galery frame = new FEN_Galery();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public FEN_Galery() {
		this.setTitle("Ô'Tomates");
		Panier panierAchats = new Panier();

		FEN_Conseils fenConseils = new FEN_Conseils();
		fenConseils.setVisible(false);

		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(100, 100, 673, 601);
		this.contentPane = new JPanel();
		this.contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		this.setContentPane(this.contentPane);
		this.contentPane.setLayout(new BoxLayout(this.contentPane, BoxLayout.Y_AXIS));

		JPanel header = new JPanel();
		header.setMaximumSize(new Dimension(32767, 64));
		this.contentPane.add(header);
		header.setLayout(new BoxLayout(header, BoxLayout.X_AXIS));

		JPanel title_container = new JPanel();
		header.add(title_container);

		JLabel title = new JLabel("Nos graines de tomate");
		title.setForeground(new Color(0, 132, 0));
		title.setFont(new Font("Segoe Print", Font.BOLD, 28));
		title_container.add(title);

		JLabel img = new JLabel("");
		img.setIcon(new ImageIcon(this.getClass().getResource("/tomates.png")));
		title_container.add(img);

		JPanel panier = new JPanel();
		header.add(panier);
		panier.setLayout(new BoxLayout(panier, BoxLayout.X_AXIS));

		JButton btnPanier = new JButton("0.0€");
		this.ouvrirPanier(panierAchats, btnPanier);
		btnPanier.setIcon(new ImageIcon(this.getClass().getResource("/panier.png")));
		panier.add(btnPanier);

		JScrollPane scrollPane = new JScrollPane();
		this.contentPane.add(scrollPane);

		JList listTomates = new JList();
		listTomates.setFont(new Font("Tahoma", Font.BOLD, 14));
		List<Tomate> listeTomate = this.ListeTomates.getTomates();
		this.ouvertureDetailes(listTomates, panierAchats, btnPanier);
		List<String> listeTomateNoms = this.creationListeTomates("Toutes les tomates", "Toutes les couleurs");
		listTomates.setListData(listeTomateNoms.toArray());
		scrollPane.setViewportView(listTomates);

		JPanel filter_container = new JPanel();
		filter_container.setMaximumSize(new Dimension(32767, 2));
		this.contentPane.add(filter_container);
		filter_container.setLayout(new BoxLayout(filter_container, BoxLayout.X_AXIS));

		JPanel filter_actions = new JPanel();
		filter_actions.setBorder(new TitledBorder(new LineBorder(new Color(0, 128, 0), 2), "Filter",
				TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 128, 0)));
		filter_container.add(filter_actions);
		filter_actions.setLayout(new BoxLayout(filter_actions, BoxLayout.X_AXIS));

		JPanel filter_variante = new JPanel();
		FlowLayout flowLayout_1 = (FlowLayout) filter_variante.getLayout();
		flowLayout_1.setVgap(0);
		flowLayout_1.setHgap(0);
		filter_actions.add(filter_variante);

		JLabel variante_icon = new JLabel("");
		variante_icon.setIcon(new ImageIcon(this.getClass().getResource("/variete.png")));
		filter_variante.add(variante_icon);

		final List<String> listTypes = this.constructeurVarianteComboBox(listeTomate);
		JComboBox varianteComboBox = new JComboBox(listTypes.toArray());
		filter_variante.add(varianteComboBox);

		JPanel filter_color = new JPanel();
		FlowLayout flowLayout = (FlowLayout) filter_color.getLayout();
		filter_actions.add(filter_color);

		JLabel colour_icon = new JLabel("");
		colour_icon.setIcon(new ImageIcon(this.getClass().getResource("/couleur.png")));
		filter_color.add(colour_icon);

		final List<String> listCouleurs = this.constructeurCouleurComboBox(listeTomate);
		JComboBox couleurComboBox = new JComboBox(listCouleurs.toArray());
		filter_color.add(couleurComboBox);

		JPanel icons = new JPanel();
		filter_container.add(icons);
		icons.setLayout(new BoxLayout(icons, BoxLayout.X_AXIS));

		JButton conseil = new JButton("");
		this.ouvrirFenConseils(fenConseils, conseil);
		conseil.setIcon(new ImageIcon(this.getClass().getResource("/conseils.png")));
		icons.add(conseil);

		this.ecouteurVariante(listeTomate, listTomates, varianteComboBox, couleurComboBox);
		this.ecouteurCouleur(listeTomate, listTomates, varianteComboBox, couleurComboBox);
	}

	public static void miseAJourBaseTomates() {
		ListeTomates = OutilsBaseDonneesTomates.générationBaseDeTomates("src/main/resources/data/tomates.json");
	}

	private void btnPanierChangementValeur(FEN_Panier panierAchats, Panier p, JButton btnPanier) {
		panierAchats.addComponentListener(new ComponentAdapter() {
			@Override
			public void componentHidden(ComponentEvent e) {
				btnPanier.setText(p.getSousTotal() + "€");
			}
		});
	}

	private void ouvrirFenConseils(FEN_Conseils fenConseils, JButton conseil) {
		conseil.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				fenConseils.setVisible(true);
			}
		});
	}

	private void ouvrirPanier(Panier panierAchats, JButton btnPanier) {
		btnPanier.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				if (panierAchats.getSousTotal() == 0.0) {
					FEN_PanierIndisponible panierIndisponible = new FEN_PanierIndisponible();
					panierIndisponible.setVisible(true);
				} else {
					FEN_Panier achats = new FEN_Panier(panierAchats);
					achats.setVisible(true);
					FEN_Galery.this.btnPanierChangementValeur(achats, panierAchats, btnPanier);
				}
			}
		});
	}

	private void ouvertureDetailes(JList listTomates, Panier panierAchats, JButton btnPanier) {
		listTomates.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				FEN_Detailes detailesTomate = new FEN_Detailes(
						FEN_Galery.this.ListeTomates.getTomate((String) listTomates.getSelectedValue()), panierAchats,
						btnPanier);
				detailesTomate.setVisible(true);

			}
		});
	}

	private List<String> creationListeTomates(String type, String couleur) {
		List<Tomate> listeTomate = new LinkedList<Tomate>();
		List<String> listeTomatesNom = new LinkedList<String>();
		if (type.equals("Toutes les tomates") && couleur.equals("Toutes les couleurs")) {
			listeTomate = this.ListeTomates.getTomates();
		}
		if (!type.equals("Toutes les tomates") && couleur.equals("Toutes les couleurs")) {
			listeTomate = this.ListeTomates.tomatesDeType(TypeTomate.getTypeTomate(type));
		}
		if (type.equals("Toutes les tomates") && !couleur.equals("Toutes les couleurs")) {
			listeTomate = this.ListeTomates.tomatesDeCouleur(Couleur.getCouleur(couleur));
		}
		if (!type.equals("Toutes les tomates") && !couleur.equals("Toutes les couleurs")) {
			listeTomate = this.ListeTomates.tomatesDetypeDeCouleur(TypeTomate.getTypeTomate(type),
					Couleur.getCouleur(couleur));
		}
		for (Tomate t : listeTomate) {
			listeTomatesNom.add(t.getDésignation());
		}
		return listeTomatesNom;
	}

	private List<String> constructeurVarianteComboBox(List<Tomate> listeTomates) {
		final List<String> listTypes = new LinkedList();
		listTypes.add("Toutes les tomates");
		for (Tomate t : listeTomates) {
			if (!listTypes.contains(t.getType().getDénomination())) {
				listTypes.add(t.getType().getDénomination());
			}
		}
		return listTypes;
	}

	private List<String> constructeurCouleurComboBox(List<Tomate> listeTomates) {
		final List<String> listCouleurs = new LinkedList();
		listCouleurs.add("Toutes les couleurs");
		for (Tomate t : listeTomates) {
			if (!listCouleurs.contains(t.getCouleur().getDénomination())) {
				listCouleurs.add(t.getCouleur().getDénomination());
			}
		}
		return listCouleurs;
	}

	private void ecouteurVariante(List<Tomate> listeTomates, JList listTomates, JComboBox varianteComboBox,
			JComboBox colourComboBox) {
		varianteComboBox.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				List<String> listeTomateNoms = FEN_Galery.this.creationListeTomates(
						(String) varianteComboBox.getSelectedItem(), (String) colourComboBox.getSelectedItem());
				listTomates.setListData(listeTomateNoms.toArray());
			}
		});
	}

	private void ecouteurCouleur(List<Tomate> listeTomates, JList listTomates, JComboBox varianteComboBox,
			JComboBox colourComboBox) {
		colourComboBox.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				List<String> listeTomateNoms = FEN_Galery.this.creationListeTomates(
						(String) varianteComboBox.getSelectedItem(), (String) colourComboBox.getSelectedItem());
				listTomates.setListData(listeTomateNoms.toArray());
			}
		});
	}

}
