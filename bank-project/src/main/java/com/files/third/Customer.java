package com.files.third;

public class Customer {
private String custid, name;
private Account account;
public void setcustid(String custid) {
	this.custid=custid;
	
}
public void setname(String name) {
	this.name=name;
}
public void setaccount(Account account) {
	this.account=account;
}
@Override
public String toString() {
	return "customer{custid="+custid+",custname="+name+",account="+account;
}

}
