package io.adjoe.logging.backend.dto;

import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u0007\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/adjoe/logging/backend/dto/EntriesPayload;", "", "", "Lio/adjoe/logging/backend/dto/Entry;", "entries", "<init>", "(Ljava/util/List;)V", "copy", "(Ljava/util/List;)Lio/adjoe/logging/backend/dto/EntriesPayload;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class EntriesPayload {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f27253a;

    public EntriesPayload(@Json(name = "Entries") @NotNull List<Entry> entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.f27253a = entries;
    }

    @NotNull
    public final EntriesPayload copy(@Json(name = "Entries") @NotNull List<Entry> entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new EntriesPayload(entries);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EntriesPayload) && Intrinsics.areEqual(this.f27253a, ((EntriesPayload) obj).f27253a);
    }

    public final int hashCode() {
        return this.f27253a.hashCode();
    }

    public final String toString() {
        return "EntriesPayload(entries=" + this.f27253a + ')';
    }
}
