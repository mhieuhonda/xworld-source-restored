package androidx.camera.core.processing;

import androidx.camera.core.ProcessingException;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.c3;
import androidx.camera.core.d3;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes.dex */
public interface u0 extends d3 {
    @Override // androidx.camera.core.d3
    /* synthetic */ void onInputSurface(SurfaceRequest surfaceRequest) throws ProcessingException;

    @Override // androidx.camera.core.d3
    /* synthetic */ void onOutputSurface(c3 c3Var) throws ProcessingException;

    void release();

    ListenableFuture<Void> snapshot(int i10, int i11);
}
