package p088;

import androidx.activity.AbstractC0053;
import androidx.appcompat.widget.C0191;
import kotlin.jvm.internal.AbstractC4395;
import kotlinx.serialization.json.internal.AbstractC5484;
import kotlinx.serialization.json.internal.AbstractC5506;
import p087.AbstractC7140;
import p087.C7084;
import p087.C7131;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲楪子.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7164 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C7084 f19141 = AbstractC7140.m12390("kotlinx.serialization.json.JsonUnquotedLiteral", C7131.f19093);

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final AbstractC7144 m12402(AbstractC7172 abstractC7172) {
        abstractC7172.getClass();
        AbstractC7144 abstractC7144 = abstractC7172 instanceof AbstractC7144 ? (AbstractC7144) abstractC7172 : null;
        if (abstractC7144 != null) {
            return abstractC7144;
        }
        m12405("JsonPrimitive", abstractC7172);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final C7148 m12403(AbstractC7172 abstractC7172) {
        abstractC7172.getClass();
        C7148 c7148 = abstractC7172 instanceof C7148 ? (C7148) abstractC7172 : null;
        if (c7148 != null) {
            return c7148;
        }
        m12405("JsonObject", abstractC7172);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final Boolean m12404(AbstractC7144 abstractC7144) {
        String strMo12397 = abstractC7144.mo12397();
        String[] strArr = AbstractC5484.f15164;
        strMo12397.getClass();
        if (strMo12397.equalsIgnoreCase("true")) {
            return Boolean.TRUE;
        }
        if (strMo12397.equalsIgnoreCase("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final void m12405(String str, AbstractC7172 abstractC7172) {
        throw new IllegalArgumentException("Element " + AbstractC4395.f12971.mo8927(abstractC7172.getClass()) + " is not a " + str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final AbstractC7144 m12406(String str) {
        return str == null ? C7159.INSTANCE : new C7157(str, true, null);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final AbstractC7144 m12407(Number number) {
        return number == null ? C7159.INSTANCE : new C7157(number, false, null);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final long m12408(AbstractC7144 abstractC7144) {
        C0191 c0191M10685 = AbstractC5506.m10685(AbstractC7155.f19129, abstractC7144.mo12397());
        String str = (String) c0191M10685.f752;
        long jM694 = c0191M10685.m694();
        if (c0191M10685.m690() == 10) {
            return jM694;
        }
        int i = c0191M10685.f750;
        int i2 = i > 0 ? i - 1 : i;
        C0191.m651(c0191M10685, AbstractC0053.m156("Expected input to contain a single valid number, but got '", (i == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' after it"), i2, null, 4);
        throw null;
    }
}
