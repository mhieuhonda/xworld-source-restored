package com.fasterxml.jackson.core;

/* JADX INFO: loaded from: classes3.dex */
public enum StreamWriteCapability implements com.fasterxml.jackson.core.util.e {
    CAN_WRITE_BINARY_NATIVELY(false),
    CAN_WRITE_FORMATTED_NUMBERS(false);

    private final boolean _defaultState;
    private final int _mask = 1 << ordinal();

    StreamWriteCapability(boolean z10) {
        this._defaultState = z10;
    }

    @Override // com.fasterxml.jackson.core.util.e
    public boolean enabledByDefault() {
        return this._defaultState;
    }

    @Override // com.fasterxml.jackson.core.util.e
    public boolean enabledIn(int i10) {
        return (i10 & this._mask) != 0;
    }

    @Override // com.fasterxml.jackson.core.util.e
    public int getMask() {
        return this._mask;
    }
}
