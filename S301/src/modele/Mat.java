package modele;

import java.util.Objects;

public class Mat {

	private String matC;
	private String intC;
	
	public Mat(String matC, String intC) {
		this.matC = matC;
		this.intC = intC;
	}

	public String getMatC() {
		return matC;
	}

	public void setMatC(String matC) {
		this.matC = matC;
	}

	public String getIntC() {
		return intC;
	}

	public void setIntC(String intC) {
		this.intC = intC;
	}

	@Override
	public int hashCode() {
		return Objects.hash(matC);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Mat)) {
			return false;
		}
		Mat other = (Mat) obj;
		return Objects.equals(matC, other.matC);
	}

	@Override
	public String toString() {
		return "Mat [matC=" + matC + ", intC=" + intC + "]";
	}
}
