package com.integreated.beans;

public class SubstractionBean {
	private int subInput_1;
	private int subInput_2;
	private int subResult;
	
	
	public int getSubInput_1() {
		return subInput_1;
	}
	public void setSubInput_1(int subInput_1) {
		this.subInput_1 = subInput_1;
	}
	public int getSubInput_2() {
		return subInput_2;
	}
	public void setSubInput_2(int subInput_2) {
		this.subInput_2 = subInput_2;
	}
	public int getSubResult() {
		return subResult;
	}
	public void setSubResult(int subResult) {
		this.subResult = subResult;
	}
	
	
	@Override
	public String toString() {
		return "SubstractionBean [subInput_1=" + subInput_1 + ", subInput_2=" + subInput_2 + ", subResult=" + subResult
				+ "]";
	}
	
	
	
	
	
}
