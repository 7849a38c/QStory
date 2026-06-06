package p257;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.AbstractC3746;
import com.kongzue.dialogx.interfaces.AbstractC3748;
import com.kongzue.dialogx.interfaces.BaseDialog$BUTTON_SELECT_RESULT;
import com.kongzue.dialogx.interfaces.InterfaceC3750;
import com.kongzue.dialogx.util.C3770;
import lin.xposed.hook.javaplugin.view.C5548;
import p033.AbstractC6321;
import p261.AbstractC8244;
import p319.C8680;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8236 extends AbstractC3737 implements InterfaceC3750 {

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
    public boolean f22757;

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
    public C5548 f22758;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public String f22759;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public String f22760;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public String f22761;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public String f22762;

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public AbstractC3748 f22763;

    /* JADX INFO: renamed from: 飘花落叶言子苏世兰楪哲, reason: contains not printable characters */
    public C8235 f22764;

    /* JADX INFO: renamed from: 飘花落叶言子苏世哲兰楪, reason: contains not printable characters */
    public C8236 f22765;

    /* JADX INFO: renamed from: 飘花落叶言子苏世哲楪兰, reason: contains not printable characters */
    public AbstractC3746 f22766;

    /* JADX INFO: renamed from: 飘花落叶言子苏世楪兰哲, reason: contains not printable characters */
    public C3770 f22767;

    /* JADX INFO: renamed from: 飘花落叶言子苏世楪哲兰, reason: contains not printable characters */
    public C3770 f22768;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲, reason: contains not printable characters */
    public boolean f22769;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世哲兰, reason: contains not printable characters */
    public C8680 f22770;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰世哲, reason: contains not printable characters */
    public boolean f22771;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰哲世, reason: contains not printable characters */
    public C3770 f22772;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
    public float f22773;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
    public C8213 f22774;

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
    public static C8236 m13741() {
        C8236 c8236 = new C8236();
        c8236.f22757 = true;
        c8236.f22769 = true;
        c8236.f22773 = AbstractC8244.f22824;
        BaseDialog$BUTTON_SELECT_RESULT baseDialog$BUTTON_SELECT_RESULT = BaseDialog$BUTTON_SELECT_RESULT.NONE;
        c8236.f22771 = true;
        C3770 c3770 = new C3770();
        c3770.f11736 = true;
        c8236.f22772 = c3770;
        C3770 c37702 = new C3770();
        c37702.f11736 = true;
        c8236.f22768 = c37702;
        C3770 c37703 = new C3770();
        c37703.f11736 = true;
        c8236.f22767 = c37703;
        c8236.f22765 = c8236;
        return c8236;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public final void m13742() {
        m8066();
        if (m8068() != null) {
            AbstractC3737.m8041(m8068());
            return;
        }
        mo8057();
        AbstractC6321 abstractC6321 = this.f11578;
        abstractC6321.mo11872();
        int iMo8330 = abstractC6321.mo11872().mo8330(mo8057());
        if (m8072(mo8057()) != 0) {
            iMo8330 = m8072(mo8057());
        }
        View viewM8064 = m8064(iMo8330);
        this.f22764 = new C8235(this, viewM8064);
        if (viewM8064 != null) {
            viewM8064.setTag(this.f22765);
        }
        AbstractC3737.m8041(viewM8064);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
    public final boolean m13743() {
        this.f11578.mo11872();
        return this.f22757;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public final void m13744() {
        if (this.f22764 == null) {
            return;
        }
        AbstractC3737.m8043(new RunnableC8218(this, 0));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
    public final void m13745() {
        AbstractC3737.m8043(new RunnableC8218(this, 1));
    }

    @Override // com.kongzue.dialogx.interfaces.AbstractC3737
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰 */
    public final void mo8061() {
        if (m8068() != null) {
            AbstractC3737.m8044(m8068());
            this.f11579 = false;
        }
        RelativeLayout relativeLayout = this.f22764.f22753;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        ViewGroup viewGroup = this.f22764.f22756;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        mo8057();
        AbstractC6321 abstractC6321 = this.f11578;
        abstractC6321.mo11872();
        int iMo8330 = abstractC6321.mo11872().mo8330(mo8057());
        if (m8072(mo8057()) != 0) {
            iMo8330 = m8072(mo8057());
        }
        this.f11575 = 0L;
        View viewM8064 = m8064(iMo8330);
        this.f22764 = new C8235(this, viewM8064);
        if (viewM8064 != null) {
            viewM8064.setTag(this.f22765);
        }
        AbstractC3737.m8041(viewM8064);
    }

    @Override // com.kongzue.dialogx.interfaces.AbstractC3737
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final String mo8063() {
        return C8236.class.getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }
}
