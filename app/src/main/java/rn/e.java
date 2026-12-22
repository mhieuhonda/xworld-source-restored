package rn;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.util.Util;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rn.d;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e implements Target, d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f45298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f45299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f45300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Request f45301d;

    public e(int i10, int i11, String str) {
        this.f45298a = i10;
        this.f45299b = i11;
        this.f45300c = str;
    }

    @Override // com.bumptech.glide.request.target.Target
    public Request getRequest() {
        return this.f45301d;
    }

    @Override // com.bumptech.glide.request.target.Target
    public void getSize(@NotNull SizeReadyCallback cb2) {
        Intrinsics.checkNotNullParameter(cb2, "cb");
        if (Util.isValidDimensions(this.f45298a, this.f45299b)) {
            cb2.onSizeReady(this.f45298a, this.f45299b);
            return;
        }
        throw new IllegalArgumentException(("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.f45298a + " and height: " + this.f45299b + ", either provide dimensions in the constructor or call override()").toString());
    }

    public abstract /* synthetic */ void onDownloadFinish();

    public abstract /* synthetic */ void onDownloadStart();

    @Override // com.bumptech.glide.request.target.Target
    public void onLoadCleared(Drawable drawable) {
        d.forget(this.f45300c);
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onLoadFailed(Drawable drawable) {
        d.forget(this.f45300c);
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onLoadStarted(Drawable drawable) {
        d.expect(this.f45300c, this);
    }

    public abstract /* synthetic */ void onProgress(int i10);

    @Override // com.bumptech.glide.request.target.Target
    public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
        onResourceReady((File) obj, (Transition<? super File>) transition);
    }

    @Override // com.bumptech.glide.request.target.Target
    public void removeCallback(@NotNull SizeReadyCallback cb2) {
        Intrinsics.checkNotNullParameter(cb2, "cb");
    }

    @Override // com.bumptech.glide.request.target.Target
    public void setRequest(Request request) {
        this.f45301d = request;
    }

    public void onResourceReady(@NotNull File resource, Transition<? super File> transition) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        d.forget(this.f45300c);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(@NotNull String url) {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE, url);
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onStop() {
    }
}
