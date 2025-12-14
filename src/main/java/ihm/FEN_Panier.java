package ihm;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.AbstractCellEditor;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;

import modèle.LigneCommande;
import modèle.OutilsBaseDonneesTomates;
import modèle.Panier;
import modèle.Tomates;

public class FEN_Panier extends JFrame {

	private Tomates ListeTomates = OutilsBaseDonneesTomates
			.générationBaseDeTomates(".\\src\\main\\resources\\data\\tomates.json");
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable tablePanier;
	private JTextField sousTotal_input;
	private JTextField exped_input;
	private JTextField total_input;
	private Panier panier = new Panier();

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				Panier panier = new Panier();
				FEN_Panier frame = new FEN_Panier(panier);
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public FEN_Panier(Panier p) {
		this.setTitle("Ô'Tomates");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(100, 100, 450, 300);
		this.contentPane = new JPanel();
		this.contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		this.setContentPane(this.contentPane);
		this.contentPane.setLayout(new BoxLayout(this.contentPane, BoxLayout.Y_AXIS));

		JPanel header = new JPanel();
		header.setMaximumSize(new Dimension(32767, 125));
		header.setAlignmentY(Component.TOP_ALIGNMENT);
		this.contentPane.add(header);
		header.setLayout(new BoxLayout(header, BoxLayout.X_AXIS));

		JLabel img = new JLabel("");
		img.setHorizontalAlignment(SwingConstants.LEFT);
		img.setIcon(new ImageIcon(this.getClass().getResource("/PetitPanier3.png")));
		header.add(img);

		JLabel title = new JLabel("Votre panier");
		title.setHorizontalAlignment(SwingConstants.LEFT);
		title.setForeground(new Color(0, 128, 0));
		title.setFont(new Font("Segoe Print", Font.BOLD, 28));
		header.add(title);

		JPanel tab_container = new JPanel();
		tab_container.setFont(new Font("Tahoma", Font.PLAIN, 16));
		this.contentPane.add(tab_container);
		tab_container.setLayout(new GridLayout(0, 1, 0, 0));
		JScrollPane scrollPane = new JScrollPane();
		tab_container.add(scrollPane);

		this.tablePanier = new JTable();
		scrollPane.setViewportView(this.tablePanier);
		this.tablePanier.setMaximumSize(new Dimension(0, 400));
		this.tablePanier.setAlignmentY(0.0f);
		this.tablePanier.setAlignmentX(0.0f);
		this.tablePanier.setOpaque(false);
		this.créerTablePanier();
		this.genererTablePanier(p);

		JPanel recapitualif_container = new JPanel();
		this.contentPane.add(recapitualif_container);
		recapitualif_container.setLayout(new BoxLayout(recapitualif_container, BoxLayout.X_AXIS));

		JPanel recalcBtn_container = new JPanel();
		recapitualif_container.add(recalcBtn_container);
		recalcBtn_container.setLayout(new BoxLayout(recalcBtn_container, BoxLayout.X_AXIS));

		JButton btnRecalc = new JButton("Recalculer le panier");
		this.faireRecalculPanier(btnRecalc, p);
		recalcBtn_container.add(btnRecalc);

		JPanel recap_container = new JPanel();
		recapitualif_container.add(recap_container);
		recap_container.setLayout(new BoxLayout(recap_container, BoxLayout.Y_AXIS));

		JPanel sousTotal_field = new JPanel();
		sousTotal_field.setMaximumSize(new Dimension(32767, 30));
		sousTotal_field.setLayout(new FlowLayout(FlowLayout.RIGHT, 0, 0));
		recap_container.add(sousTotal_field);

		JLabel lab_sousTotal = new JLabel("Sous-Total : ");
		sousTotal_field.add(lab_sousTotal);

		this.sousTotal_input = new JTextField();
		this.sousTotal_input.setEditable(false);
		this.sousTotal_input.setText(String.valueOf(p.getSousTotal()));
		sousTotal_field.add(this.sousTotal_input);
		this.sousTotal_input.setColumns(10);

		JPanel exped_field = new JPanel();
		exped_field.setMaximumSize(new Dimension(32767, 30));
		exped_field.setLayout(new FlowLayout(FlowLayout.RIGHT, 0, 0));
		recap_container.add(exped_field);

		JLabel lab_exped = new JLabel("Expédition (forfait) : ");
		exped_field.add(lab_exped);

		this.exped_input = new JTextField();
		this.exped_input.setEditable(false);
		this.exped_input.setText(String.valueOf(5.50));
		this.exped_input.setColumns(10);
		exped_field.add(this.exped_input);

		JPanel total_field = new JPanel();
		total_field.setMaximumSize(new Dimension(32767, 30));
		total_field.setLayout(new FlowLayout(FlowLayout.RIGHT, 0, 0));
		recap_container.add(total_field);

		JLabel lab_total = new JLabel("TOTAL : ");
		total_field.add(lab_total);

		this.total_input = new JTextField();
		this.total_input.setEditable(false);
		this.total_input.setText(String.valueOf(p.getPrixTotal()));
		this.total_input.setColumns(10);
		total_field.add(this.total_input);

		JPanel actions_container = new JPanel();
		actions_container.setMaximumSize(new Dimension(32767, 64));
		this.contentPane.add(actions_container);
		actions_container.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));

		JButton btnValiderPanier = new JButton("Valider le panier");
		this.nouvelAchat(btnValiderPanier, p);
		actions_container.add(btnValiderPanier);

		JButton btnViderLePanier = new JButton("Vider le panier");
		this.viderPanier(btnViderLePanier, p);
		actions_container.add(btnViderLePanier);

		JButton btnContinuerLesAchats = new JButton("Continuer les achats");
		this.continuer_achats(btnContinuerLesAchats);
		actions_container.add(btnContinuerLesAchats);
	}

	public Panier getPanier() {
		return this.panier;
	}

	private void créerTablePanier() {
		this.tablePanier.setModel(
				new DefaultTableModel(new Object[][] {}, new String[] { "", "produit", "prix", "quantité", "total" }) {
					Class[] columnTypes = new Class[] { ImageIcon.class, String.class, Float.class, Float.class,
							Float.class };

					@Override
					public Class getColumnClass(int columnIndex) {
						return this.columnTypes[columnIndex];
					}
				});
		this.tablePanier.setRowHeight(45);

		this.tablePanier.getColumnModel().getColumn(3).setCellEditor(new SpinnerEditor());
	}

	public void genererTablePanier(Panier panier) {
		DefaultTableModel model = (DefaultTableModel) FEN_Panier.this.tablePanier.getModel();
		model.setRowCount(0);
		for (LigneCommande ligne : panier.getLignes()) {
			model.addRow(new Object[] { ligne.getImage(), ligne.getTomate().getDésignation(),
					ligne.getTomate().getPrixTTC(), ligne.getQuantite(), ligne.getPrix() });
		}
	}

	private void nouvelAchat(JButton btnValiderPanier, Panier p) {
		btnValiderPanier.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				FEN_Achat frame = new FEN_Achat(p);
				frame.setVisible(true);
			}
		});
	}

	private void continuer_achats(JButton btnContinuerLesAchats) {
		btnContinuerLesAchats.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				FEN_Panier.this.setVisible(false);
			}
		});
	}

	private void viderPanier(JButton btnViderLePanier, Panier p) {
		btnViderLePanier.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				FEN_ConfirmationVidagePanier confirmation = new FEN_ConfirmationVidagePanier(p, FEN_Panier.this);
				confirmation.setVisible(true);
			}
		});
	}

	private void faireRecalculPanier(JButton btnRecalc, Panier p) {
		btnRecalc.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				OutilsBaseDonneesTomates.générationBaseDeTomates(".\\src\\main\\resources\\data\\tomates.json");
				for (int i = 0; i < FEN_Panier.this.tablePanier.getRowCount(); i++) {
					float ancienneQuantite = ((float) FEN_Panier.this.tablePanier.getValueAt(i, 4)
							/ (float) FEN_Panier.this.tablePanier.getValueAt(i, 2));
					SpinnerEditor spinnerQuantite = (SpinnerEditor) FEN_Panier.this.tablePanier.getCellEditor(i, 3);
					Double nouvelleQuantiteDouble = (Double) spinnerQuantite.getCellEditorValue();
					float nouvelleQuantite = nouvelleQuantiteDouble.floatValue();
					String nomTomate = (String) FEN_Panier.this.tablePanier.getValueAt(i, 1);
					int ancienStock = (FEN_Panier.this.ListeTomates.getTomate(nomTomate).getStock());

					if (nouvelleQuantite > ancienneQuantite + ancienStock) {
						FEN_Panier.this.tablePanier.setValueAt(ancienneQuantite + ancienStock, i, 3);
						nouvelleQuantite = ancienneQuantite + ancienStock;
					}
					if (nouvelleQuantite < 0.0F) {
						FEN_Panier.this.tablePanier.setValueAt(0.0F, i, 3);
						nouvelleQuantite = 0.0F;
					}
					p.getLignes().get(i).setQuantite(nouvelleQuantite);

					float difference = nouvelleQuantite - ancienneQuantite;
					FEN_Panier.this.ListeTomates.getTomate(nomTomate).setStock(ancienStock - Math.round(difference));
				}
				p.recalculerPanier();
				OutilsBaseDonneesTomates.sauvegarderBaseDeTomates(FEN_Panier.this.ListeTomates,
						".\\src\\main\\resources\\data\\tomates.json");
				FEN_Panier.this.ListeTomates = OutilsBaseDonneesTomates
						.générationBaseDeTomates(".\\src\\main\\resources\\data\\tomates.json");
				ihm.FEN_Galery.miseAJourBaseTomates();
				FEN_Panier.this.sousTotal_input.setText(String.valueOf(p.getSousTotal()));
				FEN_Panier.this.total_input.setText(String.valueOf(p.getPrixTotal()));
				if (p.getSousTotal() == 0.0F) {
					FEN_Panier.this.setVisible(false);
				}
			}
		});
	}

	// Class pour permettre l'utilisation du JSpinner dans une Jtable
	class SpinnerEditor extends AbstractCellEditor implements TableCellEditor {
		private final JSpinner spinner;

		public SpinnerEditor() {
			this.spinner = new JSpinner(new SpinnerNumberModel(1.0F, 0.0F, 1000.0F, 1.0F));
			this.spinner.setBorder(null);
		}

		@Override
		public Object getCellEditorValue() {
			return this.spinner.getValue();
		}

		@Override
		public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row,
				int column) {
			this.spinner.setValue(value);
			return this.spinner;
		}
	}
}
