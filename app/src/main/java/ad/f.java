package ad;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.collections.f0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface f {
    @NotNull
    List<Annotation> getAnnotations();

    @NotNull
    List<Annotation> getElementAnnotations(int i10);

    @NotNull
    f getElementDescriptor(int i10);

    int getElementIndex(@NotNull String str);

    @NotNull
    String getElementName(int i10);

    int getElementsCount();

    @NotNull
    n getKind();

    @NotNull
    String getSerialName();

    boolean isElementOptional(int i10);

    boolean isInline();

    boolean isNullable();

    public static final class a {
        @NotNull
        public static List<Annotation> getAnnotations(@NotNull f fVar) {
            return f0.emptyList();
        }

        public static boolean isInline(@NotNull f fVar) {
            return false;
        }

        public static boolean isNullable(@NotNull f fVar) {
            return false;
        }

        public static /* synthetic */ void getAnnotations$annotations() {
        }

        public static /* synthetic */ void getElementsCount$annotations() {
        }

        public static /* synthetic */ void getKind$annotations() {
        }

        public static /* synthetic */ void getSerialName$annotations() {
        }

        public static /* synthetic */ void isNullable$annotations() {
        }
    }
}
