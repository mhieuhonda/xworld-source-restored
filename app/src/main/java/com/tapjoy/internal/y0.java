package com.tapjoy.internal;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes6.dex */
public class y0 implements x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23412a;

    public y0(String str) {
        this.f23412a = str;
    }

    @Override // com.tapjoy.internal.x0
    public void a(Writer writer) throws IOException {
        writer.write(this.f23412a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y0) {
            return this.f23412a.equals(((y0) obj).f23412a);
        }
        return false;
    }

    public int hashCode() {
        return this.f23412a.hashCode();
    }

    public String toString() {
        return this.f23412a;
    }
}
