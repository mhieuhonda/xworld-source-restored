package com.alphawallet.app.walletconnect.entity;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.a;
import kotlin.enums.b;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0019B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J#\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/alphawallet/app/walletconnect/entity/WCEthereumSignMessage;", "", "raw", "", "", "type", "Lcom/alphawallet/app/walletconnect/entity/WCEthereumSignMessage$WCSignType;", "<init>", "(Ljava/util/List;Lcom/alphawallet/app/walletconnect/entity/WCEthereumSignMessage$WCSignType;)V", "getRaw", "()Ljava/util/List;", "getType", "()Lcom/alphawallet/app/walletconnect/entity/WCEthereumSignMessage$WCSignType;", "data", "getData", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "WCSignType", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WCEthereumSignMessage {

    @NotNull
    private final List<String> raw;

    @NotNull
    private final WCSignType type;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/alphawallet/app/walletconnect/entity/WCEthereumSignMessage$WCSignType;", "", "<init>", "(Ljava/lang/String;I)V", "MESSAGE", "PERSONAL_MESSAGE", "TYPED_MESSAGE", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class WCSignType {
        private static final /* synthetic */ a $ENTRIES;
        private static final /* synthetic */ WCSignType[] $VALUES;
        public static final WCSignType MESSAGE = new WCSignType("MESSAGE", 0);
        public static final WCSignType PERSONAL_MESSAGE = new WCSignType("PERSONAL_MESSAGE", 1);
        public static final WCSignType TYPED_MESSAGE = new WCSignType("TYPED_MESSAGE", 2);

        private static final /* synthetic */ WCSignType[] $values() {
            return new WCSignType[]{MESSAGE, PERSONAL_MESSAGE, TYPED_MESSAGE};
        }

        static {
            WCSignType[] wCSignTypeArr$values = $values();
            $VALUES = wCSignTypeArr$values;
            $ENTRIES = b.enumEntries(wCSignTypeArr$values);
        }

        private WCSignType(String str, int i10) {
        }

        @NotNull
        public static a getEntries() {
            return $ENTRIES;
        }

        public static WCSignType valueOf(String str) {
            return (WCSignType) Enum.valueOf(WCSignType.class, str);
        }

        public static WCSignType[] values() {
            return (WCSignType[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WCSignType.values().length];
            try {
                iArr[WCSignType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WCSignType.TYPED_MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WCSignType.PERSONAL_MESSAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public WCEthereumSignMessage(@NotNull List<String> raw, @NotNull WCSignType type) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(type, "type");
        this.raw = raw;
        this.type = type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WCEthereumSignMessage copy$default(WCEthereumSignMessage wCEthereumSignMessage, List list, WCSignType wCSignType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = wCEthereumSignMessage.raw;
        }
        if ((i10 & 2) != 0) {
            wCSignType = wCEthereumSignMessage.type;
        }
        return wCEthereumSignMessage.copy(list, wCSignType);
    }

    @NotNull
    public final List<String> component1() {
        return this.raw;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WCSignType getType() {
        return this.type;
    }

    @NotNull
    public final WCEthereumSignMessage copy(@NotNull List<String> raw, @NotNull WCSignType type) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(type, "type");
        return new WCEthereumSignMessage(raw, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WCEthereumSignMessage)) {
            return false;
        }
        WCEthereumSignMessage wCEthereumSignMessage = (WCEthereumSignMessage) other;
        return Intrinsics.areEqual(this.raw, wCEthereumSignMessage.raw) && this.type == wCEthereumSignMessage.type;
    }

    @NotNull
    public final String getData() {
        int i10 = WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()];
        if (i10 == 1) {
            return this.raw.get(1);
        }
        if (i10 == 2) {
            return this.raw.get(1);
        }
        if (i10 == 3) {
            return this.raw.get(0);
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final List<String> getRaw() {
        return this.raw;
    }

    @NotNull
    public final WCSignType getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.raw.hashCode() * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "WCEthereumSignMessage(raw=" + this.raw + ", type=" + this.type + ')';
    }
}
