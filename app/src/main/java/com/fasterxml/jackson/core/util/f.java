package com.fasterxml.jackson.core.util;

/* JADX INFO: loaded from: classes3.dex */
public final class f {
    protected int _enabled;

    public f(int i10) {
        this._enabled = i10;
    }

    public static <F extends e> f fromBitmask(int i10) {
        return new f(i10);
    }

    public static <F extends e> f fromDefaults(F[] fArr) {
        if (fArr.length > 31) {
            throw new IllegalArgumentException(String.format("Can not use type `%s` with JacksonFeatureSet: too many entries (%d > 31)", fArr[0].getClass().getName(), Integer.valueOf(fArr.length)));
        }
        int mask = 0;
        for (F f10 : fArr) {
            if (f10.enabledByDefault()) {
                mask |= f10.getMask();
            }
        }
        return new f(mask);
    }

    public int asBitmask() {
        return this._enabled;
    }

    public boolean isEnabled(e eVar) {
        return (eVar.getMask() & this._enabled) != 0;
    }

    public f with(e eVar) {
        int mask = eVar.getMask() | this._enabled;
        return mask == this._enabled ? this : new f(mask);
    }

    public f without(e eVar) {
        int i10 = (~eVar.getMask()) & this._enabled;
        return i10 == this._enabled ? this : new f(i10);
    }
}
