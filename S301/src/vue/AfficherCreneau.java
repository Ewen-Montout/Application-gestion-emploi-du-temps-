package vue;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import javax.swing.JScrollPane;

import controleur.GestionAfficherCreneau;
import controleur.GestionTableCreneau;

public class AfficherCreneau extends JInternalFrame {

	private static final long serialVersionUID = 1L;
	private JTable creneaux;
	private JTable matiere;
	private JTable salles;
	private JTable enseignants;
	
	private SaisirCreneau fenInsCreneau;
	private GestionAfficherCreneau gestionClic;
	private GestionTableCreneau gestionTable;


	/**
	 * Create the frame.
	 */
	public AfficherCreneau() {
		setBounds(100, 100, 750, 550);
		getContentPane().setLayout(null);

		JLabel lblCreneaux = new JLabel("Creneaux");
		lblCreneaux.setBounds(10, 11, 64, 14);
		getContentPane().add(lblCreneaux);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(20, 36, 704, 176);
		getContentPane().add(scrollPane);

		creneaux = new JTable();
		scrollPane.setViewportView(creneaux);
		creneaux.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
			},
			new String[] {
				"DebsemC", "JourC", "HeureDC", "HeureFC", "TypeC", "GrpC"
			}
		) {
			Class[] columnTypes = new Class[] {
				String.class, Object.class, Object.class, Object.class, Object.class, Object.class
			};
			
			public Class getColumnClass(int columnIndex) {
				return columnTypes[columnIndex];
			}
			boolean[] columnEditables = new boolean[] {
				false, true, true, true, true, true
			};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});

		JLabel lblMatiere = new JLabel("Matière");
		lblMatiere.setBounds(10, 223, 54, 14);
		getContentPane().add(lblMatiere);

		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(20, 240, 225, 80);
		getContentPane().add(scrollPane_1);

		matiere = new JTable();
		scrollPane_1.setViewportView(matiere);
		matiere.setEnabled(false);
		matiere.setModel(new DefaultTableModel(
				new Object[][] { { null, null }, { null, null }, { null, null }, { null, null }, { null, null }, },
				new String[] { "MatC", "IntC" }) {
			Class[] columnTypes = new Class[] { String.class, Object.class };

			public Class getColumnClass(int columnIndex) {
				return columnTypes[columnIndex];
			}
		});

		JLabel lblSalle = new JLabel("Salle");
		lblSalle.setBounds(420, 223, 46, 14);
		getContentPane().add(lblSalle);

		JScrollPane scrollPane_2 = new JScrollPane();
		scrollPane_2.setBounds(430, 248, 294, 191);
		getContentPane().add(scrollPane_2);

		salles = new JTable();
		scrollPane_2.setViewportView(salles);
		salles.setEnabled(false);
		salles.setModel(
				new DefaultTableModel(
						new Object[][] { { null, null, null }, { null, null, null }, { null, null, null },
								{ null, null, null }, { null, null, null }, { null, null, null }, { null, null, null },
								{ null, null, null }, { null, null, null }, { null, null, null }, { null, null, null },
								{ null, null, null }, { null, null, null }, { null, null, null }, { null, null, null },
								{ null, null, null }, { null, null, null }, },
						new String[] { "NSalle", "TSal", "Capacite" }) {
					Class[] columnTypes = new Class[] { String.class, String.class, String.class };

					public Class getColumnClass(int columnIndex) {
						return columnTypes[columnIndex];
					}
				});

		JLabel lblEnseignant = new JLabel("Enseignant");
		lblEnseignant.setBounds(10, 331, 77, 14);
		getContentPane().add(lblEnseignant);

		JScrollPane scrollPane_3 = new JScrollPane();
		scrollPane_3.setBounds(20, 356, 350, 90);
		getContentPane().add(scrollPane_3);

		enseignants = new JTable();
		scrollPane_3.setViewportView(enseignants);
		enseignants.setEnabled(false);
		enseignants.setModel(new DefaultTableModel(
				new Object[][] { { null, null, null, null }, { null, null, null, null }, { null, null, null, null },
						{ null, null, null, null }, { null, null, null, null }, { null, null, null, null },
						{ null, null, null, null }, { null, null, null, null }, { null, null, null, null }, },
				new String[] { "IdEnseign", "Nom", "Prenom", "Statut" }) {
			Class[] columnTypes = new Class[] { String.class, String.class, String.class, String.class };

			public Class getColumnClass(int columnIndex) {
				return columnTypes[columnIndex];
			}
		});

		gestionClic = new GestionAfficherCreneau(null, null, this);
		gestionTable = new GestionTableCreneau(this);
		
		JButton btnCharger = new JButton("Charger");
		btnCharger.addActionListener(this.gestionClic);
		btnCharger.setBounds(48, 475, 89, 23);
		getContentPane().add(btnCharger);

		JButton btnInserer = new JButton("Insérer");
		btnInserer.setBounds(190, 475, 89, 23);
		btnInserer.addActionListener(this.gestionClic);
		getContentPane().add(btnInserer);

		JButton btnMaj = new JButton("Mise à jour");
		btnMaj.addActionListener(this.gestionClic);
		btnMaj.setBounds(325, 475, 89, 23);
		getContentPane().add(btnMaj);

		JButton btnSupprimer = new JButton("Supprimer");
		btnSupprimer.addActionListener(this.gestionClic);
		btnSupprimer.setBounds(460, 475, 89, 23);
		getContentPane().add(btnSupprimer);

		JButton btnAnnuler = new JButton("Annuler");
		btnAnnuler.addActionListener(this.gestionClic);
		btnAnnuler.setBounds(599, 475, 89, 23);
		getContentPane().add(btnAnnuler);
		
		this.creneaux.getSelectionModel().addListSelectionListener(this.gestionTable);
	}

	public SaisirCreneau getFenInsCreneau() {
		return fenInsCreneau;
	}

	public JTable getCreneaux() {
		return creneaux;
	}

	public JTable getMatiere() {
		return matiere;
	}

	public JTable getSalles() {
		return salles;
	}

	public JTable getEnseignants() {
		return enseignants;
	}
}
