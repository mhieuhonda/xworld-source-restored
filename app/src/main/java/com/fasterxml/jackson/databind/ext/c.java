package com.fasterxml.jackson.databind.ext;

/* JADX INFO: loaded from: classes4.dex */
public class c extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f18097b = b.a();

    @Override // com.fasterxml.jackson.databind.ext.a
    public Class<?> getClassJavaNioFilePath() {
        return this.f18097b;
    }

    @Override // com.fasterxml.jackson.databind.ext.a
    public com.fasterxml.jackson.databind.d getDeserializerForJavaNioFilePath(Class<?> cls) {
        if (cls == this.f18097b) {
            return new NioPathDeserializer();
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.ext.a
    public com.fasterxml.jackson.databind.g getSerializerForJavaNioFilePath(Class<?> cls) {
        if (this.f18097b.isAssignableFrom(cls)) {
            return new NioPathSerializer();
        }
        return null;
    }
}
