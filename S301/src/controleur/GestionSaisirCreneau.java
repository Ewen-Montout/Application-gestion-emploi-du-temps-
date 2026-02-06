package controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JTable;

public class GestionSaisirCreneau implements ActionListener {

	private vue.SaisirCreneau saisieCreneau;
	private JTable TableCreneaux;
	
	public GestionSaisirCreneau(vue.SaisirCreneau creneau, JTable TableCren) {
		this.saisieCreneau = creneau;
		this.TableCreneaux = TableCren;
	}
	
	public void actionPerformed(ActionEvent e) {
		switch (e.getActionCommand()) {
			case "Insérer":
				break;
			case "Annuler":
				this.saisieCreneau.dispose();
			default:
				break;
		}
	}
}
