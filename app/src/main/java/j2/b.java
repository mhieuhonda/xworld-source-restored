package j2;

import androidx.camera.core.UseCase;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface b {

    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h2.b f29656a;

        public a(@NotNull h2.b resolvedFeatureGroup) {
            Intrinsics.checkNotNullParameter(resolvedFeatureGroup, "resolvedFeatureGroup");
            this.f29656a = resolvedFeatureGroup;
        }

        public static /* synthetic */ a copy$default(a aVar, h2.b bVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bVar = aVar.f29656a;
            }
            return aVar.copy(bVar);
        }

        @NotNull
        public final h2.b component1() {
            return this.f29656a;
        }

        @NotNull
        public final a copy(@NotNull h2.b resolvedFeatureGroup) {
            Intrinsics.checkNotNullParameter(resolvedFeatureGroup, "resolvedFeatureGroup");
            return new a(resolvedFeatureGroup);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f29656a, ((a) obj).f29656a);
        }

        @NotNull
        public final h2.b getResolvedFeatureGroup() {
            return this.f29656a;
        }

        public int hashCode() {
            return this.f29656a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Supported(resolvedFeatureGroup=" + this.f29656a + ')';
        }
    }

    /* JADX INFO: renamed from: j2.b$b, reason: collision with other inner class name */
    public static final class C0400b implements b {

        @NotNull
        public static final C0400b INSTANCE = new C0400b();
    }

    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UseCase f29657a;

        public c(@NotNull UseCase unsupportedUseCase) {
            Intrinsics.checkNotNullParameter(unsupportedUseCase, "unsupportedUseCase");
            this.f29657a = unsupportedUseCase;
        }

        public static /* synthetic */ c copy$default(c cVar, UseCase useCase, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                useCase = cVar.f29657a;
            }
            return cVar.copy(useCase);
        }

        @NotNull
        public final UseCase component1() {
            return this.f29657a;
        }

        @NotNull
        public final c copy(@NotNull UseCase unsupportedUseCase) {
            Intrinsics.checkNotNullParameter(unsupportedUseCase, "unsupportedUseCase");
            return new c(unsupportedUseCase);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.areEqual(this.f29657a, ((c) obj).f29657a);
        }

        @NotNull
        public final UseCase getUnsupportedUseCase() {
            return this.f29657a;
        }

        public int hashCode() {
            return this.f29657a.hashCode();
        }

        @NotNull
        public String toString() {
            return "UnsupportedUseCase(unsupportedUseCase=" + this.f29657a + ')';
        }
    }

    public static final class d implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f29658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g2.b f29659b;

        public d(@NotNull String requiredUseCases, @NotNull g2.b featureRequiring) {
            Intrinsics.checkNotNullParameter(requiredUseCases, "requiredUseCases");
            Intrinsics.checkNotNullParameter(featureRequiring, "featureRequiring");
            this.f29658a = requiredUseCases;
            this.f29659b = featureRequiring;
        }

        public static /* synthetic */ d copy$default(d dVar, String str, g2.b bVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = dVar.f29658a;
            }
            if ((i10 & 2) != 0) {
                bVar = dVar.f29659b;
            }
            return dVar.copy(str, bVar);
        }

        @NotNull
        public final String component1() {
            return this.f29658a;
        }

        @NotNull
        public final g2.b component2() {
            return this.f29659b;
        }

        @NotNull
        public final d copy(@NotNull String requiredUseCases, @NotNull g2.b featureRequiring) {
            Intrinsics.checkNotNullParameter(requiredUseCases, "requiredUseCases");
            Intrinsics.checkNotNullParameter(featureRequiring, "featureRequiring");
            return new d(requiredUseCases, featureRequiring);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.areEqual(this.f29658a, dVar.f29658a) && Intrinsics.areEqual(this.f29659b, dVar.f29659b);
        }

        @NotNull
        public final g2.b getFeatureRequiring() {
            return this.f29659b;
        }

        @NotNull
        public final String getRequiredUseCases() {
            return this.f29658a;
        }

        public int hashCode() {
            return (this.f29658a.hashCode() * 31) + this.f29659b.hashCode();
        }

        @NotNull
        public String toString() {
            return "UseCaseMissing(requiredUseCases=" + this.f29658a + ", featureRequiring=" + this.f29659b + ')';
        }
    }
}
