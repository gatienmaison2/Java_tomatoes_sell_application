package ihm;

import java.awt.Color;
import java.awt.Component;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

import modèle.Facture;
import modèle.Panier;

public class FEN_Achat extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private final ButtonGroup paiements = new ButtonGroup();
	private final ButtonGroup newsletters = new ButtonGroup();
	private JTextField textField_nom;
	private JTextField textField_prenom;
	private JTextField textField_adresse1;
	private JTextField textField_adresse2;
	private JTextField textField_codePostal;
	private JTextField textField_ville;
	private JTextField textField_téléphone;
	private JTextField textField_mail;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {
				try {
					Panier panier = new Panier();
					FEN_Achat frame = new FEN_Achat(panier);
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
	public FEN_Achat(Panier panier) {
		this.setTitle("Ô'Tomates");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(100, 100, 593, 442);
		this.contentPane = new JPanel();
		this.contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		this.setContentPane(this.contentPane);
		this.contentPane.setLayout(new BoxLayout(this.contentPane, BoxLayout.Y_AXIS));

		JPanel titleContainer = new JPanel();
		titleContainer.setAlignmentX(Component.RIGHT_ALIGNMENT);
		this.contentPane.add(titleContainer);
		GridBagLayout gbl_titleContainer = new GridBagLayout();
		gbl_titleContainer.columnWidths = new int[] { 69, 205, 0 };
		gbl_titleContainer.rowHeights = new int[] { 37, 0 };
		gbl_titleContainer.columnWeights = new double[] { 0.0, 1.0, Double.MIN_VALUE };
		gbl_titleContainer.rowWeights = new double[] { 0.0, Double.MIN_VALUE };
		titleContainer.setLayout(gbl_titleContainer);

		JLabel titleImg = new JLabel("");
		titleImg.setIcon(new ImageIcon(this.getClass().getResource("/mail.png")));
		GridBagConstraints gbc_titleImg = new GridBagConstraints();
		gbc_titleImg.anchor = GridBagConstraints.WEST;
		gbc_titleImg.insets = new Insets(0, 0, 0, 5);
		gbc_titleImg.gridx = 0;
		gbc_titleImg.gridy = 0;
		titleContainer.add(titleImg, gbc_titleImg);

		JLabel titleText = new JLabel("Vos coordonnées");
		titleText.setForeground(new Color(0, 128, 64));
		titleText.setFont(new Font("Segoe Print", Font.PLAIN, 24));
		GridBagConstraints gbc_titleText = new GridBagConstraints();
		gbc_titleText.anchor = GridBagConstraints.WEST;
		gbc_titleText.gridx = 1;
		gbc_titleText.gridy = 0;
		titleContainer.add(titleText, gbc_titleText);

		JPanel coordonnesContainer = new JPanel();
		this.contentPane.add(coordonnesContainer);
		GridBagLayout gbl_coordonnesContainer = new GridBagLayout();
		gbl_coordonnesContainer.columnWidths = new int[] { 32, 500, 0 };
		gbl_coordonnesContainer.rowHeights = new int[] { 24, 19, 19, 19, 19, 19, 19, 19, 0 };
		gbl_coordonnesContainer.columnWeights = new double[] { 0.0, 1.0, Double.MIN_VALUE };
		gbl_coordonnesContainer.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
		coordonnesContainer.setLayout(gbl_coordonnesContainer);

		JLabel lab_nom = new JLabel("Nom : ");
		lab_nom.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_lab_nom = new GridBagConstraints();
		gbc_lab_nom.anchor = GridBagConstraints.EAST;
		gbc_lab_nom.fill = GridBagConstraints.VERTICAL;
		gbc_lab_nom.insets = new Insets(0, 0, 5, 5);
		gbc_lab_nom.gridx = 0;
		gbc_lab_nom.gridy = 0;
		coordonnesContainer.add(lab_nom, gbc_lab_nom);

		this.textField_nom = new JTextField();
		this.textField_nom.setColumns(40);
		GridBagConstraints gbc_textField_nom = new GridBagConstraints();
		gbc_textField_nom.fill = GridBagConstraints.BOTH;
		gbc_textField_nom.insets = new Insets(0, 0, 5, 0);
		gbc_textField_nom.gridx = 1;
		gbc_textField_nom.gridy = 0;
		coordonnesContainer.add(this.textField_nom, gbc_textField_nom);

		JLabel lab_prenom = new JLabel("Prénom : ");
		lab_prenom.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_lab_prenom = new GridBagConstraints();
		gbc_lab_prenom.anchor = GridBagConstraints.EAST;
		gbc_lab_prenom.fill = GridBagConstraints.VERTICAL;
		gbc_lab_prenom.insets = new Insets(0, 0, 5, 5);
		gbc_lab_prenom.gridx = 0;
		gbc_lab_prenom.gridy = 1;
		coordonnesContainer.add(lab_prenom, gbc_lab_prenom);

		this.textField_prenom = new JTextField();
		this.textField_prenom.setColumns(40);
		GridBagConstraints gbc_textField_prenom = new GridBagConstraints();
		gbc_textField_prenom.fill = GridBagConstraints.BOTH;
		gbc_textField_prenom.insets = new Insets(0, 0, 5, 0);
		gbc_textField_prenom.gridx = 1;
		gbc_textField_prenom.gridy = 1;
		coordonnesContainer.add(this.textField_prenom, gbc_textField_prenom);

		JLabel lab_addresse1 = new JLabel("Adresse 1 : ");
		lab_addresse1.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_lab_addresse1 = new GridBagConstraints();
		gbc_lab_addresse1.anchor = GridBagConstraints.EAST;
		gbc_lab_addresse1.fill = GridBagConstraints.VERTICAL;
		gbc_lab_addresse1.insets = new Insets(0, 0, 5, 5);
		gbc_lab_addresse1.gridx = 0;
		gbc_lab_addresse1.gridy = 2;
		coordonnesContainer.add(lab_addresse1, gbc_lab_addresse1);

		this.textField_adresse1 = new JTextField();
		this.textField_adresse1.setColumns(40);
		GridBagConstraints gbc_textField_adresse1 = new GridBagConstraints();
		gbc_textField_adresse1.fill = GridBagConstraints.BOTH;
		gbc_textField_adresse1.insets = new Insets(0, 0, 5, 0);
		gbc_textField_adresse1.gridx = 1;
		gbc_textField_adresse1.gridy = 2;
		coordonnesContainer.add(this.textField_adresse1, gbc_textField_adresse1);

		JLabel lab_adresse2 = new JLabel("Adresse 2 : ");
		lab_adresse2.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_lab_adresse2 = new GridBagConstraints();
		gbc_lab_adresse2.anchor = GridBagConstraints.EAST;
		gbc_lab_adresse2.fill = GridBagConstraints.VERTICAL;
		gbc_lab_adresse2.insets = new Insets(0, 0, 5, 5);
		gbc_lab_adresse2.gridx = 0;
		gbc_lab_adresse2.gridy = 3;
		coordonnesContainer.add(lab_adresse2, gbc_lab_adresse2);

		this.textField_adresse2 = new JTextField();
		this.textField_adresse2.setColumns(40);
		GridBagConstraints gbc_textField_adresse2 = new GridBagConstraints();
		gbc_textField_adresse2.fill = GridBagConstraints.BOTH;
		gbc_textField_adresse2.insets = new Insets(0, 0, 5, 0);
		gbc_textField_adresse2.gridx = 1;
		gbc_textField_adresse2.gridy = 3;
		coordonnesContainer.add(this.textField_adresse2, gbc_textField_adresse2);

		JLabel lab_cp = new JLabel("Code postal : ");
		lab_cp.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_lab_cp = new GridBagConstraints();
		gbc_lab_cp.anchor = GridBagConstraints.EAST;
		gbc_lab_cp.fill = GridBagConstraints.VERTICAL;
		gbc_lab_cp.insets = new Insets(0, 0, 5, 5);
		gbc_lab_cp.gridx = 0;
		gbc_lab_cp.gridy = 4;
		coordonnesContainer.add(lab_cp, gbc_lab_cp);

		this.textField_codePostal = new JTextField();
		this.textField_codePostal.setColumns(40);
		GridBagConstraints gbc_textField_codePostal = new GridBagConstraints();
		gbc_textField_codePostal.fill = GridBagConstraints.BOTH;
		gbc_textField_codePostal.insets = new Insets(0, 0, 5, 0);
		gbc_textField_codePostal.gridx = 1;
		gbc_textField_codePostal.gridy = 4;
		coordonnesContainer.add(this.textField_codePostal, gbc_textField_codePostal);

		JLabel lab_ville = new JLabel("Ville : ");
		lab_ville.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_lab_ville = new GridBagConstraints();
		gbc_lab_ville.anchor = GridBagConstraints.EAST;
		gbc_lab_ville.fill = GridBagConstraints.VERTICAL;
		gbc_lab_ville.insets = new Insets(0, 0, 5, 5);
		gbc_lab_ville.gridx = 0;
		gbc_lab_ville.gridy = 5;
		coordonnesContainer.add(lab_ville, gbc_lab_ville);

		this.textField_ville = new JTextField();
		this.textField_ville.setColumns(40);
		GridBagConstraints gbc_textField_ville = new GridBagConstraints();
		gbc_textField_ville.fill = GridBagConstraints.BOTH;
		gbc_textField_ville.insets = new Insets(0, 0, 5, 0);
		gbc_textField_ville.gridx = 1;
		gbc_textField_ville.gridy = 5;
		coordonnesContainer.add(this.textField_ville, gbc_textField_ville);

		JLabel lab_telephone = new JLabel("Téléphone : ");
		lab_telephone.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_lab_telephone = new GridBagConstraints();
		gbc_lab_telephone.anchor = GridBagConstraints.EAST;
		gbc_lab_telephone.fill = GridBagConstraints.VERTICAL;
		gbc_lab_telephone.insets = new Insets(0, 0, 5, 5);
		gbc_lab_telephone.gridx = 0;
		gbc_lab_telephone.gridy = 6;
		coordonnesContainer.add(lab_telephone, gbc_lab_telephone);

		this.textField_téléphone = new JTextField();
		this.textField_téléphone.setColumns(40);
		GridBagConstraints gbc_textField_téléphone = new GridBagConstraints();
		gbc_textField_téléphone.fill = GridBagConstraints.BOTH;
		gbc_textField_téléphone.insets = new Insets(0, 0, 5, 0);
		gbc_textField_téléphone.gridx = 1;
		gbc_textField_téléphone.gridy = 6;
		coordonnesContainer.add(this.textField_téléphone, gbc_textField_téléphone);

		JLabel lab_mail = new JLabel("Mail : ");
		lab_mail.setHorizontalAlignment(SwingConstants.RIGHT);
		GridBagConstraints gbc_lab_mail = new GridBagConstraints();
		gbc_lab_mail.anchor = GridBagConstraints.EAST;
		gbc_lab_mail.fill = GridBagConstraints.VERTICAL;
		gbc_lab_mail.insets = new Insets(0, 0, 0, 5);
		gbc_lab_mail.gridx = 0;
		gbc_lab_mail.gridy = 7;
		coordonnesContainer.add(lab_mail, gbc_lab_mail);

		this.textField_mail = new JTextField();
		this.textField_mail.setColumns(40);
		GridBagConstraints gbc_textField_mail = new GridBagConstraints();
		gbc_textField_mail.fill = GridBagConstraints.BOTH;
		gbc_textField_mail.gridx = 1;
		gbc_textField_mail.gridy = 7;
		coordonnesContainer.add(this.textField_mail, gbc_textField_mail);

		JPanel moyenPaymentContainer = new JPanel();
		moyenPaymentContainer.setBorder(new TitledBorder(new LineBorder(new Color(0, 128, 0), 2), "Moyen de paiement",
				TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 128, 0)));
		this.contentPane.add(moyenPaymentContainer);

		JLabel lblMoyenPaiement = new JLabel("Moyen de paiement : ");
		moyenPaymentContainer.add(lblMoyenPaiement);

		JRadioButton carte_credit = new JRadioButton("Carte de crédit");
		carte_credit.setActionCommand(carte_credit.getText());
		this.paiements.add(carte_credit);
		moyenPaymentContainer.add(carte_credit);

		JRadioButton paypal = new JRadioButton("Paypal");
		paypal.setActionCommand(paypal.getText());
		this.paiements.add(paypal);
		moyenPaymentContainer.add(paypal);

		JRadioButton cheque = new JRadioButton("Chèque");
		cheque.setActionCommand(cheque.getText());
		this.paiements.add(cheque);
		moyenPaymentContainer.add(cheque);

		this.paiements.setSelected(carte_credit.getModel(), true);

		JPanel newslaterContainer = new JPanel();
		newslaterContainer.setBorder(
				new TitledBorder(new LineBorder(new Color(0, 128, 0), 2), "Abonnement \u00E0 notre Newsletter",
						TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 128, 0)));
		this.contentPane.add(newslaterContainer);

		JLabel lblNews = new JLabel("Abonnement à notre Newsletter : ");
		newslaterContainer.add(lblNews);

		JRadioButton accepter_news = new JRadioButton("Oui");
		this.newsletters.add(accepter_news);
		newslaterContainer.add(accepter_news);

		JRadioButton nier_news = new JRadioButton("Non");
		this.newsletters.add(nier_news);
		newslaterContainer.add(nier_news);

		this.newsletters.setSelected(nier_news.getModel(), true);

		JPanel actionsContainer = new JPanel();
		FlowLayout flowLayout_6 = (FlowLayout) actionsContainer.getLayout();
		flowLayout_6.setAlignment(FlowLayout.RIGHT);
		this.contentPane.add(actionsContainer);

		JButton ok_btn = new JButton("OK");
		this.ouvertureFacture(ok_btn, panier);
		actionsContainer.add(ok_btn);

		JButton annuler_btn = new JButton("Annuler");
		this.annulerAchat(annuler_btn);
		actionsContainer.add(annuler_btn);
	}

	private void ouvertureFacture(JButton ok_btn, Panier panier) {
		ok_btn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				Facture facture = new Facture(FEN_Achat.this.textField_nom.getText(),
						FEN_Achat.this.textField_prenom.getText(), FEN_Achat.this.textField_adresse1.getText(),
						FEN_Achat.this.textField_adresse2.getText(), FEN_Achat.this.textField_codePostal.getText(),
						FEN_Achat.this.textField_ville.getText(), FEN_Achat.this.textField_téléphone.getText(),
						FEN_Achat.this.textField_mail.getText(),
						FEN_Achat.this.paiements.getSelection().getActionCommand(), panier);
				FEN_Facture factureAchat = new FEN_Facture(facture);
				factureAchat.setVisible(true);
			}
		});
	}

	private void annulerAchat(JButton annuler_btn) {
		annuler_btn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				FEN_Achat.this.setVisible(false);
			}
		});
	}

}
