package org.apache.http.impl.auth;

import org.apache.http.auth.AuthenticationException;
import org.apache.http.o;
import org.ietf.jgss.GSSException;
import org.ietf.jgss.Oid;

/* JADX INFO: loaded from: classes7.dex */
public class j extends GGSSchemeBase {
    public j(boolean z10, boolean z11) {
        super(z10, z11);
    }

    @Override // org.apache.http.impl.auth.GGSSchemeBase, org.apache.http.impl.auth.a, me.h
    public org.apache.http.d authenticate(me.i iVar, o oVar, org.apache.http.protocol.f fVar) throws AuthenticationException {
        return super.authenticate(iVar, oVar, fVar);
    }

    @Override // org.apache.http.impl.auth.GGSSchemeBase
    public byte[] generateToken(byte[] bArr, String str) throws GSSException {
        return super.generateToken(bArr, str);
    }

    @Override // org.apache.http.impl.auth.GGSSchemeBase, org.apache.http.impl.auth.a, me.h, me.b
    public String getParameter(String str) {
        jf.a.notNull(str, "Parameter name");
        return null;
    }

    @Override // org.apache.http.impl.auth.GGSSchemeBase, org.apache.http.impl.auth.a, me.h, me.b
    public String getRealm() {
        return null;
    }

    @Override // org.apache.http.impl.auth.GGSSchemeBase, org.apache.http.impl.auth.a, me.h, me.b
    public String getSchemeName() {
        return "Negotiate";
    }

    @Override // org.apache.http.impl.auth.GGSSchemeBase, org.apache.http.impl.auth.a, me.h, me.b
    public boolean isConnectionBased() {
        return true;
    }

    public j(boolean z10) {
        super(z10);
    }

    @Override // org.apache.http.impl.auth.GGSSchemeBase
    public byte[] generateToken(byte[] bArr, String str, me.i iVar) throws GSSException {
        return generateGSSToken(bArr, new Oid("1.3.6.1.5.5.2"), str, iVar);
    }

    public j() {
    }
}
