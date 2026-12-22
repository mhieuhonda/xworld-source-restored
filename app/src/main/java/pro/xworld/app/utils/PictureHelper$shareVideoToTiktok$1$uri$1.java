package pro.xworld.app.utils;

import android.app.Activity;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/net/Uri;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@pb.d(c = "pro.xworld.app.utils.PictureHelper$shareVideoToTiktok$1$uri$1", f = "PictureHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
public final class PictureHelper$shareVideoToTiktok$1$uri$1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Uri>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ String $localPath;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PictureHelper$shareVideoToTiktok$1$uri$1(String str, Activity activity, kotlin.coroutines.e<? super PictureHelper$shareVideoToTiktok$1$uri$1> eVar) {
        super(2, eVar);
        this.$localPath = str;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
        return new PictureHelper$shareVideoToTiktok$1$uri$1(this.$localPath, this.$activity, eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.l.throwOnFailure(obj);
        try {
            return e0.INSTANCE.generateUri(new File(this.$localPath), this.$activity);
        } catch (Exception e10) {
            Log.e("PictureHelper", "generate Uri error: " + e10);
            return null;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Uri> eVar) {
        return ((PictureHelper$shareVideoToTiktok$1$uri$1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
