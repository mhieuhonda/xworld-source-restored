package com.reown.android.sdk.storage.data.dao;

import com.reown.android.internal.common.model.Validation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\"B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0014JB\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\t\u0010\u0014¨\u0006#"}, d2 = {"Lcom/reown/android/sdk/storage/data/dao/VerifyContext;", "", "id", "", "origin", "", "validation", "Lcom/reown/android/internal/common/model/Validation;", "verify_url", "is_scam", "", "<init>", "(JLjava/lang/String;Lcom/reown/android/internal/common/model/Validation;Ljava/lang/String;Ljava/lang/Boolean;)V", "getId", "()J", "getOrigin", "()Ljava/lang/String;", "getValidation", "()Lcom/reown/android/internal/common/model/Validation;", "getVerify_url", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(JLjava/lang/String;Lcom/reown/android/internal/common/model/Validation;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/reown/android/sdk/storage/data/dao/VerifyContext;", "equals", "other", "hashCode", "", "toString", "Adapter", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VerifyContext {
    private final long id;
    private final Boolean is_scam;

    @NotNull
    private final String origin;

    @NotNull
    private final Validation validation;

    @NotNull
    private final String verify_url;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/reown/android/sdk/storage/data/dao/VerifyContext$Adapter;", "", "Lapp/cash/sqldelight/a;", "Lcom/reown/android/internal/common/model/Validation;", "", "validationAdapter", "<init>", "(Lapp/cash/sqldelight/a;)V", "Lapp/cash/sqldelight/a;", "getValidationAdapter", "()Lapp/cash/sqldelight/a;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Adapter {

        @NotNull
        private final app.cash.sqldelight.a validationAdapter;

        public Adapter(@NotNull app.cash.sqldelight.a validationAdapter) {
            Intrinsics.checkNotNullParameter(validationAdapter, "validationAdapter");
            this.validationAdapter = validationAdapter;
        }

        @NotNull
        public final app.cash.sqldelight.a getValidationAdapter() {
            return this.validationAdapter;
        }
    }

    public VerifyContext(long j10, @NotNull String origin, @NotNull Validation validation, @NotNull String verify_url, Boolean bool) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(validation, "validation");
        Intrinsics.checkNotNullParameter(verify_url, "verify_url");
        this.id = j10;
        this.origin = origin;
        this.validation = validation;
        this.verify_url = verify_url;
        this.is_scam = bool;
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
            str2 = verifyContext.verify_url;
        }
        String str4 = str2;
        if ((i10 & 16) != 0) {
            bool = verifyContext.is_scam;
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
    public final String getVerify_url() {
        return this.verify_url;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIs_scam() {
        return this.is_scam;
    }

    @NotNull
    public final VerifyContext copy(long id2, @NotNull String origin, @NotNull Validation validation, @NotNull String verify_url, Boolean is_scam) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(validation, "validation");
        Intrinsics.checkNotNullParameter(verify_url, "verify_url");
        return new VerifyContext(id2, origin, validation, verify_url, is_scam);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerifyContext)) {
            return false;
        }
        VerifyContext verifyContext = (VerifyContext) other;
        return this.id == verifyContext.id && Intrinsics.areEqual(this.origin, verifyContext.origin) && this.validation == verifyContext.validation && Intrinsics.areEqual(this.verify_url, verifyContext.verify_url) && Intrinsics.areEqual(this.is_scam, verifyContext.is_scam);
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
    public final String getVerify_url() {
        return this.verify_url;
    }

    public int hashCode() {
        int iA = ((((((a2.k.a(this.id) * 31) + this.origin.hashCode()) * 31) + this.validation.hashCode()) * 31) + this.verify_url.hashCode()) * 31;
        Boolean bool = this.is_scam;
        return iA + (bool == null ? 0 : bool.hashCode());
    }

    public final Boolean is_scam() {
        return this.is_scam;
    }

    @NotNull
    public String toString() {
        return "VerifyContext(id=" + this.id + ", origin=" + this.origin + ", validation=" + this.validation + ", verify_url=" + this.verify_url + ", is_scam=" + this.is_scam + ")";
    }
}
