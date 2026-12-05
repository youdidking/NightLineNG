package s1;

import android.net.Uri;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class q extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۸۱۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ s f۱۰۸۲۰j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(s sVar, int i3) {
        super(0);
        this.f۱۰۸۱۹i = i3;
        this.f۱۰۸۲۰j = sVar;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        List list;
        switch (this.f۱۰۸۱۹i) {
            case 0:
                Y1.g gVar = (Y1.g) this.f۱۰۸۲۰j.f۱۰۸۳۲h.getValue();
                return (gVar == null || (list = (List) gVar.f۶۷۶۱h) == null) ? new ArrayList() : list;
            case 1:
                String str = this.f۱۰۸۲۰j.f۱۰۸۲۵a;
                if (str == null || Uri.parse(str).getFragment() == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                String fragment = Uri.parse(str).getFragment();
                StringBuilder sb = new StringBuilder();
                p۰۴۵m2.j.c(fragment);
                s.a(fragment, arrayList, sb);
                String string = sb.toString();
                p۰۴۵m2.j.e(string, "fragRegex.toString()");
                return new Y1.g(arrayList, string);
            case 2:
                String str2 = (String) this.f۱۰۸۲۰j.f۱۰۸۳۴j.getValue();
                if (str2 != null) {
                    return Pattern.compile(str2, 2);
                }
                return null;
            case 3:
                Y1.g gVar2 = (Y1.g) this.f۱۰۸۲۰j.f۱۰۸۳۲h.getValue();
                if (gVar2 != null) {
                    return (String) gVar2.f۶۷۶۲i;
                }
                return null;
            case 4:
                String str3 = this.f۱۰۸۲۰j.f۱۰۸۲۵a;
                return Boolean.valueOf((str3 == null || Uri.parse(str3).getQuery() == null) ? false : true);
            case 5:
                this.f۱۰۸۲۰j.getClass();
                return null;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                String str4 = this.f۱۰۸۲۰j.f۱۰۸۲۷c;
                if (str4 != null) {
                    return Pattern.compile(str4, 2);
                }
                return null;
            default:
                s sVar = this.f۱۰۸۲۰j;
                sVar.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (((Boolean) sVar.f۱۰۸۲۹e.getValue()).booleanValue()) {
                    String str5 = sVar.f۱۰۸۲۵a;
                    Uri uri = Uri.parse(str5);
                    for (String str6 : uri.getQueryParameterNames()) {
                        StringBuilder sb2 = new StringBuilder();
                        List<String> queryParameters = uri.getQueryParameters(str6);
                        if (queryParameters.size() > 1) {
                            throw new IllegalArgumentException(("Query parameter " + str6 + " must only be present once in " + str5 + ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                        }
                        String str7 = (String) Z1.n.f0(queryParameters);
                        if (str7 == null) {
                            sVar.f۱۰۸۳۱g = true;
                            str7 = str6;
                        }
                        Matcher matcher = s.f۱۰۸۲۴n.matcher(str7);
                        p pVar = new p();
                        int iEnd = 0;
                        while (matcher.find()) {
                            String strGroup = matcher.group(1);
                            p۰۴۵m2.j.d(strGroup, "null cannot be cast to non-null type kotlin.String");
                            pVar.f۱۰۸۱۸b.add(strGroup);
                            p۰۴۵m2.j.e(str7, "queryParam");
                            String strSubstring = str7.substring(iEnd, matcher.start());
                            p۰۴۵m2.j.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                            sb2.append(Pattern.quote(strSubstring));
                            sb2.append("(.+?)?");
                            iEnd = matcher.end();
                        }
                        if (iEnd < str7.length()) {
                            String strSubstring2 = str7.substring(iEnd);
                            p۰۴۵m2.j.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                            sb2.append(Pattern.quote(strSubstring2));
                        }
                        String string2 = sb2.toString();
                        p۰۴۵m2.j.e(string2, "argRegex.toString()");
                        pVar.f۱۰۸۱۷a = p۰۷۱u2.n.t(string2, ".*", "\\E.*\\Q");
                        p۰۴۵m2.j.e(str6, "paramName");
                        linkedHashMap.put(str6, pVar);
                    }
                }
                return linkedHashMap;
        }
    }
}
