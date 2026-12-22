package d0;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.BufferedOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes.dex */
public final class e implements d {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final FileChannel f23813Suddo;
    public final BufferedOutputStream Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final ParcelFileDescriptor f23814Sudif;
    public final FileOutputStream Sudint;

    public e(Context context, Uri uri, int i10) throws FileNotFoundException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "rw");
        if (parcelFileDescriptorOpenFileDescriptor == null) {
            throw new FileNotFoundException("result of " + uri + " is null!");
        }
        this.f23814Sudif = parcelFileDescriptorOpenFileDescriptor;
        FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
        this.Sudint = fileOutputStream;
        this.f23813Suddo = fileOutputStream.getChannel();
        this.Sudfor = new BufferedOutputStream(fileOutputStream, i10);
    }

    public final void Suddo(long j10) {
        try {
            Os.posix_fallocate(this.f23814Sudif.getFileDescriptor(), 0L, j10);
        } catch (Throwable th2) {
            if (!(th2 instanceof ErrnoException)) {
                th2.toString();
                return;
            }
            int i10 = th2.errno;
            if (i10 == OsConstants.ENOSYS || i10 == OsConstants.ENOTSUP) {
                try {
                    Os.ftruncate(this.f23814Sudif.getFileDescriptor(), j10);
                } catch (Throwable th3) {
                    th3.toString();
                }
            }
        }
    }
}
