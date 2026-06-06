package p203;

import androidx.constraintlayout.core.widgets.analyzer.AbstractC2157;
import androidx.constraintlayout.core.widgets.analyzer.C2156;
import java.util.ArrayList;

/* JADX INFO: renamed from: 飘花落叶言子苏兰楪哲世.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7881 extends C7874 {

    /* JADX INFO: renamed from: 飘花落叶言子苏兰世楪哲, reason: contains not printable characters */
    public C7874[] f21846 = new C7874[4];

    /* JADX INFO: renamed from: 飘花落叶言子苏兰世哲楪, reason: contains not printable characters */
    public int f21845 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public final void m13266(int i, C2156 c2156, ArrayList arrayList) {
        for (int i2 = 0; i2 < this.f21845; i2++) {
            C7874 c7874 = this.f21846[i2];
            ArrayList arrayList2 = c2156.f6373;
            if (!arrayList2.contains(c7874)) {
                arrayList2.add(c7874);
            }
        }
        for (int i3 = 0; i3 < this.f21845; i3++) {
            AbstractC2157.m3902(this.f21846[i3], i, arrayList, c2156);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲 */
    public void mo13259() {
    }
}
