package androidx.compose.material3;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.WeakHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WeakHashMap f7332a = new WeakHashMap();

    public static /* synthetic */ void InternalAtomicReference$annotations() {
    }

    public static final NumberFormat a(int i10, int i11, boolean z10) {
        String str = i10 + he.e.EXTENSION_SEPARATOR + i11 + he.e.EXTENSION_SEPARATOR + z10 + he.e.EXTENSION_SEPARATOR + Locale.getDefault().toLanguageTag();
        WeakHashMap weakHashMap = f7332a;
        Object obj = weakHashMap.get(str);
        Object obj2 = obj;
        if (obj == null) {
            NumberFormat integerInstance = NumberFormat.getIntegerInstance();
            integerInstance.setGroupingUsed(z10);
            integerInstance.setMinimumIntegerDigits(i10);
            integerInstance.setMaximumIntegerDigits(i11);
            weakHashMap.put(str, integerInstance);
            obj2 = integerInstance;
        }
        return (NumberFormat) obj2;
    }

    @NotNull
    public static final String toLocalString(int i10, int i11, int i12, boolean z10) {
        return a(i11, i12, z10).format(Integer.valueOf(i10));
    }

    public static /* synthetic */ String toLocalString$default(int i10, int i11, int i12, boolean z10, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 1;
        }
        if ((i13 & 2) != 0) {
            i12 = 40;
        }
        if ((i13 & 4) != 0) {
            z10 = false;
        }
        return toLocalString(i10, i11, i12, z10);
    }
}
