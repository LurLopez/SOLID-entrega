package ocp;

public class FactorySign {
	public IPlataforma getsign(String service) {
		if(service.equals("facebook")) {
			return new Facebook();
		}
		if(service.equals("google")) {
			return new Google();
		}
		if(service.equals("twitter"))
			return new Twitter();
		if(service.equals("Apple"))
			return new Apple();
		return null;
	}
}
