package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.descriptors.s0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface p {

    public interface a {
        void visit(kotlin.reflect.jvm.internal.impl.name.f fVar, Object obj);

        a visitAnnotation(kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.name.b bVar);

        b visitArray(kotlin.reflect.jvm.internal.impl.name.f fVar);

        void visitClassLiteral(kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar2);

        void visitEnd();

        void visitEnum(kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar2);
    }

    public interface b {
        void visit(Object obj);

        a visitAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar);

        void visitClassLiteral(@NotNull kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar);

        void visitEnd();

        void visitEnum(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar);
    }

    public interface c {
        a visitAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull s0 s0Var);

        void visitEnd();
    }

    public interface d {
        c visitField(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull String str, Object obj);

        e visitMethod(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull String str);
    }

    public interface e extends c {
        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.p.c
        /* synthetic */ a visitAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull s0 s0Var);

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.p.c
        /* synthetic */ void visitEnd();

        a visitParameterAnnotation(int i10, @NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull s0 s0Var);
    }

    @NotNull
    KotlinClassHeader getClassHeader();

    @NotNull
    kotlin.reflect.jvm.internal.impl.name.b getClassId();

    @NotNull
    String getLocation();

    void loadClassAnnotations(@NotNull c cVar, byte[] bArr);

    void visitMembers(@NotNull d dVar, byte[] bArr);
}
