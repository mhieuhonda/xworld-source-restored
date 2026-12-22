package net.mikaelzero.mojito;

import android.net.Uri;
import jd.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.mikaelzero.mojito.interfaces.IMojitoConfig;
import net.mikaelzero.mojito.interfaces.ImageViewLoadFactory;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final C0485a Companion = new C0485a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f33548d = b.INSTANCE.getHolder();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f33549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageViewLoadFactory f33550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IMojitoConfig f33551c;

    /* JADX INFO: renamed from: net.mikaelzero.mojito.a$a, reason: collision with other inner class name */
    public static final class C0485a {
        public /* synthetic */ C0485a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a getInstance() {
            return a.f33548d;
        }

        public final void prefetch(@NotNull Uri... uris) {
            Intrinsics.checkNotNullParameter(uris, "uris");
            d dVarImageLoader = Mojito.Companion.imageLoader();
            int length = uris.length;
            int i10 = 0;
            while (i10 < length) {
                Uri uri = uris[i10];
                i10++;
                if (dVarImageLoader != null) {
                    dVarImageLoader.prefetch(uri);
                }
            }
        }

        public C0485a() {
        }

        public final void prefetch(@NotNull String... uris) {
            Intrinsics.checkNotNullParameter(uris, "uris");
            d dVarImageLoader = Mojito.Companion.imageLoader();
            int length = uris.length;
            int i10 = 0;
            while (i10 < length) {
                String str = uris[i10];
                i10++;
                if (dVarImageLoader != null) {
                    dVarImageLoader.prefetch(Uri.parse(str));
                }
            }
        }
    }

    public static final class b {

        @NotNull
        public static final b INSTANCE = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f33552a = new a();

        @NotNull
        public final a getHolder() {
            return f33552a;
        }
    }

    public static final void prefetch(@NotNull Uri... uriArr) {
        Companion.prefetch(uriArr);
    }

    public final ImageViewLoadFactory getImageViewLoadFactory() {
        return this.f33550b;
    }

    public final d getMImageLoader() {
        return this.f33549a;
    }

    public final IMojitoConfig getMojitoConfig() {
        return this.f33551c;
    }

    public final void setImageViewLoadFactory(ImageViewLoadFactory imageViewLoadFactory) {
        this.f33550b = imageViewLoadFactory;
    }

    public final void setMImageLoader(d dVar) {
        this.f33549a = dVar;
    }

    public final void setMojitoConfig(IMojitoConfig iMojitoConfig) {
        this.f33551c = iMojitoConfig;
    }

    public static final void prefetch(@NotNull String... strArr) {
        Companion.prefetch(strArr);
    }
}
