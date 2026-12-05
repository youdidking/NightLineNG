package s1;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f۱۰۸۲۳m = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Pattern f۱۰۸۲۴n = Pattern.compile("\\{(.+?)\\}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۱۰۸۲۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f۱۰۸۲۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f۱۰۸۲۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Y1.k f۱۰۸۲۸d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Y1.k f۱۰۸۲۹e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Y1.d f۱۰۸۳۰f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f۱۰۸۳۱g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Y1.d f۱۰۸۳۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Y1.d f۱۰۸۳۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Y1.d f۱۰۸۳۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Y1.k f۱۰۸۳۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f۱۰۸۳۶l;

    public s(String str) {
        this.f۱۰۸۲۵a = str;
        ArrayList arrayList = new ArrayList();
        this.f۱۰۸۲۶b = arrayList;
        this.f۱۰۸۲۸d = X.k.E(new q(this, 6));
        this.f۱۰۸۲۹e = X.k.E(new q(this, 4));
        Y1.e[] eVarArr = Y1.e.f۶۷۶۰h;
        this.f۱۰۸۳۰f = X.k.D(new q(this, 7));
        this.f۱۰۸۳۲h = X.k.D(new q(this, true ? 1 : 0));
        this.f۱۰۸۳۳i = X.k.D(new q(this, 0));
        this.f۱۰۸۳۴j = X.k.D(new q(this, 3));
        this.f۱۰۸۳۵k = X.k.E(new q(this, 2));
        X.k.E(new q(this, 5));
        StringBuilder sb = new StringBuilder("^");
        if (!f۱۰۸۲۳m.matcher(str).find()) {
            sb.append("http[s]?://");
        }
        Matcher matcher = Pattern.compile("(\\?|\\#|$)").matcher(str);
        matcher.find();
        String strSubstring = str.substring(0, matcher.start());
        p۰۴۵m2.j.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        a(strSubstring, arrayList, sb);
        this.f۱۰۸۳۶l = (p۰۷۱u2.g.y(sb, ".*", false) || p۰۷۱u2.g.y(sb, "([^/]+?)", false)) ? false : true;
        sb.append("($|(\\?(.)*)|(\\#(.)*))");
        String string = sb.toString();
        p۰۴۵m2.j.e(string, "uriRegex.toString()");
        this.f۱۰۸۲۷c = p۰۷۱u2.n.t(string, ".*", "\\E.*\\Q");
    }

    public static void a(String str, ArrayList arrayList, StringBuilder sb) {
        Matcher matcher = f۱۰۸۲۴n.matcher(str);
        int iEnd = 0;
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            p۰۴۵m2.j.d(strGroup, "null cannot be cast to non-null type kotlin.String");
            arrayList.add(strGroup);
            if (matcher.start() > iEnd) {
                String strSubstring = str.substring(iEnd, matcher.start());
                p۰۴۵m2.j.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(Pattern.quote(strSubstring));
            }
            sb.append("([^/]+?)");
            iEnd = matcher.end();
        }
        if (iEnd < str.length()) {
            String strSubstring2 = str.substring(iEnd);
            p۰۴۵m2.j.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
            sb.append(Pattern.quote(strSubstring2));
        }
    }

    public final boolean b(Matcher matcher, Bundle bundle, Map map) {
        ArrayList arrayList = this.f۱۰۸۲۶b;
        ArrayList arrayList2 = new ArrayList(Z1.p.W(arrayList));
        int i3 = 0;
        for (Object obj : arrayList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                Z1.o.V();
                throw null;
            }
            String str = (String) obj;
            String strDecode = Uri.decode(matcher.group(i4));
            H.h(map.get(str));
            try {
                p۰۴۵m2.j.e(strDecode, "value");
                bundle.putString(str, strDecode);
                arrayList2.add(Y1.n.f۶۷۷۲a);
                i3 = i4;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    public final boolean c(Uri uri, Bundle bundle, Map map) {
        String query;
        for (Map.Entry entry : ((Map) this.f۱۰۸۳۰f.getValue()).entrySet()) {
            String str = (String) entry.getKey();
            p pVar = (p) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (this.f۱۰۸۳۱g && (query = uri.getQuery()) != null && !query.equals(uri.toString())) {
                queryParameters = X.d.F(query);
            }
            if (queryParameters != null) {
                for (String str2 : queryParameters) {
                    String str3 = pVar.f۱۰۸۱۷a;
                    Matcher matcher = str3 != null ? Pattern.compile(str3, 32).matcher(str2) : null;
                    int i3 = 0;
                    if (matcher == null || !matcher.matches()) {
                        return false;
                    }
                    Bundle bundle2 = new Bundle();
                    try {
                        ArrayList arrayList = pVar.f۱۰۸۱۸b;
                        ArrayList arrayList2 = new ArrayList(Z1.p.W(arrayList));
                        for (Object obj : arrayList) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                Z1.o.V();
                                throw null;
                            }
                            String str4 = (String) obj;
                            String strGroup = matcher.group(i4);
                            if (strGroup == null) {
                                strGroup = "";
                            }
                            try {
                                H.h(map.get(str4));
                                if (!bundle.containsKey(str4)) {
                                    if (!strGroup.equals('{' + str4 + '}')) {
                                        bundle2.putString(str4, strGroup);
                                    }
                                }
                                arrayList2.add(Y1.n.f۶۷۷۲a);
                                i3 = i4;
                            } catch (IllegalArgumentException unused) {
                            }
                        }
                        bundle.putAll(bundle2);
                    } catch (IllegalArgumentException unused2) {
                    }
                }
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof s)) {
            return false;
        }
        return p۰۴۵m2.j.a(this.f۱۰۸۲۵a, ((s) obj).f۱۰۸۲۵a) && p۰۴۵m2.j.a(null, null) && p۰۴۵m2.j.a(null, null);
    }

    public final int hashCode() {
        String str = this.f۱۰۸۲۵a;
        return (str != null ? str.hashCode() : 0) * 961;
    }
}
