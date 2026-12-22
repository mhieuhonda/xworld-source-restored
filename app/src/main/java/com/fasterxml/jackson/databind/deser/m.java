package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonLocation;

/* JADX INFO: loaded from: classes4.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f18073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JsonLocation f18074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f18075c;

    public m(Object obj, Class<?> cls, JsonLocation jsonLocation) {
        this.f18073a = obj;
        this.f18075c = cls;
        this.f18074b = jsonLocation;
    }

    public Object getId() {
        return this.f18073a;
    }

    public JsonLocation getLocation() {
        return this.f18074b;
    }

    public Class<?> getType() {
        return this.f18075c;
    }

    public String toString() {
        return String.format("Object id [%s] (for %s) at %s", this.f18073a, com.fasterxml.jackson.databind.util.g.nameOf((Class<?>) this.f18075c), this.f18074b);
    }
}
