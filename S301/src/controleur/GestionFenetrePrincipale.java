package controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import vue.AfficherCreneau;
import vue.Connexion;

public class GestionFenetrePrincipale implements ActionListener {
	
	private vue.FenetrePrincipale fenPrincipale;
	private vue.Connexion fenConnexion;
	private vue.AfficherCreneau fenCreneau;

	
	public GestionFenetrePrincipale(vue.FenetrePrincipale fen, vue.Connexion connexion, vue.AfficherCreneau creneau) {
		this.fenPrincipale = fen;
		this.fenConnexion = connexion;
		this.fenCreneau = creneau;
	}
	
	public void actionPerformed(ActionEvent e) {
		switch (e.getActionCommand()) {
			case "Quitter":
				this.fenPrincipale.dispose();
				break;
			case "Connexion":
				this.fenConnexion = new Connexion();
				this.fenPrincipale.getLayeredPane().add(this.fenConnexion);
				this.fenConnexion.setVisible(true);
				break;
			case "Déconnexion":
				this.fenPrincipale.activerItems(false);
				break;
			case "Créneau":
				this.fenCreneau = new AfficherCreneau();
				this.fenPrincipale.getLayeredPane().add(this.fenCreneau);
				this.fenCreneau.setVisible(true);
				break;
			default:
				break;
		}
	}
}
