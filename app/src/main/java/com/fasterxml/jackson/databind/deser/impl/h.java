package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.annotation.b0;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public class h {
    protected Object _item;
    protected final ObjectIdGenerator.IdKey _key;
    protected LinkedList<a> _referringProperties;
    protected b0 _resolver;

    public h(ObjectIdGenerator.IdKey idKey) {
        this._key = idKey;
    }

    public void appendReferring(a aVar) {
        if (this._referringProperties == null) {
            this._referringProperties = new LinkedList<>();
        }
        this._referringProperties.add(aVar);
    }

    public void bindItem(Object obj) throws IOException {
        this._resolver.bindItem(this._key, obj);
        this._item = obj;
        Object obj2 = this._key.key;
        LinkedList<a> linkedList = this._referringProperties;
        if (linkedList != null) {
            Iterator<a> it = linkedList.iterator();
            this._referringProperties = null;
            while (it.hasNext()) {
                it.next().handleResolvedForwardReference(obj2, obj);
            }
        }
    }

    public ObjectIdGenerator.IdKey getKey() {
        return this._key;
    }

    public b0 getResolver() {
        return this._resolver;
    }

    public boolean hasReferringProperties() {
        LinkedList<a> linkedList = this._referringProperties;
        return (linkedList == null || linkedList.isEmpty()) ? false : true;
    }

    public Iterator<a> referringProperties() {
        LinkedList<a> linkedList = this._referringProperties;
        return linkedList == null ? Collections.EMPTY_LIST.iterator() : linkedList.iterator();
    }

    public Object resolve() {
        Object objResolveId = this._resolver.resolveId(this._key);
        this._item = objResolveId;
        return objResolveId;
    }

    public void setResolver(b0 b0Var) {
        this._resolver = b0Var;
    }

    public String toString() {
        return String.valueOf(this._key);
    }

    public boolean tryToResolveUnresolved(DeserializationContext deserializationContext) {
        return false;
    }

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UnresolvedForwardReference f18071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class f18072b;

        public a(UnresolvedForwardReference unresolvedForwardReference, Class<?> cls) {
            this.f18071a = unresolvedForwardReference;
            this.f18072b = cls;
        }

        public Class<?> getBeanType() {
            return this.f18072b;
        }

        public JsonLocation getLocation() {
            return this.f18071a.getLocation();
        }

        public abstract void handleResolvedForwardReference(Object obj, Object obj2) throws IOException;

        public boolean hasId(Object obj) {
            return obj.equals(this.f18071a.getUnresolvedId());
        }

        public a(UnresolvedForwardReference unresolvedForwardReference, JavaType javaType) {
            this.f18071a = unresolvedForwardReference;
            this.f18072b = javaType.getRawClass();
        }
    }
}
