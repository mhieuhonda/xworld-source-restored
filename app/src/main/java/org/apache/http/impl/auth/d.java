package org.apache.http.impl.auth;

import java.io.IOException;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.auth.AuthProtocolState;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.o;
import org.apache.http.q;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.commons.logging.a f34546a;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34547a;

        static {
            int[] iArr = new int[AuthProtocolState.values().length];
            f34547a = iArr;
            try {
                iArr[AuthProtocolState.CHALLENGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34547a[AuthProtocolState.HANDSHAKE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34547a[AuthProtocolState.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34547a[AuthProtocolState.FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34547a[AuthProtocolState.UNCHALLENGED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public d(org.apache.commons.logging.a aVar) {
        this.f34546a = aVar == null ? org.apache.commons.logging.h.getLog(getClass()) : aVar;
    }

    public final org.apache.http.d a(me.b bVar, me.i iVar, o oVar, org.apache.http.protocol.f fVar) {
        return bVar instanceof me.h ? ((me.h) bVar).authenticate(iVar, oVar, fVar) : bVar.authenticate(iVar, oVar);
    }

    public final void b(me.b bVar) {
        jf.b.notNull(bVar, "Auth scheme");
    }

    public void generateAuthResponse(o oVar, me.g gVar, org.apache.http.protocol.f fVar) throws HttpException, IOException {
        me.b authScheme = gVar.getAuthScheme();
        me.i credentials = gVar.getCredentials();
        int i10 = a.f34547a[gVar.getState().ordinal()];
        if (i10 == 1) {
            Queue<me.a> authOptions = gVar.getAuthOptions();
            if (authOptions != null) {
                while (!authOptions.isEmpty()) {
                    me.a aVarRemove = authOptions.remove();
                    me.b authScheme2 = aVarRemove.getAuthScheme();
                    me.i credentials2 = aVarRemove.getCredentials();
                    gVar.update(authScheme2, credentials2);
                    if (this.f34546a.isDebugEnabled()) {
                        this.f34546a.debug("Generating response to an authentication challenge using " + authScheme2.getSchemeName() + " scheme");
                    }
                    try {
                        oVar.addHeader(a(authScheme2, credentials2, oVar, fVar));
                        return;
                    } catch (AuthenticationException e10) {
                        if (this.f34546a.isWarnEnabled()) {
                            this.f34546a.warn(authScheme2 + " authentication error: " + e10.getMessage());
                        }
                    }
                }
                return;
            }
            b(authScheme);
        } else if (i10 == 3) {
            b(authScheme);
            if (authScheme.isConnectionBased()) {
                return;
            }
        } else if (i10 == 4) {
            return;
        }
        if (authScheme != null) {
            try {
                oVar.addHeader(a(authScheme, credentials, oVar, fVar));
            } catch (AuthenticationException e11) {
                if (this.f34546a.isErrorEnabled()) {
                    this.f34546a.error(authScheme + " authentication error: " + e11.getMessage());
                }
            }
        }
    }

    public boolean handleAuthChallenge(HttpHost httpHost, q qVar, ne.c cVar, me.g gVar, org.apache.http.protocol.f fVar) {
        Queue<me.a> queueSelect;
        try {
            if (this.f34546a.isDebugEnabled()) {
                this.f34546a.debug(httpHost.toHostString() + " requested authentication");
            }
            Map<String, org.apache.http.d> challenges = cVar.getChallenges(httpHost, qVar, fVar);
            if (challenges.isEmpty()) {
                this.f34546a.debug("Response contains no authentication challenges");
                return false;
            }
            me.b authScheme = gVar.getAuthScheme();
            int i10 = a.f34547a[gVar.getState().ordinal()];
            if (i10 != 1 && i10 != 2) {
                if (i10 == 3) {
                    gVar.reset();
                } else {
                    if (i10 == 4) {
                        return false;
                    }
                    if (i10 != 5) {
                    }
                }
                queueSelect = cVar.select(challenges, httpHost, qVar, fVar);
                if (queueSelect != null || queueSelect.isEmpty()) {
                    return false;
                }
                if (this.f34546a.isDebugEnabled()) {
                    this.f34546a.debug("Selected authentication options: " + queueSelect);
                }
                gVar.setState(AuthProtocolState.CHALLENGED);
                gVar.update(queueSelect);
                return true;
            }
            if (authScheme == null) {
                this.f34546a.debug("Auth scheme is null");
                cVar.authFailed(httpHost, null, fVar);
                gVar.reset();
                gVar.setState(AuthProtocolState.FAILURE);
                return false;
            }
            if (authScheme != null) {
                org.apache.http.d dVar = challenges.get(authScheme.getSchemeName().toLowerCase(Locale.ROOT));
                if (dVar != null) {
                    this.f34546a.debug("Authorization challenge processed");
                    authScheme.processChallenge(dVar);
                    if (!authScheme.isComplete()) {
                        gVar.setState(AuthProtocolState.HANDSHAKE);
                        return true;
                    }
                    this.f34546a.debug("Authentication failed");
                    cVar.authFailed(httpHost, gVar.getAuthScheme(), fVar);
                    gVar.reset();
                    gVar.setState(AuthProtocolState.FAILURE);
                    return false;
                }
                gVar.reset();
            }
            queueSelect = cVar.select(challenges, httpHost, qVar, fVar);
            if (queueSelect != null) {
            }
            return false;
        } catch (MalformedChallengeException e10) {
            if (this.f34546a.isWarnEnabled()) {
                this.f34546a.warn("Malformed challenge: " + e10.getMessage());
            }
            gVar.reset();
            return false;
        }
    }

    public boolean isAuthenticationRequested(HttpHost httpHost, q qVar, ne.c cVar, me.g gVar, org.apache.http.protocol.f fVar) {
        if (cVar.isAuthenticationRequested(httpHost, qVar, fVar)) {
            this.f34546a.debug("Authentication required");
            if (gVar.getState() == AuthProtocolState.SUCCESS) {
                cVar.authFailed(httpHost, gVar.getAuthScheme(), fVar);
            }
            return true;
        }
        int i10 = a.f34547a[gVar.getState().ordinal()];
        if (i10 == 1 || i10 == 2) {
            this.f34546a.debug("Authentication succeeded");
            gVar.setState(AuthProtocolState.SUCCESS);
            cVar.authSucceeded(httpHost, gVar.getAuthScheme(), fVar);
            return false;
        }
        if (i10 == 3) {
            return false;
        }
        gVar.setState(AuthProtocolState.UNCHALLENGED);
        return false;
    }

    public d() {
        this(null);
    }
}
