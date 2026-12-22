package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationConfig;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public interface e {
    b buildTypeDeserializer(DeserializationConfig deserializationConfig, JavaType javaType, Collection<NamedType> collection);

    f buildTypeSerializer(SerializationConfig serializationConfig, JavaType javaType, Collection<NamedType> collection);

    e defaultImpl(Class<?> cls);

    Class<?> getDefaultImpl();

    e inclusion(JsonTypeInfo.As as);

    e init(JsonTypeInfo.Id id2, c cVar);

    e typeIdVisibility(boolean z10);

    e typeProperty(String str);

    e withDefaultImpl(Class<?> cls);
}
