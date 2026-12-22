package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeInitialisationListener;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class c6 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f25948a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(ArrayList arrayList) {
        super(0);
        this.f25948a = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Iterator it = this.f25948a.iterator();
        while (it.hasNext()) {
            ((PlaytimeInitialisationListener) it.next()).onInitialisationFinished();
        }
        return Unit.INSTANCE;
    }
}
