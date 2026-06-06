package p319;

import android.view.View;
import p052.InterfaceC6554;
import top.suzhelan.qstory.ui.views.CustomMaterialSwitch;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲子楪.飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC8691 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ CustomMaterialSwitch f24505;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f24506;

    public /* synthetic */ ViewOnClickListenerC8691(CustomMaterialSwitch customMaterialSwitch, int i) {
        this.f24506 = i;
        this.f24505 = customMaterialSwitch;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f24506;
        CustomMaterialSwitch customMaterialSwitch = this.f24505;
        switch (i) {
            case 0:
                customMaterialSwitch.setChecked(!customMaterialSwitch.f16272);
                break;
            default:
                customMaterialSwitch.setChecked(!customMaterialSwitch.f16272);
                InterfaceC6554 interfaceC6554 = customMaterialSwitch.f16271;
                if (interfaceC6554 != null) {
                    interfaceC6554.invoke(Boolean.valueOf(customMaterialSwitch.f16272));
                }
                break;
        }
    }
}
