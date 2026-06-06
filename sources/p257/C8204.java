package p257;

import android.view.View;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.AbstractC3748;
import com.kongzue.dialogx.interfaces.BaseDialog$BOOLEAN;
import com.kongzue.dialogx.interfaces.BaseDialog$BUTTON_SELECT_RESULT;
import com.kongzue.dialogx.interfaces.InterfaceC3736;
import com.kongzue.dialogx.interfaces.InterfaceC3749;
import com.kongzue.dialogx.util.C3770;
import p261.AbstractC8244;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C8204 extends AbstractC3737 {

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
    public C8217 f22613;

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
    public CharSequence f22614;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public AbstractC3748 f22616;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public C8213 f22617;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public BaseDialog$BOOLEAN f22618;

    /* JADX INFO: renamed from: 飘花落叶言子苏世兰楪哲, reason: contains not printable characters */
    public C8205 f22620;

    /* JADX INFO: renamed from: 飘花落叶言子苏世哲兰楪, reason: contains not printable characters */
    public InterfaceC3749 f22621;

    /* JADX INFO: renamed from: 飘花落叶言子苏世哲楪兰, reason: contains not printable characters */
    public InterfaceC3749 f22622;

    /* JADX INFO: renamed from: 飘花落叶言子苏世楪兰哲, reason: contains not printable characters */
    public InterfaceC3736 f22623;

    /* JADX INFO: renamed from: 飘花落叶言子苏世楪哲兰, reason: contains not printable characters */
    public C3770 f22624;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲, reason: contains not printable characters */
    public String f22625;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世哲兰, reason: contains not printable characters */
    public CharSequence f22626;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰世哲, reason: contains not printable characters */
    public String f22627;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰哲世, reason: contains not printable characters */
    public float f22628;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
    public String f22629;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
    public String f22630;

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public boolean f22619 = true;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public C8204 f22615 = this;

    public C8204() {
        BaseDialog$BUTTON_SELECT_RESULT baseDialog$BUTTON_SELECT_RESULT = BaseDialog$BUTTON_SELECT_RESULT.NONE;
        this.f22628 = AbstractC8244.f22831;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
    public static C8204 m13711(CharSequence charSequence, String str) {
        C8204 c8204 = new C8204();
        c8204.f22619 = true;
        c8204.f22615 = c8204;
        BaseDialog$BUTTON_SELECT_RESULT baseDialog$BUTTON_SELECT_RESULT = BaseDialog$BUTTON_SELECT_RESULT.NONE;
        c8204.f22628 = AbstractC8244.f22831;
        c8204.f22614 = str;
        c8204.f22626 = charSequence;
        c8204.m13713();
        return c8204;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏 */
    public C8204 mo13701(String str, InterfaceC3749 interfaceC3749) {
        this.f22625 = str;
        this.f22623 = interfaceC3749;
        mo13703();
        return this;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏 */
    public void mo13702(boolean z) {
        this.f22618 = z ? BaseDialog$BOOLEAN.TRUE : BaseDialog$BOOLEAN.FALSE;
        mo13703();
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲 */
    public void mo13703() {
        if (mo13706() == null) {
            return;
        }
        AbstractC3737.m8043(new RunnableC8221(this, 0));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪 */
    public void mo13704(String str) {
        this.f22626 = str;
        mo13703();
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲 */
    public C8204 mo13705(AbstractC3748 abstractC3748) {
        this.f22616 = abstractC3748;
        mo13703();
        return this;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏 */
    public C8205 mo13706() {
        return this.f22620;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪 */
    public boolean mo13707() {
        BaseDialog$BOOLEAN baseDialog$BOOLEAN = this.f22618;
        return baseDialog$BOOLEAN != null ? baseDialog$BOOLEAN == BaseDialog$BOOLEAN.TRUE : this.f11580;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪 */
    public View mo13708() {
        AbstractC3748 abstractC3748 = this.f22616;
        if (abstractC3748 == null) {
            return null;
        }
        return abstractC3748.getCustomView();
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
    public final void m13712() {
        AbstractC3737.m8043(new RunnableC8221(this, 1));
    }

    @Override // com.kongzue.dialogx.interfaces.AbstractC3737
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰 */
    public void mo8061() {
        if (m8068() != null) {
            AbstractC3737.m8044(m8068());
            this.f11579 = false;
        }
        if (mo13706().f22641 != null) {
            mo13706().f22641.removeAllViews();
        }
        if (mo13706().f22642 != null) {
            mo13706().f22642.removeAllViews();
        }
        int iM8072 = m8072(mo8057()) != 0 ? m8072(mo8057()) : this.f11578.mo11873(mo8057());
        if (iM8072 == 0) {
            iM8072 = mo8057() ? R.layout.layout_dialogx_material : R.layout.layout_dialogx_material_dark;
        }
        this.f11575 = 0L;
        View viewM8064 = m8064(iM8072);
        this.f22620 = new C8205(this, viewM8064);
        if (viewM8064 != null) {
            viewM8064.setTag(this.f22615);
        }
        AbstractC3737.m8041(viewM8064);
    }

    @Override // com.kongzue.dialogx.interfaces.AbstractC3737
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public String mo8063() {
        return getClass().getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世哲兰, reason: contains not printable characters */
    public final void m13713() {
        m8066();
        if (m8068() != null) {
            AbstractC3737.m8041(m8068());
            return;
        }
        int iM8072 = m8072(mo8057()) != 0 ? m8072(mo8057()) : this.f11578.mo11873(mo8057());
        if (iM8072 == 0) {
            iM8072 = mo8057() ? R.layout.layout_dialogx_material : R.layout.layout_dialogx_material_dark;
        }
        View viewM8064 = m8064(iM8072);
        this.f22620 = new C8205(this, viewM8064);
        if (viewM8064 != null) {
            viewM8064.setTag(this.f22615);
        }
        AbstractC3737.m8041(viewM8064);
    }
}
