package p248;

import androidx.compose.ui.semantics.C1934;
import com.android.dx.io.Opcodes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC4335;
import kotlin.collections.AbstractC4343;
import p247.AbstractC8152;
import p253.AbstractC8186;
import p263.AbstractC8252;
import p263.C8251;

/* JADX INFO: renamed from: 飘花落叶言楪兰子世苏哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8153 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public HashMap f22493;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public ArrayList f22494;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public ArrayList f22495;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public C8251 f22496;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8251 f22497;

    public C8153(C8251 c8251) {
        this.f22497 = c8251;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8153) && this.f22497.equals(((C8153) obj).f22497);
    }

    public final int hashCode() {
        return this.f22497.f22856;
    }

    public final String toString() {
        return "TemperatureCache(input=" + this.f22497 + ")";
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C8251 m13569() {
        return (C8251) m13572().get(m13572().size() - 1);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final Map m13570() {
        HashMap map = this.f22493;
        if (map != null) {
            return map;
        }
        ArrayList<C8251> arrayList = new ArrayList(m13573());
        arrayList.add(this.f22497);
        HashMap map2 = new HashMap();
        for (C8251 c8251 : arrayList) {
            c8251.getClass();
            int i = c8251.f22856;
            double dM13566 = AbstractC8152.m13566((i >> 16) & Opcodes.CONST_METHOD_TYPE);
            double dM135662 = AbstractC8152.m13566((i >> 8) & Opcodes.CONST_METHOD_TYPE);
            double dM135663 = AbstractC8152.m13566(i & Opcodes.CONST_METHOD_TYPE);
            double[][] dArr = AbstractC8152.f22492;
            double[] dArr2 = dArr[0];
            double d = (dArr2[2] * dM135663) + (dArr2[1] * dM135662) + (dArr2[0] * dM13566);
            double[] dArr3 = dArr[1];
            double d2 = (dArr3[2] * dM135663) + (dArr3[1] * dM135662) + (dArr3[0] * dM13566);
            double[] dArr4 = dArr[2];
            double d3 = (dArr4[2] * dM135663) + (dArr4[1] * dM135662) + (dArr4[0] * dM13566);
            double[] dArr5 = AbstractC8152.f22491;
            double d4 = d / dArr5[0];
            double d5 = d2 / dArr5[1];
            double d6 = d3 / dArr5[2];
            double dM13567 = AbstractC8152.m13567(d4);
            double dM135672 = AbstractC8152.m13567(d5);
            double[] dArr6 = {(116.0d * dM135672) - 16.0d, (dM13567 - dM135672) * 500.0d, (dM135672 - AbstractC8152.m13567(d6)) * 200.0d};
            double dAtan2 = (Math.atan2(dArr6[2], dArr6[1]) * 57.29577951308232d) % 360.0d;
            if (dAtan2 < 0.0d) {
                dAtan2 += 360.0d;
            }
            double dPow = Math.pow(Math.hypot(dArr6[1], dArr6[2]), 1.07d) * 0.02d;
            double d7 = (dAtan2 - 50.0d) % 360.0d;
            if (d7 < 0.0d) {
                d7 += 360.0d;
            }
            map2.put(c8251, Double.valueOf((Math.cos(d7 * 0.017453292519943295d) * dPow) - 0.5d));
        }
        this.f22493 = map2;
        return map2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final double m13571(C8251 c8251) {
        c8251.getClass();
        Object obj = ((HashMap) m13570()).get(m13569());
        obj.getClass();
        double dDoubleValue = ((Number) obj).doubleValue();
        Object obj2 = ((HashMap) m13570()).get(m13574());
        obj2.getClass();
        double dDoubleValue2 = dDoubleValue - ((Number) obj2).doubleValue();
        Object obj3 = ((HashMap) m13570()).get(c8251);
        obj3.getClass();
        double dDoubleValue3 = ((Number) obj3).doubleValue();
        Object obj4 = ((HashMap) m13570()).get(m13574());
        obj4.getClass();
        double dDoubleValue4 = dDoubleValue3 - ((Number) obj4).doubleValue();
        if (dDoubleValue2 == 0.0d) {
            return 0.5d;
        }
        return dDoubleValue4 / dDoubleValue2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final List m13572() {
        ArrayList arrayList = this.f22495;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(m13573());
        arrayList2.add(this.f22497);
        AbstractC4335.m8776(arrayList2, new C1934(this, 3));
        this.f22495 = arrayList2;
        return arrayList2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final List m13573() {
        ArrayList arrayList = this.f22494;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (double d = 0.0d; d <= 360.0d; d += 1.0d) {
            C8251 c8251 = this.f22497;
            arrayList2.add(AbstractC8252.m13804(d, c8251.f22854, c8251.f22853));
        }
        List listM13659 = AbstractC8186.m13659(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = listM13659.iterator();
        while (it.hasNext()) {
            AbstractC4343.m8794((Iterable) it.next(), arrayList3);
        }
        this.f22494 = arrayList3;
        return arrayList3;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8251 m13574() {
        return (C8251) m13572().get(0);
    }
}
