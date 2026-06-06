package top.suzhelan.qstory.ui.activity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.compose.AbstractC0007;
import androidx.compose.animation.core.C0325;
import androidx.compose.foundation.layout.C0640;
import androidx.compose.material.ripple.RunnableC1107;
import androidx.compose.runtime.C1324;
import androidx.compose.runtime.InterfaceC1373;
import androidx.compose.runtime.internal.C1242;
import androidx.compose.ui.platform.RunnableC1898;
import androidx.core.view.AbstractC2216;
import androidx.core.view.AbstractC2267;
import androidx.core.view.C2215;
import bsh.C2632;
import com.bumptech.glide.AbstractC3055;
import com.bumptech.glide.AbstractC3056;
import com.google.gson.C3251;
import com.google.gson.C3252;
import java.util.ArrayList;
import kotlin.C5175;
import kotlin.Metadata;
import lin.xposed.hook.javaplugin.view.C5548;
import lin.xposed.hook.view.main.itemview.info.ItemUiInfoManager;
import net.bytebuddy.description.method.MethodDescription;
import p257.C8204;
import p331.C8795;
import p335.AbstractC8800;
import p342.C8817;
import p348.InterfaceC8857;
import p349.C8861;
import p352.RunnableC8868;
import p398.C9149;
import top.sacz.xphelper.activity.BaseComposeActivity;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Ltop/suzhelan/qstory/ui/activity/SettingActivity;", "Ltop/sacz/xphelper/activity/BaseComposeActivity;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "Lkotlin/飘花落叶言子楪兰苏哲世;", "applyImmersiveSystemBars", "", "isDarkModeEnabled", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "hasFocus", "onWindowFocusChanged", "(Z)V", "Companion", "top/suzhelan/qstory/ui/activity/飘花落叶言子楪世苏兰哲", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class SettingActivity extends BaseComposeActivity {
    public static final int $stable = 8;
    public static final C5953 Companion = new C5953();
    private static boolean isSponsorDialog = true;

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyImmersiveSystemBars() {
        AbstractC3055.m6621(this);
        AbstractC2267.m4220(getWindow(), false);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        boolean zIsDarkModeEnabled = isDarkModeEnabled();
        C2215 c2215 = new C2215(getWindow(), getWindow().getDecorView());
        boolean z = !zIsDarkModeEnabled;
        AbstractC2216 abstractC2216 = c2215.f6497;
        abstractC2216.mo4003(z);
        abstractC2216.mo4004(z);
    }

    private final boolean isDarkModeEnabled() {
        return (getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C5175 onCreate$lambda$0(SettingActivity settingActivity, InterfaceC1373 interfaceC1373, int i) {
        AbstractC3056.m6668(-3540787231988141747L);
        C1324 c1324 = (C1324) interfaceC1373;
        if (c1324.m2333(i & 1, (i & 3) != 2)) {
            AbstractC5954.m11277(settingActivity, null, c1324, 0);
        } else {
            c1324.m2329();
        }
        return C5175.f14739;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onResume$lambda$0() {
        C8795 c8795 = new C8795();
        c8795.f24758 = AbstractC3056.m6668(-3540499731172314803L);
        c8795.f24757 = AbstractC3056.m6668(-3540653606965628595L);
        int i = 0;
        c8795.f24756 = 0;
        c8795.f24755 = AbstractC3056.m6668(-3540653606965628595L);
        C8795 c87952 = (C8795) new C8817().m14462(C8795.class, AbstractC3056.m6668(-3540653632735432371L));
        if (c87952 != null) {
            c8795 = c87952;
        }
        Integer num = c8795.f24756;
        if (num != null && num.intValue() == 0 && isSponsorDialog) {
            C8861 c8861 = C8861.f24973;
            C3251 c3251 = new C3251();
            c3251.m7347();
            C3252 c3252M7348 = c3251.m7348();
            C0325 c0325 = new C0325(19);
            c0325.m971(AbstractC3056.m6668(-3540785410922008243L));
            C8861.f24973.getClass();
            c0325.f1095 = C8861.m14507(false);
            ((ArrayList) c0325.f1094).add(new C9149(c3252M7348));
            Object objM547 = c0325.m970().m547(InterfaceC8857.class);
            AbstractC3056.m6668(-3540785840418737843L);
            objM547.getClass();
            C8204 c8204 = new C8204();
            c8204.f22614 = AbstractC3056.m6668(-3540766126518849203L);
            c8204.mo13703();
            c8204.mo13702(false);
            c8204.mo13704(AbstractC3056.m6668(-3540766113633947315L));
            c8204.mo13701(AbstractC3056.m6668(-3540766899612962483L), new C5548(4));
            c8204.m13713();
            AbstractC8800.f24774.execute(new RunnableC8868(c8204, i));
            isSponsorDialog = false;
        }
    }

    @Override // top.sacz.xphelper.activity.BaseComposeActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applyImmersiveSystemBars();
        C8795 c8795 = new C8795();
        c8795.f24758 = AbstractC3056.m6668(-3540499731172314803L);
        c8795.f24757 = AbstractC3056.m6668(-3540653606965628595L);
        c8795.f24756 = 0;
        c8795.f24755 = AbstractC3056.m6668(-3540653606965628595L);
        C8795 c87952 = (C8795) new C8817().m14462(C8795.class, AbstractC3056.m6668(-3540653632735432371L));
        if (c87952 != null) {
            c8795 = c87952;
        }
        if (c8795.f24756.intValue() < 0) {
            System.exit(0);
            C2632.m5294(AbstractC3056.m6668(-3540419273549958835L));
        } else {
            ItemUiInfoManager.init();
            AbstractC0007.m17(this, new C1242(-601330180, true, new C0640(this, 10)));
            getWindow().getDecorView().post(new RunnableC1107(this, 14));
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        applyImmersiveSystemBars();
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC1898(5), 500L);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            applyImmersiveSystemBars();
        }
    }
}
