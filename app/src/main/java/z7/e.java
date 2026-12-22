package z7;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z7.a;

/* JADX INFO: loaded from: classes5.dex */
public interface e {

    public static final class a {
        @NotNull
        public static <BigType extends z7.a> BigType div(@NotNull e eVar, @NotNull BigType other) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            Intrinsics.checkNotNullParameter(other, "other");
            return (BigType) eVar.getInstance().divide(other);
        }

        @NotNull
        public static <BigType extends z7.a> BigType minus(@NotNull e eVar, @NotNull BigType other) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            Intrinsics.checkNotNullParameter(other, "other");
            return (BigType) eVar.getInstance().subtract(other);
        }

        @NotNull
        public static <BigType extends z7.a> BigType plus(@NotNull e eVar, @NotNull BigType other) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            Intrinsics.checkNotNullParameter(other, "other");
            return (BigType) eVar.getInstance().add(other);
        }

        @NotNull
        public static <BigType extends z7.a> BigType rem(@NotNull e eVar, @NotNull BigType other) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            Intrinsics.checkNotNullParameter(other, "other");
            return (BigType) eVar.getInstance().remainder(other);
        }

        @NotNull
        public static <BigType extends z7.a> BigType times(@NotNull e eVar, @NotNull BigType other) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            Intrinsics.checkNotNullParameter(other, "other");
            return (BigType) eVar.getInstance().multiply(other);
        }

        @NotNull
        public static <BigType extends z7.a> BigType div(@NotNull e eVar, int i10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().divide((z7.a) eVar.getCreator().fromInt(i10));
        }

        @NotNull
        public static <BigType extends z7.a> BigType minus(@NotNull e eVar, int i10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().subtract((z7.a) eVar.getCreator().fromInt(i10));
        }

        @NotNull
        public static <BigType extends z7.a> BigType plus(@NotNull e eVar, int i10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().add((z7.a) eVar.getCreator().fromInt(i10));
        }

        @NotNull
        public static <BigType extends z7.a> BigType rem(@NotNull e eVar, int i10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().remainder((z7.a) eVar.getCreator().fromInt(i10));
        }

        @NotNull
        public static <BigType extends z7.a> BigType times(@NotNull e eVar, int i10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().multiply((z7.a) eVar.getCreator().fromInt(i10));
        }

        @NotNull
        public static <BigType extends z7.a> BigType div(@NotNull e eVar, long j10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().divide((z7.a) eVar.getCreator().fromLong(j10));
        }

        @NotNull
        public static <BigType extends z7.a> BigType minus(@NotNull e eVar, long j10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().subtract((z7.a) eVar.getCreator().fromLong(j10));
        }

        @NotNull
        public static <BigType extends z7.a> BigType plus(@NotNull e eVar, long j10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().add((z7.a) eVar.getCreator().fromLong(j10));
        }

        @NotNull
        public static <BigType extends z7.a> BigType rem(@NotNull e eVar, long j10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().remainder((z7.a) eVar.getCreator().fromLong(j10));
        }

        @NotNull
        public static <BigType extends z7.a> BigType times(@NotNull e eVar, long j10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().multiply((z7.a) eVar.getCreator().fromLong(j10));
        }

        @NotNull
        public static <BigType extends z7.a> BigType div(@NotNull e eVar, short s10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().divide((z7.a) eVar.getCreator().fromShort(s10));
        }

        @NotNull
        public static <BigType extends z7.a> BigType minus(@NotNull e eVar, short s10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().subtract((z7.a) eVar.getCreator().fromShort(s10));
        }

        @NotNull
        public static <BigType extends z7.a> BigType plus(@NotNull e eVar, short s10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().add((z7.a) eVar.getCreator().fromShort(s10));
        }

        @NotNull
        public static <BigType extends z7.a> BigType rem(@NotNull e eVar, short s10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().remainder((z7.a) eVar.getCreator().fromShort(s10));
        }

        @NotNull
        public static <BigType extends z7.a> BigType times(@NotNull e eVar, short s10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().multiply((z7.a) eVar.getCreator().fromShort(s10));
        }

        @NotNull
        public static <BigType extends z7.a> BigType div(@NotNull e eVar, byte b10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().divide((z7.a) eVar.getCreator().fromByte(b10));
        }

        @NotNull
        public static <BigType extends z7.a> BigType minus(@NotNull e eVar, byte b10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().subtract((z7.a) eVar.getCreator().fromByte(b10));
        }

        @NotNull
        public static <BigType extends z7.a> BigType plus(@NotNull e eVar, byte b10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().add((z7.a) eVar.getCreator().fromByte(b10));
        }

        @NotNull
        public static <BigType extends z7.a> BigType rem(@NotNull e eVar, byte b10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().remainder((z7.a) eVar.getCreator().fromByte(b10));
        }

        @NotNull
        public static <BigType extends z7.a> BigType times(@NotNull e eVar, byte b10) {
            Intrinsics.checkNotNullParameter(eVar, "this");
            return (BigType) eVar.getInstance().multiply((z7.a) eVar.getCreator().fromByte(b10));
        }
    }

    @NotNull
    z7.a div(byte b10);

    @NotNull
    z7.a div(int i10);

    @NotNull
    z7.a div(long j10);

    @NotNull
    z7.a div(@NotNull z7.a aVar);

    @NotNull
    z7.a div(short s10);

    @NotNull
    a.InterfaceC0717a getCreator();

    @NotNull
    z7.a getInstance();

    @NotNull
    z7.a minus(byte b10);

    @NotNull
    z7.a minus(int i10);

    @NotNull
    z7.a minus(long j10);

    @NotNull
    z7.a minus(@NotNull z7.a aVar);

    @NotNull
    z7.a minus(short s10);

    @NotNull
    z7.a plus(byte b10);

    @NotNull
    z7.a plus(int i10);

    @NotNull
    z7.a plus(long j10);

    @NotNull
    z7.a plus(@NotNull z7.a aVar);

    @NotNull
    z7.a plus(short s10);

    @NotNull
    z7.a rem(byte b10);

    @NotNull
    z7.a rem(int i10);

    @NotNull
    z7.a rem(long j10);

    @NotNull
    z7.a rem(@NotNull z7.a aVar);

    @NotNull
    z7.a rem(short s10);

    @NotNull
    z7.a times(byte b10);

    @NotNull
    z7.a times(int i10);

    @NotNull
    z7.a times(long j10);

    @NotNull
    z7.a times(@NotNull z7.a aVar);

    @NotNull
    z7.a times(short s10);
}
