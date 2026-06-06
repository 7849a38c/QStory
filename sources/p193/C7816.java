package p193;

import android.text.Layout;
import android.text.TextPaint;
import androidx.appcompat.app.C0108;
import androidx.compose.runtime.InterfaceC1333;
import androidx.compose.ui.text.C2031;
import androidx.compose.ui.text.InterfaceC2063;
import androidx.compose.ui.text.font.InterfaceC1996;
import bsh.C2632;
import java.text.BreakIterator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import p048.C6515;
import p167.C7708;
import p205.InterfaceC7891;
import p212.AbstractC7943;
import p212.C7936;
import p212.C7940;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: 飘花落叶言子苏世兰楪哲.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7816 implements InterfaceC2063 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public final int f21349;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final boolean f21350;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public C0108 f21351;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final InterfaceC1996 f21352;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final List f21353;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final CharSequence f21354;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final C7936 f21355;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final InterfaceC7891 f21356;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final C7815 f21357;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C2031 f21358;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final List f21359;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final String f21360;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0864 A[LOOP:6: B:416:0x0862->B:417:0x0864, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0875  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C7816(java.lang.String r42, androidx.compose.ui.text.C2031 r43, java.util.List r44, java.util.List r45, androidx.compose.ui.text.font.InterfaceC1996 r46, p205.InterfaceC7891 r47) {
        /*
            Method dump skipped, instruction units count: 2234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p193.C7816.<init>(java.lang.String, androidx.compose.ui.text.飘花落叶言子世哲兰楪苏, java.util.List, java.util.List, androidx.compose.ui.text.font.飘花落叶言子楪苏哲兰世, 飘花落叶言子苏哲世楪兰.飘花落叶言子楪世哲苏兰):void");
    }

    @Override // androidx.compose.ui.text.InterfaceC2063
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final float mo2143() {
        return this.f21355.m13385();
    }

    @Override // androidx.compose.ui.text.InterfaceC2063
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final float mo2144() {
        C7936 c7936 = this.f21355;
        float f = c7936.f21978;
        TextPaint textPaint = c7936.f21981;
        if (!Float.isNaN(f)) {
            return c7936.f21978;
        }
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = c7936.f21982;
        lineInstance.setText(new C7940(charSequence, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, AbstractC7943.f21998);
        int i = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new C6515(i, next, 1));
            } else {
                C6515 c6515 = (C6515) priorityQueue.peek();
                if (c6515 != null && c6515.f17819 - c6515.f17821 < next - i) {
                    priorityQueue.poll();
                    priorityQueue.add(new C6515(i, next, 1));
                }
            }
            i = next;
        }
        float desiredWidth = 0.0f;
        if (!priorityQueue.isEmpty()) {
            Iterator it = priorityQueue.iterator();
            if (!it.hasNext()) {
                C2632.m5291();
                return 0.0f;
            }
            C6515 c65152 = (C6515) it.next();
            desiredWidth = Layout.getDesiredWidth(c7936.m13386(), c65152.f17821, c65152.f17819, textPaint);
            while (it.hasNext()) {
                C6515 c65153 = (C6515) it.next();
                desiredWidth = Math.max(desiredWidth, Layout.getDesiredWidth(c7936.m13386(), c65153.f17821, c65153.f17819, textPaint));
            }
        }
        c7936.f21978 = desiredWidth;
        return desiredWidth;
    }

    @Override // androidx.compose.ui.text.InterfaceC2063
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final boolean mo2145() {
        C0108 c0108 = this.f21351;
        if (c0108 != null ? c0108.m375() : false) {
            return true;
        }
        if (!this.f21350 && AbstractC7825.m13154(this.f21358)) {
            C5851 c5851 = C7824.f21370;
            C5851 c58512 = C7824.f21370;
            InterfaceC1333 interfaceC1333M11195 = (InterfaceC1333) c58512.f16007;
            if (interfaceC1333M11195 == null) {
                if (C7708.m12966()) {
                    interfaceC1333M11195 = c58512.m11195();
                    c58512.f16007 = interfaceC1333M11195;
                } else {
                    interfaceC1333M11195 = AbstractC7825.f21371;
                }
            }
            if (((Boolean) interfaceC1333M11195.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
