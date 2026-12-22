package io.adjoe.internal.imageloader;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0016\u0010\r\u001a\u0012\u0012\b\u0012\u00060\u000bj\u0002`\f\u0012\u0004\u0012\u00020\t0\u0007H&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lio/adjoe/internal/imageloader/AdjoeImageLoader;", "", "", "imageURL", "", "imageWidth", "imageHeight", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "", "onSuccess", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onError", "loadImage", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface AdjoeImageLoader {
    void loadImage(@NotNull String imageURL, Integer imageWidth, Integer imageHeight, @NotNull Function1<? super Bitmap, Unit> onSuccess, @NotNull Function1<? super Exception, Unit> onError);
}
