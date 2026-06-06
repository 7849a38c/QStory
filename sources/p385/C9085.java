package p385;

import android.content.Context;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.impl.types.C4870;
import p215.C7950;
import p215.C7953;
import p216.C7954;
import p217.AbstractC7964;
import p257.C8208;
import p257.C8223;
import p261.AbstractC8244;
import p341.C8812;
import p388.C9099;
import top.suzhelan.plugin.sdk.online.presenter.C5805;
import top.suzhelan.plugin.sdk.online.widget.CustomRecycleView;

/* JADX INFO: renamed from: 飘花落叶言苏楪兰世哲子.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C9085 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public ProgressBar f25375;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public CustomRecycleView f25376;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public View f25377;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C5805 f25378;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8223 f25379;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Context f25380;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public boolean f25381;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final int f25382;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public List f25383;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public TextView f25384;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public TextView f25385;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public int f25386;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public int f25387;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public C8812 f25388;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public C4870 f25389;

    public C9085(Context context) {
        this.f25380 = context;
        C8223 c8223 = new C8223();
        c8223.f22703 = AbstractC8244.f22823;
        c8223.f22702 = -1.0f;
        c8223.f22705 = true;
        c8223.f22701 = c8223;
        this.f25379 = c8223;
        this.f25378 = new C5805(this);
        this.f25386 = 1;
        this.f25387 = 1;
        this.f25382 = 20;
        EmptyList emptyList = EmptyList.INSTANCE;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final void m14591(C9085 c9085) {
        int i;
        if (c9085.f25381 || (i = c9085.f25386) >= c9085.f25387) {
            return;
        }
        c9085.f25381 = true;
        c9085.f25378.m11163(i + 1, c9085.f25382, new C9087(c9085, 4), new C9087(c9085, 5));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m14592(C9099 c9099, boolean z) {
        ArrayList arrayList;
        this.f25386 = c9099.getPage();
        this.f25387 = c9099.getTotalPages();
        if (z) {
            ProgressBar progressBar = this.f25375;
            if (progressBar == null) {
                AbstractC4394.m8918("isLoading");
                throw null;
            }
            progressBar.setVisibility(8);
            this.f25383 = c9099.getList();
            TextView textView = this.f25385;
            if (textView == null) {
                AbstractC4394.m8918("tvTitle");
                throw null;
            }
            textView.setText("我的消息 (" + c9099.getList().size() + "/" + c9099.getTotal() + ")");
            C8812 c8812 = this.f25388;
            if (c8812 == null) {
                AbstractC4394.m8918("adapter");
                throw null;
            }
            AbstractC7964.m13418(c8812, c9099.getList());
        } else {
            C8812 c88122 = this.f25388;
            if (c88122 == null) {
                AbstractC4394.m8918("adapter");
                throw null;
            }
            List list = c9099.getList();
            list.getClass();
            if (!list.isEmpty()) {
                c88122.f22043.getClass();
                int size = c88122.f22043.size();
                List list2 = c88122.f22043;
                if (list2 instanceof ArrayList) {
                    arrayList = (ArrayList) list2;
                } else {
                    arrayList = new ArrayList(c88122.f22043);
                    c88122.f22043 = arrayList;
                }
                if (arrayList.addAll(list)) {
                    c88122.m4797(size, list.size());
                }
            }
            this.f25381 = false;
        }
        int i = this.f25386;
        int i2 = this.f25387;
        C4870 c4870 = this.f25389;
        if (i >= i2) {
            if (c4870 == null) {
                AbstractC4394.m8918("helper");
                throw null;
            }
            ((C7954) c4870.f14160).m13409(new C7950(true));
            return;
        }
        if (c4870 == null) {
            AbstractC4394.m8918("helper");
            throw null;
        }
        ((C7954) c4870.f14160).m13409(new C7950(false));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m14593(String str, boolean z) {
        if (z) {
            ProgressBar progressBar = this.f25375;
            if (progressBar == null) {
                AbstractC4394.m8918("isLoading");
                throw null;
            }
            progressBar.setVisibility(8);
            C8208.m13719(str);
            return;
        }
        this.f25381 = false;
        C4870 c4870 = this.f25389;
        if (c4870 == null) {
            AbstractC4394.m8918("helper");
            throw null;
        }
        ((C7954) c4870.f14160).m13409(new C7953(new Throwable(str)));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m14594(String str) {
        ProgressBar progressBar = this.f25375;
        if (progressBar == null) {
            AbstractC4394.m8918("isLoading");
            throw null;
        }
        progressBar.setVisibility(8);
        C8208.m13719(str);
    }
}
