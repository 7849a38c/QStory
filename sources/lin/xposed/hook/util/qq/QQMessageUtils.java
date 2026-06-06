package lin.xposed.hook.util.qq;

import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p007.AbstractC6133;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;
import p037.C6365;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class QQMessageUtils {
    public static final String TAG = AbstractC3056.m6668(-3540459586112999091L);

    public static List<String> getMsgRecordMd5List(Object obj) {
        ArrayList arrayList = (ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), obj);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            C6312 c6312M11821 = C6312.m11821(obj2.getClass());
            c6312M11821.f17407.f3617 = AbstractC3056.m6668(-3540516606098820787L);
            c6312M11821.f17407.f3616 = AbstractC6314.m11833(AbstractC3056.m6668(-3540518178056851123L));
            Object objM11823 = c6312M11821.m11823(obj2, new Object[0]);
            if (objM11823 != null) {
                arrayList2.add(getPicElementMd5(objM11823));
            }
        }
        return arrayList2;
    }

    public static Map<String, String> getMsgRecordMd5UrlMap(Object obj) {
        String picElementMd5;
        ArrayList arrayList = (ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), obj);
        int iIntValue = ((Integer) AbstractC6313.m11826(Integer.TYPE, AbstractC3056.m6668(-3540513157240082099L), obj)).intValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            C6312 c6312M11821 = C6312.m11821(obj2.getClass());
            c6312M11821.f17407.f3617 = AbstractC3056.m6668(-3540516606098820787L);
            c6312M11821.f17407.f3616 = AbstractC6314.m11833(AbstractC3056.m6668(-3540518178056851123L));
            Object objM11823 = c6312M11821.m11823(obj2, new Object[0]);
            if (objM11823 != null && (picElementMd5 = getPicElementMd5(objM11823)) != null && !picElementMd5.isEmpty()) {
                linkedHashMap.put(picElementMd5, getPicElementUrl(iIntValue, objM11823));
            }
        }
        return linkedHashMap;
    }

    public static String getMsgRecordPicUrl(Object obj) {
        ArrayList arrayList = (ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), obj);
        int iIntValue = ((Integer) AbstractC6313.m11826(Integer.TYPE, AbstractC3056.m6668(-3540513157240082099L), obj)).intValue();
        String strM6668 = AbstractC3056.m6668(-3540498958078201523L);
        for (Object obj2 : arrayList) {
            C6312 c6312M11821 = C6312.m11821(obj2.getClass());
            c6312M11821.f17407.f3617 = AbstractC3056.m6668(-3540516606098820787L);
            c6312M11821.f17407.f3616 = AbstractC6314.m11833(AbstractC3056.m6668(-3540518178056851123L));
            Object objM11823 = c6312M11821.m11823(obj2, new Object[0]);
            if (objM11823 != null) {
                strM6668 = getPicElementUrl(iIntValue, objM11823);
            }
        }
        return strM6668;
    }

    public static List<String> getMsgRecordPicUrlList(Object obj) {
        ArrayList arrayList = (ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), obj);
        int iIntValue = ((Integer) AbstractC6313.m11826(Integer.TYPE, AbstractC3056.m6668(-3540513157240082099L), obj)).intValue();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            C6312 c6312M11821 = C6312.m11821(obj2.getClass());
            c6312M11821.f17407.f3617 = AbstractC3056.m6668(-3540516606098820787L);
            c6312M11821.f17407.f3616 = AbstractC6314.m11833(AbstractC3056.m6668(-3540518178056851123L));
            Object objM11823 = c6312M11821.m11823(obj2, new Object[0]);
            if (objM11823 != null) {
                arrayList2.add(getPicElementUrl(iIntValue, objM11823));
            }
        }
        return arrayList2;
    }

    public static String getPicElementMd5(Object obj) {
        return (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540518508769332915L), obj);
    }

    public static String getPicElementUrl(int i, Object obj) {
        String str = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540456360592559795L), obj);
        String str2 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540435237943398067L), obj);
        String str3 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540518508769332915L), obj);
        String strM6668 = AbstractC3056.m6668(-3540456313347919539L);
        if (str != null && !str.isEmpty()) {
            if (!str.startsWith(AbstractC3056.m6668(-3540456751434583731L))) {
                return strM6668.concat(str);
            }
            String str4 = C6365.f17501;
            if (str.contains(AbstractC3056.m6668(-3540456725664779955L))) {
                str4 = C6365.f17502;
            }
            return strM6668 + str + str4;
        }
        if (str2.length() < 64) {
            return AbstractC3056.m6668(-3540485081038868147L) + str3.toUpperCase() + AbstractC3056.m6668(-3540456949003079347L);
        }
        String strM66682 = AbstractC3056.m6668(-3540498958078201523L);
        if (i == 1) {
            strM66682 = AbstractC3056.m6668(-3540456678420139699L);
        } else if (i == 2) {
            strM66682 = AbstractC3056.m6668(-3540456656945303219L);
        }
        String str5 = C6365.f17501;
        if (strM66682.equals(AbstractC3056.m6668(-3540456678420139699L))) {
            str5 = C6365.f17502;
        }
        StringBuilder sb = new StringBuilder();
        AbstractC6133.m11544(-3540456618290597555L, sb, strM66682);
        AbstractC6133.m11544(-3540457022017523379L, sb, str2);
        return AbstractC6133.m11557(-3540456983362817715L, sb, str5);
    }
}
