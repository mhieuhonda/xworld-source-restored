package io.adjoe.utils;

import Sudchar.Suddo;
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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\f\u001a\u00020\u00062\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\tj\b\u0012\u0004\u0012\u00028\u0000`\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/adjoe/utils/NNLifecycleStep;", a.GPS_DIRECTION_TRUE, "", "<init>", "()V", "data", "", "onDataReady", "(Ljava/lang/Object;)V", "Lkotlin/Function1;", "Lio/adjoe/utils/Action;", NativeProtocol.WEB_DIALOG_ACTION, "wait", "(Lkotlin/jvm/functions/Function1;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLifecycleStep.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleStep.kt\nio/adjoe/utils/NNLifecycleStep\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,188:1\n1855#2,2:189\n*S KotlinDebug\n*F\n+ 1 LifecycleStep.kt\nio/adjoe/utils/NNLifecycleStep\n*L\n51#1:189,2\n*E\n"})
public final class NNLifecycleStep<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f28021a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f28022b;

    public final void onDataReady(T data) {
        this.f28022b = data;
        Iterator it = this.f28021a.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(data);
        }
        this.f28021a.clear();
    }

    public final void wait(@NotNull Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Suddo suddo = (Object) this.f28022b;
        if (suddo != null) {
            action.invoke(suddo);
        } else {
            this.f28021a.add(action);
        }
    }
}
