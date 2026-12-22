package uniffi.yttrium;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.g0;
import kotlin.collections.q1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.r;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.FfiConverterRustBuffer;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\u00020\u000f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, d2 = {"Luniffi/yttrium/FfiConverterSequenceTypeAssetType;", "Luniffi/yttrium/FfiConverterRustBuffer;", "", "Luniffi/yttrium/AssetType;", "<init>", "()V", "Ljava/nio/ByteBuffer;", "buf", "read", "(Ljava/nio/ByteBuffer;)Ljava/util/List;", "value", "Lkotlin/r;", "allocationSize-I7RO_PI", "(Ljava/util/List;)J", "allocationSize", "", "write", "(Ljava/util/List;Ljava/nio/ByteBuffer;)V", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nyttrium.kt\nKotlin\n*S Kotlin\n*F\n+ 1 yttrium.kt\nuniffi/yttrium/FfiConverterSequenceTypeAssetType\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,5441:1\n1549#2:5442\n1620#2,3:5443\n32#3,2:5446\n*S KotlinDebug\n*F\n+ 1 yttrium.kt\nuniffi/yttrium/FfiConverterSequenceTypeAssetType\n*L\n4972#1:5442\n4972#1:5443,3\n4978#1:5446,2\n*E\n"})
public final class FfiConverterSequenceTypeAssetType implements FfiConverterRustBuffer<List<? extends AssetType>> {

    @NotNull
    public static final FfiConverterSequenceTypeAssetType INSTANCE = new FfiConverterSequenceTypeAssetType();

    private FfiConverterSequenceTypeAssetType() {
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI, reason: not valid java name and merged with bridge method [inline-methods] */
    public long mo6638allocationSizeI7RO_PI(@NotNull List<? extends AssetType> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        List<? extends AssetType> list = value;
        ArrayList arrayList = new ArrayList(g0.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(r.m4996boximpl(FfiConverterTypeAssetType.INSTANCE.mo6638allocationSizeI7RO_PI((AssetType) it.next())));
        }
        return r.m4997constructorimpl(4 + q1.sumOfULong(arrayList));
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public List<AssetType> liftFromRustBuffer(@NotNull RustBuffer.ByValue byValue) {
        return (List) FfiConverterRustBuffer.DefaultImpls.liftFromRustBuffer(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public RustBuffer.ByValue lowerIntoRustBuffer(@NotNull List<? extends AssetType> list) {
        return FfiConverterRustBuffer.DefaultImpls.lowerIntoRustBuffer(this, list);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public List<AssetType> read(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        int i10 = buf.getInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(FfiConverterTypeAssetType.INSTANCE.read(buf));
        }
        return arrayList;
    }

    @Override // uniffi.yttrium.FfiConverter
    public void write(@NotNull List<? extends AssetType> value, @NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(buf, "buf");
        buf.putInt(value.size());
        Iterator<? extends AssetType> it = value.iterator();
        while (it.hasNext()) {
            FfiConverterTypeAssetType.INSTANCE.write(it.next(), buf);
        }
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer
    @NotNull
    /* JADX INFO: renamed from: lift */
    public List<? extends AssetType> lift2(@NotNull RustBuffer.ByValue byValue) {
        return (List) FfiConverterRustBuffer.DefaultImpls.lift(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer, uniffi.yttrium.FfiConverter
    @NotNull
    /* JADX INFO: renamed from: lower, reason: merged with bridge method [inline-methods] */
    public RustBuffer.ByValue lower2(@NotNull List<? extends AssetType> list) {
        return FfiConverterRustBuffer.DefaultImpls.lower(this, list);
    }
}
