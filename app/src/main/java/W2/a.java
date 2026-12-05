package W2;

import S2.e;
import S2.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f۶۶۴۷b = Pattern.compile("^(?:yes|Yes|YES|no|No|NO|true|True|TRUE|false|False|FALSE|on|On|ON|off|Off|OFF)$");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f۶۶۴۸c = Pattern.compile("^([-+]?(?:[0-9][0-9_]*)\\.[0-9_]*(?:[eE][-+]?[0-9]+)?|[-+]?(?:[0-9][0-9_]*)(?:[eE][-+]?[0-9]+)|[-+]?\\.[0-9_]+(?:[eE][-+]?[0-9]+)?|[-+]?[0-9][0-9_]*(?::[0-5]?[0-9])+\\.[0-9_]*|[-+]?\\.(?:inf|Inf|INF)|\\.(?:nan|NaN|NAN))$");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f۶۶۴۹d = Pattern.compile("^(?:[-+]?0b_*[0-1][0-1_]*|[-+]?0_*[0-7][0-7_]*|[-+]?(?:0|[1-9][0-9_]*)|[-+]?0x_*[0-9a-fA-F][0-9a-fA-F_]*|[-+]?[1-9][0-9_]*(?::[0-5]?[0-9])+)$");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f۶۶۵۰e = Pattern.compile("^(?:<<)$");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f۶۶۵۱f = Pattern.compile("^(?:~|null|Null|NULL| )$");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f۶۶۵۲g = Pattern.compile("^$");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f۶۶۵۳h = Pattern.compile("^(?:[0-9][0-9][0-9][0-9]-[0-9][0-9]-[0-9][0-9]|[0-9][0-9][0-9][0-9]-[0-9][0-9]?-[0-9][0-9]?(?:[Tt]|[ \t]+)[0-9][0-9]?:[0-9][0-9]:[0-9][0-9](?:\\.[0-9]*)?(?:[ \t]*(?:Z|[-+][0-9][0-9]?(?::[0-9][0-9])?))?)$");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Pattern f۶۶۵۴i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f۶۶۵۵a;

    static {
        Pattern.compile("^(?:=)$");
        f۶۶۵۴i = Pattern.compile("^(?:!|&|\\*)$");
    }

    public final void a(i iVar, Pattern pattern, String str, int i3) {
        HashMap map = this.f۶۶۵۵a;
        if (str == null) {
            List arrayList = (List) map.get(null);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(null, arrayList);
            }
            arrayList.add(new b(iVar, pattern, i3));
            return;
        }
        for (char c3 : str.toCharArray()) {
            Character chValueOf = Character.valueOf(c3);
            if (c3 == 0) {
                chValueOf = null;
            }
            List arrayList2 = (List) map.get(chValueOf);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(chValueOf, arrayList2);
            }
            arrayList2.add(new b(iVar, pattern, i3));
        }
    }

    public final i b(e eVar, String str, boolean z3) {
        if (eVar == e.f۶۴۰۸h && z3) {
            int length = str.length();
            HashMap map = this.f۶۶۵۵a;
            List<b> list = (List) map.get(length == 0 ? (char) 0 : Character.valueOf(str.charAt(0)));
            if (list != null) {
                for (b bVar : list) {
                    i iVar = bVar.f۶۶۵۶a;
                    if (str.length() <= bVar.f۶۶۵۸c && bVar.f۶۶۵۷b.matcher(str).matches()) {
                        return iVar;
                    }
                }
            }
            if (map.containsKey(null)) {
                for (b bVar2 : (List) map.get(null)) {
                    i iVar2 = bVar2.f۶۶۵۶a;
                    if (str.length() <= bVar2.f۶۶۵۸c && bVar2.f۶۶۵۷b.matcher(str).matches()) {
                        return iVar2;
                    }
                }
            }
        }
        int iOrdinal = eVar.ordinal();
        if (iOrdinal != 0) {
            return iOrdinal != 1 ? i.f۶۴۳۰p : i.f۶۴۲۹o;
        }
        return i.f۶۴۲۸n;
    }
}
