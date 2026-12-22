package androidx.compose.runtime.tooling;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.e2;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class InspectionTablesKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e2 f8332a = CompositionLocalKt.staticCompositionLocalOf(new Function0<Set<b>>() { // from class: androidx.compose.runtime.tooling.InspectionTablesKt$LocalInspectionTables$1
        @Override // kotlin.jvm.functions.Function0
        public final Set<b> invoke() {
            return null;
        }
    });

    @NotNull
    public static final e2 getLocalInspectionTables() {
        return f8332a;
    }
}
