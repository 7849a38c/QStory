package p015;

import androidx.compose.runtime.internal.C1245;
import androidx.compose.ui.graphics.vector.C1562;
import com.bumptech.glide.AbstractC3055;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC4394;
import p017.AbstractC6230;
import p017.C6234;
import p253.AbstractC8186;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰楪子苏哲.飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6195 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public C6207 f16949;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final AbstractC3055 f16950;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final AbstractC6203 f16951;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C6221 f16952;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f16953;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C6219 f16954;

    public C6195(C1245 c1245) {
        c1245.getClass();
        C6219 c6219 = (C6219) c1245.f3619;
        if (c6219 == null) {
            C5880.m11233("url == null");
            throw null;
        }
        this.f16954 = c6219;
        this.f16953 = (String) c1245.f3620;
        this.f16952 = ((C1562) c1245.f3617).m2828();
        this.f16951 = (AbstractC6203) c1245.f3616;
        this.f16950 = (AbstractC3055) c1245.f3618;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append("Request{method=");
        sb.append(this.f16953);
        sb.append(", url=");
        sb.append(this.f16954);
        C6221 c6221 = this.f16952;
        if (c6221.size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (Object obj : c6221) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC8186.m13661();
                    throw null;
                }
                Pair pair = (Pair) obj;
                String str = (String) pair.component1();
                String str2 = (String) pair.component2();
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                if (AbstractC6230.m11698(str)) {
                    str2 = "██";
                }
                sb.append(str2);
                i = i2;
            }
            sb.append(']');
        }
        C6234 c6234 = C6234.f17187;
        AbstractC3055 abstractC3055 = this.f16950;
        if (!AbstractC4394.m8917(abstractC3055, c6234)) {
            sb.append(", tags=");
            sb.append(abstractC3055);
        }
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C1245 m11644() {
        C1245 c1245 = new C1245(false);
        c1245.f3619 = this.f16954;
        c1245.f3620 = this.f16953;
        c1245.f3616 = this.f16951;
        c1245.f3618 = this.f16950;
        c1245.f3617 = this.f16952.m11678();
        return c1245;
    }
}
