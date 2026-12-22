package androidx.room;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;

/* JADX INFO: loaded from: classes3.dex */
public class m implements f6.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f15076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f6.f f15078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f15079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15080g;

    public m(Context context, String str, File file, int i10, f6.f fVar) {
        this.f15074a = context;
        this.f15075b = str;
        this.f15076c = file;
        this.f15077d = i10;
        this.f15078e = fVar;
    }

    public final void a(File file) throws Throwable {
        ReadableByteChannel channel;
        if (this.f15075b != null) {
            channel = Channels.newChannel(this.f15074a.getAssets().open(this.f15075b));
        } else {
            if (this.f15076c == null) {
                throw new IllegalStateException("copyFromAssetPath and copyFromFile == null!");
            }
            channel = new FileInputStream(this.f15076c).getChannel();
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f15074a.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        c6.d.copy(channel, new FileOutputStream(fileCreateTempFile).getChannel());
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        if (fileCreateTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + fileCreateTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    public void b(a aVar) {
        this.f15079f = aVar;
    }

    @Override // f6.f, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f15078e.close();
        this.f15080g = false;
    }

    public final void d() {
        String databaseName = getDatabaseName();
        File databasePath = this.f15074a.getDatabasePath(databaseName);
        a aVar = this.f15079f;
        c6.a aVar2 = new c6.a(databaseName, this.f15074a.getFilesDir(), aVar == null || aVar.multiInstanceInvalidation);
        try {
            aVar2.lock();
            if (!databasePath.exists()) {
                try {
                    a(databasePath);
                    aVar2.unlock();
                    return;
                } catch (IOException e10) {
                    throw new RuntimeException("Unable to copy database file.", e10);
                }
            }
            if (this.f15079f == null) {
                aVar2.unlock();
                return;
            }
            try {
                int version = c6.c.readVersion(databasePath);
                int i10 = this.f15077d;
                if (version == i10) {
                    aVar2.unlock();
                    return;
                }
                if (this.f15079f.isMigrationRequired(version, i10)) {
                    aVar2.unlock();
                    return;
                }
                if (this.f15074a.deleteDatabase(databaseName)) {
                    try {
                        a(databasePath);
                    } catch (IOException e11) {
                        Log.w("ROOM", "Unable to copy database file.", e11);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                aVar2.unlock();
                return;
            } catch (IOException e12) {
                Log.w("ROOM", "Unable to read database version.", e12);
                aVar2.unlock();
                return;
            }
        } catch (Throwable th2) {
            aVar2.unlock();
            throw th2;
        }
        aVar2.unlock();
        throw th2;
    }

    @Override // f6.f
    public String getDatabaseName() {
        return this.f15078e.getDatabaseName();
    }

    @Override // f6.f
    public synchronized f6.e getReadableDatabase() {
        try {
            if (!this.f15080g) {
                d();
                this.f15080g = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f15078e.getReadableDatabase();
    }

    @Override // f6.f
    public synchronized f6.e getWritableDatabase() {
        try {
            if (!this.f15080g) {
                d();
                this.f15080g = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f15078e.getWritableDatabase();
    }

    @Override // f6.f
    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.f15078e.setWriteAheadLoggingEnabled(z10);
    }
}
