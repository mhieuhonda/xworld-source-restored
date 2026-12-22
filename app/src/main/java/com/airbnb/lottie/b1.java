package com.airbnb.lottie;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f17193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f17194b;

    public b1(Object obj) {
        this.f17193a = obj;
        this.f17194b = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        if (getValue() != null && getValue().equals(b1Var.getValue())) {
            return true;
        }
        if (getException() == null || b1Var.getException() == null) {
            return false;
        }
        return getException().toString().equals(getException().toString());
    }

    public Throwable getException() {
        return this.f17194b;
    }

    public Object getValue() {
        return this.f17193a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getValue(), getException()});
    }

    public b1(Throwable th2) {
        this.f17194b = th2;
        this.f17193a = null;
    }
}
