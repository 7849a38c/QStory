package p257;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.recyclerview.widget.C2492;
import com.google.android.material.chip.Chip;
import p301.C8610;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8216 extends ViewOutlineProvider {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ Object f22677;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f22678;

    public /* synthetic */ C8216(Object obj, int i) {
        this.f22678 = i;
        this.f22677 = obj;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int i = this.f22678;
        Object obj = this.f22677;
        switch (i) {
            case 0:
                int width = view.getWidth();
                float height = view.getHeight();
                float f = ((C8235) obj).f22744.f22773;
                outline.setRoundRect(0, 0, width, (int) (height + f), f);
                break;
            case 1:
                int width2 = view.getWidth();
                float height2 = view.getHeight();
                float f2 = ((C8219) obj).f22691.f22703;
                outline.setRoundRect(0, 0, width2, (int) (height2 + f2), f2);
                break;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((C8205) obj).f22640.f22628);
                break;
            case 3:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((C8208) ((C2492) obj).f7462).f22651);
                break;
            case 4:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((C8196) obj).f22592.f22573);
                break;
            default:
                C8610 c8610 = ((Chip) obj).f10224;
                if (c8610 == null) {
                    outline.setAlpha(0.0f);
                } else {
                    c8610.getOutline(outline);
                }
                break;
        }
    }
}
