package p257;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import androidx.appcompat.app.RunnableC0062;
import androidx.appcompat.widget.C0118;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.AbstractC3748;
import com.kongzue.dialogx.interfaces.BaseDialog$BOOLEAN;
import com.kongzue.dialogx.interfaces.InterfaceC3742;
import com.kongzue.dialogx.interfaces.InterfaceC3749;
import com.kongzue.dialogx.interfaces.SELECT_MODE;
import com.kongzue.dialogx.util.C3772;
import com.kongzue.dialogx.util.views.DialogListView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import p033.AbstractC6321;
import p192.C7803;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8201 extends C8204 {

    /* JADX INFO: renamed from: 飘花落叶言子苏世兰哲楪, reason: contains not printable characters */
    public C8201 f22600;

    /* JADX INFO: renamed from: 飘花落叶言子苏兰世哲楪, reason: contains not printable characters */
    public long f22601;

    /* JADX INFO: renamed from: 飘花落叶言子苏兰世楪哲, reason: contains not printable characters */
    public float f22602;

    /* JADX INFO: renamed from: 飘花落叶言子苏兰楪世哲, reason: contains not printable characters */
    public C3772 f22603;

    /* JADX INFO: renamed from: 飘花落叶言子苏兰楪哲世, reason: contains not printable characters */
    public ArrayList f22604;

    /* JADX INFO: renamed from: 飘花落叶言子苏哲世兰楪, reason: contains not printable characters */
    public HashMap f22605;

    /* JADX INFO: renamed from: 飘花落叶言子苏哲世楪兰, reason: contains not printable characters */
    public SELECT_MODE f22606;

    /* JADX INFO: renamed from: 飘花落叶言子苏哲兰世楪, reason: contains not printable characters */
    public DialogListView f22607;

    /* JADX INFO: renamed from: 飘花落叶言子苏哲兰楪世, reason: contains not printable characters */
    public InterfaceC3742 f22608;

    /* JADX INFO: renamed from: 飘花落叶言子苏哲楪世兰, reason: contains not printable characters */
    public boolean f22609;

    /* JADX INFO: renamed from: 飘花落叶言子苏哲楪兰世, reason: contains not printable characters */
    public int f22610;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲, reason: contains not printable characters */
    public static C8201 m13700() {
        C8201 c8201 = new C8201();
        c8201.f22600 = c8201;
        c8201.f22609 = true;
        c8201.f22610 = -1;
        c8201.f22606 = SELECT_MODE.NONE;
        c8201.f22605 = new HashMap();
        c8201.f22601 = 0L;
        return c8201;
    }

    @Override // p257.C8204
    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
    public final C8204 mo13701(String str, InterfaceC3749 interfaceC3749) {
        this.f22625 = str;
        this.f22623 = interfaceC3749;
        return this;
    }

    @Override // p257.C8204
    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public final void mo13702(boolean z) {
        this.f22618 = BaseDialog$BOOLEAN.TRUE;
        m13709();
    }

    @Override // p257.C8204
    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public final void mo13703() {
        if (this.f22620 == null) {
            return;
        }
        if (this.f22607 != null) {
            if (this.f22603 == null) {
                C8201 c8201 = this.f22600;
                Activity activityM8071 = m8071();
                ArrayList arrayList = this.f22604;
                C3772 c3772 = new C3772();
                c3772.f11747 = arrayList;
                c3772.f11746 = activityM8071;
                c3772.f11748 = c8201;
                this.f22603 = c3772;
            }
            ListAdapter adapter = this.f22607.getAdapter();
            DialogListView dialogListView = this.f22607;
            if (adapter == null) {
                dialogListView.setAdapter((ListAdapter) this.f22603);
            } else {
                ListAdapter adapter2 = dialogListView.getAdapter();
                C3772 c37722 = this.f22603;
                if (adapter2 != c37722) {
                    this.f22607.setAdapter((ListAdapter) c37722);
                } else {
                    c37722.notifyDataSetChanged();
                }
            }
        }
        super.mo13703();
    }

    @Override // p257.C8204
    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public final void mo13704(String str) {
        this.f22626 = str;
        m13709();
    }

    @Override // p257.C8204
    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public final C8204 mo13705(AbstractC3748 abstractC3748) {
        this.f22616 = abstractC3748;
        m13709();
        return this;
    }

    @Override // p257.C8204
    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
    public final C8205 mo13706() {
        return this.f22620;
    }

    @Override // p257.C8204
    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public final boolean mo13707() {
        BaseDialog$BOOLEAN baseDialog$BOOLEAN = this.f22618;
        return baseDialog$BOOLEAN != null ? baseDialog$BOOLEAN == BaseDialog$BOOLEAN.TRUE : this.f11580;
    }

    @Override // p257.C8204
    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
    public final View mo13708() {
        AbstractC3748 abstractC3748 = this.f22616;
        if (abstractC3748 == null) {
            return null;
        }
        return abstractC3748.getCustomView();
    }

    @Override // com.kongzue.dialogx.interfaces.AbstractC3737
    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏 */
    public final void mo8056() {
        ViewGroup viewGroup;
        C8205 c8205 = this.f22620;
        if (c8205 == null || (viewGroup = c8205.f22642) == null) {
            return;
        }
        viewGroup.setVisibility(0);
        AbstractC6321 abstractC6321 = this.f11578;
        abstractC6321.mo11872();
        if (!this.f22609) {
            this.f22620.f22634.m8089(this.f11585);
            if (this.f11585 != 0) {
                this.f22620.f22632.mo8078(true);
            }
        }
        int iMo8331 = abstractC6321.mo11872().mo8331(mo8057());
        mo8057();
        if (iMo8331 == 0) {
            iMo8331 = mo8057() ? R.drawable.rect_dialogx_material_menu_split_divider : R.drawable.rect_dialogx_material_menu_split_divider_night;
        }
        if (mo8057()) {
            DialogListView dialogListView = new DialogListView(m8071());
            dialogListView.setVerticalScrollBarEnabled(false);
            this.f22607 = dialogListView;
        } else {
            DialogListView dialogListView2 = new DialogListView(new C7803(m8071(), R.style.DialogXCompatThemeDark));
            dialogListView2.setVerticalScrollBarEnabled(false);
            this.f22607 = dialogListView2;
        }
        this.f22607.setOverScrollMode(2);
        this.f22607.setDivider(m8069().getDrawable(iMo8331));
        this.f22607.setDividerHeight(1);
        DialogListView dialogListView3 = this.f22607;
        dialogListView3.f11616 = new C8203(this);
        dialogListView3.setOnItemClickListener(new C0118(this, 2));
        this.f22620.f22642.addView(this.f22607, new ViewGroup.LayoutParams(-1, -2));
        mo13703();
    }

    @Override // p257.C8204, com.kongzue.dialogx.interfaces.AbstractC3737
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final String mo8063() {
        return C8201.class.getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
    public final void m13709() {
        if (this.f22620 == null) {
            return;
        }
        AbstractC3737.m8043(new RunnableC0062(this, 23));
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
    public final void m13710(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        this.f22604 = arrayList;
        arrayList.addAll(Arrays.asList(strArr));
        this.f22603 = null;
        m13709();
    }
}
