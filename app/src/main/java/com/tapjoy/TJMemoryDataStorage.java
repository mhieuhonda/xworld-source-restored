package com.tapjoy;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class TJMemoryDataStorage {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static TJMemoryDataStorage f22084b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakHashMap<String, Object> f22085a = new WeakHashMap<>();

    public static TJMemoryDataStorage getInstance() {
        if (f22084b == null) {
            synchronized (TJMemoryDataStorage.class) {
                try {
                    if (f22084b == null) {
                        f22084b = new TJMemoryDataStorage();
                    }
                } finally {
                }
            }
        }
        return f22084b;
    }

    public Object get(String str) {
        return this.f22085a.get(str);
    }

    public void put(String str, Object obj) {
        this.f22085a.put(str, obj);
    }

    public Object remove(String str) {
        return this.f22085a.remove(str);
    }
}
