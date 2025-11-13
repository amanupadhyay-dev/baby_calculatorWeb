package com.integreated.beans;

public class AdditionBean {
	
	private int addInput_1;
	private int addInput_2;
	private int addResult;
	
	public int getAddInput_1() {
		return addInput_1;
	}
	
	public void setAddInput_1(int addInput_1) {
		this.addInput_1 = addInput_1;
	}
	
	public int getAddInput_2() {
		return addInput_2;
	}
	
	public void setAddInput_2(int addInput_2) {
		this.addInput_2 = addInput_2;
	}
	
	public int getAddResult() {
		return addResult;
	}
	
	public void setAddResult(int addResult) {
		this.addResult = addResult;
	}

	@Override
	public String toString() {
		return "AdditionBean [addInput_1=" + addInput_1 + ", addInput_2=" + addInput_2 + ", addResult=" + addResult
				+ "]";
	}

	
	
}
