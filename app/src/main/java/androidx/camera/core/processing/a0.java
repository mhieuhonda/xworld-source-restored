package androidx.camera.core.processing;

import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.e2;
import androidx.camera.core.processing.util.GLUtils;
import androidx.camera.core.processing.util.d;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class a0 {
    protected Surface mCurrentSurface;
    protected EGLConfig mEglConfig;
    protected Thread mGlThread;
    protected final AtomicBoolean mInitialized = new AtomicBoolean(false);
    protected final Map<Surface, androidx.camera.core.processing.util.f> mOutputSurfaceMap = new HashMap();
    protected EGLDisplay mEglDisplay = EGL14.EGL_NO_DISPLAY;
    protected EGLContext mEglContext = EGL14.EGL_NO_CONTEXT;
    protected int[] mSurfaceAttrib = GLUtils.EMPTY_ATTRIBS;
    protected EGLSurface mTempSurface = EGL14.EGL_NO_SURFACE;
    protected Map<GLUtils.InputFormat, GLUtils.e> mProgramHandles = Collections.EMPTY_MAP;
    protected GLUtils.e mCurrentProgram = null;
    protected GLUtils.InputFormat mCurrentInputformat = GLUtils.InputFormat.UNKNOWN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3176a = -1;

    public final void a(int i10) {
        GLES20.glActiveTexture(33984);
        GLUtils.checkGlErrorOrThrow("glActiveTexture");
        GLES20.glBindTexture(36197, i10);
        GLUtils.checkGlErrorOrThrow("glBindTexture");
    }

    public final void b(androidx.camera.core.p0 p0Var, d.a aVar) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.mEglDisplay = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            throw new IllegalStateException("Unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.mEglDisplay, iArr, 0, iArr, 1)) {
            this.mEglDisplay = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        if (aVar != null) {
            aVar.setEglVersion(iArr[0] + v8.a.JWT_DELIMITER + iArr[1]);
        }
        int i10 = p0Var.is10BitHdr() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.mEglDisplay, new int[]{12324, i10, 12323, i10, 12322, i10, 12321, p0Var.is10BitHdr() ? 2 : 8, 12325, 0, 12326, 0, 12352, p0Var.is10BitHdr() ? 64 : 4, 12610, p0Var.is10BitHdr() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new IllegalStateException("Unable to find a suitable EGLConfig");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.mEglDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, p0Var.is10BitHdr() ? 3 : 2, 12344}, 0);
        GLUtils.checkEglErrorOrThrow("eglCreateContext");
        this.mEglConfig = eGLConfig;
        this.mEglContext = eGLContextEglCreateContext;
        EGL14.eglQueryContext(this.mEglDisplay, eGLContextEglCreateContext, 12440, new int[1], 0);
    }

    public final void c() {
        EGLDisplay eGLDisplay = this.mEglDisplay;
        EGLConfig eGLConfig = this.mEglConfig;
        Objects.requireNonNull(eGLConfig);
        this.mTempSurface = GLUtils.createPBufferSurface(eGLDisplay, eGLConfig, 1, 1);
    }

    public androidx.camera.core.processing.util.f createOutputSurfaceInternal(Surface surface) {
        try {
            EGLDisplay eGLDisplay = this.mEglDisplay;
            EGLConfig eGLConfig = this.mEglConfig;
            Objects.requireNonNull(eGLConfig);
            EGLSurface eGLSurfaceCreateWindowSurface = GLUtils.createWindowSurface(eGLDisplay, eGLConfig, surface, this.mSurfaceAttrib);
            Size surfaceSize = GLUtils.getSurfaceSize(this.mEglDisplay, eGLSurfaceCreateWindowSurface);
            return androidx.camera.core.processing.util.f.of(eGLSurfaceCreateWindowSurface, surfaceSize.getWidth(), surfaceSize.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e10) {
            e2.w("OpenGlRenderer", "Failed to create EGL surface: " + e10.getMessage(), e10);
            return null;
        }
    }

    public final androidx.core.util.e d(androidx.camera.core.p0 p0Var) {
        GLUtils.checkInitializedOrThrow(this.mInitialized, false);
        try {
            b(p0Var, null);
            c();
            makeCurrent(this.mTempSurface);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString(this.mEglDisplay, 12373);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            if (strEglQueryString == null) {
                strEglQueryString = "";
            }
            return new androidx.core.util.e(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e10) {
            e2.w("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e10.getMessage(), e10);
            return new androidx.core.util.e("", "");
        } finally {
            e();
        }
    }

    public final void e() {
        Iterator<GLUtils.e> it = this.mProgramHandles.values().iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
        this.mProgramHandles = Collections.EMPTY_MAP;
        this.mCurrentProgram = null;
        if (!Objects.equals(this.mEglDisplay, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.mEglDisplay;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            for (androidx.camera.core.processing.util.f fVar : this.mOutputSurfaceMap.values()) {
                if (!Objects.equals(fVar.getEglSurface(), EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.mEglDisplay, fVar.getEglSurface())) {
                    GLUtils.checkEglErrorOrLog("eglDestroySurface");
                }
            }
            this.mOutputSurfaceMap.clear();
            if (!Objects.equals(this.mTempSurface, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.mEglDisplay, this.mTempSurface);
                this.mTempSurface = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.mEglContext, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.mEglDisplay, this.mEglContext);
                this.mEglContext = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.mEglDisplay);
            this.mEglDisplay = EGL14.EGL_NO_DISPLAY;
        }
        this.mEglConfig = null;
        this.f3176a = -1;
        this.mCurrentInputformat = GLUtils.InputFormat.UNKNOWN;
        this.mCurrentSurface = null;
        this.mGlThread = null;
    }

    public final void f(ByteBuffer byteBuffer, Size size, float[] fArr) {
        androidx.core.util.i.checkArgument(byteBuffer.capacity() == (size.getWidth() * size.getHeight()) * 4, "ByteBuffer capacity is not equal to width * height * 4.");
        androidx.core.util.i.checkArgument(byteBuffer.isDirect(), "ByteBuffer is not direct.");
        int iGenerateTexture = GLUtils.generateTexture();
        GLES20.glActiveTexture(33985);
        GLUtils.checkGlErrorOrThrow("glActiveTexture");
        GLES20.glBindTexture(3553, iGenerateTexture);
        GLUtils.checkGlErrorOrThrow("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, size.getWidth(), size.getHeight(), 0, 6407, 5121, null);
        GLUtils.checkGlErrorOrThrow("glTexImage2D");
        GLES20.glTexParameteri(3553, androidx.work.d.MAX_DATA_BYTES, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int iGenerateFbo = GLUtils.generateFbo();
        GLES20.glBindFramebuffer(36160, iGenerateFbo);
        GLUtils.checkGlErrorOrThrow("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iGenerateTexture, 0);
        GLUtils.checkGlErrorOrThrow("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        GLUtils.checkGlErrorOrThrow("glActiveTexture");
        GLES20.glBindTexture(36197, this.f3176a);
        GLUtils.checkGlErrorOrThrow("glBindTexture");
        this.mCurrentSurface = null;
        GLES20.glViewport(0, 0, size.getWidth(), size.getHeight());
        GLES20.glScissor(0, 0, size.getWidth(), size.getHeight());
        GLUtils.e eVar = (GLUtils.e) androidx.core.util.i.checkNotNull(this.mCurrentProgram);
        if (eVar instanceof GLUtils.f) {
            ((GLUtils.f) eVar).updateTextureMatrix(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        GLUtils.checkGlErrorOrThrow("glDrawArrays");
        GLES20.glReadPixels(0, 0, size.getWidth(), size.getHeight(), 6408, 5121, byteBuffer);
        GLUtils.checkGlErrorOrThrow("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        GLUtils.deleteTexture(iGenerateTexture);
        GLUtils.deleteFbo(iGenerateFbo);
        a(this.f3176a);
    }

    public androidx.camera.core.processing.util.f getOutSurfaceOrThrow(Surface surface) {
        androidx.core.util.i.checkState(this.mOutputSurfaceMap.containsKey(surface), "The surface is not registered.");
        androidx.camera.core.processing.util.f fVar = this.mOutputSurfaceMap.get(surface);
        Objects.requireNonNull(fVar);
        return fVar;
    }

    public int getTextureName() {
        GLUtils.checkInitializedOrThrow(this.mInitialized, true);
        GLUtils.checkGlThreadOrThrow(this.mGlThread);
        return this.f3176a;
    }

    public androidx.camera.core.processing.util.d init(androidx.camera.core.p0 p0Var) {
        return init(p0Var, Collections.EMPTY_MAP);
    }

    public void makeCurrent(EGLSurface eGLSurface) {
        androidx.core.util.i.checkNotNull(this.mEglDisplay);
        androidx.core.util.i.checkNotNull(this.mEglContext);
        if (!EGL14.eglMakeCurrent(this.mEglDisplay, eGLSurface, eGLSurface, this.mEglContext)) {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    public void registerOutputSurface(Surface surface) {
        GLUtils.checkInitializedOrThrow(this.mInitialized, true);
        GLUtils.checkGlThreadOrThrow(this.mGlThread);
        if (this.mOutputSurfaceMap.containsKey(surface)) {
            return;
        }
        this.mOutputSurfaceMap.put(surface, GLUtils.NO_OUTPUT_SURFACE);
    }

    public void release() {
        if (this.mInitialized.getAndSet(false)) {
            GLUtils.checkGlThreadOrThrow(this.mGlThread);
            e();
        }
    }

    public void removeOutputSurfaceInternal(Surface surface, boolean z10) {
        if (this.mCurrentSurface == surface) {
            this.mCurrentSurface = null;
            makeCurrent(this.mTempSurface);
        }
        androidx.camera.core.processing.util.f fVarRemove = z10 ? this.mOutputSurfaceMap.remove(surface) : this.mOutputSurfaceMap.put(surface, GLUtils.NO_OUTPUT_SURFACE);
        if (fVarRemove == null || fVarRemove == GLUtils.NO_OUTPUT_SURFACE) {
            return;
        }
        try {
            EGL14.eglDestroySurface(this.mEglDisplay, fVarRemove.getEglSurface());
        } catch (RuntimeException e10) {
            e2.w("OpenGlRenderer", "Failed to destroy EGL surface: " + e10.getMessage(), e10);
        }
    }

    public void render(long j10, float[] fArr, Surface surface) {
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
        if (surface != this.mCurrentSurface) {
            makeCurrent(outSurfaceOrThrow.getEglSurface());
            this.mCurrentSurface = surface;
            GLES20.glViewport(0, 0, outSurfaceOrThrow.getWidth(), outSurfaceOrThrow.getHeight());
            GLES20.glScissor(0, 0, outSurfaceOrThrow.getWidth(), outSurfaceOrThrow.getHeight());
        }
        GLUtils.e eVar = (GLUtils.e) androidx.core.util.i.checkNotNull(this.mCurrentProgram);
        if (eVar instanceof GLUtils.f) {
            ((GLUtils.f) eVar).updateTextureMatrix(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        GLUtils.checkGlErrorOrThrow("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.mEglDisplay, outSurfaceOrThrow.getEglSurface(), j10);
        if (EGL14.eglSwapBuffers(this.mEglDisplay, outSurfaceOrThrow.getEglSurface())) {
            return;
        }
        e2.w("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        removeOutputSurfaceInternal(surface, false);
    }

    public void setInputFormat(GLUtils.InputFormat inputFormat) {
        GLUtils.checkInitializedOrThrow(this.mInitialized, true);
        GLUtils.checkGlThreadOrThrow(this.mGlThread);
        if (this.mCurrentInputformat != inputFormat) {
            this.mCurrentInputformat = inputFormat;
            useAndConfigureProgramWithTexture(this.f3176a);
        }
    }

    public Bitmap snapshot(Size size, float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(size.getWidth() * size.getHeight() * 4);
        f(byteBufferAllocateDirect, size, fArr);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), Bitmap.Config.ARGB_8888);
        byteBufferAllocateDirect.rewind();
        ImageProcessingUtil.copyByteBufferToBitmap(bitmapCreateBitmap, byteBufferAllocateDirect, size.getWidth() * 4);
        return bitmapCreateBitmap;
    }

    public void unregisterOutputSurface(Surface surface) {
        GLUtils.checkInitializedOrThrow(this.mInitialized, true);
        GLUtils.checkGlThreadOrThrow(this.mGlThread);
        removeOutputSurfaceInternal(surface, true);
    }

    public void useAndConfigureProgramWithTexture(int i10) {
        GLUtils.e eVar = this.mProgramHandles.get(this.mCurrentInputformat);
        if (eVar == null) {
            throw new IllegalStateException("Unable to configure program for input format: " + this.mCurrentInputformat);
        }
        if (this.mCurrentProgram != eVar) {
            this.mCurrentProgram = eVar;
            eVar.use();
            Objects.toString(this.mCurrentInputformat);
            Objects.toString(this.mCurrentProgram);
        }
        a(i10);
    }

    public androidx.camera.core.processing.util.d init(androidx.camera.core.p0 p0Var, Map<GLUtils.InputFormat, e0> map) throws Throwable {
        GLUtils.checkInitializedOrThrow(this.mInitialized, false);
        d.a aVarBuilder = androidx.camera.core.processing.util.d.builder();
        try {
            if (p0Var.is10BitHdr()) {
                androidx.core.util.e eVarD = d(p0Var);
                String str = (String) androidx.core.util.i.checkNotNull((String) eVarD.first);
                String str2 = (String) androidx.core.util.i.checkNotNull((String) eVarD.second);
                if (!str.contains("GL_EXT_YUV_target")) {
                    e2.w("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    p0Var = androidx.camera.core.p0.SDR;
                }
                this.mSurfaceAttrib = GLUtils.chooseSurfaceAttrib(str2, p0Var);
                aVarBuilder.setGlExtensions(str);
                aVarBuilder.setEglExtensions(str2);
            }
            b(p0Var, aVarBuilder);
            c();
            makeCurrent(this.mTempSurface);
            aVarBuilder.setGlVersion(GLUtils.getGlVersionNumber());
            this.mProgramHandles = GLUtils.createPrograms(p0Var, map);
            int iCreateTexture = GLUtils.createTexture();
            this.f3176a = iCreateTexture;
            useAndConfigureProgramWithTexture(iCreateTexture);
            this.mGlThread = Thread.currentThread();
            this.mInitialized.set(true);
            return aVarBuilder.build();
        } catch (IllegalArgumentException e10) {
            e = e10;
            e();
            throw e;
        } catch (IllegalStateException e11) {
            e = e11;
            e();
            throw e;
        }
    }
}
