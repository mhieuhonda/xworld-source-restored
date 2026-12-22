package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public abstract class p8 implements io.adjoe.sdk.a {
    public static final /* synthetic */ p8[] A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r7 f26406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n8 f26407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q7 f26408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k8 f26409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j8 f26410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m8 f26411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l8 f26412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p7 f26413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final o8 f26414i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final w7 f26415j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d8 f26416k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final f8 f26417l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final g8 f26418m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c8 f26419n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b8 f26420o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final u7 f26421p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final t7 f26422q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final h8 f26423r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final x7 f26424s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final z7 f26425t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final i8 f26426u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final v7 f26427v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final e8 f26428w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final s7 f26429x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final y7 f26430y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final a8 f26431z;

    static {
        r7 r7Var = new r7();
        f26406a = r7Var;
        n8 n8Var = new n8();
        f26407b = n8Var;
        q7 q7Var = new q7();
        f26408c = q7Var;
        k8 k8Var = new k8();
        f26409d = k8Var;
        j8 j8Var = new j8();
        f26410e = j8Var;
        m8 m8Var = new m8();
        f26411f = m8Var;
        l8 l8Var = new l8();
        f26412g = l8Var;
        p7 p7Var = new p7();
        f26413h = p7Var;
        o8 o8Var = new o8();
        f26414i = o8Var;
        w7 w7Var = new w7();
        f26415j = w7Var;
        d8 d8Var = new d8();
        f26416k = d8Var;
        f8 f8Var = new f8();
        f26417l = f8Var;
        g8 g8Var = new g8();
        f26418m = g8Var;
        c8 c8Var = new c8();
        f26419n = c8Var;
        b8 b8Var = new b8();
        f26420o = b8Var;
        u7 u7Var = new u7();
        f26421p = u7Var;
        t7 t7Var = new t7();
        f26422q = t7Var;
        h8 h8Var = new h8();
        f26423r = h8Var;
        x7 x7Var = new x7();
        f26424s = x7Var;
        z7 z7Var = new z7();
        f26425t = z7Var;
        i8 i8Var = new i8();
        f26426u = i8Var;
        v7 v7Var = new v7();
        f26427v = v7Var;
        e8 e8Var = new e8();
        f26428w = e8Var;
        s7 s7Var = new s7();
        f26429x = s7Var;
        y7 y7Var = new y7();
        f26430y = y7Var;
        a8 a8Var = new a8();
        f26431z = a8Var;
        p8[] p8VarArr = {r7Var, n8Var, q7Var, k8Var, j8Var, m8Var, l8Var, p7Var, o8Var, w7Var, d8Var, f8Var, g8Var, c8Var, b8Var, u7Var, t7Var, h8Var, x7Var, z7Var, i8Var, v7Var, e8Var, s7Var, y7Var, a8Var};
        A = p8VarArr;
        kotlin.enums.b.enumEntries(p8VarArr);
    }

    public p8(String str, int i10) {
    }

    public static p8 valueOf(String str) {
        return (p8) Enum.valueOf(p8.class, str);
    }

    public static p8[] values() {
        return (p8[]) A.clone();
    }

    public PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.UNKNOWN;
    }

    public boolean b() {
        return false;
    }

    @Override // io.adjoe.sdk.a
    public final /* bridge */ /* synthetic */ int getOrdinal() {
        return ordinal();
    }

    public final q8 a(Exception cause) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        return new q8(w1.a(this, "PlaytimeClientException", cause), cause, a(), b(), w1.a(this, "PlaytimeClientException"));
    }
}
