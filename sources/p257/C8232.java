package p257;

import androidx.appcompat.app.RunnableC0062;
import androidx.compose.animation.core.C0325;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.C2492;
import com.kongzue.dialogx.interfaces.AbstractC3746;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import com.kongzue.dialogx.util.views.MaxRelativeLayout;
import java.util.ArrayList;
import java.util.Timer;
import p033.AbstractC6321;
import p251.AbstractC8170;
import p261.AbstractC8244;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8232 extends AbstractC8170 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final /* synthetic */ Object f22731;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ int f22732;

    public /* synthetic */ C8232(Object obj, int i) {
        this.f22732 = i;
        this.f22731 = obj;
    }

    @Override // p251.AbstractC8170
    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰 */
    public final void mo13614() {
        int i = this.f22732;
        Object obj = this.f22731;
        int i2 = 0;
        int i3 = 1;
        switch (i) {
            case 0:
                C8236 c8236 = ((C8235) obj).f22744;
                c8236.f11579 = true;
                c8236.f11581 = false;
                c8236.m8059(Lifecycle$State.CREATED);
                AbstractC3746 c8217 = c8236.f22766;
                if (c8217 == null) {
                    c8217 = new C8217(i2);
                }
                c8217.mo8079(c8236.f22765);
                c8236.mo8056();
                c8236.m13744();
                break;
            case 1:
                C0325 c0325 = (C0325) obj;
                C8229 c8229 = (C8229) c0325.f1093;
                c8229.f11579 = true;
                c8229.f11581 = false;
                c8229.m8059(Lifecycle$State.CREATED);
                new C8217(i3).mo8079(c8229.f22719);
                c8229.mo8056();
                ((MaxRelativeLayout) c0325.f1096).setVisibility(8);
                break;
            case 2:
                C8223 c8223 = ((C8219) obj).f22691;
                c8223.f11579 = true;
                c8223.f11581 = false;
                c8223.m8059(Lifecycle$State.CREATED);
                c8223.mo8056();
                AbstractC3746 c82172 = c8223.f22700;
                if (c82172 == null) {
                    c82172 = new C8217(2);
                }
                c82172.mo8079(c8223.f22701);
                break;
            case 3:
                C8205 c8205 = (C8205) obj;
                C8204 c8204 = c8205.f22640;
                c8204.f11579 = true;
                c8204.f11581 = false;
                c8204.m8059(Lifecycle$State.CREATED);
                c8204.mo8056();
                C8217 c82173 = c8204.f22613;
                int i4 = 3;
                if (c82173 == null) {
                    c82173 = new C8217(i4);
                }
                c82173.mo8079(c8204.f22615);
                C8204 c82042 = c8204.f22615;
                if (c8204.f22617 == null) {
                    c8204.f22617 = new C8213(c8205, i4);
                }
                c8204.f22617.m13724(c82042);
                c8204.f11578.getClass();
                if (c8204.f11576) {
                    c8205.f22645.postDelayed(new RunnableC0062(this, 21), 300L);
                }
                break;
            case 4:
                C2492 c2492 = (C2492) obj;
                C8208 c8208 = (C8208) c2492.f7462;
                c8208.f11579 = true;
                c8208.f11581 = false;
                c8208.m8059(Lifecycle$State.CREATED);
                ((DialogXBaseRelativeLayout) c2492.f7461).setAlpha(0.0f);
                c8208.mo8056();
                new C8217(4).mo8079(c8208.f22656);
                break;
            default:
                C8196 c8196 = (C8196) obj;
                C8194 c8194 = c8196.f22592;
                c8194.f11579 = true;
                c8194.f11581 = false;
                c8194.m8059(Lifecycle$State.CREATED);
                c8196.f22587.setAlpha(0.0f);
                c8196.f22586.post(new RunnableC0062(this, 25));
                break;
        }
    }

    @Override // p251.AbstractC8170
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世 */
    public final void mo13615() {
        int i = this.f22732;
        int i2 = 0;
        Object obj = this.f22731;
        switch (i) {
            case 0:
                C8235 c8235 = (C8235) obj;
                C8236 c8236 = c8235.f22744;
                c8236.f11579 = false;
                AbstractC3746 c8217 = c8236.f22766;
                if (c8217 == null) {
                    c8217 = new C8217(i2);
                }
                c8217.mo8080(c8236.f22765);
                c8236.m8059(Lifecycle$State.DESTROYED);
                c8236.f22764 = null;
                c8235.f22741 = null;
                c8236.f22766 = null;
                AbstractC6321 abstractC6321 = AbstractC8244.f22822;
                break;
            case 1:
                C8229 c8229 = (C8229) ((C0325) obj).f1093;
                c8229.f11579 = false;
                new C8217(1).mo8080(c8229.f22719);
                c8229.m8059(Lifecycle$State.DESTROYED);
                c8229.f22718 = null;
                AbstractC6321 abstractC63212 = AbstractC8244.f22822;
                break;
            case 2:
                C8219 c8219 = (C8219) obj;
                C8223 c8223 = c8219.f22691;
                c8223.f11579 = false;
                AbstractC3746 c82172 = c8223.f22700;
                if (c82172 == null) {
                    c82172 = new C8217(2);
                }
                c82172.mo8080(c8223.f22701);
                c8223.m8059(Lifecycle$State.DESTROYED);
                c8219.f22687 = null;
                c8223.f22708 = null;
                c8223.f22700 = null;
                AbstractC6321 abstractC63213 = AbstractC8244.f22822;
                break;
            case 3:
                C8204 c8204 = ((C8205) obj).f22640;
                c8204.f11579 = false;
                C8217 c82173 = c8204.f22613;
                if (c82173 == null) {
                    c82173 = new C8217(3);
                }
                c82173.mo8080(c8204.f22615);
                C8204 c82042 = c8204.f22615;
                c8204.m8059(Lifecycle$State.DESTROYED);
                c8204.f22613 = null;
                AbstractC6321 abstractC63214 = AbstractC8244.f22822;
                break;
            case 4:
                C8208 c8208 = (C8208) ((C2492) obj).f7462;
                ArrayList arrayList = C8208.f22649;
                if (arrayList != null) {
                    arrayList.remove(c8208);
                    if (C8208.f22649.isEmpty()) {
                        C8208.f22649 = null;
                    }
                }
                c8208.f11579 = false;
                Timer timer = c8208.f22660;
                if (timer != null) {
                    timer.cancel();
                }
                new C8217(4).mo8080(c8208.f22656);
                c8208.m8059(Lifecycle$State.DESTROYED);
                c8208.f22653 = null;
                AbstractC6321 abstractC63215 = AbstractC8244.f22822;
                break;
            default:
                ((C8196) obj).f22592.m13696();
                break;
        }
    }
}
