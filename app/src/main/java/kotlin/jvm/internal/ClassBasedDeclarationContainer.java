package kotlin.jvm.internal;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.reflect.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lkotlin/jvm/internal/ClassBasedDeclarationContainer;", "Lkotlin/reflect/g;", "Ljava/lang/Class;", "getJClass", "()Ljava/lang/Class;", "jClass", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ClassBasedDeclarationContainer extends g {
    @NotNull
    Class<?> getJClass();

    @Override // kotlin.reflect.g
    @NotNull
    /* synthetic */ Collection getMembers();
}
