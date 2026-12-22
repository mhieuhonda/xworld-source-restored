package androidx.transition;

import android.view.View;
import android.view.WindowId;

/* JADX INFO: loaded from: classes3.dex */
public class q0 implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowId f15399a;

    public q0(View view) {
        this.f15399a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof q0) && ((q0) obj).f15399a.equals(this.f15399a);
    }

    public int hashCode() {
        return this.f15399a.hashCode();
    }
}
