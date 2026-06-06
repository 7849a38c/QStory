package androidx.activity;

import android.content.Intent;
import android.content.IntentSender;
import androidx.profileinstaller.C2444;
import androidx.profileinstaller.InterfaceC2440;
import com.bumptech.glide.AbstractC3056;
import com.kongzue.dialogx.dialogs.WaitDialog$TYPE;
import kotlin.jvm.internal.Ref$IntRef;
import p124.C7409;
import p171.C7720;
import p171.InterfaceC7723;
import p257.AbstractC8207;

/* JADX INFO: renamed from: androidx.activity.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0052 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ Object f107;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f108;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ int f109;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f110;

    public /* synthetic */ RunnableC0052(int i, int i2, Object obj, Object obj2) {
        this.f110 = i2;
        this.f108 = obj;
        this.f109 = i;
        this.f107 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f110;
        Object obj = this.f107;
        int i2 = this.f109;
        Object obj2 = this.f108;
        switch (i) {
            case 0:
                C0050 c0050 = (C0050) obj2;
                Object obj3 = ((C7409) obj).f20103;
                String str = (String) c0050.f20988.get(Integer.valueOf(i2));
                if (str != null) {
                    C7720 c7720 = (C7720) c0050.f20984.get(str);
                    if ((c7720 != null ? c7720.f20978 : null) != null) {
                        InterfaceC7723 interfaceC7723 = c7720.f20978;
                        if (c0050.f20985.remove(str)) {
                            interfaceC7723.mo4414(obj3);
                        }
                    } else {
                        c0050.f20989.remove(str);
                        c0050.f20983.put(str, obj3);
                    }
                    break;
                }
                break;
            case 1:
                ((C0050) obj2).m13004(i2, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                break;
            case 2:
                ((InterfaceC2440) ((C2444) obj2).f7123).mo4155(i2, obj);
                break;
            default:
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj2;
                StringBuilder sb = new StringBuilder();
                sb.append(AbstractC3056.m6668(-3540564885826195123L));
                sb.append(AbstractC3056.m6668(-3540565358272597683L) + i2 + AbstractC3056.m6668(-3540565336797761203L));
                sb.append(AbstractC3056.m6668(-3540565293848088243L) + ((Ref$IntRef) obj).element + AbstractC3056.m6668(-3540565276668219059L));
                if (ref$IntRef.element > 0) {
                    sb.append(AbstractC3056.m6668(-3540565263783317171L) + ref$IntRef.element + AbstractC3056.m6668(-3540565276668219059L));
                }
                String string = sb.toString();
                if (ref$IntRef.element <= 0) {
                    AbstractC8207.m13718(string, WaitDialog$TYPE.SUCCESS, 2500L);
                } else {
                    AbstractC8207.m13718(string, WaitDialog$TYPE.WARNING, 3500L);
                }
                break;
        }
    }
}
