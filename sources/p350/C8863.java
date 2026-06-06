package p350;

import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: renamed from: 飘花落叶言苏哲子楪世兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8863 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ CountDownLatch f24974;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ Ref$ObjectRef f24975;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f24976;

    public /* synthetic */ C8863(Ref$ObjectRef ref$ObjectRef, CountDownLatch countDownLatch, int i) {
        this.f24976 = i;
        this.f24975 = ref$ObjectRef;
        this.f24974 = countDownLatch;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, 飘花落叶言苏哲子楪世兰.飘花落叶言子楪世苏哲兰] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, 飘花落叶言苏哲子楪世兰.飘花落叶言子楪世苏哲兰] */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m14511(int i, String str, ArrayList arrayList) {
        int i2 = this.f24976;
        CountDownLatch countDownLatch = this.f24974;
        Ref$ObjectRef ref$ObjectRef = this.f24975;
        AbstractC3056.m6668(-3540567892303302323L);
        AbstractC3056.m6668(-3540642551719808691L);
        switch (i2) {
            case 0:
                ref$ObjectRef.element = new C8864(i, str, arrayList);
                countDownLatch.countDown();
                break;
            default:
                ref$ObjectRef.element = new C8864(i, str, arrayList);
                countDownLatch.countDown();
                break;
        }
    }
}
