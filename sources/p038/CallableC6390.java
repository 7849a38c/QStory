package p038;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import p032.AbstractC6313;
import p032.C6312;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CallableC6390 implements Callable {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ Object f17538;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C6412 f17539;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f17540;

    public /* synthetic */ CallableC6390(C6412 c6412, Object obj, int i) {
        this.f17540 = i;
        this.f17539 = c6412;
        this.f17538 = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f17540;
        Class cls = Integer.TYPE;
        Class cls2 = Long.TYPE;
        Object obj = this.f17538;
        C6412 c6412 = this.f17539;
        switch (i) {
            case 0:
                C6312 c6312M11821 = C6312.m11821(obj.getClass());
                c6312M11821.f17407.f3617 = AbstractC3056.m6668(-3540515309018697395L);
                Object objM11823 = c6312M11821.m11823(obj, new Object[0]);
                long jLongValue = ((Long) AbstractC6313.m11826(cls2, AbstractC3056.m6668(-3540511538037411507L), objM11823)).longValue();
                ArrayList arrayList = (ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), objM11823);
                StringBuilder sb = new StringBuilder();
                for (Object obj2 : arrayList) {
                    if (((Integer) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540515197349547699L), obj2)).intValue() == 1) {
                        sb.append((String) XposedHelpers.callMethod(XposedHelpers.callMethod(obj2, AbstractC3056.m6668(-3540515145809940147L), new Object[0]), AbstractC3056.m6668(-3540513432117989043L), new Object[0]));
                    }
                }
                c6412.m11928(jLongValue, sb.toString());
                break;
            default:
                long jLongValue2 = ((Long) AbstractC6313.m11826(cls2, AbstractC3056.m6668(-3540511538037411507L), obj)).longValue();
                ArrayList arrayList2 = (ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), obj);
                StringBuilder sb2 = new StringBuilder();
                for (Object obj3 : arrayList2) {
                    if (((Integer) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540515197349547699L), obj3)).intValue() == 1) {
                        sb2.append((String) XposedHelpers.callMethod(XposedHelpers.callMethod(obj3, AbstractC3056.m6668(-3540515145809940147L), new Object[0]), AbstractC3056.m6668(-3540513432117989043L), new Object[0]));
                    }
                }
                c6412.m11928(jLongValue2, sb2.toString());
                break;
        }
        return null;
    }
}
