package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.databind.ser.l;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class SerializerFactoryConfig implements Serializable {
    private static final long serialVersionUID = 1;
    protected final l[] _additionalKeySerializers;
    protected final l[] _additionalSerializers;
    protected final com.fasterxml.jackson.databind.ser.d[] _modifiers;
    protected static final l[] NO_SERIALIZERS = new l[0];
    protected static final com.fasterxml.jackson.databind.ser.d[] NO_MODIFIERS = new com.fasterxml.jackson.databind.ser.d[0];

    public SerializerFactoryConfig() {
        this(null, null, null);
    }

    public boolean hasKeySerializers() {
        return this._additionalKeySerializers.length > 0;
    }

    public boolean hasSerializerModifiers() {
        return this._modifiers.length > 0;
    }

    public boolean hasSerializers() {
        return this._additionalSerializers.length > 0;
    }

    public Iterable<l> keySerializers() {
        return new com.fasterxml.jackson.databind.util.c(this._additionalKeySerializers);
    }

    public Iterable<com.fasterxml.jackson.databind.ser.d> serializerModifiers() {
        return new com.fasterxml.jackson.databind.util.c(this._modifiers);
    }

    public Iterable<l> serializers() {
        return new com.fasterxml.jackson.databind.util.c(this._additionalSerializers);
    }

    public SerializerFactoryConfig withAdditionalKeySerializers(l lVar) {
        if (lVar == null) {
            throw new IllegalArgumentException("Cannot pass null Serializers");
        }
        return new SerializerFactoryConfig(this._additionalSerializers, (l[]) com.fasterxml.jackson.databind.util.b.insertInListNoDup(this._additionalKeySerializers, lVar), this._modifiers);
    }

    public SerializerFactoryConfig withAdditionalSerializers(l lVar) {
        if (lVar != null) {
            return new SerializerFactoryConfig((l[]) com.fasterxml.jackson.databind.util.b.insertInListNoDup(this._additionalSerializers, lVar), this._additionalKeySerializers, this._modifiers);
        }
        throw new IllegalArgumentException("Cannot pass null Serializers");
    }

    public SerializerFactoryConfig withSerializerModifier(com.fasterxml.jackson.databind.ser.d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("Cannot pass null modifier");
        }
        return new SerializerFactoryConfig(this._additionalSerializers, this._additionalKeySerializers, (com.fasterxml.jackson.databind.ser.d[]) com.fasterxml.jackson.databind.util.b.insertInListNoDup(this._modifiers, dVar));
    }

    public SerializerFactoryConfig(l[] lVarArr, l[] lVarArr2, com.fasterxml.jackson.databind.ser.d[] dVarArr) {
        this._additionalSerializers = lVarArr == null ? NO_SERIALIZERS : lVarArr;
        this._additionalKeySerializers = lVarArr2 == null ? NO_SERIALIZERS : lVarArr2;
        this._modifiers = dVarArr == null ? NO_MODIFIERS : dVarArr;
    }
}
