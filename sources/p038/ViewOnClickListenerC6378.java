package p038;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.bumptech.glide.AbstractC3056;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC6378 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ String f17520;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Activity f17521;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f17522;

    public /* synthetic */ ViewOnClickListenerC6378(String str, Activity activity, int i) {
        this.f17522 = i;
        this.f17520 = str;
        this.f17521 = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f17522;
        Activity activity = this.f17521;
        String str = this.f17520;
        switch (i) {
            case 0:
                activity.startActivity(new Intent(AbstractC3056.m6668(-3540523744334466739L), Uri.parse(AbstractC3056.m6668(-3540523495226363571L).concat(str))));
                break;
            default:
                activity.startActivity(new Intent(AbstractC3056.m6668(-3540523744334466739L), Uri.parse(AbstractC3056.m6668(-3540523495226363571L).concat(str))));
                break;
        }
    }
}
