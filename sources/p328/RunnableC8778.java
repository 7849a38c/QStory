package p328;

import com.bumptech.glide.AbstractC3056;
import java.util.concurrent.TimeUnit;
import p010.AbstractC6154;
import p041.AbstractC6433;
import p041.AbstractC6435;
import p041.AbstractC6437;

/* JADX INFO: renamed from: 飘花落叶言苏世哲子楪兰.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC8778 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final /* synthetic */ Integer f24723;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ String f24724;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final /* synthetic */ String f24725;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final /* synthetic */ C8781 f24726;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ long f24727;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ String f24728;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ String f24729;

    public RunnableC8778(C8781 c8781, String str, long j, String str2, String str3, Integer num, String str4) {
        this.f24726 = c8781;
        this.f24729 = str;
        this.f24727 = j;
        this.f24728 = str2;
        this.f24724 = str3;
        this.f24723 = num;
        this.f24725 = str4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            TimeUnit.MILLISECONDS.sleep(Long.parseLong(String.valueOf(this.f24726.f24732.m11807(0, AbstractC3056.m6668(-3540398309814587059L)))));
        } catch (InterruptedException unused) {
        }
        String strValueOf = String.valueOf(this.f24727);
        int iIntValue = this.f24723.intValue();
        String str = this.f24725;
        String str2 = this.f24729;
        String str3 = this.f24728;
        String str4 = this.f24724;
        try {
            if (iIntValue == 1) {
                AbstractC6435.m11938(str3, String.valueOf(iIntValue), str4, str2, strValueOf);
            } else if (iIntValue == 32) {
                AbstractC6433.m11936(str3, String.valueOf(iIntValue), str4, str, str2);
            } else if (iIntValue == 65536 || iIntValue != 1024) {
            } else {
                AbstractC6437.m11939(str3, String.valueOf(iIntValue), str4, str2, strValueOf);
            }
        } catch (Exception e) {
            String strM6668 = AbstractC3056.m6668(-3540475073765068467L);
            String str5 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
        }
    }
}
