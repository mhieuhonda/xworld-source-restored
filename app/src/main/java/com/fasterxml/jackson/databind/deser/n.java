package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.DeserializationConfig;

/* JADX INFO: loaded from: classes4.dex */
public interface n {

    public static class a implements n {
        @Override // com.fasterxml.jackson.databind.deser.n
        public ValueInstantiator findValueInstantiator(DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.b bVar, ValueInstantiator valueInstantiator) {
            return valueInstantiator;
        }
    }

    ValueInstantiator findValueInstantiator(DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.b bVar, ValueInstantiator valueInstantiator);
}
