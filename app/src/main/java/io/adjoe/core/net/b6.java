package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeInitialisationListener;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class b6 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f25880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlaytimeException f25881b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(ArrayList arrayList, PlaytimeException playtimeException) {
        super(0);
        this.f25880a = arrayList;
        this.f25881b = playtimeException;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ArrayList arrayList = this.f25880a;
        PlaytimeException playtimeException = this.f25881b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PlaytimeInitialisationListener) it.next()).onInitialisationError(playtimeException);
        }
        return Unit.INSTANCE;
    }
}
