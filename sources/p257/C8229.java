package p257;

import android.view.View;
import androidx.compose.animation.core.C0325;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.dialogs.CustomDialog$ALIGN;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.AbstractC3748;
import com.kongzue.dialogx.util.views.MaxRelativeLayout;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8229 extends AbstractC3737 {

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
    public CustomDialog$ALIGN f22716;

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
    public int f22717;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public C0325 f22718;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public C8229 f22719;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public int f22720;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public int f22721;

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public AbstractC3748 f22722;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲, reason: contains not printable characters */
    public C8213 f22723;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世哲兰, reason: contains not printable characters */
    public boolean f22724;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
    public int f22725;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
    public int f22726;

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
    public static C8229 m13735() {
        C8229 c8229 = new C8229();
        c8229.f22719 = c8229;
        c8229.f22721 = R.anim.anim_dialogx_default_enter;
        c8229.f22720 = R.anim.anim_dialogx_default_exit;
        c8229.f22716 = CustomDialog$ALIGN.CENTER;
        c8229.f22717 = 0;
        c8229.f22724 = true;
        c8229.f22725 = -1;
        c8229.f22726 = -1;
        return c8229;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
    public final void m13736() {
        m8066();
        if (m8068() != null) {
            AbstractC3737.m8041(m8068());
            return;
        }
        View viewM8064 = m8064(m8072(mo8057()) != 0 ? m8072(mo8057()) : R.layout.layout_dialogx_custom);
        this.f22718 = new C0325(this, viewM8064);
        if (viewM8064 != null) {
            viewM8064.setTag(this.f22719);
        }
        AbstractC3737.m8041(viewM8064);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
    public final void m13737() {
        if (this.f22718 == null) {
            return;
        }
        AbstractC3737.m8043(new RunnableC8233(this, 0));
    }

    @Override // com.kongzue.dialogx.interfaces.AbstractC3737
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰 */
    public final void mo8061() {
        MaxRelativeLayout maxRelativeLayout;
        if (m8068() != null) {
            AbstractC3737.m8044(m8068());
            this.f11579 = false;
        }
        C0325 c0325 = this.f22718;
        if (c0325 != null && (maxRelativeLayout = (MaxRelativeLayout) c0325.f1096) != null) {
            maxRelativeLayout.removeAllViews();
        }
        this.f11575 = 0L;
        View viewM8064 = m8064(m8072(mo8057()) != 0 ? m8072(mo8057()) : R.layout.layout_dialogx_custom);
        this.f22718 = new C0325(this, viewM8064);
        if (viewM8064 != null) {
            viewM8064.setTag(this.f22719);
        }
        AbstractC3737.m8041(viewM8064);
    }

    @Override // com.kongzue.dialogx.interfaces.AbstractC3737
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final String mo8063() {
        return C8229.class.getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }
}
