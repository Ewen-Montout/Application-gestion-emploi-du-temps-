package vue;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.JPasswordField;
import javax.swing.JButton;

import controleur.GestionConnexion;

public class Connexion extends JInternalFrame {

	private static final long serialVersionUID = 1L;
	private JTextField txtLogin;
	private JPasswordField passwordField;
	
	private GestionConnexion gestionClic;


	/**
	 * Create the frame.
	 */
	public Connexion() {
		setBounds(100, 100, 450, 235);
		getContentPane().setLayout(null);
		
		txtLogin = new JTextField();
		txtLogin.setToolTipText("Login");
		txtLogin.setBounds(131, 43, 250, 20);
		getContentPane().add(txtLogin);
		txtLogin.setColumns(10);
		
		JLabel lblNewLabelLogin = new JLabel("Login");
		lblNewLabelLogin.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabelLogin.setToolTipText("");
		lblNewLabelLogin.setBounds(65, 46, 56, 14);
		getContentPane().add(lblNewLabelLogin);
		
		JLabel lblNewLabelMDP = new JLabel("Mot de passe");
		lblNewLabelMDP.setToolTipText("");
		lblNewLabelMDP.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabelMDP.setBounds(30, 92, 91, 14);
		getContentPane().add(lblNewLabelMDP);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(131, 89, 250, 20);
		getContentPane().add(passwordField);
		
		gestionClic = new GestionConnexion(null, this, null);
		
		JButton btnValider = new JButton("Connexion");
		btnValider.addActionListener(this.gestionClic);
		btnValider.setBounds(90, 150, 89, 23);
		getContentPane().add(btnValider);
		
		JButton btnAnnuler = new JButton("Annuler");
		btnAnnuler.addActionListener(this.gestionClic);
		btnAnnuler.setBounds(250, 150, 89, 23);
		getContentPane().add(btnAnnuler);

	}
}
