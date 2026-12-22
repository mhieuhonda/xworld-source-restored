package g6;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    @NotNull
    public static final C0377a Companion = new C0377a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map f25099e = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f25100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f25101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lock f25102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FileChannel f25103d;

    /* JADX INFO: renamed from: g6.a$a, reason: collision with other inner class name */
    public static final class C0377a {
        public /* synthetic */ C0377a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Lock a(String str) {
            Lock lock;
            synchronized (a.f25099e) {
                try {
                    Map map = a.f25099e;
                    Object reentrantLock = map.get(str);
                    if (reentrantLock == null) {
                        reentrantLock = new ReentrantLock();
                        map.put(str, reentrantLock);
                    }
                    lock = (Lock) reentrantLock;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return lock;
        }

        public C0377a() {
        }
    }

    public a(@NotNull String name, File file, boolean z10) {
        File file2;
        Intrinsics.checkNotNullParameter(name, "name");
        this.f25100a = z10;
        if (file != null) {
            file2 = new File(file, name + ".lck");
        } else {
            file2 = null;
        }
        this.f25101b = file2;
        this.f25102c = Companion.a(name);
    }

    public static /* synthetic */ void lock$default(a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = aVar.f25100a;
        }
        aVar.lock(z10);
    }

    public final void lock(boolean z10) {
        this.f25102c.lock();
        if (z10) {
            try {
                File file = this.f25101b;
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(this.f25101b).getChannel();
                channel.lock();
                this.f25103d = channel;
            } catch (IOException e10) {
                this.f25103d = null;
                Log.w("SupportSQLiteLock", "Unable to grab file lock.", e10);
            }
        }
    }

    public final void unlock() {
        try {
            FileChannel fileChannel = this.f25103d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f25102c.unlock();
    }
}
