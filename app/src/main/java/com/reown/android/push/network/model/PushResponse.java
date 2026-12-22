package com.reown.android.push.network.model;

import com.facebook.GraphRequest;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB5\u0012\u0010\b\u0001\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J7\u0010\u0013\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\b\b\u0003\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\bHÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/reown/android/push/network/model/PushResponse;", "", "errors", "", "Lcom/reown/android/push/network/model/PushResponse$Error;", GraphRequest.FIELDS_PARAM, "Lcom/reown/android/push/network/model/PushResponse$Field;", "status", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getErrors", "()Ljava/util/List;", "getFields", "getStatus", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Error", "Field", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PushResponse {
    private final List<Error> errors;
    private final List<Field> fields;

    @NotNull
    private final String status;

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/reown/android/push/network/model/PushResponse$Error;", "", "message", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Error {

        @NotNull
        private final String message;

        @NotNull
        private final String name;

        public Error(@Json(name = "message") @NotNull String message, @Json(name = "name") @NotNull String name) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(name, "name");
            this.message = message;
            this.name = name;
        }

        public static /* synthetic */ Error copy$default(Error error, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = error.message;
            }
            if ((i10 & 2) != 0) {
                str2 = error.name;
            }
            return error.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final Error copy(@Json(name = "message") @NotNull String message, @Json(name = "name") @NotNull String name) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(name, "name");
            return new Error(message, name);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.areEqual(this.message, error.message) && Intrinsics.areEqual(this.name, error.name);
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return (this.message.hashCode() * 31) + this.name.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(message=" + this.message + ", name=" + this.name + ")";
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/reown/android/push/network/model/PushResponse$Field;", "", "description", "", "field", FirebaseAnalytics.Param.LOCATION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getField", "getLocation", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Field {

        @NotNull
        private final String description;

        @NotNull
        private final String field;

        @NotNull
        private final String location;

        public Field(@Json(name = "description") @NotNull String description, @Json(name = "field") @NotNull String field, @Json(name = FirebaseAnalytics.Param.LOCATION) @NotNull String location) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(field, "field");
            Intrinsics.checkNotNullParameter(location, "location");
            this.description = description;
            this.field = field;
            this.location = location;
        }

        public static /* synthetic */ Field copy$default(Field field, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = field.description;
            }
            if ((i10 & 2) != 0) {
                str2 = field.field;
            }
            if ((i10 & 4) != 0) {
                str3 = field.location;
            }
            return field.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getField() {
            return this.field;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        @NotNull
        public final Field copy(@Json(name = "description") @NotNull String description, @Json(name = "field") @NotNull String field, @Json(name = FirebaseAnalytics.Param.LOCATION) @NotNull String location) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(field, "field");
            Intrinsics.checkNotNullParameter(location, "location");
            return new Field(description, field, location);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Field)) {
                return false;
            }
            Field field = (Field) other;
            return Intrinsics.areEqual(this.description, field.description) && Intrinsics.areEqual(this.field, field.field) && Intrinsics.areEqual(this.location, field.location);
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final String getField() {
            return this.field;
        }

        @NotNull
        public final String getLocation() {
            return this.location;
        }

        public int hashCode() {
            return (((this.description.hashCode() * 31) + this.field.hashCode()) * 31) + this.location.hashCode();
        }

        @NotNull
        public String toString() {
            return "Field(description=" + this.description + ", field=" + this.field + ", location=" + this.location + ")";
        }
    }

    public PushResponse(@Json(name = "errors") List<Error> list, @Json(name = GraphRequest.FIELDS_PARAM) List<Field> list2, @Json(name = "status") @NotNull String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.errors = list;
        this.fields = list2;
        this.status = status;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PushResponse copy$default(PushResponse pushResponse, List list, List list2, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = pushResponse.errors;
        }
        if ((i10 & 2) != 0) {
            list2 = pushResponse.fields;
        }
        if ((i10 & 4) != 0) {
            str = pushResponse.status;
        }
        return pushResponse.copy(list, list2, str);
    }

    public final List<Error> component1() {
        return this.errors;
    }

    public final List<Field> component2() {
        return this.fields;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final PushResponse copy(@Json(name = "errors") List<Error> errors, @Json(name = GraphRequest.FIELDS_PARAM) List<Field> fields, @Json(name = "status") @NotNull String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new PushResponse(errors, fields, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PushResponse)) {
            return false;
        }
        PushResponse pushResponse = (PushResponse) other;
        return Intrinsics.areEqual(this.errors, pushResponse.errors) && Intrinsics.areEqual(this.fields, pushResponse.fields) && Intrinsics.areEqual(this.status, pushResponse.status);
    }

    public final List<Error> getErrors() {
        return this.errors;
    }

    public final List<Field> getFields() {
        return this.fields;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        List<Error> list = this.errors;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Field> list2 = this.fields;
        return ((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + this.status.hashCode();
    }

    @NotNull
    public String toString() {
        return "PushResponse(errors=" + this.errors + ", fields=" + this.fields + ", status=" + this.status + ")";
    }
}
