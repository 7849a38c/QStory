package com.kongzue.dialogx.util.views;

import android.graphics.RectF;
import androidx.appcompat.app.C0076;
import androidx.core.view.AbstractC2279;
import androidx.core.view.C2225;
import androidx.core.view.C2274;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p151.AbstractC7584;
import p151.C7580;
import p151.C7582;
import p164.C7660;

/* JADX INFO: renamed from: com.kongzue.dialogx.util.views.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3755 extends AbstractC2279 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final /* synthetic */ Object f11669;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final Object f11670;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ int f11671 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3755(C7580 c7580) {
        super(0);
        this.f11669 = c7580;
        this.f11670 = new HashMap();
    }

    @Override // androidx.core.view.AbstractC2279
    /* JADX INFO: renamed from: 飘花落叶言子苏哲世兰楪 */
    public final C2225 mo1455(C2225 c2225, List list) {
        int i = this.f11671;
        Object obj = this.f11670;
        Object obj2 = this.f11669;
        switch (i) {
            case 0:
                Objects.toString(c2225);
                int i2 = DialogXBaseRelativeLayout.f11618;
                ((C3752) obj2).m8094(c2225, new C3753((C3753) obj));
                return c2225;
            default:
                ArrayList arrayList = ((C7580) obj2).f20555;
                RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
                int i3 = 0;
                for (int size = list.size() - 1; size >= 0; size--) {
                    C2274 c2274 = (C2274) list.get(size);
                    Integer num = (Integer) ((HashMap) obj).get(c2274);
                    if (num != null) {
                        int iIntValue = num.intValue();
                        float fMo4247 = c2274.f6603.mo4247();
                        if ((iIntValue & 1) != 0) {
                            rectF.left = fMo4247;
                        }
                        if ((iIntValue & 2) != 0) {
                            rectF.top = fMo4247;
                        }
                        if ((iIntValue & 4) != 0) {
                            rectF.right = fMo4247;
                        }
                        if ((iIntValue & 8) != 0) {
                            rectF.bottom = fMo4247;
                        }
                        i3 |= iIntValue;
                    }
                }
                C7660.m12898(c2225.f6520.mo4042(519), c2225.f6520.mo4042(64));
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    C7582 c7582 = (C7582) arrayList.get(size2);
                    C7660 c7660 = c7582.f20561;
                    ArrayList arrayList2 = c7582.f20564;
                    for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
                        ((AbstractC7584) arrayList2.get(size3)).getClass();
                        if ((0 & i3) != 0) {
                            throw null;
                        }
                    }
                }
                return c2225;
        }
    }

    @Override // androidx.core.view.AbstractC2279
    /* JADX INFO: renamed from: 飘花落叶言子苏哲世楪兰 */
    public final void mo1456(C2274 c2274) {
        int i = this.f11671;
        Object obj = this.f11669;
        switch (i) {
            case 0:
                ((C3752) obj).f11659 = true;
                break;
            default:
                ArrayList arrayList = ((C7580) obj).f20555;
                if ((c2274.f6603.mo4244() & 519) != 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ((C7582) arrayList.get(size)).f20560++;
                    }
                }
                break;
        }
    }

    @Override // androidx.core.view.AbstractC2279
    /* JADX INFO: renamed from: 飘花落叶言子苏哲兰楪世 */
    public C0076 mo1457(C2274 c2274, C0076 c0076) {
        switch (this.f11671) {
            case 1:
                if ((c2274.f6603.mo4244() & 519) != 0) {
                    C7660 c7660 = (C7660) c0076.f228;
                    C7660 c76602 = (C7660) c0076.f227;
                    int i = c7660.f20813 != c76602.f20813 ? 1 : 0;
                    if (c7660.f20812 != c76602.f20812) {
                        i |= 2;
                    }
                    if (c7660.f20811 != c76602.f20811) {
                        i |= 4;
                    }
                    if (c7660.f20810 != c76602.f20810) {
                        i |= 8;
                    }
                    ((HashMap) this.f11670).put(c2274, Integer.valueOf(i));
                }
                break;
        }
        return c0076;
    }

    @Override // androidx.core.view.AbstractC2279
    /* JADX INFO: renamed from: 飘花落叶言子苏哲楪世兰 */
    public final void mo1458(C2274 c2274) {
        int i = this.f11671;
        Object obj = this.f11669;
        switch (i) {
            case 0:
                int i2 = DialogXBaseRelativeLayout.f11618;
                ((C3752) obj).f11659 = false;
                break;
            default:
                ArrayList arrayList = ((C7580) obj).f20555;
                if ((c2274.f6603.mo4244() & 519) != 0) {
                    ((HashMap) this.f11670).remove(c2274);
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        C7582 c7582 = (C7582) arrayList.get(size);
                        int i3 = c7582.f20560;
                        boolean z = i3 > 0;
                        int i4 = i3 - 1;
                        c7582.f20560 = i4;
                        if (z && i4 == 0) {
                            c7582.m12774();
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3755(C3752 c3752, C3753 c3753) {
        super(1);
        this.f11669 = c3752;
        this.f11670 = c3753;
    }
}
