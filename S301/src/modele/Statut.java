package modele;

import java.util.Objects;

public class Statut {
	
	private String grade;
	private float nbHeurSt;
	
	public Statut(String grade, float nbHeurSt) {
		this.grade = grade;
		this.nbHeurSt = nbHeurSt;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public float getNbHeurSt() {
		return nbHeurSt;
	}

	public void setNbHeurSt(float nbHeurSt) {
		this.nbHeurSt = nbHeurSt;
	}

	@Override
	public int hashCode() {
		return Objects.hash(grade);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Statut)) {
			return false;
		}
		Statut other = (Statut) obj;
		return Objects.equals(grade, other.grade);
	}

	@Override
	public String toString() {
		return "Statut [grade=" + grade + ", nbHeurSt=" + nbHeurSt + "]";
	}
}
