package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    public static final class a extends r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f2861a = new ArrayList();

        public a(List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                r rVar = (r) it.next();
                if (!(rVar instanceof b)) {
                    this.f2861a.add(rVar);
                }
            }
        }

        public List<r> getCallbacks() {
            return this.f2861a;
        }

        @Override // androidx.camera.core.impl.r
        public void onCaptureCancelled(int i10) {
            Iterator it = this.f2861a.iterator();
            while (it.hasNext()) {
                ((r) it.next()).onCaptureCancelled(i10);
            }
        }

        @Override // androidx.camera.core.impl.r
        public void onCaptureCompleted(int i10, u uVar) {
            Iterator it = this.f2861a.iterator();
            while (it.hasNext()) {
                ((r) it.next()).onCaptureCompleted(i10, uVar);
            }
        }

        @Override // androidx.camera.core.impl.r
        public void onCaptureFailed(int i10, CameraCaptureFailure cameraCaptureFailure) {
            Iterator it = this.f2861a.iterator();
            while (it.hasNext()) {
                ((r) it.next()).onCaptureFailed(i10, cameraCaptureFailure);
            }
        }

        @Override // androidx.camera.core.impl.r
        public void onCaptureProcessProgressed(int i10, int i11) {
            Iterator it = this.f2861a.iterator();
            while (it.hasNext()) {
                ((r) it.next()).onCaptureProcessProgressed(i10, i11);
            }
        }

        @Override // androidx.camera.core.impl.r
        public void onCaptureStarted(int i10) {
            Iterator it = this.f2861a.iterator();
            while (it.hasNext()) {
                ((r) it.next()).onCaptureStarted(i10);
            }
        }
    }

    public static final class b extends r {
        @Override // androidx.camera.core.impl.r
        public void onCaptureCompleted(int i10, u uVar) {
        }

        @Override // androidx.camera.core.impl.r
        public void onCaptureFailed(int i10, CameraCaptureFailure cameraCaptureFailure) {
        }

        @Override // androidx.camera.core.impl.r
        public void onCaptureStarted(int i10) {
        }
    }

    public static r a(List list) {
        return list.isEmpty() ? createNoOpCallback() : list.size() == 1 ? (r) list.get(0) : new a(list);
    }

    public static r createComboCallback(r... rVarArr) {
        return a(Arrays.asList(rVarArr));
    }

    public static r createNoOpCallback() {
        return new b();
    }
}
