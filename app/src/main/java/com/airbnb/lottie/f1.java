package com.airbnb.lottie;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f17225a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f17226b = new androidx.collection.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f17227c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Comparator f17228d = new a();

    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        public int compare(androidx.core.util.e eVar, androidx.core.util.e eVar2) {
            float fFloatValue = ((Float) eVar.second).floatValue();
            float fFloatValue2 = ((Float) eVar2.second).floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    public interface b {
    }

    public void a(boolean z10) {
        this.f17225a = z10;
    }

    public void addFrameListener(b bVar) {
        this.f17226b.add(bVar);
    }

    public void clearRenderTimes() {
        this.f17227c.clear();
    }

    public List<androidx.core.util.e> getSortedRenderTimes() {
        if (!this.f17225a) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(this.f17227c.size());
        for (Map.Entry entry : this.f17227c.entrySet()) {
            arrayList.add(new androidx.core.util.e((String) entry.getKey(), Float.valueOf(((com.airbnb.lottie.utils.k) entry.getValue()).getMean())));
        }
        Collections.sort(arrayList, this.f17228d);
        return arrayList;
    }

    public void logRenderTimes() {
        if (this.f17225a) {
            List<androidx.core.util.e> sortedRenderTimes = getSortedRenderTimes();
            for (int i10 = 0; i10 < sortedRenderTimes.size(); i10++) {
                androidx.core.util.e eVar = sortedRenderTimes.get(i10);
                String.format("\t\t%30s:%.2f", eVar.first, eVar.second);
            }
        }
    }

    public void recordRenderTime(String str, float f10) {
        if (this.f17225a) {
            com.airbnb.lottie.utils.k kVar = (com.airbnb.lottie.utils.k) this.f17227c.get(str);
            if (kVar == null) {
                kVar = new com.airbnb.lottie.utils.k();
                this.f17227c.put(str, kVar);
            }
            kVar.add(f10);
            if (str.equals("__container")) {
                Iterator it = this.f17226b.iterator();
                if (it.hasNext()) {
                    androidx.appcompat.app.d0.a(it.next());
                    throw null;
                }
            }
        }
    }

    public void removeFrameListener(b bVar) {
        this.f17226b.remove(bVar);
    }
}
