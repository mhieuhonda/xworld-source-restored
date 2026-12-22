package com.vk.dto.common.id;

import a2.k;
import android.os.Parcel;
import android.os.Parcelable;
import com.reown.android.push.notifications.PushMessagingService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.g0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0015¨\u0006!"}, d2 = {"Lcom/vk/dto/common/id/UserId;", "Landroid/os/Parcelable;", "", "value", "<init>", "(J)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "toString", "()Ljava/lang/String;", "", "describeContents", "()I", "dest", PushMessagingService.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()J", "copy", "(J)Lcom/vk/dto/common/id/UserId;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getValue", "Companion", "id_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class UserId implements Parcelable {
    private final long value;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final UserId DEFAULT = new UserId(0);

    @NotNull
    public static final Parcelable.Creator<UserId> CREATOR = new a();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final UserId fromLegacyValue(int i10) {
            UserIdKt.f23608a.invoke();
            return new UserId(i10);
        }

        @NotNull
        public final List<UserId> fromLegacyValues(@NotNull Collection<Integer> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            UserIdKt.f23608a.invoke();
            Collection<Integer> collection = value;
            ArrayList arrayList = new ArrayList(g0.collectionSizeOrDefault(collection, 10));
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(UserId.INSTANCE.fromLegacyValue(((Number) it.next()).intValue()));
            }
            return arrayList;
        }

        public final synchronized void removeLegacyGlobalObserver() {
            UserIdKt.f23608a = new Function0<Unit>() { // from class: com.vk.dto.common.id.UserId$Companion$removeLegacyGlobalObserver$1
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

        public final synchronized void setLegacyGlobalObserver(@NotNull Function0<Unit> observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            UserIdKt.f23608a = observer;
        }

        public Companion() {
        }
    }

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public UserId createFromParcel(@NotNull Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new UserId(source);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public UserId[] newArray(int i10) {
            return new UserId[i10];
        }
    }

    public UserId(long j10) {
        this.value = j10;
    }

    public static /* synthetic */ UserId copy$default(UserId userId, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = userId.value;
        }
        return userId.copy(j10);
    }

    @NotNull
    public static final UserId fromLegacyValue(int i10) {
        return INSTANCE.fromLegacyValue(i10);
    }

    @NotNull
    public static final List<UserId> fromLegacyValues(@NotNull Collection<Integer> collection) {
        return INSTANCE.fromLegacyValues(collection);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getValue() {
        return this.value;
    }

    @NotNull
    public final UserId copy(long value) {
        return new UserId(value);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UserId) && this.value == ((UserId) other).value;
    }

    public final long getValue() {
        return this.value;
    }

    public int hashCode() {
        return k.a(this.value);
    }

    @NotNull
    public String toString() {
        return String.valueOf(this.value);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserId(@NotNull Parcel parcel) {
        this(parcel.readLong());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
