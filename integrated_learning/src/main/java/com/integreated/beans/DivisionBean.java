package com.integreated.beans;

public class DivisionBean {

	private int divInput_1;
	private int divInput_2;
	private int divResult;
	
	public int getDivInput_1() {
		return divInput_1;
	}
	public void setDivInput_1(int divInput_1) {
		this.divInput_1 = divInput_1;
	}
	public int getDivInput_2() {
		return divInput_2;
	}
	public void setDivInput_2(int divInput_2) {
		this.divInput_2 = divInput_2;
	}
	public int getDivResult() {
		return divResult;
	}
	public void setDivResult(int divResult) {
		this.divResult = divResult;
	}
	@Override
	public String toString() {
		return "DivisionBean [divInput_1=" + divInput_1 + ", divInput_2=" + divInput_2 + ", divResult=" + divResult
				+ "]";
	}
	
	
	
}
