package p274;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.davemorrissey.labs.subscaleview.R;
import p225.AbstractC7997;

/* JADX INFO: renamed from: 飘花落叶言楪哲苏世子兰.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8347 extends AbstractC7997 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final /* synthetic */ String f23028;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ View f23029;

    public C8347(String str, View view) {
        this.f23029 = view;
        this.f23028 = str;
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo6728(Object obj) {
        Drawable drawable = (Drawable) obj;
        View view = this.f23029;
        if (((String) view.getTag(R.id.action_container)).equals(this.f23028)) {
            view.setBackground(drawable);
        }
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo6735(Drawable drawable) {
    }
}
