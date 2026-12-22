package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class j implements com.fasterxml.jackson.databind.jsontype.c {
    protected final JavaType _baseType;
    protected final TypeFactory _typeFactory;

    public j() {
        this(null, null);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.c
    public String getDescForKnownTypeIds() {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.c
    public abstract /* synthetic */ JsonTypeInfo.Id getMechanism();

    @Override // com.fasterxml.jackson.databind.jsontype.c
    public String idFromBaseType() {
        return idFromValueAndType(null, this._baseType.getRawClass());
    }

    @Override // com.fasterxml.jackson.databind.jsontype.c
    public abstract /* synthetic */ String idFromValue(Object obj);

    @Override // com.fasterxml.jackson.databind.jsontype.c
    public abstract /* synthetic */ String idFromValueAndType(Object obj, Class cls);

    @Override // com.fasterxml.jackson.databind.jsontype.c
    public void init(JavaType javaType) {
    }

    @Override // com.fasterxml.jackson.databind.jsontype.c
    public JavaType typeFromId(com.fasterxml.jackson.databind.c cVar, String str) throws IOException {
        throw new IllegalStateException("Sub-class " + getClass().getName() + " MUST implement `typeFromId(DatabindContext,String)");
    }

    public j(JavaType javaType, TypeFactory typeFactory) {
        this._baseType = javaType;
        this._typeFactory = typeFactory;
    }
}
