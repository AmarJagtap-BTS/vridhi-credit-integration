package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;
import java.util.List;

public class Documents implements Serializable{

    private static final long serialVersionUID = -3896484610197485537L;
    private List<Document> documentList;

    public List<Document> getDocumentList() {
        return documentList;
    }

    public void setDocumentList(List<Document> documentList) {
        this.documentList = documentList;
    }

	@Override
	public String toString() {
		return "Documents [documentList=" + documentList + "]";
	}
    
}
