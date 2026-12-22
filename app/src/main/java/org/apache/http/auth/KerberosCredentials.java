package org.apache.http.auth;

import java.io.Serializable;
import java.security.Principal;
import me.i;
import org.ietf.jgss.GSSCredential;

/* JADX INFO: loaded from: classes7.dex */
public class KerberosCredentials implements i, Serializable {
    private static final long serialVersionUID = 487421613855550713L;
    private final GSSCredential gssCredential;

    public KerberosCredentials(GSSCredential gSSCredential) {
        this.gssCredential = gSSCredential;
    }

    public GSSCredential getGSSCredential() {
        return this.gssCredential;
    }

    @Override // me.i
    public String getPassword() {
        return null;
    }

    @Override // me.i
    public Principal getUserPrincipal() {
        return null;
    }
}
