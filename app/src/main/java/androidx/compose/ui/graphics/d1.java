package androidx.compose.ui.graphics;

import android.graphics.Shader;
import android.os.Build;
import androidx.compose.ui.graphics.f6;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class d1 {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Shader.TileMode.values().length];
            try {
                iArr[Shader.TileMode.CLAMP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Shader.TileMode.MIRROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Shader.TileMode.REPEAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: isSupported-0vamqd0, reason: not valid java name */
    public static final boolean m2415isSupported0vamqd0(int i10) {
        return Build.VERSION.SDK_INT >= 31 || !f6.m2476equalsimpl0(i10, f6.Companion.m2481getDecal3opZhB0());
    }

    @NotNull
    /* JADX INFO: renamed from: toAndroidTileMode-0vamqd0, reason: not valid java name */
    public static final Shader.TileMode m2416toAndroidTileMode0vamqd0(int i10) {
        f6.a aVar = f6.Companion;
        return f6.m2476equalsimpl0(i10, aVar.m2480getClamp3opZhB0()) ? Shader.TileMode.CLAMP : f6.m2476equalsimpl0(i10, aVar.m2483getRepeated3opZhB0()) ? Shader.TileMode.REPEAT : f6.m2476equalsimpl0(i10, aVar.m2482getMirror3opZhB0()) ? Shader.TileMode.MIRROR : f6.m2476equalsimpl0(i10, aVar.m2481getDecal3opZhB0()) ? Build.VERSION.SDK_INT >= 31 ? g6.INSTANCE.getFrameworkTileModeDecal() : Shader.TileMode.CLAMP : Shader.TileMode.CLAMP;
    }

    public static final int toComposeTileMode(@NotNull Shader.TileMode tileMode) {
        int i10 = a.$EnumSwitchMapping$0[tileMode.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? (Build.VERSION.SDK_INT < 31 || tileMode != Shader.TileMode.DECAL) ? f6.Companion.m2480getClamp3opZhB0() : g6.INSTANCE.m2497getComposeTileModeDecal3opZhB0() : f6.Companion.m2483getRepeated3opZhB0() : f6.Companion.m2482getMirror3opZhB0() : f6.Companion.m2480getClamp3opZhB0();
    }
}
