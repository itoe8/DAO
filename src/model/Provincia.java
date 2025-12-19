package model;


/**
 * @author User
 * @version 1.0
 * @created 27-oct.-2025 16:01:16
 */
public class Provincia {

	public String Codi;
	public String Nom;

	public Provincia(){

	}

	public void finalize() throws Throwable {

	}
	public String getCodi(){
		return Codi;
	}

	public String getNom(){
		return Nom;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setCodi(String newVal){
		Codi = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setNom(String newVal){
		Nom = newVal;
	}
}//end Provincia