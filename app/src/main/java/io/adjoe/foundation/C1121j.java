package io.adjoe.foundation;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import io.adjoe.internal.imageloader.DefaultImageLoader;
import java.net.URL;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1121j extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DefaultImageLoader f27030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Integer f27032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Integer f27033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f27034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f27035f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1121j(DefaultImageLoader defaultImageLoader, String str, Integer num, Integer num2, Function1 function1, Function1 function12) {
        super(0);
        this.f27030a = defaultImageLoader;
        this.f27031b = str;
        this.f27032c = num;
        this.f27033d = num2;
        this.f27034e = function1;
        this.f27035f = function12;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            String cacheKey = this.f27030a.getCacheKey(this.f27031b, this.f27032c, this.f27033d);
            Bitmap bitmapDecodeStream = (Bitmap) DefaultImageLoader.memoryCache.get(cacheKey);
            if (bitmapDecodeStream == null) {
                String str = this.f27031b;
                Integer num = this.f27032c;
                Integer num2 = this.f27033d;
                bitmapDecodeStream = BitmapFactory.decodeStream(new URL(str).openStream());
                if (num == null || num2 == null) {
                    DefaultImageLoader.memoryCache.put(cacheKey, bitmapDecodeStream);
                } else {
                    Intrinsics.checkNotNull(bitmapDecodeStream);
                    bitmapDecodeStream = Bitmap.createScaledBitmap(bitmapDecodeStream, num.intValue(), num2.intValue(), true);
                    Intrinsics.checkNotNullExpressionValue(bitmapDecodeStream, "createScaledBitmap(this, width, height, filter)");
                    DefaultImageLoader.memoryCache.put(cacheKey, bitmapDecodeStream);
                }
            }
            this.f27030a.exec.cpu(new C1119i(this.f27035f, bitmapDecodeStream));
        } catch (Exception e10) {
            this.f27034e.invoke(e10);
        }
        return Unit.INSTANCE;
    }
}
