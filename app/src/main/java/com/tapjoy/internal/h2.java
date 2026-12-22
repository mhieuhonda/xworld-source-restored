package com.tapjoy.internal;

import android.webkit.WebView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o2 f22702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WebView f22703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<p2> f22704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, p2> f22705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f22706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f22707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f22708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i2 f22709h;

    public h2(o2 o2Var, WebView webView, String str, List<p2> list, String str2, String str3, i2 i2Var) {
        ArrayList arrayList = new ArrayList();
        this.f22704c = arrayList;
        this.f22705d = new HashMap();
        this.f22702a = o2Var;
        this.f22703b = webView;
        this.f22706e = str;
        this.f22709h = i2Var;
        if (list != null) {
            arrayList.addAll(list);
            for (p2 p2Var : list) {
                this.f22705d.put(UUID.randomUUID().toString(), p2Var);
            }
        }
        this.f22708g = str2;
        this.f22707f = str3;
    }
}
