package io.adjoe.protection.core;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f27463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f27464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f27465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Map<String, String> f27466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Map<String, String> f27467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f27468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f27469g;

    public k(String str, String str2) {
        this.f27468f = 60000;
        this.f27469g = 60000;
        this.f27463a = str;
        this.f27464b = str2;
        this.f27466d = new HashMap();
        this.f27467e = new HashMap();
    }

    public final void a(String str, String str2) {
        this.f27466d.put(str, str2);
    }

    public final void b() {
        this.f27468f = 30000;
    }

    public final void a() {
        this.f27469g = 30000;
    }

    public k(String str, String str2, String str3) {
        this(str, str2);
        this.f27465c = str3;
    }
}
