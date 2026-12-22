package s3;

import java.util.List;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface d extends List, b, KMappedMarker {

    public static final class a extends kotlin.collections.d implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f45464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f45465b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f45466c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f45467d;

        public a(@NotNull d dVar, int i10, int i11) {
            this.f45464a = dVar;
            this.f45465b = i10;
            this.f45466c = i11;
            x3.d.checkRangeIndexes$runtime_release(i10, i11, dVar.size());
            this.f45467d = i11 - i10;
        }

        @Override // kotlin.collections.d, java.util.List
        public Object get(int i10) {
            x3.d.checkElementIndex$runtime_release(i10, this.f45467d);
            return this.f45464a.get(this.f45465b + i10);
        }

        @Override // kotlin.collections.d, kotlin.collections.b
        public int getSize() {
            return this.f45467d;
        }

        @Override // kotlin.collections.d, java.util.List, s3.i, s3.d
        @NotNull
        public d subList(int i10, int i11) {
            x3.d.checkRangeIndexes$runtime_release(i10, i11, this.f45467d);
            d dVar = this.f45464a;
            int i12 = this.f45465b;
            return new a(dVar, i10 + i12, i12 + i11);
        }
    }

    @Override // s3.d
    /* bridge */ /* synthetic */ List subList(int i10, int i11);

    @Override // java.util.List
    @NotNull
    d subList(int i10, int i11);
}
