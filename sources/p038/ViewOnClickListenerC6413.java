package p038;

import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.ViewOnClickListenerC0086;
import androidx.compose.runtime.internal.C1245;
import androidx.fragment.app.C2358;
import com.bumptech.glide.AbstractC3056;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import p010.AbstractC6151;
import p024.AbstractC6287;
import p026.AbstractC6289;
import p027.DialogC6296;
import p028.C6297;
import p032.AbstractC6314;
import p032.C6312;
import p036.AbstractC6350;
import top.suzhelan.qstory.hook.item.C5918;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC6413 extends AbstractC6289 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public EditText f17576;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public C6297 f17577;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final String[] f17578;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public DialogC6296 f17579;

    public ViewOnClickListenerC6413() {
        AbstractC3056.m6668(-3540513341923675827L);
        this.f17578 = new String[]{AbstractC3056.m6668(-3540513277499166387L), AbstractC3056.m6668(-3540513286089100979L), AbstractC3056.m6668(-3540513629686484659L), AbstractC3056.m6668(-3540513543787138739L), AbstractC3056.m6668(-3540513999053672115L)};
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        C6312 c6312M11820 = C6312.m11820(AbstractC3056.m6668(-3540513754240536243L));
        c6312M11820.f17407.f3617 = AbstractC3056.m6668(-3540516765012610739L);
        String[] strArr = this.f17578;
        Class[] clsArr = new Class[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            clsArr[i] = AbstractC6314.m11833(strArr[i]);
        }
        C1245 c1245 = c6312M11820.f17407;
        c1245.f3618 = clsArr;
        c1245.f3616 = Void.TYPE;
        m11798(c6312M11820.m11822(), new C2358(this, 11));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f17577 == null) {
            this.f17577 = new C6297(AbstractC3056.m6668(-3540513341923675827L));
        }
        String string = this.f17576.getText().toString();
        AbstractC6151.m11561(AbstractC3056.m6668(-3540516627573657267L) + string);
        this.f17577.m11803(string, AbstractC3056.m6668(-3540516661933395635L));
        this.f17577.mo11802();
        this.f17579.dismiss();
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540516730652872371L);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final View.OnClickListener mo11192() {
        return new ViewOnClickListenerC0086(this, 4);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final String m11929() {
        List arrayList;
        List arrayList2;
        LinkedHashMap linkedHashMap = AbstractC6287.f17373;
        C5918 c5918 = (C5918) linkedHashMap.get(C5918.class);
        if (!(c5918 == null ? false : c5918.f17374.booleanValue())) {
            if (this.f17577 == null) {
                this.f17577 = new C6297(AbstractC3056.m6668(-3540513341923675827L));
            }
            return (String) this.f17577.m11806(AbstractC3056.m6668(-3540516661933395635L));
        }
        C5918 c59182 = (C5918) linkedHashMap.get(C5918.class);
        if (c59182 == null) {
            return AbstractC3056.m6668(-3540400989874179763L);
        }
        try {
            arrayList = Files.readAllLines(Paths.get(c59182.f16102, new String[0]));
        } catch (IOException unused) {
            arrayList = new ArrayList();
        }
        if (arrayList.isEmpty() || !c59182.m11254()) {
            AbstractC6350.m11904(AbstractC3056.m6668(-3540399039959027379L), c59182.f16102);
            try {
                arrayList2 = Files.readAllLines(Paths.get(c59182.f16102, new String[0]));
            } catch (IOException unused2) {
                arrayList2 = new ArrayList();
            }
            arrayList = arrayList2;
        }
        Object obj = arrayList.get((int) (Math.random() * ((double) arrayList.size())));
        while (true) {
            String str = (String) obj;
            if (!str.isEmpty() && !str.startsWith(AbstractC3056.m6668(-3540400972694310579L))) {
                return str;
            }
            obj = arrayList.get((int) (Math.random() * ((double) arrayList.size())));
        }
    }
}
