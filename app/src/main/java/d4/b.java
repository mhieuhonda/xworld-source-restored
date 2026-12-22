package d4;

import android.view.KeyEvent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KeyEvent f24020a;

    public /* synthetic */ b(KeyEvent keyEvent) {
        this.f24020a = keyEvent;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ b m4668boximpl(KeyEvent keyEvent) {
        return new b(keyEvent);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4670equalsimpl(KeyEvent keyEvent, Object obj) {
        return (obj instanceof b) && Intrinsics.areEqual(keyEvent, ((b) obj).m4674unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4671equalsimpl0(KeyEvent keyEvent, KeyEvent keyEvent2) {
        return Intrinsics.areEqual(keyEvent, keyEvent2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4672hashCodeimpl(KeyEvent keyEvent) {
        return keyEvent.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4673toStringimpl(KeyEvent keyEvent) {
        return "KeyEvent(nativeKeyEvent=" + keyEvent + ')';
    }

    public boolean equals(Object obj) {
        return m4670equalsimpl(this.f24020a, obj);
    }

    @NotNull
    public final KeyEvent getNativeKeyEvent() {
        return this.f24020a;
    }

    public int hashCode() {
        return m4672hashCodeimpl(this.f24020a);
    }

    public String toString() {
        return m4673toStringimpl(this.f24020a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ KeyEvent m4674unboximpl() {
        return this.f24020a;
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static KeyEvent m4669constructorimpl(@NotNull KeyEvent keyEvent) {
        return keyEvent;
    }
}
