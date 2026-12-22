package androidx.compose.ui.draganddrop;

import android.content.ClipDescription;
import android.view.DragEvent;
import java.util.Set;
import kotlin.collections.l1;
import kotlin.collections.m1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static final long getPositionInRoot(@NotNull b bVar) {
        return z3.g.Offset(bVar.getDragEvent$ui_release().getX(), bVar.getDragEvent$ui_release().getY());
    }

    @NotNull
    public static final Set<String> mimeTypes(@NotNull b bVar) {
        ClipDescription clipDescription = bVar.getDragEvent$ui_release().getClipDescription();
        if (clipDescription == null) {
            return m1.emptySet();
        }
        Set setCreateSetBuilder = l1.createSetBuilder(clipDescription.getMimeTypeCount());
        int mimeTypeCount = clipDescription.getMimeTypeCount();
        for (int i10 = 0; i10 < mimeTypeCount; i10++) {
            setCreateSetBuilder.add(clipDescription.getMimeType(i10));
        }
        return l1.build(setCreateSetBuilder);
    }

    @NotNull
    public static final DragEvent toAndroidDragEvent(@NotNull b bVar) {
        return bVar.getDragEvent$ui_release();
    }
}
