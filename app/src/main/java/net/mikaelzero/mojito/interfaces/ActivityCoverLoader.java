package net.mikaelzero.mojito.interfaces;

import android.view.View;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H&J\b\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0014"}, d2 = {"Lnet/mikaelzero/mojito/interfaces/ActivityCoverLoader;", "", TJAdUnitConstants.String.ATTACH, "", "context", "Lnet/mikaelzero/mojito/interfaces/IMojitoActivity;", "fingerRelease", "isToMax", "", "isToMin", "move", "moveX", "", "moveY", "pageChange", "totalSize", "", "position", "providerView", "Landroid/view/View;", "mojito_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface ActivityCoverLoader {
    void attach(@NotNull IMojitoActivity context);

    void fingerRelease(boolean isToMax, boolean isToMin);

    void move(float moveX, float moveY);

    void pageChange(int totalSize, int position);

    @NotNull
    View providerView();
}
