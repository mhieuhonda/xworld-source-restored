package com.reown.android.internal;

import com.facebook.share.internal.ShareConstants;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001bBI\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0001\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003JK\u0010\u0014\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/reown/android/internal/Proposal;", "", "chains", "", "", "methods", DbParams.TABLE_EVENTS, "extensions", "Lcom/reown/android/internal/Proposal$Extension;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getChains", "()Ljava/util/List;", "getMethods", "getEvents", "getExtensions", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Extension", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Proposal {

    @NotNull
    private final List<String> chains;

    @NotNull
    private final List<String> events;
    private final List<Extension> extensions;

    @NotNull
    private final List<String> methods;

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J9\u0010\u0010\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/reown/android/internal/Proposal$Extension;", "", "chains", "", "", "methods", DbParams.TABLE_EVENTS, "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getChains", "()Ljava/util/List;", "getMethods", "getEvents", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Extension {

        @NotNull
        private final List<String> chains;

        @NotNull
        private final List<String> events;

        @NotNull
        private final List<String> methods;

        public Extension(@Json(name = "chains") @NotNull List<String> chains, @Json(name = "methods") @NotNull List<String> methods, @Json(name = DbParams.TABLE_EVENTS) @NotNull List<String> events) {
            Intrinsics.checkNotNullParameter(chains, "chains");
            Intrinsics.checkNotNullParameter(methods, "methods");
            Intrinsics.checkNotNullParameter(events, "events");
            this.chains = chains;
            this.methods = methods;
            this.events = events;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Extension copy$default(Extension extension, List list, List list2, List list3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = extension.chains;
            }
            if ((i10 & 2) != 0) {
                list2 = extension.methods;
            }
            if ((i10 & 4) != 0) {
                list3 = extension.events;
            }
            return extension.copy(list, list2, list3);
        }

        @NotNull
        public final List<String> component1() {
            return this.chains;
        }

        @NotNull
        public final List<String> component2() {
            return this.methods;
        }

        @NotNull
        public final List<String> component3() {
            return this.events;
        }

        @NotNull
        public final Extension copy(@Json(name = "chains") @NotNull List<String> chains, @Json(name = "methods") @NotNull List<String> methods, @Json(name = DbParams.TABLE_EVENTS) @NotNull List<String> events) {
            Intrinsics.checkNotNullParameter(chains, "chains");
            Intrinsics.checkNotNullParameter(methods, "methods");
            Intrinsics.checkNotNullParameter(events, "events");
            return new Extension(chains, methods, events);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Extension)) {
                return false;
            }
            Extension extension = (Extension) other;
            return Intrinsics.areEqual(this.chains, extension.chains) && Intrinsics.areEqual(this.methods, extension.methods) && Intrinsics.areEqual(this.events, extension.events);
        }

        @NotNull
        public final List<String> getChains() {
            return this.chains;
        }

        @NotNull
        public final List<String> getEvents() {
            return this.events;
        }

        @NotNull
        public final List<String> getMethods() {
            return this.methods;
        }

        public int hashCode() {
            return (((this.chains.hashCode() * 31) + this.methods.hashCode()) * 31) + this.events.hashCode();
        }

        @NotNull
        public String toString() {
            return "Extension(chains=" + this.chains + ", methods=" + this.methods + ", events=" + this.events + ")";
        }
    }

    public Proposal(@Json(name = "chains") @NotNull List<String> chains, @Json(name = "methods") @NotNull List<String> methods, @Json(name = DbParams.TABLE_EVENTS) @NotNull List<String> events, @Json(name = ShareConstants.MEDIA_EXTENSION) List<Extension> list) {
        Intrinsics.checkNotNullParameter(chains, "chains");
        Intrinsics.checkNotNullParameter(methods, "methods");
        Intrinsics.checkNotNullParameter(events, "events");
        this.chains = chains;
        this.methods = methods;
        this.events = events;
        this.extensions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Proposal copy$default(Proposal proposal, List list, List list2, List list3, List list4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = proposal.chains;
        }
        if ((i10 & 2) != 0) {
            list2 = proposal.methods;
        }
        if ((i10 & 4) != 0) {
            list3 = proposal.events;
        }
        if ((i10 & 8) != 0) {
            list4 = proposal.extensions;
        }
        return proposal.copy(list, list2, list3, list4);
    }

    @NotNull
    public final List<String> component1() {
        return this.chains;
    }

    @NotNull
    public final List<String> component2() {
        return this.methods;
    }

    @NotNull
    public final List<String> component3() {
        return this.events;
    }

    public final List<Extension> component4() {
        return this.extensions;
    }

    @NotNull
    public final Proposal copy(@Json(name = "chains") @NotNull List<String> chains, @Json(name = "methods") @NotNull List<String> methods, @Json(name = DbParams.TABLE_EVENTS) @NotNull List<String> events, @Json(name = ShareConstants.MEDIA_EXTENSION) List<Extension> extensions) {
        Intrinsics.checkNotNullParameter(chains, "chains");
        Intrinsics.checkNotNullParameter(methods, "methods");
        Intrinsics.checkNotNullParameter(events, "events");
        return new Proposal(chains, methods, events, extensions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Proposal)) {
            return false;
        }
        Proposal proposal = (Proposal) other;
        return Intrinsics.areEqual(this.chains, proposal.chains) && Intrinsics.areEqual(this.methods, proposal.methods) && Intrinsics.areEqual(this.events, proposal.events) && Intrinsics.areEqual(this.extensions, proposal.extensions);
    }

    @NotNull
    public final List<String> getChains() {
        return this.chains;
    }

    @NotNull
    public final List<String> getEvents() {
        return this.events;
    }

    public final List<Extension> getExtensions() {
        return this.extensions;
    }

    @NotNull
    public final List<String> getMethods() {
        return this.methods;
    }

    public int hashCode() {
        int iHashCode = ((((this.chains.hashCode() * 31) + this.methods.hashCode()) * 31) + this.events.hashCode()) * 31;
        List<Extension> list = this.extensions;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "Proposal(chains=" + this.chains + ", methods=" + this.methods + ", events=" + this.events + ", extensions=" + this.extensions + ")";
    }
}
