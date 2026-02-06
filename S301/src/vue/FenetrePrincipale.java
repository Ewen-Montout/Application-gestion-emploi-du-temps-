package vue;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JLayeredPane;

import controleur.GestionFenetrePrincipale;

public class FenetrePrincipale extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLayeredPane layeredPane; 
 
	private boolean estConnecte = false;
	
	private JMenuItem mntmNewMenuItem_1;
	private JMenuItem mntmNewMenuItem_2;
	private JMenuItem mntmNewMenuItem_3;
	
	private GestionFenetrePrincipale gestionClic;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FenetrePrincipale frame = new FenetrePrincipale();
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
	public FenetrePrincipale() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1000, 750);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JMenuBar menuBar = new JMenuBar();
		menuBar.setBounds(40, 44, 188, 22);
		contentPane.add(menuBar);
		
		JMenu mnNewMenu = new JMenu("Fichier");
		menuBar.add(mnNewMenu);
		
		gestionClic = new GestionFenetrePrincipale(this, null, null);
		
		JMenuItem mntmNewMenuItemQuitter = new JMenuItem("Quitter");
		mntmNewMenuItemQuitter.addActionListener(this.gestionClic);
		mnNewMenu.add(mntmNewMenuItemQuitter);
		
		JMenu mnNewMenu_1 = new JMenu("Connexion");
		menuBar.add(mnNewMenu_1);
		
		mntmNewMenuItem_1 = new JMenuItem("Connexion");
		mntmNewMenuItem_1.addActionListener(this.gestionClic);
		mnNewMenu_1.add(mntmNewMenuItem_1);
		
		mntmNewMenuItem_2 = new JMenuItem("Déconnexion");
		mntmNewMenuItem_2.addActionListener(this.gestionClic);
		mnNewMenu_1.add(mntmNewMenuItem_2);
		
		JMenu mnNewMenu_2 = new JMenu("Affichage");
		menuBar.add(mnNewMenu_2);
		
		mntmNewMenuItem_3 = new JMenuItem("Créneau");
		mntmNewMenuItem_3.addActionListener(this.gestionClic);
		mnNewMenu_2.add(mntmNewMenuItem_3);
		
		layeredPane = new JLayeredPane();
		layeredPane.setBounds(40, 44, 900, 700);
		contentPane.add(layeredPane);
		
		activerItems(this.estConnecte);
	}
	
	public void activerItems(boolean b) {
		this.estConnecte = b;
		mntmNewMenuItem_1.setEnabled(!b);
		mntmNewMenuItem_2.setEnabled(b);
		mntmNewMenuItem_3.setEnabled(b);
		}
}
