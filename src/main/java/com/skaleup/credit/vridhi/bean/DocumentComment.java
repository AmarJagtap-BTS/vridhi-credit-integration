package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

public class DocumentComment implements Serializable{

    private static final long serialVersionUID = -2472330496018669144L;
    private String userName;
    private String roleName;
    private String comment;
    private Timestamp timestamp;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Timestamp timestamp) {
        this.timestamp = timestamp;
    }
}
