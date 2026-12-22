package com.airbnb.lottie;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import com.airbnb.lottie.model.layer.Layer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f17237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map f17238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f17239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map f17240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f17241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.collection.m0 f17242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.collection.r f17243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List f17244j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f17245k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f17246l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f17247m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f17248n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f17249o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f17251q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f17252r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1 f17235a = new f1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f17236b = new HashSet();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f17250p = 0;

    public void addWarning(String str) {
        com.airbnb.lottie.utils.g.warning(str);
        this.f17236b.add(str);
    }

    public Rect getBounds() {
        return this.f17245k;
    }

    public androidx.collection.m0 getCharacters() {
        return this.f17242h;
    }

    public float getDuration() {
        return (long) ((getDurationFrames() / this.f17248n) * 1000.0f);
    }

    public float getDurationFrames() {
        return this.f17247m - this.f17246l;
    }

    public float getEndFrame() {
        return this.f17247m;
    }

    public Map<String, c7.b> getFonts() {
        return this.f17240f;
    }

    public float getFrameForProgress(float f10) {
        return com.airbnb.lottie.utils.l.lerp(this.f17246l, this.f17247m, f10);
    }

    public float getFrameRate() {
        return this.f17248n;
    }

    public Map<String, w0> getImages() {
        float fDpScale = com.airbnb.lottie.utils.o.dpScale();
        if (fDpScale != this.f17239e) {
            for (Map.Entry entry : this.f17238d.entrySet()) {
                this.f17238d.put((String) entry.getKey(), ((w0) entry.getValue()).copyWithScale(this.f17239e / fDpScale));
            }
        }
        this.f17239e = fDpScale;
        return this.f17238d;
    }

    public List<Layer> getLayers() {
        return this.f17244j;
    }

    public c7.g getMarker(String str) {
        int size = this.f17241g.size();
        for (int i10 = 0; i10 < size; i10++) {
            c7.g gVar = (c7.g) this.f17241g.get(i10);
            if (gVar.matchesName(str)) {
                return gVar;
            }
        }
        return null;
    }

    public List<c7.g> getMarkers() {
        return this.f17241g;
    }

    public int getMaskAndMatteCount() {
        return this.f17250p;
    }

    public f1 getPerformanceTracker() {
        return this.f17235a;
    }

    public List<Layer> getPrecomps(String str) {
        return (List) this.f17237c.get(str);
    }

    public float getProgressForFrame(float f10) {
        float f11 = this.f17246l;
        return (f10 - f11) / (this.f17247m - f11);
    }

    public float getStartFrame() {
        return this.f17246l;
    }

    public int getUnscaledHeight() {
        return this.f17252r;
    }

    public int getUnscaledWidth() {
        return this.f17251q;
    }

    public ArrayList<String> getWarnings() {
        HashSet hashSet = this.f17236b;
        return new ArrayList<>(Arrays.asList((String[]) hashSet.toArray(new String[hashSet.size()])));
    }

    public boolean hasDashPattern() {
        return this.f17249o;
    }

    public boolean hasImages() {
        return !this.f17238d.isEmpty();
    }

    public void incrementMatteOrMaskCount(int i10) {
        this.f17250p += i10;
    }

    public void init(Rect rect, float f10, float f11, float f12, List<Layer> list, androidx.collection.r rVar, Map<String, List<Layer>> map, Map<String, w0> map2, float f13, androidx.collection.m0 m0Var, Map<String, c7.b> map3, List<c7.g> list2, int i10, int i11) {
        this.f17245k = rect;
        this.f17246l = f10;
        this.f17247m = f11;
        this.f17248n = f12;
        this.f17244j = list;
        this.f17243i = rVar;
        this.f17237c = map;
        this.f17238d = map2;
        this.f17239e = f13;
        this.f17242h = m0Var;
        this.f17240f = map3;
        this.f17241g = list2;
        this.f17251q = i10;
        this.f17252r = i11;
    }

    public Layer layerModelForId(long j10) {
        return (Layer) this.f17243i.get(j10);
    }

    public void setHasDashPattern(boolean z10) {
        this.f17249o = z10;
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        this.f17235a.a(z10);
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator it = this.f17244j.iterator();
        while (it.hasNext()) {
            sb2.append(((Layer) it.next()).toString("\t"));
        }
        return sb2.toString();
    }
}
