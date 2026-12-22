package androidx.compose.ui.text.android;

import java.text.CharacterIterator;
import kotlin.jvm.internal.CharCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements CharacterIterator {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f10291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10294d;

    public g(@NotNull CharSequence charSequence, int i10, int i11) {
        this.f10291a = charSequence;
        this.f10292b = i10;
        this.f10293c = i11;
        this.f10294d = i10;
    }

    @Override // java.text.CharacterIterator
    @NotNull
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public char current() {
        int i10 = this.f10294d;
        return i10 == this.f10293c ? CharCompanionObject.MAX_VALUE : this.f10291a.charAt(i10);
    }

    @Override // java.text.CharacterIterator
    public char first() {
        this.f10294d = this.f10292b;
        return current();
    }

    @Override // java.text.CharacterIterator
    public int getBeginIndex() {
        return this.f10292b;
    }

    @Override // java.text.CharacterIterator
    public int getEndIndex() {
        return this.f10293c;
    }

    @Override // java.text.CharacterIterator
    public int getIndex() {
        return this.f10294d;
    }

    @Override // java.text.CharacterIterator
    public char last() {
        int i10 = this.f10292b;
        int i11 = this.f10293c;
        if (i10 == i11) {
            this.f10294d = i11;
            return CharCompanionObject.MAX_VALUE;
        }
        int i12 = i11 - 1;
        this.f10294d = i12;
        return this.f10291a.charAt(i12);
    }

    @Override // java.text.CharacterIterator
    public char next() {
        int i10 = this.f10294d + 1;
        this.f10294d = i10;
        int i11 = this.f10293c;
        if (i10 < i11) {
            return this.f10291a.charAt(i10);
        }
        this.f10294d = i11;
        return CharCompanionObject.MAX_VALUE;
    }

    @Override // java.text.CharacterIterator
    public char previous() {
        int i10 = this.f10294d;
        if (i10 <= this.f10292b) {
            return CharCompanionObject.MAX_VALUE;
        }
        int i11 = i10 - 1;
        this.f10294d = i11;
        return this.f10291a.charAt(i11);
    }

    @Override // java.text.CharacterIterator
    public char setIndex(int i10) {
        int i11 = this.f10292b;
        if (i10 > this.f10293c || i11 > i10) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f10294d = i10;
        return current();
    }
}
