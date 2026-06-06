package p341;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC2484;
import com.davemorrissey.labs.subscaleview.R;
import p052.InterfaceC6554;
import p053.AbstractC6557;
import p217.AbstractC7964;
import p315.C8668;
import p385.C9087;
import top.suzhelan.sticker.sdk.presenter.C5976;

/* JADX INFO: renamed from: 飘花落叶言苏哲世子兰楪.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8812 extends AbstractC7964 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public InterfaceC6554 f24797;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final /* synthetic */ int f24798 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public InterfaceC6554 f24799;

    public C8812(C9087 c9087, C9087 c90872) {
        this.f24799 = c9087;
        this.f24797 = c90872;
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世 */
    public final AbstractC2484 mo13415(Context context, ViewGroup viewGroup, int i) {
        switch (this.f24798) {
            case 0:
                View viewInflate = AbstractC6557.m12029(context).inflate(R.layout.item_online_sticker, viewGroup, false);
                viewInflate.getClass();
                return new C8668(viewInflate);
            default:
                View viewInflate2 = AbstractC6557.m12029(context).inflate(R.layout.item_message, viewGroup, false);
                viewInflate2.getClass();
                return new C8668(viewInflate2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x013f  */
    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo13417(androidx.recyclerview.widget.AbstractC2484 r20, int r21, java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p341.C8812.mo13417(androidx.recyclerview.widget.飘花落叶言子哲楪苏世兰, int, java.lang.Object):void");
    }

    public C8812(C5976 c5976) {
        c5976.getClass();
    }
}
