package org.apache.http.impl.cookie;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class BasicClientCookie implements bf.l, bf.a, Cloneable, Serializable {
    private static final long serialVersionUID = -3869795591041535538L;
    private Map<String, String> attribs;
    private String cookieComment;
    private String cookieDomain;
    private Date cookieExpiryDate;
    private String cookiePath;
    private int cookieVersion;
    private Date creationDate;
    private boolean isSecure;
    private final String name;
    private String value;

    public BasicClientCookie(String str, String str2) {
        jf.a.notNull(str, "Name");
        this.name = str;
        this.attribs = new HashMap();
        this.value = str2;
    }

    public Object clone() throws CloneNotSupportedException {
        BasicClientCookie basicClientCookie = (BasicClientCookie) super.clone();
        basicClientCookie.attribs = new HashMap(this.attribs);
        return basicClientCookie;
    }

    @Override // bf.a
    public boolean containsAttribute(String str) {
        return this.attribs.containsKey(str);
    }

    @Override // bf.a
    public String getAttribute(String str) {
        return this.attribs.get(str);
    }

    @Override // bf.l, bf.c
    public String getComment() {
        return this.cookieComment;
    }

    @Override // bf.l, bf.c
    public String getCommentURL() {
        return null;
    }

    public Date getCreationDate() {
        return this.creationDate;
    }

    @Override // bf.l, bf.c
    public String getDomain() {
        return this.cookieDomain;
    }

    @Override // bf.l, bf.c
    public Date getExpiryDate() {
        return this.cookieExpiryDate;
    }

    @Override // bf.l, bf.c
    public String getName() {
        return this.name;
    }

    @Override // bf.l, bf.c
    public String getPath() {
        return this.cookiePath;
    }

    @Override // bf.l, bf.c
    public int[] getPorts() {
        return null;
    }

    @Override // bf.l, bf.c
    public String getValue() {
        return this.value;
    }

    @Override // bf.l, bf.c
    public int getVersion() {
        return this.cookieVersion;
    }

    @Override // bf.l, bf.c
    public boolean isExpired(Date date) {
        jf.a.notNull(date, "Date");
        Date date2 = this.cookieExpiryDate;
        return date2 != null && date2.getTime() <= date.getTime();
    }

    @Override // bf.l, bf.c
    public boolean isPersistent() {
        return this.cookieExpiryDate != null;
    }

    @Override // bf.l, bf.c
    public boolean isSecure() {
        return this.isSecure;
    }

    public boolean removeAttribute(String str) {
        return this.attribs.remove(str) != null;
    }

    public void setAttribute(String str, String str2) {
        this.attribs.put(str, str2);
    }

    @Override // bf.l
    public void setComment(String str) {
        this.cookieComment = str;
    }

    public void setCreationDate(Date date) {
        this.creationDate = date;
    }

    @Override // bf.l
    public void setDomain(String str) {
        if (str != null) {
            this.cookieDomain = str.toLowerCase(Locale.ROOT);
        } else {
            this.cookieDomain = null;
        }
    }

    @Override // bf.l
    public void setExpiryDate(Date date) {
        this.cookieExpiryDate = date;
    }

    @Override // bf.l
    public void setPath(String str) {
        this.cookiePath = str;
    }

    @Override // bf.l
    public void setSecure(boolean z10) {
        this.isSecure = z10;
    }

    @Override // bf.l
    public void setValue(String str) {
        this.value = str;
    }

    @Override // bf.l
    public void setVersion(int i10) {
        this.cookieVersion = i10;
    }

    public String toString() {
        return "[version: " + Integer.toString(this.cookieVersion) + "][name: " + this.name + "][value: " + this.value + "][domain: " + this.cookieDomain + "][path: " + this.cookiePath + "][expiry: " + this.cookieExpiryDate + "]";
    }
}
