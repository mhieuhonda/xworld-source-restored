package net.mikaelzero.mojito.interfaces;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import net.mikaelzero.mojito.MojitoView;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&J \u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H&J2\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0007H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\nH&J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u001c"}, d2 = {"Lnet/mikaelzero/mojito/interfaces/OnMojitoListener;", "", "onClick", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "x", "", "y", "position", "", "onDrag", "Lnet/mikaelzero/mojito/MojitoView;", "moveX", "moveY", "onLongClick", "fragmentActivity", "Landroidx/fragment/app/FragmentActivity;", "onLongImageMove", "ratio", "onMojitoViewFinish", "pagePosition", "onShowFinish", "mojitoView", "showImmediately", "", "onStartAnim", "onViewPageSelected", "mojito_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface OnMojitoListener {
    void onClick(@NotNull View view, float x10, float y10, int position);

    void onDrag(@NotNull MojitoView view, float moveX, float moveY);

    void onLongClick(FragmentActivity fragmentActivity, @NotNull View view, float x10, float y10, int position);

    void onLongImageMove(float ratio);

    void onMojitoViewFinish(int pagePosition);

    void onShowFinish(@NotNull MojitoView mojitoView, boolean showImmediately);

    void onStartAnim(int position);

    void onViewPageSelected(int position);
}
