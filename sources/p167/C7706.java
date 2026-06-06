package p167;

import androidx.compose.animation.core.C0325;
import java.util.concurrent.ThreadPoolExecutor;
import p251.AbstractC8170;

/* JADX INFO: renamed from: 飘花落叶言子哲苏兰楪世.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7706 extends AbstractC8170 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final /* synthetic */ ThreadPoolExecutor f20916;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ AbstractC8170 f20917;

    public C7706(AbstractC8170 abstractC8170, ThreadPoolExecutor threadPoolExecutor) {
        this.f20917 = abstractC8170;
        this.f20916 = threadPoolExecutor;
    }

    @Override // p251.AbstractC8170
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲 */
    public final void mo12948(C0325 c0325) {
        ThreadPoolExecutor threadPoolExecutor = this.f20916;
        try {
            this.f20917.mo12948(c0325);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // p251.AbstractC8170
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰 */
    public final void mo12949(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f20916;
        try {
            this.f20917.mo12949(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
