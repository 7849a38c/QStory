package p320;

import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import java.util.HashSet;
import lin.xposed.hook.util.qq.QQEnvTool;
import p007.AbstractC6133;
import p010.AbstractC6154;
import p346.C8845;
import p391.C9111;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲楪子.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC8710 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C8709 f24574;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f24575;

    public /* synthetic */ RunnableC8710(C8709 c8709, int i) {
        this.f24575 = i;
        this.f24574 = c8709;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f24575;
        C8709 c8709 = this.f24574;
        switch (i) {
            case 0:
                C9111 c9111 = c8709.f24573;
                ArrayList<String> arrayListM14641 = c9111.m14641(String.class, AbstractC3056.m6668(-3540414342927503027L));
                if (!arrayListM14641.isEmpty()) {
                    HashSet hashSet = new HashSet(c9111.m14641(String.class, AbstractC3056.m6668(-3540414652165148339L)));
                    ArrayList arrayList = new ArrayList(hashSet);
                    for (String str : arrayListM14641) {
                        if (!hashSet.contains(str)) {
                            C8845.m14479(str, QQEnvTool.getCurrentUin());
                            arrayList.add(str);
                        }
                    }
                    c9111.m14638(arrayList, AbstractC3056.m6668(-3540414652165148339L));
                    break;
                }
                break;
            default:
                C9111 c91112 = c8709.f24573;
                ArrayList<String> arrayListM146412 = c91112.m14641(String.class, AbstractC3056.m6668(-3540414342927503027L));
                if (!arrayListM146412.isEmpty()) {
                    c91112.m14638(new ArrayList(), AbstractC3056.m6668(-3540414652165148339L));
                    for (String str2 : arrayListM146412) {
                        int i2 = 0;
                        boolean z = false;
                        while (i2 < 5 && !z) {
                            try {
                                C8845.m14479(str2, QQEnvTool.getCurrentUin());
                                z = true;
                            } catch (Exception e) {
                                i2++;
                                if (i2 < 5) {
                                    try {
                                        Thread.sleep((long) (Math.pow(2.0d, i2) * 1000.0d));
                                    } catch (InterruptedException unused) {
                                        Thread.currentThread().interrupt();
                                    }
                                } else {
                                    AbstractC6154.m11574(AbstractC3056.m6668(-3540416172583571123L), AbstractC6133.m11557(-3540414793899069107L, new StringBuilder(), str2), e, true);
                                }
                            }
                        }
                    }
                    c91112.m14638(new ArrayList(arrayListM146412), AbstractC3056.m6668(-3540414652165148339L));
                    break;
                }
                break;
        }
    }
}
