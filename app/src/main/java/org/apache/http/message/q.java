package org.apache.http.message;

/* JADX INFO: loaded from: classes7.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34941c;

    public q(int i10, int i11) {
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Lower bound cannot be negative");
        }
        if (i10 > i11) {
            throw new IndexOutOfBoundsException("Lower bound cannot be greater then upper bound");
        }
        this.f34939a = i10;
        this.f34940b = i11;
        this.f34941c = i10;
    }

    public boolean atEnd() {
        return this.f34941c >= this.f34940b;
    }

    public int getLowerBound() {
        return this.f34939a;
    }

    public int getPos() {
        return this.f34941c;
    }

    public int getUpperBound() {
        return this.f34940b;
    }

    public String toString() {
        return kotlinx.serialization.json.internal.b.BEGIN_LIST + Integer.toString(this.f34939a) + '>' + Integer.toString(this.f34941c) + '>' + Integer.toString(this.f34940b) + kotlinx.serialization.json.internal.b.END_LIST;
    }

    public void updatePos(int i10) {
        if (i10 < this.f34939a) {
            throw new IndexOutOfBoundsException("pos: " + i10 + " < lowerBound: " + this.f34939a);
        }
        if (i10 <= this.f34940b) {
            this.f34941c = i10;
            return;
        }
        throw new IndexOutOfBoundsException("pos: " + i10 + " > upperBound: " + this.f34940b);
    }
}
