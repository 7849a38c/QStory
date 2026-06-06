package lin.xposed.hook.util.qq;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import top.suzhelan.qstory.hook.api.C5812;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class QQAIOTool {
    private static int contentId;
    private static int contentViewId;

    private static LinearLayout findContentView(ViewGroup viewGroup) {
        return (LinearLayout) viewGroup.findViewById(C5812.f15936);
    }

    public static int getContentId(ViewGroup viewGroup) {
        int i = contentViewId;
        if (i != 0) {
            return i;
        }
        try {
            int id = findContentView(viewGroup).getId();
            contentViewId = id;
            return id;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static ViewGroup getContentView(ViewGroup viewGroup) {
        return (ViewGroup) viewGroup.findViewById(getContentId(viewGroup));
    }

    public static boolean hasContentMessage(ViewGroup viewGroup) {
        return viewGroup.getChildCount() >= 5;
    }
}
