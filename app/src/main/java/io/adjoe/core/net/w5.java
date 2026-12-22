package io.adjoe.core.net;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class w5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f26662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f26663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f26664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f26665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f26666f = 60000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f26667g = 60000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26668h = true;

    public w5(String str, String str2, HashMap map, HashMap map2) {
        this.f26661a = str;
        this.f26662b = str2;
        this.f26664d = map == null ? new HashMap() : map;
        this.f26665e = map2 == null ? new HashMap() : map2;
    }
}
