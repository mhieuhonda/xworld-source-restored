package com.reown.android.internal.common.model;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\b\u0082\u0001\u0002\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/reown/android/internal/common/model/Namespace;", "", "<init>", "()V", "chains", "", "", "getChains", "()Ljava/util/List;", "methods", "getMethods", DbParams.TABLE_EVENTS, "getEvents", "Proposal", "Session", "Lcom/reown/android/internal/common/model/Namespace$Proposal;", "Lcom/reown/android/internal/common/model/Namespace$Session;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class Namespace {

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J;\u0010\u0010\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/reown/android/internal/common/model/Namespace$Proposal;", "Lcom/reown/android/internal/common/model/Namespace;", "methods", "", "", "chains", DbParams.TABLE_EVENTS, "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getMethods", "()Ljava/util/List;", "getChains", "getEvents", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Proposal extends Namespace {
        private final List<String> chains;

        @NotNull
        private final List<String> events;

        @NotNull
        private final List<String> methods;

        public /* synthetic */ Proposal(List list, List list2, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i10 & 2) != 0 ? null : list2, list3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Proposal copy$default(Proposal proposal, List list, List list2, List list3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = proposal.methods;
            }
            if ((i10 & 2) != 0) {
                list2 = proposal.chains;
            }
            if ((i10 & 4) != 0) {
                list3 = proposal.events;
            }
            return proposal.copy(list, list2, list3);
        }

        @NotNull
        public final List<String> component1() {
            return this.methods;
        }

        public final List<String> component2() {
            return this.chains;
        }

        @NotNull
        public final List<String> component3() {
            return this.events;
        }

        @NotNull
        public final Proposal copy(@Json(name = "methods") @NotNull List<String> methods, @Json(name = "chains") List<String> chains, @Json(name = DbParams.TABLE_EVENTS) @NotNull List<String> events) {
            Intrinsics.checkNotNullParameter(methods, "methods");
            Intrinsics.checkNotNullParameter(events, "events");
            return new Proposal(methods, chains, events);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Proposal)) {
                return false;
            }
            Proposal proposal = (Proposal) other;
            return Intrinsics.areEqual(this.methods, proposal.methods) && Intrinsics.areEqual(this.chains, proposal.chains) && Intrinsics.areEqual(this.events, proposal.events);
        }

        @Override // com.reown.android.internal.common.model.Namespace
        public List<String> getChains() {
            return this.chains;
        }

        @Override // com.reown.android.internal.common.model.Namespace
        @NotNull
        public List<String> getEvents() {
            return this.events;
        }

        @Override // com.reown.android.internal.common.model.Namespace
        @NotNull
        public List<String> getMethods() {
            return this.methods;
        }

        public int hashCode() {
            int iHashCode = this.methods.hashCode() * 31;
            List<String> list = this.chains;
            return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.events.hashCode();
        }

        @NotNull
        public String toString() {
            return "Proposal(methods=" + this.methods + ", chains=" + this.chains + ", events=" + this.events + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Proposal(@Json(name = "methods") @NotNull List<String> methods, @Json(name = "chains") List<String> list, @Json(name = DbParams.TABLE_EVENTS) @NotNull List<String> events) {
            super(null);
            Intrinsics.checkNotNullParameter(methods, "methods");
            Intrinsics.checkNotNullParameter(events, "events");
            this.methods = methods;
            this.chains = list;
            this.events = events;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003JK\u0010\u0013\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/reown/android/internal/common/model/Namespace$Session;", "Lcom/reown/android/internal/common/model/Namespace;", "chains", "", "", "accounts", "methods", DbParams.TABLE_EVENTS, "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getChains", "()Ljava/util/List;", "getAccounts", "getMethods", "getEvents", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Session extends Namespace {

        @NotNull
        private final List<String> accounts;
        private final List<String> chains;

        @NotNull
        private final List<String> events;

        @NotNull
        private final List<String> methods;

        public /* synthetic */ Session(List list, List list2, List list3, List list4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : list, list2, list3, list4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Session copy$default(Session session, List list, List list2, List list3, List list4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = session.chains;
            }
            if ((i10 & 2) != 0) {
                list2 = session.accounts;
            }
            if ((i10 & 4) != 0) {
                list3 = session.methods;
            }
            if ((i10 & 8) != 0) {
                list4 = session.events;
            }
            return session.copy(list, list2, list3, list4);
        }

        public final List<String> component1() {
            return this.chains;
        }

        @NotNull
        public final List<String> component2() {
            return this.accounts;
        }

        @NotNull
        public final List<String> component3() {
            return this.methods;
        }

        @NotNull
        public final List<String> component4() {
            return this.events;
        }

        @NotNull
        public final Session copy(@Json(name = "chains") List<String> chains, @Json(name = "accounts") @NotNull List<String> accounts, @Json(name = "methods") @NotNull List<String> methods, @Json(name = DbParams.TABLE_EVENTS) @NotNull List<String> events) {
            Intrinsics.checkNotNullParameter(accounts, "accounts");
            Intrinsics.checkNotNullParameter(methods, "methods");
            Intrinsics.checkNotNullParameter(events, "events");
            return new Session(chains, accounts, methods, events);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Session)) {
                return false;
            }
            Session session = (Session) other;
            return Intrinsics.areEqual(this.chains, session.chains) && Intrinsics.areEqual(this.accounts, session.accounts) && Intrinsics.areEqual(this.methods, session.methods) && Intrinsics.areEqual(this.events, session.events);
        }

        @NotNull
        public final List<String> getAccounts() {
            return this.accounts;
        }

        @Override // com.reown.android.internal.common.model.Namespace
        public List<String> getChains() {
            return this.chains;
        }

        @Override // com.reown.android.internal.common.model.Namespace
        @NotNull
        public List<String> getEvents() {
            return this.events;
        }

        @Override // com.reown.android.internal.common.model.Namespace
        @NotNull
        public List<String> getMethods() {
            return this.methods;
        }

        public int hashCode() {
            List<String> list = this.chains;
            return ((((((list == null ? 0 : list.hashCode()) * 31) + this.accounts.hashCode()) * 31) + this.methods.hashCode()) * 31) + this.events.hashCode();
        }

        @NotNull
        public String toString() {
            return "Session(chains=" + this.chains + ", accounts=" + this.accounts + ", methods=" + this.methods + ", events=" + this.events + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Session(@Json(name = "chains") List<String> list, @Json(name = "accounts") @NotNull List<String> accounts, @Json(name = "methods") @NotNull List<String> methods, @Json(name = DbParams.TABLE_EVENTS) @NotNull List<String> events) {
            super(null);
            Intrinsics.checkNotNullParameter(accounts, "accounts");
            Intrinsics.checkNotNullParameter(methods, "methods");
            Intrinsics.checkNotNullParameter(events, "events");
            this.chains = list;
            this.accounts = accounts;
            this.methods = methods;
            this.events = events;
        }
    }

    public /* synthetic */ Namespace(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract List<String> getChains();

    @NotNull
    public abstract List<String> getEvents();

    @NotNull
    public abstract List<String> getMethods();

    private Namespace() {
    }
}
