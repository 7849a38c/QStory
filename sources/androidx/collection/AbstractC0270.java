package androidx.collection;

import kotlin.collections.AbstractC4346;
import p251.C8173;

/* JADX INFO: renamed from: androidx.collection.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0270 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C0247 f975 = new C0247(0);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C0247 m834(int... iArr) {
        C0247 c0247 = new C0247(iArr.length);
        int i = c0247.f985;
        if (i < 0) {
            C8173.m13642("");
            return null;
        }
        if (iArr.length == 0) {
            return c0247;
        }
        c0247.m793(iArr.length + i);
        int[] iArr2 = c0247.f986;
        int i2 = c0247.f985;
        if (i != i2) {
            AbstractC4346.m8842(iArr.length + i, i, i2, iArr2, iArr2);
        }
        AbstractC4346.m8838(i, 0, 12, iArr, iArr2);
        c0247.f985 += iArr.length;
        return c0247;
    }
}
