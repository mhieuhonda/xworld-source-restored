package n1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.provider.MediaStore;
import java.util.List;
import kotlin.collections.f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n1.a;
import n1.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class d extends n1.a {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33327a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SuppressLint({"NewApi", "ClassVerificationFailure"})
        public final int getMaxItems$activity_release() {
            if (f.Companion.isSystemPickerAvailable$activity_release()) {
                return MediaStore.getPickImagesMaxLimit();
            }
            return Integer.MAX_VALUE;
        }

        public a() {
        }
    }

    public d() {
        this(0, 1, null);
    }

    @Override // n1.a
    public final a.C0479a getSynchronousResult(@NotNull Context context, @NotNull androidx.activity.result.f input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return null;
    }

    public /* synthetic */ d(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? Companion.getMaxItems$activity_release() : i10);
    }

    @Override // n1.a
    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    @NotNull
    public Intent createIntent(@NotNull Context context, @NotNull androidx.activity.result.f input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        f.a aVar = f.Companion;
        if (aVar.isSystemPickerAvailable$activity_release()) {
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType(aVar.getVisualMimeType$activity_release(input.getMediaType()));
            int iMin = Math.min(this.f33327a, input.getMaxItems());
            if (iMin <= 1 || iMin > MediaStore.getPickImagesMaxLimit()) {
                throw new IllegalArgumentException("Max items must be greater than 1 and lesser than or equal to MediaStore.getPickImagesMaxLimit()");
            }
            intent.putExtra("android.provider.extra.PICK_IMAGES_MAX", iMin);
            intent.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", input.getDefaultTab().getValue());
            intent.putExtra("android.provider.extra.PICK_IMAGES_IN_ORDER", input.isOrderedSelection());
            if (input.isCustomAccentColorApplied()) {
                intent.putExtra("android.provider.extra.PICK_IMAGES_ACCENT_COLOR", input.getAccentColor());
            }
            return intent;
        }
        if (!aVar.isSystemFallbackPickerAvailable$activity_release(context)) {
            Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent2.setType(aVar.getVisualMimeType$activity_release(input.getMediaType()));
            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            if (intent2.getType() == null) {
                intent2.setType("*/*");
                intent2.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
            }
            return intent2;
        }
        ResolveInfo systemFallbackPicker$activity_release = aVar.getSystemFallbackPicker$activity_release(context);
        if (systemFallbackPicker$activity_release == null) {
            throw new IllegalStateException("Required value was null.");
        }
        ActivityInfo activityInfo = systemFallbackPicker$activity_release.activityInfo;
        Intent intent3 = new Intent(f.ACTION_SYSTEM_FALLBACK_PICK_IMAGES);
        intent3.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
        intent3.setType(aVar.getVisualMimeType$activity_release(input.getMediaType()));
        int iMin2 = Math.min(this.f33327a, input.getMaxItems());
        if (iMin2 <= 1) {
            throw new IllegalArgumentException("Max items must be greater than 1");
        }
        intent3.putExtra(f.EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX, iMin2);
        intent3.putExtra(f.EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_LAUNCH_TAB, input.getDefaultTab().getValue());
        intent3.putExtra(f.EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_IN_ORDER, input.isOrderedSelection());
        if (input.isCustomAccentColorApplied()) {
            intent3.putExtra(f.EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_ACCENT_COLOR, input.getAccentColor());
        }
        return intent3;
    }

    @Override // n1.a
    @NotNull
    public final List<Uri> parseResult(int i10, Intent intent) {
        List<Uri> clipDataUris$activity_release;
        if (i10 != -1) {
            intent = null;
        }
        return (intent == null || (clipDataUris$activity_release = b.Companion.getClipDataUris$activity_release(intent)) == null) ? f0.emptyList() : clipDataUris$activity_release;
    }

    public d(int i10) {
        this.f33327a = i10;
        if (i10 <= 1) {
            throw new IllegalArgumentException("Max items must be higher than 1");
        }
    }
}
