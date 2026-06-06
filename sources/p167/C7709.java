package p167;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.AbstractC2402;
import androidx.lifecycle.InterfaceC2388;
import androidx.lifecycle.InterfaceC2409;

/* JADX INFO: renamed from: 飘花落叶言子哲苏兰楪世.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7709 implements InterfaceC2409 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ AbstractC2402 f20931;

    public C7709(EmojiCompatInitializer emojiCompatInitializer, AbstractC2402 abstractC2402) {
        this.f20931 = abstractC2402;
    }

    @Override // androidx.lifecycle.InterfaceC2409
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo3527(InterfaceC2388 interfaceC2388) {
        (Build.VERSION.SDK_INT >= 28 ? AbstractC7690.m12950(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC7699(), 500L);
        this.f20931.mo4492(this);
    }
}
