package p319;

import android.widget.LinearLayout;
import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import top.suzhelan.qstory.hook.item.stickerpanel.StickerPanelSettingsConfig$SortMode;
import top.suzhelan.qstory.ui.views.CustomMaterialCheckBox;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲子楪.飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8687 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final StickerPanelSettingsConfig$SortMode f24496;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final CustomMaterialCheckBox f24497;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final LinearLayout f24498;

    public C8687(LinearLayout linearLayout, CustomMaterialCheckBox customMaterialCheckBox, StickerPanelSettingsConfig$SortMode stickerPanelSettingsConfig$SortMode) {
        AbstractC3056.m6668(-3540562149932027571L);
        AbstractC3056.m6668(-3540562132752158387L);
        AbstractC3056.m6668(-3540559607311388339L);
        stickerPanelSettingsConfig$SortMode.getClass();
        this.f24498 = linearLayout;
        this.f24497 = customMaterialCheckBox;
        this.f24496 = stickerPanelSettingsConfig$SortMode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8687)) {
            return false;
        }
        C8687 c8687 = (C8687) obj;
        return AbstractC4394.m8917(this.f24498, c8687.f24498) && AbstractC4394.m8917(this.f24497, c8687.f24497) && this.f24496 == c8687.f24496;
    }

    public final int hashCode() {
        return this.f24496.hashCode() + ((this.f24497.hashCode() + (this.f24498.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return AbstractC3056.m6668(-3540562661033135795L) + this.f24498 + AbstractC3056.m6668(-3540562588018691763L) + this.f24497 + AbstractC3056.m6668(-3540562536479084211L) + this.f24496 + ')';
    }
}
