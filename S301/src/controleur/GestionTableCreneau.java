package controleur;

import javax.swing.JTable;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class GestionTableCreneau implements ListSelectionListener {

	private vue.AfficherCreneau fenAfficherCreneau;

	public GestionTableCreneau(vue.AfficherCreneau fenAffCren) {
		this.fenAfficherCreneau = fenAffCren;
	}

	public void viderTable(JTable table) {
		for (int i = 0; i <= this.fenAfficherCreneau.getCreneaux().getRowCount(); i++) {
			for (int j = 0; j <= this.fenAfficherCreneau.getCreneaux().getColumnCount(); j++) {
				this.fenAfficherCreneau.getCreneaux().setValueAt(null, i, j);
			}
		}
	}

	@Override
	public void valueChanged(ListSelectionEvent e) {
		// TODO Auto-generated method stub
		
	}

}
