package com.google.android.material.datepicker;

import com.bumptech.glide.AbstractC3056;
import java.util.concurrent.ConcurrentHashMap;
import org.luckypray.dexkit.C5742;
import p367.AbstractC8950;
import p367.C8949;

/* JADX INFO: renamed from: com.google.android.material.datepicker.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3143 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ long f10369;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f10370;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f10371;

    public /* synthetic */ RunnableC3143(Object obj, long j, int i) {
        this.f10371 = i;
        this.f10370 = obj;
        this.f10369 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10371) {
            case 0:
                AbstractC3142 abstractC3142 = (AbstractC3142) this.f10370;
                abstractC3142.f10368.setError(String.format(abstractC3142.f10361, AbstractC3056.m6686(this.f10369).replace(' ', (char) 160)));
                abstractC3142.mo7150();
                return;
            default:
                C8949 c8949 = (C8949) this.f10370;
                long j = this.f10369;
                synchronized (c8949.f25171) {
                    if (c8949.f25167.get()) {
                        return;
                    }
                    if (c8949.f25172 != 0) {
                        return;
                    }
                    if (c8949.f25169 != j) {
                        return;
                    }
                    c8949.f25166 = null;
                    if (c8949.f25170) {
                        return;
                    }
                    ConcurrentHashMap concurrentHashMap = AbstractC8950.f25175;
                    String str = c8949.f25164;
                    C5742 c5742 = c8949.f25163;
                    str.getClass();
                    c5742.getClass();
                    if (AbstractC8950.f25175.remove(str, c5742) && !c8949.f25167.get()) {
                        boolean zM14541 = c8949.m14541();
                        AbstractC8950.m14543(c8949.f25164, c8949.f25163);
                        if (zM14541) {
                            c8949.f25168.invoke();
                            return;
                        }
                        return;
                    }
                    return;
                }
        }
    }
}
