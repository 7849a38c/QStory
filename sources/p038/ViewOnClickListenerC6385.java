package p038;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.bumptech.glide.AbstractC3056;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC6385 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ String f17533;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Context f17534;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f17535;

    public /* synthetic */ ViewOnClickListenerC6385(Context context, String str, int i) {
        this.f17535 = i;
        this.f17534 = context;
        this.f17533 = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f17535;
        Context context = this.f17534;
        String str = this.f17533;
        switch (i) {
            case 0:
                String strM6668 = AbstractC3056.m6668(-3540523744334466739L);
                StringBuilder sb = new StringBuilder();
                AbstractC6133.m11544(-3540524276910411443L, sb, str);
                sb.append(AbstractC3056.m6668(-3540524568968187571L));
                context.startActivity(new Intent(strM6668, Uri.parse(sb.toString())));
                break;
            case 1:
                context.startActivity(new Intent(AbstractC3056.m6668(-3540523744334466739L), Uri.parse(AbstractC6133.m11557(-3540523495226363571L, new StringBuilder(), str))));
                break;
            case 2:
                context.startActivity(new Intent(AbstractC3056.m6668(-3540523744334466739L), Uri.parse(AbstractC6133.m11557(-3540523495226363571L, new StringBuilder(), str))));
                break;
            case 3:
                String strM66682 = AbstractC3056.m6668(-3540523744334466739L);
                StringBuilder sb2 = new StringBuilder();
                AbstractC6133.m11544(-3540524276910411443L, sb2, str);
                sb2.append(AbstractC3056.m6668(-3540524568968187571L));
                context.startActivity(new Intent(strM66682, Uri.parse(sb2.toString())));
                break;
            case 4:
                context.startActivity(new Intent(AbstractC3056.m6668(-3540523744334466739L), Uri.parse(AbstractC6133.m11557(-3540523495226363571L, new StringBuilder(), str))));
                break;
            default:
                context.startActivity(new Intent(AbstractC3056.m6668(-3540523744334466739L), Uri.parse(AbstractC6133.m11557(-3540523495226363571L, new StringBuilder(), str))));
                break;
        }
    }

    public /* synthetic */ ViewOnClickListenerC6385(String str, Context context, int i) {
        this.f17535 = i;
        this.f17533 = str;
        this.f17534 = context;
    }
}
