package p257;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.C2492;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.BaseDialog$BOOLEAN;
import com.kongzue.dialogx.interfaces.DialogXStyle$PopTipSettings$ALIGN;
import com.kongzue.dialogx.util.C3770;
import java.util.ArrayList;
import java.util.Timer;
import java.util.concurrent.CopyOnWriteArrayList;
import p033.AbstractC6321;
import p261.AbstractC8244;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8208 extends AbstractC3737 {

    /* JADX INFO: renamed from: 飘花落叶言子苏世楪哲兰, reason: contains not printable characters */
    public static ArrayList f22649;

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
    public BaseDialog$BOOLEAN f22650;

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
    public float f22651;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public int f22652;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public C2492 f22653;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public DialogXStyle$PopTipSettings$ALIGN f22654;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public int f22655;

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public C8208 f22656;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲, reason: contains not printable characters */
    public int f22657;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世哲兰, reason: contains not printable characters */
    public C8213 f22658;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰世哲, reason: contains not printable characters */
    public int[] f22659;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰哲世, reason: contains not printable characters */
    public Timer f22660;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
    public CharSequence f22661;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
    public C3770 f22662;

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public static C8208 m13719(String str) {
        C8208 c8208 = new C8208();
        c8208.f22656 = c8208;
        c8208.f22652 = 0;
        c8208.f22655 = 0;
        c8208.f22651 = AbstractC8244.f22827;
        C3770 c3770 = new C3770();
        c3770.f11736 = true;
        c8208.f22662 = c3770;
        c8208.f22659 = new int[]{-1, -1, -1, -1};
        c8208.f22661 = str;
        c8208.m13720();
        return c8208;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public final void m13720() {
        m8066();
        if (m8068() != null) {
            AbstractC3737.m8041(m8068());
            return;
        }
        AbstractC6321 abstractC6321 = AbstractC8244.f22822;
        if (f22649 != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(f22649);
            for (int i = 0; i < copyOnWriteArrayList.size(); i++) {
                C8208 c8208 = (C8208) copyOnWriteArrayList.get(i);
                if (copyOnWriteArrayList.size() < Integer.MAX_VALUE) {
                    c8208.m13721();
                } else if (i <= copyOnWriteArrayList.size() - Integer.MAX_VALUE) {
                    c8208.getClass();
                    AbstractC3737.m8043(new RunnableC8211(c8208, 1));
                    f22649.remove(c8208);
                } else {
                    c8208.m13721();
                }
            }
        }
        if (f22649 == null) {
            f22649 = new ArrayList();
        }
        f22649.add(this);
        int iM8072 = mo8057() ? R.layout.layout_dialogx_poptip_material : R.layout.layout_dialogx_poptip_material_dark;
        AbstractC6321 abstractC63212 = this.f11578;
        abstractC63212.mo11874();
        if (abstractC63212.mo11874().mo9909(mo8057()) != 0) {
            iM8072 = abstractC63212.mo11874().mo9909(mo8057());
        }
        if (this.f22654 == null) {
            if (abstractC63212.mo11874().mo9910() == null) {
                this.f22654 = DialogXStyle$PopTipSettings$ALIGN.BOTTOM;
            } else {
                this.f22654 = abstractC63212.mo11874().mo9910();
            }
        }
        mo8057();
        mo8057();
        int i2 = this.f22652;
        if (i2 == 0) {
            i2 = R.anim.anim_dialogx_default_enter;
        }
        this.f22652 = i2;
        int i3 = this.f22655;
        if (i3 == 0) {
            i3 = R.anim.anim_dialogx_default_exit;
        }
        this.f22655 = i3;
        long j = this.f11575;
        if (j == -1) {
            j = -1;
        }
        this.f11575 = j;
        long j2 = this.f11586;
        this.f11586 = j2 != -1 ? j2 : -1L;
        if (m8072(mo8057()) != 0) {
            iM8072 = m8072(mo8057());
        }
        View viewM8064 = m8064(iM8072);
        this.f22653 = new C2492(this, viewM8064);
        if (viewM8064 != null) {
            viewM8064.setTag(this.f22656);
        }
        AbstractC3737.m8041(viewM8064);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
    public final void m13721() {
        LinearLayout linearLayout;
        C2492 c2492 = this.f22653;
        if (c2492 == null || (linearLayout = (LinearLayout) c2492.f7460) == null) {
            return;
        }
        linearLayout.post(new RunnableC8212(this, linearLayout, 0));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
    public final void m13722() {
        this.f22650 = BaseDialog$BOOLEAN.FALSE;
        if (this.f22653 != null) {
            AbstractC3737.m8043(new RunnableC8211(this, 0));
        }
        this.f11578.mo11874();
        this.f22657 = R.mipmap.ico_dialogx_success;
        if (this.f22653 == null) {
            return;
        }
        AbstractC3737.m8043(new RunnableC8211(this, 0));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
    public final void m13723() {
        this.f22650 = BaseDialog$BOOLEAN.FALSE;
        if (this.f22653 != null) {
            AbstractC3737.m8043(new RunnableC8211(this, 0));
        }
        this.f11578.mo11874();
        this.f22657 = R.mipmap.ico_dialogx_error;
        if (this.f22653 == null) {
            return;
        }
        AbstractC3737.m8043(new RunnableC8211(this, 0));
    }

    @Override // com.kongzue.dialogx.interfaces.AbstractC3737
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰 */
    public final void mo8061() {
        if (m8068() != null) {
            AbstractC3737.m8044(m8068());
            this.f11579 = false;
        }
        RelativeLayout relativeLayout = (RelativeLayout) this.f22653.f7456;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        AbstractC6321 abstractC6321 = AbstractC8244.f22822;
        if (f22649 != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(f22649);
            for (int i = 0; i < copyOnWriteArrayList.size(); i++) {
                C8208 c8208 = (C8208) copyOnWriteArrayList.get(i);
                if (copyOnWriteArrayList.size() < Integer.MAX_VALUE) {
                    c8208.m13721();
                } else if (i <= copyOnWriteArrayList.size() - Integer.MAX_VALUE) {
                    c8208.getClass();
                    AbstractC3737.m8043(new RunnableC8211(c8208, 1));
                    f22649.remove(c8208);
                } else {
                    c8208.m13721();
                }
            }
        }
        if (f22649 == null) {
            f22649 = new ArrayList();
        }
        f22649.add(this);
        int iM8072 = mo8057() ? R.layout.layout_dialogx_poptip_material : R.layout.layout_dialogx_poptip_material_dark;
        AbstractC6321 abstractC63212 = this.f11578;
        abstractC63212.mo11874();
        if (abstractC63212.mo11874().mo9909(mo8057()) != 0) {
            iM8072 = abstractC63212.mo11874().mo9909(mo8057());
        }
        if (this.f22654 == null) {
            if (abstractC63212.mo11874().mo9910() == null) {
                this.f22654 = DialogXStyle$PopTipSettings$ALIGN.BOTTOM;
            } else {
                this.f22654 = abstractC63212.mo11874().mo9910();
            }
        }
        mo8057();
        mo8057();
        int i2 = this.f22652;
        if (i2 == 0) {
            i2 = R.anim.anim_dialogx_default_enter;
        }
        this.f22652 = i2;
        int i3 = this.f22655;
        if (i3 == 0) {
            i3 = R.anim.anim_dialogx_default_exit;
        }
        this.f22655 = i3;
        long j = this.f11575;
        if (j == -1) {
            j = -1;
        }
        this.f11575 = j;
        long j2 = this.f11586;
        this.f11586 = j2 != -1 ? j2 : -1L;
        this.f11575 = 0L;
        if (m8072(mo8057()) != 0) {
            iM8072 = m8072(mo8057());
        }
        View viewM8064 = m8064(iM8072);
        this.f22653 = new C2492(this, viewM8064);
        if (viewM8064 != null) {
            viewM8064.setTag(this.f22656);
        }
        AbstractC3737.m8041(viewM8064);
    }

    @Override // com.kongzue.dialogx.interfaces.AbstractC3737
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final String mo8063() {
        return C8208.class.getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }

    @Override // com.kongzue.dialogx.interfaces.AbstractC3737
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo8065() {
        super.mo8065();
        AbstractC3737.m8044(m8068());
    }
}
