package io.adjoe.utils.widget.bottomsheet;

import android.net.Uri;
import com.facebook.internal.NativeProtocol;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import r7.e;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001<R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R!\u0010\u0015\u001a\f\u0012\u0004\u0012\u00020\u000f0\u000ej\u0002`\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006R!\u0010\u001b\u001a\f\u0012\u0004\u0012\u00020\u000f0\u000ej\u0002`\u00108\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014R\u0019\u0010!\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010'\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010,\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u00102\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u00105\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b4\u00101R\u0017\u00108\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b6\u0010/\u001a\u0004\b7\u00101R\u001f\u0010;\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b9\u0010\u0012\u001a\u0004\b:\u0010\u0014¨\u0006="}, d2 = {"Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam;", "", "", "a", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "title", "b", "getDescription", "description", "c", "getPrimaryActionTitle", "primaryActionTitle", "Lkotlin/Function0;", "", "Lio/adjoe/utils/Task;", "d", "Lkotlin/jvm/functions/Function0;", "getPrimaryAction", "()Lkotlin/jvm/functions/Function0;", "primaryAction", "e", "getSecondaryActionTitle", "secondaryActionTitle", "f", "getSecondaryAction", "secondaryAction", "Landroid/net/Uri;", "g", "Landroid/net/Uri;", "getImageURI", "()Landroid/net/Uri;", "imageURI", "", "h", "Ljava/lang/Integer;", "getImageResource", "()Ljava/lang/Integer;", "imageResource", "i", "I", "getPrimaryColor", "()I", "primaryColor", "", "j", "Z", "getDismissOnPrimary", "()Z", "dismissOnPrimary", "k", "getDismissOnSecondary", "dismissOnSecondary", "l", "getCancelable", "cancelable", "m", "getOnDismiss", "onDismiss", "Builder", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AdjoeBottomSheetParam {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String title;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final String description;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final String primaryActionTitle;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final Function0 primaryAction;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final String secondaryActionTitle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final Function0 secondaryAction;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final Uri imageURI;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final Integer imageResource;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final int primaryColor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public final boolean dismissOnPrimary;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public final boolean dismissOnSecondary;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public final boolean cancelable;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final Function0 onDismiss;

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J3\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0012\b\u0002\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000e¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0012\b\u0002\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00002\b\b\u0001\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00002\b\b\u0001\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001aJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00002\u0010\u0010 \u001a\f\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000e¢\u0006\u0004\b!\u0010\"J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam$Builder;", "", "<init>", "()V", "", "title", "setTitle", "(Ljava/lang/String;)Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam$Builder;", "description", "setDescription", "", "dismiss", "Lkotlin/Function0;", "", "Lio/adjoe/utils/Task;", NativeProtocol.WEB_DIALOG_ACTION, "setPrimaryAction", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam$Builder;", "setSecondaryAction", "Landroid/net/Uri;", ShareConstants.MEDIA_URI, "setImageUri", "(Landroid/net/Uri;)Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam$Builder;", "", "resId", "setImageResource", "(I)Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam$Builder;", "color", "setPrimaryColor", "cancelable", "setCancelable", "(Z)Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam$Builder;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnDismiss", "(Lkotlin/jvm/functions/Function0;)Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam$Builder;", "Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam;", e.DEFAULT_BUILD_METHOD, "()Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAdjoeBottomSheetParam.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdjoeBottomSheetParam.kt\nio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1#2:94\n*E\n"})
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f28059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f28060b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f28062d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f28064f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Uri f28065g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Integer f28066h;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f28069k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Function0 f28071m;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Function0 f28061c = new Function0<Unit>() { // from class: io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetParam$Builder$primaryAction$1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        };

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Function0 f28063e = new Function0<Unit>() { // from class: io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetParam$Builder$secondaryAction$1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        };

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f28067i = -16777216;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f28068j = true;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f28070l = true;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Builder setPrimaryAction$default(Builder builder, String str, boolean z10, Function0 function0, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = true;
            }
            if ((i10 & 4) != 0) {
                function0 = new Function0<Unit>() { // from class: io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetParam$Builder$setPrimaryAction$1
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                };
            }
            return builder.setPrimaryAction(str, z10, function0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Builder setSecondaryAction$default(Builder builder, String str, boolean z10, Function0 function0, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = true;
            }
            if ((i10 & 4) != 0) {
                function0 = new Function0<Unit>() { // from class: io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetParam$Builder$setSecondaryAction$1
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                };
            }
            return builder.setSecondaryAction(str, z10, function0);
        }

        @NotNull
        public final AdjoeBottomSheetParam build() {
            return new AdjoeBottomSheetParam(this.f28059a, this.f28060b, this.f28062d, this.f28061c, this.f28064f, this.f28063e, this.f28065g, this.f28066h, this.f28067i, this.f28068j, this.f28069k, this.f28070l, this.f28071m, null);
        }

        @NotNull
        public final Builder setCancelable(boolean cancelable) {
            this.f28070l = cancelable;
            return this;
        }

        @NotNull
        public final Builder setDescription(@NotNull String description) {
            Intrinsics.checkNotNullParameter(description, "description");
            this.f28060b = description;
            return this;
        }

        @NotNull
        public final Builder setImageResource(int resId) {
            this.f28066h = Integer.valueOf(resId);
            return this;
        }

        @NotNull
        public final Builder setImageUri(@NotNull Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.f28065g = uri;
            return this;
        }

        @NotNull
        public final Builder setOnDismiss(@NotNull Function0<Unit> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.f28071m = listener;
            return this;
        }

        @NotNull
        public final Builder setPrimaryAction(@NotNull String title, boolean dismiss, @NotNull Function0<Unit> action) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(action, "action");
            this.f28062d = title;
            this.f28068j = dismiss;
            this.f28061c = action;
            return this;
        }

        @NotNull
        public final Builder setPrimaryColor(int color) {
            this.f28067i = color;
            return this;
        }

        @NotNull
        public final Builder setSecondaryAction(@NotNull String title, boolean dismiss, @NotNull Function0<Unit> action) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(action, "action");
            this.f28064f = title;
            this.f28069k = dismiss;
            this.f28063e = action;
            return this;
        }

        @NotNull
        public final Builder setTitle(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.f28059a = title;
            return this;
        }
    }

    public AdjoeBottomSheetParam(String str, String str2, String str3, Function0 function0, String str4, Function0 function02, Uri uri, Integer num, int i10, boolean z10, boolean z11, boolean z12, Function0 function03, DefaultConstructorMarker defaultConstructorMarker) {
        this.title = str;
        this.description = str2;
        this.primaryActionTitle = str3;
        this.primaryAction = function0;
        this.secondaryActionTitle = str4;
        this.secondaryAction = function02;
        this.imageURI = uri;
        this.imageResource = num;
        this.primaryColor = i10;
        this.dismissOnPrimary = z10;
        this.dismissOnSecondary = z11;
        this.cancelable = z12;
        this.onDismiss = function03;
    }

    public final boolean getCancelable() {
        return this.cancelable;
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean getDismissOnPrimary() {
        return this.dismissOnPrimary;
    }

    public final boolean getDismissOnSecondary() {
        return this.dismissOnSecondary;
    }

    public final Integer getImageResource() {
        return this.imageResource;
    }

    public final Uri getImageURI() {
        return this.imageURI;
    }

    public final Function0<Unit> getOnDismiss() {
        return this.onDismiss;
    }

    @NotNull
    public final Function0<Unit> getPrimaryAction() {
        return this.primaryAction;
    }

    public final String getPrimaryActionTitle() {
        return this.primaryActionTitle;
    }

    public final int getPrimaryColor() {
        return this.primaryColor;
    }

    @NotNull
    public final Function0<Unit> getSecondaryAction() {
        return this.secondaryAction;
    }

    public final String getSecondaryActionTitle() {
        return this.secondaryActionTitle;
    }

    public final String getTitle() {
        return this.title;
    }
}
