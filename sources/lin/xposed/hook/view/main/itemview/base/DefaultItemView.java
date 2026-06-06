package lin.xposed.hook.view.main.itemview.base;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC2484;
import com.davemorrissey.labs.subscaleview.R;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class DefaultItemView extends AbstractC2484 {
    public TextView leftText;
    public TextView tipsText;

    public DefaultItemView(View view) {
        super(view);
        onCreate();
    }

    public void onCreate() {
        this.leftText = (TextView) this.itemView.findViewById(R.id.base_item_left_text);
        this.tipsText = (TextView) this.itemView.findViewById(R.id.base_item_left_tips_text);
    }
}
