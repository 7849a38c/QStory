package com.kongzue.dialogx.util;

import android.widget.RelativeLayout;
import com.kongzue.dialogx.interfaces.InterfaceC3745;
import com.kongzue.dialogx.util.views.MaxRelativeLayout;
import p257.C8219;
import p257.C8223;
import p257.C8235;
import p257.C8236;

/* JADX INFO: renamed from: com.kongzue.dialogx.util.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3766 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public float f11721;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public float f11722;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public boolean f11723;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public void m8104(C8223 c8223, C8219 c8219) {
        RelativeLayout relativeLayout;
        if (c8223 == null || c8219 == null || (relativeLayout = c8219.f22683) == null) {
            return;
        }
        boolean z = c8223.f22705;
        RelativeLayout relativeLayout2 = c8219.f22682;
        InterfaceC3745 interfaceC3745 = c8219.f22689;
        if (z) {
            if (interfaceC3745 == null) {
                relativeLayout = relativeLayout2;
            }
            relativeLayout.setOnTouchListener(new ViewOnTouchListenerC3769(this, c8219, c8223));
        } else {
            if (interfaceC3745 == null) {
                relativeLayout = relativeLayout2;
            }
            if (interfaceC3745 != null) {
                interfaceC3745.mo8078(false);
            }
            relativeLayout.setOnTouchListener(null);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public void m8105(C8236 c8236, C8235 c8235) {
        MaxRelativeLayout maxRelativeLayout;
        if (c8236 == null || c8235 == null || (maxRelativeLayout = c8235.f22738) == null || c8235.f22752 == null) {
            return;
        }
        if (c8236.m13743()) {
            maxRelativeLayout.setOnTouchListener(new ViewOnTouchListenerC3767(this, c8236, c8235, maxRelativeLayout));
            return;
        }
        InterfaceC3745 interfaceC3745 = c8235.f22752;
        if (interfaceC3745 != null) {
            interfaceC3745.mo8078(false);
        }
        maxRelativeLayout.setOnTouchListener(null);
    }
}
