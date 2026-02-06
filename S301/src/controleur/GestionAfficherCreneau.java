package controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.table.DefaultTableModel;

import modele.Groupe;
import modele.Mat;
import vue.FenetrePrincipale;
import vue.SaisirCreneau;

public class GestionAfficherCreneau implements ActionListener {

	private vue.FenetrePrincipale fenPrincipale;
	private vue.Connexion fenConnexion;
	private vue.AfficherCreneau fenCreneau;
	private modele.dao.DaoCreneau modeleDAO;
	
	public GestionAfficherCreneau(vue.FenetrePrincipale fen, vue.Connexion connexion, vue.AfficherCreneau creneau) {
		this.fenPrincipale = fen;
		this.fenConnexion = connexion;
		this.fenCreneau = creneau;
		this.modeleDAO = new modele.dao.DaoCreneau();
	}
	
	public modele.Creneau lireLigneTable(int numLigne) {
		if (numLigne > this.fenCreneau.getCreneaux().getRowCount()
				|| numLigne < 0) {
			return null;
		}
		String debsemC = (String) this.fenCreneau.getCreneaux().getValueAt(numLigne, 0);
		String jourC = (String) this.fenCreneau.getCreneaux().getValueAt(numLigne, 1);
		String heureDC = (String) this.fenCreneau.getCreneaux().getValueAt(numLigne, 2);
		String typeC = (String) this.fenCreneau.getCreneaux().getValueAt(numLigne, 3);
		String heureFC = (String) this.fenCreneau.getCreneaux().getValueAt(numLigne, 4);
		Mat mat = (Mat) this.fenCreneau.getCreneaux().getValueAt(numLigne, 5);
		Groupe grpC = (Groupe) this.fenCreneau.getCreneaux().getValueAt(numLigne, 6);
		return new modele.Creneau(debsemC, jourC, heureDC, typeC, heureFC, mat, grpC);
	}
	
	public void ecrireLigneTable(modele.Creneau cren) {
		int newRow = this.fenCreneau.getCreneaux().getRowCount() + 1;
		this.fenCreneau.getCreneaux().setValueAt(cren.getDebsemC(), newRow, 0);
		this.fenCreneau.getCreneaux().setValueAt(cren.getJourC(), newRow, 1);
		this.fenCreneau.getCreneaux().setValueAt(cren.getHeureDC(), newRow, 2);
		this.fenCreneau.getCreneaux().setValueAt(cren.getTypeC(), newRow, 3);
		this.fenCreneau.getCreneaux().setValueAt(cren.getHeureFC(), newRow, 4);
		this.fenCreneau.getCreneaux().setValueAt(cren.getMatC(), newRow, 5);
		this.fenCreneau.getCreneaux().setValueAt(cren.getGrpC(), newRow, 6);
	}
	
	public void actionPerformed(ActionEvent e) {
		switch (e.getActionCommand()) {
			case "Charger":
				List<modele.Creneau> listeCren = this.modeleDAO.findAll();
				DefaultTableModel modeleTable = (DefaultTableModel) this.fenCreneau.getCreneaux().getModel();
				modeleTable.setRowCount(listeCren.size());
				
				for (int i = 0; i <= listeCren.size(); i++) {
					ecrireLigneTable(listeCren.get(i));
				}
				break;
				
			case "Insérer":
				new SaisirCreneau();
				SaisirCreneau fenSaisieCren = new SaisirCreneau();
				this.fenPrincipale = (FenetrePrincipale) this.fenCreneau.getTopLevelAncestor();
				this.fenPrincipale.getLayeredPane().add(fenSaisieCren);
				fenSaisieCren.setVisible(true);
				fenSaisieCren.moveToFront();
				break;
				
				
				// À faire
			case "Mise à jour":
				int numLigne = this.fenCreneau.getCreneaux().getSelectedRow();
				if (numLigne >= 0) {
					modele.Creneau c = lireLigneTable(numLigne);
					modele.Creneau c2 = findById(c.getDebsemC(), c.getJourC(), c.getHeureDC(), c.getGrpC().toString());
					
					modeleDAO.update(new modele.Creneau(debsemC, jourC, heureDC, typeC, heureFC, mat, grpC));
				}
				break;
				
			case "Supprimer":
				break;
			case "Annuler":
				this.fenCreneau.dispose();
				break;
			default:
				break;
		}
	}
}
