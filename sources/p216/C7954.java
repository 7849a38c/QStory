package p216;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.material.ripple.RunnableC1107;
import androidx.profileinstaller.AbstractC2442;
import androidx.recyclerview.widget.AbstractC2450;
import androidx.recyclerview.widget.AbstractC2484;
import androidx.recyclerview.widget.C2451;
import androidx.recyclerview.widget.RecyclerView;
import com.davemorrissey.labs.subscaleview.R;
import io.ktor.util.C4210;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.text.AbstractC5144;
import p104.AbstractC7274;
import p215.C7950;
import p215.C7951;
import p215.C7952;
import p215.C7953;
import p220.InterfaceC7970;
import p230.C8044;
import p385.C9085;

/* JADX INFO: renamed from: 飘花落叶言楪世兰哲苏子.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7954 extends AbstractC2450 implements InterfaceC7970 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public RecyclerView f22027;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public C8044 f22029;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public boolean f22032;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public AbstractC7274 f22028 = C7951.f22023;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final ArrayList f22026 = new ArrayList(0);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final boolean f22030 = true;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final boolean f22031 = true;

    public final String toString() {
        return AbstractC5144.m10174("\n            TrailingLoadStateAdapter ->\n            [isLoadEndDisplay: " + this.f22030 + "],\n            [isAutoLoadMore: " + this.f22031 + "],\n            [preloadSize: 0],\n            [loadState: " + this.f22028 + "]\n        ");
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final int mo4782(int i) {
        this.f22028.getClass();
        return R.layout.brvah_trailing_load_more;
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final int mo4784() {
        return m13410(this.f22028) ? 1 : 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final void m13409(AbstractC7274 abstractC7274) {
        if (AbstractC4394.m8917(this.f22028, abstractC7274)) {
            return;
        }
        boolean zM13410 = m13410(this.f22028);
        boolean zM134102 = m13410(abstractC7274);
        C2451 c2451 = this.f7297;
        if (zM13410 && !zM134102) {
            c2451.m4799(0, 1);
        } else if (zM134102 && !zM13410) {
            c2451.m4800(0, 1);
        } else if (zM13410 && zM134102) {
            m4794(0);
        }
        this.f22028 = abstractC7274;
        Iterator it = this.f22026.iterator();
        if (it.hasNext()) {
            throw AbstractC2442.m4568(it);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final boolean m13410(AbstractC7274 abstractC7274) {
        abstractC7274.getClass();
        boolean z = abstractC7274.f19381;
        if ((abstractC7274 instanceof C7952) || (abstractC7274 instanceof C7953)) {
            return true;
        }
        boolean z2 = abstractC7274 instanceof C7950;
        if (!z2 || z) {
            return this.f22030 && z2 && z;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏 */
    public final void mo4787(RecyclerView recyclerView) {
        this.f22027 = null;
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰 */
    public final AbstractC2484 mo4788(int i, ViewGroup viewGroup) {
        this.f22028.getClass();
        C7955 c7955 = new C7955(viewGroup);
        final int i2 = 0;
        c7955.f22034.setOnClickListener(new View.OnClickListener(this) { // from class: 飘花落叶言楪世兰哲苏子.飘花落叶言子楪世苏哲兰

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C7954 f22037;

            {
                this.f22037 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                C7952 c7952 = C7952.f22024;
                C7954 c7954 = this.f22037;
                switch (i3) {
                    case 0:
                        c7954.m13409(c7952);
                        C8044 c8044 = c7954.f22029;
                        if (c8044 != null) {
                            C9085.m14591((C9085) c8044.f22219);
                        }
                        break;
                    default:
                        c7954.m13409(c7952);
                        C8044 c80442 = c7954.f22029;
                        if (c80442 != null) {
                            C9085.m14591((C9085) c80442.f22219);
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        c7955.f22036.setOnClickListener(new View.OnClickListener(this) { // from class: 飘花落叶言楪世兰哲苏子.飘花落叶言子楪世苏哲兰

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C7954 f22037;

            {
                this.f22037 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i3;
                C7952 c7952 = C7952.f22024;
                C7954 c7954 = this.f22037;
                switch (i32) {
                    case 0:
                        c7954.m13409(c7952);
                        C8044 c8044 = c7954.f22029;
                        if (c8044 != null) {
                            C9085.m14591((C9085) c8044.f22219);
                        }
                        break;
                    default:
                        c7954.m13409(c7952);
                        C8044 c80442 = c7954.f22029;
                        if (c80442 != null) {
                            C9085.m14591((C9085) c80442.f22219);
                        }
                        break;
                }
            }
        });
        return c7955;
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final void mo4792(AbstractC2484 abstractC2484) {
        RecyclerView recyclerView;
        if (this.f22031) {
            C8044 c8044 = this.f22029;
            if (c8044 != null) {
                C9085 c9085 = (C9085) c8044.f22219;
                if (c9085.f25381 || c9085.f25386 >= c9085.f25387) {
                    return;
                }
            }
            if (this.f22032) {
                return;
            }
            AbstractC7274 abstractC7274 = this.f22028;
            if (!(abstractC7274 instanceof C7950) || abstractC7274.f19381 || (recyclerView = this.f22027) == null) {
                return;
            }
            if (recyclerView.m4695()) {
                this.f22032 = true;
                recyclerView.post(new RunnableC1107(this, 24));
                return;
            }
            m13409(C7952.f22024);
            C8044 c80442 = this.f22029;
            if (c80442 != null) {
                C9085.m14591((C9085) c80442.f22219);
            }
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo4795(AbstractC2484 abstractC2484, int i) {
        AbstractC7274 abstractC7274 = this.f22028;
        C7955 c7955 = (C7955) abstractC2484;
        View view = c7955.f22036;
        View view2 = c7955.f22033;
        View view3 = c7955.f22034;
        View view4 = c7955.f22035;
        abstractC7274.getClass();
        if (abstractC7274 instanceof C7950) {
            if (abstractC7274.f19381) {
                view.setVisibility(8);
                view4.setVisibility(8);
                view3.setVisibility(8);
                view2.setVisibility(0);
                return;
            }
            view.setVisibility(0);
            view4.setVisibility(8);
            view3.setVisibility(8);
            view2.setVisibility(8);
            return;
        }
        if (abstractC7274 instanceof C7952) {
            view.setVisibility(8);
            view4.setVisibility(0);
            view3.setVisibility(8);
            view2.setVisibility(8);
            return;
        }
        if (abstractC7274 instanceof C7953) {
            view.setVisibility(8);
            view4.setVisibility(8);
            view3.setVisibility(0);
            view2.setVisibility(8);
            return;
        }
        if (!(abstractC7274 instanceof C7951)) {
            C4210.m8621();
            return;
        }
        view.setVisibility(8);
        view4.setVisibility(8);
        view3.setVisibility(8);
        view2.setVisibility(8);
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世 */
    public final void mo4796(AbstractC2484 abstractC2484, int i, List list) {
        list.getClass();
        mo4795(abstractC2484, i);
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final void mo4798(RecyclerView recyclerView) {
        this.f22027 = recyclerView;
    }
}
