package p236;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.text.AbstractC5137;

/* JADX INFO: renamed from: 飘花落叶言楪兰世哲子苏.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8118 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final double f22420;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final List f22421;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f22422;

    public C8118(String str, List list) {
        Double d;
        Object next;
        String str2;
        Double dM10122;
        str.getClass();
        list.getClass();
        this.f22422 = str;
        this.f22421 = list;
        Iterator it = list.iterator();
        while (true) {
            d = null;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (AbstractC4394.m8917(((C8115) next).f22417, "q")) {
                    break;
                }
            }
        }
        C8115 c8115 = (C8115) next;
        double dDoubleValue = 1.0d;
        if (c8115 != null && (str2 = c8115.f22416) != null && (dM10122 = AbstractC5137.m10122(str2)) != null) {
            double dDoubleValue2 = dM10122.doubleValue();
            if (0.0d <= dDoubleValue2 && dDoubleValue2 <= 1.0d) {
                d = dM10122;
            }
            if (d != null) {
                dDoubleValue = d.doubleValue();
            }
        }
        this.f22420 = dDoubleValue;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8118)) {
            return false;
        }
        C8118 c8118 = (C8118) obj;
        return AbstractC4394.m8917(this.f22422, c8118.f22422) && AbstractC4394.m8917(this.f22421, c8118.f22421);
    }

    public final int hashCode() {
        return this.f22421.hashCode() + (this.f22422.hashCode() * 31);
    }

    public final String toString() {
        return "HeaderValue(value=" + this.f22422 + ", params=" + this.f22421 + ')';
    }

    public C8118(String str) {
        this(str, EmptyList.INSTANCE);
    }
}
