package com.fasterxml.jackson.databind.jsonFormatVisitors;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;

/* JADX INFO: loaded from: classes4.dex */
public interface d {
    void acceptJsonFormatVisitor(f fVar, JavaType javaType) throws JsonMappingException;
}
