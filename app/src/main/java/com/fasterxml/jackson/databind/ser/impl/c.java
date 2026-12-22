package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.g;
import com.fasterxml.jackson.databind.util.t;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a[] f18187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18189c;

    public static final class a {
        protected final Class<?> _class;
        protected final boolean _isTyped;
        protected final JavaType _type;
        public final a next;
        public final g value;

        public a(a aVar, t tVar, g gVar) {
            this.next = aVar;
            this.value = gVar;
            this._isTyped = tVar.isTyped();
            this._class = tVar.getRawType();
            this._type = tVar.getType();
        }

        public boolean matchesTyped(Class<?> cls) {
            return this._class == cls && this._isTyped;
        }

        public boolean matchesUntyped(Class<?> cls) {
            return this._class == cls && !this._isTyped;
        }

        public boolean matchesTyped(JavaType javaType) {
            return this._isTyped && javaType.equals(this._type);
        }

        public boolean matchesUntyped(JavaType javaType) {
            return !this._isTyped && javaType.equals(this._type);
        }
    }

    public c(Map<t, g> map) {
        int iA = a(map.size());
        this.f18188b = iA;
        this.f18189c = iA - 1;
        a[] aVarArr = new a[iA];
        for (Map.Entry<t, g> entry : map.entrySet()) {
            t key = entry.getKey();
            int iHashCode = key.hashCode() & this.f18189c;
            aVarArr[iHashCode] = new a(aVarArr[iHashCode], key, entry.getValue());
        }
        this.f18187a = aVarArr;
    }

    public static final int a(int i10) {
        int i11 = 8;
        while (i11 < (i10 <= 64 ? i10 + i10 : i10 + (i10 >> 2))) {
            i11 += i11;
        }
        return i11;
    }

    public static c from(HashMap<t, g> map) {
        return new c(map);
    }

    public int size() {
        return this.f18188b;
    }

    public g typedValueSerializer(JavaType javaType) {
        a aVar = this.f18187a[t.typedHash(javaType) & this.f18189c];
        if (aVar == null) {
            return null;
        }
        if (aVar.matchesTyped(javaType)) {
            return aVar.value;
        }
        do {
            aVar = aVar.next;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.matchesTyped(javaType));
        return aVar.value;
    }

    public g untypedValueSerializer(JavaType javaType) {
        a aVar = this.f18187a[t.untypedHash(javaType) & this.f18189c];
        if (aVar == null) {
            return null;
        }
        if (aVar.matchesUntyped(javaType)) {
            return aVar.value;
        }
        do {
            aVar = aVar.next;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.matchesUntyped(javaType));
        return aVar.value;
    }

    public g typedValueSerializer(Class<?> cls) {
        a aVar = this.f18187a[t.typedHash(cls) & this.f18189c];
        if (aVar == null) {
            return null;
        }
        if (aVar.matchesTyped(cls)) {
            return aVar.value;
        }
        do {
            aVar = aVar.next;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.matchesTyped(cls));
        return aVar.value;
    }

    public g untypedValueSerializer(Class<?> cls) {
        a aVar = this.f18187a[t.untypedHash(cls) & this.f18189c];
        if (aVar == null) {
            return null;
        }
        if (aVar.matchesUntyped(cls)) {
            return aVar.value;
        }
        do {
            aVar = aVar.next;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.matchesUntyped(cls));
        return aVar.value;
    }
}
