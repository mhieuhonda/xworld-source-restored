package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.deser.SettableAnyProperty;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {
    public final f next;
    public final Object value;

    public static final class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SettableAnyProperty f18067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f18068b;

        public a(f fVar, Object obj, SettableAnyProperty settableAnyProperty, String str) {
            super(fVar, obj);
            this.f18067a = settableAnyProperty;
            this.f18068b = str;
        }

        @Override // com.fasterxml.jackson.databind.deser.impl.f
        public void assign(Object obj) throws IOException {
            this.f18067a.set(obj, this.f18068b, this.value);
        }
    }

    public static final class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f18069a;

        public b(f fVar, Object obj, Object obj2) {
            super(fVar, obj);
            this.f18069a = obj2;
        }

        @Override // com.fasterxml.jackson.databind.deser.impl.f
        public void assign(Object obj) throws IOException {
            ((Map) obj).put(this.f18069a, this.value);
        }
    }

    public static final class c extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SettableBeanProperty f18070a;

        public c(f fVar, Object obj, SettableBeanProperty settableBeanProperty) {
            super(fVar, obj);
            this.f18070a = settableBeanProperty;
        }

        @Override // com.fasterxml.jackson.databind.deser.impl.f
        public void assign(Object obj) throws IOException {
            this.f18070a.set(obj, this.value);
        }
    }

    public f(f fVar, Object obj) {
        this.next = fVar;
        this.value = obj;
    }

    public abstract void assign(Object obj) throws IOException;
}
