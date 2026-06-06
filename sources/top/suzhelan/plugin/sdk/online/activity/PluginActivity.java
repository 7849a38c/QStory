package top.suzhelan.plugin.sdk.online.activity;

import android.os.Bundle;
import android.view.View;
import androidx.activity.AbstractC0047;
import androidx.activity.C0013;
import androidx.activity.C0016;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.AbstractC2193;
import androidx.core.view.AbstractC2270;
import androidx.core.view.C2225;
import com.bumptech.glide.load.engine.C3004;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.DialogX$THEME;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p033.AbstractC6321;
import p164.C7660;
import p257.C8204;
import p257.C8223;
import p257.RunnableC8230;
import p261.AbstractC8244;
import p277.C8354;
import p319.C8681;
import p319.C8682;
import p355.C8890;
import p388.C9096;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ltop/suzhelan/plugin/sdk/online/activity/PluginActivity;", "Landroidx/appcompat/app/AppCompatActivity;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/飘花落叶言子楪兰苏哲世;", "onCreate", "(Landroid/os/Bundle;)V", "", "L飘花落叶言苏楪兰哲子世/飘花落叶言子楪世兰苏哲;", "plugins", "updatePlugins", "(Ljava/util/List;)V", "", "message", "showError", "(Ljava/lang/String;)V", "online-plugin-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PluginActivity extends AppCompatActivity {
    /* JADX INFO: Access modifiers changed from: private */
    public static final C2225 onCreate$lambda$0(View view, C2225 c2225) {
        view.getClass();
        c2225.getClass();
        C7660 c7660Mo4042 = c2225.f6520.mo4042(519);
        c7660Mo4042.getClass();
        view.setPadding(c7660Mo4042.f20813, c7660Mo4042.f20812, c7660Mo4042.f20811, c7660Mo4042.f20810);
        return c2225;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int i = 0;
        AbstractC0047.m133(this, new C0013(0, 0, new C0016(i)), new C0013(AbstractC0047.f97, AbstractC0047.f96, new C0016(i)));
        setContentView(R.layout.activity_plugin);
        View viewFindViewById = findViewById(R.id.activity_plugin_root);
        C8890 c8890 = new C8890(10);
        WeakHashMap weakHashMap = AbstractC2270.f6593;
        AbstractC2193.m3994(viewFindViewById, c8890);
        AbstractC6321 abstractC6321 = AbstractC8244.f22822;
        AbstractC3737.m8047(this);
        AbstractC8244.f22821 = DialogX$THEME.AUTO;
        AbstractC8244.f22822 = new C8354(1);
        C3004 c3004 = new C3004(this, 5);
        C8223 c8223 = (C8223) c3004.f9535;
        c8223.f22706 = new C8681(c3004, (byte) 0);
        if (c8223.f22708 != null) {
            AbstractC3737.m8043(new RunnableC8230(c8223, i));
        }
        C8682 c8682 = new C8682(c3004, 4);
        c8223.f22700 = c8682;
        if (c8223.f11579) {
            c8682.mo8079(c8223.f22701);
        }
        c8223.m13732();
    }

    public final void showError(String message) {
        message.getClass();
        C8204.m13711(message, "错误");
    }

    public final void updatePlugins(List<C9096> plugins) {
        plugins.getClass();
    }
}
