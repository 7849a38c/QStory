package p205;

import p053.AbstractC6557;
import p204.AbstractC7886;
import p204.InterfaceC7887;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言子苏哲世楪兰.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7891 {
    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏 */
    default float mo1322(float f) {
        return f / mo1246();
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪 */
    default float mo1323(int i) {
        return i / mo1246();
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪 */
    default long mo1324(float f) {
        return mo1330(mo1322(f));
    }

    /* JADX INFO: renamed from: 飘花落叶言子哲楪兰苏世 */
    default float mo1325(long j) {
        if (!C7896.m13305(C7894.m13303(j), 4294967296L)) {
            AbstractC7902.m13318("Only Sp can convert to Px");
        }
        return mo1334(mo1331(j));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    float mo1246();

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏 */
    default long mo1329(long j) {
        if (j != 9205357640488583168L) {
            return AbstractC6557.m12024(mo1322(Float.intBitsToFloat((int) (j >> 32))), mo1322(Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲 */
    default long mo1330(float f) {
        float[] fArr = AbstractC7886.f21859;
        if (mo1247() < 1.03f) {
            return AbstractC9121.m14665(f / mo1247(), 4294967296L);
        }
        InterfaceC7887 interfaceC7887M13275 = AbstractC7886.m13275(mo1247());
        return AbstractC9121.m14665(interfaceC7887M13275 != null ? interfaceC7887M13275.mo13273(f) : f / mo1247(), 4294967296L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世 */
    default float mo1331(long j) {
        if (!C7896.m13305(C7894.m13303(j), 4294967296L)) {
            AbstractC7902.m13318("Only Sp can convert to Px");
        }
        float[] fArr = AbstractC7886.f21859;
        if (mo1247() < 1.03f) {
            return mo1247() * C7894.m13302(j);
        }
        InterfaceC7887 interfaceC7887M13275 = AbstractC7886.m13275(mo1247());
        if (interfaceC7887M13275 != null) {
            return interfaceC7887M13275.mo13272(C7894.m13302(j));
        }
        return mo1247() * C7894.m13302(j);
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏兰哲世楪 */
    default long mo1332(long j) {
        if (j == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float fMo1334 = mo1334(C7898.m13312(j));
        float fMo13342 = mo1334(C7898.m13313(j));
        return (((long) Float.floatToRawIntBits(fMo1334)) << 32) | (((long) Float.floatToRawIntBits(fMo13342)) & 4294967295L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏哲兰楪世 */
    default int mo1333(float f) {
        float fMo1334 = mo1334(f);
        if (Float.isInfinite(fMo1334)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fMo1334);
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲 */
    float mo1247();

    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰哲世 */
    default float mo1334(float f) {
        return mo1246() * f;
    }
}
