package u5;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.a0;
import androidx.lifecycle.t1;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: u5.a$a, reason: collision with other inner class name */
    public interface InterfaceC0686a {
        @NonNull
        v5.b onCreateLoader(int i10, Bundle bundle);

        void onLoadFinished(@NonNull v5.b bVar, Object obj);

        void onLoaderReset(@NonNull v5.b bVar);
    }

    public static void enableDebugLogging(boolean z10) {
        b.f46654c = z10;
    }

    @NonNull
    public static <T extends a0 & t1> a getInstance(@NonNull T t10) {
        return new b(t10, t10.getViewModelStore());
    }

    public abstract void destroyLoader(int i10);

    @Deprecated
    public abstract void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract <D> v5.b getLoader(int i10);

    public boolean hasRunningLoaders() {
        return false;
    }

    @NonNull
    public abstract <D> v5.b initLoader(int i10, Bundle bundle, @NonNull InterfaceC0686a interfaceC0686a);

    public abstract void markForRedelivery();

    @NonNull
    public abstract <D> v5.b restartLoader(int i10, Bundle bundle, @NonNull InterfaceC0686a interfaceC0686a);
}
