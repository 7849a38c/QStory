package p007;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.compose.C0002;
import androidx.recyclerview.widget.AbstractC2450;
import androidx.recyclerview.widget.AbstractC2484;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import io.ktor.util.C4210;
import java.util.List;
import lin.xposed.hook.view.main.SearchHelper$MatchType;
import lin.xposed.hook.view.main.itemview.ViewOnClickListenerC5561;

/* JADX INFO: renamed from: 飘花落叶言世兰子哲楪苏.飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6132 extends AbstractC2450 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C0002 f16723;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final List f16724;

    public C6132(List list, C0002 c0002) {
        AbstractC3056.m6668(-3540423989424049843L);
        AbstractC3056.m6668(-3540423955064311475L);
        this.f16724 = list;
        this.f16723 = c0002;
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final int mo4784() {
        return this.f16724.size();
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰 */
    public final AbstractC2484 mo4788(int i, ViewGroup viewGroup) {
        AbstractC3056.m6668(-3540420970062040755L);
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_search_result, viewGroup, false);
        viewInflate.getClass();
        return new C6134(viewInflate);
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo4795(AbstractC2484 abstractC2484, int i) {
        String strM6668;
        int i2;
        C6134 c6134 = (C6134) abstractC2484;
        AbstractC3056.m6668(-3540420957177138867L);
        TextView textView = c6134.f16725;
        C6140 c6140 = (C6140) this.f16724.get(i);
        TextView textView2 = c6134.f16727;
        String str = c6140.f16742;
        SearchHelper$MatchType searchHelper$MatchType = c6140.f16738;
        textView2.setText(str);
        TextView textView3 = c6134.f16726;
        String str2 = c6140.f16741;
        textView3.setText(str2);
        textView3.setVisibility(str2 != null ? 0 : 8);
        int[] iArr = AbstractC6131.f16722;
        int i3 = iArr[searchHelper$MatchType.ordinal()];
        if (i3 == 1) {
            strM6668 = AbstractC3056.m6668(-3540423903524703923L);
        } else if (i3 == 2) {
            strM6668 = AbstractC3056.m6668(-3540423744610913971L);
        } else {
            if (i3 != 3) {
                C4210.m8621();
                return;
            }
            strM6668 = AbstractC3056.m6668(-3540423890639802035L);
        }
        textView.setText(strM6668);
        int i4 = iArr[searchHelper$MatchType.ordinal()];
        if (i4 == 1) {
            i2 = R.drawable.bg_tag_function;
        } else if (i4 == 2) {
            i2 = R.drawable.bg_tag_directory;
        } else {
            if (i4 != 3) {
                C4210.m8621();
                return;
            }
            i2 = R.drawable.bg_tag_group;
        }
        textView.setBackgroundResource(i2);
        c6134.itemView.setOnClickListener(new ViewOnClickListenerC5561(this, 1, c6140));
    }
}
