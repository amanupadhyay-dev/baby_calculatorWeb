package com.integreated.beans;

public class MultiplicationBean {

	private int mulInput_1;
	private int mulInput_2;
	private int mulResult;
	
	public int getMulInput_1() {
		return mulInput_1;
	}
	public void setMulInput_1(int mulInput_1) {
		this.mulInput_1 = mulInput_1;
	}
	public int getMulInput_2() {
		return mulInput_2;
	}
	public void setMulInput_2(int mulInput_2) {
		this.mulInput_2 = mulInput_2;
	}
	public int getMulResult() {
		return mulResult;
	}
	public void setMulResult(int mulResult) {
		this.mulResult = mulResult;
	}
	@Override
	public String toString() {
		return "MultiplicationBean [mulInput_1=" + mulInput_1 + ", mulInput_2=" + mulInput_2 + ", mulResult="
				+ mulResult + "]";
	}
	
	
}
