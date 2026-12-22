package kotlin.reflect;

import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface d extends g, b, f {
    boolean equals(Object obj);

    @NotNull
    /* synthetic */ List getAnnotations();

    @NotNull
    Collection<h> getConstructors();

    @Override // kotlin.reflect.g
    @NotNull
    Collection<c> getMembers();

    @NotNull
    Collection<d> getNestedClasses();

    Object getObjectInstance();

    String getQualifiedName();

    @NotNull
    List<d> getSealedSubclasses();

    String getSimpleName();

    @NotNull
    List<q> getSupertypes();

    @NotNull
    List<r> getTypeParameters();

    KVisibility getVisibility();

    int hashCode();

    boolean isAbstract();

    boolean isCompanion();

    boolean isData();

    boolean isFinal();

    boolean isFun();

    boolean isInner();

    boolean isInstance(Object obj);

    boolean isOpen();

    boolean isSealed();

    boolean isValue();
}
