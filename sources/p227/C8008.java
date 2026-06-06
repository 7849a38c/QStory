package p227;

import com.bumptech.glide.load.data.C2969;
import java.util.ArrayDeque;
import p228.C8026;
import p228.C8030;
import p228.C8031;
import p228.C8032;
import p228.InterfaceC8028;
import p286.C8393;
import p286.C8394;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: 飘花落叶言楪世子兰苏哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8008 implements InterfaceC8028 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C8394 f22133 = C8394.m13946(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C5851 f22134;

    public C8008(C5851 c5851) {
        this.f22134 = c5851;
    }

    @Override // p228.InterfaceC8028
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final /* bridge */ /* synthetic */ boolean mo13461(Object obj) {
        return true;
    }

    @Override // p228.InterfaceC8028
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final C8031 mo13462(Object obj, int i, int i2, C8393 c8393) {
        C8032 c8032 = (C8032) obj;
        C5851 c5851 = this.f22134;
        if (c5851 != null) {
            C8026 c8026 = (C8026) c5851.f16007;
            C8030 c8030M13479 = C8030.m13479(c8032);
            Object objM6326 = c8026.m6326(c8030M13479);
            ArrayDeque arrayDeque = C8030.f22185;
            synchronized (arrayDeque) {
                arrayDeque.offer(c8030M13479);
            }
            C8032 c80322 = (C8032) objM6326;
            if (c80322 == null) {
                c8026.m6323(C8030.m13479(c8032), c8032);
            } else {
                c8032 = c80322;
            }
        }
        return new C8031(c8032, new C2969(c8032, ((Integer) c8393.m13945(f22133)).intValue()));
    }
}
