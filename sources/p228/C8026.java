package p228;

import com.alibaba.fastjson2.C2928;
import java.util.ArrayDeque;

/* JADX INFO: renamed from: 飘花落叶言楪世子哲兰苏.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8026 extends C2928 {
    @Override // com.alibaba.fastjson2.C2928
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo6324(Object obj, Object obj2) {
        C8030 c8030 = (C8030) obj;
        c8030.getClass();
        ArrayDeque arrayDeque = C8030.f22185;
        synchronized (arrayDeque) {
            arrayDeque.offer(c8030);
        }
    }
}
