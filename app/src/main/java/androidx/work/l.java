package androidx.work;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.lifecycle.g0;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes3.dex */
public interface l {

    @SuppressLint({"SyntheticAccessor"})
    public static final b.C0240b IN_PROGRESS;

    @SuppressLint({"SyntheticAccessor"})
    public static final b.c SUCCESS;

    public static abstract class b {

        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Throwable f15950a;

            public a(@NonNull Throwable th2) {
                this.f15950a = th2;
            }

            @NonNull
            public Throwable getThrowable() {
                return this.f15950a;
            }

            @NonNull
            public String toString() {
                return String.format("FAILURE (%s)", this.f15950a.getMessage());
            }
        }

        /* JADX INFO: renamed from: androidx.work.l$b$b, reason: collision with other inner class name */
        public static final class C0240b extends b {
            @NonNull
            public String toString() {
                return "IN_PROGRESS";
            }

            public C0240b() {
            }
        }

        public static final class c extends b {
            @NonNull
            public String toString() {
                return "SUCCESS";
            }

            public c() {
            }
        }
    }

    static {
        SUCCESS = new b.c();
        IN_PROGRESS = new b.C0240b();
    }

    @NonNull
    ListenableFuture<b.c> getResult();

    @NonNull
    g0 getState();
}
