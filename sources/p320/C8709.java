package p320;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.view.View;
import androidx.appcompat.app.C0081;
import com.bumptech.glide.AbstractC3056;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import java.util.Calendar;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p035.AbstractC6336;
import p162.AbstractC7648;
import p331.C8795;
import p336.AbstractC8801;
import p391.C9111;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲楪子.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C8709 extends AbstractC8801 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static final /* synthetic */ int f24571 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final ExecutorService f24572 = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C9111 f24573 = new C9111(AbstractC3056.m6668(-3540416172583571123L), 0);

    static {
        AbstractC3056.m6668(-3540416172583571123L);
        AbstractC3056.m6668(-3540414342927503027L);
        AbstractC3056.m6668(-3540414652165148339L);
        AbstractC3056.m6668(-3540414716589657779L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static void m14387(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(AbstractC3056.m6668(-3540414759539330739L));
        Intent intent = new Intent(AbstractC3056.m6668(-3540414716589657779L));
        intent.setPackage(context.getPackageName());
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
        alarmManager.cancel(broadcast);
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        alarmManager.setExactAndAllowWhileIdle(0, calendar.getTimeInMillis(), broadcast);
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Context context = AbstractC6336.f17458;
        AbstractC7648.m12879(context, new C0081(this, 1), new IntentFilter(AbstractC3056.m6668(-3540414716589657779L)), null, null, 4);
        m14387(context);
        this.f24572.execute(new RunnableC8710(this, 0));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540414467481554611L);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final View.OnClickListener mo11192() {
        return new ViewOnClickListenerC3182(this, 20);
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final boolean mo11255(C8795 c8795) {
        return true;
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final boolean mo11257(C8795 c8795) {
        return c8795.f24756.intValue() >= 1;
    }
}
