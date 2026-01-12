package com.files.third;

public class Account {
 private String acctno , branch , balance;
 public void setacctno(String acctno) {
	 this.acctno=acctno;
 }
 public void setbranch(String branch) {
	 this.branch=branch;
	 
 }
 public void setbalance(String balance) {
	 this.balance=balance;
 }
 @Override
 public String toString() {
	 return "Account{acctno=" + acctno +
	            ", branch=" + branch +
	            ", balance=" + balance +
	            "}";
	 }
 }
 

