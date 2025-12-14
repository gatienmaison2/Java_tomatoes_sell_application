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

public class FEN_PanierVidé extends JFrame {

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
					FEN_PanierVidé frame = new FEN_PanierVidé(panier, fenetre);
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
	public FEN_PanierVidé(Panier panier, FEN_Panier fenetre) {
		this.setTitle("Information");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(100, 100, 292, 146);
		this.contentPane = new JPanel();
		this.contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		this.setContentPane(this.contentPane);
		this.contentPane.setLayout(new BorderLayout(0, 0));

		JLabel information = new JLabel("Le panier a été vidé");
		information.setHorizontalAlignment(SwingConstants.CENTER);
		information.setFont(new Font("Tahoma", Font.BOLD, 15));
		this.contentPane.add(information);

		JPanel panel = new JPanel();
		this.contentPane.add(panel, BorderLayout.SOUTH);

		JButton btnOK = new JButton("OK");
		this.fermerPanierVidé(btnOK, panier, fenetre);
		panel.add(btnOK);

		JLabel lblInfo = new JLabel("");
		lblInfo.setFont(new Font("Tahoma", Font.PLAIN, 10));
		lblInfo.setIcon(new ImageIcon(this.getClass().getResource("/information.png")));
		this.contentPane.add(lblInfo, BorderLayout.WEST);
	}

	private void fermerPanierVidé(JButton btnOK, Panier panier, FEN_Panier fenetre) {
		btnOK.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				panier.faireVidagePanier();
				fenetre.genererTablePanier(panier);
				FEN_PanierVidé.this.setVisible(false);
				fenetre.setVisible(false);
			}
		});
	}

}
