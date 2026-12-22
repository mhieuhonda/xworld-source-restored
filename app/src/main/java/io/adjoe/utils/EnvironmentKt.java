package io.adjoe.utils;

import com.tapjoy.TapjoyConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import pro.xworld.app.notify.NoticMsg;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a%\u0010\u0004\u001a\u00020\u00012\u0010\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u00010\u0000j\u0002`\u0002H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"Lkotlin/Function0;", "", "Lio/adjoe/utils/Task;", NoticMsg.NOTIC_DIRECTION_TASK, "onDebug", "(Lkotlin/jvm/functions/Function0;)V", "", TapjoyConstants.TJC_DEBUG, "Z", "getDebug", "()Z", "utils_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class EnvironmentKt {
    public static final boolean getDebug() {
        return false;
    }

    public static final void onDebug(Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (getDebug()) {
            task.invoke();
        }
    }
}
