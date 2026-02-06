package modele;

import java.util.Objects;

public class Enseignant {

	private String idEnseign;
	private String nom;
	private String prenom;
	private float nbHDisp;
	private Statut statut;
	
	public Enseignant(String idEnseign, String nom, String prenom,
			float nbHDisp, Statut stat) {
		this.idEnseign = idEnseign;
		this.nom = nom;
		this.prenom = prenom;
		this.nbHDisp = nbHDisp;
		this.statut = stat;
	}

	public String getIdEnseign() {
		return idEnseign;
	}

	public void setIdEnseign(String idEnseign) {
		this.idEnseign = idEnseign;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	public float getNbHDisp() {
		return nbHDisp;
	}

	public void setNbHDisp(float nbHDisp) {
		this.nbHDisp = nbHDisp;
	}

	public Statut getStatut() {
		return this.statut;
	}

	public void setStatut(Statut statut) {
		this.statut = statut;
	}

	@Override
	public int hashCode() {
		return Objects.hash(idEnseign);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Enseignant)) {
			return false;
		}
		Enseignant other = (Enseignant) obj;
		return Objects.equals(idEnseign, other.idEnseign);
	}

	@Override
	public String toString() {
		return "Enseignant [idEnseign=" + idEnseign + ", nom=" + nom + ", prenom=" + prenom + ", nbHDisp=" + nbHDisp
				+ ", statut=" + statut + "]";
	}
}
