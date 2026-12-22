package j$.util;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class OptionalInt {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final OptionalInt f29010c = new OptionalInt();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29012b;

    public OptionalInt() {
        this.f29011a = false;
        this.f29012b = 0;
    }

    public static OptionalInt empty() {
        return f29010c;
    }

    public OptionalInt(int i10) {
        this.f29011a = true;
        this.f29012b = i10;
    }

    public static OptionalInt of(int i10) {
        return new OptionalInt(i10);
    }

    public int getAsInt() {
        if (!this.f29011a) {
            throw new NoSuchElementException("No value present");
        }
        return this.f29012b;
    }

    public boolean isPresent() {
        return this.f29011a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OptionalInt)) {
            return false;
        }
        OptionalInt optionalInt = (OptionalInt) obj;
        boolean z10 = this.f29011a;
        return (z10 && optionalInt.f29011a) ? this.f29012b == optionalInt.f29012b : z10 == optionalInt.f29011a;
    }

    public final int hashCode() {
        if (this.f29011a) {
            return this.f29012b;
        }
        return 0;
    }

    public final String toString() {
        if (this.f29011a) {
            return "OptionalInt[" + this.f29012b + "]";
        }
        return "OptionalInt.empty";
    }
}
