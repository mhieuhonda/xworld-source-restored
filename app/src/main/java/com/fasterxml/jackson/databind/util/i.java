package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;

/* JADX INFO: loaded from: classes4.dex */
public interface i {

    public static abstract class a implements i {
        @Override // com.fasterxml.jackson.databind.util.i
        public abstract /* synthetic */ Object convert(Object obj);

        @Override // com.fasterxml.jackson.databind.util.i
        public abstract /* synthetic */ JavaType getInputType(TypeFactory typeFactory);

        @Override // com.fasterxml.jackson.databind.util.i
        public abstract /* synthetic */ JavaType getOutputType(TypeFactory typeFactory);
    }

    Object convert(Object obj);

    JavaType getInputType(TypeFactory typeFactory);

    JavaType getOutputType(TypeFactory typeFactory);
}
