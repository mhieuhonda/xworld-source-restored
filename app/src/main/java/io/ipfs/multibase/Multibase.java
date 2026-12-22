package io.ipfs.multibase;

import io.ipfs.multibase.binary.Base32;
import io.ipfs.multibase.binary.Base64;
import java.util.Map;
import java.util.TreeMap;
import kotlinx.serialization.json.internal.b;

/* JADX INFO: loaded from: classes6.dex */
public class Multibase {

    /* JADX INFO: renamed from: io.ipfs.multibase.Multibase$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$ipfs$multibase$Multibase$Base;

        static {
            int[] iArr = new int[Base.values().length];
            $SwitchMap$io$ipfs$multibase$Multibase$Base = iArr;
            try {
                iArr[Base.Base58BTC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$ipfs$multibase$Multibase$Base[Base.Base16.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$ipfs$multibase$Multibase$Base[Base.Base16Upper.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$ipfs$multibase$Multibase$Base[Base.Base32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$ipfs$multibase$Multibase$Base[Base.Base32Pad.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$ipfs$multibase$Multibase$Base[Base.Base32PadUpper.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$ipfs$multibase$Multibase$Base[Base.Base32Upper.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$io$ipfs$multibase$Multibase$Base[Base.Base32Hex.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$io$ipfs$multibase$Multibase$Base[Base.Base32HexPad.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$io$ipfs$multibase$Multibase$Base[Base.Base32HexPadUpper.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$io$ipfs$multibase$Multibase$Base[Base.Base32HexUpper.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$io$ipfs$multibase$Multibase$Base[Base.Base36.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$io$ipfs$multibase$Multibase$Base[Base.Base36Upper.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$io$ipfs$multibase$Multibase$Base[Base.Base64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$io$ipfs$multibase$Multibase$Base[Base.Base64Url.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$io$ipfs$multibase$Multibase$Base[Base.Base64Pad.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$io$ipfs$multibase$Multibase$Base[Base.Base64UrlPad.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public enum Base {
        Base1('1'),
        Base2('0'),
        Base8('7'),
        Base10('9'),
        Base16('f'),
        Base16Upper('F'),
        Base32('b'),
        Base32Upper('B'),
        Base32Pad('c'),
        Base32PadUpper('C'),
        Base32Hex('v'),
        Base32HexUpper('V'),
        Base32HexPad('t'),
        Base32HexPadUpper('T'),
        Base36('k'),
        Base36Upper('K'),
        Base58BTC('z'),
        Base58Flickr('Z'),
        Base64('m'),
        Base64Url(b.UNICODE_ESC),
        Base64Pad('M'),
        Base64UrlPad('U');

        private static Map<Character, Base> lookup = new TreeMap();
        public char prefix;

        static {
            for (Base base : values()) {
                lookup.put(Character.valueOf(base.prefix), base);
            }
        }

        Base(char c10) {
            this.prefix = c10;
        }

        public static Base lookup(char c10) {
            if (lookup.containsKey(Character.valueOf(c10))) {
                return lookup.get(Character.valueOf(c10));
            }
            throw new IllegalStateException("Unknown Multibase type: " + c10);
        }
    }

    public static byte[] decode(String str) {
        Base baseEncoding = encoding(str);
        String strSubstring = str.substring(1);
        switch (AnonymousClass1.$SwitchMap$io$ipfs$multibase$Multibase$Base[baseEncoding.ordinal()]) {
            case 1:
                return Base58.decode(strSubstring);
            case 2:
                return Base16.decode(strSubstring);
            case 3:
                return Base16.decode(strSubstring.toLowerCase());
            case 4:
            case 5:
                return new Base32().decode(strSubstring);
            case 6:
            case 7:
                return new Base32().decode(strSubstring.toLowerCase());
            case 8:
            case 9:
                return new Base32(true).decode(strSubstring);
            case 10:
            case 11:
                return new Base32(true).decode(strSubstring.toLowerCase());
            case 12:
                return Base36.decode(strSubstring);
            case 13:
                return Base36.decode(strSubstring.toLowerCase());
            case 14:
            case 15:
            case 16:
            case 17:
                return Base64.decodeBase64(strSubstring);
            default:
                throw new IllegalStateException("Unsupported base encoding: " + baseEncoding.name());
        }
    }

    public static String encode(Base base, byte[] bArr) {
        switch (AnonymousClass1.$SwitchMap$io$ipfs$multibase$Multibase$Base[base.ordinal()]) {
            case 1:
                return base.prefix + Base58.encode(bArr);
            case 2:
                return base.prefix + Base16.encode(bArr);
            case 3:
                return base.prefix + Base16.encode(bArr).toUpperCase();
            case 4:
                return base.prefix + new String(new Base32().encode(bArr)).toLowerCase().replaceAll("=", "");
            case 5:
                return base.prefix + new String(new Base32().encode(bArr)).toLowerCase();
            case 6:
                return base.prefix + new String(new Base32().encode(bArr));
            case 7:
                return base.prefix + new String(new Base32().encode(bArr)).replaceAll("=", "");
            case 8:
                return base.prefix + new String(new Base32(true).encode(bArr)).toLowerCase().replaceAll("=", "");
            case 9:
                return base.prefix + new String(new Base32(true).encode(bArr)).toLowerCase();
            case 10:
                return base.prefix + new String(new Base32(true).encode(bArr));
            case 11:
                return base.prefix + new String(new Base32(true).encode(bArr)).replaceAll("=", "");
            case 12:
                return base.prefix + Base36.encode(bArr);
            case 13:
                return base.prefix + Base36.encode(bArr).toUpperCase();
            case 14:
                return base.prefix + Base64.encodeBase64String(bArr).replaceAll("=", "");
            case 15:
                return base.prefix + Base64.encodeBase64URLSafeString(bArr).replaceAll("=", "");
            case 16:
                return base.prefix + Base64.encodeBase64String(bArr);
            case 17:
                return base.prefix + Base64.encodeBase64String(bArr).replaceAll("\\+", "-").replaceAll("/", "_");
            default:
                throw new IllegalStateException("Unsupported base encoding: " + base.name());
        }
    }

    public static Base encoding(String str) {
        return Base.lookup(str.charAt(0));
    }
}
