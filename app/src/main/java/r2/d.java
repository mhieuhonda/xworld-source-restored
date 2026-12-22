package r2;

import androidx.camera.core.impl.g3;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.z1;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IncorrectJpegMetadataQuirk f43587a;

    public d(g3 g3Var) {
        this.f43587a = (IncorrectJpegMetadataQuirk) g3Var.get(IncorrectJpegMetadataQuirk.class);
    }

    public byte[] jpegImageToJpegByteArray(z1 z1Var) {
        IncorrectJpegMetadataQuirk incorrectJpegMetadataQuirk = this.f43587a;
        if (incorrectJpegMetadataQuirk != null) {
            return incorrectJpegMetadataQuirk.jpegImageToJpegByteArray(z1Var);
        }
        ByteBuffer buffer = z1Var.getPlanes()[0].getBuffer();
        byte[] bArr = new byte[buffer.capacity()];
        buffer.rewind();
        buffer.get(bArr);
        return bArr;
    }

    public boolean needCorrectJpegMetadata() {
        return this.f43587a != null;
    }
}
