package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public abstract class bb implements io.adjoe.sdk.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xa f25887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ya f25888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final za f25889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final oa f25890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final la f25891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final pa f25892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final na f25893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ka f25894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ma f25895i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ta f25896j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ab f25897k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ua f25898l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final va f25899m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ia f25900n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final wa f25901o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final qa f25902p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final sa f25903q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ra f25904r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ja f25905s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final ha f25906t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ bb[] f25907u;

    static {
        xa xaVar = new xa();
        f25887a = xaVar;
        ya yaVar = new ya();
        f25888b = yaVar;
        za zaVar = new za();
        f25889c = zaVar;
        oa oaVar = new oa();
        f25890d = oaVar;
        la laVar = new la();
        f25891e = laVar;
        pa paVar = new pa();
        f25892f = paVar;
        na naVar = new na();
        f25893g = naVar;
        ka kaVar = new ka();
        f25894h = kaVar;
        ma maVar = new ma();
        f25895i = maVar;
        ta taVar = new ta();
        f25896j = taVar;
        ab abVar = new ab();
        f25897k = abVar;
        ua uaVar = new ua();
        f25898l = uaVar;
        va vaVar = new va();
        f25899m = vaVar;
        ia iaVar = new ia();
        f25900n = iaVar;
        wa waVar = new wa();
        f25901o = waVar;
        qa qaVar = new qa();
        f25902p = qaVar;
        sa saVar = new sa();
        f25903q = saVar;
        ra raVar = new ra();
        f25904r = raVar;
        ja jaVar = new ja();
        f25905s = jaVar;
        ha haVar = new ha();
        f25906t = haVar;
        bb[] bbVarArr = {xaVar, yaVar, zaVar, oaVar, laVar, paVar, naVar, kaVar, maVar, taVar, abVar, uaVar, vaVar, iaVar, waVar, qaVar, saVar, raVar, jaVar, haVar};
        f25907u = bbVarArr;
        kotlin.enums.b.enumEntries(bbVarArr);
    }

    public bb(String str, int i10) {
    }

    public static bb valueOf(String str) {
        return (bb) Enum.valueOf(bb.class, str);
    }

    public static bb[] values() {
        return (bb[]) f25907u.clone();
    }

    public final cb a(Exception cause) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        return new cb(w1.a(this, "PlaytimeServerException", cause), cause, a(), c(), w1.a(this, "PlaytimeServerException"));
    }

    public abstract PlaytimeException.ErrorType a();

    public final cb b() {
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter("PlaytimeServerException", "className");
        return new cb(w1.a(this, "PlaytimeServerException", null), null, a(), c(), w1.a(this, "PlaytimeServerException"));
    }

    public boolean c() {
        return false;
    }

    @Override // io.adjoe.sdk.a
    public final /* bridge */ /* synthetic */ int getOrdinal() {
        return ordinal();
    }
}
