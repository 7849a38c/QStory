package p033;

import android.content.DialogInterface;
import p040.AbstractC6426;

/* JADX INFO: renamed from: 飘花落叶言世哲楪兰子苏.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DialogInterfaceOnDismissListenerC6326 implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f17443;

    public /* synthetic */ DialogInterfaceOnDismissListenerC6326(int i) {
        this.f17443 = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f17443) {
            case 0:
                String str = AbstractC6329.f17446;
                break;
            default:
                AbstractC6426.f17611.setVisibility(0);
                break;
        }
    }
}
