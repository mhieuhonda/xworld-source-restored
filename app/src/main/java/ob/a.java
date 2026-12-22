package ob;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: ob.a$a, reason: collision with other inner class name */
    public static final class C0495a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function0 f34135a;

        public C0495a(Function0 function0) {
            this.f34135a = function0;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.f34135a.invoke();
        }
    }

    @NotNull
    public static final Thread thread(boolean z10, boolean z11, ClassLoader classLoader, String str, int i10, @NotNull Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C0495a c0495a = new C0495a(block);
        if (z11) {
            c0495a.setDaemon(true);
        }
        if (i10 > 0) {
            c0495a.setPriority(i10);
        }
        if (str != null) {
            c0495a.setName(str);
        }
        if (classLoader != null) {
            c0495a.setContextClassLoader(classLoader);
        }
        if (z10) {
            c0495a.start();
        }
        return c0495a;
    }

    public static /* synthetic */ Thread thread$default(boolean z10, boolean z11, ClassLoader classLoader, String str, int i10, Function0 function0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            classLoader = null;
        }
        if ((i11 & 8) != 0) {
            str = null;
        }
        if ((i11 & 16) != 0) {
            i10 = -1;
        }
        int i12 = i10;
        String str2 = str;
        return thread(z10, z11, classLoader, str2, i12, function0);
    }
}
