package androidx.emoji2.text;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.NonNull;
import androidx.emoji2.text.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import m5.l;
import m5.m;

/* JADX INFO: loaded from: classes3.dex */
public class c {
    public static final String EDITOR_INFO_METAVERSION_KEY = "android.support.text.emoji.emojiCompat_metadataVersion";
    public static final String EDITOR_INFO_REPLACE_ALL_KEY = "android.support.text.emoji.emojiCompat_replaceAll";
    public static final int EMOJI_FALLBACK = 2;
    public static final int EMOJI_SUPPORTED = 1;
    public static final int EMOJI_UNSUPPORTED = 0;
    public static final int LOAD_STATE_DEFAULT = 3;
    public static final int LOAD_STATE_FAILED = 2;
    public static final int LOAD_STATE_LOADING = 0;
    public static final int LOAD_STATE_SUCCEEDED = 1;
    public static final int LOAD_STRATEGY_DEFAULT = 0;
    public static final int LOAD_STRATEGY_MANUAL = 1;
    public static final int REPLACE_STRATEGY_ALL = 1;
    public static final int REPLACE_STRATEGY_DEFAULT = 0;
    public static final int REPLACE_STRATEGY_NON_EXISTENT = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Object f13690o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Object f13691p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile c f13692q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static volatile boolean f13693r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f13695b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f13698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f13699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f13700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f13701h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f13702i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f13703j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f13704k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f13705l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f13706m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final e f13707n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReadWriteLock f13694a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f13696c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f13697d = new Handler(Looper.getMainLooper());

    public static final class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile androidx.emoji2.text.d f13708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile androidx.emoji2.text.f f13709c;

        /* JADX INFO: renamed from: androidx.emoji2.text.c$a$a, reason: collision with other inner class name */
        public class C0202a extends i {
            public C0202a() {
            }

            @Override // androidx.emoji2.text.c.i
            public void onFailed(Throwable th2) {
                a.this.f13711a.e(th2);
            }

            @Override // androidx.emoji2.text.c.i
            public void onLoaded(@NonNull androidx.emoji2.text.f fVar) {
                a.this.i(fVar);
            }
        }

        public a(c cVar) {
            super(cVar);
        }

        @Override // androidx.emoji2.text.c.b
        public String a() {
            String strSourceSha = this.f13709c.getMetadataList().sourceSha();
            return strSourceSha == null ? "" : strSourceSha;
        }

        @Override // androidx.emoji2.text.c.b
        public int b(CharSequence charSequence, int i10) {
            return this.f13708b.b(charSequence, i10);
        }

        @Override // androidx.emoji2.text.c.b
        public int c(CharSequence charSequence, int i10) {
            return this.f13708b.e(charSequence, i10);
        }

        @Override // androidx.emoji2.text.c.b
        public boolean d(CharSequence charSequence) {
            return this.f13708b.c(charSequence) == 1;
        }

        @Override // androidx.emoji2.text.c.b
        public boolean e(CharSequence charSequence, int i10) {
            return this.f13708b.d(charSequence, i10) == 1;
        }

        @Override // androidx.emoji2.text.c.b
        public void f() {
            try {
                this.f13711a.f13699f.load(new C0202a());
            } catch (Throwable th2) {
                this.f13711a.e(th2);
            }
        }

        @Override // androidx.emoji2.text.c.b
        public CharSequence g(CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            return this.f13708b.l(charSequence, i10, i11, i12, z10);
        }

        @Override // androidx.emoji2.text.c.b
        public int getEmojiMatch(CharSequence charSequence, int i10) {
            return this.f13708b.d(charSequence, i10);
        }

        @Override // androidx.emoji2.text.c.b
        public void h(EditorInfo editorInfo) {
            editorInfo.extras.putInt(c.EDITOR_INFO_METAVERSION_KEY, this.f13709c.b());
            editorInfo.extras.putBoolean(c.EDITOR_INFO_REPLACE_ALL_KEY, this.f13711a.f13701h);
        }

        public void i(androidx.emoji2.text.f fVar) {
            if (fVar == null) {
                this.f13711a.e(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f13709c = fVar;
            androidx.emoji2.text.f fVar2 = this.f13709c;
            j jVar = this.f13711a.f13700g;
            e eVar = this.f13711a.f13707n;
            c cVar = this.f13711a;
            this.f13708b = new androidx.emoji2.text.d(fVar2, jVar, eVar, cVar.f13702i, cVar.f13703j, m5.f.a());
            this.f13711a.f();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f13711a;

        public b(c cVar) {
            this.f13711a = cVar;
        }

        public abstract String a();

        public abstract int b(CharSequence charSequence, int i10);

        public abstract int c(CharSequence charSequence, int i10);

        public abstract boolean d(CharSequence charSequence);

        public abstract boolean e(CharSequence charSequence, int i10);

        public abstract void f();

        public abstract CharSequence g(CharSequence charSequence, int i10, int i11, int i12, boolean z10);

        public int getEmojiMatch(CharSequence charSequence, int i10) {
            return 0;
        }

        public abstract void h(EditorInfo editorInfo);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0203c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h f13712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public j f13713b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f13714c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f13715d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int[] f13716e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Set f13717f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f13718g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f13719h = -16711936;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f13720i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public e f13721j = new androidx.emoji2.text.b();

        public AbstractC0203c(@NonNull h hVar) {
            androidx.core.util.i.checkNotNull(hVar, "metadataLoader cannot be null.");
            this.f13712a = hVar;
        }

        @NonNull
        public final h getMetadataRepoLoader() {
            return this.f13712a;
        }

        @NonNull
        public AbstractC0203c registerInitCallback(@NonNull f fVar) {
            androidx.core.util.i.checkNotNull(fVar, "initCallback cannot be null");
            if (this.f13717f == null) {
                this.f13717f = new androidx.collection.b();
            }
            this.f13717f.add(fVar);
            return this;
        }

        @NonNull
        public AbstractC0203c setEmojiSpanIndicatorColor(int i10) {
            this.f13719h = i10;
            return this;
        }

        @NonNull
        public AbstractC0203c setEmojiSpanIndicatorEnabled(boolean z10) {
            this.f13718g = z10;
            return this;
        }

        @NonNull
        public AbstractC0203c setGlyphChecker(@NonNull e eVar) {
            androidx.core.util.i.checkNotNull(eVar, "GlyphChecker cannot be null");
            this.f13721j = eVar;
            return this;
        }

        @NonNull
        public AbstractC0203c setMetadataLoadStrategy(int i10) {
            this.f13720i = i10;
            return this;
        }

        @NonNull
        public AbstractC0203c setReplaceAll(boolean z10) {
            this.f13714c = z10;
            return this;
        }

        @NonNull
        public AbstractC0203c setSpanFactory(@NonNull j jVar) {
            this.f13713b = jVar;
            return this;
        }

        @NonNull
        public AbstractC0203c setUseEmojiAsDefaultStyle(boolean z10) {
            return setUseEmojiAsDefaultStyle(z10, null);
        }

        @NonNull
        public AbstractC0203c unregisterInitCallback(@NonNull f fVar) {
            androidx.core.util.i.checkNotNull(fVar, "initCallback cannot be null");
            Set set = this.f13717f;
            if (set != null) {
                set.remove(fVar);
            }
            return this;
        }

        @NonNull
        public AbstractC0203c setUseEmojiAsDefaultStyle(boolean z10, List<Integer> list) {
            this.f13715d = z10;
            if (!z10 || list == null) {
                this.f13716e = null;
                return this;
            }
            this.f13716e = new int[list.size()];
            Iterator<Integer> it = list.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                this.f13716e[i10] = it.next().intValue();
                i10++;
            }
            Arrays.sort(this.f13716e);
            return this;
        }
    }

    public static class d implements j {
        @Override // androidx.emoji2.text.c.j
        @NonNull
        public m5.g createSpan(@NonNull l lVar) {
            return new m(lVar);
        }
    }

    public interface e {
        boolean hasGlyph(@NonNull CharSequence charSequence, int i10, int i11, int i12);
    }

    public static abstract class f {
        public void onFailed(Throwable th2) {
        }

        public void onInitialized() {
        }
    }

    public static class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f13722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Throwable f13723b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f13724c;

        public g(f fVar, int i10) {
            this(Arrays.asList((f) androidx.core.util.i.checkNotNull(fVar, "initCallback cannot be null")), i10, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f13722a.size();
            int i10 = 0;
            if (this.f13724c != 1) {
                while (i10 < size) {
                    ((f) this.f13722a.get(i10)).onFailed(this.f13723b);
                    i10++;
                }
            } else {
                while (i10 < size) {
                    ((f) this.f13722a.get(i10)).onInitialized();
                    i10++;
                }
            }
        }

        public g(Collection collection, int i10) {
            this(collection, i10, null);
        }

        public g(Collection collection, int i10, Throwable th2) {
            androidx.core.util.i.checkNotNull(collection, "initCallbacks cannot be null");
            this.f13722a = new ArrayList(collection);
            this.f13724c = i10;
            this.f13723b = th2;
        }
    }

    public interface h {
        void load(@NonNull i iVar);
    }

    public static abstract class i {
        public abstract void onFailed(Throwable th2);

        public abstract void onLoaded(@NonNull androidx.emoji2.text.f fVar);
    }

    public interface j {
        @NonNull
        m5.g createSpan(@NonNull l lVar);
    }

    public c(AbstractC0203c abstractC0203c) {
        this.f13701h = abstractC0203c.f13714c;
        this.f13702i = abstractC0203c.f13715d;
        this.f13703j = abstractC0203c.f13716e;
        this.f13704k = abstractC0203c.f13718g;
        this.f13705l = abstractC0203c.f13719h;
        this.f13699f = abstractC0203c.f13712a;
        this.f13706m = abstractC0203c.f13720i;
        this.f13707n = abstractC0203c.f13721j;
        androidx.collection.b bVar = new androidx.collection.b();
        this.f13695b = bVar;
        j jVar = abstractC0203c.f13713b;
        this.f13700g = jVar == null ? new d() : jVar;
        Set set = abstractC0203c.f13717f;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(abstractC0203c.f13717f);
        }
        this.f13698e = new a(this);
        d();
    }

    @NonNull
    public static c get() {
        c cVar;
        synchronized (f13690o) {
            cVar = f13692q;
            androidx.core.util.i.checkState(cVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return cVar;
    }

    public static boolean handleDeleteSurroundingText(@NonNull InputConnection inputConnection, @NonNull Editable editable, int i10, int i11, boolean z10) {
        return androidx.emoji2.text.d.f(inputConnection, editable, i10, i11, z10);
    }

    public static boolean handleOnKeyDown(@NonNull Editable editable, int i10, @NonNull KeyEvent keyEvent) {
        return androidx.emoji2.text.d.g(editable, i10, keyEvent);
    }

    public static c init(@NonNull Context context) {
        return init(context, null);
    }

    public static boolean isConfigured() {
        return f13692q != null;
    }

    @NonNull
    public static c reset(@NonNull AbstractC0203c abstractC0203c) {
        c cVar;
        synchronized (f13690o) {
            cVar = new c(abstractC0203c);
            f13692q = cVar;
        }
        return cVar;
    }

    public static void skipDefaultConfigurationLookup(boolean z10) {
        synchronized (f13691p) {
            f13693r = z10;
        }
    }

    public final boolean c() {
        return getLoadState() == 1;
    }

    public final void d() {
        this.f13694a.writeLock().lock();
        try {
            if (this.f13706m == 0) {
                this.f13696c = 0;
            }
            this.f13694a.writeLock().unlock();
            if (getLoadState() == 0) {
                this.f13698e.f();
            }
        } catch (Throwable th2) {
            this.f13694a.writeLock().unlock();
            throw th2;
        }
    }

    public void e(Throwable th2) {
        ArrayList arrayList = new ArrayList();
        this.f13694a.writeLock().lock();
        try {
            this.f13696c = 2;
            arrayList.addAll(this.f13695b);
            this.f13695b.clear();
            this.f13694a.writeLock().unlock();
            this.f13697d.post(new g(arrayList, this.f13696c, th2));
        } catch (Throwable th3) {
            this.f13694a.writeLock().unlock();
            throw th3;
        }
    }

    public void f() {
        ArrayList arrayList = new ArrayList();
        this.f13694a.writeLock().lock();
        try {
            this.f13696c = 1;
            arrayList.addAll(this.f13695b);
            this.f13695b.clear();
            this.f13694a.writeLock().unlock();
            this.f13697d.post(new g(arrayList, this.f13696c));
        } catch (Throwable th2) {
            this.f13694a.writeLock().unlock();
            throw th2;
        }
    }

    @NonNull
    public String getAssetSignature() {
        androidx.core.util.i.checkState(c(), "Not initialized yet");
        return this.f13698e.a();
    }

    public int getEmojiEnd(@NonNull CharSequence charSequence, int i10) {
        return this.f13698e.b(charSequence, i10);
    }

    public int getEmojiMatch(@NonNull CharSequence charSequence, int i10) {
        androidx.core.util.i.checkState(c(), "Not initialized yet");
        androidx.core.util.i.checkNotNull(charSequence, "sequence cannot be null");
        return this.f13698e.getEmojiMatch(charSequence, i10);
    }

    public int getEmojiSpanIndicatorColor() {
        return this.f13705l;
    }

    public int getEmojiStart(@NonNull CharSequence charSequence, int i10) {
        return this.f13698e.c(charSequence, i10);
    }

    public int getLoadState() {
        this.f13694a.readLock().lock();
        try {
            return this.f13696c;
        } finally {
            this.f13694a.readLock().unlock();
        }
    }

    @Deprecated
    public boolean hasEmojiGlyph(@NonNull CharSequence charSequence) {
        androidx.core.util.i.checkState(c(), "Not initialized yet");
        androidx.core.util.i.checkNotNull(charSequence, "sequence cannot be null");
        return this.f13698e.d(charSequence);
    }

    public boolean isEmojiSpanIndicatorEnabled() {
        return this.f13704k;
    }

    public void load() {
        androidx.core.util.i.checkState(this.f13706m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (c()) {
            return;
        }
        this.f13694a.writeLock().lock();
        try {
            if (this.f13696c == 0) {
                return;
            }
            this.f13696c = 0;
            this.f13694a.writeLock().unlock();
            this.f13698e.f();
        } finally {
            this.f13694a.writeLock().unlock();
        }
    }

    public CharSequence process(CharSequence charSequence) {
        return process(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public void registerInitCallback(@NonNull f fVar) {
        androidx.core.util.i.checkNotNull(fVar, "initCallback cannot be null");
        this.f13694a.writeLock().lock();
        try {
            if (this.f13696c == 1 || this.f13696c == 2) {
                this.f13697d.post(new g(fVar, this.f13696c));
            } else {
                this.f13695b.add(fVar);
            }
            this.f13694a.writeLock().unlock();
        } catch (Throwable th2) {
            this.f13694a.writeLock().unlock();
            throw th2;
        }
    }

    public void unregisterInitCallback(@NonNull f fVar) {
        androidx.core.util.i.checkNotNull(fVar, "initCallback cannot be null");
        this.f13694a.writeLock().lock();
        try {
            this.f13695b.remove(fVar);
        } finally {
            this.f13694a.writeLock().unlock();
        }
    }

    public void updateEditorInfo(@NonNull EditorInfo editorInfo) {
        if (!c() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f13698e.h(editorInfo);
    }

    public static c init(@NonNull Context context, a.C0201a c0201a) {
        c cVar;
        if (f13693r) {
            return f13692q;
        }
        if (c0201a == null) {
            c0201a = new a.C0201a(null);
        }
        AbstractC0203c abstractC0203cCreate = c0201a.create(context);
        synchronized (f13691p) {
            try {
                if (!f13693r) {
                    if (abstractC0203cCreate != null) {
                        init(abstractC0203cCreate);
                    }
                    f13693r = true;
                }
                cVar = f13692q;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cVar;
    }

    public CharSequence process(CharSequence charSequence, int i10, int i11) {
        return process(charSequence, i10, i11, Integer.MAX_VALUE);
    }

    @Deprecated
    public boolean hasEmojiGlyph(@NonNull CharSequence charSequence, int i10) {
        androidx.core.util.i.checkState(c(), "Not initialized yet");
        androidx.core.util.i.checkNotNull(charSequence, "sequence cannot be null");
        return this.f13698e.e(charSequence, i10);
    }

    public CharSequence process(CharSequence charSequence, int i10, int i11, int i12) {
        return process(charSequence, i10, i11, i12, 0);
    }

    public CharSequence process(CharSequence charSequence, int i10, int i11, int i12, int i13) {
        boolean z10;
        androidx.core.util.i.checkState(c(), "Not initialized yet");
        androidx.core.util.i.checkArgumentNonnegative(i10, "start cannot be negative");
        androidx.core.util.i.checkArgumentNonnegative(i11, "end cannot be negative");
        androidx.core.util.i.checkArgumentNonnegative(i12, "maxEmojiCount cannot be negative");
        androidx.core.util.i.checkArgument(i10 <= i11, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        androidx.core.util.i.checkArgument(i10 <= charSequence.length(), "start should be < than charSequence length");
        androidx.core.util.i.checkArgument(i11 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        if (i13 != 1) {
            z10 = i13 != 2 ? this.f13701h : false;
        } else {
            z10 = true;
        }
        return this.f13698e.g(charSequence, i10, i11, i12, z10);
    }

    public static c reset(c cVar) {
        c cVar2;
        synchronized (f13690o) {
            f13692q = cVar;
            cVar2 = f13692q;
        }
        return cVar2;
    }

    @NonNull
    public static c init(@NonNull AbstractC0203c abstractC0203c) {
        c cVar;
        c cVar2 = f13692q;
        if (cVar2 != null) {
            return cVar2;
        }
        synchronized (f13690o) {
            try {
                cVar = f13692q;
                if (cVar == null) {
                    cVar = new c(abstractC0203c);
                    f13692q = cVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cVar;
    }
}
