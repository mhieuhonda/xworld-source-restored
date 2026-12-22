package com.tapjoy.internal;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.RemoteViews;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class n9 {
    public Bundle A;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Notification f22973D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public RemoteViews f22974E;
    public RemoteViews F;
    public RemoteViews G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f22975H;
    public String J;
    public long K;
    public Notification M;

    @Deprecated
    public ArrayList<String> N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f22976a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f22978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f22979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PendingIntent f22980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PendingIntent f22981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RemoteViews f22982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Bitmap f22983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f22984i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f22985j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f22986k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f22988m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public o9 f22989n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CharSequence f22990o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence[] f22991p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f22992q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f22993r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f22994s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f22995t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f22996u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f22997v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f22999x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f23000y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f23001z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<l9> f22977b = new ArrayList<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f22987l = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f22998w = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f22972B = 0;
    public int C = 0;
    public int I = 0;
    public int L = 0;

    public n9(Context context, String str) {
        Notification notification = new Notification();
        this.M = notification;
        this.f22976a = context;
        this.f22975H = str;
        notification.when = System.currentTimeMillis();
        this.M.audioStreamType = -1;
        this.f22986k = 0;
        this.N = new ArrayList<>();
    }

    public n9 a(o9 o9Var) {
        if (this.f22989n != o9Var) {
            this.f22989n = o9Var;
            if (o9Var != null && o9Var.f23033a != this) {
                o9Var.f23033a = this;
                a(o9Var);
            }
        }
        return this;
    }

    public static CharSequence a(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }
}
