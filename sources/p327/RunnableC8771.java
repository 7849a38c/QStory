package p327;

import com.bumptech.glide.AbstractC3056;
import java.io.File;
import java.util.Arrays;
import java.util.Date;
import p010.AbstractC6151;
import p010.AbstractC6154;
import p391.C9111;

/* JADX INFO: renamed from: 飘花落叶言苏世哲子兰楪.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC8771 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C8770 f24714;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f24715;

    public /* synthetic */ RunnableC8771(C8770 c8770, int i) {
        this.f24715 = i;
        this.f24714 = c8770;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f24715;
        C8770 c8770 = this.f24714;
        switch (i) {
            case 0:
                String str = C8770.f24708;
                try {
                    try {
                        boolean z = c8770.f24713;
                        C9111 c9111 = c8770.f24712;
                        if (!z) {
                            c8770.f24713 = true;
                            String str2 = c8770.f24711.format(new Date());
                            AbstractC3056.m6668(-3540421077436223155L);
                            str2.getClass();
                            String strM14639 = c9111.m14639(AbstractC3056.m6668(-3540600894832004787L), AbstractC3056.m6668(-3540498958078201523L));
                            try {
                                C8770.m14435();
                                if (!str2.equals(strM14639)) {
                                    C8770.m14436();
                                    c8770.m14440();
                                    c9111.m14638(str2, AbstractC3056.m6668(-3540600894832004787L));
                                }
                            } catch (Exception e) {
                                AbstractC6154.m11574(AbstractC3056.m6668(-3540600370845994675L), AbstractC3056.m6668(-3540599172550119091L), e, true);
                            }
                        }
                        break;
                    } catch (Exception e2) {
                        AbstractC6154.m11574(AbstractC3056.m6668(-3540600370845994675L), AbstractC3056.m6668(-3540599151075282611L), e2, true);
                        break;
                    }
                    return;
                } finally {
                    c8770.f24713 = false;
                }
            default:
                try {
                    C8770.m14435();
                    C8770.m14436();
                    File fileM14440 = c8770.m14440();
                    String str3 = String.format(AbstractC3056.m6668(-3540601015091089075L), Arrays.copyOf(new Object[]{fileM14440.getName(), C8770.m14438(fileM14440.length())}, 2));
                    AbstractC3056.m6668(-3540421077436223155L);
                    AbstractC6151.m11561(str3);
                    return;
                } catch (Exception e3) {
                    String str4 = AbstractC3056.m6668(-3540600924896775859L) + e3.getMessage();
                    AbstractC6154.m11574(AbstractC3056.m6668(-3540600370845994675L), str4, e3, true);
                    AbstractC6151.m11561(str4);
                    return;
                }
        }
    }
}
