package p319;

import android.view.View;
import p052.InterfaceC6554;
import top.suzhelan.qstory.ui.views.CustomMaterialCheckBox;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲子楪.飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC8690 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ CustomMaterialCheckBox f24503;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f24504;

    public /* synthetic */ ViewOnClickListenerC8690(CustomMaterialCheckBox customMaterialCheckBox, int i) {
        this.f24504 = i;
        this.f24503 = customMaterialCheckBox;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f24504;
        CustomMaterialCheckBox customMaterialCheckBox = this.f24503;
        switch (i) {
            case 0:
                customMaterialCheckBox.setChecked(!customMaterialCheckBox.f16258);
                break;
            case 1:
                customMaterialCheckBox.setChecked(!customMaterialCheckBox.f16258);
                break;
            default:
                customMaterialCheckBox.setChecked(!customMaterialCheckBox.f16258);
                InterfaceC6554 interfaceC6554 = customMaterialCheckBox.f16262;
                if (interfaceC6554 != null) {
                    interfaceC6554.invoke(Boolean.valueOf(customMaterialCheckBox.f16258));
                }
                break;
        }
    }
}
