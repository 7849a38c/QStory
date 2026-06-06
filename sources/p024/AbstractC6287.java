package p024;

import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3064;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p007.AbstractC6133;
import p026.AbstractC6292;
import p029.AbstractC6299;
import p035.AbstractC6336;
import p391.C9111;

/* JADX INFO: renamed from: 飘花落叶言世哲兰楪苏子.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6287 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final LinkedHashMap f17373 = new LinkedHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final AtomicBoolean f17372 = new AtomicBoolean();

    static {
        try {
            for (AbstractC6292 abstractC6292 : AbstractC3064.m6762()) {
                f17373.put(abstractC6292.getClass(), abstractC6292);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static boolean m11796() {
        AtomicBoolean atomicBoolean = f17372;
        if (atomicBoolean.get()) {
            return atomicBoolean.get();
        }
        C9111 c9111 = AbstractC6286.f17369;
        StringBuilder sb = new StringBuilder();
        AbstractC6133.m11531(sb, AbstractC6299.f17383, -3540486348054220467L);
        sb.append(AbstractC6336.f17460);
        boolean zEquals = sb.toString().equals(c9111.m14639(AbstractC3056.m6668(-3540440104141344435L), AbstractC3056.m6668(-3540498958078201523L)));
        atomicBoolean.set(zEquals);
        return zEquals;
    }
}
