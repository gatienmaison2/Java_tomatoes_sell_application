package ihm;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ScrollPaneConstants;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

import modèle.Couleur;
import modèle.LigneCommande;
import modèle.OutilsBaseDonneesTomates;
import modèle.Panier;
import modèle.Tomate;
import modèle.Tomates;
import modèle.TypeTomate;

public class FEN_Detailes extends JFrame {

	private Tomates ListeTomates = OutilsBaseDonneesTomates
			.générationBaseDeTomates(".\\src\\main\\resources\\data\\tomates.json");
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txt_Graine;
	private JTextField txt_Prix;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {
				try {
					Tomate t = new Tomate(TypeTomate.TOMATES, Couleur.ORANGE, "Tomate Russian Persimmon", "",
							"Tomate-Russian-persimmon.-TEMP",
							"Variété originaire d'Ukraine aux jolis fruits orange, ressemblant à des kakis, un peu aplatis, pesant de 120 à 250g.\r\n\r\nSa chair est juteuse, et sa saveur douce. Bonne crue ou cuite.",
							10, 15, 4.95F);
					Panier panier = new Panier();
					JButton btnPanier = new JButton();
					FEN_Detailes frame = new FEN_Detailes(t, panier, btnPanier);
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
	public FEN_Detailes(Tomate t, Panier panier, JButton btnPanier) {
		this.setTitle("Ô'Tomates");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(100, 100, 597, 376);
		this.contentPane = new JPanel();
		this.contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		this.setContentPane(this.contentPane);
		this.contentPane.setLayout(new BoxLayout(this.contentPane, BoxLayout.Y_AXIS));

		JPanel description_panel = new JPanel();
		description_panel.setMaximumSize(new Dimension(32767, 500));
		description_panel.setAlignmentY(Component.TOP_ALIGNMENT);
		this.contentPane.add(description_panel);
		description_panel.setLayout(new GridLayout(0, 2, 0, 0));

		JPanel img_container = new JPanel();
		img_container.setMaximumSize(new Dimension(32767, 400));
		description_panel.add(img_container);
		img_container.setLayout(new BoxLayout(img_container, BoxLayout.Y_AXIS));

		JLabel img_title = new JLabel(t.getDésignation());
		img_title.setForeground(new Color(0, 128, 64));
		img_title.setFont(new Font("Segoe Print", Font.BOLD, 16));
		img_title.setAlignmentX(Component.CENTER_ALIGNMENT);
		img_container.add(img_title);

		JLabel img = new JLabel("");
		img.setAlignmentX(Component.CENTER_ALIGNMENT);
		img.setIcon(new ImageIcon(this.getClass().getResource("/images/Tomates200x200/" + t.getNomImage() + ".jpg")));
		img_container.add(img);

		JPanel txt_container = new JPanel();
		txt_container.setBorder(new TitledBorder(new LineBorder(new Color(0, 128, 64)), "Description",
				TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 128, 64)));
		txt_container.setMaximumSize(new Dimension(32767, 400));
		description_panel.add(txt_container);
		txt_container.setLayout(new BoxLayout(txt_container, BoxLayout.Y_AXIS));

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setMaximumSize(new Dimension(32767, 256));
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		txt_container.add(scrollPane);

		JTextArea descrition = new JTextArea();
		descrition.setMaximumSize(new Dimension(2147483647, 400));
		descrition.setLineWrap(true);
		scrollPane.setViewportView(descrition);
		descrition.setAlignmentY(Component.TOP_ALIGNMENT);
		descrition.setEditable(false);
		descrition.setText(t.getDescription());

		JPanel status_panel = new JPanel();
		status_panel.setMaximumSize(new Dimension(32767, 32));
		this.contentPane.add(status_panel);
		status_panel.setLayout(new GridLayout(2, 2, 0, 0));

		JLabel stock_status = new JLabel();
		this.indicationDisponible(t, stock_status);
		stock_status.setHorizontalAlignment(SwingConstants.CENTER);
		status_panel.add(stock_status);

		JPanel qttGrainesSachet = new JPanel();
		status_panel.add(qttGrainesSachet);

		JLabel graines_lable = new JLabel("Nombre de graines");
		qttGrainesSachet.add(graines_lable);

		this.txt_Graine = new JTextField();
		this.txt_Graine.setEditable(false);
		this.txt_Graine.setText(String.valueOf(t.getNbGrainesParSachet()));
		this.txt_Graine.setColumns(3);
		qttGrainesSachet.add(this.txt_Graine);

		JComboBox alternatives = new JComboBox();
		alternatives.setMaximumSize(new Dimension(32767, 16));
		alternatives.setMinimumSize(new Dimension(10, 10));
		alternatives.setMaximumRowCount(1);
		alternatives = this.constructeurAlternatives(t, alternatives);
		this.ouvertureAlternative(alternatives, panier, btnPanier);
		status_panel.add(alternatives);

		JPanel prix_container = new JPanel();
		status_panel.add(prix_container);
		prix_container.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));

		JLabel prix_label = new JLabel("Prix : ");
		prix_container.add(prix_label);

		this.txt_Prix = new JTextField();
		this.txt_Prix.setEditable(false);
		this.txt_Prix.setText(String.valueOf(t.getPrixTTC()));
		this.txt_Prix.setColumns(5);
		prix_container.add(this.txt_Prix);

		JSpinner quantiteSelecione = new JSpinner();
		quantiteSelecione.setModel(new SpinnerNumberModel(Float.valueOf(0), Float.valueOf(0),
				Float.valueOf(t.getStock()), Float.valueOf(1)));
		prix_container.add(quantiteSelecione);

		JPanel action_panel = new JPanel();
		this.contentPane.add(action_panel);
		action_panel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));

		JButton btnAjouter = new JButton("Ajouter au panier");
		this.ajouterPanier(t, panier, quantiteSelecione, btnAjouter, btnPanier);
		this.quantiteSelectionable(t, quantiteSelecione, btnAjouter);
		action_panel.add(btnAjouter);

		JButton btnAnuler = new JButton("Annuler");
		this.actionAnnuler(btnAnuler);
		action_panel.add(btnAnuler);
	}

	private void ouvertureAlternative(JComboBox alternatives, Panier panier, JButton btnPanier) {
		alternatives.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if ((String) alternatives.getSelectedItem() != "Produits similaires") {
					FEN_Detailes detailes = new FEN_Detailes(
							FEN_Detailes.this.ListeTomates.getTomate((String) alternatives.getSelectedItem()), panier,
							btnPanier);
					detailes.setVisible(true);
				}
			}
		});
	}

	private void indicationDisponible(Tomate t, JLabel stock_status) {
		if (this.disponible(t)) {
			stock_status.setText("En Stock");
			stock_status.setForeground(new Color(0, 128, 0));
		} else {
			stock_status.setText("En Rupture");
			stock_status.setForeground(new Color(255, 0, 0));
		}
	}

	private JComboBox constructeurAlternatives(Tomate t, JComboBox alternatives) {
		if (this.disponible(t)) {
			alternatives.setEnabled(false);
		} else {
			alternatives.setEnabled(true);
			List<String> tomatesAlternatives = this.tomatesSimilaires(t);
			alternatives = new JComboBox(tomatesAlternatives.toArray());
		}
		return alternatives;
	}

	private void quantiteSelectionable(Tomate t, JSpinner quantiteSelecione, JButton btnAjouter) {
		if (t.getStock() == 0) {
			quantiteSelecione.setValue(Float.valueOf(0.0F));
			quantiteSelecione.setEnabled(false);
			btnAjouter.setEnabled(false);
		}
	}

	private void ajouterPanier(Tomate t, Panier panier, JSpinner quantiteSelecione, JButton btnAjouter,
			JButton btnPanier) {
		btnAjouter.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				FEN_Detailes.this.ListeTomates = OutilsBaseDonneesTomates
						.générationBaseDeTomates("src/main/resources/data/tomates.json");
				if ((float) quantiteSelecione.getValue() != 0.0F) {
					if (!panier.estTomatePresent(t)) {
						LigneCommande ligne = new LigneCommande(t, (float) quantiteSelecione.getValue());
						panier.addLigneCommande(ligne);
						panier.recalculerPanier();
						btnPanier.setText(String.valueOf(panier.getSousTotal() + "€"));
						ihm.FEN_Galery.miseAJourBaseTomates();
					} else {
						panier.editLigneCommande(t, (float) quantiteSelecione.getValue());
						panier.recalculerPanier();
						btnPanier.setText(String.valueOf(panier.getSousTotal() + "€"));
						ihm.FEN_Galery.miseAJourBaseTomates();
					}
					FEN_Detailes.this.ListeTomates.getTomate(t.getDésignation())
							.setStock((t.getStock() - Math.round((float) quantiteSelecione.getValue())));
					OutilsBaseDonneesTomates.sauvegarderBaseDeTomates(FEN_Detailes.this.ListeTomates,
							"src/main/resources/data/tomates.json");
					ihm.FEN_Galery.miseAJourBaseTomates();
				}
				FEN_Detailes.this.setVisible(false);
			}
		});
	}

	private void actionAnnuler(JButton btnAnuler) {
		btnAnuler.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				FEN_Detailes.this.setVisible(false);
			}
		});
	}

	public boolean disponible(Tomate t) {
		return t.getStock() != 0;
	}

	public List<String> tomatesSimilaires(Tomate t) {
		List<Tomate> listeTomate = new LinkedList<Tomate>();
		List<String> listeTomatesNom = new LinkedList<String>();
		listeTomatesNom.add("Produits similaires");
		listeTomate = t.getTomatesApparentées();
		for (Tomate tomate : listeTomate) {
			listeTomatesNom.add(tomate.getDésignation());
		}
		return listeTomatesNom;
	}

}
