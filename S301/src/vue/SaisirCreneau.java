package vue;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;

import controleur.GestionSaisirCreneau;

public class SaisirCreneau extends JInternalFrame {

	private static final long serialVersionUID = 1L;
	private JTextField textFieldDebsemc;
	private JTextField textFieldJourc;
	private JTextField textFieldHeureDC;
	private JTextField textFieldIdGrpC;
	private JTextField textHeureFC;
	private JTextField textTypeC;
	private JLabel lblInsTypeC;
	private JButton btnInsInsérer;
	private JButton btnInsAnnuler;

	private GestionSaisirCreneau gestionClic;

	/**
	 * Create the frame.
	 */
	public SaisirCreneau() {
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(null);
		
		JLabel lblInsDebsemc = new JLabel("DebsemC");
		lblInsDebsemc.setBounds(25, 25, 65, 14);
		getContentPane().add(lblInsDebsemc);
		
		textFieldDebsemc = new JTextField();
		textFieldDebsemc.setBounds(130, 22, 245, 20);
		getContentPane().add(textFieldDebsemc);
		textFieldDebsemc.setColumns(10);
		
		JLabel lblInsJourc = new JLabel("JourC");
		lblInsJourc.setBounds(25, 55, 54, 14);
		getContentPane().add(lblInsJourc);
		
		textFieldJourc = new JTextField();
		textFieldJourc.setColumns(10);
		textFieldJourc.setBounds(130, 53, 245, 20);
		getContentPane().add(textFieldJourc);
		
		textFieldHeureDC = new JTextField();
		textFieldHeureDC.setColumns(10);
		textFieldHeureDC.setBounds(130, 83, 245, 20);
		getContentPane().add(textFieldHeureDC);
		
		textFieldIdGrpC = new JTextField();
		textFieldIdGrpC.setColumns(10);
		textFieldIdGrpC.setBounds(130, 114, 245, 20);
		getContentPane().add(textFieldIdGrpC);
		
		textHeureFC = new JTextField();
		textHeureFC.setColumns(10);
		textHeureFC.setBounds(130, 145, 245, 20);
		getContentPane().add(textHeureFC);
		
		textTypeC = new JTextField();
		textTypeC.setColumns(10);
		textTypeC.setBounds(130, 176, 245, 20);
		getContentPane().add(textTypeC);
		
		JLabel lblInsHeureDC = new JLabel("HeureDC");
		lblInsHeureDC.setBounds(25, 86, 54, 14);
		getContentPane().add(lblInsHeureDC);
		
		JLabel lblInsGrpc = new JLabel("Identifiant GrpC");
		lblInsGrpc.setBounds(25, 117, 95, 14);
		getContentPane().add(lblInsGrpc);
		
		JLabel lblInsHeureFC = new JLabel("HeureFC");
		lblInsHeureFC.setBounds(25, 148, 54, 14);
		getContentPane().add(lblInsHeureFC);
		
		lblInsTypeC = new JLabel("TypeC");
		lblInsTypeC.setBounds(25, 179, 54, 14);
		getContentPane().add(lblInsTypeC);
		
		gestionClic = new GestionSaisirCreneau(this, null);
		
		btnInsInsérer = new JButton("Insérer");
		btnInsInsérer.addActionListener(this.gestionClic);
		btnInsInsérer.setBounds(60, 225, 89, 23);
		getContentPane().add(btnInsInsérer);
		
		btnInsAnnuler = new JButton("Annuler");
		btnInsAnnuler.addActionListener(this.gestionClic);
		btnInsAnnuler.setBounds(260, 225, 89, 23);
		getContentPane().add(btnInsAnnuler);
	}
}
