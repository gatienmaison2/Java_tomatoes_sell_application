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

public class FEN_PanierIndisponible extends JFrame {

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
					FEN_PanierIndisponible frame = new FEN_PanierIndisponible();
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
	public FEN_PanierIndisponible() {
		this.setTitle("Information");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(100, 100, 292, 146);
		this.contentPane = new JPanel();
		this.contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		this.setContentPane(this.contentPane);
		this.contentPane.setLayout(new BorderLayout(0, 0));

		JLabel information = new JLabel("Le panier est vide");
		information.setHorizontalAlignment(SwingConstants.CENTER);
		information.setFont(new Font("Tahoma", Font.BOLD, 15));
		this.contentPane.add(information);

		JPanel panel = new JPanel();
		this.contentPane.add(panel, BorderLayout.SOUTH);

		JButton btnOK = new JButton("OK");
		this.fermerPanierIndisponible(btnOK);
		panel.add(btnOK);

		JLabel lblInfo = new JLabel("");
		lblInfo.setFont(new Font("Tahoma", Font.PLAIN, 10));
		lblInfo.setIcon(new ImageIcon(this.getClass().getResource("/information.png")));
		this.contentPane.add(lblInfo, BorderLayout.WEST);
	}

	private void fermerPanierIndisponible(JButton btnOK) {
		btnOK.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				FEN_PanierIndisponible.this.setVisible(false);
			}
		});
	}

}
