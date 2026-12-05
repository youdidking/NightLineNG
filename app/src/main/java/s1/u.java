package s1;

import G0.C۰۱۷۲l;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p۰۳۱j.I;
import p۰۳۱j.J;
import p۰۳۸l.H;
import p۰۶۲s0.C۰۷۶۶a;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f۱۰۸۴۲p = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۱۰۸۴۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public w f۱۰۸۴۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f۱۰۸۴۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f۱۰۸۴۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final I f۱۰۸۴۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinkedHashMap f۱۰۸۴۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f۱۰۸۴۹n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f۱۰۸۵۰o;

    static {
        new LinkedHashMap();
    }

    public u(F f3) {
        p۰۴۵m2.j.f(f3, "navigator");
        LinkedHashMap linkedHashMap = G.f۱۰۷۶۹b;
        this.f۱۰۸۴۳h = Y0.d.F(f3.getClass());
        this.f۱۰۸۴۶k = new ArrayList();
        this.f۱۰۸۴۷l = new I(0);
        this.f۱۰۸۴۸m = new LinkedHashMap();
    }

    public final void b(s sVar) {
        p۰۴۵m2.j.f(sVar, "navDeepLink");
        ArrayList arrayListG = X.k.G(this.f۱۰۸۴۸m, new C۰۷۶۶a(2, sVar));
        if (arrayListG.isEmpty()) {
            this.f۱۰۸۴۶k.add(sVar);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + sVar.f۱۰۸۲۵a + " can't be used to open destination " + this + ".\nFollowing required arguments are missing: " + arrayListG).toString());
    }

    public final Bundle c(Bundle bundle) {
        LinkedHashMap linkedHashMap = this.f۱۰۸۴۸m;
        if (bundle == null && (linkedHashMap == null || linkedHashMap.isEmpty())) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        Iterator it = linkedHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            H.h(entry.getValue());
            throw null;
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            Iterator it2 = linkedHashMap.entrySet().iterator();
            if (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                H.h(entry2.getValue());
                throw null;
            }
        }
        return bundle2;
    }

    public boolean equals(Object obj) {
        boolean z3;
        boolean z4;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        boolean zA = p۰۴۵m2.j.a(this.f۱۰۸۴۶k, uVar.f۱۰۸۴۶k);
        I i3 = this.f۱۰۸۴۷l;
        int iF = i3.f();
        I i4 = uVar.f۱۰۸۴۷l;
        if (iF != i4.f()) {
            z3 = false;
            break;
        }
        Iterator it = p۰۶۷t2.h.k(new J(i3)).iterator();
        while (true) {
            if (!it.hasNext()) {
                z3 = true;
                break;
            }
            int iIntValue = ((Number) it.next()).intValue();
            if (!p۰۴۵m2.j.a(i3.c(iIntValue), i4.c(iIntValue))) {
                z3 = false;
                break;
            }
        }
        LinkedHashMap linkedHashMap = this.f۱۰۸۴۸m;
        int size = linkedHashMap.size();
        LinkedHashMap linkedHashMap2 = uVar.f۱۰۸۴۸m;
        if (size != linkedHashMap2.size()) {
            z4 = false;
            break;
        }
        Set setEntrySet = linkedHashMap.entrySet();
        p۰۴۵m2.j.f(setEntrySet, "<this>");
        Iterator it2 = setEntrySet.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z4 = true;
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            if (!linkedHashMap2.containsKey(entry.getKey()) || !p۰۴۵m2.j.a(linkedHashMap2.get(entry.getKey()), entry.getValue())) {
                z4 = false;
                break;
            }
        }
        return this.f۱۰۸۴۹n == uVar.f۱۰۸۴۹n && p۰۴۵m2.j.a(this.f۱۰۸۵۰o, uVar.f۱۰۸۵۰o) && zA && z3 && z4;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x019f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    /* JADX WARN: Code duplicated, block: B:63:0x0134  */
    /* JADX WARN: Code duplicated, block: B:65:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x013c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0147  */
    /* JADX WARN: Code duplicated, block: B:72:0x0151  */
    /* JADX WARN: Code duplicated, block: B:73:0x015a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0176  */
    /* JADX WARN: Code duplicated, block: B:84:0x0189  */
    /* JADX WARN: Code duplicated, block: B:86:0x0198  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:97:0x019f A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public t g(C۰۱۷۲l r19) {
        boolean z3;
        Bundle bundle;
        int size;
        String str;
        boolean z4;
        t tVar;
        Bundle bundle2;
        Pattern pattern;
        Matcher matcher;
        Bundle bundle3;
        ArrayList<s> arrayList = this.f۱۰۸۴۶k;
        Bundle bundle4 = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        t tVar2 = null;
        for (s sVar : arrayList) {
            LinkedHashMap linkedHashMap = this.f۱۰۸۴۸m;
            Uri uri = (Uri) r19.f۲۴۴۱b;
            if (uri != null) {
                sVar.getClass();
                p۰۴۵m2.j.f(linkedHashMap, "arguments");
                Pattern pattern2 = (Pattern) sVar.f۱۰۸۲۸d.getValue();
                Matcher matcher2 = pattern2 != null ? pattern2.matcher(uri.toString()) : bundle4;
                if (matcher2 != 0 && matcher2.matches()) {
                    bundle3 = new Bundle();
                    if (sVar.b(matcher2, bundle3, linkedHashMap) && (!((Boolean) sVar.f۱۰۸۲۹e.getValue()).booleanValue() || sVar.c(uri, bundle3, linkedHashMap))) {
                        String fragment = uri.getFragment();
                        Pattern pattern3 = (Pattern) sVar.f۱۰۸۳۵k.getValue();
                        Matcher matcher3 = pattern3 != null ? pattern3.matcher(String.valueOf(fragment)) : bundle4;
                        if (matcher3 != 0 && matcher3.matches()) {
                            List list = (List) sVar.f۱۰۸۳۳i.getValue();
                            ArrayList arrayList2 = new ArrayList(Z1.p.W(list));
                            int i3 = 0;
                            for (Object obj : list) {
                                int i4 = i3 + 1;
                                if (i3 < 0) {
                                    Z1.o.V();
                                    throw null;
                                }
                                String str2 = (String) obj;
                                String strDecode = Uri.decode(matcher3.group(i4));
                                H.h(linkedHashMap.get(str2));
                                try {
                                    p۰۴۵m2.j.e(strDecode, "value");
                                    bundle3.putString(str2, strDecode);
                                    arrayList2.add(Y1.n.f۶۷۷۲a);
                                    i3 = i4;
                                } catch (IllegalArgumentException unused) {
                                }
                            }
                        }
                        z3 = true;
                        if (!X.k.G(linkedHashMap, new r(bundle3, 0)).isEmpty()) {
                            bundle3 = null;
                        }
                    } else {
                        bundle3 = bundle4;
                        z3 = true;
                    }
                } else {
                    bundle3 = bundle4;
                    z3 = true;
                }
                bundle = bundle3;
            } else {
                z3 = true;
                bundle = null;
            }
            if (uri != null) {
                String str3 = sVar.f۱۰۸۲۵a;
                if (str3 != null) {
                    List<String> pathSegments = uri.getPathSegments();
                    List<String> pathSegments2 = Uri.parse(str3).getPathSegments();
                    p۰۴۵m2.j.e(pathSegments, "requestedPathSegments");
                    p۰۴۵m2.j.e(pathSegments2, "uriPathSegments");
                    LinkedHashSet linkedHashSet = new LinkedHashSet(pathSegments);
                    linkedHashSet.retainAll(pathSegments2);
                    size = linkedHashSet.size();
                }
                str = (String) r19.f۲۴۴۲c;
                if (str == null && str.equals(null)) {
                    z4 = z3;
                } else {
                    z4 = false;
                }
                if (bundle != null) {
                    tVar = new t(this, bundle, sVar.f۱۰۸۳۶l, size, z4);
                    if (tVar2 != null || tVar.compareTo(tVar2) > 0) {
                        tVar2 = tVar;
                    }
                } else if (!z4) {
                    p۰۴۵m2.j.f(linkedHashMap, "arguments");
                    bundle2 = new Bundle();
                    if (uri != null) {
                        pattern = (Pattern) sVar.f۱۰۸۲۸d.getValue();
                        if (pattern != null) {
                            matcher = pattern.matcher(uri.toString());
                        } else {
                            matcher = null;
                        }
                        if (matcher != null && matcher.matches()) {
                            sVar.b(matcher, bundle2, linkedHashMap);
                            if (((Boolean) sVar.f۱۰۸۲۹e.getValue()).booleanValue()) {
                                sVar.c(uri, bundle2, linkedHashMap);
                            }
                        }
                    }
                    if (X.k.G(linkedHashMap, new r(bundle2, 1)).isEmpty()) {
                        tVar = new t(this, bundle, sVar.f۱۰۸۳۶l, size, z4);
                        if (tVar2 != null) {
                            tVar2 = tVar;
                        } else {
                            tVar2 = tVar;
                        }
                    }
                }
                bundle4 = null;
            } else {
                sVar.getClass();
            }
            size = 0;
            str = (String) r19.f۲۴۴۲c;
            if (str == null) {
                z4 = false;
            } else {
                z4 = false;
            }
            if (bundle != null) {
                tVar = new t(this, bundle, sVar.f۱۰۸۳۶l, size, z4);
                if (tVar2 != null) {
                    tVar2 = tVar;
                } else {
                    tVar2 = tVar;
                }
            } else if (!z4) {
                p۰۴۵m2.j.f(linkedHashMap, "arguments");
                bundle2 = new Bundle();
                if (uri != null) {
                    pattern = (Pattern) sVar.f۱۰۸۲۸d.getValue();
                    if (pattern != null) {
                        matcher = pattern.matcher(uri.toString());
                    } else {
                        matcher = null;
                    }
                    if (matcher != null) {
                        sVar.b(matcher, bundle2, linkedHashMap);
                        if (((Boolean) sVar.f۱۰۸۲۹e.getValue()).booleanValue()) {
                            sVar.c(uri, bundle2, linkedHashMap);
                        }
                    }
                }
                if (X.k.G(linkedHashMap, new r(bundle2, 1)).isEmpty()) {
                    tVar = new t(this, bundle, sVar.f۱۰۸۳۶l, size, z4);
                    if (tVar2 != null) {
                        tVar2 = tVar;
                    } else {
                        tVar2 = tVar;
                    }
                }
            }
            bundle4 = null;
        }
        return tVar2;
    }

    public int hashCode() {
        int i3 = this.f۱۰۸۴۹n * 31;
        String str = this.f۱۰۸۵۰o;
        int iHashCode = i3 + (str != null ? str.hashCode() : 0);
        Iterator it = this.f۱۰۸۴۶k.iterator();
        while (it.hasNext()) {
            int i4 = iHashCode * 31;
            String str2 = ((s) it.next()).f۱۰۸۲۵a;
            iHashCode = (i4 + (str2 != null ? str2.hashCode() : 0)) * 961;
        }
        I i5 = this.f۱۰۸۴۷l;
        p۰۴۵m2.j.f(i5, "<this>");
        if (i5.f() > 0) {
            H.h(i5.g(0));
            throw null;
        }
        LinkedHashMap linkedHashMap = this.f۱۰۸۴۸m;
        for (String str3 : linkedHashMap.keySet()) {
            int iB = A.k.b(iHashCode * 31, 31, str3);
            Object obj = linkedHashMap.get(str3);
            iHashCode = iB + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final t i(String str) {
        p۰۴۵m2.j.f(str, "route");
        Uri uri = Uri.parse(Y0.d.t(str));
        p۰۴۵m2.j.b(uri);
        Object obj = null;
        C۰۱۷۲l r3 = new C۰۱۷۲l(uri, obj, obj, 15);
        return this instanceof w ? ((w) this).m(r3) : g(r3);
    }

    public final void j(String str) {
        if (str == null) {
            this.f۱۰۸۴۹n = 0;
        } else {
            if (!(!p۰۷۱u2.g.H(str))) {
                throw new IllegalArgumentException("Cannot have an empty route".toString());
            }
            String strT = Y0.d.t(str);
            this.f۱۰۸۴۹n = strT.hashCode();
            b(new s(strT));
        }
        ArrayList arrayList = this.f۱۰۸۴۶k;
        for (Object obj : arrayList) {
            if (p۰۴۵m2.j.a(((s) obj).f۱۰۸۲۵a, Y0.d.t(this.f۱۰۸۵۰o))) {
                p۰۴۵m2.x.a(arrayList).remove(obj);
                this.f۱۰۸۵۰o = str;
            }
        }
        obj = null;
        p۰۴۵m2.x.a(arrayList).remove(obj);
        this.f۱۰۸۵۰o = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        sb.append("0x");
        sb.append(Integer.toHexString(this.f۱۰۸۴۹n));
        sb.append(")");
        String str = this.f۱۰۸۵۰o;
        if (str != null && !p۰۷۱u2.g.H(str)) {
            sb.append(" route=");
            sb.append(this.f۱۰۸۵۰o);
        }
        if (this.f۱۰۸۴۵j != null) {
            sb.append(" label=");
            sb.append(this.f۱۰۸۴۵j);
        }
        String string = sb.toString();
        p۰۴۵m2.j.e(string, "sb.toString()");
        return string;
    }
}
