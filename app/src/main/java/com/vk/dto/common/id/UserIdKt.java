package com.vk.dto.common.id;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.g0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class UserIdKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Function0 f23608a = new Function0<Unit>() { // from class: com.vk.dto.common.id.UserIdKt$legacyObserver$1
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }
    };

    @NotNull
    public static final UserId abs(@NotNull UserId userId) {
        Intrinsics.checkNotNullParameter(userId, "<this>");
        return userId.copy(Math.abs(userId.getValue()));
    }

    public static final boolean isGroupId(@NotNull UserId userId) {
        Intrinsics.checkNotNullParameter(userId, "<this>");
        return userId.getValue() < 0;
    }

    public static final boolean isReal(@NotNull UserId userId) {
        Intrinsics.checkNotNullParameter(userId, "<this>");
        return userId.getValue() != 0;
    }

    public static final boolean isUserId(@NotNull UserId userId) {
        Intrinsics.checkNotNullParameter(userId, "<this>");
        return userId.getValue() > 0;
    }

    public static final int legacyValue(@NotNull UserId userId) {
        Intrinsics.checkNotNullParameter(userId, "<this>");
        f23608a.invoke();
        return (int) userId.getValue();
    }

    @NotNull
    public static final List<Integer> mapLegacyValues(@NotNull List<UserId> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        f23608a.invoke();
        List<UserId> list2 = list;
        ArrayList arrayList = new ArrayList(g0.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(legacyValue((UserId) it.next())));
        }
        return arrayList;
    }

    @NotNull
    public static final UserId negative(@NotNull UserId userId) {
        Intrinsics.checkNotNullParameter(userId, "<this>");
        return userId.copy(-userId.getValue());
    }

    @NotNull
    public static final UserId toLegacyUserId(int i10) {
        f23608a.invoke();
        return new UserId(i10);
    }

    @NotNull
    public static final UserId toUserId(long j10) {
        return new UserId(j10);
    }

    @NotNull
    public static final UserId unaryMinus(@NotNull UserId userId) {
        Intrinsics.checkNotNullParameter(userId, "<this>");
        return negative(userId);
    }
}
