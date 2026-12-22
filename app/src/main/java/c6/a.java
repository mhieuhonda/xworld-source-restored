package c6;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map f16460e = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f16461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lock f16462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f16463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FileChannel f16464d;

    public a(@NonNull String str, @NonNull File file, boolean z10) {
        File file2 = new File(file, str + ".lck");
        this.f16461a = file2;
        this.f16462b = a(file2.getAbsolutePath());
        this.f16463c = z10;
    }

    public static Lock a(String str) {
        Lock reentrantLock;
        Map map = f16460e;
        synchronized (map) {
            try {
                reentrantLock = (Lock) map.get(str);
                if (reentrantLock == null) {
                    reentrantLock = new ReentrantLock();
                    map.put(str, reentrantLock);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return reentrantLock;
    }

    public void lock() {
        this.f16462b.lock();
        if (this.f16463c) {
            try {
                FileChannel channel = new FileOutputStream(this.f16461a).getChannel();
                this.f16464d = channel;
                channel.lock();
            } catch (IOException e10) {
                throw new IllegalStateException("Unable to grab copy lock.", e10);
            }
        }
    }

    public void unlock() {
        FileChannel fileChannel = this.f16464d;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException unused) {
            }
        }
        this.f16462b.unlock();
    }
}
