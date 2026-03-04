package com.skaleup.credit.vridhi.bean;

public class DocumentDetailsResponseBean {
	
	private String STATUS;
	private String MESSAGE;
	private PdfFileBean pdfFILE;
	
	
	public String getSTATUS() {
		return STATUS;
	}
	public void setSTATUS(String sTATUS) {
		STATUS = sTATUS;
	}
	public String getMESSAGE() {
		return MESSAGE;
	}
	public void setMESSAGE(String mESSAGE) {
		MESSAGE = mESSAGE;
	}
	public PdfFileBean getPdfFILE() {
		return pdfFILE;
	}
	public void setPdfFILE(PdfFileBean pdfFILE) {
		this.pdfFILE = pdfFILE;
	}
	
	
	@Override
	public String toString() {
		return "DocumentDetailsResponseBean [STATUS=" + STATUS + ", MESSAGE=" + MESSAGE + ", pdfFILE=" + pdfFILE + "]";
	}
	
	

	
}
