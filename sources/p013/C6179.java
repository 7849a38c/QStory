package p013;

import androidx.activity.AbstractC0053;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import p012.C6161;
import p012.C6162;
import p012.C6163;
import p017.AbstractC6235;
import p019.AbstractC6238;

/* JADX INFO: renamed from: 飘花落叶言世兰楪哲苏子.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6179 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final ConcurrentLinkedQueue f16916;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C6163 f16917;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6162 f16918;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f16919;

    public C6179(C6161 c6161) {
        c6161.getClass();
        TimeUnit.MINUTES.getClass();
        this.f16919 = 300000000000L;
        this.f16918 = c6161.m11587();
        this.f16917 = new C6163(this, AbstractC0053.m146(new StringBuilder(), AbstractC6235.f17188, " ConnectionPool connection closer"));
        this.f16916 = new ConcurrentLinkedQueue();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int m11633(C6178 c6178, long j) {
        TimeZone timeZone = AbstractC6235.f17189;
        ArrayList arrayList = c6178.f16909;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String str = "A connection to " + c6178.f16903.f16940.f17053 + " was leaked. Did you forget to close a response body?";
                AbstractC6238 abstractC6238 = AbstractC6238.f17193;
                AbstractC6238.f17193.mo11723(((C6183) reference).f16924, str);
                arrayList.remove(i);
                if (arrayList.isEmpty()) {
                    c6178.f16907 = j - this.f16919;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
