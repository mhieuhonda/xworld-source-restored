package com.sun.jna.ptr;

import com.sun.jna.Pointer;

/* JADX INFO: loaded from: classes4.dex */
public class IntByReference extends ByReference {
    public IntByReference() {
        this(0);
    }

    public int getValue() {
        return getPointer().getInt(0L);
    }

    public void setValue(int i10) {
        getPointer().setInt(0L, i10);
    }

    @Override // com.sun.jna.ptr.ByReference, com.sun.jna.PointerType
    public String toString() {
        return String.format("int@0x%1$x=0x%2$x (%2$d)", Long.valueOf(Pointer.nativeValue(getPointer())), Integer.valueOf(getValue()));
    }

    public IntByReference(int i10) {
        super(4);
        setValue(i10);
    }
}
