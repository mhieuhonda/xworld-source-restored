package kotlinx.serialization.json.internal;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class JsonTreeReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f32679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f32681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32682d;

    public JsonTreeReader(@NotNull dd.e configuration, @NotNull a lexer) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        this.f32679a = lexer;
        this.f32680b = configuration.isLenient();
        this.f32681c = configuration.getAllowTrailingComma();
    }

    public final dd.g a() {
        byte bConsumeNextToken = this.f32679a.consumeNextToken();
        if (this.f32679a.peekNextToken() == 4) {
            a.fail$default(this.f32679a, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        ArrayList arrayList = new ArrayList();
        while (this.f32679a.canConsumeValue()) {
            arrayList.add(read());
            bConsumeNextToken = this.f32679a.consumeNextToken();
            if (bConsumeNextToken != 4) {
                a aVar = this.f32679a;
                boolean z10 = bConsumeNextToken == 9;
                int i10 = aVar.currentPosition;
                if (!z10) {
                    a.fail$default(aVar, "Expected end of the array or comma", i10, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        if (bConsumeNextToken == 8) {
            this.f32679a.consumeNextToken((byte) 9);
        } else if (bConsumeNextToken == 4) {
            if (!this.f32681c) {
                y.invalidTrailingComma(this.f32679a, "array");
                throw new KotlinNothingValueException();
            }
            this.f32679a.consumeNextToken((byte) 9);
        }
        return new dd.b(arrayList);
    }

    public final dd.g b() {
        return (dd.g) kotlin.b.invoke(new kotlin.a(new JsonTreeReader$readDeepRecursive$1(this, null)), Unit.INSTANCE);
    }

    public final dd.g c() {
        byte bConsumeNextToken = this.f32679a.consumeNextToken((byte) 6);
        if (this.f32679a.peekNextToken() == 4) {
            a.fail$default(this.f32679a, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (true) {
            if (!this.f32679a.canConsumeValue()) {
                break;
            }
            String strConsumeStringLenient = this.f32680b ? this.f32679a.consumeStringLenient() : this.f32679a.consumeString();
            this.f32679a.consumeNextToken((byte) 5);
            linkedHashMap.put(strConsumeStringLenient, read());
            bConsumeNextToken = this.f32679a.consumeNextToken();
            if (bConsumeNextToken != 4) {
                if (bConsumeNextToken != 7) {
                    a.fail$default(this.f32679a, "Expected end of the object or comma", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        if (bConsumeNextToken == 6) {
            this.f32679a.consumeNextToken((byte) 7);
        } else if (bConsumeNextToken == 4) {
            if (!this.f32681c) {
                y.invalidTrailingComma$default(this.f32679a, null, 1, null);
                throw new KotlinNothingValueException();
            }
            this.f32679a.consumeNextToken((byte) 7);
        }
        return new dd.a0(linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0096 -> B:27:0x00a0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(kotlin.c r20, kotlin.coroutines.e r21) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.JsonTreeReader.d(kotlin.c, kotlin.coroutines.e):java.lang.Object");
    }

    public final dd.c0 e(boolean z10) {
        String strConsumeStringLenient = (this.f32680b || !z10) ? this.f32679a.consumeStringLenient() : this.f32679a.consumeString();
        return (z10 || !Intrinsics.areEqual(strConsumeStringLenient, b.NULL)) ? new dd.t(strConsumeStringLenient, z10, null, 4, null) : dd.x.INSTANCE;
    }

    @NotNull
    public final dd.g read() {
        byte bPeekNextToken = this.f32679a.peekNextToken();
        if (bPeekNextToken == 1) {
            return e(true);
        }
        if (bPeekNextToken == 0) {
            return e(false);
        }
        if (bPeekNextToken == 6) {
            int i10 = this.f32682d + 1;
            this.f32682d = i10;
            this.f32682d--;
            return i10 == 200 ? b() : c();
        }
        if (bPeekNextToken == 8) {
            return a();
        }
        a.fail$default(this.f32679a, "Cannot read Json element because of unexpected " + b.tokenDescription(bPeekNextToken), 0, null, 6, null);
        throw new KotlinNothingValueException();
    }
}
