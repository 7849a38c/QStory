package p033;

import android.widget.CompoundButton;

/* JADX INFO: renamed from: 飘花落叶言世哲楪兰子苏.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6319 implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ String f17421;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f17422;

    public /* synthetic */ C6319(String str, int i) {
        this.f17422 = i;
        this.f17421 = str;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i = this.f17422;
        String str = this.f17421;
        switch (i) {
            case 0:
                if (compoundButton.isPressed() && z) {
                    AbstractC6329.f17446 = str;
                    break;
                }
                break;
            default:
                if (compoundButton.isPressed() && z) {
                    AbstractC6329.f17446 = str;
                    break;
                }
                break;
        }
    }
}
