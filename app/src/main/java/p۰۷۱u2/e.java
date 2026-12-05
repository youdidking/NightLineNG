package p۰۷۱u2;

import X.d;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p۰۴۱l2.c;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Pattern f۱۱۶۱۶h;

    public e(String str) {
        Pattern patternCompile = Pattern.compile(str);
        j.e(patternCompile, "compile(...)");
        this.f۱۱۶۱۶h = patternCompile;
    }

    public static d a(e eVar, CharSequence charSequence) {
        eVar.getClass();
        j.f(charSequence, "input");
        Matcher matcher = eVar.f۱۱۶۱۶h.matcher(charSequence);
        j.e(matcher, "matcher(...)");
        if (matcher.find(0)) {
            return new d(matcher, charSequence);
        }
        return null;
    }

    public final String b(CharSequence charSequence, String str) {
        j.f(charSequence, "input");
        String strReplaceAll = this.f۱۱۶۱۶h.matcher(charSequence).replaceAll(str);
        j.e(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final String c(CharSequence charSequence, c cVar) {
        j.f(charSequence, "input");
        d dVarA = a(this, charSequence);
        if (dVarA == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i3 = 0;
        do {
            sb.append(charSequence, i3, dVarA.b().f۱۰۳۰۱h);
            sb.append((CharSequence) cVar.i(dVarA));
            i3 = dVarA.b().f۱۰۳۰۲i + 1;
            Matcher matcher = dVarA.f۱۱۶۱۳a;
            int iEnd = matcher.end() + (matcher.end() != matcher.start() ? 0 : 1);
            CharSequence charSequence2 = dVarA.f۱۱۶۱۴b;
            d dVar = null;
            if (iEnd <= charSequence2.length()) {
                Matcher matcher2 = matcher.pattern().matcher(charSequence2);
                j.e(matcher2, "matcher(...)");
                if (matcher2.find(iEnd)) {
                    dVar = new d(matcher2, charSequence2);
                }
            }
            dVarA = dVar;
            if (i3 >= length) {
                break;
            }
        } while (dVarA != null);
        if (i3 < length) {
            sb.append(charSequence, i3, length);
        }
        String string = sb.toString();
        j.e(string, "toString(...)");
        return string;
    }

    public final List d(CharSequence charSequence, int i3) {
        j.f(charSequence, "input");
        g.Q(i3);
        Matcher matcher = this.f۱۱۶۱۶h.matcher(charSequence);
        if (i3 == 1 || !matcher.find()) {
            return d.F(charSequence.toString());
        }
        int i4 = 10;
        if (i3 > 0 && i3 <= 10) {
            i4 = i3;
        }
        ArrayList arrayList = new ArrayList(i4);
        int i5 = i3 - 1;
        int iEnd = 0;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i5 >= 0 && arrayList.size() == i5) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    public final String toString() {
        String string = this.f۱۱۶۱۶h.toString();
        j.e(string, "toString(...)");
        return string;
    }
}
