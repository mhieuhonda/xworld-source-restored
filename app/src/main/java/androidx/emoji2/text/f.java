package androidx.emoji2.text;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.core.os.v;
import androidx.core.util.i;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import m5.j;
import m5.l;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.emoji2.text.flatbuffer.f f13754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[] f13755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f13756c = new a(1024);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Typeface f13757d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseArray f13758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public l f13759b;

        public a() {
            this(1);
        }

        public a a(int i10) {
            SparseArray sparseArray = this.f13758a;
            if (sparseArray == null) {
                return null;
            }
            return (a) sparseArray.get(i10);
        }

        public final l b() {
            return this.f13759b;
        }

        public void c(l lVar, int i10, int i11) {
            a aVarA = a(lVar.getCodepointAt(i10));
            if (aVarA == null) {
                aVarA = new a();
                this.f13758a.put(lVar.getCodepointAt(i10), aVarA);
            }
            if (i11 > i10) {
                aVarA.c(lVar, i10 + 1, i11);
            } else {
                aVarA.f13759b = lVar;
            }
        }

        public a(int i10) {
            this.f13758a = new SparseArray(i10);
        }
    }

    public f(Typeface typeface, androidx.emoji2.text.flatbuffer.f fVar) {
        this.f13757d = typeface;
        this.f13754a = fVar;
        this.f13755b = new char[fVar.listLength() * 2];
        a(fVar);
    }

    @NonNull
    public static f create(@NonNull Typeface typeface) {
        try {
            v.beginSection("EmojiCompat.MetadataRepo.create");
            return new f(typeface, new androidx.emoji2.text.flatbuffer.f());
        } finally {
            v.endSection();
        }
    }

    public final void a(androidx.emoji2.text.flatbuffer.f fVar) {
        int iListLength = fVar.listLength();
        for (int i10 = 0; i10 < iListLength; i10++) {
            l lVar = new l(this, i10);
            Character.toChars(lVar.getId(), this.f13755b, i10 * 2);
            e(lVar);
        }
    }

    public int b() {
        return this.f13754a.version();
    }

    public a c() {
        return this.f13756c;
    }

    public Typeface d() {
        return this.f13757d;
    }

    public void e(l lVar) {
        i.checkNotNull(lVar, "emoji metadata cannot be null");
        i.checkArgument(lVar.getCodepointsLength() > 0, "invalid metadata codepoint length");
        this.f13756c.c(lVar, 0, lVar.getCodepointsLength() - 1);
    }

    @NonNull
    public char[] getEmojiCharArray() {
        return this.f13755b;
    }

    @NonNull
    public androidx.emoji2.text.flatbuffer.f getMetadataList() {
        return this.f13754a;
    }

    @NonNull
    public static f create(@NonNull Typeface typeface, @NonNull InputStream inputStream) throws IOException {
        try {
            v.beginSection("EmojiCompat.MetadataRepo.create");
            return new f(typeface, j.c(inputStream));
        } finally {
            v.endSection();
        }
    }

    @NonNull
    public static f create(@NonNull Typeface typeface, @NonNull ByteBuffer byteBuffer) throws IOException {
        try {
            v.beginSection("EmojiCompat.MetadataRepo.create");
            return new f(typeface, j.d(byteBuffer));
        } finally {
            v.endSection();
        }
    }

    @NonNull
    public static f create(@NonNull AssetManager assetManager, @NonNull String str) throws IOException {
        try {
            v.beginSection("EmojiCompat.MetadataRepo.create");
            return new f(Typeface.createFromAsset(assetManager, str), j.b(assetManager, str));
        } finally {
            v.endSection();
        }
    }
}
