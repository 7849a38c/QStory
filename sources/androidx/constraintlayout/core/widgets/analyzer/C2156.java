package androidx.constraintlayout.core.widgets.analyzer;

import androidx.activity.AbstractC0053;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import p007.AbstractC6133;
import p203.AbstractC7882;
import p203.C7873;
import p203.C7874;
import p206.C7906;
import p305.C8628;

/* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.analyzer.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2156 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static int f6368;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public int f6369;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public ArrayList f6370;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public int f6371;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int f6372;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public ArrayList f6373;

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.f6371;
        sb.append(i == 0 ? "Horizontal" : i == 1 ? "Vertical" : i == 2 ? "Both" : "Unknown");
        sb.append(" [");
        String strM147 = AbstractC0053.m147(sb, "] <", this.f6372);
        for (C7874 c7874 : this.f6373) {
            StringBuilder sbM11553 = AbstractC6133.m11553(strM147, " ");
            sbM11553.append(c7874.f21752);
            strM147 = sbM11553.toString();
        }
        return strM147.concat(" >");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m3895(int i, C2156 c2156) {
        int i2 = c2156.f6372;
        for (C7874 c7874 : this.f6373) {
            ArrayList arrayList = c2156.f6373;
            if (!arrayList.contains(c7874)) {
                arrayList.add(c7874);
            }
            if (i == 0) {
                c7874.f21746 = i2;
            } else {
                c7874.f21747 = i2;
            }
        }
        this.f6369 = i2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int m3896(C7906 c7906, int i) {
        int iM13334;
        int iM133342;
        ArrayList arrayList = this.f6373;
        if (arrayList.size() == 0) {
            return 0;
        }
        C7873 c7873 = (C7873) ((C7874) arrayList.get(0)).f21692;
        c7906.m13341();
        c7873.mo13225(c7906, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((C7874) arrayList.get(i2)).mo13225(c7906, false);
        }
        if (i == 0 && c7873.f21679 > 0) {
            AbstractC7882.m13269(c7873, c7906, arrayList, 0);
        }
        if (i == 1 && c7873.f21673 > 0) {
            AbstractC7882.m13269(c7873, c7906, arrayList, 1);
        }
        try {
            c7906.m13347();
        } catch (Exception e) {
            System.err.println(e.toString() + "\n" + Arrays.toString(e.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.f6370 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            C7874 c7874 = (C7874) arrayList.get(i3);
            C8628 c8628 = new C8628(6);
            new WeakReference(c7874);
            C7906.m13334(c7874.f21711);
            C7906.m13334(c7874.f21710);
            C7906.m13334(c7874.f21701);
            C7906.m13334(c7874.f21700);
            C7906.m13334(c7874.f21703);
            this.f6370.add(c8628);
        }
        if (i == 0) {
            iM13334 = C7906.m13334(c7873.f21711);
            iM133342 = C7906.m13334(c7873.f21701);
            c7906.m13341();
        } else {
            iM13334 = C7906.m13334(c7873.f21710);
            iM133342 = C7906.m13334(c7873.f21700);
            c7906.m13341();
        }
        return iM133342 - iM13334;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m3897(ArrayList arrayList) {
        int size = this.f6373.size();
        if (this.f6369 != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                C2156 c2156 = (C2156) arrayList.get(i);
                if (this.f6369 == c2156.f6372) {
                    m3895(this.f6371, c2156);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }
}
