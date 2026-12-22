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

/* JADX INFO: loaded from: classes8.dex */
public final class f implements Target {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f45302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f45303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Request f45304c;

    public f(int i10, int i11) {
        this.f45302a = i10;
        this.f45303b = i11;
    }

    @Override // com.bumptech.glide.request.target.Target
    public Request getRequest() {
        return this.f45304c;
    }

    @Override // com.bumptech.glide.request.target.Target
    public void getSize(@NotNull SizeReadyCallback cb2) {
        Intrinsics.checkNotNullParameter(cb2, "cb");
        if (Util.isValidDimensions(this.f45302a, this.f45303b)) {
            cb2.onSizeReady(this.f45302a, this.f45303b);
            return;
        }
        throw new IllegalArgumentException(("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.f45302a + " and height: " + this.f45303b + ", either provide dimensions in the constructor or call override()").toString());
    }

    public void onResourceReady(@NotNull File resource, Transition<? super File> transition) {
        Intrinsics.checkNotNullParameter(resource, "resource");
    }

    @Override // com.bumptech.glide.request.target.Target
    public void removeCallback(@NotNull SizeReadyCallback cb2) {
        Intrinsics.checkNotNullParameter(cb2, "cb");
    }

    @Override // com.bumptech.glide.request.target.Target
    public void setRequest(Request request) {
        this.f45304c = request;
    }

    public f() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // com.bumptech.glide.request.target.Target
    public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
        onResourceReady((File) obj, (Transition<? super File>) transition);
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

    @Override // com.bumptech.glide.request.target.Target
    public void onLoadCleared(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onLoadFailed(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onLoadStarted(Drawable drawable) {
    }
}
