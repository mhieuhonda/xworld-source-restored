package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.JsonParser;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public interface l {
    JsonToken asToken();

    l at(e eVar);

    l at(String str) throws IllegalArgumentException;

    Iterator<String> fieldNames();

    l get(int i10);

    l get(String str);

    boolean isArray();

    boolean isContainerNode();

    boolean isMissingNode();

    boolean isObject();

    boolean isValueNode();

    JsonParser.NumberType numberType();

    l path(int i10);

    l path(String str);

    int size();

    JsonParser traverse();

    JsonParser traverse(g gVar);
}
