package p166;

import android.text.InputFilter;
import android.widget.TextView;
import p053.AbstractC6557;
import p167.C7708;

/* JADX INFO: renamed from: 飘花落叶言子哲苏兰世楪.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7681 extends AbstractC6557 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7674 f20869;

    public C7681(TextView textView) {
        this.f20869 = new C7674(textView);
    }

    @Override // p053.AbstractC6557
    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏 */
    public final void mo12044(boolean z) {
        if (C7708.m12966()) {
            this.f20869.mo12044(z);
        }
    }

    @Override // p053.AbstractC6557
    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪 */
    public final void mo12045(boolean z) {
        boolean zM12966 = C7708.m12966();
        C7674 c7674 = this.f20869;
        if (zM12966) {
            c7674.mo12045(z);
        } else {
            c7674.f20855 = z;
        }
    }

    @Override // p053.AbstractC6557
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏 */
    public final InputFilter[] mo12046(InputFilter[] inputFilterArr) {
        return !C7708.m12966() ? inputFilterArr : this.f20869.mo12046(inputFilterArr);
    }
}
