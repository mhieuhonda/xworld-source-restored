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
import com.tapjoy.TJAdUnitConstants;
import j$.time.Instant;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 extends e0 {

    @NotNull
    public static final c Companion = new c(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f13004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f13005g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PendingIntent f13006h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f13007i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CharSequence f13008j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CharSequence f13009k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Icon f13010l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Instant f13011m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f13012n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f13013o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f13014p;

    public static final class a {

        @NotNull
        public static final a INSTANCE = new a();

        @SuppressLint({"WrongConstant"})
        public static final p0 fromSlice(@NotNull Slice slice) {
            Iterator it;
            Intrinsics.checkNotNullParameter(slice, "slice");
            SliceSpec spec = slice.getSpec();
            Intrinsics.checkNotNull(spec);
            String type = spec.getType();
            Intrinsics.checkNotNullExpressionValue(type, "slice.spec!!.type");
            List<SliceItem> items = slice.getItems();
            Intrinsics.checkNotNullExpressionValue(items, "slice.items");
            Iterator it2 = items.iterator();
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            CharSequence text = null;
            CharSequence text2 = null;
            PendingIntent action = null;
            CharSequence text3 = null;
            CharSequence text4 = null;
            Icon icon = null;
            Instant instantOfEpochMilli = null;
            CharSequence text5 = null;
            CharSequence text6 = null;
            while (it2.hasNext()) {
                SliceItem sliceItem = (SliceItem) it2.next();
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
                } else {
                    it = it2;
                    if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_ALLOWED")) {
                        if (Intrinsics.areEqual(sliceItem.getText(), "true")) {
                            z10 = true;
                        }
                    } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_DEDUPLICATION_ID")) {
                        text5 = sliceItem.getText();
                    } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_SELECT_FROM_OPTION")) {
                        z12 = true;
                    } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_IS_DEFAULT_ICON_PREFERRED")) {
                        if (Intrinsics.areEqual(sliceItem.getText(), "true")) {
                            z11 = true;
                        }
                    } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_DEFAULT_ICON_RES_ID")) {
                        z13 = true;
                    } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_AFFILIATED_DOMAIN")) {
                        text6 = sliceItem.getText();
                    }
                    it2 = it;
                }
                it = it2;
                it2 = it;
            }
            try {
                Intrinsics.checkNotNull(text2);
                Intrinsics.checkNotNull(action);
                Intrinsics.checkNotNull(icon);
                Intrinsics.checkNotNull(text);
                return new p0(type, text2, action, z10, text3, text4, icon, instantOfEpochMilli, new x(text.toString(), type, new Bundle()), z11, text5, text6, z12, true, z13);
            } catch (Exception e10) {
                Log.i("CredentialEntry", "fromSlice failed with: " + e10.getMessage());
                return null;
            }
        }

        public static final boolean isDefaultIcon(@NotNull p0 entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            return entry.f13012n ? entry.f13013o : entry.getIcon().getType() == 2 && entry.getIcon().getResId() == R$drawable.ic_other_sign_in;
        }

        @NotNull
        public static final Slice toSlice(@NotNull p0 entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            String type = entry.getType();
            CharSequence title = entry.getTitle();
            CharSequence subtitle = entry.getSubtitle();
            PendingIntent pendingIntent = entry.getPendingIntent();
            CharSequence typeDisplayName = entry.getTypeDisplayName();
            Instant lastUsedTime = entry.getLastUsedTime();
            Icon icon = entry.getIcon();
            boolean zIsAutoSelectAllowed = entry.isAutoSelectAllowed();
            u beginGetCredentialOption = entry.getBeginGetCredentialOption();
            CharSequence entryGroupId = entry.getEntryGroupId();
            CharSequence affiliatedDomain = entry.getAffiliatedDomain();
            boolean zIsDefaultIconPreferredAsSingleProvider = entry.isDefaultIconPreferredAsSingleProvider();
            String str = TJAdUnitConstants.String.FALSE;
            CharSequence charSequence = zIsAutoSelectAllowed ? "true" : TJAdUnitConstants.String.FALSE;
            if (zIsDefaultIconPreferredAsSingleProvider) {
                str = "true";
            }
            Slice.Builder builderAddText = new Slice.Builder(Uri.EMPTY, new SliceSpec(type, 1)).addText(typeDisplayName, null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_TYPE_DISPLAY_NAME")).addText(title, null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_USER_NAME")).addText(subtitle, null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_CREDENTIAL_TYPE_DISPLAY_NAME")).addText(charSequence, null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_ALLOWED")).addText(beginGetCredentialOption.getId(), null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_OPTION_ID")).addText(entryGroupId, null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_DEDUPLICATION_ID")).addText(affiliatedDomain, null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_AFFILIATED_DOMAIN")).addIcon(icon, null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_PROFILE_ICON")).addText(str, null, kotlin.collections.e0.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_IS_DEFAULT_ICON_PREFERRED"));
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

        public static final p0 fromCredentialEntry(@NotNull CredentialEntry credentialEntry) {
            Intrinsics.checkNotNullParameter(credentialEntry, "credentialEntry");
            Slice slice = credentialEntry.getSlice();
            Intrinsics.checkNotNullExpressionValue(slice, "credentialEntry.slice");
            return p0.Companion.fromSlice(slice);
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p0 fromCredentialEntry(@NotNull CredentialEntry credentialEntry) {
            Intrinsics.checkNotNullParameter(credentialEntry, "credentialEntry");
            if (Build.VERSION.SDK_INT >= 34) {
                return b.fromCredentialEntry(credentialEntry);
            }
            return null;
        }

        @SuppressLint({"WrongConstant"})
        public final p0 fromSlice(@NotNull Slice slice) {
            Intrinsics.checkNotNullParameter(slice, "slice");
            if (Build.VERSION.SDK_INT >= 28) {
                return a.fromSlice(slice);
            }
            return null;
        }

        public final Slice toSlice(@NotNull p0 entry) {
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
    public /* synthetic */ p0(java.lang.String r19, java.lang.CharSequence r20, android.app.PendingIntent r21, boolean r22, java.lang.CharSequence r23, java.lang.CharSequence r24, android.graphics.drawable.Icon r25, j$.time.Instant r26, androidx.credentials.provider.u r27, boolean r28, java.lang.CharSequence r29, java.lang.CharSequence r30, boolean r31, boolean r32, boolean r33, int r34, kotlin.jvm.internal.DefaultConstructorMarker r35) {
        /*
            r18 = this;
            r0 = r34
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L9
            r13 = r20
            goto Lb
        L9:
            r13 = r29
        Lb:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L12
            r1 = 0
            r14 = r1
            goto L14
        L12:
            r14 = r30
        L14:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L24
            androidx.credentials.o$a r1 = androidx.credentials.o.Companion
            android.os.Bundle r2 = r27.getCandidateQueryData()
            boolean r1 = r1.extractAutoSelectValue$credentials_release(r2)
            r15 = r1
            goto L26
        L24:
            r15 = r31
        L26:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            r2 = 0
            if (r1 == 0) goto L2e
            r16 = r2
            goto L30
        L2e:
            r16 = r32
        L30:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L4d
            r17 = r2
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r26
            r11 = r27
            r12 = r28
            r2 = r18
            goto L65
        L4d:
            r17 = r33
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r26
            r11 = r27
            r12 = r28
        L65:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.credentials.provider.p0.<init>(java.lang.String, java.lang.CharSequence, android.app.PendingIntent, boolean, java.lang.CharSequence, java.lang.CharSequence, android.graphics.drawable.Icon, j$.time.Instant, androidx.credentials.provider.u, boolean, java.lang.CharSequence, java.lang.CharSequence, boolean, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static final p0 fromCredentialEntry(@NotNull CredentialEntry credentialEntry) {
        return Companion.fromCredentialEntry(credentialEntry);
    }

    @SuppressLint({"WrongConstant"})
    public static final p0 fromSlice(@NotNull Slice slice) {
        return Companion.fromSlice(slice);
    }

    public static final Slice toSlice(@NotNull p0 p0Var) {
        return Companion.toSlice(p0Var);
    }

    @NotNull
    public final Icon getIcon() {
        return this.f13010l;
    }

    public final Instant getLastUsedTime() {
        return this.f13011m;
    }

    @NotNull
    public final PendingIntent getPendingIntent() {
        return this.f13006h;
    }

    public final CharSequence getSubtitle() {
        return this.f13008j;
    }

    @NotNull
    public final CharSequence getTitle() {
        return this.f13005g;
    }

    @Override // androidx.credentials.provider.e0
    @NotNull
    public String getType() {
        return this.f13004f;
    }

    public final CharSequence getTypeDisplayName() {
        return this.f13009k;
    }

    public final boolean hasDefaultIcon() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.isDefaultIcon(this);
        }
        return false;
    }

    public final boolean isAutoSelectAllowed() {
        return this.f13007i;
    }

    public final boolean isAutoSelectAllowedFromOption() {
        return this.f13014p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(@NotNull String type, @NotNull CharSequence title, @NotNull PendingIntent pendingIntent, boolean z10, CharSequence charSequence, CharSequence charSequence2, @NotNull Icon icon, Instant instant, @NotNull u beginGetCredentialOption, boolean z11, CharSequence charSequence3, CharSequence charSequence4, boolean z12, boolean z13, boolean z14) {
        super(type, beginGetCredentialOption, charSequence3 == null ? title : charSequence3, z11, charSequence4);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pendingIntent, "pendingIntent");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(beginGetCredentialOption, "beginGetCredentialOption");
        this.f13004f = type;
        this.f13005g = title;
        this.f13006h = pendingIntent;
        this.f13007i = z10;
        this.f13008j = charSequence;
        this.f13009k = charSequence2;
        this.f13010l = icon;
        this.f13011m = instant;
        this.f13012n = z13;
        this.f13013o = z14;
        this.f13014p = z12;
        if (getType().length() > 0) {
            if (title.length() <= 0) {
                throw new IllegalArgumentException("title must not be empty");
            }
            return;
        }
        throw new IllegalArgumentException("type must not be empty");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ p0(Context context, CharSequence charSequence, PendingIntent pendingIntent, u uVar, CharSequence charSequence2, CharSequence charSequence3, Instant instant, Icon icon, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        charSequence2 = (i10 & 16) != 0 ? null : charSequence2;
        charSequence3 = (i10 & 32) != 0 ? null : charSequence3;
        instant = (i10 & 64) != 0 ? null : instant;
        if ((i10 & 128) != 0) {
            icon = Icon.createWithResource(context, R$drawable.ic_other_sign_in);
            Intrinsics.checkNotNullExpressionValue(icon, "createWithResource(conte…rawable.ic_other_sign_in)");
        }
        this(context, charSequence, pendingIntent, uVar, charSequence2, charSequence3, instant, icon, (i10 & 256) != 0 ? false : z10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p0(Context context, CharSequence title, PendingIntent pendingIntent, u beginGetCredentialOption, CharSequence charSequence, CharSequence charSequence2, Instant instant, Icon icon, boolean z10) {
        this(beginGetCredentialOption.getType(), title, pendingIntent, z10, charSequence, charSequence2, icon, instant, beginGetCredentialOption, false, null, null, false, false, false, 31744, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pendingIntent, "pendingIntent");
        Intrinsics.checkNotNullParameter(beginGetCredentialOption, "beginGetCredentialOption");
        Intrinsics.checkNotNullParameter(icon, "icon");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ p0(Context context, CharSequence charSequence, PendingIntent pendingIntent, u uVar, CharSequence charSequence2, CharSequence charSequence3, Instant instant, Icon icon, boolean z10, CharSequence charSequence4, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        charSequence2 = (i10 & 16) != 0 ? null : charSequence2;
        charSequence3 = (i10 & 32) != 0 ? null : charSequence3;
        instant = (i10 & 64) != 0 ? null : instant;
        if ((i10 & 128) != 0) {
            icon = Icon.createWithResource(context, R$drawable.ic_other_sign_in);
            Intrinsics.checkNotNullExpressionValue(icon, "createWithResource(conte…rawable.ic_other_sign_in)");
        }
        this(context, charSequence, pendingIntent, uVar, charSequence2, charSequence3, instant, icon, (i10 & 256) != 0 ? false : z10, (i10 & 512) != 0 ? charSequence : charSequence4, (i10 & 1024) != 0 ? false : z11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p0(@NotNull Context context, @NotNull CharSequence title, @NotNull PendingIntent pendingIntent, @NotNull u beginGetCredentialOption, CharSequence charSequence, CharSequence charSequence2, Instant instant, @NotNull Icon icon, boolean z10, @NotNull CharSequence entryGroupId, boolean z11) {
        this(beginGetCredentialOption.getType(), title, pendingIntent, z10, charSequence, charSequence2, icon, instant, beginGetCredentialOption, z11, entryGroupId.length() == 0 ? title : entryGroupId, null, false, false, false, 30720, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pendingIntent, "pendingIntent");
        Intrinsics.checkNotNullParameter(beginGetCredentialOption, "beginGetCredentialOption");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(entryGroupId, "entryGroupId");
    }
}
