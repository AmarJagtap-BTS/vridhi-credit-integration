package com.skaleup.credit.vridhi.bean;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;

public class ExposureSummary implements Serializable {
	 
	    public int COMPLETED_TENURE;
	    
	    public int TOTAL_EMI_BOUNCE;
	    
	    public String PROSPECT_CODE;
	    
	    public int TENURE;
	    
	    public String DISBURSAL_DATE;
	    
	    public String APPLICANT_TYPE;
	    
	    public int OTHER_DUES;
	    
	    public int EMI_BOUNCE_IN_LAST_6_MONTHS;
	    
	    public String LAST_EMI_RECEIVED_DATE;
	    
	    public String LAST_PAYMENT_DATE;
	    
	    public int SANCTION_AMOUNT;
	    
	    public String SCHEME;
	    
	    public String SANCTION_REJECT_DATE;
	     
	    public int PRINCIPAL_OUTSTANDING;
	    
	    public String DPD_STRING;
	    
	    public int GROSS_DISBURSED_AMOUNT;
	    
	    public int DPD;
	    
	    public int CURRENT_EMI_AMOUNT;
	    
	    public String CUSTOMER_CODE;
	    
	    public String LOAN_STATUS;
	     
	    public int CURRENT_ROI;
	    
	    public String NPA_STAGE;
	    
	    public int BALANCE_TENURE;
	    
	    public int OVERDUE_EMI;

		public int getCOMPLETED_TENURE() {
			return COMPLETED_TENURE;
		}

		public void setCOMPLETED_TENURE(int cOMPLETED_TENURE) {
			COMPLETED_TENURE = cOMPLETED_TENURE;
		}

		public int getTOTAL_EMI_BOUNCE() {
			return TOTAL_EMI_BOUNCE;
		}

		public void setTOTAL_EMI_BOUNCE(int tOTAL_EMI_BOUNCE) {
			TOTAL_EMI_BOUNCE = tOTAL_EMI_BOUNCE;
		}

		public String getPROSPECT_CODE() {
			return PROSPECT_CODE;
		}

		public void setPROSPECT_CODE(String pROSPECT_CODE) {
			PROSPECT_CODE = pROSPECT_CODE;
		}

		public int getTENURE() {
			return TENURE;
		}

		public void setTENURE(int tENURE) {
			TENURE = tENURE;
		}

		public String getDISBURSAL_DATE() {
			return DISBURSAL_DATE;
		}

		public void setDISBURSAL_DATE(String dISBURSAL_DATE) {
			DISBURSAL_DATE = dISBURSAL_DATE;
		}

		public String getAPPLICANT_TYPE() {
			return APPLICANT_TYPE;
		}

		public void setAPPLICANT_TYPE(String aPPLICANT_TYPE) {
			APPLICANT_TYPE = aPPLICANT_TYPE;
		}

		public int getOTHER_DUES() {
			return OTHER_DUES;
		}

		public void setOTHER_DUES(int oTHER_DUES) {
			OTHER_DUES = oTHER_DUES;
		}

		public int getEMI_BOUNCE_IN_LAST_6_MONTHS() {
			return EMI_BOUNCE_IN_LAST_6_MONTHS;
		}

		public void setEMI_BOUNCE_IN_LAST_6_MONTHS(int eMI_BOUNCE_IN_LAST_6_MONTHS) {
			EMI_BOUNCE_IN_LAST_6_MONTHS = eMI_BOUNCE_IN_LAST_6_MONTHS;
		}

		public String getLAST_EMI_RECEIVED_DATE() {
			return LAST_EMI_RECEIVED_DATE;
		}

		public void setLAST_EMI_RECEIVED_DATE(String lAST_EMI_RECEIVED_DATE) {
			LAST_EMI_RECEIVED_DATE = lAST_EMI_RECEIVED_DATE;
		}

		public String getLAST_PAYMENT_DATE() {
			return LAST_PAYMENT_DATE;
		}

		public void setLAST_PAYMENT_DATE(String lAST_PAYMENT_DATE) {
			LAST_PAYMENT_DATE = lAST_PAYMENT_DATE;
		}

		public int getSANCTION_AMOUNT() {
			return SANCTION_AMOUNT;
		}

		public void setSANCTION_AMOUNT(int sANCTION_AMOUNT) {
			SANCTION_AMOUNT = sANCTION_AMOUNT;
		}

		public String getSCHEME() {
			return SCHEME;
		}

		public void setSCHEME(String sCHEME) {
			SCHEME = sCHEME;
		}

		public String getSANCTION_REJECT_DATE() {
			return SANCTION_REJECT_DATE;
		}

		public void setSANCTION_REJECT_DATE(String sANCTION_REJECT_DATE) {
			SANCTION_REJECT_DATE = sANCTION_REJECT_DATE;
		}

		public int getPRINCIPAL_OUTSTANDING() {
			return PRINCIPAL_OUTSTANDING;
		}

		public void setPRINCIPAL_OUTSTANDING(int pRINCIPAL_OUTSTANDING) {
			PRINCIPAL_OUTSTANDING = pRINCIPAL_OUTSTANDING;
		}

		public String getDPD_STRING() {
			return DPD_STRING;
		}

		public void setDPD_STRING(String dPD_STRING) {
			DPD_STRING = dPD_STRING;
		}

		public int getGROSS_DISBURSED_AMOUNT() {
			return GROSS_DISBURSED_AMOUNT;
		}

		public void setGROSS_DISBURSED_AMOUNT(int gROSS_DISBURSED_AMOUNT) {
			GROSS_DISBURSED_AMOUNT = gROSS_DISBURSED_AMOUNT;
		}

		public int getDPD() {
			return DPD;
		}

		public void setDPD(int dPD) {
			DPD = dPD;
		}

		public int getCURRENT_EMI_AMOUNT() {
			return CURRENT_EMI_AMOUNT;
		}

		public void setCURRENT_EMI_AMOUNT(int cURRENT_EMI_AMOUNT) {
			CURRENT_EMI_AMOUNT = cURRENT_EMI_AMOUNT;
		}

		public String getCUSTOMER_CODE() {
			return CUSTOMER_CODE;
		}

		public void setCUSTOMER_CODE(String cUSTOMER_CODE) {
			CUSTOMER_CODE = cUSTOMER_CODE;
		}

		public String getLOAN_STATUS() {
			return LOAN_STATUS;
		}

		public void setLOAN_STATUS(String lOAN_STATUS) {
			LOAN_STATUS = lOAN_STATUS;
		}

		public int getCURRENT_ROI() {
			return CURRENT_ROI;
		}

		public void setCURRENT_ROI(int cURRENT_ROI) {
			CURRENT_ROI = cURRENT_ROI;
		}

		public String getNPA_STAGE() {
			return NPA_STAGE;
		}

		public void setNPA_STAGE(String nPA_STAGE) {
			NPA_STAGE = nPA_STAGE;
		}

		public int getBALANCE_TENURE() {
			return BALANCE_TENURE;
		}

		public void setBALANCE_TENURE(int bALANCE_TENURE) {
			BALANCE_TENURE = bALANCE_TENURE;
		}

		public int getOVERDUE_EMI() {
			return OVERDUE_EMI;
		}

		public void setOVERDUE_EMI(int oVERDUE_EMI) {
			OVERDUE_EMI = oVERDUE_EMI;
		}

		@Override
		public String toString() {
			return "ExposureSummary [COMPLETED_TENURE=" + COMPLETED_TENURE + ", TOTAL_EMI_BOUNCE=" + TOTAL_EMI_BOUNCE
					+ ", PROSPECT_CODE=" + PROSPECT_CODE + ", TENURE=" + TENURE + ", DISBURSAL_DATE=" + DISBURSAL_DATE
					+ ", APPLICANT_TYPE=" + APPLICANT_TYPE + ", OTHER_DUES=" + OTHER_DUES
					+ ", EMI_BOUNCE_IN_LAST_6_MONTHS=" + EMI_BOUNCE_IN_LAST_6_MONTHS + ", LAST_EMI_RECEIVED_DATE="
					+ LAST_EMI_RECEIVED_DATE + ", LAST_PAYMENT_DATE=" + LAST_PAYMENT_DATE + ", SANCTION_AMOUNT="
					+ SANCTION_AMOUNT + ", SCHEME=" + SCHEME + ", SANCTION_REJECT_DATE=" + SANCTION_REJECT_DATE
					+ ", PRINCIPAL_OUTSTANDING=" + PRINCIPAL_OUTSTANDING + ", DPD_STRING=" + DPD_STRING
					+ ", GROSS_DISBURSED_AMOUNT=" + GROSS_DISBURSED_AMOUNT + ", DPD=" + DPD + ", CURRENT_EMI_AMOUNT="
					+ CURRENT_EMI_AMOUNT + ", CUSTOMER_CODE=" + CUSTOMER_CODE + ", LOAN_STATUS=" + LOAN_STATUS
					+ ", CURRENT_ROI=" + CURRENT_ROI + ", NPA_STAGE=" + NPA_STAGE + ", BALANCE_TENURE=" + BALANCE_TENURE
					+ ", OVERDUE_EMI=" + OVERDUE_EMI + "]";
		}

			    
}
