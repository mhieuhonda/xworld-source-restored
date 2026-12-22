package o6;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f34122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f34123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34125d;

    public b(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f34122a = z10;
        this.f34123b = z11;
        this.f34124c = z12;
        this.f34125d = z13;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f34122a == bVar.f34122a && this.f34123b == bVar.f34123b && this.f34124c == bVar.f34124c && this.f34125d == bVar.f34125d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public int hashCode() {
        ?? r02 = this.f34122a;
        int i10 = r02;
        if (this.f34123b) {
            i10 = r02 + 16;
        }
        int i11 = i10;
        if (this.f34124c) {
            i11 = i10 + 256;
        }
        return this.f34125d ? i11 + 4096 : i11;
    }

    public boolean isConnected() {
        return this.f34122a;
    }

    public boolean isMetered() {
        return this.f34124c;
    }

    public boolean isNotRoaming() {
        return this.f34125d;
    }

    public boolean isValidated() {
        return this.f34123b;
    }

    @NonNull
    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.f34122a), Boolean.valueOf(this.f34123b), Boolean.valueOf(this.f34124c), Boolean.valueOf(this.f34125d));
    }
}
