package p319;

import java.util.Iterator;
import java.util.List;
import lin.xposed.hook.view.main.itemview.ViewOnClickListenerC5561;
import top.suzhelan.qstory.hook.item.stickerpanel.StickerPanelSettingsConfig$SortMode;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲子楪.飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8689 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final void m14377(List list, StickerPanelSettingsConfig$SortMode stickerPanelSettingsConfig$SortMode) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C8687 c8687 = (C8687) it.next();
            if (c8687.f24496 == stickerPanelSettingsConfig$SortMode) {
                c8687.f24497.setCheckedImmediate(true);
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C8687 c86872 = (C8687) it2.next();
            c86872.f24497.setClickable(false);
            c86872.f24498.setOnClickListener(new ViewOnClickListenerC5561(list, 12, c86872));
        }
    }
}
