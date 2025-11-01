package isp;

public class GmailAccount implements EmailReceivable{
String name, emailAddress;

public GmailAccount(String name,String emailAddress) {
	this.name=name;
	this.emailAddress=emailAddress;
}


public String getEmail() {
	return emailAddress;
}



public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public void setEmailAddress(String emailAddress) {
	this.emailAddress = emailAddress;
}






}