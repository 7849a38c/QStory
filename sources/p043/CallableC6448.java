package p043;

import com.bumptech.glide.AbstractC3056;
import java.util.concurrent.Callable;
import p010.AbstractC6151;
import p010.AbstractC6153;
import p288.C8415;

/* JADX INFO: renamed from: 飘花落叶言世哲苏楪兰子.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC6448 implements Callable {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ Object f17692;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f17693;

    public /* synthetic */ CallableC6448(Object obj, int i) {
        this.f17693 = i;
        this.f17692 = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f17693) {
            case 0:
                AbstractC6153.m11569(this.f17692);
                AbstractC6151.m11561(AbstractC3056.m6668(-3540489569279692467L));
                return null;
            default:
                synchronized (((C8415) this.f17692)) {
                    try {
                        C8415 c8415 = (C8415) this.f17692;
                        if (c8415.f23304 != null) {
                            c8415.m13963();
                            if (((C8415) this.f17692).m13968()) {
                                ((C8415) this.f17692).m13964();
                                ((C8415) this.f17692).f23299 = 0;
                            }
                        }
                    } finally {
                    }
                }
                return null;
        }
    }
}
