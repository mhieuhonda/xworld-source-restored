package org.apache.http.auth;

import java.io.Serializable;
import java.security.Principal;
import jf.a;
import jf.f;
import me.i;

/* JADX INFO: loaded from: classes7.dex */
public class UsernamePasswordCredentials implements i, Serializable {
    private static final long serialVersionUID = 243343858802739403L;
    private final String password;
    private final BasicUserPrincipal principal;

    @Deprecated
    public UsernamePasswordCredentials(String str) {
        a.notNull(str, "Username:password string");
        int iIndexOf = str.indexOf(58);
        if (iIndexOf >= 0) {
            this.principal = new BasicUserPrincipal(str.substring(0, iIndexOf));
            this.password = str.substring(iIndexOf + 1);
        } else {
            this.principal = new BasicUserPrincipal(str);
            this.password = null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UsernamePasswordCredentials) && f.equals(this.principal, ((UsernamePasswordCredentials) obj).principal);
    }

    @Override // me.i
    public String getPassword() {
        return this.password;
    }

    public String getUserName() {
        return this.principal.getName();
    }

    @Override // me.i
    public Principal getUserPrincipal() {
        return this.principal;
    }

    public int hashCode() {
        return this.principal.hashCode();
    }

    public String toString() {
        return this.principal.toString();
    }

    public UsernamePasswordCredentials(String str, String str2) {
        a.notNull(str, "Username");
        this.principal = new BasicUserPrincipal(str);
        this.password = str2;
    }
}
