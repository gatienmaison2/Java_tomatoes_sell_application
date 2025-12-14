package ihm;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.print.PrinterException;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

import modèle.Facture;
import modèle.LigneCommande;
import modèle.Panier;

public class FEN_Facture extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {
				try {
					Panier panier = new Panier();
					Facture facture = new Facture("", "", "", "", "", "", "", "", "", panier);
					FEN_Facture frame = new FEN_Facture(facture);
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
	public FEN_Facture(Facture facture) {
		this.setTitle("Ô'Tomates");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(100, 100, 609, 384);
		this.contentPane = new JPanel();
		this.contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		this.setContentPane(this.contentPane);
		this.contentPane.setLayout(new BorderLayout(0, 0));

		JPanel header = new JPanel();
		this.contentPane.add(header, BorderLayout.NORTH);
		header.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));

		JLabel facture_icon = new JLabel("");
		facture_icon.setIcon(new ImageIcon(
				"C:\\Users\\Etudiant\\eclipse-workspace\\programmation_SAE_S2-01_2025_GE_6\\src\\main\\resources\\facture.png"));
		header.add(facture_icon);

		JLabel lblNewLabel = new JLabel("Votre facture");
		lblNewLabel.setForeground(new Color(0, 138, 0));
		lblNewLabel.setFont(new Font("Segoe Print", Font.BOLD, 24));
		header.add(lblNewLabel);

		JLabel tomate_icon = new JLabel("");
		tomate_icon.setIcon(new ImageIcon(
				"C:\\Users\\Etudiant\\eclipse-workspace\\programmation_SAE_S2-01_2025_GE_6\\src\\main\\resources\\tomates.png"));
		header.add(tomate_icon);

		JPanel body = new JPanel();
		this.contentPane.add(body, BorderLayout.CENTER);
		body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));

		JPanel intro = new JPanel();
		intro.setBackground(new Color(255, 255, 255));
		intro.setBorder(new LineBorder(new Color(0, 128, 64)));
		intro.setMaximumSize(new Dimension(32767, 36));
		body.add(intro);
		intro.setLayout(new BoxLayout(intro, BoxLayout.X_AXIS));

		JLabel lblNewLabel_1 = new JLabel("Merci de votre visite !");
		lblNewLabel_1.setForeground(new Color(0, 128, 64));
		intro.add(lblNewLabel_1);
		lblNewLabel_1.setFont(new Font("Segoe Print", Font.BOLD, 14));
		lblNewLabel_1.setBackground(new Color(255, 255, 255));

		JScrollPane contenu = new JScrollPane();
		body.add(contenu);

		JPanel details = new JPanel();
		contenu.setViewportView(details);
		details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS));

		JLabel sloggan = new JLabel("Ô'Tomates, redécouvrez le goût des tomates anciennes !");
		details.add(sloggan);

		String dateActuelle = ZonedDateTime.now(ZoneId.of("Europe/Paris"))
				.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL).withLocale(Locale.FRENCH)) + " à "
				+ ZonedDateTime.now(ZoneId.of("Europe/Paris"))
						.format(DateTimeFormatter.ofLocalizedTime(FormatStyle.FULL).withLocale(Locale.FRENCH));
		JLabel date = new JLabel("Commande du " + dateActuelle);
		details.add(date);

		JPanel info_client = new JPanel();
		details.add(info_client);
		info_client.setLayout(new BoxLayout(info_client, BoxLayout.Y_AXIS));

		JLabel nom = new JLabel(facture.getNom() + " " + facture.getPrenom());
		info_client.add(nom);

		JLabel adresse = new JLabel("adresse : " + facture.getAdresse1() + " " + facture.getAdresse2() + " "
				+ facture.getCodePostal() + " " + facture.getVille());
		info_client.add(adresse);

		JLabel telephone = new JLabel("Téléphone : " + facture.getTéléphone());
		info_client.add(telephone);

		JLabel mel = new JLabel("Mail : " + facture.getMail());
		info_client.add(mel);

		this.table = this.construireFacture(facture);
		details.add(this.table);

		float total = facture.getPanier().getSousTotal();
		JLabel prix_total = new JLabel("TOTAL TTC COMMANDE : " + String.valueOf(total) + "€");
		details.add(prix_total);

		JLabel expedition = new JLabel("FORFAIT FRAIS DE PORT : 5.50€");
		details.add(expedition);

		JLabel lblPrixTotal = new JLabel(
				"PRIX TOTAL TTC : " + String.valueOf(total + 5.50) + "€ payé par " + facture.getMoyenPaiement());
		details.add(lblPrixTotal);

		JPanel footer = new JPanel();
		footer.setMaximumSize(new Dimension(32767, 40));
		this.contentPane.add(footer, BorderLayout.SOUTH);
		footer.setLayout(new FlowLayout(FlowLayout.RIGHT, 5, 5));

		JButton print_btn = new JButton("Imprimer");
		this.impressionFacture(print_btn);
		print_btn.setAlignmentX(Component.RIGHT_ALIGNMENT);
		footer.add(print_btn);

		JButton btnQuitter = new JButton("Quitter");
		this.fermerFenêtre(btnQuitter);
		btnQuitter.setAlignmentX(Component.RIGHT_ALIGNMENT);
		footer.add(btnQuitter);
	}

	private void impressionFacture(JButton print_btn) {
		print_btn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				try {
					FEN_Facture.this.table.print();
				} catch (PrinterException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
		});
	}

	private void fermerFenêtre(JButton btnNewButton) {
		btnNewButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				System.exit(EXIT_ON_CLOSE);
			}
		});
	}

	public JTable construireFacture(Facture f) {
		JTable facture = new JTable();
		facture.setModel(
				new DefaultTableModel(new Object[][] { { "Produit", "Prix unitaire", "Quantit\u00E9", "Prix TTC" }, },
						new String[] { "Produit", "Prix unitaire", "Quantit\u00E9", "Prix TTC" }) {
					Class[] columnTypes = new Class[] { String.class, float.class, float.class, float.class };
					boolean[] columnEditables = new boolean[] { false, false, false, false, false };

					@Override
					public Class getColumnClass(int columnIndex) {
						return this.columnTypes[columnIndex];
					}
				});
		DefaultTableModel model = (DefaultTableModel) facture.getModel();
		for (LigneCommande ligne : f.getPanier().getLignes()) {
			model.addRow(new Object[] { ligne.getTomate().getDésignation(), (float) ligne.getTomate().getPrixTTC(),
					(float) ligne.getQuantite(), (float) ligne.getPrix() });
		}
		return facture;
	}
}
