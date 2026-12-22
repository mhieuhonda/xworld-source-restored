package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class r extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dd.a f32742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32743c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(@NotNull w writer, @NotNull dd.a json) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(json, "json");
        this.f32742b = json;
    }

    @Override // kotlinx.serialization.json.internal.m
    public void indent() {
        setWritingFirst(true);
        this.f32743c++;
    }

    @Override // kotlinx.serialization.json.internal.m
    public void nextItem() {
        setWritingFirst(false);
        print(he.f.LINE_SEPARATOR_UNIX);
        int i10 = this.f32743c;
        for (int i11 = 0; i11 < i10; i11++) {
            print(this.f32742b.getConfiguration().getPrettyPrintIndent());
        }
    }

    @Override // kotlinx.serialization.json.internal.m
    public void nextItemIfNotFirst() {
        if (getWritingFirst()) {
            setWritingFirst(false);
        } else {
            nextItem();
        }
    }

    @Override // kotlinx.serialization.json.internal.m
    public void space() {
        print(org.apache.http.message.r.SP);
    }

    @Override // kotlinx.serialization.json.internal.m
    public void unIndent() {
        this.f32743c--;
    }
}
