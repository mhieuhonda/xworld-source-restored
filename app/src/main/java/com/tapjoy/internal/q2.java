package com.tapjoy.internal;

import android.view.View;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class q2 extends f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h2 f23087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g2 f23088b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k3 f23091e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f23095i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f23096j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<x2> f23089c = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f23092f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f23093g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f23094h = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i3 f23090d = new i3(null);

    static {
        Pattern.compile("^[a-zA-Z0-9 ]+$");
    }

    public q2(g2 g2Var, h2 h2Var) {
        this.f23088b = g2Var;
        this.f23087a = h2Var;
        i2 i2Var = h2Var.f22709h;
        if (i2Var == i2.HTML || i2Var == i2.JAVASCRIPT) {
            this.f23091e = new l3(h2Var.f22703b);
        } else {
            this.f23091e = new m3(DesugarCollections.unmodifiableMap(h2Var.f22705d), h2Var.f22706e);
        }
        this.f23091e.a();
        v2.f23250c.f23251a.add(this);
        this.f23091e.a(g2Var);
    }

    @Override // com.tapjoy.internal.f2
    public void a(k2 k2Var, String str) {
        if (this.f23093g) {
            throw new IllegalStateException("AdSession is finished");
        }
        a.a((Object) k2Var, "Error type is null");
        a.a(str, "Message is null");
        this.f23091e.a(k2Var, str);
    }

    @Override // com.tapjoy.internal.f2
    public void b() {
        if (this.f23092f) {
            return;
        }
        this.f23092f = true;
        v2 v2Var = v2.f23250c;
        boolean zA = v2Var.a();
        v2Var.f23252b.add(this);
        if (!zA) {
            b3.c().a();
        }
        this.f23091e.a(b3.c().f22385a);
        this.f23091e.a(this, this.f23087a);
    }

    public View c() {
        return this.f23090d.get();
    }

    public boolean d() {
        return this.f23092f && !this.f23093g;
    }

    public boolean e() {
        return this.f23092f;
    }

    @Override // com.tapjoy.internal.f2
    public void a() {
        if (this.f23093g) {
            return;
        }
        this.f23090d.clear();
        if (!this.f23093g) {
            this.f23089c.clear();
        }
        this.f23093g = true;
        this.f23091e.c();
        v2 v2Var = v2.f23250c;
        boolean zA = v2Var.a();
        v2Var.f23251a.remove(this);
        v2Var.f23252b.remove(this);
        if (zA && !v2Var.a()) {
            b3.c().b();
        }
        this.f23091e.b();
        this.f23091e = null;
    }

    @Override // com.tapjoy.internal.f2
    public void a(View view) {
        if (this.f23093g) {
            return;
        }
        a.a((Object) view, "AdView is null");
        if (c() == view) {
            return;
        }
        this.f23090d = new i3(view);
        this.f23091e.f();
        Collection<q2> collectionUnmodifiableCollection = DesugarCollections.unmodifiableCollection(v2.f23250c.f23251a);
        if (collectionUnmodifiableCollection == null || collectionUnmodifiableCollection.isEmpty()) {
            return;
        }
        for (q2 q2Var : collectionUnmodifiableCollection) {
            if (q2Var != this && q2Var.c() == view) {
                q2Var.f23090d.clear();
            }
        }
    }
}
