package androidx.compose.ui.text.platform;

import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CoroutineDispatcher f10641a = Dispatchers.getMain();

    @NotNull
    public static final CoroutineDispatcher getFontCacheManagementDispatcher() {
        return f10641a;
    }
}
