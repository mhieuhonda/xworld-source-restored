package androidx.credentials.provider;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.slice.Slice;
import android.app.slice.SliceItem;
import android.app.slice.SliceSpec;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.service.credentials.CredentialEntry;
import android.util.Log;
import androidx.credentials.R$drawable;
import androidx.credentials.R$string;
import androidx.credentials.l1;
import androidx.credentials.provider.y;
import com.tapjoy.TJAdUnitConstants;
import j$.time.Instant;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 extends e0 {

    @NotNull
    public static final c Companion = new c(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CharSequence f13017f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f13018g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CharSequence f13019h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PendingIntent f13020i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Instant f13021j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Icon f13022k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f13023l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f13024m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f13025n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f13026o;

    public static final class a {

        @NotNull
        public static final a INSTANCE = new a();

        @SuppressLint({"WrongConstant"})
        public static final q0 fromSlice(@NotNull Slice slice) {
            Intrinsics.checkNotNullParameter(slice, "slice");
            List<SliceItem> items = slice.getItems();
            Intrinsics.checkNotNullExpressionValue(items, "slice.items");
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            CharSequence text = null;
            CharSequence text2 = null;
            CharSequence text3 = null;
            CharSequence text4 = null;
            PendingIntent action = null;
            Instant instantOfEpochMilli = null;
            Icon icon = null;
            CharSequence text5 = null;
            CharSequence text6 = null;
            for (SliceItem sliceItem : items) {
                if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_TYPE_DISPLAY_NAME")) {
                    text4 = sliceItem.getText();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_USER_NAME")) {
                    text2 = sliceItem.getText();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_CREDENTIAL_TYPE_DISPLAY_NAME")) {
                    text3 = sliceItem.getText();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_PROFILE_ICON")) {
                    icon = sliceItem.getIcon();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_PENDING_INTENT")) {
                    action = sliceItem.getAction();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_OPTION_ID")) {
                    text = sliceItem.getText();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_LAST_USED_TIME_MILLIS")) {
                    instantOfEpochMilli = Instant.ofEpochMilli(sliceItem.getLong());
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_ALLOWED")) {
                    if (Intrinsics.areEqual(sliceItem.getText(), "true")) {
                        z10 = true;
                    }
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_SELECT_FROM_OPTION")) {
                    z12 = true;
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_AFFILIATED_DOMAIN")) {
                    text6 = sliceItem.getText();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_DEDUPLICATION_ID")) {
                    text5 = sliceItem.getText();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_IS_DEFAULT_ICON_PREFERRED")) {
                    if (Intrinsics.areEqual(sliceItem.getText(), "true")) {
                        z11 = true;
                    }
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_DEFAULT_ICON_RES_ID")) {
                    z13 = true;
                }
            }
            try {
                Intrinsics.checkNotNull(text2);
                Intrinsics.checkNotNull(text4);
                Intrinsics.checkNotNull(action);
                Intrinsics.checkNotNull(icon);
                y.a aVar = y.Companion;
                Bundle bundle = new Bundle();
                Intrinsics.checkNotNull(text);
                return new q0(text2, text3, text4, action, instantOfEpochMilli, icon, z10, aVar.createFrom$credentials_release(bundle, text.toString()), z11, text5, text6, z12, true, z13);
            } catch (Exception e10) {
                Log.i("PasswordCredentialEntry", "fromSlice failed with: " + e10.getMessage());
                return null;
            }
        }

        public static final boolean isDefaultIcon(@NotNull q0 entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            return entry.f13024m ? entry.f13025n : entry.getIcon().getType() == 2 && entry.getIcon().getResId() == R$drawable.ic_password;
        }

        @NotNull
        public static final Slice toSlice(@NotNull q0 entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            String type = entry.getType();
            CharSequence username = entry.getUsername();
            CharSequence displayName = entry.getDisplayName();
            PendingIntent pendingIntent = entry.getPendingIntent();
            CharSequence typeDisplayName = entry.getTypeDisplayName();
            Instant lastUsedTime = entry.getLastUsedTime();
            Icon icon = entry.getIcon();
            boolean zIsAutoSelectAllowed = entry.isAutoSelectAllowed();
            u beginGetCredentialOption = entry.getBeginGetCredentialOption();
            CharSequence affiliatedDomain = entry.getAffiliatedDomain();
            CharSequence entryGroupId = entry.getEntryGroupId();
            boolean zIsDefaultIconPreferredAsSingleProvider = entry.isDefaultIconPreferredAsSingleProvider();
            String str = TJAdUnitConstants.String.FALSE;
            CharSequence charSequence = zIsAutoSelectAllowed ? "true" : TJAdUnitConstants.String.FALSE;
            if (zIsDefaultIconPreferredAsSingleProvider) {
                str = "true";
            }
            Slice.Builder builderAddText = new Slice.Builder(Uri.EMPTY, new SliceSpec(type, 1)).addText(typeDisplayName, null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_TYPE_DISPLAY_NAME")).addText(username, null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_USER_NAME")).addText(displayName, null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_CREDENTIAL_TYPE_DISPLAY_NAME")).addText(charSequence, null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_ALLOWED")).addText(beginGetCredentialOption.getId(), null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_OPTION_ID")).addIcon(icon, null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_PROFILE_ICON")).addText(entryGroupId, null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_DEDUPLICATION_ID")).addText(affiliatedDomain, null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_AFFILIATED_DOMAIN")).addText(str, null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_IS_DEFAULT_ICON_PREFERRED"));
            try {
                if (entry.hasDefaultIcon()) {
                    builderAddText.addInt(1, null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_DEFAULT_ICON_RES_ID"));
                }
            } catch (IllegalStateException unused) {
            }
            if (entry.isAutoSelectAllowedFromOption()) {
                builderAddText.addInt(1, null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_SELECT_FROM_OPTION"));
            }
            if (lastUsedTime != null) {
                builderAddText.addLong(lastUsedTime.toEpochMilli(), null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_LAST_USED_TIME_MILLIS"));
            }
            builderAddText.addAction(pendingIntent, new Slice.Builder(builderAddText).addHints(Collections.singletonList("androidx.credentials.provider.credentialEntry.SLICE_HINT_PENDING_INTENT")).build(), null);
            Slice sliceBuild = builderAddText.build();
            Intrinsics.checkNotNullExpressionValue(sliceBuild, "sliceBuilder.build()");
            return sliceBuild;
        }
    }

    public static final class b {

        @NotNull
        public static final b INSTANCE = new b();

        public static final q0 fromCredentialEntry(@NotNull CredentialEntry credentialEntry) {
            Intrinsics.checkNotNullParameter(credentialEntry, "credentialEntry");
            Slice slice = credentialEntry.getSlice();
            Intrinsics.checkNotNullExpressionValue(slice, "credentialEntry.slice");
            return q0.Companion.fromSlice(slice);
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final q0 fromCredentialEntry(@NotNull CredentialEntry credentialEntry) {
            Intrinsics.checkNotNullParameter(credentialEntry, "credentialEntry");
            if (Build.VERSION.SDK_INT >= 34) {
                return b.fromCredentialEntry(credentialEntry);
            }
            return null;
        }

        public final q0 fromSlice(@NotNull Slice slice) {
            Intrinsics.checkNotNullParameter(slice, "slice");
            if (Build.VERSION.SDK_INT >= 28) {
                return a.fromSlice(slice);
            }
            return null;
        }

        public final Slice toSlice(@NotNull q0 entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (Build.VERSION.SDK_INT >= 28) {
                return a.toSlice(entry);
            }
            return null;
        }

        public c() {
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ q0(java.lang.CharSequence r18, java.lang.CharSequence r19, java.lang.CharSequence r20, android.app.PendingIntent r21, j$.time.Instant r22, android.graphics.drawable.Icon r23, boolean r24, androidx.credentials.provider.y r25, boolean r26, java.lang.CharSequence r27, java.lang.CharSequence r28, boolean r29, boolean r30, boolean r31, int r32, kotlin.jvm.internal.DefaultConstructorMarker r33) {
        /*
            r17 = this;
            r0 = r32
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L9
            r12 = r18
            goto Lb
        L9:
            r12 = r27
        Lb:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L12
            r1 = 0
            r13 = r1
            goto L14
        L12:
            r13 = r28
        L14:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L24
            androidx.credentials.o$a r1 = androidx.credentials.o.Companion
            android.os.Bundle r2 = r25.getCandidateQueryData()
            boolean r1 = r1.extractAutoSelectValue$credentials_release(r2)
            r14 = r1
            goto L26
        L24:
            r14 = r29
        L26:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            r2 = 0
            if (r1 == 0) goto L2d
            r15 = r2
            goto L2f
        L2d:
            r15 = r30
        L2f:
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L4a
            r16 = r2
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r10 = r25
            r11 = r26
            r2 = r17
            goto L60
        L4a:
            r16 = r31
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r10 = r25
            r11 = r26
        L60:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.credentials.provider.q0.<init>(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, android.app.PendingIntent, j$.time.Instant, android.graphics.drawable.Icon, boolean, androidx.credentials.provider.y, boolean, java.lang.CharSequence, java.lang.CharSequence, boolean, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static final q0 fromCredentialEntry(@NotNull CredentialEntry credentialEntry) {
        return Companion.fromCredentialEntry(credentialEntry);
    }

    public static final q0 fromSlice(@NotNull Slice slice) {
        return Companion.fromSlice(slice);
    }

    public static final Slice toSlice(@NotNull q0 q0Var) {
        return Companion.toSlice(q0Var);
    }

    public final CharSequence getDisplayName() {
        return this.f13018g;
    }

    @NotNull
    public final Icon getIcon() {
        return this.f13022k;
    }

    public final Instant getLastUsedTime() {
        return this.f13021j;
    }

    @NotNull
    public final PendingIntent getPendingIntent() {
        return this.f13020i;
    }

    @NotNull
    public final CharSequence getTypeDisplayName() {
        return this.f13019h;
    }

    @NotNull
    public final CharSequence getUsername() {
        return this.f13017f;
    }

    public final boolean hasDefaultIcon() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.isDefaultIcon(this);
        }
        return false;
    }

    public final boolean isAutoSelectAllowed() {
        return this.f13023l;
    }

    public final boolean isAutoSelectAllowedFromOption() {
        return this.f13026o;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(@NotNull CharSequence username, CharSequence charSequence, @NotNull CharSequence typeDisplayName, @NotNull PendingIntent pendingIntent, Instant instant, @NotNull Icon icon, boolean z10, @NotNull y beginGetPasswordOption, boolean z11, CharSequence charSequence2, CharSequence charSequence3, boolean z12, boolean z13, boolean z14) {
        super(l1.TYPE_PASSWORD_CREDENTIAL, beginGetPasswordOption, charSequence2 == null ? username : charSequence2, z11, charSequence3);
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(typeDisplayName, "typeDisplayName");
        Intrinsics.checkNotNullParameter(pendingIntent, "pendingIntent");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(beginGetPasswordOption, "beginGetPasswordOption");
        this.f13017f = username;
        this.f13018g = charSequence;
        this.f13019h = typeDisplayName;
        this.f13020i = pendingIntent;
        this.f13021j = instant;
        this.f13022k = icon;
        this.f13023l = z10;
        this.f13024m = z13;
        this.f13025n = z14;
        this.f13026o = z12;
        if (username.length() <= 0) {
            throw new IllegalArgumentException("username must not be empty");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ q0(Context context, CharSequence charSequence, PendingIntent pendingIntent, y yVar, CharSequence charSequence2, Instant instant, Icon icon, boolean z10, CharSequence charSequence3, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        charSequence2 = (i10 & 16) != 0 ? null : charSequence2;
        instant = (i10 & 32) != 0 ? null : instant;
        if ((i10 & 64) != 0) {
            icon = Icon.createWithResource(context, R$drawable.ic_password);
            Intrinsics.checkNotNullExpressionValue(icon, "createWithResource(conte…, R.drawable.ic_password)");
        }
        this(context, charSequence, pendingIntent, yVar, charSequence2, instant, icon, (i10 & 128) != 0 ? false : z10, (i10 & 256) != 0 ? null : charSequence3, (i10 & 512) != 0 ? false : z11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q0(@NotNull Context context, @NotNull CharSequence username, @NotNull PendingIntent pendingIntent, @NotNull y beginGetPasswordOption, CharSequence charSequence, Instant instant, @NotNull Icon icon, boolean z10, CharSequence charSequence2, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(pendingIntent, "pendingIntent");
        Intrinsics.checkNotNullParameter(beginGetPasswordOption, "beginGetPasswordOption");
        Intrinsics.checkNotNullParameter(icon, "icon");
        String string = context.getString(R$string.android_credentials_TYPE_PASSWORD_CREDENTIAL);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…TYPE_PASSWORD_CREDENTIAL)");
        this(username, charSequence, string, pendingIntent, instant, icon, z10, beginGetPasswordOption, z11, null, charSequence2, false, false, false, 14848, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ q0(Context context, CharSequence charSequence, PendingIntent pendingIntent, y yVar, CharSequence charSequence2, Instant instant, Icon icon, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        charSequence2 = (i10 & 16) != 0 ? null : charSequence2;
        instant = (i10 & 32) != 0 ? null : instant;
        if ((i10 & 64) != 0) {
            icon = Icon.createWithResource(context, R$drawable.ic_password);
            Intrinsics.checkNotNullExpressionValue(icon, "createWithResource(conte…, R.drawable.ic_password)");
        }
        this(context, charSequence, pendingIntent, yVar, charSequence2, instant, icon, (i10 & 128) != 0 ? false : z10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ q0(Context context, CharSequence username, PendingIntent pendingIntent, y beginGetPasswordOption, CharSequence charSequence, Instant instant, Icon icon, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(pendingIntent, "pendingIntent");
        Intrinsics.checkNotNullParameter(beginGetPasswordOption, "beginGetPasswordOption");
        Intrinsics.checkNotNullParameter(icon, "icon");
        String string = context.getString(R$string.android_credentials_TYPE_PASSWORD_CREDENTIAL);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…TYPE_PASSWORD_CREDENTIAL)");
        this(username, charSequence, string, pendingIntent, instant, icon, z10, beginGetPasswordOption, false, null, null, false, false, false, 15872, null);
    }
}
