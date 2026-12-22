package com.tapjoy.internal;

import android.view.View;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes6.dex */
public class p3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<View, String> f23046a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<View, a> f23047b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, View> f23048c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet<View> f23049d = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet<String> f23050e = new HashSet<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet<String> f23051f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap<String, String> f23052g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f23053h;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x2 f23054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<String> f23055b;

        public a(x2 x2Var, String str) {
            ArrayList<String> arrayList = new ArrayList<>();
            this.f23055b = arrayList;
            this.f23054a = x2Var;
            arrayList.add(str);
        }

        public void a(String str) {
            this.f23055b.add(str);
        }
    }

    public HashSet<String> a() {
        return this.f23050e;
    }

    public HashSet<String> b() {
        return this.f23051f;
    }

    public void c() {
        String str;
        v2 v2Var = v2.f23250c;
        if (v2Var != null) {
            for (q2 q2Var : DesugarCollections.unmodifiableCollection(v2Var.f23252b)) {
                View viewC = q2Var.c();
                if (q2Var.d()) {
                    String str2 = q2Var.f23094h;
                    if (viewC != null) {
                        if (viewC.hasWindowFocus()) {
                            HashSet hashSet = new HashSet();
                            View view = viewC;
                            while (true) {
                                if (view == null) {
                                    this.f23049d.addAll(hashSet);
                                    str = null;
                                    break;
                                }
                                String strB = com.tapjoy.internal.a.b(view);
                                if (strB != null) {
                                    str = strB;
                                    break;
                                } else {
                                    hashSet.add(view);
                                    Object parent = view.getParent();
                                    view = parent instanceof View ? (View) parent : null;
                                }
                            }
                        } else {
                            str = "noWindowFocus";
                        }
                        if (str == null) {
                            this.f23050e.add(str2);
                            this.f23046a.put(viewC, str2);
                            for (x2 x2Var : q2Var.f23089c) {
                                View view2 = x2Var.f23374a.get();
                                if (view2 != null) {
                                    a aVar = this.f23047b.get(view2);
                                    if (aVar != null) {
                                        aVar.a(q2Var.f23094h);
                                    } else {
                                        this.f23047b.put(view2, new a(x2Var, q2Var.f23094h));
                                    }
                                }
                            }
                        } else {
                            this.f23051f.add(str2);
                            this.f23048c.put(str2, viewC);
                            this.f23052g.put(str2, str);
                        }
                    } else {
                        this.f23051f.add(str2);
                        this.f23052g.put(str2, "noAdView");
                    }
                }
            }
        }
    }
}
