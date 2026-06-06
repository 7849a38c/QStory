package com.alibaba.fastjson2.util;

/* JADX INFO: renamed from: com.alibaba.fastjson2.util.飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2819 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final String[] f8779;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final String[] f8780;

    static {
        String[] strArr = new String[128];
        for (char c = 0; c < 128; c = (char) (c + 1)) {
            strArr[c] = Character.toString(c);
        }
        f8780 = strArr;
        String[] strArr2 = new String[9025];
        for (char c2 = ' '; c2 <= '~'; c2 = (char) (c2 + 1)) {
            for (char c3 = ' '; c3 <= '~'; c3 = (char) (c3 + 1)) {
                strArr2[(c3 - ' ') + ((c2 - ' ') * 95)] = new String(new char[]{c2, c3});
            }
        }
        f8779 = strArr2;
    }
}
