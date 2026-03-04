/**
 * 
 */
package com.skaleup.credit.vridhi.bean;

import java.util.List;

/**
 * @author madhumatitotre
 *
 */
public class Remarks {

	private List<String> remark;
	private String createdBy;
	private String createdDate;


	public List<String> getRemark() {
		return remark;
	}

	public void setRemark(List<String> remark) {
		this.remark = remark;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

}
