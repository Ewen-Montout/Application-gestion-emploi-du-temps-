package modele;

import java.util.Objects;

public class Formation {
	
	private String idFor;
	private String libF;
	private int nbGrc;
	private int nbGrTD;
	private int nbGrTP;
	
	public Formation(String idFor, String libF, int nbGrc, int nbGrTD, int nbGrTP) {
		this.idFor = idFor;
		this.libF = libF;
		this.nbGrc = nbGrc;
		this.nbGrTD = nbGrTD;
		this.nbGrTP = nbGrTP;
	}

	public String getIdFor() {
		return idFor;
	}

	public void setIdFor(String idFor) {
		this.idFor = idFor;
	}

	public String getLibF() {
		return libF;
	}

	public void setLibF(String libF) {
		this.libF = libF;
	}

	public int getNbGrC() {
		return nbGrc;
	}

	public void setNbGrC(int nbGrc) {
		this.nbGrc = nbGrc;
	}

	public int getNbGrTD() {
		return nbGrTD;
	}

	public void setNbGrTD(int nbGrTD) {
		this.nbGrTD = nbGrTD;
	}

	public int getNbGrTP() {
		return nbGrTP;
	}

	public void setNbGrTP(int nbGrTP) {
		this.nbGrTP = nbGrTP;
	}

	@Override
	public int hashCode() {
		return Objects.hash(idFor);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Formation)) {
			return false;
		}
		Formation other = (Formation) obj;
		return Objects.equals(idFor, other.idFor);
	}

	@Override
	public String toString() {
		return "Formation [idFor=" + idFor + ", libF=" + libF + ", nbGrc=" + nbGrc + ", nbGrTD=" + nbGrTD + ", nbGrTP="
				+ nbGrTP + "]";
	}	
}
