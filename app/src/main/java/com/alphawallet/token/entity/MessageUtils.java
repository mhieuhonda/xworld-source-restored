package com.alphawallet.token.entity;

import com.alphawallet.token.tools.Numeric;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.web3j.abi.datatypes.d;
import org.web3j.abi.datatypes.l;
import org.web3j.abi.datatypes.u;
import org.web3j.abi.datatypes.v;

/* JADX INFO: loaded from: classes3.dex */
public class MessageUtils {
    public static byte[] encodeParams(ProviderTypedData[] providerTypedDataArr) {
        StringBuilder sb2 = new StringBuilder();
        int length = providerTypedDataArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb2.append(providerTypedDataArr[i10].type);
            sb2.append(" ");
            sb2.append(providerTypedDataArr[i10].name);
        }
        return sb2.toString().getBytes();
    }

    public static byte[] encodeValues(ProviderTypedData[] providerTypedDataArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        EthereumWriteBuffer ethereumWriteBuffer = new EthereumWriteBuffer(byteArrayOutputStream);
        for (ProviderTypedData providerTypedData : providerTypedDataArr) {
            String str = providerTypedData.type;
            String str2 = (String) providerTypedData.value;
            if (str.equals("bytes")) {
                ethereumWriteBuffer.write(Numeric.hexStringToByteArray(str2));
            } else if (str.equals(v.TYPE_NAME)) {
                ethereumWriteBuffer.write(str2.getBytes());
            } else if (str.equals(d.TYPE_NAME)) {
                ethereumWriteBuffer.write(((Boolean) providerTypedData.value).booleanValue() ? 1 : 0);
            } else if (str.equals("address")) {
                ethereumWriteBuffer.writeAddress(str2);
            } else if (str.startsWith("bytes")) {
                int typeN = parseTypeN(str);
                if (typeN < 1 || typeN > 32) {
                    throw new NumberFormatException("Invalid bytes<N> width: " + typeN);
                }
                ethereumWriteBuffer.writeBytes(str2, typeN);
            } else if (str.startsWith(u.TYPE_NAME)) {
                int typeN2 = parseTypeN(str);
                if (typeN2 < 8 || typeN2 > 256) {
                    throw new NumberFormatException("Invalid uint<N> width: " + typeN2);
                }
                ethereumWriteBuffer.writeValue(str2, typeN2 / 8);
            } else {
                if (!str.startsWith(l.TYPE_NAME)) {
                    throw new NumberFormatException("Unsupported or invalid type: " + str);
                }
                int typeN3 = parseTypeN(str);
                if (typeN3 < 8 || typeN3 > 256) {
                    throw new NumberFormatException("Invalid uint<N> width: " + typeN3);
                }
                ethereumWriteBuffer.writeValue(str2, typeN3 / 8);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    private static int parseTypeN(String str) {
        String strGroup;
        Matcher matcher = Pattern.compile("^\\D+(\\d+)$").matcher(str);
        if (!matcher.find() || (strGroup = matcher.group(1)) == null || strGroup.length() <= 0) {
            return 256;
        }
        return Integer.parseInt(strGroup);
    }
}
