package model;


/**
 * @author User
 * @version 1.0
 * @created 27-oct.-2025 16:07:17
 */
public class Compres {

	public Component Component;
	public double preu;
	public Proveidor Proveidor;
	public Proveidor m_Proveidor;

	public Compres(){

	}

	public void finalize() throws Throwable {

	}
	public Component getComponent(){
		return Component;
	}

	public double getpreu(){
		return preu;
	}

	public Proveidor getProveidor(){
		return Proveidor;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setComponent(Component newVal){
		Component = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setpreu(double newVal){
		preu = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setProveidor(Proveidor newVal){
		Proveidor = newVal;
	}
}//end Compres