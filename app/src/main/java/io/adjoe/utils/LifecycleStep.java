package io.adjoe.utils;

import com.facebook.internal.NativeProtocol;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o5.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\f\u001a\u00020\u00062 \u0010\u000b\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00060\tj\n\u0012\u0006\u0012\u0004\u0018\u00018\u0000`\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/adjoe/utils/LifecycleStep;", a.GPS_DIRECTION_TRUE, "", "<init>", "()V", "data", "", "onDataReady", "(Ljava/lang/Object;)V", "Lkotlin/Function1;", "Lio/adjoe/utils/Action;", NativeProtocol.WEB_DIALOG_ACTION, "wait", "(Lkotlin/jvm/functions/Function1;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLifecycleStep.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleStep.kt\nio/adjoe/utils/LifecycleStep\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,188:1\n1855#2,2:189\n*S KotlinDebug\n*F\n+ 1 LifecycleStep.kt\nio/adjoe/utils/LifecycleStep\n*L\n26#1:189,2\n*E\n"})
public final class LifecycleStep<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f28013a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f28014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f28015c;

    public final void onDataReady(T data) {
        this.f28014b = data;
        this.f28015c = true;
        Iterator it = this.f28013a.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(data);
        }
        this.f28013a.clear();
    }

    public final void wait(@NotNull Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (this.f28015c) {
            action.invoke((Object) this.f28014b);
        } else {
            this.f28013a.add(action);
        }
    }
}
