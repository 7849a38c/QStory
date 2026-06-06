package p319;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC2450;
import androidx.recyclerview.widget.AbstractC2484;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3061;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.bumptech.glide.load.resource.bitmap.C3036;
import com.bumptech.glide.load.resource.bitmap.C3041;
import com.davemorrissey.labs.subscaleview.R;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.AbstractC4394;
import lin.xposed.hook.view.main.itemview.ViewOnClickListenerC5561;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲子楪.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8702 extends AbstractC2450 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public String f24545;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C8699 f24546;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final List f24547;

    public C8702(List list, String str, C8699 c8699) {
        AbstractC3056.m6668(-3540431157724466867L);
        list.getClass();
        AbstractC3056.m6668(-3540563472781954739L);
        str.getClass();
        AbstractC3056.m6668(-3540563434127249075L);
        this.f24547 = list;
        this.f24546 = c8699;
        this.f24545 = str;
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final int mo4784() {
        return this.f24547.size();
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰 */
    public final AbstractC2484 mo4788(int i, ViewGroup viewGroup) {
        AbstractC3056.m6668(-3540420970062040755L);
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_cover_select, viewGroup, false);
        viewInflate.getClass();
        return new C8701(viewInflate);
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo4795(AbstractC2484 abstractC2484, int i) {
        C8701 c8701 = (C8701) abstractC2484;
        AbstractC3056.m6668(-3540420957177138867L);
        File file = (File) this.f24547.get(i);
        C3061 c3061M6754 = ComponentCallbacks2C3057.m6720(c8701.itemView.getContext()).m6754(file);
        c3061M6754.getClass();
        ((C3061) c3061M6754.m6563(C3036.f9665, new C3041())).m6744(c8701.f24544);
        c8701.f24543.setVisibility(AbstractC4394.m8917(file.getName(), this.f24545) ? 0 : 8);
        c8701.itemView.setOnClickListener(new ViewOnClickListenerC5561(this, 11, file));
    }
}
