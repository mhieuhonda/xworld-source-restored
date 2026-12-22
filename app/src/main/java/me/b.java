package me;

import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.o;

/* JADX INFO: loaded from: classes7.dex */
public interface b {
    @Deprecated
    org.apache.http.d authenticate(i iVar, o oVar) throws AuthenticationException;

    String getParameter(String str);

    String getRealm();

    String getSchemeName();

    boolean isComplete();

    boolean isConnectionBased();

    void processChallenge(org.apache.http.d dVar) throws MalformedChallengeException;
}
