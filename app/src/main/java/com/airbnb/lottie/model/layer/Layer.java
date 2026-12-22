package com.airbnb.lottie.model.layer;

import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.content.Mask;
import d7.j;
import d7.k;
import d7.n;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class Layer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f17325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.airbnb.lottie.h f17326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LayerType f17329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f17330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f17331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f17332h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f17333i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f17334j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f17335k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f17336l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f17337m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f17338n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f17339o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f17340p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final j f17341q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final k f17342r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final d7.b f17343s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List f17344t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final MatteType f17345u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f17346v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final e7.a f17347w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final g7.j f17348x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final LBlendMode f17349y;

    public enum LayerType {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum MatteType {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public Layer(List<e7.c> list, com.airbnb.lottie.h hVar, String str, long j10, LayerType layerType, long j11, String str2, List<Mask> list2, n nVar, int i10, int i11, int i12, float f10, float f11, float f12, float f13, j jVar, k kVar, List<com.airbnb.lottie.value.a> list3, MatteType matteType, d7.b bVar, boolean z10, e7.a aVar, g7.j jVar2, LBlendMode lBlendMode) {
        this.f17325a = list;
        this.f17326b = hVar;
        this.f17327c = str;
        this.f17328d = j10;
        this.f17329e = layerType;
        this.f17330f = j11;
        this.f17331g = str2;
        this.f17332h = list2;
        this.f17333i = nVar;
        this.f17334j = i10;
        this.f17335k = i11;
        this.f17336l = i12;
        this.f17337m = f10;
        this.f17338n = f11;
        this.f17339o = f12;
        this.f17340p = f13;
        this.f17341q = jVar;
        this.f17342r = kVar;
        this.f17344t = list3;
        this.f17345u = matteType;
        this.f17343s = bVar;
        this.f17346v = z10;
        this.f17347w = aVar;
        this.f17348x = jVar2;
        this.f17349y = lBlendMode;
    }

    public com.airbnb.lottie.h a() {
        return this.f17326b;
    }

    public List b() {
        return this.f17344t;
    }

    public List c() {
        return this.f17332h;
    }

    public MatteType d() {
        return this.f17345u;
    }

    public long e() {
        return this.f17330f;
    }

    public float f() {
        return this.f17340p;
    }

    public float g() {
        return this.f17339o;
    }

    public LBlendMode getBlendMode() {
        return this.f17349y;
    }

    public e7.a getBlurEffect() {
        return this.f17347w;
    }

    public g7.j getDropShadowEffect() {
        return this.f17348x;
    }

    public long getId() {
        return this.f17328d;
    }

    public LayerType getLayerType() {
        return this.f17329e;
    }

    public String getName() {
        return this.f17327c;
    }

    public String getRefId() {
        return this.f17331g;
    }

    public List h() {
        return this.f17325a;
    }

    public int i() {
        return this.f17336l;
    }

    public boolean isHidden() {
        return this.f17346v;
    }

    public int j() {
        return this.f17335k;
    }

    public int k() {
        return this.f17334j;
    }

    public float l() {
        return this.f17338n / this.f17326b.getDurationFrames();
    }

    public j m() {
        return this.f17341q;
    }

    public k n() {
        return this.f17342r;
    }

    public d7.b o() {
        return this.f17343s;
    }

    public float p() {
        return this.f17337m;
    }

    public n q() {
        return this.f17333i;
    }

    public String toString() {
        return toString("");
    }

    public String toString(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(getName());
        sb2.append(he.f.LINE_SEPARATOR_UNIX);
        Layer layerLayerModelForId = this.f17326b.layerModelForId(e());
        if (layerLayerModelForId != null) {
            sb2.append("\t\tParents: ");
            sb2.append(layerLayerModelForId.getName());
            Layer layerLayerModelForId2 = this.f17326b.layerModelForId(layerLayerModelForId.e());
            while (layerLayerModelForId2 != null) {
                sb2.append("->");
                sb2.append(layerLayerModelForId2.getName());
                layerLayerModelForId2 = this.f17326b.layerModelForId(layerLayerModelForId2.e());
            }
            sb2.append(str);
            sb2.append(he.f.LINE_SEPARATOR_UNIX);
        }
        if (!c().isEmpty()) {
            sb2.append(str);
            sb2.append("\tMasks: ");
            sb2.append(c().size());
            sb2.append(he.f.LINE_SEPARATOR_UNIX);
        }
        if (k() != 0 && j() != 0) {
            sb2.append(str);
            sb2.append("\tBackground: ");
            sb2.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(k()), Integer.valueOf(j()), Integer.valueOf(i())));
        }
        if (!this.f17325a.isEmpty()) {
            sb2.append(str);
            sb2.append("\tShapes:\n");
            for (Object obj : this.f17325a) {
                sb2.append(str);
                sb2.append("\t\t");
                sb2.append(obj);
                sb2.append(he.f.LINE_SEPARATOR_UNIX);
            }
        }
        return sb2.toString();
    }
}
