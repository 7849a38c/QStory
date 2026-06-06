package p230;

import java.util.ArrayDeque;
import p285.C8384;

/* JADX INFO: renamed from: 飘花落叶言楪世子苏兰哲.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8045 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ArrayDeque f22221;

    public C8045(int i) {
        switch (i) {
            case 1:
                this.f22221 = new ArrayDeque(0);
                break;
            default:
                this.f22221 = new ArrayDeque();
                break;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public synchronized void m13499(C8384 c8384) {
        c8384.f23244 = null;
        c8384.f23243 = null;
        this.f22221.offer(c8384);
    }
}
