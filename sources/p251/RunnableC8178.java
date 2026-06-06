package p251;

import androidx.appcompat.widget.C0137;
import com.bumptech.glide.AbstractC3054;
import com.bumptech.glide.AbstractC3056;

/* JADX INFO: renamed from: 飘花落叶言楪兰子苏哲世.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC8178 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ SharedPreferencesC8171 f22547;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22548;

    public /* synthetic */ RunnableC8178(SharedPreferencesC8171 sharedPreferencesC8171, int i) {
        this.f22548 = i;
        this.f22547 = sharedPreferencesC8171;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22548) {
            case 0:
                AbstractC3056.m6705(this.f22547);
                return;
            default:
                SharedPreferencesC8171 sharedPreferencesC8171 = this.f22547;
                synchronized (sharedPreferencesC8171) {
                    try {
                        synchronized (sharedPreferencesC8171.f22534) {
                            sharedPreferencesC8171.f22533 = true;
                            sharedPreferencesC8171.f22534.notify();
                            break;
                        }
                        System.nanoTime();
                        if (!AbstractC3056.m6670(sharedPreferencesC8171) && sharedPreferencesC8171.f22524 == 0) {
                            AbstractC3056.m6671(sharedPreferencesC8171);
                        }
                        if (sharedPreferencesC8171.f22537 == null) {
                            sharedPreferencesC8171.f22537 = new C0137(SharedPreferencesC8171.f22511);
                        }
                        if (sharedPreferencesC8171.f22516 == 0) {
                            sharedPreferencesC8171.f22516 = 12;
                        }
                        if (sharedPreferencesC8171.f22528) {
                            AbstractC3056.m6717(sharedPreferencesC8171);
                            AbstractC3054.m6610(sharedPreferencesC8171, "rewrite data");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
