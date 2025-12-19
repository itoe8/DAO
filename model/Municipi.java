package model;


/**
 * @author User
 * @version 1.0
 * @created 27-oct.-2025 16:07:22
 */
public class Municipi {

	public String codiMunicipi;
	public String Nom;
	public Provincia Provincia;
	public Provincia m_Provincia;
	public Proveidor m_Proveidor;

	public Municipi(){

	}

	public void finalize() throws Throwable {

	}
	public String getcodiMunicipi(){
		return codiMunicipi;
	}

	public String getNom(){
		return Nom;
	}

	public Provincia getProvincia(){
		return Provincia;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setcodiMunicipi(String newVal){
		codiMunicipi = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setNom(String newVal){
		Nom = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setProvincia(Provincia newVal){
		Provincia = newVal;
	}
}//end Municipi