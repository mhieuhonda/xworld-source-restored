package com.fasterxml.jackson.databind.introspect;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements com.fasterxml.jackson.databind.util.a {
    protected HashMap<Class<?>, Annotation> _annotations;

    public i() {
    }

    public static i merge(i iVar, i iVar2) {
        HashMap<Class<?>, Annotation> map;
        HashMap<Class<?>, Annotation> map2;
        if (iVar == null || (map = iVar._annotations) == null || map.isEmpty()) {
            return iVar2;
        }
        if (iVar2 == null || (map2 = iVar2._annotations) == null || map2.isEmpty()) {
            return iVar;
        }
        HashMap map3 = new HashMap();
        for (Annotation annotation : iVar2._annotations.values()) {
            map3.put(annotation.annotationType(), annotation);
        }
        for (Annotation annotation2 : iVar._annotations.values()) {
            map3.put(annotation2.annotationType(), annotation2);
        }
        return new i(map3);
    }

    public static i of(Class<?> cls, Annotation annotation) {
        HashMap map = new HashMap(4);
        map.put(cls, annotation);
        return new i(map);
    }

    public final boolean _add(Annotation annotation) {
        if (this._annotations == null) {
            this._annotations = new HashMap<>();
        }
        Annotation annotationPut = this._annotations.put(annotation.annotationType(), annotation);
        return annotationPut == null || !annotationPut.equals(annotation);
    }

    public boolean add(Annotation annotation) {
        return _add(annotation);
    }

    public boolean addIfNotPresent(Annotation annotation) {
        HashMap<Class<?>, Annotation> map = this._annotations;
        if (map != null && map.containsKey(annotation.annotationType())) {
            return false;
        }
        _add(annotation);
        return true;
    }

    public Iterable<Annotation> annotations() {
        HashMap<Class<?>, Annotation> map = this._annotations;
        return (map == null || map.size() == 0) ? Collections.EMPTY_LIST : this._annotations.values();
    }

    @Override // com.fasterxml.jackson.databind.util.a
    public <A extends Annotation> A get(Class<A> cls) {
        HashMap<Class<?>, Annotation> map = this._annotations;
        if (map == null) {
            return null;
        }
        return (A) map.get(cls);
    }

    @Override // com.fasterxml.jackson.databind.util.a
    public boolean has(Class<?> cls) {
        HashMap<Class<?>, Annotation> map = this._annotations;
        if (map == null) {
            return false;
        }
        return map.containsKey(cls);
    }

    @Override // com.fasterxml.jackson.databind.util.a
    public boolean hasOneOf(Class<? extends Annotation>[] clsArr) {
        if (this._annotations != null) {
            for (Class<? extends Annotation> cls : clsArr) {
                if (this._annotations.containsKey(cls)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.fasterxml.jackson.databind.util.a
    public int size() {
        HashMap<Class<?>, Annotation> map = this._annotations;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public String toString() {
        HashMap<Class<?>, Annotation> map = this._annotations;
        return map == null ? "[null]" : map.toString();
    }

    public i(HashMap map) {
        this._annotations = map;
    }
}
