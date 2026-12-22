package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    public List<BeanPropertyWriter> changeProperties(SerializationConfig serializationConfig, com.fasterxml.jackson.databind.b bVar, List<BeanPropertyWriter> list) {
        return list;
    }

    public com.fasterxml.jackson.databind.g modifyArraySerializer(SerializationConfig serializationConfig, ArrayType arrayType, com.fasterxml.jackson.databind.b bVar, com.fasterxml.jackson.databind.g gVar) {
        return gVar;
    }

    public com.fasterxml.jackson.databind.g modifyCollectionLikeSerializer(SerializationConfig serializationConfig, CollectionLikeType collectionLikeType, com.fasterxml.jackson.databind.b bVar, com.fasterxml.jackson.databind.g gVar) {
        return gVar;
    }

    public com.fasterxml.jackson.databind.g modifyCollectionSerializer(SerializationConfig serializationConfig, CollectionType collectionType, com.fasterxml.jackson.databind.b bVar, com.fasterxml.jackson.databind.g gVar) {
        return gVar;
    }

    public com.fasterxml.jackson.databind.g modifyEnumSerializer(SerializationConfig serializationConfig, JavaType javaType, com.fasterxml.jackson.databind.b bVar, com.fasterxml.jackson.databind.g gVar) {
        return gVar;
    }

    public com.fasterxml.jackson.databind.g modifyKeySerializer(SerializationConfig serializationConfig, JavaType javaType, com.fasterxml.jackson.databind.b bVar, com.fasterxml.jackson.databind.g gVar) {
        return gVar;
    }

    public com.fasterxml.jackson.databind.g modifyMapLikeSerializer(SerializationConfig serializationConfig, MapLikeType mapLikeType, com.fasterxml.jackson.databind.b bVar, com.fasterxml.jackson.databind.g gVar) {
        return gVar;
    }

    public com.fasterxml.jackson.databind.g modifyMapSerializer(SerializationConfig serializationConfig, MapType mapType, com.fasterxml.jackson.databind.b bVar, com.fasterxml.jackson.databind.g gVar) {
        return gVar;
    }

    public com.fasterxml.jackson.databind.g modifySerializer(SerializationConfig serializationConfig, com.fasterxml.jackson.databind.b bVar, com.fasterxml.jackson.databind.g gVar) {
        return gVar;
    }

    public List<BeanPropertyWriter> orderProperties(SerializationConfig serializationConfig, com.fasterxml.jackson.databind.b bVar, List<BeanPropertyWriter> list) {
        return list;
    }

    public c updateBuilder(SerializationConfig serializationConfig, com.fasterxml.jackson.databind.b bVar, c cVar) {
        return cVar;
    }
}
