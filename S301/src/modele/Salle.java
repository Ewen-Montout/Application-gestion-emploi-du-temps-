package modele;

import java.util.Objects;

public class Salle {
	
	private String nSalle;
	private String tSal;
	private int capacite;
	
	public Salle(String nSalle, String tSal, int capacite) {
		this.nSalle = nSalle;
		this.tSal = tSal;
		this.capacite = capacite;
	}

	public String getnSalle() {
		return nSalle;
	}

	public void setnSalle(String nSalle) {
		this.nSalle = nSalle;
	}

	public String gettSal() {
		return tSal;
	}

	public void settSal(String tSal) {
		this.tSal = tSal;
	}

	public int getCapacite() {
		return capacite;
	}

	public void setCapacite(int capacite) {
		this.capacite = capacite;
	}

	@Override
	public int hashCode() {
		return Objects.hash(nSalle);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Salle)) {
			return false;
		}
		Salle other = (Salle) obj;
		return Objects.equals(nSalle, other.nSalle);
	}

	@Override
	public String toString() {
		return "Salle [nSalle=" + nSalle + ", tSal=" + tSal + ", capacite=" + capacite + "]";
	}
}
