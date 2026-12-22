package me;

import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.o;

/* JADX INFO: loaded from: classes7.dex */
public interface h extends b {
    @Override // me.b
    @Deprecated
    /* synthetic */ org.apache.http.d authenticate(i iVar, o oVar) throws AuthenticationException;

    org.apache.http.d authenticate(i iVar, o oVar, org.apache.http.protocol.f fVar) throws AuthenticationException;

    @Override // me.b
    /* synthetic */ String getParameter(String str);

    @Override // me.b
    /* synthetic */ String getRealm();

    @Override // me.b
    /* synthetic */ String getSchemeName();

    @Override // me.b
    /* synthetic */ boolean isComplete();

    @Override // me.b
    /* synthetic */ boolean isConnectionBased();

    @Override // me.b
    /* synthetic */ void processChallenge(org.apache.http.d dVar) throws MalformedChallengeException;
}
