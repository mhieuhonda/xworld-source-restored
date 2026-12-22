package net.mikaelzero.mojito.interfaces;

import android.net.Uri;
import android.view.View;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.share.internal.ShareConstants;
import jd.a;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lnet/mikaelzero/mojito/interfaces/ImageViewLoadFactory;", "", "Landroid/view/View;", ViewHierarchyConstants.VIEW_KEY, "Landroid/net/Uri;", ShareConstants.MEDIA_URI, "", "loadSillContent", "(Landroid/view/View;Landroid/net/Uri;)V", "", "drawableResId", "loadContentFail", "(Landroid/view/View;I)V", "Ljd/a;", "newContentLoader", "()Ljd/a;", "mojito_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface ImageViewLoadFactory {
    void loadContentFail(@NotNull View view, int drawableResId);

    void loadSillContent(@NotNull View view, @NotNull Uri uri);

    @NotNull
    a newContentLoader();
}
