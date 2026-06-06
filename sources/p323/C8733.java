package p323;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.AbstractC2484;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3061;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.davemorrissey.labs.subscaleview.R;
import java.io.File;
import p035.AbstractC6336;
import p217.AbstractC7964;
import p315.C8668;
import p324.C8741;

/* JADX INFO: renamed from: 飘花落叶言苏世兰楪哲子.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8733 extends AbstractC7964 {
    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世 */
    public final AbstractC2484 mo13415(Context context, ViewGroup viewGroup, int i) {
        AbstractC3056.m6668(-3540495801277238963L);
        AbstractC3056.m6668(-3540420970062040755L);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.item_sticker_image, viewGroup, false);
        AbstractC3056.m6668(-3540553907889786547L);
        viewInflate.getClass();
        return new C8668(viewInflate);
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final void mo13417(AbstractC2484 abstractC2484, int i, Object obj) {
        C8668 c8668 = (C8668) abstractC2484;
        C8741 c8741 = (C8741) obj;
        AbstractC3056.m6668(-3540420957177138867L);
        if (c8741 == null) {
            return;
        }
        ((C3061) ComponentCallbacks2C3057.m6720(AbstractC6336.f17458).m6754(new File(c8741.f24647)).m6554()).m6744((ImageView) c8668.m14340(R.id.iv_sticker_img));
    }
}
