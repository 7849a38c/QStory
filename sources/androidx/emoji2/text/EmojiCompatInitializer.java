package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.AbstractC2402;
import androidx.lifecycle.InterfaceC2388;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import p133.C7503;
import p133.InterfaceC7502;
import p167.C7693;
import p167.C7707;
import p167.C7708;
import p167.C7709;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC7502 {
    @Override // p133.InterfaceC7502
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Object mo4314(Context context) {
        Object objM12698;
        C7693 c7693 = new C7693(new C7707(context));
        c7693.f7309 = 1;
        if (C7708.f20920 == null) {
            synchronized (C7708.f20921) {
                try {
                    if (C7708.f20920 == null) {
                        C7708.f20920 = new C7708(c7693);
                    }
                } finally {
                }
            }
        }
        C7503 c7503M12697 = C7503.m12697(context);
        c7503M12697.getClass();
        synchronized (C7503.f20374) {
            try {
                objM12698 = c7503M12697.f20378.get(ProcessLifecycleInitializer.class);
                if (objM12698 == null) {
                    objM12698 = c7503M12697.m12698(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        AbstractC2402 lifecycle = ((InterfaceC2388) objM12698).getLifecycle();
        lifecycle.mo4493(new C7709(this, lifecycle));
        return Boolean.TRUE;
    }

    @Override // p133.InterfaceC7502
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final List mo4315() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
