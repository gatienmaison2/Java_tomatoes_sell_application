package ihm;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import modèle.Panier;

public class FEN_ConfirmationVidagePanier extends JFrame {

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
					Panier panier = new Panier();
					FEN_Panier fenetre = new FEN_Panier(panier);
					FEN_ConfirmationVidagePanier frame = new FEN_ConfirmationVidagePanier(panier, fenetre);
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
	public FEN_ConfirmationVidagePanier(Panier panier, FEN_Panier fenetre) {
		this.setTitle("Confirmation");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(100, 100, 292, 146);
		this.contentPane = new JPanel();
		this.contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		this.setContentPane(this.contentPane);
		this.contentPane.setLayout(new BorderLayout(0, 0));

		JLabel information = new JLabel("Voulez-vous vraiment vider le panier ?");
		information.setHorizontalAlignment(SwingConstants.CENTER);
		information.setFont(new Font("Tahoma", Font.BOLD, 15));
		this.contentPane.add(information);

		JPanel panel = new JPanel();
		this.contentPane.add(panel, BorderLayout.SOUTH);

		JButton btnOui = new JButton("Oui");
		this.actionOui(btnOui, panier, fenetre);
		panel.add(btnOui);

		JButton btnNon = new JButton("Non");
		this.actionNon(btnNon);
		panel.add(btnNon);

		JLabel lblInfo = new JLabel("");
		lblInfo.setFont(new Font("Tahoma", Font.PLAIN, 10));
		lblInfo.setIcon(new ImageIcon(this.getClass().getResource("/confirmation.png")));
		this.contentPane.add(lblInfo, BorderLayout.WEST);
	}

	private void actionOui(JButton btnOui, Panier panier, FEN_Panier fenetre) {
		btnOui.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				panier.faireVidagePanier();
				FEN_ConfirmationVidagePanier.this.setVisible(false);
				FEN_PanierVidé panierVidé = new FEN_PanierVidé(panier, fenetre);
				panierVidé.setVisible(true);
				ihm.FEN_Galery.miseAJourBaseTomates();
			}
		});
	}

	private void actionNon(JButton btnNon) {
		btnNon.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				FEN_ConfirmationVidagePanier.this.setVisible(false);
			}
		});
	}

}
