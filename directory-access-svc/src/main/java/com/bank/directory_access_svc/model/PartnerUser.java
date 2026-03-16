package com.bank.directory_access_svc.model;

public class PartnerUser {
    private String uid;
    private String cn;
    private String sn;
    private String mail;
    private String password;
    private String organization;

    public String getUid() { return uid; }
    public String getCn() { return cn; }
    public String getSn() { return sn; }
    public String getMail() { return mail; }
    public String getPassword() { return password; }
    public String getOrganization() { return organization; }

    public void setUid(String uid) { this.uid = uid; }
    public void setCn(String cn) { this.cn = cn; }
    public void setSn(String sn) { this.sn = sn; }
    public void setMail(String mail) { this.mail = mail; }
    public void setPassword(String password) { this.password = password; }
    public void setOrganization(String organization) { this.organization = organization; }
}