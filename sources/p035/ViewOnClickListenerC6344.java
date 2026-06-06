package p035;

import android.content.Intent;
import android.view.View;
import top.suzhelan.qstory.ui.activity.SettingActivity;

/* JADX INFO: renamed from: 飘花落叶言世哲楪子兰苏.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC6344 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ C6345 f17472;

    public ViewOnClickListenerC6344(C6345 c6345) {
        this.f17472 = c6345;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C6345 c6345 = this.f17472;
        c6345.f17473.startActivity(new Intent(c6345.f17473, (Class<?>) SettingActivity.class));
    }
}
