package org.junit.runner;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Description f36364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36365b;

    public d(Description description, String str) {
        if (str == null || description == null) {
            throw null;
        }
        this.f36364a = description;
        this.f36365b = str;
    }

    public String getArgs() {
        return this.f36365b;
    }

    public Description getTopLevelDescription() {
        return this.f36364a;
    }
}
