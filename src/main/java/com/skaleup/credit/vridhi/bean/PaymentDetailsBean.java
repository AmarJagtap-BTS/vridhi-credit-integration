package com.skaleup.credit.vridhi.bean;

public class PaymentDetailsBean {

	    private String RECIEPT_ID;
		private String PAYMENT_MODE;

		private String PAYMENT_AMOUNT;

		private String PAYMENT_DATE;

		public String getRECIEPT_ID() {
			return RECIEPT_ID;
		}

		public void setRECIEPT_ID(String rECIEPT_ID) {
			RECIEPT_ID = rECIEPT_ID;
		}

		public String getPAYMENT_MODE() {
			return PAYMENT_MODE;
		}

		public void setPAYMENT_MODE(String pAYMENT_MODE) {
			PAYMENT_MODE = pAYMENT_MODE;
		}

		public String getPAYMENT_AMOUNT() {
			return PAYMENT_AMOUNT;
		}

		public void setPAYMENT_AMOUNT(String pAYMENT_AMOUNT) {
			PAYMENT_AMOUNT = pAYMENT_AMOUNT;
		}

		public String getPAYMENT_DATE() {
			return PAYMENT_DATE;
		}

		public void setPAYMENT_DATE(String pAYMENT_DATE) {
			PAYMENT_DATE = pAYMENT_DATE;
		}

		@Override
		public String toString() {
			return "PaymentDetailsBean [RECIEPT_ID=" + RECIEPT_ID + ", PAYMENT_MODE=" + PAYMENT_MODE
					+ ", PAYMENT_AMOUNT=" + PAYMENT_AMOUNT + ", PAYMENT_DATE=" + PAYMENT_DATE + "]";
		}

		

	


}
