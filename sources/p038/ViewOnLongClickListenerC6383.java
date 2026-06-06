package p038;

import android.view.View;
import p033.AbstractC6329;
import p273.AbstractC8336;
import p273.C8335;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnLongClickListenerC6383 implements View.OnLongClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f17530 = 0;

    public /* synthetic */ ViewOnLongClickListenerC6383() {
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        switch (this.f17530) {
            case 0:
                AbstractC6329.m11882(view.getContext());
                return true;
            default:
                return false;
        }
    }

    public /* synthetic */ ViewOnLongClickListenerC6383(AbstractC8336 abstractC8336, C8335 c8335) {
    }
}
