package androidx.core.util;

import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f12538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f12539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f12540c;

    public a(@NonNull File file) {
        this.f12538a = file;
        this.f12539b = new File(file.getPath() + ".new");
        this.f12540c = new File(file.getPath() + ".bak");
    }

    public static void a(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
    }

    public static boolean b(FileOutputStream fileOutputStream) {
        try {
            fileOutputStream.getFD().sync();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public void delete() {
        this.f12538a.delete();
        this.f12539b.delete();
        this.f12540c.delete();
    }

    public void failWrite(FileOutputStream fileOutputStream) {
        if (fileOutputStream == null) {
            return;
        }
        if (!b(fileOutputStream)) {
            Log.e("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e10) {
            Log.e("AtomicFile", "Failed to close file output stream", e10);
        }
        if (this.f12539b.delete()) {
            return;
        }
        Log.e("AtomicFile", "Failed to delete new file " + this.f12539b);
    }

    public void finishWrite(FileOutputStream fileOutputStream) {
        if (fileOutputStream == null) {
            return;
        }
        if (!b(fileOutputStream)) {
            Log.e("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e10) {
            Log.e("AtomicFile", "Failed to close file output stream", e10);
        }
        a(this.f12539b, this.f12538a);
    }

    @NonNull
    public File getBaseFile() {
        return this.f12538a;
    }

    @NonNull
    public FileInputStream openRead() throws FileNotFoundException {
        if (this.f12540c.exists()) {
            a(this.f12540c, this.f12538a);
        }
        if (this.f12539b.exists() && this.f12538a.exists() && !this.f12539b.delete()) {
            Log.e("AtomicFile", "Failed to delete outdated new file " + this.f12539b);
        }
        return new FileInputStream(this.f12538a);
    }

    @NonNull
    public byte[] readFully() throws IOException {
        FileInputStream fileInputStreamOpenRead = openRead();
        try {
            byte[] bArr = new byte[fileInputStreamOpenRead.available()];
            int i10 = 0;
            while (true) {
                int i11 = fileInputStreamOpenRead.read(bArr, i10, bArr.length - i10);
                if (i11 <= 0) {
                    return bArr;
                }
                i10 += i11;
                int iAvailable = fileInputStreamOpenRead.available();
                if (iAvailable > bArr.length - i10) {
                    byte[] bArr2 = new byte[iAvailable + i10];
                    System.arraycopy(bArr, 0, bArr2, 0, i10);
                    bArr = bArr2;
                }
            }
        } finally {
            fileInputStreamOpenRead.close();
        }
    }

    @NonNull
    public FileOutputStream startWrite() throws IOException {
        if (this.f12540c.exists()) {
            a(this.f12540c, this.f12538a);
        }
        try {
            return new FileOutputStream(this.f12539b);
        } catch (FileNotFoundException unused) {
            if (!this.f12539b.getParentFile().mkdirs()) {
                throw new IOException("Failed to create directory for " + this.f12539b);
            }
            try {
                return new FileOutputStream(this.f12539b);
            } catch (FileNotFoundException e10) {
                throw new IOException("Failed to create new file " + this.f12539b, e10);
            }
        }
    }
}
