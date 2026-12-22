package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f8339a;

    public /* synthetic */ u2(k kVar) {
        this.f8339a = kVar;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ u2 m2195boximpl(k kVar) {
        return new u2(kVar);
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <T> k m2196constructorimpl(@NotNull k kVar) {
        return kVar;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2197equalsimpl(k kVar, Object obj) {
        return (obj instanceof u2) && Intrinsics.areEqual(kVar, ((u2) obj).m2202unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2198equalsimpl0(k kVar, k kVar2) {
        return Intrinsics.areEqual(kVar, kVar2);
    }

    public static /* synthetic */ void getComposer$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2199hashCodeimpl(k kVar) {
        return kVar.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2200toStringimpl(k kVar) {
        return "SkippableUpdater(composer=" + kVar + ')';
    }

    /* JADX INFO: renamed from: update-impl, reason: not valid java name */
    public static final void m2201updateimpl(k kVar, @NotNull Function1<? super Updater, Unit> function1) {
        kVar.startReplaceableGroup(509942095);
        function1.invoke(Updater.m2064boximpl(Updater.m2065constructorimpl(kVar)));
        kVar.endReplaceableGroup();
    }

    public boolean equals(Object obj) {
        return m2197equalsimpl(this.f8339a, obj);
    }

    public int hashCode() {
        return m2199hashCodeimpl(this.f8339a);
    }

    public String toString() {
        return m2200toStringimpl(this.f8339a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ k m2202unboximpl() {
        return this.f8339a;
    }
}
