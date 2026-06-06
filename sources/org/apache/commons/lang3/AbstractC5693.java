package org.apache.commons.lang3;

import java.io.IOException;
import java.io.StringWriter;
import java.io.UncheckedIOException;
import p371.AbstractC8963;
import p371.AbstractC8965;
import p371.C8961;
import p371.C8962;
import p371.C8966;
import p371.C8967;

/* JADX INFO: renamed from: org.apache.commons.lang3.飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5693 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C8966 f15627;

    static {
        C8961 c8961 = new C8961(new String[]{"\"", "\\\""}, new String[]{"\\", "\\\\"});
        String[][] strArr = AbstractC8963.f25201;
        AbstractC8965[] abstractC8965Arr = {new C8961((String[][]) strArr.clone())};
        AbstractC8965[] abstractC8965Arr2 = new AbstractC8965[2];
        abstractC8965Arr2[0] = c8961;
        System.arraycopy(abstractC8965Arr, 0, abstractC8965Arr2, 1, 1);
        C8966 c8966 = new C8966(abstractC8965Arr2);
        AbstractC8965[] abstractC8965Arr3 = {new C8962(0)};
        AbstractC8965[] abstractC8965Arr4 = new AbstractC8965[2];
        abstractC8965Arr4[0] = c8966;
        System.arraycopy(abstractC8965Arr3, 0, abstractC8965Arr4, 1, 1);
        f15627 = new C8966(new AbstractC8965[]{new C8961(new String[]{"\"", "\\\""}, new String[]{"\\", "\\\\"}, new String[]{"/", "\\/"}), new C8961((String[][]) strArr.clone()), new C8962(0)});
        String[][] strArr2 = AbstractC8963.f25194;
        C8961 c89612 = new C8961((String[][]) strArr2.clone());
        String[][] strArr3 = AbstractC8963.f25200;
        C8961 c89613 = new C8961((String[][]) strArr2.clone());
        String[][] strArr4 = AbstractC8963.f25198;
        new C8966(new AbstractC8965[]{new C8967(0), new C8967(1), new C8961((String[][]) AbstractC8963.f25202.clone()), new C8961(new String[]{"\\\\", "\\"}, new String[]{"\\\"", "\""}, new String[]{"\\'", "'"}, new String[]{"\\", ""})});
        String[][] strArr5 = AbstractC8963.f25193;
        C8961 c89614 = new C8961((String[][]) strArr5.clone());
        String[][] strArr6 = AbstractC8963.f25197;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final String m10999(String str) {
        C8966 c8966 = f15627;
        c8966.getClass();
        if (str == null) {
            return null;
        }
        try {
            StringWriter stringWriter = new StringWriter(str.length() * 2);
            int length = str.length();
            int iCharCount = 0;
            while (iCharCount < length) {
                int iMo11002 = c8966.mo11002(str, iCharCount, stringWriter);
                if (iMo11002 == 0) {
                    char cCharAt = str.charAt(iCharCount);
                    stringWriter.write(cCharAt);
                    int i = iCharCount + 1;
                    if (Character.isHighSurrogate(cCharAt) && i < length) {
                        char cCharAt2 = str.charAt(i);
                        if (Character.isLowSurrogate(cCharAt2)) {
                            stringWriter.write(cCharAt2);
                            iCharCount += 2;
                        }
                    }
                    iCharCount = i;
                } else {
                    for (int i2 = 0; i2 < iMo11002; i2++) {
                        iCharCount += Character.charCount(Character.codePointAt(str, iCharCount));
                    }
                }
            }
            return stringWriter.toString();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
