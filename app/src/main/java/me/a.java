package me;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f33139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f33140b;

    public a(b bVar, i iVar) {
        jf.a.notNull(bVar, "Auth scheme");
        jf.a.notNull(iVar, "User credentials");
        this.f33139a = bVar;
        this.f33140b = iVar;
    }

    public b getAuthScheme() {
        return this.f33139a;
    }

    public i getCredentials() {
        return this.f33140b;
    }

    public String toString() {
        return this.f33139a.toString();
    }
}
