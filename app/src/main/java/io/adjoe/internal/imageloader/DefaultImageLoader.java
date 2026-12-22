package io.adjoe.internal.imageloader;

import android.graphics.Bitmap;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.foundation.C1115g;
import io.adjoe.foundation.C1117h;
import io.adjoe.foundation.C1121j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJW\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0016\u0010\u0013\u001a\u0012\u0012\b\u0012\u00060\u0011j\u0002`\u0012\u0012\u0004\u0012\u00020\u000f0\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016¨\u0006\u0019"}, d2 = {"Lio/adjoe/internal/imageloader/DefaultImageLoader;", "Lio/adjoe/internal/imageloader/AdjoeImageLoader;", "Lio/adjoe/executor/JoExecutorScope;", "exec", "<init>", "(Lio/adjoe/executor/JoExecutorScope;)V", "", "imageURL", "", "imageWidth", "imageHeight", "getCacheKey", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String;", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "", "onSuccess", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onError", "loadImage", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lio/adjoe/executor/JoExecutorScope;", "Companion", "io/adjoe/foundation/h", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DefaultImageLoader implements AdjoeImageLoader {
    private static final int CACHE_SIZE = 10485760;

    @NotNull
    public static final C1117h Companion = new C1117h();

    @NotNull
    private static final C1115g memoryCache = new C1115g();

    @NotNull
    private final JoExecutorScope exec;

    public DefaultImageLoader(@NotNull JoExecutorScope exec) {
        Intrinsics.checkNotNullParameter(exec, "exec");
        this.exec = exec;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getCacheKey(String imageURL, Integer imageWidth, Integer imageHeight) {
        if (imageWidth == null || imageHeight == null) {
            return imageURL;
        }
        return imageURL + '-' + imageWidth + '-' + imageHeight;
    }

    @Override // io.adjoe.internal.imageloader.AdjoeImageLoader
    public void loadImage(@NotNull String imageURL, Integer imageWidth, Integer imageHeight, @NotNull Function1<? super Bitmap, Unit> onSuccess, @NotNull Function1<? super Exception, Unit> onError) {
        Intrinsics.checkNotNullParameter(imageURL, "imageURL");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.exec.io(new C1121j(this, imageURL, imageWidth, imageHeight, onError, onSuccess));
    }
}
