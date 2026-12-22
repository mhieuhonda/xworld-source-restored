package com.fasterxml.jackson.databind.jsonFormatVisitors;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;

/* JADX INFO: loaded from: classes4.dex */
public interface f extends e {

    public static class a implements f {
        protected com.fasterxml.jackson.databind.l _provider;

        public a() {
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.f
        public com.fasterxml.jackson.databind.jsonFormatVisitors.a expectAnyFormat(JavaType javaType) throws JsonMappingException {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.f
        public b expectArrayFormat(JavaType javaType) throws JsonMappingException {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.f
        public c expectBooleanFormat(JavaType javaType) throws JsonMappingException {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.f
        public g expectIntegerFormat(JavaType javaType) throws JsonMappingException {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.f
        public h expectMapFormat(JavaType javaType) throws JsonMappingException {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.f
        public i expectNullFormat(JavaType javaType) throws JsonMappingException {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.f
        public j expectNumberFormat(JavaType javaType) throws JsonMappingException {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.f
        public k expectObjectFormat(JavaType javaType) throws JsonMappingException {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.f
        public l expectStringFormat(JavaType javaType) throws JsonMappingException {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.f, com.fasterxml.jackson.databind.jsonFormatVisitors.e
        public com.fasterxml.jackson.databind.l getProvider() {
            return this._provider;
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.f, com.fasterxml.jackson.databind.jsonFormatVisitors.e
        public void setProvider(com.fasterxml.jackson.databind.l lVar) {
            this._provider = lVar;
        }

        public a(com.fasterxml.jackson.databind.l lVar) {
            this._provider = lVar;
        }
    }

    com.fasterxml.jackson.databind.jsonFormatVisitors.a expectAnyFormat(JavaType javaType) throws JsonMappingException;

    b expectArrayFormat(JavaType javaType) throws JsonMappingException;

    c expectBooleanFormat(JavaType javaType) throws JsonMappingException;

    g expectIntegerFormat(JavaType javaType) throws JsonMappingException;

    h expectMapFormat(JavaType javaType) throws JsonMappingException;

    i expectNullFormat(JavaType javaType) throws JsonMappingException;

    j expectNumberFormat(JavaType javaType) throws JsonMappingException;

    k expectObjectFormat(JavaType javaType) throws JsonMappingException;

    l expectStringFormat(JavaType javaType) throws JsonMappingException;

    @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.e
    /* synthetic */ com.fasterxml.jackson.databind.l getProvider();

    @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.e
    /* synthetic */ void setProvider(com.fasterxml.jackson.databind.l lVar);
}
