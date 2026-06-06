package p310;

import android.graphics.Typeface;
import p161.AbstractC7637;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言楪苏哲兰世子.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8661 extends AbstractC7637 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final /* synthetic */ AbstractC9121 f24404;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final /* synthetic */ C8659 f24405;

    public C8661(C8659 c8659, AbstractC9121 abstractC9121) {
        this.f24405 = c8659;
        this.f24404 = abstractC9121;
    }

    @Override // p161.AbstractC7637
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final void mo734(int i) {
        this.f24405.f24390 = true;
        this.f24404.mo7193(i);
    }

    @Override // p161.AbstractC7637
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final void mo735(Typeface typeface) {
        C8659 c8659 = this.f24405;
        Typeface typefaceCreate = Typeface.create(typeface, c8659.f24386);
        c8659.f24393 = typefaceCreate;
        c8659.f24390 = true;
        this.f24404.mo7192(typefaceCreate, false);
    }
}
