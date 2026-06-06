package p257;

import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.fastjson2.C2941;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.dialogs.WaitDialog$TYPE;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.util.views.C3761;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import com.kongzue.dialogx.util.views.MaxRelativeLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p000.AbstractC6084;
import p033.AbstractC6321;
import p230.C8044;
import p261.AbstractC8244;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC8198 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C8194 f22594;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22595;

    public /* synthetic */ RunnableC8198(C8194 c8194, int i) {
        this.f22595 = i;
        this.f22594 = c8194;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f22595;
        C8194 c8194 = this.f22594;
        switch (i) {
            case 0:
                AbstractC6321 abstractC6321 = c8194.f11578;
                abstractC6321.mo11870();
                abstractC6321.mo11870();
                c8194.mo8057();
                abstractC6321.mo11870();
                c8194.mo8057();
                c8194.f22579 = new WeakReference(new C8196(c8194, R.layout.layout_dialogx_wait));
                if (c8194.m13695() != null) {
                    C8196 c8196M13695 = c8194.m13695();
                    C8194 c81942 = c8196M13695.f22592;
                    View viewM8064 = c81942.m8064(c8196M13695.f22589);
                    AbstractC6321 abstractC63212 = c81942.f11578;
                    if (viewM8064 != null) {
                        c81942.f22577 = new WeakReference(viewM8064);
                        c81942.m8060(viewM8064);
                        c8196M13695.f22587 = (DialogXBaseRelativeLayout) viewM8064.findViewById(R.id.box_root);
                        c8196M13695.f22586 = (MaxRelativeLayout) viewM8064.findViewById(R.id.bkg);
                        c8196M13695.f22585 = (RelativeLayout) viewM8064.findViewById(R.id.box_progress);
                        AbstractC6084 abstractC6084Mo11870 = abstractC63212.mo11870();
                        Activity activityM8071 = c81942.m8071();
                        c81942.mo8057();
                        C3761 c3761Mo11430 = abstractC6084Mo11870.mo11430(activityM8071);
                        c8196M13695.f22584 = c3761Mo11430;
                        c8196M13695.f22585.addView(c3761Mo11430, new RelativeLayout.LayoutParams(-1, -1));
                        c8196M13695.f22583 = (RelativeLayout) viewM8064.findViewById(R.id.box_customView);
                        c8196M13695.f22590 = (TextView) viewM8064.findViewById(R.id.txt_info);
                        c8196M13695.f22588 = AbstractC3737.m8052(viewM8064);
                        if (c81942.m8068() != null) {
                            c81942.m8068().setTranslationZ(0.0f);
                        }
                        AbstractC6321 abstractC63213 = AbstractC8244.f22822;
                        c8196M13695.f22588 = AbstractC3737.m8052((View) c81942.f22577.get());
                        boolean zMo8057 = c81942.mo8057();
                        int i2 = R.color.dialogxWaitBkgLight;
                        c81942.m8073(zMo8057 ? R.color.dialogxWaitBkgDark : R.color.dialogxWaitBkgLight);
                        Float fValueOf = Float.valueOf(c81942.m8062(15.0f));
                        c81942.mo8057();
                        if (c81942.mo8057()) {
                            i2 = R.color.dialogxWaitBkgDark;
                        }
                        Integer numValueOf = Integer.valueOf(c81942.m8073(Integer.valueOf(i2).intValue()));
                        ArrayList arrayList = c8196M13695.f22588;
                        if (arrayList != null) {
                            Iterator it = arrayList.iterator();
                            if (it.hasNext()) {
                                ((View) it.next()).getClass();
                                C2941.m6336();
                            }
                        } else {
                            GradientDrawable gradientDrawable = (GradientDrawable) c81942.m8069().getDrawable(R.drawable.rect_dialogx_material_wait_bkg);
                            gradientDrawable.setColor(numValueOf.intValue());
                            gradientDrawable.setCornerRadius(fValueOf.floatValue());
                            c8196M13695.f22586.setBackground(gradientDrawable);
                        }
                        c8196M13695.f22587.setClickable(true);
                        c8196M13695.f22587.m8086(c81942);
                        c8196M13695.f22587.f11631 = new C8232(c8196M13695, 5);
                        WaitDialog$TYPE waitDialog$TYPE = c81942.f22580;
                        if (waitDialog$TYPE != null && waitDialog$TYPE != WaitDialog$TYPE.NONE) {
                            C3761 c3761 = c8196M13695.f22584;
                            c3761.f11677 = true;
                            c3761.postDelayed(new RunnableC8200(c8196M13695, 0), 100L);
                        }
                        c8196M13695.f22587.f11632 = new C8044(c8196M13695, 8);
                        WeakReference weakReference = c81942.f22579;
                        if (weakReference != null && weakReference.get() != c8196M13695) {
                            c81942.f22579 = new WeakReference(c8196M13695);
                        }
                        c8196M13695.m13697();
                    }
                    WeakReference weakReference2 = c8194.f22577;
                    if ((weakReference2 == null ? null : (View) weakReference2.get()) != null) {
                        WeakReference weakReference3 = c8194.f22577;
                        (weakReference3 == null ? null : (View) weakReference3.get()).setTag(c8194);
                        WeakReference weakReference4 = c8194.f22577;
                        AbstractC3737.m8041(weakReference4 != null ? (View) weakReference4.get() : null);
                    }
                }
                break;
            case 1:
                if (c8194.m13695() != null) {
                    c8194.m13695().m13697();
                }
                break;
            default:
                if (c8194.m13695() != null) {
                    c8194.m13695().m13699(null);
                }
                break;
        }
    }
}
