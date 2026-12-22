package com.tapjoy.internal;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class g0<K, V> extends f0<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f22680a = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22681b;

    public g0(int i10) {
        this.f22681b = i10;
    }

    public void a() {
        int size = this.f22680a.size() - this.f22681b;
        if (size > 0) {
            Iterator<Map.Entry<K, V>> it = this.f22680a.entrySet().iterator();
            while (size > 0 && it.hasNext()) {
                size--;
                it.next();
                it.remove();
            }
        }
    }

    @Override // com.tapjoy.internal.d0
    public void put(K k10, V v10) {
        a(k10, true).a(v10);
        a();
    }

    @Override // com.tapjoy.internal.f0
    public c0 a(Object obj, boolean z10) {
        c0 c0Var = (c0) this.f22680a.get(obj);
        if (c0Var != null || !z10) {
            return c0Var;
        }
        c0 c0Var2 = new c0(obj);
        this.f22680a.put(obj, c0Var2);
        a();
        return c0Var2;
    }
}
