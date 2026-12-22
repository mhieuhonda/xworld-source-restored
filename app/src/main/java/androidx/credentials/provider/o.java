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
public final class o {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f12999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PendingIntent f13000b;

    public static final class a {

        @NotNull
        public static final a INSTANCE = new a();

        public static final o fromAction(@NotNull Action authenticationAction) {
            Intrinsics.checkNotNullParameter(authenticationAction, "authenticationAction");
            Slice slice = authenticationAction.getSlice();
            Intrinsics.checkNotNullExpressionValue(slice, "authenticationAction.slice");
            return o.Companion.fromSlice(slice);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final o fromAction(@NotNull Action authenticationAction) {
            Intrinsics.checkNotNullParameter(authenticationAction, "authenticationAction");
            if (Build.VERSION.SDK_INT >= 34) {
                return a.fromAction(authenticationAction);
            }
            return null;
        }

        @SuppressLint({"WrongConstant"})
        public final o fromSlice(@NotNull Slice slice) {
            Intrinsics.checkNotNullParameter(slice, "slice");
            List items = slice.getItems();
            Intrinsics.checkNotNullExpressionValue(items, "slice.items");
            Iterator it = items.iterator();
            CharSequence text = null;
            PendingIntent action = null;
            while (it.hasNext()) {
                SliceItem sliceItemA = f.a(it.next());
                if (sliceItemA.hasHint("androidx.credentials.provider.authenticationAction.SLICE_HINT_PENDING_INTENT")) {
                    action = sliceItemA.getAction();
                } else if (sliceItemA.hasHint("androidx.credentials.provider.authenticationAction.SLICE_HINT_TITLE")) {
                    text = sliceItemA.getText();
                }
            }
            try {
                Intrinsics.checkNotNull(text);
                Intrinsics.checkNotNull(action);
                return new o(text, action);
            } catch (Exception e10) {
                Log.i("AuthenticationAction", "fromSlice failed with: " + e10.getMessage());
                return null;
            }
        }

        @NotNull
        public final Slice toSlice(@NotNull o authenticationAction) {
            Intrinsics.checkNotNullParameter(authenticationAction, "authenticationAction");
            CharSequence title = authenticationAction.getTitle();
            PendingIntent pendingIntent = authenticationAction.getPendingIntent();
            e.a();
            Slice.Builder builderA = c.a(Uri.EMPTY, n.a("AuthenticationAction", 0));
            builderA.addAction(pendingIntent, d.a(builderA).addHints(Collections.singletonList("androidx.credentials.provider.authenticationAction.SLICE_HINT_PENDING_INTENT")).build(), null).addText(title, null, kotlin.collections.e0.listOf("androidx.credentials.provider.authenticationAction.SLICE_HINT_TITLE"));
            Slice sliceBuild = builderA.build();
            Intrinsics.checkNotNullExpressionValue(sliceBuild, "sliceBuilder.build()");
            return sliceBuild;
        }

        public b() {
        }
    }

    public o(@NotNull CharSequence title, @NotNull PendingIntent pendingIntent) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pendingIntent, "pendingIntent");
        this.f12999a = title;
        this.f13000b = pendingIntent;
        if (title.length() <= 0) {
            throw new IllegalArgumentException("title must not be empty");
        }
    }

    public static final o fromAction(@NotNull Action action) {
        return Companion.fromAction(action);
    }

    @SuppressLint({"WrongConstant"})
    public static final o fromSlice(@NotNull Slice slice) {
        return Companion.fromSlice(slice);
    }

    @NotNull
    public static final Slice toSlice(@NotNull o oVar) {
        return Companion.toSlice(oVar);
    }

    @NotNull
    public final PendingIntent getPendingIntent() {
        return this.f13000b;
    }

    @NotNull
    public final CharSequence getTitle() {
        return this.f12999a;
    }
}
