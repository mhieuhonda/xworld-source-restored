package com.fasterxml.jackson.databind.introspect;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements Iterable {
    protected Map<n, AnnotatedMethod> _methods;

    public h() {
    }

    public AnnotatedMethod find(String str, Class<?>[] clsArr) {
        Map<n, AnnotatedMethod> map = this._methods;
        if (map == null) {
            return null;
        }
        return map.get(new n(str, clsArr));
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotatedMethod> iterator() {
        Map<n, AnnotatedMethod> map = this._methods;
        return map == null ? Collections.emptyIterator() : map.values().iterator();
    }

    public int size() {
        Map<n, AnnotatedMethod> map = this._methods;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public h(Map<n, AnnotatedMethod> map) {
        this._methods = map;
    }

    public AnnotatedMethod find(Method method) {
        Map<n, AnnotatedMethod> map = this._methods;
        if (map == null) {
            return null;
        }
        return map.get(new n(method));
    }
}
