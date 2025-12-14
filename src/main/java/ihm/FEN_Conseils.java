package ihm;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import modèle.Tomates;

public class FEN_Conseils extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextArea txtConseilsDeCulture;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {
				try {
					FEN_Conseils frame = new FEN_Conseils();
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
	public FEN_Conseils() {
		this.setTitle("Ô'Tomates");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(100, 100, 556, 380);
		this.contentPane = new JPanel();
		this.contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		this.setContentPane(this.contentPane);
		this.contentPane.setLayout(new BorderLayout(0, 0));

		JPanel header = new JPanel();
		this.contentPane.add(header, BorderLayout.NORTH);

		JLabel lblNewLabel = new JLabel("Conseils de culture");
		lblNewLabel.setForeground(new Color(0, 138, 0));
		lblNewLabel.setFont(new Font("Segoe Print", Font.BOLD, 30));
		header.add(lblNewLabel);

		JPanel body = new JPanel();
		this.contentPane.add(body, BorderLayout.CENTER);
		body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));

		JPanel intro = new JPanel();
		intro.setMaximumSize(new Dimension(32767, 170));
		intro.setBorder(new LineBorder(new Color(0, 138, 0)));
		body.add(intro);
		intro.setLayout(new BoxLayout(intro, BoxLayout.X_AXIS));

		this.txtConseilsDeCulture = new JTextArea();
		this.txtConseilsDeCulture.setTabSize(4);
		intro.add(this.txtConseilsDeCulture);
		this.txtConseilsDeCulture.setEditable(false);
		this.txtConseilsDeCulture.setForeground(new Color(0, 138, 0));
		this.txtConseilsDeCulture.setFont(new Font("Segoe Print", Font.BOLD, 18));
		this.txtConseilsDeCulture.setText(Tomates.CONSEILS_DE_CULTURE_TITRE);
		this.txtConseilsDeCulture.setColumns(10);

		JScrollPane description = new JScrollPane();
		body.add(description);

		JTextArea txtrSemisDmarrez = new JTextArea();
		txtrSemisDmarrez.setLineWrap(true);
		txtrSemisDmarrez.setTabSize(24);
		txtrSemisDmarrez.setFont(new Font("Arial", Font.PLAIN, 16));
		txtrSemisDmarrez.setText(Tomates.CONSEILS_DE_CULTURE);
		description.setViewportView(txtrSemisDmarrez);

		JPanel footer = new JPanel();
		FlowLayout flowLayout = (FlowLayout) footer.getLayout();
		flowLayout.setAlignment(FlowLayout.RIGHT);
		footer.setAlignmentX(Component.RIGHT_ALIGNMENT);
		this.contentPane.add(footer, BorderLayout.SOUTH);

		JButton btn_ok = new JButton("OK");
		btn_ok.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				FEN_Conseils.this.setVisible(false);
			}
		});
		btn_ok.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
			}
		});
		footer.add(btn_ok);
	}

}
