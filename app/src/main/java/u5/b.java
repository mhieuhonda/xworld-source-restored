package u5;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.collection.m0;
import androidx.lifecycle.a0;
import androidx.lifecycle.k0;
import androidx.lifecycle.l0;
import androidx.lifecycle.m1;
import androidx.lifecycle.q1;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import j$.util.Objects;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import u5.a;
import v5.b;

/* JADX INFO: loaded from: classes3.dex */
public class b extends u5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f46654c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f46655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f46656b;

    public static class a extends k0 implements b.InterfaceC0691b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f46657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Bundle f46658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final v5.b f46659c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public a0 f46660d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public C0687b f46661e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public v5.b f46662f;

        public a(int i10, Bundle bundle, v5.b bVar, v5.b bVar2) {
            this.f46657a = i10;
            this.f46658b = bundle;
            this.f46659c = bVar;
            this.f46662f = bVar2;
            bVar.registerListener(i10, this);
        }

        public v5.b b(boolean z10) {
            if (b.f46654c) {
                toString();
            }
            this.f46659c.cancelLoad();
            this.f46659c.abandon();
            C0687b c0687b = this.f46661e;
            if (c0687b != null) {
                removeObserver(c0687b);
                if (z10) {
                    c0687b.b();
                }
            }
            this.f46659c.unregisterListener(this);
            if ((c0687b == null || c0687b.a()) && !z10) {
                return this.f46659c;
            }
            this.f46659c.reset();
            return this.f46662f;
        }

        public v5.b c() {
            return this.f46659c;
        }

        public boolean d() {
            C0687b c0687b;
            return (!hasActiveObservers() || (c0687b = this.f46661e) == null || c0687b.a()) ? false : true;
        }

        public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f46657a);
            printWriter.print(" mArgs=");
            printWriter.println(this.f46658b);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f46659c);
            this.f46659c.dump(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f46661e != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f46661e);
                this.f46661e.dump(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(c().dataToString(getValue()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(hasActiveObservers());
        }

        public void e() {
            a0 a0Var = this.f46660d;
            C0687b c0687b = this.f46661e;
            if (a0Var == null || c0687b == null) {
                return;
            }
            super.removeObserver(c0687b);
            observe(a0Var, c0687b);
        }

        public v5.b f(a0 a0Var, a.InterfaceC0686a interfaceC0686a) {
            C0687b c0687b = new C0687b(this.f46659c, interfaceC0686a);
            observe(a0Var, c0687b);
            l0 l0Var = this.f46661e;
            if (l0Var != null) {
                removeObserver(l0Var);
            }
            this.f46660d = a0Var;
            this.f46661e = c0687b;
            return this.f46659c;
        }

        @Override // androidx.lifecycle.g0
        public void onActive() {
            if (b.f46654c) {
                toString();
            }
            this.f46659c.startLoading();
        }

        @Override // androidx.lifecycle.g0
        public void onInactive() {
            if (b.f46654c) {
                toString();
            }
            this.f46659c.stopLoading();
        }

        @Override // v5.b.InterfaceC0691b
        public void onLoadComplete(@NonNull v5.b bVar, Object obj) {
            if (b.f46654c) {
                toString();
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                setValue(obj);
                return;
            }
            if (b.f46654c) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            postValue(obj);
        }

        @Override // androidx.lifecycle.g0
        public void removeObserver(@NonNull l0 l0Var) {
            super.removeObserver(l0Var);
            this.f46660d = null;
            this.f46661e = null;
        }

        @Override // androidx.lifecycle.k0, androidx.lifecycle.g0
        public void setValue(Object obj) {
            super.setValue(obj);
            v5.b bVar = this.f46662f;
            if (bVar != null) {
                bVar.reset();
                this.f46662f = null;
            }
        }

        @NonNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("LoaderInfo{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" #");
            sb2.append(this.f46657a);
            sb2.append(" : ");
            Class<?> cls = this.f46659c.getClass();
            sb2.append(cls.getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(cls)));
            sb2.append("}}");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: u5.b$b, reason: collision with other inner class name */
    public static class C0687b implements l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v5.b f46663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a.InterfaceC0686a f46664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f46665c = false;

        public C0687b(v5.b bVar, a.InterfaceC0686a interfaceC0686a) {
            this.f46663a = bVar;
            this.f46664b = interfaceC0686a;
        }

        public boolean a() {
            return this.f46665c;
        }

        public void b() {
            if (this.f46665c) {
                if (b.f46654c) {
                    Objects.toString(this.f46663a);
                }
                this.f46664b.onLoaderReset(this.f46663a);
            }
        }

        public void dump(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f46665c);
        }

        @Override // androidx.lifecycle.l0
        public void onChanged(Object obj) {
            if (b.f46654c) {
                Objects.toString(this.f46663a);
                this.f46663a.dataToString(obj);
            }
            this.f46665c = true;
            this.f46664b.onLoadFinished(this.f46663a, obj);
        }

        @NonNull
        public String toString() {
            return this.f46664b.toString();
        }
    }

    public static class c extends m1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final q1.c f46666c = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public m0 f46667a = new m0();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f46668b = false;

        public static class a implements q1.c {
            @Override // androidx.lifecycle.q1.c
            @NotNull
            public /* bridge */ /* synthetic */ m1 create(@NotNull Class cls, @NotNull s5.a aVar) {
                return r1.b(this, cls, aVar);
            }

            @Override // androidx.lifecycle.q1.c
            @NotNull
            public /* bridge */ /* synthetic */ m1 create(@NotNull d dVar, @NotNull s5.a aVar) {
                return r1.c(this, dVar, aVar);
            }

            @Override // androidx.lifecycle.q1.c
            @NonNull
            public <T extends m1> T create(@NonNull Class<T> cls) {
                return new c();
            }
        }

        public static c b(s1 s1Var) {
            return (c) new q1(s1Var, f46666c).get(c.class);
        }

        public void a() {
            this.f46668b = false;
        }

        public a c(int i10) {
            return (a) this.f46667a.get(i10);
        }

        public boolean d() {
            int size = this.f46667a.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((a) this.f46667a.valueAt(i10)).d()) {
                    return true;
                }
            }
            return false;
        }

        public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f46667a.size() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i10 = 0; i10 < this.f46667a.size(); i10++) {
                    a aVar = (a) this.f46667a.valueAt(i10);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f46667a.keyAt(i10));
                    printWriter.print(": ");
                    printWriter.println(aVar.toString());
                    aVar.dump(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        public boolean e() {
            return this.f46668b;
        }

        public void f() {
            int size = this.f46667a.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((a) this.f46667a.valueAt(i10)).e();
            }
        }

        public void g(int i10, a aVar) {
            this.f46667a.put(i10, aVar);
        }

        public void h(int i10) {
            this.f46667a.remove(i10);
        }

        public void i() {
            this.f46668b = true;
        }

        @Override // androidx.lifecycle.m1
        public void onCleared() {
            super.onCleared();
            int size = this.f46667a.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((a) this.f46667a.valueAt(i10)).b(true);
            }
            this.f46667a.clear();
        }
    }

    public b(a0 a0Var, s1 s1Var) {
        this.f46655a = a0Var;
        this.f46656b = c.b(s1Var);
    }

    public final v5.b a(int i10, Bundle bundle, a.InterfaceC0686a interfaceC0686a, v5.b bVar) {
        try {
            this.f46656b.i();
            v5.b bVarOnCreateLoader = interfaceC0686a.onCreateLoader(i10, bundle);
            if (bVarOnCreateLoader == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (bVarOnCreateLoader.getClass().isMemberClass() && !Modifier.isStatic(bVarOnCreateLoader.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + bVarOnCreateLoader);
            }
            a aVar = new a(i10, bundle, bVarOnCreateLoader, bVar);
            if (f46654c) {
                aVar.toString();
            }
            this.f46656b.g(i10, aVar);
            this.f46656b.a();
            return aVar.f(this.f46655a, interfaceC0686a);
        } catch (Throwable th2) {
            this.f46656b.a();
            throw th2;
        }
    }

    @Override // u5.a
    public void destroyLoader(int i10) {
        if (this.f46656b.e()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("destroyLoader must be called on the main thread");
        }
        if (f46654c) {
            toString();
        }
        a aVarC = this.f46656b.c(i10);
        if (aVarC != null) {
            aVarC.b(true);
            this.f46656b.h(i10);
        }
    }

    @Override // u5.a
    @Deprecated
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f46656b.dump(str, fileDescriptor, printWriter, strArr);
    }

    @Override // u5.a
    public <D> v5.b getLoader(int i10) {
        if (this.f46656b.e()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        a aVarC = this.f46656b.c(i10);
        if (aVarC != null) {
            return aVarC.c();
        }
        return null;
    }

    @Override // u5.a
    public boolean hasRunningLoaders() {
        return this.f46656b.d();
    }

    @Override // u5.a
    @NonNull
    public <D> v5.b initLoader(int i10, Bundle bundle, @NonNull a.InterfaceC0686a interfaceC0686a) {
        if (this.f46656b.e()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a aVarC = this.f46656b.c(i10);
        if (f46654c) {
            toString();
            Objects.toString(bundle);
        }
        if (aVarC == null) {
            return a(i10, bundle, interfaceC0686a, null);
        }
        if (f46654c) {
            aVarC.toString();
        }
        return aVarC.f(this.f46655a, interfaceC0686a);
    }

    @Override // u5.a
    public void markForRedelivery() {
        this.f46656b.f();
    }

    @Override // u5.a
    @NonNull
    public <D> v5.b restartLoader(int i10, Bundle bundle, @NonNull a.InterfaceC0686a interfaceC0686a) {
        if (this.f46656b.e()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("restartLoader must be called on the main thread");
        }
        if (f46654c) {
            toString();
            Objects.toString(bundle);
        }
        a aVarC = this.f46656b.c(i10);
        return a(i10, bundle, interfaceC0686a, aVarC != null ? aVarC.b(false) : null);
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Class<?> cls = this.f46655a.getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append("}}");
        return sb2.toString();
    }
}
