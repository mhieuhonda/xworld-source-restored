package com.google.zxing.common;

/* JADX INFO: loaded from: classes5.dex */
public interface ECIInput {
    char charAt(int i10);

    int getECIValue(int i10);

    boolean haveNCharacters(int i10, int i11);

    boolean isECI(int i10);

    int length();

    CharSequence subSequence(int i10, int i11);
}
