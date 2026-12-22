package com.fasterxml.jackson.core.format;

import com.fasterxml.jackson.core.JsonFactory;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public interface b {
    boolean hasMoreBytes() throws IOException;

    byte nextByte() throws IOException;

    void reset();

    public static class a implements b {
        protected final byte[] _buffer;
        protected int _bufferedEnd;
        protected final int _bufferedStart;
        protected final InputStream _in;
        protected int _ptr;

        public a(InputStream inputStream, byte[] bArr) {
            this._in = inputStream;
            this._buffer = bArr;
            this._bufferedStart = 0;
            this._ptr = 0;
            this._bufferedEnd = 0;
        }

        public com.fasterxml.jackson.core.format.a createMatcher(JsonFactory jsonFactory, MatchStrength matchStrength) {
            InputStream inputStream = this._in;
            byte[] bArr = this._buffer;
            int i10 = this._bufferedStart;
            return new com.fasterxml.jackson.core.format.a(inputStream, bArr, i10, this._bufferedEnd - i10, jsonFactory, matchStrength);
        }

        @Override // com.fasterxml.jackson.core.format.b
        public boolean hasMoreBytes() throws IOException {
            int i10;
            int i11 = this._ptr;
            if (i11 < this._bufferedEnd) {
                return true;
            }
            InputStream inputStream = this._in;
            if (inputStream == null) {
                return false;
            }
            byte[] bArr = this._buffer;
            int length = bArr.length - i11;
            if (length < 1 || (i10 = inputStream.read(bArr, i11, length)) <= 0) {
                return false;
            }
            this._bufferedEnd += i10;
            return true;
        }

        @Override // com.fasterxml.jackson.core.format.b
        public byte nextByte() throws IOException {
            if (this._ptr < this._bufferedEnd || hasMoreBytes()) {
                byte[] bArr = this._buffer;
                int i10 = this._ptr;
                this._ptr = i10 + 1;
                return bArr[i10];
            }
            throw new EOFException("Failed auto-detect: could not read more than " + this._ptr + " bytes (max buffer size: " + this._buffer.length + ")");
        }

        @Override // com.fasterxml.jackson.core.format.b
        public void reset() {
            this._ptr = this._bufferedStart;
        }

        public a(byte[] bArr) {
            this(bArr, 0, bArr.length);
        }

        public a(byte[] bArr, int i10, int i11) {
            this._in = null;
            this._buffer = bArr;
            this._ptr = i10;
            this._bufferedStart = i10;
            this._bufferedEnd = i10 + i11;
        }
    }
}
