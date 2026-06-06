package p035;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.app.RunnableC0062;
import lin.xposed.hook.view.main.MainSettingActivity;

/* JADX INFO: renamed from: 飘花落叶言世哲楪子兰苏.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC6332 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Activity f17452;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f17453;

    public /* synthetic */ ViewOnClickListenerC6332(Activity activity, int i) {
        this.f17453 = i;
        this.f17452 = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f17453) {
            case 0:
                Activity activity = this.f17452;
                activity.startActivity(new Intent(activity, (Class<?>) MainSettingActivity.class));
                break;
            default:
                new Handler(Looper.getMainLooper()).post(new RunnableC0062(this, 16));
                break;
        }
    }
}
