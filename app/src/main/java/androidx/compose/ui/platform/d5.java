package androidx.compose.ui.platform;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class d5 {
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(e5 e5Var, z3.h hVar, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showMenu");
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        if ((i10 & 4) != 0) {
            function02 = null;
        }
        if ((i10 & 8) != 0) {
            function03 = null;
        }
        if ((i10 & 16) != 0) {
            function04 = null;
        }
        e5Var.showMenu(hVar, function0, function02, function03, function04);
    }
}
