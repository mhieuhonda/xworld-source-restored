package com.reown.android.verify.model;

import a2.k;
import com.reown.android.internal.common.model.Validation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0014JB\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\t\u0010\u0014¨\u0006\""}, d2 = {"Lcom/reown/android/verify/model/VerifyContext;", "", "id", "", "origin", "", "validation", "Lcom/reown/android/internal/common/model/Validation;", "verifyUrl", "isScam", "", "<init>", "(JLjava/lang/String;Lcom/reown/android/internal/common/model/Validation;Ljava/lang/String;Ljava/lang/Boolean;)V", "getId", "()J", "getOrigin", "()Ljava/lang/String;", "getValidation", "()Lcom/reown/android/internal/common/model/Validation;", "getVerifyUrl", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(JLjava/lang/String;Lcom/reown/android/internal/common/model/Validation;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/reown/android/verify/model/VerifyContext;", "equals", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VerifyContext {
    private final long id;
    private final Boolean isScam;

    @NotNull
    private final String origin;

    @NotNull
    private final Validation validation;

    @NotNull
    private final String verifyUrl;

    public VerifyContext(long j10, @NotNull String origin, @NotNull Validation validation, @NotNull String verifyUrl, Boolean bool) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(validation, "validation");
        Intrinsics.checkNotNullParameter(verifyUrl, "verifyUrl");
        this.id = j10;
        this.origin = origin;
        this.validation = validation;
        this.verifyUrl = verifyUrl;
        this.isScam = bool;
    }

    public static /* synthetic */ VerifyContext copy$default(VerifyContext verifyContext, long j10, String str, Validation validation, String str2, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = verifyContext.id;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            str = verifyContext.origin;
        }
        String str3 = str;
        if ((i10 & 4) != 0) {
            validation = verifyContext.validation;
        }
        Validation validation2 = validation;
        if ((i10 & 8) != 0) {
            str2 = verifyContext.verifyUrl;
        }
        String str4 = str2;
        if ((i10 & 16) != 0) {
            bool = verifyContext.isScam;
        }
        return verifyContext.copy(j11, str3, validation2, str4, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Validation getValidation() {
        return this.validation;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVerifyUrl() {
        return this.verifyUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsScam() {
        return this.isScam;
    }

    @NotNull
    public final VerifyContext copy(long id2, @NotNull String origin, @NotNull Validation validation, @NotNull String verifyUrl, Boolean isScam) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(validation, "validation");
        Intrinsics.checkNotNullParameter(verifyUrl, "verifyUrl");
        return new VerifyContext(id2, origin, validation, verifyUrl, isScam);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerifyContext)) {
            return false;
        }
        VerifyContext verifyContext = (VerifyContext) other;
        return this.id == verifyContext.id && Intrinsics.areEqual(this.origin, verifyContext.origin) && this.validation == verifyContext.validation && Intrinsics.areEqual(this.verifyUrl, verifyContext.verifyUrl) && Intrinsics.areEqual(this.isScam, verifyContext.isScam);
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final String getOrigin() {
        return this.origin;
    }

    @NotNull
    public final Validation getValidation() {
        return this.validation;
    }

    @NotNull
    public final String getVerifyUrl() {
        return this.verifyUrl;
    }

    public int hashCode() {
        int iA = ((((((k.a(this.id) * 31) + this.origin.hashCode()) * 31) + this.validation.hashCode()) * 31) + this.verifyUrl.hashCode()) * 31;
        Boolean bool = this.isScam;
        return iA + (bool == null ? 0 : bool.hashCode());
    }

    public final Boolean isScam() {
        return this.isScam;
    }

    @NotNull
    public String toString() {
        return "VerifyContext(id=" + this.id + ", origin=" + this.origin + ", validation=" + this.validation + ", verifyUrl=" + this.verifyUrl + ", isScam=" + this.isScam + ")";
    }
}
