package J0;

import B.I;
import B.X;
import B0.AbstractC۰۰۳۵g;
import B0.C;
import B0.C۰۰۳۲d;
import B0.C۰۰۳۷i;
import B0.J;
import B0.s;
import B0.v;
import B0.x;
import C0.t;
import G0.C۰۱۷۲l;
import G0.M;
import G0.N;
import G0.o;
import G0.p;
import G0.q;
import G0.z;
import H.Y0;
import M0.n;
import N0.m;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.C۰۴۶۰q;
import p۰۰۱a0.K;
import p۰۰۱a0.Q;
import p۰۳۸l.H;
import p۰۴۰l1.u;
import p۰۴۰l1.w;

/* JADX INFO: loaded from: classes.dex */
public final class d implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۴۰۳۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f۴۰۳۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f۴۰۳۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f۴۰۳۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f۴۰۳۴e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N0.b f۴۰۳۵f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f۴۰۳۶g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CharSequence f۴۰۳۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t f۴۰۳۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C۰۱۷۲l f۴۰۳۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f۴۰۴۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f۴۰۴۱l;

    /* JADX WARN: Code duplicated, block: B:100:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:108:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:113:0x0210  */
    /* JADX WARN: Code duplicated, block: B:121:0x0230  */
    /* JADX WARN: Code duplicated, block: B:123:0x023f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0246  */
    /* JADX WARN: Code duplicated, block: B:131:0x025b  */
    /* JADX WARN: Code duplicated, block: B:134:0x0266  */
    /* JADX WARN: Code duplicated, block: B:137:0x0270  */
    /* JADX WARN: Code duplicated, block: B:140:0x0275  */
    /* JADX WARN: Code duplicated, block: B:144:0x0280  */
    /* JADX WARN: Code duplicated, block: B:146:0x0283 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x0289 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x028e  */
    /* JADX WARN: Code duplicated, block: B:153:0x0293  */
    /* JADX WARN: Code duplicated, block: B:154:0x0296  */
    /* JADX WARN: Code duplicated, block: B:156:0x029a  */
    /* JADX WARN: Code duplicated, block: B:157:0x029d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0075  */
    /* JADX WARN: Code duplicated, block: B:160:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:162:0x02cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:164:0x02df  */
    /* JADX WARN: Code duplicated, block: B:166:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:169:0x0306  */
    /* JADX WARN: Code duplicated, block: B:18:0x007e  */
    /* JADX WARN: Code duplicated, block: B:251:0x0442  */
    /* JADX WARN: Code duplicated, block: B:254:0x044b  */
    /* JADX WARN: Code duplicated, block: B:261:0x046b  */
    /* JADX WARN: Code duplicated, block: B:263:0x046f  */
    /* JADX WARN: Code duplicated, block: B:264:0x0472  */
    /* JADX WARN: Code duplicated, block: B:267:0x0484  */
    /* JADX WARN: Code duplicated, block: B:270:0x0494  */
    /* JADX WARN: Code duplicated, block: B:273:0x049b  */
    /* JADX WARN: Code duplicated, block: B:275:0x049e  */
    /* JADX WARN: Code duplicated, block: B:277:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:279:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:280:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:282:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:285:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:288:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:290:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:292:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:294:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:297:0x0505  */
    /* JADX WARN: Code duplicated, block: B:298:0x0508  */
    /* JADX WARN: Code duplicated, block: B:301:0x050e  */
    /* JADX WARN: Code duplicated, block: B:302:0x0511  */
    /* JADX WARN: Code duplicated, block: B:304:0x0527  */
    /* JADX WARN: Code duplicated, block: B:308:0x0535  */
    /* JADX WARN: Code duplicated, block: B:310:0x0544  */
    /* JADX WARN: Code duplicated, block: B:312:0x054e  */
    /* JADX WARN: Code duplicated, block: B:319:0x056c  */
    /* JADX WARN: Code duplicated, block: B:320:0x0576  */
    /* JADX WARN: Code duplicated, block: B:322:0x0581  */
    /* JADX WARN: Code duplicated, block: B:323:0x0587  */
    /* JADX WARN: Code duplicated, block: B:326:0x0597  */
    /* JADX WARN: Code duplicated, block: B:327:0x059c  */
    /* JADX WARN: Code duplicated, block: B:329:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:330:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:332:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:335:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:337:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:343:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:345:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:349:0x0604  */
    /* JADX WARN: Code duplicated, block: B:353:0x0610  */
    /* JADX WARN: Code duplicated, block: B:359:0x061b  */
    /* JADX WARN: Code duplicated, block: B:361:0x061e  */
    /* JADX WARN: Code duplicated, block: B:365:0x0625  */
    /* JADX WARN: Code duplicated, block: B:368:0x065d  */
    /* JADX WARN: Code duplicated, block: B:370:0x0664  */
    /* JADX WARN: Code duplicated, block: B:373:0x0672  */
    /* JADX WARN: Code duplicated, block: B:375:0x0693  */
    /* JADX WARN: Code duplicated, block: B:377:0x069f A[LOOP:6: B:376:0x069d->B:377:0x069f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:380:0x06b0 A[LOOP:7: B:379:0x06ae->B:380:0x06b0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:383:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:385:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:387:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:389:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:390:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:392:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:394:0x0710  */
    /* JADX WARN: Code duplicated, block: B:403:0x0735  */
    /* JADX WARN: Code duplicated, block: B:408:0x074f  */
    /* JADX WARN: Code duplicated, block: B:410:0x0759  */
    /* JADX WARN: Code duplicated, block: B:416:0x0769  */
    /* JADX WARN: Code duplicated, block: B:470:0x0897  */
    /* JADX WARN: Code duplicated, block: B:472:0x089e  */
    /* JADX WARN: Code duplicated, block: B:474:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:492:0x0909  */
    /* JADX WARN: Code duplicated, block: B:496:0x091e  */
    /* JADX WARN: Code duplicated, block: B:498:0x0938 A[LOOP:5: B:497:0x0936->B:498:0x0938, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:503:0x0954  */
    /* JADX WARN: Code duplicated, block: B:527:0x0723 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x012c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0134  */
    /* JADX WARN: Code duplicated, block: B:69:0x013a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0148  */
    /* JADX WARN: Code duplicated, block: B:78:0x0153  */
    /* JADX WARN: Code duplicated, block: B:80:0x0156  */
    /* JADX WARN: Code duplicated, block: B:82:0x015a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0160  */
    /* JADX WARN: Code duplicated, block: B:86:0x0163  */
    /* JADX WARN: Code duplicated, block: B:89:0x0168  */
    /* JADX WARN: Code duplicated, block: B:90:0x016b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0178  */
    /* JADX WARN: Code duplicated, block: B:94:0x0189  */
    /* JADX WARN: Code duplicated, block: B:98:0x019b  */
    /* JADX WARN: Instruction removed from duplicated block: B:496:0x091e, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v64, types: [G0.l, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public d(String str, J j3, List list, List list2, o oVar, N0.b bVar) {
        boolean zBooleanValue;
        Locale locale;
        int i3;
        C c3;
        boolean z3;
        long jB;
        boolean zA;
        long j4;
        p pVar;
        boolean z4;
        I0.b bVar2;
        K0.a aVar;
        String str2;
        n nVar;
        long j5;
        float fC;
        boolean z5;
        long j6;
        long j7;
        boolean z6;
        M0.a aVar2;
        boolean z7;
        long j8;
        M0.a aVar3;
        C c4;
        ?? arrayList;
        ?? r3;
        float textSize;
        J j9;
        List list3;
        N0.b bVar3;
        boolean z8;
        Class<u> cls;
        Class<u> cls2;
        ?? r4;
        Spannable spannableString;
        x xVar;
        boolean z9;
        M0.g gVar;
        float fP0;
        int length;
        int i4;
        boolean z10;
        boolean z11;
        M0.o oVar2;
        ArrayList arrayList2;
        int size;
        int i5;
        C c5;
        p pVar2;
        boolean z12;
        C c6;
        I i6;
        int size2;
        int i7;
        Integer[] numArr;
        int i8;
        int size3;
        int i9;
        Integer[] numArr2;
        int iIntValue;
        int i10;
        Integer num;
        int iIntValue2;
        int size4;
        int i11;
        ArrayList arrayList3;
        Integer[] numArr3;
        int i12;
        int i13;
        int i14;
        int i15;
        int size5;
        boolean z13;
        int i16;
        int i17;
        int size6;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        Object obj;
        C c7;
        boolean z14;
        long j10;
        boolean zA2;
        long j11;
        long jB2;
        float fC2;
        long jB3;
        float fC3;
        B0.t tVar;
        float fP1;
        v vVar;
        ?? r5;
        ?? r6;
        w wVar;
        int iMin;
        u[] uVarArr;
        v vVar2;
        int size7;
        int i27;
        int i28;
        C۰۰۳۲d r7;
        G0.v vVar3;
        int i29;
        G0.w wVar2;
        int i30;
        N nB;
        Typeface typeface;
        float fC4;
        int i31 = 0;
        this.f۴۰۳۰a = str;
        this.f۴۰۳۱b = j3;
        this.f۴۰۳۲c = list;
        this.f۴۰۳۳d = list2;
        this.f۴۰۳۴e = oVar;
        this.f۴۰۳۵f = bVar;
        float fB = bVar.b();
        e eVar = new e(1);
        ((TextPaint) eVar).density = fB;
        eVar.f۴۰۴۳b = M0.j.f۴۴۹۳b;
        eVar.f۴۰۴۴c = 3;
        eVar.f۴۰۴۵d = p۰۰۱a0.N.f۶۹۲۲d;
        this.f۴۰۳۶g = eVar;
        if (j.a(j3)) {
            X x3 = i.f۴۰۵۴a;
            X x4 = i.f۴۰۵۴a;
            Y0 y0H = (Y0) x4.f۲۳۱h;
            if (y0H == null) {
                if (p۰۴۰l1.i.c()) {
                    y0H = x4.h();
                    x4.f۲۳۱h = y0H;
                } else {
                    y0H = j.f۴۰۵۵a;
                }
            }
            zBooleanValue = ((Boolean) y0H.getValue()).booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.f۴۰۴۰k = zBooleanValue;
        int i32 = j3.f۴۴۱b.f۵۱۳b;
        I0.b bVar4 = j3.f۴۴۰a.f۴۰۴k;
        if (M0.k.a(i32, 4)) {
            i3 = 2;
        } else if (M0.k.a(i32, 5)) {
            i3 = 3;
        } else if (M0.k.a(i32, 1)) {
            i3 = 0;
        } else if (M0.k.a(i32, 2)) {
            i3 = 1;
        } else {
            if (!(M0.k.a(i32, 3) ? true : M0.k.a(i32, Integer.MIN_VALUE))) {
                throw new IllegalStateException("Invalid TextDirection.".toString());
            }
            int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((bVar4 == null || (locale = ((I0.a) bVar4.f۳۳۹۸h.get(0)).f۳۳۹۶a) == null) ? Locale.getDefault() : locale);
            if (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) {
                i3 = 2;
            } else {
                i3 = 3;
            }
        }
        this.f۴۰۴۱l = i3;
        c cVar = new c(i31, this);
        M0.p pVar3 = j3.f۴۴۱b.f۵۲۰i;
        pVar3 = pVar3 == null ? M0.p.f۴۵۰۵c : pVar3;
        eVar.setFlags(pVar3.f۴۵۰۸b ? eVar.getFlags() | 128 : eVar.getFlags() & (-129));
        int i33 = pVar3.f۴۵۰۷a;
        if (!(i33 == 1)) {
            if (i33 == 2) {
                eVar.getFlags();
                eVar.setHinting(1);
            } else {
                boolean z15 = i33 == 3;
                eVar.getFlags();
                if (z15) {
                }
            }
            c3 = j3.f۴۴۰a;
            z3 = !list.isEmpty();
            jB = m.b(c3.f۳۹۵b);
            zA = N0.n.a(jB, 4294967296L);
            j4 = c3.f۳۹۵b;
            if (zA) {
                fC4 = N0.n.a(jB, 8589934592L) ? m.c(j4) * eVar.getTextSize() : fC4;
                pVar = c3.f۳۹۹f;
                if (pVar != null && c3.f۳۹۷d == null && c3.f۳۹۶c == null) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z4) {
                    z zVar = c3.f۳۹۶c;
                    zVar = zVar == null ? z.f۲۴۶۶l : zVar;
                    vVar3 = c3.f۳۹۷d;
                    if (vVar3 != null) {
                        i29 = vVar3.f۲۴۶۰a;
                    } else {
                        i29 = 0;
                    }
                    wVar2 = c3.f۳۹۸e;
                    if (wVar2 != null) {
                        i30 = wVar2.f۲۴۶۱a;
                    } else {
                        i30 = 1;
                    }
                    nB = ((q) oVar).b(pVar, zVar, i29, i30);
                    if (nB instanceof M) {
                        Object obj2 = ((M) nB).f۲۳۹۸h;
                        p۰۴۵m2.j.d(obj2, "null cannot be cast to non-null type android.graphics.Typeface");
                        typeface = (Typeface) obj2;
                    } else {
                        C۰۱۷۲l r8 = new C۰۱۷۲l(nB, this.f۴۰۳۹j);
                        this.f۴۰۳۹j = r8;
                        Object obj3 = r8.f۲۴۴۳d;
                        p۰۴۵m2.j.d(obj3, "null cannot be cast to non-null type android.graphics.Typeface");
                        typeface = (Typeface) obj3;
                    }
                    eVar.setTypeface(typeface);
                }
                bVar2 = c3.f۴۰۴k;
                aVar = K0.a.f۴۲۶۴a;
                if (bVar2 != null) {
                    I0.b bVar5 = I0.b.f۳۳۹۷j;
                    if (!bVar2.equals(I0.c.f۳۴۰۰a.i())) {
                        aVar.b(eVar, bVar2);
                    }
                }
                str2 = c3.f۴۰۰g;
                if (str2 != null && !str2.equals("")) {
                    eVar.setFontFeatureSettings(str2);
                }
                nVar = c3.f۴۰۳j;
                if (nVar != null && !nVar.equals(n.f۴۴۹۹c)) {
                    eVar.setTextScaleX(eVar.getTextScaleX() * nVar.f۴۵۰۰a);
                    eVar.setTextSkewX(eVar.getTextSkewX() + nVar.f۴۵۰۱b);
                }
                M0.m mVar = c3.f۳۹۴a;
                eVar.d(mVar.b());
                eVar.c(mVar.c(), 9205357640488583168L, mVar.a());
                eVar.f(c3.f۴۰۷n);
                eVar.g(c3.f۴۰۶m);
                eVar.e(c3.f۴۰۹p);
                j5 = c3.f۴۰۱h;
                if (!N0.n.a(m.b(j5), 4294967296L) && m.c(j5) != 0.0f) {
                    float textScaleX = eVar.getTextScaleX() * eVar.getTextSize();
                    float fQ = bVar.Q(j5);
                    if (textScaleX != 0.0f) {
                        fC = fQ / textScaleX;
                        eVar.setLetterSpacing(fC);
                    }
                } else if (N0.n.a(m.b(j5), 8589934592L)) {
                    fC = m.c(j5);
                    eVar.setLetterSpacing(fC);
                }
                if (z3 || !N0.n.a(m.b(j5), 4294967296L) || m.c(j5) == 0.0f) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                j6 = p۰۰۱a0.u.f۶۹۸۲g;
                j7 = c3.f۴۰۵l;
                if (!p۰۰۱a0.u.c(j7, j6) || p۰۰۱a0.u.c(j7, p۰۰۱a0.u.f۶۹۸۱f)) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                aVar2 = c3.f۴۰۲i;
                if (aVar2 != null || Float.compare(aVar2.f۴۴۷۶a, 0.0f) == 0) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                if (!z5 || z6 || z7) {
                    long j12 = z5 ? j5 : m.f۴۶۱۲c;
                    if (z6) {
                        j8 = j7;
                    } else {
                        j8 = j6;
                    }
                    if (z7) {
                        aVar3 = aVar2;
                    } else {
                        aVar3 = null;
                    }
                    c4 = new C(0L, 0L, null, null, null, null, null, j12, aVar3, null, null, j8, null, null, 63103);
                } else {
                    c4 = null;
                }
                if (c4 != null) {
                    size7 = list.size() + 1;
                    arrayList = new ArrayList(size7);
                    i27 = 0;
                    while (i27 < size7) {
                        if (i27 == 0) {
                            r7 = new C۰۰۳۲d(0, this.f۴۰۳۰a.length(), c4);
                            i28 = 1;
                        } else {
                            i28 = 1;
                            r7 = (C۰۰۳۲d) this.f۴۰۳۲c.get(i27 - 1);
                        }
                        arrayList.add(r7);
                        i27 += i28;
                    }
                } else {
                    arrayList = list;
                }
                r3 = this.f۴۰۳۰a;
                textSize = this.f۴۰۳۶g.getTextSize();
                j9 = this.f۴۰۳۱b;
                list3 = this.f۴۰۳۳d;
                bVar3 = this.f۴۰۳۵f;
                z8 = this.f۴۰۴۰k;
                a aVar4 = b.f۴۰۲۷a;
                cls = u.class;
                if (z8 || !p۰۴۰l1.i.c()) {
                    cls2 = cls;
                    r4 = r3;
                } else {
                    x xVar2 = j9.f۴۴۲c;
                    C۰۰۳۷i r12 = (xVar2 == null || (vVar2 = xVar2.f۵۲۸b) == null) ? null : new C۰۰۳۷i(vVar2.f۵۲۵b);
                    boolean z16 = r12 != null && r12.f۴۷۶a == 2;
                    p۰۴۰l1.i iVarA = p۰۴۰l1.i.a();
                    int length2 = r3.length();
                    if (!(iVarA.b() == 1)) {
                        throw new IllegalStateException("Not initialized yet");
                    }
                    if (length2 < 0) {
                        throw new IllegalArgumentException("end cannot be negative");
                    }
                    if (!(length2 >= 0)) {
                        throw new IllegalArgumentException("start should be <= than end");
                    }
                    if (!(r3.length() >= 0)) {
                        throw new IllegalArgumentException("start should be < than charSequence length");
                    }
                    if (!(length2 <= r3.length())) {
                        throw new IllegalArgumentException("end should be < than charSequence length");
                    }
                    if (r3.length() == 0 || length2 == 0) {
                        cls2 = cls;
                    } else {
                        boolean z17 = z16;
                        ?? r9 = iVarA.f۸۸۸۱e.f۸۸۷۳b;
                        r9.getClass();
                        if (r3 instanceof Spannable) {
                            wVar = new w((Spannable) r3);
                        } else if (!(r3 instanceof Spanned) || ((Spanned) r3).nextSpanTransition(-1, length2 + 1, cls) > length2) {
                            wVar = null;
                        } else {
                            wVar = new w();
                            wVar.f۸۹۲۴a = false;
                            wVar.f۸۹۲۵b = new SpannableString(r3);
                        }
                        if (wVar == null || (uVarArr = (u[]) wVar.f۸۹۲۵b.getSpans(0, length2, cls)) == null || uVarArr.length <= 0) {
                            cls2 = cls;
                            iMin = 0;
                        } else {
                            int length3 = uVarArr.length;
                            iMin = 0;
                            int i34 = 0;
                            while (i34 < length3) {
                                int i35 = length3;
                                u uVar = uVarArr[i34];
                                u[] uVarArr2 = uVarArr;
                                int spanStart = wVar.f۸۹۲۵b.getSpanStart(uVar);
                                Class<u> cls3 = cls;
                                int spanEnd = wVar.f۸۹۲۵b.getSpanEnd(uVar);
                                if (spanStart != length2) {
                                    wVar.removeSpan(uVar);
                                }
                                iMin = Math.min(spanStart, iMin);
                                length2 = Math.max(spanEnd, length2);
                                i34++;
                                uVarArr = uVarArr2;
                                cls = cls3;
                                length3 = i35;
                            }
                            cls2 = cls;
                        }
                        if (iMin != length2 && iMin < r3.length()) {
                            w wVar3 = (w) r9.s(r3, iMin, length2, Integer.MAX_VALUE, z17, new p۰۸۷z.s(wVar, 18, (V2.d) r9.f۲۴۴۱b));
                            r6 = wVar3 != null ? wVar3.f۸۹۲۵b : r6;
                        }
                        p۰۴۵m2.j.c(r6);
                        r4 = r6;
                    }
                    r6 = r3;
                    p۰۴۵m2.j.c(r6);
                    r4 = r6;
                }
                if (!arrayList.isEmpty() && list3.isEmpty() && p۰۴۵m2.j.a(j9.f۴۴۱b.f۵۱۵d, M0.o.f۴۵۰۲c)) {
                    r5 = r4;
                    if (!p۰۳۶k0.c.l0(j9.f۴۴۱b.f۵۱۴c)) {
                        if (r4 instanceof Spannable) {
                            spannableString = (Spannable) r4;
                        } else {
                            spannableString = new SpannableString(r4);
                        }
                        if (p۰۴۵m2.j.a(j9.f۴۴۰a.f۴۰۶m, M0.j.f۴۴۹۴c)) {
                            spannableString.setSpan(b.f۴۰۲۷a, 0, r3.length(), 33);
                        }
                        xVar = j9.f۴۴۲c;
                        if (xVar != null) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        if (z9) {
                            tVar = j9.f۴۴۱b;
                            if (tVar.f۵۱۷f == null) {
                                fP1 = p۰۵۳o2.a.p0(tVar.f۵۱۴c, textSize, bVar3);
                                if (!Float.isNaN(fP1)) {
                                    spannableString.setSpan(new E0.g(fP1), 0, spannableString.length(), 33);
                                }
                            } else {
                                B0.t tVar2 = j9.f۴۴۱b;
                                gVar = tVar2.f۵۱۷f;
                                if (gVar == null) {
                                }
                                fP0 = p۰۵۳o2.a.p0(tVar2.f۵۱۴c, textSize, bVar3);
                                if (!Float.isNaN(fP0)) {
                                    if (spannableString.length() != 0) {
                                        length = spannableString.length() + 1;
                                    } else {
                                        if (spannableString.length() != 0) {
                                            throw new NoSuchElementException("Char sequence is empty.");
                                        }
                                        if (spannableString.charAt(p۰۷۱u2.g.C(spannableString)) == '\n') {
                                            length = spannableString.length() + 1;
                                        } else {
                                            length = spannableString.length();
                                        }
                                    }
                                    int i36 = length;
                                    i4 = gVar.f۴۴۸۸b;
                                    if ((i4 & 1) > 0) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if ((i4 & 16) > 0) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    spannableString.setSpan(new E0.h(fP0, i36, z10, z11, gVar.f۴۴۸۷a), 0, spannableString.length(), 33);
                                }
                            }
                        } else {
                            B0.t tVar3 = j9.f۴۴۱b;
                            gVar = tVar3.f۵۱۷f;
                            if (gVar == null) {
                            }
                            fP0 = p۰۵۳o2.a.p0(tVar3.f۵۱۴c, textSize, bVar3);
                            if (!Float.isNaN(fP0)) {
                                if (spannableString.length() != 0) {
                                    length = spannableString.length() + 1;
                                } else {
                                    if (spannableString.length() != 0) {
                                        throw new NoSuchElementException("Char sequence is empty.");
                                    }
                                    if (spannableString.charAt(p۰۷۱u2.g.C(spannableString)) == '\n') {
                                        length = spannableString.length() + 1;
                                    } else {
                                        length = spannableString.length();
                                    }
                                }
                                int i37 = length;
                                i4 = gVar.f۴۴۸۸b;
                                if ((i4 & 1) > 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if ((i4 & 16) > 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                spannableString.setSpan(new E0.h(fP0, i37, z10, z11, gVar.f۴۴۸۷a), 0, spannableString.length(), 33);
                            }
                        }
                        oVar2 = j9.f۴۴۱b.f۵۱۵d;
                        if (oVar2 != null) {
                            long jH0 = p۰۳۶k0.c.h0(0);
                            j10 = oVar2.f۴۵۰۳a;
                            zA2 = m.a(j10, jH0);
                            j11 = oVar2.f۴۵۰۴b;
                            if (zA2) {
                                jB2 = m.b(j10);
                                if (N0.n.a(jB2, 4294967296L)) {
                                    fC2 = bVar3.Q(j10);
                                } else if (N0.n.a(jB2, 8589934592L)) {
                                    fC2 = m.c(j10) * textSize;
                                } else {
                                    fC2 = 0.0f;
                                }
                                jB3 = m.b(j11);
                                if (N0.n.a(jB3, 4294967296L)) {
                                    fC3 = bVar3.Q(j11);
                                } else if (N0.n.a(jB3, 8589934592L)) {
                                    fC3 = textSize * m.c(j11);
                                } else {
                                    fC3 = 0.0f;
                                }
                                spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                            } else {
                                jB2 = m.b(j10);
                                if (N0.n.a(jB2, 4294967296L)) {
                                    fC2 = bVar3.Q(j10);
                                } else if (N0.n.a(jB2, 8589934592L)) {
                                    fC2 = m.c(j10) * textSize;
                                } else {
                                    fC2 = 0.0f;
                                }
                                jB3 = m.b(j11);
                                if (N0.n.a(jB3, 4294967296L)) {
                                    fC3 = bVar3.Q(j11);
                                } else if (N0.n.a(jB3, 8589934592L)) {
                                    fC3 = textSize * m.c(j11);
                                } else {
                                    fC3 = 0.0f;
                                }
                                spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                            }
                        }
                        arrayList2 = new ArrayList(arrayList.size());
                        size = arrayList.size();
                        for (i5 = 0; i5 < size; i5++) {
                            obj = arrayList.get(i5);
                            Object obj4 = ((C۰۰۳۲d) obj).f۴۵۹a;
                            c7 = (C) obj4;
                            if (c7.f۳۹۹f != null) {
                                z14 = true;
                            } else {
                                z14 = true;
                            }
                            if (z14) {
                                arrayList2.add(obj);
                            } else {
                                arrayList2.add(obj);
                            }
                        }
                        c5 = j9.f۴۴۰a;
                        pVar2 = c5.f۳۹۹f;
                        if (pVar2 != null) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        if (z12) {
                            c6 = new C(0L, 0L, c5.f۳۹۶c, c5.f۳۹۷d, c5.f۳۹۸e, pVar2, null, 0L, null, null, null, 0L, null, null, 65475);
                        } else {
                            c6 = new C(0L, 0L, c5.f۳۹۶c, c5.f۳۹۷d, c5.f۳۹۸e, pVar2, null, 0L, null, null, null, 0L, null, null, 65475);
                        }
                        i6 = new I(spannableString, 1, cVar);
                        if (arrayList2.size() <= 1) {
                            size2 = arrayList2.size();
                            i7 = size2 * 2;
                            numArr = new Integer[i7];
                            for (i8 = 0; i8 < i7; i8++) {
                                numArr[i8] = 0;
                            }
                            size3 = arrayList2.size();
                            for (i9 = 0; i9 < size3; i9++) {
                                C۰۰۳۲d r13 = (C۰۰۳۲d) arrayList2.get(i9);
                                numArr[i9] = Integer.valueOf(r13.f۴۶۰b);
                                numArr[i9 + size2] = Integer.valueOf(r13.f۴۶۱c);
                            }
                            numArr2 = numArr;
                            if (numArr2.length > 1) {
                                Arrays.sort(numArr2);
                            }
                            if (i7 != 0) {
                                throw new NoSuchElementException("Array is empty.");
                            }
                            iIntValue = numArr[0].intValue();
                            i10 = 0;
                            while (i10 < i7) {
                                num = numArr[i10];
                                iIntValue2 = num.intValue();
                                if (iIntValue2 == iIntValue) {
                                    arrayList3 = arrayList2;
                                    numArr3 = numArr;
                                    i12 = i7;
                                    i13 = 1;
                                } else {
                                    size4 = arrayList2.size();
                                    i11 = 0;
                                    while (i11 < size4) {
                                        ArrayList arrayList4 = arrayList2;
                                        C۰۰۳۲d r10 = (C۰۰۳۲d) arrayList2.get(i11);
                                        Integer[] numArr4 = numArr;
                                        i14 = r10.f۴۶۰b;
                                        int i38 = i7;
                                        i15 = r10.f۴۶۱c;
                                        if (i14 == i15) {
                                        }
                                        i11++;
                                        numArr = numArr4;
                                        arrayList2 = arrayList4;
                                        i7 = i38;
                                    }
                                    arrayList3 = arrayList2;
                                    numArr3 = numArr;
                                    i12 = i7;
                                    i13 = 1;
                                    if (c6 != null) {
                                        i6.f(c6, Integer.valueOf(iIntValue), num);
                                    }
                                    iIntValue = iIntValue2;
                                }
                                i10 += i13;
                                c6 = c6;
                                numArr = numArr3;
                                arrayList2 = arrayList3;
                                i7 = i12;
                            }
                        } else if (!arrayList2.isEmpty()) {
                            C c8 = (C) ((C۰۰۳۲d) arrayList2.get(0)).f۴۵۹a;
                            i6.f(c6 != null ? c6.c(c8) : c8, Integer.valueOf(((C۰۰۳۲d) arrayList2.get(0)).f۴۶۰b), Integer.valueOf(((C۰۰۳۲d) arrayList2.get(0)).f۴۶۱c));
                        }
                        size5 = arrayList.size();
                        z13 = false;
                        i16 = 0;
                        while (i16 < size5) {
                            C۰۰۳۲d r11 = (C۰۰۳۲d) arrayList.get(i16);
                            i22 = r11.f۴۶۰b;
                            if (i22 >= 0) {
                                aVar = aVar;
                                i23 = 1;
                            } else {
                                aVar = aVar;
                                i23 = 1;
                            }
                            i16 += i23;
                            aVar = aVar;
                        }
                        if (z13) {
                            size6 = arrayList.size();
                            i18 = 0;
                            while (i18 < size6) {
                                C۰۰۳۲d r14 = (C۰۰۳۲d) arrayList.get(i18);
                                i19 = r14.f۴۶۰b;
                                C c9 = (C) r14.f۴۵۹a;
                                i20 = i19 < 0 ? 1 : 1;
                                i18 += i20;
                            }
                        }
                        r5 = spannableString;
                        if (list3.size() > 0) {
                            C۰۰۳۲d r15 = (C۰۰۳۲d) list3.get(0);
                            H.h(r15.f۴۵۹a);
                            for (Object obj5 : spannableString.getSpans(r15.f۴۶۰b, r15.f۴۶۱c, cls2)) {
                                spannableString.removeSpan((u) obj5);
                            }
                            throw null;
                        }
                    }
                } else {
                    if (r4 instanceof Spannable) {
                        spannableString = (Spannable) r4;
                    } else {
                        spannableString = new SpannableString(r4);
                    }
                    if (p۰۴۵m2.j.a(j9.f۴۴۰a.f۴۰۶m, M0.j.f۴۴۹۴c)) {
                        spannableString.setSpan(b.f۴۰۲۷a, 0, r3.length(), 33);
                    }
                    xVar = j9.f۴۴۲c;
                    if (xVar != null || (vVar = xVar.f۵۲۸b) == null) {
                        z9 = false;
                    } else {
                        z9 = vVar.f۵۲۴a;
                    }
                    if (z9) {
                        tVar = j9.f۴۴۱b;
                        if (tVar.f۵۱۷f == null) {
                            fP1 = p۰۵۳o2.a.p0(tVar.f۵۱۴c, textSize, bVar3);
                            if (!Float.isNaN(fP1)) {
                                spannableString.setSpan(new E0.g(fP1), 0, spannableString.length(), 33);
                            }
                        } else {
                            B0.t tVar4 = j9.f۴۴۱b;
                            gVar = tVar4.f۵۱۷f;
                            gVar = gVar == null ? M0.g.f۴۴۸۶c : gVar;
                            fP0 = p۰۵۳o2.a.p0(tVar4.f۵۱۴c, textSize, bVar3);
                            if (!Float.isNaN(fP0)) {
                                if (spannableString.length() != 0) {
                                    length = spannableString.length() + 1;
                                } else {
                                    if (spannableString.length() != 0) {
                                        throw new NoSuchElementException("Char sequence is empty.");
                                    }
                                    if (spannableString.charAt(p۰۷۱u2.g.C(spannableString)) == '\n') {
                                        length = spannableString.length() + 1;
                                    } else {
                                        length = spannableString.length();
                                    }
                                }
                                int i39 = length;
                                i4 = gVar.f۴۴۸۸b;
                                if ((i4 & 1) > 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if ((i4 & 16) > 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                spannableString.setSpan(new E0.h(fP0, i39, z10, z11, gVar.f۴۴۸۷a), 0, spannableString.length(), 33);
                            }
                        }
                    } else {
                        B0.t tVar5 = j9.f۴۴۱b;
                        gVar = tVar5.f۵۱۷f;
                        if (gVar == null) {
                        }
                        fP0 = p۰۵۳o2.a.p0(tVar5.f۵۱۴c, textSize, bVar3);
                        if (!Float.isNaN(fP0)) {
                            if (spannableString.length() != 0) {
                                length = spannableString.length() + 1;
                            } else {
                                if (spannableString.length() != 0) {
                                    throw new NoSuchElementException("Char sequence is empty.");
                                }
                                if (spannableString.charAt(p۰۷۱u2.g.C(spannableString)) == '\n') {
                                    length = spannableString.length() + 1;
                                } else {
                                    length = spannableString.length();
                                }
                            }
                            int i310 = length;
                            i4 = gVar.f۴۴۸۸b;
                            if ((i4 & 1) > 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if ((i4 & 16) > 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            spannableString.setSpan(new E0.h(fP0, i310, z10, z11, gVar.f۴۴۸۷a), 0, spannableString.length(), 33);
                        }
                    }
                    oVar2 = j9.f۴۴۱b.f۵۱۵d;
                    if (oVar2 != null) {
                        long jH1 = p۰۳۶k0.c.h0(0);
                        j10 = oVar2.f۴۵۰۳a;
                        zA2 = m.a(j10, jH1);
                        j11 = oVar2.f۴۵۰۴b;
                        if ((zA2 || !m.a(j11, p۰۳۶k0.c.h0(0))) && !p۰۳۶k0.c.l0(j10) && !p۰۳۶k0.c.l0(j11)) {
                            jB2 = m.b(j10);
                            if (N0.n.a(jB2, 4294967296L)) {
                                fC2 = bVar3.Q(j10);
                            } else if (N0.n.a(jB2, 8589934592L)) {
                                fC2 = m.c(j10) * textSize;
                            } else {
                                fC2 = 0.0f;
                            }
                            jB3 = m.b(j11);
                            if (N0.n.a(jB3, 4294967296L)) {
                                fC3 = bVar3.Q(j11);
                            } else if (N0.n.a(jB3, 8589934592L)) {
                                fC3 = textSize * m.c(j11);
                            } else {
                                fC3 = 0.0f;
                            }
                            spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                        }
                    }
                    arrayList2 = new ArrayList(arrayList.size());
                    size = arrayList.size();
                    while (i5 < size) {
                        obj = arrayList.get(i5);
                        Object obj6 = ((C۰۰۳۲d) obj).f۴۵۹a;
                        c7 = (C) obj6;
                        if (c7.f۳۹۹f != null && c7.f۳۹۷d == null && c7.f۳۹۶c == null) {
                            z14 = false;
                        } else {
                            z14 = true;
                        }
                        if (z14 || ((C) obj6).f۳۹۸e != null) {
                            arrayList2.add(obj);
                        }
                    }
                    c5 = j9.f۴۴۰a;
                    pVar2 = c5.f۳۹۹f;
                    if (pVar2 != null && c5.f۳۹۷d == null && c5.f۳۹۶c == null) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (z12 || c5.f۳۹۸e != null) {
                        c6 = new C(0L, 0L, c5.f۳۹۶c, c5.f۳۹۷d, c5.f۳۹۸e, pVar2, null, 0L, null, null, null, 0L, null, null, 65475);
                    } else {
                        c6 = null;
                    }
                    i6 = new I(spannableString, 1, cVar);
                    if (arrayList2.size() <= 1) {
                        size2 = arrayList2.size();
                        i7 = size2 * 2;
                        numArr = new Integer[i7];
                        while (i8 < i7) {
                            numArr[i8] = 0;
                        }
                        size3 = arrayList2.size();
                        while (i9 < size3) {
                            C۰۰۳۲d r16 = (C۰۰۳۲d) arrayList2.get(i9);
                            numArr[i9] = Integer.valueOf(r16.f۴۶۰b);
                            numArr[i9 + size2] = Integer.valueOf(r16.f۴۶۱c);
                        }
                        numArr2 = numArr;
                        if (numArr2.length > 1) {
                            Arrays.sort(numArr2);
                        }
                        if (i7 != 0) {
                            throw new NoSuchElementException("Array is empty.");
                        }
                        iIntValue = numArr[0].intValue();
                        i10 = 0;
                        while (i10 < i7) {
                            num = numArr[i10];
                            iIntValue2 = num.intValue();
                            if (iIntValue2 == iIntValue) {
                                arrayList3 = arrayList2;
                                numArr3 = numArr;
                                i12 = i7;
                                i13 = 1;
                            } else {
                                size4 = arrayList2.size();
                                i11 = 0;
                                while (i11 < size4) {
                                    ArrayList arrayList5 = arrayList2;
                                    C۰۰۳۲d r17 = (C۰۰۳۲d) arrayList2.get(i11);
                                    Integer[] numArr5 = numArr;
                                    i14 = r17.f۴۶۰b;
                                    int i311 = i7;
                                    i15 = r17.f۴۶۱c;
                                    if (i14 == i15 && AbstractC۰۰۳۵g.c(iIntValue, iIntValue2, i14, i15)) {
                                        C c10 = (C) r17.f۴۵۹a;
                                        c6 = c6 != null ? c6.c(c10) : c10;
                                    }
                                    i11++;
                                    numArr = numArr5;
                                    arrayList2 = arrayList5;
                                    i7 = i311;
                                }
                                arrayList3 = arrayList2;
                                numArr3 = numArr;
                                i12 = i7;
                                i13 = 1;
                                if (c6 != null) {
                                    i6.f(c6, Integer.valueOf(iIntValue), num);
                                }
                                iIntValue = iIntValue2;
                            }
                            i10 += i13;
                            c6 = c6;
                            numArr = numArr3;
                            arrayList2 = arrayList3;
                            i7 = i12;
                        }
                    } else if (!arrayList2.isEmpty()) {
                        C c11 = (C) ((C۰۰۳۲d) arrayList2.get(0)).f۴۵۹a;
                        i6.f(c6 != null ? c6.c(c11) : c11, Integer.valueOf(((C۰۰۳۲d) arrayList2.get(0)).f۴۶۰b), Integer.valueOf(((C۰۰۳۲d) arrayList2.get(0)).f۴۶۱c));
                    }
                    size5 = arrayList.size();
                    z13 = false;
                    i16 = 0;
                    while (i16 < size5) {
                        C۰۰۳۲d r18 = (C۰۰۳۲d) arrayList.get(i16);
                        i22 = r18.f۴۶۰b;
                        if (i22 >= 0 || i22 >= spannableString.length() || (i24 = r18.f۴۶۱c) <= i22 || i24 > spannableString.length()) {
                            aVar = aVar;
                        } else {
                            C c12 = (C) r18.f۴۵۹a;
                            M0.a aVar5 = c12.f۴۰۲i;
                            int i40 = r18.f۴۶۰b;
                            int i41 = r18.f۴۶۱c;
                            if (aVar5 != null) {
                                spannableString.setSpan(new E0.a(aVar5.f۴۴۷۶a, 0), i40, i41, 33);
                            }
                            M0.m mVar2 = c12.f۳۹۴a;
                            p۰۵۳o2.a.s0(spannableString, mVar2.b(), i40, i41);
                            AbstractC۰۴۵۹p r19 = mVar2.c();
                            float fA = mVar2.a();
                            if (r19 != null) {
                                if (r19 instanceof Q) {
                                    p۰۵۳o2.a.s0(spannableString, ((Q) r19).f۶۹۴۲a, i40, i41);
                                } else {
                                    spannableString.setSpan(new L0.b((C۰۴۶۰q) r19, fA), i40, i41, 33);
                                }
                            }
                            M0.j jVar = c12.f۴۰۶m;
                            if (jVar != null) {
                                int i42 = jVar.f۴۴۹۶a;
                                spannableString.setSpan(new E0.k((i42 | 1) == i42, (i42 | 2) == i42), i40, i41, 33);
                            }
                            p۰۵۳o2.a.t0(spannableString, c12.f۳۹۵b, bVar3, i40, i41);
                            String str3 = c12.f۴۰۰g;
                            if (str3 != null) {
                                E0.b bVar6 = new E0.b(0, str3);
                                i25 = 33;
                                spannableString.setSpan(bVar6, i40, i41, 33);
                            } else {
                                i25 = 33;
                            }
                            n nVar2 = c12.f۴۰۳j;
                            if (nVar2 != null) {
                                spannableString.setSpan(new ScaleXSpan(nVar2.f۴۵۰۰a), i40, i41, i25);
                                spannableString.setSpan(new E0.a(nVar2.f۴۵۰۱b, 1), i40, i41, i25);
                            }
                            I0.b bVar7 = c12.f۴۰۴k;
                            if (bVar7 != null) {
                                spannableString.setSpan(aVar.a(bVar7), i40, i41, i25);
                            }
                            long j13 = c12.f۴۰۵l;
                            if (j13 != 16) {
                                spannableString.setSpan(new BackgroundColorSpan(K.C(j13)), i40, i41, 33);
                            }
                            p۰۰۱a0.N n3 = c12.f۴۰۷n;
                            if (n3 != null) {
                                int iC = K.C(n3.f۶۹۲۳a);
                                long j14 = n3.f۶۹۲۴b;
                                float fD = Z.c.d(j14);
                                float fE = Z.c.e(j14);
                                float f3 = n3.f۶۹۲۵c;
                                E0.j jVar2 = new E0.j(iC, fD, fE, f3 == 0.0f ? Float.MIN_VALUE : f3);
                                i26 = 33;
                                spannableString.setSpan(jVar2, i40, i41, 33);
                            } else {
                                i26 = 33;
                            }
                            p۰۰۷c0.e eVar2 = c12.f۴۰۹p;
                            if (eVar2 != null) {
                                spannableString.setSpan(new L0.a(eVar2), i40, i41, i26);
                            }
                            if (N0.n.a(m.b(c12.f۴۰۱h), 4294967296L) || N0.n.a(m.b(c12.f۴۰۱h), 8589934592L)) {
                                i23 = 1;
                                z13 = true;
                            }
                            i16 += i23;
                            aVar = aVar;
                        }
                        i23 = 1;
                        i16 += i23;
                        aVar = aVar;
                    }
                    if (z13) {
                        size6 = arrayList.size();
                        i18 = 0;
                        while (i18 < size6) {
                            C۰۰۳۲d r110 = (C۰۰۳۲d) arrayList.get(i18);
                            i19 = r110.f۴۶۰b;
                            C c13 = (C) r110.f۴۵۹a;
                            if (i19 < 0 && i19 < spannableString.length() && (i21 = r110.f۴۶۱c) > i19) {
                                if (i21 > spannableString.length()) {
                                    i20 = 1;
                                } else {
                                    long j15 = c13.f۴۰۱h;
                                    long jB4 = m.b(j15);
                                    Object fVar = N0.n.a(jB4, 4294967296L) ? new E0.f(bVar3.Q(j15)) : N0.n.a(jB4, 8589934592L) ? new E0.e(m.c(j15)) : null;
                                    if (fVar != null) {
                                        spannableString.setSpan(fVar, i19, i21, 33);
                                    }
                                }
                                i18 += i20;
                            }
                            i18 += i20;
                        }
                    }
                    r5 = spannableString;
                    if (list3.size() > 0) {
                        C۰۰۳۲d r111 = (C۰۰۳۲d) list3.get(0);
                        H.h(r111.f۴۵۹a);
                        while (i17 < r3) {
                            spannableString.removeSpan((u) obj5);
                        }
                        throw null;
                    }
                }
                this.f۴۰۳۷h = r5;
                this.f۴۰۳۸i = new t(r5, this.f۴۰۳۶g, this.f۴۰۴۱l);
            }
            fC4 = bVar.Q(j4);
            eVar.setTextSize(fC4);
            pVar = c3.f۳۹۹f;
            if (pVar != null) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (z4) {
                z zVar2 = c3.f۳۹۶c;
                if (zVar2 == null) {
                }
                vVar3 = c3.f۳۹۷d;
                if (vVar3 != null) {
                    i29 = vVar3.f۲۴۶۰a;
                } else {
                    i29 = 0;
                }
                wVar2 = c3.f۳۹۸e;
                if (wVar2 != null) {
                    i30 = wVar2.f۲۴۶۱a;
                } else {
                    i30 = 1;
                }
                nB = ((q) oVar).b(pVar, zVar2, i29, i30);
                if (nB instanceof M) {
                    C۰۱۷۲l r20 = new C۰۱۷۲l(nB, this.f۴۰۳۹j);
                    this.f۴۰۳۹j = r20;
                    Object obj7 = r20.f۲۴۴۳d;
                    p۰۴۵m2.j.d(obj7, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj7;
                } else {
                    Object obj8 = ((M) nB).f۲۳۹۸h;
                    p۰۴۵m2.j.d(obj8, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj8;
                }
                eVar.setTypeface(typeface);
            }
            bVar2 = c3.f۴۰۴k;
            aVar = K0.a.f۴۲۶۴a;
            if (bVar2 != null) {
                I0.b bVar8 = I0.b.f۳۳۹۷j;
                if (!bVar2.equals(I0.c.f۳۴۰۰a.i())) {
                    aVar.b(eVar, bVar2);
                }
            }
            str2 = c3.f۴۰۰g;
            if (str2 != null) {
                eVar.setFontFeatureSettings(str2);
            }
            nVar = c3.f۴۰۳j;
            if (nVar != null) {
                eVar.setTextScaleX(eVar.getTextScaleX() * nVar.f۴۵۰۰a);
                eVar.setTextSkewX(eVar.getTextSkewX() + nVar.f۴۵۰۱b);
            }
            M0.m mVar3 = c3.f۳۹۴a;
            eVar.d(mVar3.b());
            eVar.c(mVar3.c(), 9205357640488583168L, mVar3.a());
            eVar.f(c3.f۴۰۷n);
            eVar.g(c3.f۴۰۶m);
            eVar.e(c3.f۴۰۹p);
            j5 = c3.f۴۰۱h;
            if (!N0.n.a(m.b(j5), 4294967296L)) {
                if (N0.n.a(m.b(j5), 8589934592L)) {
                    fC = m.c(j5);
                    eVar.setLetterSpacing(fC);
                }
            } else if (N0.n.a(m.b(j5), 8589934592L)) {
                fC = m.c(j5);
                eVar.setLetterSpacing(fC);
            }
            if (z3) {
                z5 = false;
            } else {
                z5 = false;
            }
            j6 = p۰۰۱a0.u.f۶۹۸۲g;
            j7 = c3.f۴۰۵l;
            if (p۰۰۱a0.u.c(j7, j6)) {
                z6 = false;
            } else {
                z6 = false;
            }
            aVar2 = c3.f۴۰۲i;
            if (aVar2 != null) {
                z7 = false;
            } else {
                z7 = false;
            }
            if (z5) {
                long j16 = z5 ? j5 : m.f۴۶۱۲c;
                if (z6) {
                    j8 = j7;
                } else {
                    j8 = j6;
                }
                if (z7) {
                    aVar3 = aVar2;
                } else {
                    aVar3 = null;
                }
                c4 = new C(0L, 0L, null, null, null, null, null, j16, aVar3, null, null, j8, null, null, 63103);
            } else {
                long j17 = z5 ? j5 : m.f۴۶۱۲c;
                if (z6) {
                    j8 = j7;
                } else {
                    j8 = j6;
                }
                if (z7) {
                    aVar3 = aVar2;
                } else {
                    aVar3 = null;
                }
                c4 = new C(0L, 0L, null, null, null, null, null, j17, aVar3, null, null, j8, null, null, 63103);
            }
            if (c4 != null) {
                size7 = list.size() + 1;
                arrayList = new ArrayList(size7);
                i27 = 0;
                while (i27 < size7) {
                    if (i27 == 0) {
                        r7 = new C۰۰۳۲d(0, this.f۴۰۳۰a.length(), c4);
                        i28 = 1;
                    } else {
                        i28 = 1;
                        r7 = (C۰۰۳۲d) this.f۴۰۳۲c.get(i27 - 1);
                    }
                    arrayList.add(r7);
                    i27 += i28;
                }
            } else {
                arrayList = list;
            }
            r3 = this.f۴۰۳۰a;
            textSize = this.f۴۰۳۶g.getTextSize();
            j9 = this.f۴۰۳۱b;
            list3 = this.f۴۰۳۳d;
            bVar3 = this.f۴۰۳۵f;
            z8 = this.f۴۰۴۰k;
            a aVar6 = b.f۴۰۲۷a;
            cls = u.class;
            if (z8) {
                cls2 = cls;
                r4 = r3;
            } else {
                cls2 = cls;
                r4 = r3;
            }
            if (!arrayList.isEmpty()) {
                if (r4 instanceof Spannable) {
                    spannableString = (Spannable) r4;
                } else {
                    spannableString = new SpannableString(r4);
                }
                if (p۰۴۵m2.j.a(j9.f۴۴۰a.f۴۰۶m, M0.j.f۴۴۹۴c)) {
                    spannableString.setSpan(b.f۴۰۲۷a, 0, r3.length(), 33);
                }
                xVar = j9.f۴۴۲c;
                if (xVar != null) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                if (z9) {
                    tVar = j9.f۴۴۱b;
                    if (tVar.f۵۱۷f == null) {
                        fP1 = p۰۵۳o2.a.p0(tVar.f۵۱۴c, textSize, bVar3);
                        if (!Float.isNaN(fP1)) {
                            spannableString.setSpan(new E0.g(fP1), 0, spannableString.length(), 33);
                        }
                    } else {
                        B0.t tVar6 = j9.f۴۴۱b;
                        gVar = tVar6.f۵۱۷f;
                        if (gVar == null) {
                        }
                        fP0 = p۰۵۳o2.a.p0(tVar6.f۵۱۴c, textSize, bVar3);
                        if (!Float.isNaN(fP0)) {
                            if (spannableString.length() != 0) {
                                length = spannableString.length() + 1;
                            } else {
                                if (spannableString.length() != 0) {
                                    throw new NoSuchElementException("Char sequence is empty.");
                                }
                                if (spannableString.charAt(p۰۷۱u2.g.C(spannableString)) == '\n') {
                                    length = spannableString.length() + 1;
                                } else {
                                    length = spannableString.length();
                                }
                            }
                            int i312 = length;
                            i4 = gVar.f۴۴۸۸b;
                            if ((i4 & 1) > 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if ((i4 & 16) > 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            spannableString.setSpan(new E0.h(fP0, i312, z10, z11, gVar.f۴۴۸۷a), 0, spannableString.length(), 33);
                        }
                    }
                } else {
                    B0.t tVar7 = j9.f۴۴۱b;
                    gVar = tVar7.f۵۱۷f;
                    if (gVar == null) {
                    }
                    fP0 = p۰۵۳o2.a.p0(tVar7.f۵۱۴c, textSize, bVar3);
                    if (!Float.isNaN(fP0)) {
                        if (spannableString.length() != 0) {
                            length = spannableString.length() + 1;
                        } else {
                            if (spannableString.length() != 0) {
                                throw new NoSuchElementException("Char sequence is empty.");
                            }
                            if (spannableString.charAt(p۰۷۱u2.g.C(spannableString)) == '\n') {
                                length = spannableString.length() + 1;
                            } else {
                                length = spannableString.length();
                            }
                        }
                        int i313 = length;
                        i4 = gVar.f۴۴۸۸b;
                        if ((i4 & 1) > 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((i4 & 16) > 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        spannableString.setSpan(new E0.h(fP0, i313, z10, z11, gVar.f۴۴۸۷a), 0, spannableString.length(), 33);
                    }
                }
                oVar2 = j9.f۴۴۱b.f۵۱۵d;
                if (oVar2 != null) {
                    long jH2 = p۰۳۶k0.c.h0(0);
                    j10 = oVar2.f۴۵۰۳a;
                    zA2 = m.a(j10, jH2);
                    j11 = oVar2.f۴۵۰۴b;
                    if (zA2) {
                        jB2 = m.b(j10);
                        if (N0.n.a(jB2, 4294967296L)) {
                            fC2 = bVar3.Q(j10);
                        } else if (N0.n.a(jB2, 8589934592L)) {
                            fC2 = m.c(j10) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        jB3 = m.b(j11);
                        if (N0.n.a(jB3, 4294967296L)) {
                            fC3 = bVar3.Q(j11);
                        } else if (N0.n.a(jB3, 8589934592L)) {
                            fC3 = textSize * m.c(j11);
                        } else {
                            fC3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                    } else {
                        jB2 = m.b(j10);
                        if (N0.n.a(jB2, 4294967296L)) {
                            fC2 = bVar3.Q(j10);
                        } else if (N0.n.a(jB2, 8589934592L)) {
                            fC2 = m.c(j10) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        jB3 = m.b(j11);
                        if (N0.n.a(jB3, 4294967296L)) {
                            fC3 = bVar3.Q(j11);
                        } else if (N0.n.a(jB3, 8589934592L)) {
                            fC3 = textSize * m.c(j11);
                        } else {
                            fC3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                    }
                }
                arrayList2 = new ArrayList(arrayList.size());
                size = arrayList.size();
                while (i5 < size) {
                    obj = arrayList.get(i5);
                    Object obj9 = ((C۰۰۳۲d) obj).f۴۵۹a;
                    c7 = (C) obj9;
                    if (c7.f۳۹۹f != null) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    if (z14) {
                        arrayList2.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                c5 = j9.f۴۴۰a;
                pVar2 = c5.f۳۹۹f;
                if (pVar2 != null) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                if (z12) {
                    c6 = new C(0L, 0L, c5.f۳۹۶c, c5.f۳۹۷d, c5.f۳۹۸e, pVar2, null, 0L, null, null, null, 0L, null, null, 65475);
                } else {
                    c6 = new C(0L, 0L, c5.f۳۹۶c, c5.f۳۹۷d, c5.f۳۹۸e, pVar2, null, 0L, null, null, null, 0L, null, null, 65475);
                }
                i6 = new I(spannableString, 1, cVar);
                if (arrayList2.size() <= 1) {
                    size2 = arrayList2.size();
                    i7 = size2 * 2;
                    numArr = new Integer[i7];
                    while (i8 < i7) {
                        numArr[i8] = 0;
                    }
                    size3 = arrayList2.size();
                    while (i9 < size3) {
                        C۰۰۳۲d r112 = (C۰۰۳۲d) arrayList2.get(i9);
                        numArr[i9] = Integer.valueOf(r112.f۴۶۰b);
                        numArr[i9 + size2] = Integer.valueOf(r112.f۴۶۱c);
                    }
                    numArr2 = numArr;
                    if (numArr2.length > 1) {
                        Arrays.sort(numArr2);
                    }
                    if (i7 != 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    iIntValue = numArr[0].intValue();
                    i10 = 0;
                    while (i10 < i7) {
                        num = numArr[i10];
                        iIntValue2 = num.intValue();
                        if (iIntValue2 == iIntValue) {
                            arrayList3 = arrayList2;
                            numArr3 = numArr;
                            i12 = i7;
                            i13 = 1;
                        } else {
                            size4 = arrayList2.size();
                            i11 = 0;
                            while (i11 < size4) {
                                ArrayList arrayList6 = arrayList2;
                                C۰۰۳۲d r113 = (C۰۰۳۲d) arrayList2.get(i11);
                                Integer[] numArr6 = numArr;
                                i14 = r113.f۴۶۰b;
                                int i314 = i7;
                                i15 = r113.f۴۶۱c;
                                if (i14 == i15) {
                                }
                                i11++;
                                numArr = numArr6;
                                arrayList2 = arrayList6;
                                i7 = i314;
                            }
                            arrayList3 = arrayList2;
                            numArr3 = numArr;
                            i12 = i7;
                            i13 = 1;
                            if (c6 != null) {
                                i6.f(c6, Integer.valueOf(iIntValue), num);
                            }
                            iIntValue = iIntValue2;
                        }
                        i10 += i13;
                        c6 = c6;
                        numArr = numArr3;
                        arrayList2 = arrayList3;
                        i7 = i12;
                    }
                } else if (!arrayList2.isEmpty()) {
                    C c14 = (C) ((C۰۰۳۲d) arrayList2.get(0)).f۴۵۹a;
                    i6.f(c6 != null ? c6.c(c14) : c14, Integer.valueOf(((C۰۰۳۲d) arrayList2.get(0)).f۴۶۰b), Integer.valueOf(((C۰۰۳۲d) arrayList2.get(0)).f۴۶۱c));
                }
                size5 = arrayList.size();
                z13 = false;
                i16 = 0;
                while (i16 < size5) {
                    C۰۰۳۲d r114 = (C۰۰۳۲d) arrayList.get(i16);
                    i22 = r114.f۴۶۰b;
                    if (i22 >= 0) {
                        aVar = aVar;
                        i23 = 1;
                    } else {
                        aVar = aVar;
                        i23 = 1;
                    }
                    i16 += i23;
                    aVar = aVar;
                }
                if (z13) {
                    size6 = arrayList.size();
                    i18 = 0;
                    while (i18 < size6) {
                        C۰۰۳۲d r115 = (C۰۰۳۲d) arrayList.get(i18);
                        i19 = r115.f۴۶۰b;
                        C c15 = (C) r115.f۴۵۹a;
                        if (i19 < 0) {
                        }
                        i18 += i20;
                    }
                }
                r5 = spannableString;
                if (list3.size() > 0) {
                    C۰۰۳۲d r116 = (C۰۰۳۲d) list3.get(0);
                    H.h(r116.f۴۵۹a);
                    while (i17 < r3) {
                        spannableString.removeSpan((u) obj5);
                    }
                    throw null;
                }
            } else {
                if (r4 instanceof Spannable) {
                    spannableString = (Spannable) r4;
                } else {
                    spannableString = new SpannableString(r4);
                }
                if (p۰۴۵m2.j.a(j9.f۴۴۰a.f۴۰۶m, M0.j.f۴۴۹۴c)) {
                    spannableString.setSpan(b.f۴۰۲۷a, 0, r3.length(), 33);
                }
                xVar = j9.f۴۴۲c;
                if (xVar != null) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                if (z9) {
                    tVar = j9.f۴۴۱b;
                    if (tVar.f۵۱۷f == null) {
                        fP1 = p۰۵۳o2.a.p0(tVar.f۵۱۴c, textSize, bVar3);
                        if (!Float.isNaN(fP1)) {
                            spannableString.setSpan(new E0.g(fP1), 0, spannableString.length(), 33);
                        }
                    } else {
                        B0.t tVar8 = j9.f۴۴۱b;
                        gVar = tVar8.f۵۱۷f;
                        if (gVar == null) {
                        }
                        fP0 = p۰۵۳o2.a.p0(tVar8.f۵۱۴c, textSize, bVar3);
                        if (!Float.isNaN(fP0)) {
                            if (spannableString.length() != 0) {
                                length = spannableString.length() + 1;
                            } else {
                                if (spannableString.length() != 0) {
                                    throw new NoSuchElementException("Char sequence is empty.");
                                }
                                if (spannableString.charAt(p۰۷۱u2.g.C(spannableString)) == '\n') {
                                    length = spannableString.length() + 1;
                                } else {
                                    length = spannableString.length();
                                }
                            }
                            int i315 = length;
                            i4 = gVar.f۴۴۸۸b;
                            if ((i4 & 1) > 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if ((i4 & 16) > 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            spannableString.setSpan(new E0.h(fP0, i315, z10, z11, gVar.f۴۴۸۷a), 0, spannableString.length(), 33);
                        }
                    }
                } else {
                    B0.t tVar9 = j9.f۴۴۱b;
                    gVar = tVar9.f۵۱۷f;
                    if (gVar == null) {
                    }
                    fP0 = p۰۵۳o2.a.p0(tVar9.f۵۱۴c, textSize, bVar3);
                    if (!Float.isNaN(fP0)) {
                        if (spannableString.length() != 0) {
                            length = spannableString.length() + 1;
                        } else {
                            if (spannableString.length() != 0) {
                                throw new NoSuchElementException("Char sequence is empty.");
                            }
                            if (spannableString.charAt(p۰۷۱u2.g.C(spannableString)) == '\n') {
                                length = spannableString.length() + 1;
                            } else {
                                length = spannableString.length();
                            }
                        }
                        int i316 = length;
                        i4 = gVar.f۴۴۸۸b;
                        if ((i4 & 1) > 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((i4 & 16) > 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        spannableString.setSpan(new E0.h(fP0, i316, z10, z11, gVar.f۴۴۸۷a), 0, spannableString.length(), 33);
                    }
                }
                oVar2 = j9.f۴۴۱b.f۵۱۵d;
                if (oVar2 != null) {
                    long jH3 = p۰۳۶k0.c.h0(0);
                    j10 = oVar2.f۴۵۰۳a;
                    zA2 = m.a(j10, jH3);
                    j11 = oVar2.f۴۵۰۴b;
                    if (zA2) {
                        jB2 = m.b(j10);
                        if (N0.n.a(jB2, 4294967296L)) {
                            fC2 = bVar3.Q(j10);
                        } else if (N0.n.a(jB2, 8589934592L)) {
                            fC2 = m.c(j10) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        jB3 = m.b(j11);
                        if (N0.n.a(jB3, 4294967296L)) {
                            fC3 = bVar3.Q(j11);
                        } else if (N0.n.a(jB3, 8589934592L)) {
                            fC3 = textSize * m.c(j11);
                        } else {
                            fC3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                    } else {
                        jB2 = m.b(j10);
                        if (N0.n.a(jB2, 4294967296L)) {
                            fC2 = bVar3.Q(j10);
                        } else if (N0.n.a(jB2, 8589934592L)) {
                            fC2 = m.c(j10) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        jB3 = m.b(j11);
                        if (N0.n.a(jB3, 4294967296L)) {
                            fC3 = bVar3.Q(j11);
                        } else if (N0.n.a(jB3, 8589934592L)) {
                            fC3 = textSize * m.c(j11);
                        } else {
                            fC3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                    }
                }
                arrayList2 = new ArrayList(arrayList.size());
                size = arrayList.size();
                while (i5 < size) {
                    obj = arrayList.get(i5);
                    Object obj10 = ((C۰۰۳۲d) obj).f۴۵۹a;
                    c7 = (C) obj10;
                    if (c7.f۳۹۹f != null) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    if (z14) {
                        arrayList2.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                c5 = j9.f۴۴۰a;
                pVar2 = c5.f۳۹۹f;
                if (pVar2 != null) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                if (z12) {
                    c6 = new C(0L, 0L, c5.f۳۹۶c, c5.f۳۹۷d, c5.f۳۹۸e, pVar2, null, 0L, null, null, null, 0L, null, null, 65475);
                } else {
                    c6 = new C(0L, 0L, c5.f۳۹۶c, c5.f۳۹۷d, c5.f۳۹۸e, pVar2, null, 0L, null, null, null, 0L, null, null, 65475);
                }
                i6 = new I(spannableString, 1, cVar);
                if (arrayList2.size() <= 1) {
                    size2 = arrayList2.size();
                    i7 = size2 * 2;
                    numArr = new Integer[i7];
                    while (i8 < i7) {
                        numArr[i8] = 0;
                    }
                    size3 = arrayList2.size();
                    while (i9 < size3) {
                        C۰۰۳۲d r117 = (C۰۰۳۲d) arrayList2.get(i9);
                        numArr[i9] = Integer.valueOf(r117.f۴۶۰b);
                        numArr[i9 + size2] = Integer.valueOf(r117.f۴۶۱c);
                    }
                    numArr2 = numArr;
                    if (numArr2.length > 1) {
                        Arrays.sort(numArr2);
                    }
                    if (i7 != 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    iIntValue = numArr[0].intValue();
                    i10 = 0;
                    while (i10 < i7) {
                        num = numArr[i10];
                        iIntValue2 = num.intValue();
                        if (iIntValue2 == iIntValue) {
                            arrayList3 = arrayList2;
                            numArr3 = numArr;
                            i12 = i7;
                            i13 = 1;
                        } else {
                            size4 = arrayList2.size();
                            i11 = 0;
                            while (i11 < size4) {
                                ArrayList arrayList7 = arrayList2;
                                C۰۰۳۲d r118 = (C۰۰۳۲d) arrayList2.get(i11);
                                Integer[] numArr7 = numArr;
                                i14 = r118.f۴۶۰b;
                                int i317 = i7;
                                i15 = r118.f۴۶۱c;
                                if (i14 == i15) {
                                }
                                i11++;
                                numArr = numArr7;
                                arrayList2 = arrayList7;
                                i7 = i317;
                            }
                            arrayList3 = arrayList2;
                            numArr3 = numArr;
                            i12 = i7;
                            i13 = 1;
                            if (c6 != null) {
                                i6.f(c6, Integer.valueOf(iIntValue), num);
                            }
                            iIntValue = iIntValue2;
                        }
                        i10 += i13;
                        c6 = c6;
                        numArr = numArr3;
                        arrayList2 = arrayList3;
                        i7 = i12;
                    }
                } else if (!arrayList2.isEmpty()) {
                    C c16 = (C) ((C۰۰۳۲d) arrayList2.get(0)).f۴۵۹a;
                    i6.f(c6 != null ? c6.c(c16) : c16, Integer.valueOf(((C۰۰۳۲d) arrayList2.get(0)).f۴۶۰b), Integer.valueOf(((C۰۰۳۲d) arrayList2.get(0)).f۴۶۱c));
                }
                size5 = arrayList.size();
                z13 = false;
                i16 = 0;
                while (i16 < size5) {
                    C۰۰۳۲d r119 = (C۰۰۳۲d) arrayList.get(i16);
                    i22 = r119.f۴۶۰b;
                    if (i22 >= 0) {
                        aVar = aVar;
                        i23 = 1;
                    } else {
                        aVar = aVar;
                        i23 = 1;
                    }
                    i16 += i23;
                    aVar = aVar;
                }
                if (z13) {
                    size6 = arrayList.size();
                    i18 = 0;
                    while (i18 < size6) {
                        C۰۰۳۲d r1110 = (C۰۰۳۲d) arrayList.get(i18);
                        i19 = r1110.f۴۶۰b;
                        C c17 = (C) r1110.f۴۵۹a;
                        if (i19 < 0) {
                        }
                        i18 += i20;
                    }
                }
                r5 = spannableString;
                if (list3.size() > 0) {
                    C۰۰۳۲d r1111 = (C۰۰۳۲d) list3.get(0);
                    H.h(r1111.f۴۵۹a);
                    while (i17 < r3) {
                        spannableString.removeSpan((u) obj5);
                    }
                    throw null;
                }
            }
            this.f۴۰۳۷h = r5;
            this.f۴۰۳۸i = new t(r5, this.f۴۰۳۶g, this.f۴۰۴۱l);
        }
        eVar.setFlags(eVar.getFlags() | 64);
        eVar.setHinting(0);
        c3 = j3.f۴۴۰a;
        z3 = !list.isEmpty();
        jB = m.b(c3.f۳۹۵b);
        zA = N0.n.a(jB, 4294967296L);
        j4 = c3.f۳۹۵b;
        if (zA) {
            if (N0.n.a(jB, 8589934592L)) {
            }
            pVar = c3.f۳۹۹f;
            if (pVar != null) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (z4) {
                z zVar3 = c3.f۳۹۶c;
                if (zVar3 == null) {
                }
                vVar3 = c3.f۳۹۷d;
                if (vVar3 != null) {
                    i29 = vVar3.f۲۴۶۰a;
                } else {
                    i29 = 0;
                }
                wVar2 = c3.f۳۹۸e;
                if (wVar2 != null) {
                    i30 = wVar2.f۲۴۶۱a;
                } else {
                    i30 = 1;
                }
                nB = ((q) oVar).b(pVar, zVar3, i29, i30);
                if (nB instanceof M) {
                    C۰۱۷۲l r21 = new C۰۱۷۲l(nB, this.f۴۰۳۹j);
                    this.f۴۰۳۹j = r21;
                    Object obj11 = r21.f۲۴۴۳d;
                    p۰۴۵m2.j.d(obj11, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj11;
                } else {
                    Object obj12 = ((M) nB).f۲۳۹۸h;
                    p۰۴۵m2.j.d(obj12, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj12;
                }
                eVar.setTypeface(typeface);
            }
            bVar2 = c3.f۴۰۴k;
            aVar = K0.a.f۴۲۶۴a;
            if (bVar2 != null) {
                I0.b bVar9 = I0.b.f۳۳۹۷j;
                if (!bVar2.equals(I0.c.f۳۴۰۰a.i())) {
                    aVar.b(eVar, bVar2);
                }
            }
            str2 = c3.f۴۰۰g;
            if (str2 != null) {
                eVar.setFontFeatureSettings(str2);
            }
            nVar = c3.f۴۰۳j;
            if (nVar != null) {
                eVar.setTextScaleX(eVar.getTextScaleX() * nVar.f۴۵۰۰a);
                eVar.setTextSkewX(eVar.getTextSkewX() + nVar.f۴۵۰۱b);
            }
            M0.m mVar4 = c3.f۳۹۴a;
            eVar.d(mVar4.b());
            eVar.c(mVar4.c(), 9205357640488583168L, mVar4.a());
            eVar.f(c3.f۴۰۷n);
            eVar.g(c3.f۴۰۶m);
            eVar.e(c3.f۴۰۹p);
            j5 = c3.f۴۰۱h;
            if (!N0.n.a(m.b(j5), 4294967296L)) {
                if (N0.n.a(m.b(j5), 8589934592L)) {
                    fC = m.c(j5);
                    eVar.setLetterSpacing(fC);
                }
            } else if (N0.n.a(m.b(j5), 8589934592L)) {
                fC = m.c(j5);
                eVar.setLetterSpacing(fC);
            }
            if (z3) {
                z5 = false;
            } else {
                z5 = false;
            }
            j6 = p۰۰۱a0.u.f۶۹۸۲g;
            j7 = c3.f۴۰۵l;
            if (p۰۰۱a0.u.c(j7, j6)) {
                z6 = false;
            } else {
                z6 = false;
            }
            aVar2 = c3.f۴۰۲i;
            if (aVar2 != null) {
                z7 = false;
            } else {
                z7 = false;
            }
            if (z5) {
                long j18 = z5 ? j5 : m.f۴۶۱۲c;
                if (z6) {
                    j8 = j7;
                } else {
                    j8 = j6;
                }
                if (z7) {
                    aVar3 = aVar2;
                } else {
                    aVar3 = null;
                }
                c4 = new C(0L, 0L, null, null, null, null, null, j18, aVar3, null, null, j8, null, null, 63103);
            } else {
                long j19 = z5 ? j5 : m.f۴۶۱۲c;
                if (z6) {
                    j8 = j7;
                } else {
                    j8 = j6;
                }
                if (z7) {
                    aVar3 = aVar2;
                } else {
                    aVar3 = null;
                }
                c4 = new C(0L, 0L, null, null, null, null, null, j19, aVar3, null, null, j8, null, null, 63103);
            }
            if (c4 != null) {
                size7 = list.size() + 1;
                arrayList = new ArrayList(size7);
                i27 = 0;
                while (i27 < size7) {
                    if (i27 == 0) {
                        r7 = new C۰۰۳۲d(0, this.f۴۰۳۰a.length(), c4);
                        i28 = 1;
                    } else {
                        i28 = 1;
                        r7 = (C۰۰۳۲d) this.f۴۰۳۲c.get(i27 - 1);
                    }
                    arrayList.add(r7);
                    i27 += i28;
                }
            } else {
                arrayList = list;
            }
            r3 = this.f۴۰۳۰a;
            textSize = this.f۴۰۳۶g.getTextSize();
            j9 = this.f۴۰۳۱b;
            list3 = this.f۴۰۳۳d;
            bVar3 = this.f۴۰۳۵f;
            z8 = this.f۴۰۴۰k;
            a aVar7 = b.f۴۰۲۷a;
            cls = u.class;
            if (z8) {
                cls2 = cls;
                r4 = r3;
            } else {
                cls2 = cls;
                r4 = r3;
            }
            if (!arrayList.isEmpty()) {
                if (r4 instanceof Spannable) {
                    spannableString = (Spannable) r4;
                } else {
                    spannableString = new SpannableString(r4);
                }
                if (p۰۴۵m2.j.a(j9.f۴۴۰a.f۴۰۶m, M0.j.f۴۴۹۴c)) {
                    spannableString.setSpan(b.f۴۰۲۷a, 0, r3.length(), 33);
                }
                xVar = j9.f۴۴۲c;
                if (xVar != null) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                if (z9) {
                    tVar = j9.f۴۴۱b;
                    if (tVar.f۵۱۷f == null) {
                        fP1 = p۰۵۳o2.a.p0(tVar.f۵۱۴c, textSize, bVar3);
                        if (!Float.isNaN(fP1)) {
                            spannableString.setSpan(new E0.g(fP1), 0, spannableString.length(), 33);
                        }
                    } else {
                        B0.t tVar10 = j9.f۴۴۱b;
                        gVar = tVar10.f۵۱۷f;
                        if (gVar == null) {
                        }
                        fP0 = p۰۵۳o2.a.p0(tVar10.f۵۱۴c, textSize, bVar3);
                        if (!Float.isNaN(fP0)) {
                            if (spannableString.length() != 0) {
                                length = spannableString.length() + 1;
                            } else {
                                if (spannableString.length() != 0) {
                                    throw new NoSuchElementException("Char sequence is empty.");
                                }
                                if (spannableString.charAt(p۰۷۱u2.g.C(spannableString)) == '\n') {
                                    length = spannableString.length() + 1;
                                } else {
                                    length = spannableString.length();
                                }
                            }
                            int i318 = length;
                            i4 = gVar.f۴۴۸۸b;
                            if ((i4 & 1) > 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if ((i4 & 16) > 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            spannableString.setSpan(new E0.h(fP0, i318, z10, z11, gVar.f۴۴۸۷a), 0, spannableString.length(), 33);
                        }
                    }
                } else {
                    B0.t tVar11 = j9.f۴۴۱b;
                    gVar = tVar11.f۵۱۷f;
                    if (gVar == null) {
                    }
                    fP0 = p۰۵۳o2.a.p0(tVar11.f۵۱۴c, textSize, bVar3);
                    if (!Float.isNaN(fP0)) {
                        if (spannableString.length() != 0) {
                            length = spannableString.length() + 1;
                        } else {
                            if (spannableString.length() != 0) {
                                throw new NoSuchElementException("Char sequence is empty.");
                            }
                            if (spannableString.charAt(p۰۷۱u2.g.C(spannableString)) == '\n') {
                                length = spannableString.length() + 1;
                            } else {
                                length = spannableString.length();
                            }
                        }
                        int i319 = length;
                        i4 = gVar.f۴۴۸۸b;
                        if ((i4 & 1) > 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((i4 & 16) > 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        spannableString.setSpan(new E0.h(fP0, i319, z10, z11, gVar.f۴۴۸۷a), 0, spannableString.length(), 33);
                    }
                }
                oVar2 = j9.f۴۴۱b.f۵۱۵d;
                if (oVar2 != null) {
                    long jH4 = p۰۳۶k0.c.h0(0);
                    j10 = oVar2.f۴۵۰۳a;
                    zA2 = m.a(j10, jH4);
                    j11 = oVar2.f۴۵۰۴b;
                    if (zA2) {
                        jB2 = m.b(j10);
                        if (N0.n.a(jB2, 4294967296L)) {
                            fC2 = bVar3.Q(j10);
                        } else if (N0.n.a(jB2, 8589934592L)) {
                            fC2 = m.c(j10) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        jB3 = m.b(j11);
                        if (N0.n.a(jB3, 4294967296L)) {
                            fC3 = bVar3.Q(j11);
                        } else if (N0.n.a(jB3, 8589934592L)) {
                            fC3 = textSize * m.c(j11);
                        } else {
                            fC3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                    } else {
                        jB2 = m.b(j10);
                        if (N0.n.a(jB2, 4294967296L)) {
                            fC2 = bVar3.Q(j10);
                        } else if (N0.n.a(jB2, 8589934592L)) {
                            fC2 = m.c(j10) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        jB3 = m.b(j11);
                        if (N0.n.a(jB3, 4294967296L)) {
                            fC3 = bVar3.Q(j11);
                        } else if (N0.n.a(jB3, 8589934592L)) {
                            fC3 = textSize * m.c(j11);
                        } else {
                            fC3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                    }
                }
                arrayList2 = new ArrayList(arrayList.size());
                size = arrayList.size();
                while (i5 < size) {
                    obj = arrayList.get(i5);
                    Object obj13 = ((C۰۰۳۲d) obj).f۴۵۹a;
                    c7 = (C) obj13;
                    if (c7.f۳۹۹f != null) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    if (z14) {
                        arrayList2.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                c5 = j9.f۴۴۰a;
                pVar2 = c5.f۳۹۹f;
                if (pVar2 != null) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                if (z12) {
                    c6 = new C(0L, 0L, c5.f۳۹۶c, c5.f۳۹۷d, c5.f۳۹۸e, pVar2, null, 0L, null, null, null, 0L, null, null, 65475);
                } else {
                    c6 = new C(0L, 0L, c5.f۳۹۶c, c5.f۳۹۷d, c5.f۳۹۸e, pVar2, null, 0L, null, null, null, 0L, null, null, 65475);
                }
                i6 = new I(spannableString, 1, cVar);
                if (arrayList2.size() <= 1) {
                    size2 = arrayList2.size();
                    i7 = size2 * 2;
                    numArr = new Integer[i7];
                    while (i8 < i7) {
                        numArr[i8] = 0;
                    }
                    size3 = arrayList2.size();
                    while (i9 < size3) {
                        C۰۰۳۲d r1112 = (C۰۰۳۲d) arrayList2.get(i9);
                        numArr[i9] = Integer.valueOf(r1112.f۴۶۰b);
                        numArr[i9 + size2] = Integer.valueOf(r1112.f۴۶۱c);
                    }
                    numArr2 = numArr;
                    if (numArr2.length > 1) {
                        Arrays.sort(numArr2);
                    }
                    if (i7 != 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    iIntValue = numArr[0].intValue();
                    i10 = 0;
                    while (i10 < i7) {
                        num = numArr[i10];
                        iIntValue2 = num.intValue();
                        if (iIntValue2 == iIntValue) {
                            arrayList3 = arrayList2;
                            numArr3 = numArr;
                            i12 = i7;
                            i13 = 1;
                        } else {
                            size4 = arrayList2.size();
                            i11 = 0;
                            while (i11 < size4) {
                                ArrayList arrayList8 = arrayList2;
                                C۰۰۳۲d r1113 = (C۰۰۳۲d) arrayList2.get(i11);
                                Integer[] numArr8 = numArr;
                                i14 = r1113.f۴۶۰b;
                                int i3110 = i7;
                                i15 = r1113.f۴۶۱c;
                                if (i14 == i15) {
                                }
                                i11++;
                                numArr = numArr8;
                                arrayList2 = arrayList8;
                                i7 = i3110;
                            }
                            arrayList3 = arrayList2;
                            numArr3 = numArr;
                            i12 = i7;
                            i13 = 1;
                            if (c6 != null) {
                                i6.f(c6, Integer.valueOf(iIntValue), num);
                            }
                            iIntValue = iIntValue2;
                        }
                        i10 += i13;
                        c6 = c6;
                        numArr = numArr3;
                        arrayList2 = arrayList3;
                        i7 = i12;
                    }
                } else if (!arrayList2.isEmpty()) {
                    C c18 = (C) ((C۰۰۳۲d) arrayList2.get(0)).f۴۵۹a;
                    i6.f(c6 != null ? c6.c(c18) : c18, Integer.valueOf(((C۰۰۳۲d) arrayList2.get(0)).f۴۶۰b), Integer.valueOf(((C۰۰۳۲d) arrayList2.get(0)).f۴۶۱c));
                }
                size5 = arrayList.size();
                z13 = false;
                i16 = 0;
                while (i16 < size5) {
                    C۰۰۳۲d r1114 = (C۰۰۳۲d) arrayList.get(i16);
                    i22 = r1114.f۴۶۰b;
                    if (i22 >= 0) {
                        aVar = aVar;
                        i23 = 1;
                    } else {
                        aVar = aVar;
                        i23 = 1;
                    }
                    i16 += i23;
                    aVar = aVar;
                }
                if (z13) {
                    size6 = arrayList.size();
                    i18 = 0;
                    while (i18 < size6) {
                        C۰۰۳۲d r1115 = (C۰۰۳۲d) arrayList.get(i18);
                        i19 = r1115.f۴۶۰b;
                        C c19 = (C) r1115.f۴۵۹a;
                        if (i19 < 0) {
                        }
                        i18 += i20;
                    }
                }
                r5 = spannableString;
                if (list3.size() > 0) {
                    C۰۰۳۲d r1116 = (C۰۰۳۲d) list3.get(0);
                    H.h(r1116.f۴۵۹a);
                    while (i17 < r3) {
                        spannableString.removeSpan((u) obj5);
                    }
                    throw null;
                }
            } else {
                if (r4 instanceof Spannable) {
                    spannableString = (Spannable) r4;
                } else {
                    spannableString = new SpannableString(r4);
                }
                if (p۰۴۵m2.j.a(j9.f۴۴۰a.f۴۰۶m, M0.j.f۴۴۹۴c)) {
                    spannableString.setSpan(b.f۴۰۲۷a, 0, r3.length(), 33);
                }
                xVar = j9.f۴۴۲c;
                if (xVar != null) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                if (z9) {
                    tVar = j9.f۴۴۱b;
                    if (tVar.f۵۱۷f == null) {
                        fP1 = p۰۵۳o2.a.p0(tVar.f۵۱۴c, textSize, bVar3);
                        if (!Float.isNaN(fP1)) {
                            spannableString.setSpan(new E0.g(fP1), 0, spannableString.length(), 33);
                        }
                    } else {
                        B0.t tVar12 = j9.f۴۴۱b;
                        gVar = tVar12.f۵۱۷f;
                        if (gVar == null) {
                        }
                        fP0 = p۰۵۳o2.a.p0(tVar12.f۵۱۴c, textSize, bVar3);
                        if (!Float.isNaN(fP0)) {
                            if (spannableString.length() != 0) {
                                length = spannableString.length() + 1;
                            } else {
                                if (spannableString.length() != 0) {
                                    throw new NoSuchElementException("Char sequence is empty.");
                                }
                                if (spannableString.charAt(p۰۷۱u2.g.C(spannableString)) == '\n') {
                                    length = spannableString.length() + 1;
                                } else {
                                    length = spannableString.length();
                                }
                            }
                            int i3111 = length;
                            i4 = gVar.f۴۴۸۸b;
                            if ((i4 & 1) > 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if ((i4 & 16) > 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            spannableString.setSpan(new E0.h(fP0, i3111, z10, z11, gVar.f۴۴۸۷a), 0, spannableString.length(), 33);
                        }
                    }
                } else {
                    B0.t tVar13 = j9.f۴۴۱b;
                    gVar = tVar13.f۵۱۷f;
                    if (gVar == null) {
                    }
                    fP0 = p۰۵۳o2.a.p0(tVar13.f۵۱۴c, textSize, bVar3);
                    if (!Float.isNaN(fP0)) {
                        if (spannableString.length() != 0) {
                            length = spannableString.length() + 1;
                        } else {
                            if (spannableString.length() != 0) {
                                throw new NoSuchElementException("Char sequence is empty.");
                            }
                            if (spannableString.charAt(p۰۷۱u2.g.C(spannableString)) == '\n') {
                                length = spannableString.length() + 1;
                            } else {
                                length = spannableString.length();
                            }
                        }
                        int i3112 = length;
                        i4 = gVar.f۴۴۸۸b;
                        if ((i4 & 1) > 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((i4 & 16) > 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        spannableString.setSpan(new E0.h(fP0, i3112, z10, z11, gVar.f۴۴۸۷a), 0, spannableString.length(), 33);
                    }
                }
                oVar2 = j9.f۴۴۱b.f۵۱۵d;
                if (oVar2 != null) {
                    long jH5 = p۰۳۶k0.c.h0(0);
                    j10 = oVar2.f۴۵۰۳a;
                    zA2 = m.a(j10, jH5);
                    j11 = oVar2.f۴۵۰۴b;
                    if (zA2) {
                        jB2 = m.b(j10);
                        if (N0.n.a(jB2, 4294967296L)) {
                            fC2 = bVar3.Q(j10);
                        } else if (N0.n.a(jB2, 8589934592L)) {
                            fC2 = m.c(j10) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        jB3 = m.b(j11);
                        if (N0.n.a(jB3, 4294967296L)) {
                            fC3 = bVar3.Q(j11);
                        } else if (N0.n.a(jB3, 8589934592L)) {
                            fC3 = textSize * m.c(j11);
                        } else {
                            fC3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                    } else {
                        jB2 = m.b(j10);
                        if (N0.n.a(jB2, 4294967296L)) {
                            fC2 = bVar3.Q(j10);
                        } else if (N0.n.a(jB2, 8589934592L)) {
                            fC2 = m.c(j10) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        jB3 = m.b(j11);
                        if (N0.n.a(jB3, 4294967296L)) {
                            fC3 = bVar3.Q(j11);
                        } else if (N0.n.a(jB3, 8589934592L)) {
                            fC3 = textSize * m.c(j11);
                        } else {
                            fC3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                    }
                }
                arrayList2 = new ArrayList(arrayList.size());
                size = arrayList.size();
                while (i5 < size) {
                    obj = arrayList.get(i5);
                    Object obj14 = ((C۰۰۳۲d) obj).f۴۵۹a;
                    c7 = (C) obj14;
                    if (c7.f۳۹۹f != null) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    if (z14) {
                        arrayList2.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                c5 = j9.f۴۴۰a;
                pVar2 = c5.f۳۹۹f;
                if (pVar2 != null) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                if (z12) {
                    c6 = new C(0L, 0L, c5.f۳۹۶c, c5.f۳۹۷d, c5.f۳۹۸e, pVar2, null, 0L, null, null, null, 0L, null, null, 65475);
                } else {
                    c6 = new C(0L, 0L, c5.f۳۹۶c, c5.f۳۹۷d, c5.f۳۹۸e, pVar2, null, 0L, null, null, null, 0L, null, null, 65475);
                }
                i6 = new I(spannableString, 1, cVar);
                if (arrayList2.size() <= 1) {
                    size2 = arrayList2.size();
                    i7 = size2 * 2;
                    numArr = new Integer[i7];
                    while (i8 < i7) {
                        numArr[i8] = 0;
                    }
                    size3 = arrayList2.size();
                    while (i9 < size3) {
                        C۰۰۳۲d r1117 = (C۰۰۳۲d) arrayList2.get(i9);
                        numArr[i9] = Integer.valueOf(r1117.f۴۶۰b);
                        numArr[i9 + size2] = Integer.valueOf(r1117.f۴۶۱c);
                    }
                    numArr2 = numArr;
                    if (numArr2.length > 1) {
                        Arrays.sort(numArr2);
                    }
                    if (i7 != 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    iIntValue = numArr[0].intValue();
                    i10 = 0;
                    while (i10 < i7) {
                        num = numArr[i10];
                        iIntValue2 = num.intValue();
                        if (iIntValue2 == iIntValue) {
                            arrayList3 = arrayList2;
                            numArr3 = numArr;
                            i12 = i7;
                            i13 = 1;
                        } else {
                            size4 = arrayList2.size();
                            i11 = 0;
                            while (i11 < size4) {
                                ArrayList arrayList9 = arrayList2;
                                C۰۰۳۲d r1118 = (C۰۰۳۲d) arrayList2.get(i11);
                                Integer[] numArr9 = numArr;
                                i14 = r1118.f۴۶۰b;
                                int i3113 = i7;
                                i15 = r1118.f۴۶۱c;
                                if (i14 == i15) {
                                }
                                i11++;
                                numArr = numArr9;
                                arrayList2 = arrayList9;
                                i7 = i3113;
                            }
                            arrayList3 = arrayList2;
                            numArr3 = numArr;
                            i12 = i7;
                            i13 = 1;
                            if (c6 != null) {
                                i6.f(c6, Integer.valueOf(iIntValue), num);
                            }
                            iIntValue = iIntValue2;
                        }
                        i10 += i13;
                        c6 = c6;
                        numArr = numArr3;
                        arrayList2 = arrayList3;
                        i7 = i12;
                    }
                } else if (!arrayList2.isEmpty()) {
                    C c110 = (C) ((C۰۰۳۲d) arrayList2.get(0)).f۴۵۹a;
                    i6.f(c6 != null ? c6.c(c110) : c110, Integer.valueOf(((C۰۰۳۲d) arrayList2.get(0)).f۴۶۰b), Integer.valueOf(((C۰۰۳۲d) arrayList2.get(0)).f۴۶۱c));
                }
                size5 = arrayList.size();
                z13 = false;
                i16 = 0;
                while (i16 < size5) {
                    C۰۰۳۲d r1119 = (C۰۰۳۲d) arrayList.get(i16);
                    i22 = r1119.f۴۶۰b;
                    if (i22 >= 0) {
                        aVar = aVar;
                        i23 = 1;
                    } else {
                        aVar = aVar;
                        i23 = 1;
                    }
                    i16 += i23;
                    aVar = aVar;
                }
                if (z13) {
                    size6 = arrayList.size();
                    i18 = 0;
                    while (i18 < size6) {
                        C۰۰۳۲d r11110 = (C۰۰۳۲d) arrayList.get(i18);
                        i19 = r11110.f۴۶۰b;
                        C c111 = (C) r11110.f۴۵۹a;
                        if (i19 < 0) {
                        }
                        i18 += i20;
                    }
                }
                r5 = spannableString;
                if (list3.size() > 0) {
                    C۰۰۳۲d r11111 = (C۰۰۳۲d) list3.get(0);
                    H.h(r11111.f۴۵۹a);
                    while (i17 < r3) {
                        spannableString.removeSpan((u) obj5);
                    }
                    throw null;
                }
            }
            this.f۴۰۳۷h = r5;
            this.f۴۰۳۸i = new t(r5, this.f۴۰۳۶g, this.f۴۰۴۱l);
        }
        fC4 = bVar.Q(j4);
        eVar.setTextSize(fC4);
        pVar = c3.f۳۹۹f;
        if (pVar != null) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (z4) {
            z zVar4 = c3.f۳۹۶c;
            if (zVar4 == null) {
            }
            vVar3 = c3.f۳۹۷d;
            if (vVar3 != null) {
                i29 = vVar3.f۲۴۶۰a;
            } else {
                i29 = 0;
            }
            wVar2 = c3.f۳۹۸e;
            if (wVar2 != null) {
                i30 = wVar2.f۲۴۶۱a;
            } else {
                i30 = 1;
            }
            nB = ((q) oVar).b(pVar, zVar4, i29, i30);
            if (nB instanceof M) {
                C۰۱۷۲l r22 = new C۰۱۷۲l(nB, this.f۴۰۳۹j);
                this.f۴۰۳۹j = r22;
                Object obj15 = r22.f۲۴۴۳d;
                p۰۴۵m2.j.d(obj15, "null cannot be cast to non-null type android.graphics.Typeface");
                typeface = (Typeface) obj15;
            } else {
                Object obj16 = ((M) nB).f۲۳۹۸h;
                p۰۴۵m2.j.d(obj16, "null cannot be cast to non-null type android.graphics.Typeface");
                typeface = (Typeface) obj16;
            }
            eVar.setTypeface(typeface);
        }
        bVar2 = c3.f۴۰۴k;
        aVar = K0.a.f۴۲۶۴a;
        if (bVar2 != null) {
            I0.b bVar10 = I0.b.f۳۳۹۷j;
            if (!bVar2.equals(I0.c.f۳۴۰۰a.i())) {
                aVar.b(eVar, bVar2);
            }
        }
        str2 = c3.f۴۰۰g;
        if (str2 != null) {
            eVar.setFontFeatureSettings(str2);
        }
        nVar = c3.f۴۰۳j;
        if (nVar != null) {
            eVar.setTextScaleX(eVar.getTextScaleX() * nVar.f۴۵۰۰a);
            eVar.setTextSkewX(eVar.getTextSkewX() + nVar.f۴۵۰۱b);
        }
        M0.m mVar5 = c3.f۳۹۴a;
        eVar.d(mVar5.b());
        eVar.c(mVar5.c(), 9205357640488583168L, mVar5.a());
        eVar.f(c3.f۴۰۷n);
        eVar.g(c3.f۴۰۶m);
        eVar.e(c3.f۴۰۹p);
        j5 = c3.f۴۰۱h;
        if (!N0.n.a(m.b(j5), 4294967296L)) {
            if (N0.n.a(m.b(j5), 8589934592L)) {
                fC = m.c(j5);
                eVar.setLetterSpacing(fC);
            }
        } else if (N0.n.a(m.b(j5), 8589934592L)) {
            fC = m.c(j5);
            eVar.setLetterSpacing(fC);
        }
        if (z3) {
            z5 = false;
        } else {
            z5 = false;
        }
        j6 = p۰۰۱a0.u.f۶۹۸۲g;
        j7 = c3.f۴۰۵l;
        if (p۰۰۱a0.u.c(j7, j6)) {
            z6 = false;
        } else {
            z6 = false;
        }
        aVar2 = c3.f۴۰۲i;
        if (aVar2 != null) {
            z7 = false;
        } else {
            z7 = false;
        }
        if (z5) {
            long j110 = z5 ? j5 : m.f۴۶۱۲c;
            if (z6) {
                j8 = j7;
            } else {
                j8 = j6;
            }
            if (z7) {
                aVar3 = aVar2;
            } else {
                aVar3 = null;
            }
            c4 = new C(0L, 0L, null, null, null, null, null, j110, aVar3, null, null, j8, null, null, 63103);
        } else {
            long j111 = z5 ? j5 : m.f۴۶۱۲c;
            if (z6) {
                j8 = j7;
            } else {
                j8 = j6;
            }
            if (z7) {
                aVar3 = aVar2;
            } else {
                aVar3 = null;
            }
            c4 = new C(0L, 0L, null, null, null, null, null, j111, aVar3, null, null, j8, null, null, 63103);
        }
        if (c4 != null) {
            size7 = list.size() + 1;
            arrayList = new ArrayList(size7);
            i27 = 0;
            while (i27 < size7) {
                if (i27 == 0) {
                    r7 = new C۰۰۳۲d(0, this.f۴۰۳۰a.length(), c4);
                    i28 = 1;
                } else {
                    i28 = 1;
                    r7 = (C۰۰۳۲d) this.f۴۰۳۲c.get(i27 - 1);
                }
                arrayList.add(r7);
                i27 += i28;
            }
        } else {
            arrayList = list;
        }
        r3 = this.f۴۰۳۰a;
        textSize = this.f۴۰۳۶g.getTextSize();
        j9 = this.f۴۰۳۱b;
        list3 = this.f۴۰۳۳d;
        bVar3 = this.f۴۰۳۵f;
        z8 = this.f۴۰۴۰k;
        a aVar8 = b.f۴۰۲۷a;
        cls = u.class;
        if (z8) {
            cls2 = cls;
            r4 = r3;
        } else {
            cls2 = cls;
            r4 = r3;
        }
        if (!arrayList.isEmpty()) {
            if (r4 instanceof Spannable) {
                spannableString = (Spannable) r4;
            } else {
                spannableString = new SpannableString(r4);
            }
            if (p۰۴۵m2.j.a(j9.f۴۴۰a.f۴۰۶m, M0.j.f۴۴۹۴c)) {
                spannableString.setSpan(b.f۴۰۲۷a, 0, r3.length(), 33);
            }
            xVar = j9.f۴۴۲c;
            if (xVar != null) {
                z9 = false;
            } else {
                z9 = false;
            }
            if (z9) {
                tVar = j9.f۴۴۱b;
                if (tVar.f۵۱۷f == null) {
                    fP1 = p۰۵۳o2.a.p0(tVar.f۵۱۴c, textSize, bVar3);
                    if (!Float.isNaN(fP1)) {
                        spannableString.setSpan(new E0.g(fP1), 0, spannableString.length(), 33);
                    }
                } else {
                    B0.t tVar14 = j9.f۴۴۱b;
                    gVar = tVar14.f۵۱۷f;
                    if (gVar == null) {
                    }
                    fP0 = p۰۵۳o2.a.p0(tVar14.f۵۱۴c, textSize, bVar3);
                    if (!Float.isNaN(fP0)) {
                        if (spannableString.length() != 0) {
                            length = spannableString.length() + 1;
                        } else {
                            if (spannableString.length() != 0) {
                                throw new NoSuchElementException("Char sequence is empty.");
                            }
                            if (spannableString.charAt(p۰۷۱u2.g.C(spannableString)) == '\n') {
                                length = spannableString.length() + 1;
                            } else {
                                length = spannableString.length();
                            }
                        }
                        int i3114 = length;
                        i4 = gVar.f۴۴۸۸b;
                        if ((i4 & 1) > 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((i4 & 16) > 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        spannableString.setSpan(new E0.h(fP0, i3114, z10, z11, gVar.f۴۴۸۷a), 0, spannableString.length(), 33);
                    }
                }
            } else {
                B0.t tVar15 = j9.f۴۴۱b;
                gVar = tVar15.f۵۱۷f;
                if (gVar == null) {
                }
                fP0 = p۰۵۳o2.a.p0(tVar15.f۵۱۴c, textSize, bVar3);
                if (!Float.isNaN(fP0)) {
                    if (spannableString.length() != 0) {
                        length = spannableString.length() + 1;
                    } else {
                        if (spannableString.length() != 0) {
                            throw new NoSuchElementException("Char sequence is empty.");
                        }
                        if (spannableString.charAt(p۰۷۱u2.g.C(spannableString)) == '\n') {
                            length = spannableString.length() + 1;
                        } else {
                            length = spannableString.length();
                        }
                    }
                    int i3115 = length;
                    i4 = gVar.f۴۴۸۸b;
                    if ((i4 & 1) > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if ((i4 & 16) > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    spannableString.setSpan(new E0.h(fP0, i3115, z10, z11, gVar.f۴۴۸۷a), 0, spannableString.length(), 33);
                }
            }
            oVar2 = j9.f۴۴۱b.f۵۱۵d;
            if (oVar2 != null) {
                long jH6 = p۰۳۶k0.c.h0(0);
                j10 = oVar2.f۴۵۰۳a;
                zA2 = m.a(j10, jH6);
                j11 = oVar2.f۴۵۰۴b;
                if (zA2) {
                    jB2 = m.b(j10);
                    if (N0.n.a(jB2, 4294967296L)) {
                        fC2 = bVar3.Q(j10);
                    } else if (N0.n.a(jB2, 8589934592L)) {
                        fC2 = m.c(j10) * textSize;
                    } else {
                        fC2 = 0.0f;
                    }
                    jB3 = m.b(j11);
                    if (N0.n.a(jB3, 4294967296L)) {
                        fC3 = bVar3.Q(j11);
                    } else if (N0.n.a(jB3, 8589934592L)) {
                        fC3 = textSize * m.c(j11);
                    } else {
                        fC3 = 0.0f;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                } else {
                    jB2 = m.b(j10);
                    if (N0.n.a(jB2, 4294967296L)) {
                        fC2 = bVar3.Q(j10);
                    } else if (N0.n.a(jB2, 8589934592L)) {
                        fC2 = m.c(j10) * textSize;
                    } else {
                        fC2 = 0.0f;
                    }
                    jB3 = m.b(j11);
                    if (N0.n.a(jB3, 4294967296L)) {
                        fC3 = bVar3.Q(j11);
                    } else if (N0.n.a(jB3, 8589934592L)) {
                        fC3 = textSize * m.c(j11);
                    } else {
                        fC3 = 0.0f;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                }
            }
            arrayList2 = new ArrayList(arrayList.size());
            size = arrayList.size();
            while (i5 < size) {
                obj = arrayList.get(i5);
                Object obj17 = ((C۰۰۳۲d) obj).f۴۵۹a;
                c7 = (C) obj17;
                if (c7.f۳۹۹f != null) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                if (z14) {
                    arrayList2.add(obj);
                } else {
                    arrayList2.add(obj);
                }
            }
            c5 = j9.f۴۴۰a;
            pVar2 = c5.f۳۹۹f;
            if (pVar2 != null) {
                z12 = true;
            } else {
                z12 = true;
            }
            if (z12) {
                c6 = new C(0L, 0L, c5.f۳۹۶c, c5.f۳۹۷d, c5.f۳۹۸e, pVar2, null, 0L, null, null, null, 0L, null, null, 65475);
            } else {
                c6 = new C(0L, 0L, c5.f۳۹۶c, c5.f۳۹۷d, c5.f۳۹۸e, pVar2, null, 0L, null, null, null, 0L, null, null, 65475);
            }
            i6 = new I(spannableString, 1, cVar);
            if (arrayList2.size() <= 1) {
                size2 = arrayList2.size();
                i7 = size2 * 2;
                numArr = new Integer[i7];
                while (i8 < i7) {
                    numArr[i8] = 0;
                }
                size3 = arrayList2.size();
                while (i9 < size3) {
                    C۰۰۳۲d r11112 = (C۰۰۳۲d) arrayList2.get(i9);
                    numArr[i9] = Integer.valueOf(r11112.f۴۶۰b);
                    numArr[i9 + size2] = Integer.valueOf(r11112.f۴۶۱c);
                }
                numArr2 = numArr;
                if (numArr2.length > 1) {
                    Arrays.sort(numArr2);
                }
                if (i7 != 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                iIntValue = numArr[0].intValue();
                i10 = 0;
                while (i10 < i7) {
                    num = numArr[i10];
                    iIntValue2 = num.intValue();
                    if (iIntValue2 == iIntValue) {
                        arrayList3 = arrayList2;
                        numArr3 = numArr;
                        i12 = i7;
                        i13 = 1;
                    } else {
                        size4 = arrayList2.size();
                        i11 = 0;
                        while (i11 < size4) {
                            ArrayList arrayList10 = arrayList2;
                            C۰۰۳۲d r11113 = (C۰۰۳۲d) arrayList2.get(i11);
                            Integer[] numArr10 = numArr;
                            i14 = r11113.f۴۶۰b;
                            int i3116 = i7;
                            i15 = r11113.f۴۶۱c;
                            if (i14 == i15) {
                            }
                            i11++;
                            numArr = numArr10;
                            arrayList2 = arrayList10;
                            i7 = i3116;
                        }
                        arrayList3 = arrayList2;
                        numArr3 = numArr;
                        i12 = i7;
                        i13 = 1;
                        if (c6 != null) {
                            i6.f(c6, Integer.valueOf(iIntValue), num);
                        }
                        iIntValue = iIntValue2;
                    }
                    i10 += i13;
                    c6 = c6;
                    numArr = numArr3;
                    arrayList2 = arrayList3;
                    i7 = i12;
                }
            } else if (!arrayList2.isEmpty()) {
                C c112 = (C) ((C۰۰۳۲d) arrayList2.get(0)).f۴۵۹a;
                i6.f(c6 != null ? c6.c(c112) : c112, Integer.valueOf(((C۰۰۳۲d) arrayList2.get(0)).f۴۶۰b), Integer.valueOf(((C۰۰۳۲d) arrayList2.get(0)).f۴۶۱c));
            }
            size5 = arrayList.size();
            z13 = false;
            i16 = 0;
            while (i16 < size5) {
                C۰۰۳۲d r11114 = (C۰۰۳۲d) arrayList.get(i16);
                i22 = r11114.f۴۶۰b;
                if (i22 >= 0) {
                    aVar = aVar;
                    i23 = 1;
                } else {
                    aVar = aVar;
                    i23 = 1;
                }
                i16 += i23;
                aVar = aVar;
            }
            if (z13) {
                size6 = arrayList.size();
                i18 = 0;
                while (i18 < size6) {
                    C۰۰۳۲d r11115 = (C۰۰۳۲d) arrayList.get(i18);
                    i19 = r11115.f۴۶۰b;
                    C c113 = (C) r11115.f۴۵۹a;
                    if (i19 < 0) {
                    }
                    i18 += i20;
                }
            }
            r5 = spannableString;
            if (list3.size() > 0) {
                C۰۰۳۲d r11116 = (C۰۰۳۲d) list3.get(0);
                H.h(r11116.f۴۵۹a);
                while (i17 < r3) {
                    spannableString.removeSpan((u) obj5);
                }
                throw null;
            }
        } else {
            if (r4 instanceof Spannable) {
                spannableString = (Spannable) r4;
            } else {
                spannableString = new SpannableString(r4);
            }
            if (p۰۴۵m2.j.a(j9.f۴۴۰a.f۴۰۶m, M0.j.f۴۴۹۴c)) {
                spannableString.setSpan(b.f۴۰۲۷a, 0, r3.length(), 33);
            }
            xVar = j9.f۴۴۲c;
            if (xVar != null) {
                z9 = false;
            } else {
                z9 = false;
            }
            if (z9) {
                tVar = j9.f۴۴۱b;
                if (tVar.f۵۱۷f == null) {
                    fP1 = p۰۵۳o2.a.p0(tVar.f۵۱۴c, textSize, bVar3);
                    if (!Float.isNaN(fP1)) {
                        spannableString.setSpan(new E0.g(fP1), 0, spannableString.length(), 33);
                    }
                } else {
                    B0.t tVar16 = j9.f۴۴۱b;
                    gVar = tVar16.f۵۱۷f;
                    if (gVar == null) {
                    }
                    fP0 = p۰۵۳o2.a.p0(tVar16.f۵۱۴c, textSize, bVar3);
                    if (!Float.isNaN(fP0)) {
                        if (spannableString.length() != 0) {
                            length = spannableString.length() + 1;
                        } else {
                            if (spannableString.length() != 0) {
                                throw new NoSuchElementException("Char sequence is empty.");
                            }
                            if (spannableString.charAt(p۰۷۱u2.g.C(spannableString)) == '\n') {
                                length = spannableString.length() + 1;
                            } else {
                                length = spannableString.length();
                            }
                        }
                        int i3117 = length;
                        i4 = gVar.f۴۴۸۸b;
                        if ((i4 & 1) > 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((i4 & 16) > 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        spannableString.setSpan(new E0.h(fP0, i3117, z10, z11, gVar.f۴۴۸۷a), 0, spannableString.length(), 33);
                    }
                }
            } else {
                B0.t tVar17 = j9.f۴۴۱b;
                gVar = tVar17.f۵۱۷f;
                if (gVar == null) {
                }
                fP0 = p۰۵۳o2.a.p0(tVar17.f۵۱۴c, textSize, bVar3);
                if (!Float.isNaN(fP0)) {
                    if (spannableString.length() != 0) {
                        length = spannableString.length() + 1;
                    } else {
                        if (spannableString.length() != 0) {
                            throw new NoSuchElementException("Char sequence is empty.");
                        }
                        if (spannableString.charAt(p۰۷۱u2.g.C(spannableString)) == '\n') {
                            length = spannableString.length() + 1;
                        } else {
                            length = spannableString.length();
                        }
                    }
                    int i3118 = length;
                    i4 = gVar.f۴۴۸۸b;
                    if ((i4 & 1) > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if ((i4 & 16) > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    spannableString.setSpan(new E0.h(fP0, i3118, z10, z11, gVar.f۴۴۸۷a), 0, spannableString.length(), 33);
                }
            }
            oVar2 = j9.f۴۴۱b.f۵۱۵d;
            if (oVar2 != null) {
                long jH7 = p۰۳۶k0.c.h0(0);
                j10 = oVar2.f۴۵۰۳a;
                zA2 = m.a(j10, jH7);
                j11 = oVar2.f۴۵۰۴b;
                if (zA2) {
                    jB2 = m.b(j10);
                    if (N0.n.a(jB2, 4294967296L)) {
                        fC2 = bVar3.Q(j10);
                    } else if (N0.n.a(jB2, 8589934592L)) {
                        fC2 = m.c(j10) * textSize;
                    } else {
                        fC2 = 0.0f;
                    }
                    jB3 = m.b(j11);
                    if (N0.n.a(jB3, 4294967296L)) {
                        fC3 = bVar3.Q(j11);
                    } else if (N0.n.a(jB3, 8589934592L)) {
                        fC3 = textSize * m.c(j11);
                    } else {
                        fC3 = 0.0f;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                } else {
                    jB2 = m.b(j10);
                    if (N0.n.a(jB2, 4294967296L)) {
                        fC2 = bVar3.Q(j10);
                    } else if (N0.n.a(jB2, 8589934592L)) {
                        fC2 = m.c(j10) * textSize;
                    } else {
                        fC2 = 0.0f;
                    }
                    jB3 = m.b(j11);
                    if (N0.n.a(jB3, 4294967296L)) {
                        fC3 = bVar3.Q(j11);
                    } else if (N0.n.a(jB3, 8589934592L)) {
                        fC3 = textSize * m.c(j11);
                    } else {
                        fC3 = 0.0f;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                }
            }
            arrayList2 = new ArrayList(arrayList.size());
            size = arrayList.size();
            while (i5 < size) {
                obj = arrayList.get(i5);
                Object obj18 = ((C۰۰۳۲d) obj).f۴۵۹a;
                c7 = (C) obj18;
                if (c7.f۳۹۹f != null) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                if (z14) {
                    arrayList2.add(obj);
                } else {
                    arrayList2.add(obj);
                }
            }
            c5 = j9.f۴۴۰a;
            pVar2 = c5.f۳۹۹f;
            if (pVar2 != null) {
                z12 = true;
            } else {
                z12 = true;
            }
            if (z12) {
                c6 = new C(0L, 0L, c5.f۳۹۶c, c5.f۳۹۷d, c5.f۳۹۸e, pVar2, null, 0L, null, null, null, 0L, null, null, 65475);
            } else {
                c6 = new C(0L, 0L, c5.f۳۹۶c, c5.f۳۹۷d, c5.f۳۹۸e, pVar2, null, 0L, null, null, null, 0L, null, null, 65475);
            }
            i6 = new I(spannableString, 1, cVar);
            if (arrayList2.size() <= 1) {
                size2 = arrayList2.size();
                i7 = size2 * 2;
                numArr = new Integer[i7];
                while (i8 < i7) {
                    numArr[i8] = 0;
                }
                size3 = arrayList2.size();
                while (i9 < size3) {
                    C۰۰۳۲d r11117 = (C۰۰۳۲d) arrayList2.get(i9);
                    numArr[i9] = Integer.valueOf(r11117.f۴۶۰b);
                    numArr[i9 + size2] = Integer.valueOf(r11117.f۴۶۱c);
                }
                numArr2 = numArr;
                if (numArr2.length > 1) {
                    Arrays.sort(numArr2);
                }
                if (i7 != 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                iIntValue = numArr[0].intValue();
                i10 = 0;
                while (i10 < i7) {
                    num = numArr[i10];
                    iIntValue2 = num.intValue();
                    if (iIntValue2 == iIntValue) {
                        arrayList3 = arrayList2;
                        numArr3 = numArr;
                        i12 = i7;
                        i13 = 1;
                    } else {
                        size4 = arrayList2.size();
                        i11 = 0;
                        while (i11 < size4) {
                            ArrayList arrayList11 = arrayList2;
                            C۰۰۳۲d r11118 = (C۰۰۳۲d) arrayList2.get(i11);
                            Integer[] numArr11 = numArr;
                            i14 = r11118.f۴۶۰b;
                            int i3119 = i7;
                            i15 = r11118.f۴۶۱c;
                            if (i14 == i15) {
                            }
                            i11++;
                            numArr = numArr11;
                            arrayList2 = arrayList11;
                            i7 = i3119;
                        }
                        arrayList3 = arrayList2;
                        numArr3 = numArr;
                        i12 = i7;
                        i13 = 1;
                        if (c6 != null) {
                            i6.f(c6, Integer.valueOf(iIntValue), num);
                        }
                        iIntValue = iIntValue2;
                    }
                    i10 += i13;
                    c6 = c6;
                    numArr = numArr3;
                    arrayList2 = arrayList3;
                    i7 = i12;
                }
            } else if (!arrayList2.isEmpty()) {
                C c114 = (C) ((C۰۰۳۲d) arrayList2.get(0)).f۴۵۹a;
                i6.f(c6 != null ? c6.c(c114) : c114, Integer.valueOf(((C۰۰۳۲d) arrayList2.get(0)).f۴۶۰b), Integer.valueOf(((C۰۰۳۲d) arrayList2.get(0)).f۴۶۱c));
            }
            size5 = arrayList.size();
            z13 = false;
            i16 = 0;
            while (i16 < size5) {
                C۰۰۳۲d r11119 = (C۰۰۳۲d) arrayList.get(i16);
                i22 = r11119.f۴۶۰b;
                if (i22 >= 0) {
                    aVar = aVar;
                    i23 = 1;
                } else {
                    aVar = aVar;
                    i23 = 1;
                }
                i16 += i23;
                aVar = aVar;
            }
            if (z13) {
                size6 = arrayList.size();
                i18 = 0;
                while (i18 < size6) {
                    C۰۰۳۲d r111110 = (C۰۰۳۲d) arrayList.get(i18);
                    i19 = r111110.f۴۶۰b;
                    C c115 = (C) r111110.f۴۵۹a;
                    if (i19 < 0) {
                    }
                    i18 += i20;
                }
            }
            r5 = spannableString;
            if (list3.size() > 0) {
                C۰۰۳۲d r111111 = (C۰۰۳۲d) list3.get(0);
                H.h(r111111.f۴۵۹a);
                while (i17 < r3) {
                    spannableString.removeSpan((u) obj5);
                }
                throw null;
            }
        }
        this.f۴۰۳۷h = r5;
        this.f۴۰۳۸i = new t(r5, this.f۴۰۳۶g, this.f۴۰۴۱l);
    }

    @Override // B0.s
    public final float a() {
        Y1.g gVar;
        t tVar = this.f۴۰۳۸i;
        if (!Float.isNaN(tVar.f۷۱۱e)) {
            return tVar.f۷۱۱e;
        }
        TextPaint textPaint = tVar.f۷۰۸b;
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = tVar.f۷۰۷a;
        lineInstance.setText(new C0.p(charSequence, charSequence.length()));
        PriorityQueue<Y1.g> priorityQueue = new PriorityQueue(10, new C0.u(0));
        int i3 = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                gVar = new Y1.g(Integer.valueOf(i3), Integer.valueOf(next));
            } else {
                Y1.g gVar2 = (Y1.g) priorityQueue.peek();
                if (gVar2 != null && ((Number) gVar2.f۶۷۶۲i).intValue() - ((Number) gVar2.f۶۷۶۱h).intValue() < next - i3) {
                    priorityQueue.poll();
                    gVar = new Y1.g(Integer.valueOf(i3), Integer.valueOf(next));
                }
                i3 = next;
            }
            priorityQueue.add(gVar);
            i3 = next;
        }
        float fMax = 0.0f;
        for (Y1.g gVar3 : priorityQueue) {
            fMax = Math.max(fMax, Layout.getDesiredWidth(charSequence, ((Number) gVar3.f۶۷۶۱h).intValue(), ((Number) gVar3.f۶۷۶۲i).intValue(), textPaint));
        }
        tVar.f۷۱۱e = fMax;
        return fMax;
    }

    @Override // B0.s
    public final boolean b() {
        C۰۱۷۲l r3 = this.f۴۰۳۹j;
        if (!(r3 != null ? r3.q() : false)) {
            if (this.f۴۰۴۰k || !j.a(this.f۴۰۳۱b)) {
                return false;
            }
            X x3 = i.f۴۰۵۴a;
            X x4 = i.f۴۰۵۴a;
            Y0 y0H = (Y0) x4.f۲۳۱h;
            if (y0H == null) {
                if (p۰۴۰l1.i.c()) {
                    y0H = x4.h();
                    x4.f۲۳۱h = y0H;
                } else {
                    y0H = j.f۴۰۵۵a;
                }
            }
            if (!((Boolean) y0H.getValue()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @Override // B0.s
    public final float c() {
        return this.f۴۰۳۸i.b();
    }
}
