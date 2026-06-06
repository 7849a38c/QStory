package p257;

import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.AbstractC3748;
import com.kongzue.dialogx.interfaces.BaseDialog$BOOLEAN;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8224 extends C8204 {
    @Override // p257.C8204
    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏 */
    public final void mo13702(boolean z) {
        this.f22618 = BaseDialog$BOOLEAN.TRUE;
        mo13703();
    }

    @Override // p257.C8204
    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪 */
    public final void mo13704(String str) {
        this.f22626 = str;
        mo13703();
    }

    @Override // p257.C8204
    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲 */
    public final C8204 mo13705(AbstractC3748 abstractC3748) {
        this.f22616 = abstractC3748;
        mo13703();
        return this;
    }

    @Override // p257.C8204
    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪 */
    public final boolean mo13707() {
        BaseDialog$BOOLEAN baseDialog$BOOLEAN = this.f22618;
        return baseDialog$BOOLEAN != null ? baseDialog$BOOLEAN == BaseDialog$BOOLEAN.TRUE : this.f11580;
    }

    @Override // p257.C8204
    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪 */
    public final View mo13708() {
        AbstractC3748 abstractC3748 = this.f22616;
        if (abstractC3748 == null) {
            return null;
        }
        return abstractC3748.getCustomView();
    }

    @Override // p257.C8204, com.kongzue.dialogx.interfaces.AbstractC3737
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰 */
    public final void mo8061() {
        EditText editText;
        if (m8068() != null) {
            AbstractC3737.m8044(m8068());
            this.f11579 = false;
        }
        RelativeLayout relativeLayout = this.f22620.f22641;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        int iM8072 = m8072(mo8057()) != 0 ? m8072(mo8057()) : this.f11578.mo11873(mo8057());
        if (iM8072 == 0) {
            iM8072 = mo8057() ? R.layout.layout_dialogx_material : R.layout.layout_dialogx_material_dark;
        }
        C8205 c8205 = this.f22620;
        String string = (c8205 == null || (editText = c8205.f22645) == null) ? this.f22627 : editText.getText().toString();
        this.f11575 = 0L;
        View viewM8064 = m8064(iM8072);
        this.f22620 = new C8205(this, viewM8064);
        if (viewM8064 != null) {
            viewM8064.setTag(this.f22615);
        }
        AbstractC3737.m8041(viewM8064);
        this.f22627 = string;
        mo13703();
    }

    @Override // p257.C8204, com.kongzue.dialogx.interfaces.AbstractC3737
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final String mo8063() {
        return C8224.class.getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }
}
