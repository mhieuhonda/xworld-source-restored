package k2;

import androidx.camera.core.ImageCaptureException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface a1 {

    public static abstract class a {
        public static a c(int i10, ImageCaptureException imageCaptureException) {
            return new h(i10, imageCaptureException);
        }

        public abstract ImageCaptureException a();

        public abstract int b();
    }

    public interface b {
        a1 newInstance(b0 b0Var);
    }

    void abortRequests();

    x0 getCapturingRequest();

    c0 getImagePipeline();

    List<x0> getIncompleteRequests();

    boolean hasCapturingRequest();

    void offerRequest(k1 k1Var);

    void pause();

    void resume();

    void setImagePipeline(c0 c0Var);
}
