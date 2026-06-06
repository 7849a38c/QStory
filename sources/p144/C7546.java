package p144;

import androidx.activity.C0031;
import androidx.collection.C0276;
import java.util.LinkedHashSet;
import kotlinx.coroutines.flow.C5266;
import p007.AbstractC6133;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子兰楪苏哲世.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7546 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final LinkedHashSet f20439;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final LinkedHashSet f20440;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C0031 f20443;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public boolean f20442 = true;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7550 f20441 = new C7550();

    public C7546(C0031 c0031) {
        this.f20443 = c0031;
        new LinkedHashSet();
        this.f20440 = new LinkedHashSet();
        this.f20439 = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m12741(C7546 c7546, AbstractC7544 abstractC7544) {
        c7546.getClass();
        abstractC7544.getClass();
        if (c7546.f20440.add(abstractC7544)) {
            C7550 c7550 = c7546.f20441;
            c7550.getClass();
            if (abstractC7544.f20433 != null) {
                C0276.m848(abstractC7544, "Handler '", "' is already registered with a dispatcher");
                return;
            }
            c7550.f20451.addFirst(abstractC7544);
            abstractC7544.f20433 = c7546;
            c7550.m12746();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m12742(AbstractC7551 abstractC7551, C7547 c7547) {
        if (this.f20442) {
            C7550 c7550 = this.f20441;
            c7550.getClass();
            if (c7550.f20459 != 0) {
                return;
            }
            AbstractC7544 abstractC7544M12745 = c7550.m12745(-1);
            c7550.f20450 = abstractC7544M12745;
            c7550.f20459 = -1;
            c7550.f20458 = abstractC7551;
            if (c7547 != null) {
                if (abstractC7544M12745 != null) {
                    new C7555(c7547, -1);
                    abstractC7544M12745.mo66(c7547);
                }
                C5266 c5266 = c7550.f20455;
                C7555 c7555 = new C7555(c7547, -1);
                c5266.getClass();
                c5266.m10307(null, c7555);
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m12743(C7553 c7553, int i) {
        if (i != 1 && i != 0) {
            C5880.m11232(AbstractC6133.m11556(i, "Unsupported priority value: "));
        } else if (this.f20439.add(c7553)) {
            this.f20441.m12747(this, c7553, i);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m12744(AbstractC7551 abstractC7551) {
        if (this.f20439.add(abstractC7551)) {
            this.f20441.m12747(this, abstractC7551, -1);
        }
    }
}
