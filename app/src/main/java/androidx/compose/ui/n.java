package androidx.compose.ui;

import androidx.compose.ui.m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class n {
    public static boolean a(m.b bVar, Function1 function1) {
        return ((Boolean) function1.invoke(bVar)).booleanValue();
    }

    public static boolean b(m.b bVar, Function1 function1) {
        return ((Boolean) function1.invoke(bVar)).booleanValue();
    }

    public static Object c(m.b bVar, Object obj, Function2 function2) {
        return function2.invoke(obj, bVar);
    }

    public static Object d(m.b bVar, Object obj, Function2 function2) {
        return function2.invoke(bVar, obj);
    }
}
