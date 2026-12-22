package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.core.i;
import com.fasterxml.jackson.core.io.SerializedString;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.g;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final boolean alwaysAsId;
    public final ObjectIdGenerator<?> generator;
    public final JavaType idType;
    public final i propertyName;
    public final g serializer;

    public a(JavaType javaType, i iVar, ObjectIdGenerator<?> objectIdGenerator, g gVar, boolean z10) {
        this.idType = javaType;
        this.propertyName = iVar;
        this.generator = objectIdGenerator;
        this.serializer = gVar;
        this.alwaysAsId = z10;
    }

    public static a construct(JavaType javaType, PropertyName propertyName, ObjectIdGenerator<?> objectIdGenerator, boolean z10) {
        String simpleName = propertyName == null ? null : propertyName.getSimpleName();
        return new a(javaType, simpleName != null ? new SerializedString(simpleName) : null, objectIdGenerator, null, z10);
    }

    public a withAlwaysAsId(boolean z10) {
        return z10 == this.alwaysAsId ? this : new a(this.idType, this.propertyName, this.generator, this.serializer, z10);
    }

    public a withSerializer(g gVar) {
        return new a(this.idType, this.propertyName, this.generator, gVar, this.alwaysAsId);
    }
}
