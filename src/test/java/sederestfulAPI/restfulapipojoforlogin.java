package sederestfulAPI;

public class restfulapipojoforlogin
{
private String email;
private String password;
private String name;
private String token;

public String getToken() {
	return token;
}
public void setToken(String token) {
	this.token = token;
}
public String getTokenType() {
	return tokenType;
}
public void setTokenType(String tokenType) {
	this.tokenType = tokenType;
}
public int getExpiresIn() {
	return expiresIn;
}
public void setExpiresIn(int expiresIn) {
	this.expiresIn = expiresIn;
}
private String tokenType;
private int expiresIn;

public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getEmail()
{
	return email;
}
public void setEmail(String email)
{
	this.email = email;
}
public String getPassword()
{
	return password;
}
public void setPassword(String password) 
{
	this.password = password;
}

}
