package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeBindings;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public interface t {

    public static class a implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TypeFactory f18141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TypeBindings f18142b;

        public a(TypeFactory typeFactory, TypeBindings typeBindings) {
            this.f18141a = typeFactory;
            this.f18142b = typeBindings;
        }

        @Override // com.fasterxml.jackson.databind.introspect.t
        public JavaType resolveType(Type type) {
            return this.f18141a.resolveMemberType(type, this.f18142b);
        }
    }

    JavaType resolveType(Type type);
}
