package p310;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言楪苏哲兰世子.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8660 extends AbstractC9121 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final /* synthetic */ C8659 f24400;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ AbstractC9121 f24401;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Context f24402;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ TextPaint f24403;

    public C8660(C8659 c8659, Context context, TextPaint textPaint, AbstractC9121 abstractC9121) {
        this.f24400 = c8659;
        this.f24402 = context;
        this.f24403 = textPaint;
        this.f24401 = abstractC9121;
    }

    @Override // p392.AbstractC9121
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲 */
    public final void mo7192(Typeface typeface, boolean z) {
        this.f24400.m14332(this.f24402, this.f24403, typeface);
        this.f24401.mo7192(typeface, z);
    }

    @Override // p392.AbstractC9121
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世 */
    public final void mo7193(int i) {
        this.f24401.mo7193(i);
    }
}
