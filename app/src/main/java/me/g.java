package me;

import java.util.Queue;
import org.apache.http.auth.AuthProtocolState;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AuthProtocolState f33149a = AuthProtocolState.UNCHALLENGED;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f33150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f33151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f33152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Queue f33153e;

    public Queue<a> getAuthOptions() {
        return this.f33153e;
    }

    public b getAuthScheme() {
        return this.f33150b;
    }

    @Deprecated
    public f getAuthScope() {
        return this.f33151c;
    }

    public i getCredentials() {
        return this.f33152d;
    }

    public AuthProtocolState getState() {
        return this.f33149a;
    }

    public boolean hasAuthOptions() {
        Queue queue = this.f33153e;
        return (queue == null || queue.isEmpty()) ? false : true;
    }

    @Deprecated
    public void invalidate() {
        reset();
    }

    public boolean isConnectionBased() {
        b bVar = this.f33150b;
        return bVar != null && bVar.isConnectionBased();
    }

    @Deprecated
    public boolean isValid() {
        return this.f33150b != null;
    }

    public void reset() {
        this.f33149a = AuthProtocolState.UNCHALLENGED;
        this.f33153e = null;
        this.f33150b = null;
        this.f33151c = null;
        this.f33152d = null;
    }

    @Deprecated
    public void setAuthScheme(b bVar) {
        if (bVar == null) {
            reset();
        } else {
            this.f33150b = bVar;
        }
    }

    @Deprecated
    public void setAuthScope(f fVar) {
        this.f33151c = fVar;
    }

    @Deprecated
    public void setCredentials(i iVar) {
        this.f33152d = iVar;
    }

    public void setState(AuthProtocolState authProtocolState) {
        if (authProtocolState == null) {
            authProtocolState = AuthProtocolState.UNCHALLENGED;
        }
        this.f33149a = authProtocolState;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("state:");
        sb2.append(this.f33149a);
        sb2.append(";");
        if (this.f33150b != null) {
            sb2.append("auth scheme:");
            sb2.append(this.f33150b.getSchemeName());
            sb2.append(";");
        }
        if (this.f33152d != null) {
            sb2.append("credentials present");
        }
        return sb2.toString();
    }

    public void update(b bVar, i iVar) {
        jf.a.notNull(bVar, "Auth scheme");
        jf.a.notNull(iVar, "Credentials");
        this.f33150b = bVar;
        this.f33152d = iVar;
        this.f33153e = null;
    }

    public void update(Queue<a> queue) {
        jf.a.notEmpty(queue, "Queue of auth options");
        this.f33153e = queue;
        this.f33150b = null;
        this.f33152d = null;
    }
}
