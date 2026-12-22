package androidx.recyclerview.widget;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class e implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f14812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14813b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14814c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14815d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f14816e = null;

    public e(@NonNull o oVar) {
        this.f14812a = oVar;
    }

    public void dispatchLastEvent() {
        int i10 = this.f14813b;
        if (i10 == 0) {
            return;
        }
        if (i10 == 1) {
            this.f14812a.onInserted(this.f14814c, this.f14815d);
        } else if (i10 == 2) {
            this.f14812a.onRemoved(this.f14814c, this.f14815d);
        } else if (i10 == 3) {
            this.f14812a.onChanged(this.f14814c, this.f14815d, this.f14816e);
        }
        this.f14816e = null;
        this.f14813b = 0;
    }

    @Override // androidx.recyclerview.widget.o
    public void onChanged(int i10, int i11, Object obj) {
        int i12;
        if (this.f14813b == 3) {
            int i13 = this.f14814c;
            int i14 = this.f14815d;
            if (i10 <= i13 + i14 && (i12 = i10 + i11) >= i13 && this.f14816e == obj) {
                this.f14814c = Math.min(i10, i13);
                this.f14815d = Math.max(i14 + i13, i12) - this.f14814c;
                return;
            }
        }
        dispatchLastEvent();
        this.f14814c = i10;
        this.f14815d = i11;
        this.f14816e = obj;
        this.f14813b = 3;
    }

    @Override // androidx.recyclerview.widget.o
    public void onInserted(int i10, int i11) {
        int i12;
        if (this.f14813b == 1 && i10 >= (i12 = this.f14814c)) {
            int i13 = this.f14815d;
            if (i10 <= i12 + i13) {
                this.f14815d = i13 + i11;
                this.f14814c = Math.min(i10, i12);
                return;
            }
        }
        dispatchLastEvent();
        this.f14814c = i10;
        this.f14815d = i11;
        this.f14813b = 1;
    }

    @Override // androidx.recyclerview.widget.o
    public void onMoved(int i10, int i11) {
        dispatchLastEvent();
        this.f14812a.onMoved(i10, i11);
    }

    @Override // androidx.recyclerview.widget.o
    public void onRemoved(int i10, int i11) {
        int i12;
        if (this.f14813b == 2 && (i12 = this.f14814c) >= i10 && i12 <= i10 + i11) {
            this.f14815d += i11;
            this.f14814c = i10;
        } else {
            dispatchLastEvent();
            this.f14814c = i10;
            this.f14815d = i11;
            this.f14813b = 2;
        }
    }
}
