package p310;

import android.graphics.Typeface;
import androidx.core.view.C2242;
import com.google.android.material.internal.C3149;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言楪苏哲兰世子.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8662 extends AbstractC9121 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public boolean f24406;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Typeface f24407;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C2242 f24408;

    public C8662(C2242 c2242, Typeface typeface) {
        this.f24407 = typeface;
        this.f24408 = c2242;
    }

    @Override // p392.AbstractC9121
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲 */
    public final void mo7192(Typeface typeface, boolean z) {
        if (this.f24406) {
            return;
        }
        C3149 c3149 = (C3149) this.f24408.f6536;
        if (c3149.m7182(typeface)) {
            c3149.m7184(false);
        }
    }

    @Override // p392.AbstractC9121
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世 */
    public final void mo7193(int i) {
        if (this.f24406) {
            return;
        }
        C3149 c3149 = (C3149) this.f24408.f6536;
        if (c3149.m7182(this.f24407)) {
            c3149.m7184(false);
        }
    }
}
