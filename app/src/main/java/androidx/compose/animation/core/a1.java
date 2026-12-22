package androidx.compose.animation.core;

import androidx.compose.animation.core.Transition;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a1 {
    public static boolean a(Transition.b bVar, Object obj, Object obj2) {
        return Intrinsics.areEqual(obj, bVar.getInitialState()) && Intrinsics.areEqual(obj2, bVar.getTargetState());
    }
}
