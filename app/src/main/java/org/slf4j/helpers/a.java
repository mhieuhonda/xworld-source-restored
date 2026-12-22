package org.slf4j.helpers;

import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class a implements org.slf4j.spi.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f36550a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InheritableThreadLocal f36551b = new C0515a();

    /* JADX INFO: renamed from: org.slf4j.helpers.a$a, reason: collision with other inner class name */
    public class C0515a extends InheritableThreadLocal {
        public C0515a() {
        }

        @Override // java.lang.InheritableThreadLocal
        public Map<String, String> childValue(Map<String, String> map) {
            if (map == null) {
                return null;
            }
            return new HashMap(map);
        }
    }

    @Override // org.slf4j.spi.d
    public void clear() {
        Map map = (Map) this.f36551b.get();
        if (map != null) {
            map.clear();
            this.f36551b.remove();
        }
    }

    @Override // org.slf4j.spi.d
    public void clearDequeByKey(String str) {
        this.f36550a.clearDequeByKey(str);
    }

    @Override // org.slf4j.spi.d
    public String get(String str) {
        Map map = (Map) this.f36551b.get();
        if (map == null || str == null) {
            return null;
        }
        return (String) map.get(str);
    }

    @Override // org.slf4j.spi.d
    public Map<String, String> getCopyOfContextMap() {
        Map map = (Map) this.f36551b.get();
        if (map != null) {
            return new HashMap(map);
        }
        return null;
    }

    @Override // org.slf4j.spi.d
    public Deque<String> getCopyOfDequeByKey(String str) {
        return this.f36550a.getCopyOfDequeByKey(str);
    }

    public Set<String> getKeys() {
        Map map = (Map) this.f36551b.get();
        if (map != null) {
            return map.keySet();
        }
        return null;
    }

    @Override // org.slf4j.spi.d
    public String popByKey(String str) {
        return this.f36550a.popByKey(str);
    }

    @Override // org.slf4j.spi.d
    public void pushByKey(String str, String str2) {
        this.f36550a.pushByKey(str, str2);
    }

    @Override // org.slf4j.spi.d
    public void put(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("key cannot be null");
        }
        Map map = (Map) this.f36551b.get();
        if (map == null) {
            map = new HashMap();
            this.f36551b.set(map);
        }
        map.put(str, str2);
    }

    @Override // org.slf4j.spi.d
    public void remove(String str) {
        Map map = (Map) this.f36551b.get();
        if (map != null) {
            map.remove(str);
        }
    }

    @Override // org.slf4j.spi.d
    public void setContextMap(Map<String, String> map) {
        this.f36551b.set(map != null ? new HashMap(map) : null);
    }
}
