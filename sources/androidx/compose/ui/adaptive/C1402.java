package androidx.compose.ui.adaptive;

import android.hardware.input.InputManager;
import android.view.InputDevice;
import p053.AbstractC6557;
import top.linl.dexparser.bean.DexMap;

/* JADX INFO: renamed from: androidx.compose.ui.adaptive.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1402 implements InputManager.InputDeviceListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ InputManager f4057;

    public C1402(InputManager inputManager, AbstractC1399 abstractC1399) {
        this.f4057 = inputManager;
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceAdded(int i) {
        m2530();
        throw null;
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceChanged(int i) {
        m2530();
        throw null;
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceRemoved(int i) {
        m2530();
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m2530() {
        InputManager inputManager = this.f4057;
        if (inputManager != null) {
            String str = "None";
            for (int i : inputManager.getInputDeviceIds()) {
                InputDevice inputDevice = inputManager.getInputDevice(i);
                if (inputDevice != null) {
                    if (AbstractC6557.m12013(inputDevice, DexMap.TYPE_STRING_DATA_ITEM) || AbstractC6557.m12013(inputDevice, 16386) || AbstractC6557.m12013(inputDevice, 1048584)) {
                        break;
                    }
                    if (AbstractC6557.m12013(inputDevice, DexMap.TYPE_ANNOTATION_SET_REF_LIST)) {
                        str = "Coarse";
                    } else if (str.equals("None") && (AbstractC6557.m12013(inputDevice, 16777232) || AbstractC6557.m12013(inputDevice, 1025))) {
                        str = "Blunt";
                    }
                }
            }
        }
        throw null;
    }
}
