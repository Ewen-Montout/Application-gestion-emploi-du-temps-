package modele;

import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;

public class Creneau {
	
	private String debsemC;
	private String jourC;
	private String heureDC;
	private String typeC;
	private String heureFC;
	
	private Groupe grpC;
	private Collection<Enseignant> ensC;
	private Collection<Salle> salC;
	private Mat mat;
	
	
	public Creneau(String debsemC, String jourC, String heureDC, String typeC,
			String heureFC, Mat mat, Groupe grpC) {
		this.debsemC = debsemC;
		this.jourC = jourC;
		this.heureDC = heureDC;
		this.typeC = typeC;
		this.heureFC = heureFC;
		this.grpC = grpC;
		this.ensC = new HashSet<Enseignant>();
		this.salC = new HashSet<Salle>();
		this.mat = mat;
	}


	public String getDebsemC() {
		return debsemC;
	}


	public void setDebsemC(String debsemC) {
		this.debsemC = debsemC;
	}


	public String getJourC() {
		return jourC;
	}


	public void setJourC(String jourC) {
		this.jourC = jourC;
	}


	public String getHeureDC() {
		return heureDC;
	}


	public void setHeureDC(String heureDC) {
		this.heureDC = heureDC;
	}


	public String getTypeC() {
		return typeC;
	}


	public void setTypeC(String typeC) {
		this.typeC = typeC;
	}


	public String getHeureFC() {
		return heureFC;
	}


	public void setHeureFC(String heureFC) {
		this.heureFC = heureFC;
	}


	public Groupe getGrpC() {
		return this.grpC;
	}


	public void setGrpC(Groupe grpC) {
		this.grpC = grpC;
	}


	public Collection<Enseignant> getEnsC() {
		return ensC;
	}


	public void setEnsC(Collection<Enseignant> ensC) {
		this.ensC = ensC;
	}


	public Collection<Salle> getSalC() {
		return salC;
	}


	public void setSalC(Collection<Salle> salC) {
		this.salC = salC;
	}


	public Mat getMatC() {
		return mat;
	}


	public void setMatC(Mat mat) {
		this.mat = mat;
	}


	@Override
	public int hashCode() {
		return Objects.hash(debsemC, heureDC, jourC);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Creneau)) {
			return false;
		}
		Creneau other = (Creneau) obj;
		return Objects.equals(debsemC, other.debsemC) && Objects.equals(heureDC, other.heureDC)
				&& Objects.equals(jourC, other.jourC) && Objects.equals(grpC, other.getGrpC());
	}


	@Override
	public String toString() {
		return "Creneau [debsemC=" + debsemC + ", jourC=" + jourC + ", heureDC=" + heureDC + ", typeC=" + typeC
				+ ", heureFC=" + heureFC + ", grpC=" + grpC + ", ensC=" + ensC + ", salC=" + salC + ", mat=" + mat
				+ "]";
	}
}
