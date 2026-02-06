package controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import vue.FenetrePrincipale;

public class GestionConnexion implements ActionListener {

	private vue.FenetrePrincipale fenPrincipale;
	private vue.Connexion fenConnexion;
	private vue.AfficherCreneau fenCreneau;
	
	public GestionConnexion(vue.FenetrePrincipale fen, vue.Connexion connexion, vue.AfficherCreneau creneau) {
		this.fenPrincipale = fen;
		this.fenConnexion = connexion;
		this.fenCreneau = creneau;
	}
	
	public void actionPerformed(ActionEvent e) {
		switch (e.getActionCommand()) {
			case "Connexion":
				this.fenPrincipale = (FenetrePrincipale) this.fenConnexion.getTopLevelAncestor();
				this.fenPrincipale.activerItems(true);
				this.fenConnexion.dispose();
				break;
			case "Annuler":
				this.fenConnexion.dispose();
				break;
			default:
				break;
		}
	}
}
