package modele;

import java.util.Objects;

public class Groupe {
	
	private String grpC;
	private int eff;
	private Formation annee;

	public Groupe(String grpC, int eff, Formation form) {
		this.grpC = grpC;
		this.eff = eff;
		this.annee = form;
	}

	public String getGrpC() {
		return grpC;
	}

	public void setGrpC(String grpC) {
		this.grpC = grpC;
	}

	public int getEff() {
		return eff;
	}

	public void setEff(int eff) {
		this.eff = eff;
	}

	public Formation getAnnee() {
		return this.annee;
	}

	public void setAnnee(Formation annee) {
		this.annee = annee;
	}

	@Override
	public int hashCode() {
		return Objects.hash(grpC);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Groupe)) {
			return false;
		}
		Groupe other = (Groupe) obj;
		return Objects.equals(grpC, other.grpC);
	}

	@Override
	public String toString() {
		return "Groupe [grpC=" + grpC + ", eff=" + eff + ", annee=" + annee + "]";
	}
}
