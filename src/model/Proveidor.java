package model;


/**
 * @author User
 * @version 1.0
 * @created 27-oct.-2025 16:01:16
 */
public class Proveidor {

	public String cif;
	public String codiProveidor;
	public String liniaAdreça;
	public Municipi municipi;
	public String personaContacte;
	public String raoSocial;
	public int telefon;

	public Proveidor(){

	}

	public void finalize() throws Throwable {

	}
	public String getcif(){
		return cif;
	}

	public String getcodiProveidor(){
		return codiProveidor;
	}

	public String getliniaAdreça(){
		return liniaAdreça;
	}

	public Municipi getmunicipi(){
		return municipi;
	}

	public String getpersonaContacte(){
		return personaContacte;
	}

	public String getraoSocial(){
		return raoSocial;
	}

	public int gettelefon(){
		return telefon;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setcif(String newVal){
		cif = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setcodiProveidor(String newVal){
		codiProveidor = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setliniaAdreça(String newVal){
		liniaAdreça = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setmunicipi(Municipi newVal){
		municipi = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setpersonaContacte(String newVal){
		personaContacte = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setraoSocial(String newVal){
		raoSocial = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void settelefon(int newVal){
		telefon = newVal;
	}
}//end Proveidor