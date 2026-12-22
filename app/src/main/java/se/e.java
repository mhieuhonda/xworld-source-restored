package se;

import java.io.IOException;
import java.util.Queue;
import org.apache.http.HttpException;
import org.apache.http.auth.AuthProtocolState;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.o;
import org.apache.http.p;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.commons.logging.a f45623a = org.apache.commons.logging.h.getLog(getClass());

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45624a;

        static {
            int[] iArr = new int[AuthProtocolState.values().length];
            f45624a = iArr;
            try {
                iArr[AuthProtocolState.FAILURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45624a[AuthProtocolState.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45624a[AuthProtocolState.CHALLENGED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public final org.apache.http.d a(me.b bVar, me.i iVar, o oVar, org.apache.http.protocol.f fVar) {
        jf.b.notNull(bVar, "Auth scheme");
        return bVar instanceof me.h ? ((me.h) bVar).authenticate(iVar, oVar, fVar) : bVar.authenticate(iVar, oVar);
    }

    public final void b(me.b bVar) {
        jf.b.notNull(bVar, "Auth scheme");
    }

    public void c(me.g gVar, o oVar, org.apache.http.protocol.f fVar) {
        me.b authScheme = gVar.getAuthScheme();
        me.i credentials = gVar.getCredentials();
        int i10 = a.f45624a[gVar.getState().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                b(authScheme);
                if (authScheme.isConnectionBased()) {
                    return;
                }
            } else if (i10 == 3) {
                Queue<me.a> authOptions = gVar.getAuthOptions();
                if (authOptions != null) {
                    while (!authOptions.isEmpty()) {
                        me.a aVarRemove = authOptions.remove();
                        me.b authScheme2 = aVarRemove.getAuthScheme();
                        me.i credentials2 = aVarRemove.getCredentials();
                        gVar.update(authScheme2, credentials2);
                        if (this.f45623a.isDebugEnabled()) {
                            this.f45623a.debug("Generating response to an authentication challenge using " + authScheme2.getSchemeName() + " scheme");
                        }
                        try {
                            oVar.addHeader(a(authScheme2, credentials2, oVar, fVar));
                            return;
                        } catch (AuthenticationException e10) {
                            if (this.f45623a.isWarnEnabled()) {
                                this.f45623a.warn(authScheme2 + " authentication error: " + e10.getMessage());
                            }
                        }
                    }
                    return;
                }
                b(authScheme);
            }
            if (authScheme != null) {
                try {
                    oVar.addHeader(a(authScheme, credentials, oVar, fVar));
                } catch (AuthenticationException e11) {
                    if (this.f45623a.isErrorEnabled()) {
                        this.f45623a.error(authScheme + " authentication error: " + e11.getMessage());
                    }
                }
            }
        }
    }

    @Override // org.apache.http.p
    public abstract /* synthetic */ void process(o oVar, org.apache.http.protocol.f fVar) throws HttpException, IOException;
}
