package ocp;


public class AuthService{
	
	public IPlataforma plataforma; 
	public FactorySign factory;
	
	public boolean signIn(String service, String log, String pass) {
		plataforma = factory.getsign(service);
		return plataforma.signIn(log, pass);
	}
		
}
