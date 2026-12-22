package t2;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.c3;
import androidx.camera.core.e2;
import androidx.camera.core.n0;
import androidx.camera.core.p0;
import androidx.camera.core.processing.a0;
import androidx.camera.core.processing.e0;
import androidx.camera.core.processing.util.GLUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f45825b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f45826c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n0 f45827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n0 f45828e;

    public b(n0 n0Var, n0 n0Var2) {
        this.f45827d = n0Var;
        this.f45828e = n0Var2;
    }

    public static float[] g(Size size, Size size2, n0 n0Var) {
        float[] fArrCreate4x4IdentityMatrix = GLUtils.create4x4IdentityMatrix();
        float[] fArrCreate4x4IdentityMatrix2 = GLUtils.create4x4IdentityMatrix();
        float[] fArrCreate4x4IdentityMatrix3 = GLUtils.create4x4IdentityMatrix();
        Matrix.scaleM(fArrCreate4x4IdentityMatrix, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        if (((Float) n0Var.getScale().first).floatValue() != 0.0f || ((Float) n0Var.getScale().second).floatValue() != 0.0f) {
            Matrix.translateM(fArrCreate4x4IdentityMatrix2, 0, ((Float) n0Var.getOffset().first).floatValue() / ((Float) n0Var.getScale().first).floatValue(), ((Float) n0Var.getOffset().second).floatValue() / ((Float) n0Var.getScale().second).floatValue(), 0.0f);
        }
        Matrix.multiplyMM(fArrCreate4x4IdentityMatrix3, 0, fArrCreate4x4IdentityMatrix, 0, fArrCreate4x4IdentityMatrix2, 0);
        return fArrCreate4x4IdentityMatrix3;
    }

    public int getTextureName(boolean z10) {
        GLUtils.checkInitializedOrThrow(this.mInitialized, true);
        GLUtils.checkGlThreadOrThrow(this.mGlThread);
        return z10 ? this.f45825b : this.f45826c;
    }

    public final void h(androidx.camera.core.processing.util.f fVar, c3 c3Var, SurfaceTexture surfaceTexture, n0 n0Var, int i10, boolean z10) {
        useAndConfigureProgramWithTexture(i10);
        GLES20.glViewport(0, 0, fVar.getWidth(), fVar.getHeight());
        GLES20.glScissor(0, 0, fVar.getWidth(), fVar.getHeight());
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        c3Var.updateTransformMatrix(fArr2, fArr, z10);
        GLUtils.e eVar = (GLUtils.e) androidx.core.util.i.checkNotNull(this.mCurrentProgram);
        if (eVar instanceof GLUtils.f) {
            ((GLUtils.f) eVar).updateTextureMatrix(fArr2);
        }
        eVar.updateTransformMatrix(g(new Size((int) (fVar.getWidth() * ((Float) n0Var.getScale().first).floatValue()), (int) (fVar.getHeight() * ((Float) n0Var.getScale().second).floatValue())), new Size(fVar.getWidth(), fVar.getHeight()), n0Var));
        eVar.updateAlpha(n0Var.getAlpha());
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        GLUtils.checkGlErrorOrThrow("glDrawArrays");
        GLES20.glDisable(3042);
    }

    @Override // androidx.camera.core.processing.a0
    public androidx.camera.core.processing.util.d init(p0 p0Var, Map<GLUtils.InputFormat, e0> map) throws Throwable {
        androidx.camera.core.processing.util.d dVarInit = super.init(p0Var, map);
        this.f45825b = GLUtils.createTexture();
        this.f45826c = GLUtils.createTexture();
        return dVarInit;
    }

    @Override // androidx.camera.core.processing.a0
    public void release() {
        super.release();
        this.f45825b = -1;
        this.f45826c = -1;
    }

    public void render(long j10, Surface surface, c3 c3Var, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
        GLUtils.checkInitializedOrThrow(this.mInitialized, true);
        GLUtils.checkGlThreadOrThrow(this.mGlThread);
        androidx.camera.core.processing.util.f outSurfaceOrThrow = getOutSurfaceOrThrow(surface);
        if (outSurfaceOrThrow == GLUtils.NO_OUTPUT_SURFACE) {
            outSurfaceOrThrow = createOutputSurfaceInternal(surface);
            if (outSurfaceOrThrow == null) {
                return;
            } else {
                this.mOutputSurfaceMap.put(surface, outSurfaceOrThrow);
            }
        }
        androidx.camera.core.processing.util.f fVar = outSurfaceOrThrow;
        if (surface != this.mCurrentSurface) {
            makeCurrent(fVar.getEglSurface());
            this.mCurrentSurface = surface;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        h(fVar, c3Var, surfaceTexture, this.f45827d, this.f45825b, true);
        h(fVar, c3Var, surfaceTexture2, this.f45828e, this.f45826c, false);
        EGLExt.eglPresentationTimeANDROID(this.mEglDisplay, fVar.getEglSurface(), j10);
        if (EGL14.eglSwapBuffers(this.mEglDisplay, fVar.getEglSurface())) {
            return;
        }
        e2.w("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        removeOutputSurfaceInternal(surface, false);
    }
}
