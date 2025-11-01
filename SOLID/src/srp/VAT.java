package srp;

public class VAT {
	
	public float vatAplikatu(float billAmount, float zenbatekoa,String kodea) {
		if(Integer.parseInt(kodea)!=0) {
		return (float) (billAmount * zenbatekoa);
	}
		else return 0;
}
}
