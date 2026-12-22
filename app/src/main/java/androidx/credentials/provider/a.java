package androidx.credentials.provider;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.slice.Slice;
import android.app.slice.SliceItem;
import android.net.Uri;
import android.os.Build;
import android.service.credentials.Action;
import android.util.Log;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f12984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PendingIntent f12985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f12986c;

    /* JADX INFO: renamed from: androidx.credentials.provider.a$a, reason: collision with other inner class name */
    public static final class C0191a {

        @NotNull
        public static final C0191a INSTANCE = new C0191a();

        public static final a fromAction(@NotNull Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            Slice slice = action.getSlice();
            Intrinsics.checkNotNullExpressionValue(slice, "action.slice");
            return a.Companion.fromSlice(slice);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a fromAction(@NotNull Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            if (Build.VERSION.SDK_INT >= 34) {
                return C0191a.fromAction(action);
            }
            return null;
        }

        @SuppressLint({"WrongConstant"})
        public final a fromSlice(@NotNull Slice slice) {
            Intrinsics.checkNotNullParameter(slice, "slice");
            List items = slice.getItems();
            Intrinsics.checkNotNullExpressionValue(items, "slice.items");
            Iterator it = items.iterator();
            CharSequence text = "";
            PendingIntent action = null;
            CharSequence text2 = null;
            while (it.hasNext()) {
                SliceItem sliceItemA = f.a(it.next());
                if (sliceItemA.hasHint("androidx.credentials.provider.action.HINT_ACTION_TITLE")) {
                    text = sliceItemA.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "it.text");
                } else if (sliceItemA.hasHint("androidx.credentials.provider.action.HINT_ACTION_SUBTEXT")) {
                    text2 = sliceItemA.getText();
                } else if (sliceItemA.hasHint("androidx.credentials.provider.action.SLICE_HINT_PENDING_INTENT")) {
                    action = sliceItemA.getAction();
                }
            }
            try {
                Intrinsics.checkNotNull(action);
                return new a(text, action, text2);
            } catch (Exception e10) {
                Log.i("Action", "fromSlice failed with: " + e10.getMessage());
                return null;
            }
        }

        @NotNull
        public final Slice toSlice(@NotNull a action) {
            Intrinsics.checkNotNullParameter(action, "action");
            CharSequence title = action.getTitle();
            CharSequence subtitle = action.getSubtitle();
            PendingIntent pendingIntent = action.getPendingIntent();
            e.a();
            Slice.Builder builderAddText = c.a(Uri.EMPTY, n.a("Action", 0)).addText(title, null, kotlin.collections.e0.listOf("androidx.credentials.provider.action.HINT_ACTION_TITLE")).addText(subtitle, null, kotlin.collections.e0.listOf("androidx.credentials.provider.action.HINT_ACTION_SUBTEXT"));
            builderAddText.addAction(pendingIntent, d.a(builderAddText).addHints(Collections.singletonList("androidx.credentials.provider.action.SLICE_HINT_PENDING_INTENT")).build(), null);
            Slice sliceBuild = builderAddText.build();
            Intrinsics.checkNotNullExpressionValue(sliceBuild, "sliceBuilder.build()");
            return sliceBuild;
        }

        public b() {
        }
    }

    public a(@NotNull CharSequence title, @NotNull PendingIntent pendingIntent, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pendingIntent, "pendingIntent");
        this.f12984a = title;
        this.f12985b = pendingIntent;
        this.f12986c = charSequence;
        if (title.length() <= 0) {
            throw new IllegalArgumentException("title must not be empty");
        }
    }

    public static final a fromAction(@NotNull Action action) {
        return Companion.fromAction(action);
    }

    @SuppressLint({"WrongConstant"})
    public static final a fromSlice(@NotNull Slice slice) {
        return Companion.fromSlice(slice);
    }

    @NotNull
    public static final Slice toSlice(@NotNull a aVar) {
        return Companion.toSlice(aVar);
    }

    @NotNull
    public final PendingIntent getPendingIntent() {
        return this.f12985b;
    }

    public final CharSequence getSubtitle() {
        return this.f12986c;
    }

    @NotNull
    public final CharSequence getTitle() {
        return this.f12984a;
    }

    public /* synthetic */ a(CharSequence charSequence, PendingIntent pendingIntent, CharSequence charSequence2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, pendingIntent, (i10 & 4) != 0 ? null : charSequence2);
    }
}
