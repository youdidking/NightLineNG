package H1;

import I1.C۰۲۶۵e0;
import I1.EnumC۰۲۶۸f0;
import I1.T;
import I1.U;
import I1.Y0;
import android.content.Context;
import android.content.res.Configuration;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import p۰۲۲g1.InterfaceC۰۵۶۹i;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.S;
import p۰۷۸w2.o0;
import p۰۹۰z2.V;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B2.e f۳۱۸۱a = AbstractC۰۸۸۳z.a(X.k.I(AbstractC۰۸۸۳z.b(), p۰۷۸w2.F.f۱۱۶۷۷b));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final B2.e f۳۱۸۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile InterfaceC۰۵۶۹i f۳۱۸۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V f۳۱۸۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final V f۳۱۸۵e;

    static {
        o0 o0VarB = AbstractC۰۸۸۳z.b();
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        p۰۴۵m2.j.e(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        f۳۱۸۲b = AbstractC۰۸۸۳z.a(X.k.I(o0VarB, new S(executorServiceNewSingleThreadExecutor)));
        V vC = p۰۹۰z2.H.c(new o(-1, false));
        f۳۱۸۴d = vC;
        f۳۱۸۵e = vC;
    }

    public static o a() {
        return (o) f۳۱۸۴d.getValue();
    }

    public static Context b(Context context) {
        p۰۴۵m2.j.f(context, "base");
        Locale locale = a().f۳۲۱۵b ? new Locale("fa") : new Locale("en");
        Locale.setDefault(locale);
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(locale);
        configuration.setLayoutDirection(locale);
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        p۰۴۵m2.j.e(contextCreateConfigurationContext, "createConfigurationContext(...)");
        return contextCreateConfigurationContext;
    }

    public static o c(o oVar) {
        int iA = n.a(oVar.f۳۱۸۹B);
        C۰۲۶۵e0 r3 = oVar.f۳۲۱۶b0;
        int iA2 = n.a(r3.f۳۷۰۲g);
        if (iA == oVar.f۳۱۸۹B && iA2 == r3.f۳۷۰۲g) {
            return oVar;
        }
        if (iA2 != r3.f۳۷۰۲g) {
            r3 = C۰۲۶۵e0.a(r3, null, null, 0, null, null, false, iA2, 0, 0, 447);
        }
        return o.a(oVar, false, false, null, null, null, null, 0L, 0, 0, 0, null, null, 0L, null, null, null, false, 0, 0L, 0, null, false, 0, null, null, null, false, iA, false, false, 0, null, null, null, false, false, false, 0, 0, false, 0, 0, null, false, false, false, false, null, 0, false, false, false, 0, r3, false, false, false, false, null, null, 0, 0, false, false, 0, null, false, false, null, 0, 0, 0, false, false, false, null, 0, 0, -134217729, -2097153, 16383);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:103:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:110:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:118:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:119:0x0204  */
    /* JADX WARN: Code duplicated, block: B:122:0x0210  */
    /* JADX WARN: Code duplicated, block: B:123:0x0215  */
    /* JADX WARN: Code duplicated, block: B:126:0x0225  */
    /* JADX WARN: Code duplicated, block: B:127:0x022c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0238  */
    /* JADX WARN: Code duplicated, block: B:131:0x023f  */
    /* JADX WARN: Code duplicated, block: B:134:0x024b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0252  */
    /* JADX WARN: Code duplicated, block: B:138:0x025e  */
    /* JADX WARN: Code duplicated, block: B:139:0x0261  */
    /* JADX WARN: Code duplicated, block: B:142:0x026d  */
    /* JADX WARN: Code duplicated, block: B:145:0x027b  */
    /* JADX WARN: Code duplicated, block: B:148:0x0289  */
    /* JADX WARN: Code duplicated, block: B:149:0x0290  */
    /* JADX WARN: Code duplicated, block: B:152:0x029c  */
    /* JADX WARN: Code duplicated, block: B:153:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:156:0x02af  */
    /* JADX WARN: Code duplicated, block: B:157:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:160:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:162:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:165:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:167:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:170:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:171:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:174:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:175:0x0304  */
    /* JADX WARN: Code duplicated, block: B:178:0x0310  */
    /* JADX WARN: Code duplicated, block: B:179:0x0317  */
    /* JADX WARN: Code duplicated, block: B:182:0x0323  */
    /* JADX WARN: Code duplicated, block: B:183:0x0326  */
    /* JADX WARN: Code duplicated, block: B:186:0x0332  */
    /* JADX WARN: Code duplicated, block: B:187:0x0339  */
    /* JADX WARN: Code duplicated, block: B:190:0x0345  */
    /* JADX WARN: Code duplicated, block: B:191:0x034c  */
    /* JADX WARN: Code duplicated, block: B:194:0x0358  */
    /* JADX WARN: Code duplicated, block: B:195:0x035f  */
    /* JADX WARN: Code duplicated, block: B:198:0x036b  */
    /* JADX WARN: Code duplicated, block: B:199:0x0372  */
    /* JADX WARN: Code duplicated, block: B:202:0x037e  */
    /* JADX WARN: Code duplicated, block: B:205:0x038c  */
    /* JADX WARN: Code duplicated, block: B:206:0x0393  */
    /* JADX WARN: Code duplicated, block: B:209:0x039f  */
    /* JADX WARN: Code duplicated, block: B:210:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:213:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:214:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:217:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:218:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:221:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:223:0x03df  */
    /* JADX WARN: Code duplicated, block: B:226:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:234:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:238:0x040a  */
    /* JADX WARN: Code duplicated, block: B:246:0x041a  */
    /* JADX WARN: Code duplicated, block: B:249:0x0429  */
    /* JADX WARN: Code duplicated, block: B:251:0x0430  */
    /* JADX WARN: Code duplicated, block: B:254:0x043d  */
    /* JADX WARN: Code duplicated, block: B:255:0x0440  */
    /* JADX WARN: Code duplicated, block: B:258:0x044c  */
    /* JADX WARN: Code duplicated, block: B:266:0x045c  */
    /* JADX WARN: Code duplicated, block: B:269:0x046b  */
    /* JADX WARN: Code duplicated, block: B:270:0x0472  */
    /* JADX WARN: Code duplicated, block: B:273:0x047e  */
    /* JADX WARN: Code duplicated, block: B:274:0x0483  */
    /* JADX WARN: Code duplicated, block: B:277:0x0493  */
    /* JADX WARN: Code duplicated, block: B:279:0x049a  */
    /* JADX WARN: Code duplicated, block: B:282:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:283:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:286:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:287:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:290:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:291:0x04da  */
    /* JADX WARN: Code duplicated, block: B:294:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:295:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:298:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:299:0x0500  */
    /* JADX WARN: Code duplicated, block: B:302:0x050c  */
    /* JADX WARN: Code duplicated, block: B:303:0x050f  */
    /* JADX WARN: Code duplicated, block: B:306:0x051b  */
    /* JADX WARN: Code duplicated, block: B:307:0x051e  */
    /* JADX WARN: Code duplicated, block: B:310:0x052c  */
    /* JADX WARN: Code duplicated, block: B:311:0x0533  */
    /* JADX WARN: Code duplicated, block: B:314:0x053f  */
    /* JADX WARN: Code duplicated, block: B:315:0x0546  */
    /* JADX WARN: Code duplicated, block: B:318:0x0552  */
    /* JADX WARN: Code duplicated, block: B:319:0x0559  */
    /* JADX WARN: Code duplicated, block: B:322:0x0565  */
    /* JADX WARN: Code duplicated, block: B:323:0x056c  */
    /* JADX WARN: Code duplicated, block: B:326:0x0578  */
    /* JADX WARN: Code duplicated, block: B:327:0x057f  */
    /* JADX WARN: Code duplicated, block: B:330:0x058b  */
    /* JADX WARN: Code duplicated, block: B:331:0x058e  */
    /* JADX WARN: Code duplicated, block: B:334:0x059a  */
    /* JADX WARN: Code duplicated, block: B:335:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:338:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:339:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:342:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:345:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:347:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:350:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:352:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:355:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:356:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:359:0x0609  */
    /* JADX WARN: Code duplicated, block: B:360:0x0610  */
    /* JADX WARN: Code duplicated, block: B:363:0x061c  */
    /* JADX WARN: Code duplicated, block: B:364:0x0623  */
    /* JADX WARN: Code duplicated, block: B:367:0x062f  */
    /* JADX WARN: Code duplicated, block: B:368:0x0636  */
    /* JADX WARN: Code duplicated, block: B:36:0x00af  */
    /* JADX WARN: Code duplicated, block: B:371:0x0642  */
    /* JADX WARN: Code duplicated, block: B:374:0x0650  */
    /* JADX WARN: Code duplicated, block: B:376:0x0657  */
    /* JADX WARN: Code duplicated, block: B:379:0x0664  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:381:0x066b  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:56:0x0106  */
    /* JADX WARN: Code duplicated, block: B:57:0x010b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0117  */
    /* JADX WARN: Code duplicated, block: B:61:0x011a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0126  */
    /* JADX WARN: Code duplicated, block: B:65:0x0129  */
    /* JADX WARN: Code duplicated, block: B:68:0x0135  */
    /* JADX WARN: Code duplicated, block: B:69:0x0138  */
    /* JADX WARN: Code duplicated, block: B:72:0x0144  */
    /* JADX WARN: Code duplicated, block: B:73:0x014b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0157  */
    /* JADX WARN: Code duplicated, block: B:77:0x015e  */
    /* JADX WARN: Code duplicated, block: B:80:0x016a  */
    /* JADX WARN: Code duplicated, block: B:83:0x017a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0181  */
    /* JADX WARN: Code duplicated, block: B:87:0x018d  */
    /* JADX WARN: Code duplicated, block: B:95:0x019d  */
    /* JADX WARN: Code duplicated, block: B:98:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b0  */
    public static o d(p۰۳۷k1.b bVar) {
        boolean zA;
        boolean z3;
        Integer num;
        int iIntValue;
        Integer num2;
        int iIntValue2;
        Integer num3;
        int iIntValue3;
        String str;
        String str2;
        String str3;
        String str4;
        Long l3;
        long jLongValue;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Boolean bool;
        boolean zBooleanValue;
        Integer num4;
        int iIntValue4;
        Integer num5;
        int iIntValue5;
        Object objS;
        Boolean bool2;
        boolean zBooleanValue2;
        Integer num6;
        int iIntValue6;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        Boolean bool3;
        boolean zBooleanValue3;
        Integer num7;
        int iIntValue7;
        Boolean bool4;
        boolean zBooleanValue4;
        Boolean bool5;
        boolean zBooleanValue5;
        Integer num8;
        int iIntValue8;
        Set set;
        Set set2;
        String str17;
        String str18;
        Boolean bool6;
        boolean zBooleanValue6;
        Boolean bool7;
        boolean zBooleanValue7;
        Boolean bool8;
        boolean zBooleanValue8;
        Integer num9;
        int iIntValue9;
        Integer num10;
        int iIntValue10;
        Boolean bool9;
        boolean zBooleanValue9;
        Integer num11;
        int iIntValue11;
        Integer num12;
        int iIntValue12;
        String str19;
        String str20;
        Boolean bool10;
        boolean zBooleanValue10;
        Boolean bool11;
        boolean zBooleanValue11;
        Boolean bool12;
        boolean zBooleanValue12;
        Boolean bool13;
        boolean zBooleanValue13;
        String str21;
        Integer num13;
        int iIntValue13;
        Boolean bool14;
        boolean zBooleanValue14;
        Boolean bool15;
        boolean zBooleanValue15;
        Boolean bool16;
        boolean zBooleanValue16;
        Integer num14;
        int iIntValue14;
        Object objS2;
        Object objS3;
        Integer num15;
        int iIntValue15;
        String str22;
        String str23;
        Object objS4;
        Boolean bool17;
        boolean zBooleanValue17;
        Integer num16;
        int iIntValue16;
        Integer num17;
        int iIntValue17;
        Integer num18;
        int iIntValue18;
        Boolean bool18;
        boolean zBooleanValue18;
        Boolean bool19;
        boolean zBooleanValue19;
        Boolean bool20;
        boolean zBooleanValue20;
        Boolean bool21;
        boolean zBooleanValue21;
        String str24;
        String str25;
        String str26;
        String str27;
        Integer num19;
        int iIntValue19;
        Integer num20;
        int iIntValue20;
        Boolean bool22;
        boolean zBooleanValue22;
        Boolean bool23;
        boolean zBooleanValue23;
        Integer num21;
        int iIntValue21;
        String str28;
        String str29;
        Boolean bool24;
        boolean zBooleanValue24;
        Boolean bool25;
        boolean zBooleanValue25;
        String str30;
        Integer num22;
        int iIntValue22;
        Integer num23;
        int iIntValue23;
        Integer num24;
        int iIntValue24;
        Boolean bool26;
        boolean zBooleanValue26;
        Boolean bool27;
        boolean zBooleanValue27;
        Boolean bool28;
        boolean zBooleanValue28;
        String str31;
        Integer num25;
        int iIntValue25;
        Integer num26;
        int iIntValue26;
        String str32;
        String str33;
        String str34;
        String str35;
        Object obj = Y0.f۳۶۴۰h;
        Z1.y yVar = Z1.y.f۶۸۷۹h;
        EnumC۰۲۶۸f0 r3 = EnumC۰۲۶۸f0.f۳۷۰۸h;
        U u3 = U.f۳۵۹۶h;
        p۰۴۵m2.j.f(T.CLOUDFLARE_GOOGLE, "dnsPreset");
        Object obj2 = EnumC۰۲۶۸f0.f۳۷۰۸h;
        Object obj3 = U.f۳۵۹۶h;
        Object obj4 = T.CLOUDFLARE_GOOGLE;
        p۰۴۵m2.j.f(obj4, "dnsPreset");
        Boolean bool29 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۲۷n);
        boolean zBooleanValue29 = bool29 != null ? bool29.booleanValue() : false;
        String str36 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۳۱p);
        String str37 = str36 == null ? "" : str36;
        String str38 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۳۲q);
        String str39 = str38 == null ? "" : str38;
        String str40 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۳۴r);
        String str41 = str40 == null ? "" : str40;
        String str42 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۳۶s);
        String str43 = str42 == null ? "" : str42;
        Long l4 = (Long) bVar.c(AbstractC۰۲۳۶a.f۳۱۳۸t);
        long jLongValue2 = l4 != null ? l4.longValue() : 0L;
        try {
            try {
                try {
                    try {
                        if (p۰۴۵m2.j.a(bVar.c(AbstractC۰۲۳۶a.f۳۱۴۰u), Boolean.TRUE)) {
                            Boolean bool30 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۲۹o);
                            if (bool30 != null) {
                                zA = bool30.booleanValue();
                            } else {
                                z3 = false;
                            }
                            num = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۴۲v);
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            num2 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۴۴w);
                            if (num2 != null) {
                                iIntValue2 = num2.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            num3 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۴۶x);
                            if (num3 != null) {
                                iIntValue3 = num3.intValue();
                            } else {
                                iIntValue3 = 0;
                            }
                            str = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۴۸y);
                            if (str == null) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            str3 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۵۰z);
                            if (str3 == null) {
                                str4 = "";
                            } else {
                                str4 = str3;
                            }
                            l3 = (Long) bVar.c(AbstractC۰۲۳۶a.f۳۰۵۵A);
                            if (l3 != null) {
                                jLongValue = l3.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            str5 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۵۷B);
                            if (str5 == null) {
                                str6 = "";
                            } else {
                                str6 = str5;
                            }
                            str7 = (String) bVar.c(AbstractC۰۲۳۶a.C);
                            if (str7 == null) {
                                str8 = "";
                            } else {
                                str8 = str7;
                            }
                            str9 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۰D);
                            if (str9 == null) {
                                str10 = "";
                            } else {
                                str10 = str9;
                            }
                            bool = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۲E);
                            if (bool != null) {
                                zBooleanValue = bool.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            num4 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۴F);
                            if (num4 != null) {
                                iIntValue4 = num4.intValue();
                            } else {
                                iIntValue4 = 0;
                            }
                            Long l5 = (Long) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۶G);
                            long jLongValue3 = l5 != null ? l5.longValue() : 0L;
                            num5 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۸H);
                            if (num5 != null) {
                                iIntValue5 = num5.intValue();
                            } else {
                                iIntValue5 = 0;
                            }
                            str35 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۰I);
                            if (str35 == null) {
                                str35 = "";
                            }
                            objS = Y0.valueOf(str35);
                            if (!(objS instanceof Y1.i)) {
                                obj = objS;
                            }
                            Y0 y3 = (Y0) obj;
                            bool2 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۲J);
                            if (bool2 != null) {
                                zBooleanValue2 = bool2.booleanValue();
                            } else {
                                zBooleanValue2 = false;
                            }
                            num6 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۴K);
                            if (num6 != null) {
                                iIntValue6 = num6.intValue();
                            } else {
                                iIntValue6 = 0;
                            }
                            str11 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۶L);
                            if (str11 == null) {
                                str12 = "";
                            } else {
                                str12 = str11;
                            }
                            str13 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۸M);
                            if (str13 == null) {
                                str14 = "";
                            } else {
                                str14 = str13;
                            }
                            str15 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۰N);
                            if (str15 == null) {
                                str16 = "";
                            } else {
                                str16 = str15;
                            }
                            bool3 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۲O);
                            if (bool3 != null) {
                                zBooleanValue3 = bool3.booleanValue();
                            } else {
                                zBooleanValue3 = true;
                            }
                            num7 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۴P);
                            if (num7 != null) {
                                iIntValue7 = num7.intValue();
                            } else {
                                iIntValue7 = 1500;
                            }
                            int iA = n.a(iIntValue7);
                            bool4 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۵Q);
                            if (bool4 != null) {
                                zBooleanValue4 = bool4.booleanValue();
                            } else {
                                zBooleanValue4 = true;
                            }
                            bool5 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۷R);
                            if (bool5 != null) {
                                zBooleanValue5 = bool5.booleanValue();
                            } else {
                                zBooleanValue5 = true;
                            }
                            num8 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۹S);
                            if (num8 != null) {
                                iIntValue8 = num8.intValue();
                            } else {
                                iIntValue8 = 0;
                            }
                            set = (Set) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۱T);
                            if (set == null) {
                                set2 = yVar;
                            } else {
                                set2 = set;
                            }
                            str17 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۳U);
                            if (str17 == null) {
                                str17 = "https://cloudflare-dns.com/dns-query";
                            }
                            String str44 = str17;
                            str18 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۵V);
                            if (str18 == null) {
                                str18 = "8.8.8.8";
                            }
                            String str45 = str18;
                            bool6 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۷W);
                            if (bool6 != null) {
                                zBooleanValue6 = bool6.booleanValue();
                            } else {
                                zBooleanValue6 = false;
                            }
                            bool7 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۸X);
                            if (bool7 != null) {
                                zBooleanValue7 = bool7.booleanValue();
                            } else {
                                zBooleanValue7 = false;
                            }
                            bool8 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۹Y);
                            if (bool8 != null) {
                                zBooleanValue8 = bool8.booleanValue();
                            } else {
                                zBooleanValue8 = false;
                            }
                            num9 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۰۰Z);
                            if (num9 != null) {
                                iIntValue9 = num9.intValue();
                            } else {
                                iIntValue9 = 10808;
                            }
                            int i3 = iIntValue9;
                            num10 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۰۲a0);
                            if (num10 != null) {
                                iIntValue10 = num10.intValue();
                            } else {
                                iIntValue10 = 10809;
                            }
                            int i4 = iIntValue10;
                            bool9 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۰۴b0);
                            if (bool9 != null) {
                                zBooleanValue9 = bool9.booleanValue();
                            } else {
                                zBooleanValue9 = false;
                            }
                            num11 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۰۶c0);
                            if (num11 != null) {
                                iIntValue11 = num11.intValue();
                            } else {
                                iIntValue11 = 0;
                            }
                            num12 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۰۸d0);
                            if (num12 != null) {
                                iIntValue12 = num12.intValue();
                            } else {
                                iIntValue12 = 0;
                            }
                            str19 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۱۰e0);
                            if (str19 == null) {
                                str20 = "";
                            } else {
                                str20 = str19;
                            }
                            bool10 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۱۲f0);
                            if (bool10 != null) {
                                zBooleanValue10 = bool10.booleanValue();
                            } else {
                                zBooleanValue10 = false;
                            }
                            bool11 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۱۴g0);
                            if (bool11 != null) {
                                zBooleanValue11 = bool11.booleanValue();
                            } else {
                                zBooleanValue11 = true;
                            }
                            bool12 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۱۶h0);
                            if (bool12 != null) {
                                zBooleanValue12 = bool12.booleanValue();
                            } else {
                                zBooleanValue12 = false;
                            }
                            bool13 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۱۸i0);
                            if (bool13 != null) {
                                zBooleanValue13 = bool13.booleanValue();
                            } else {
                                zBooleanValue13 = true;
                            }
                            str21 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۲۰j0);
                            if (str21 == null) {
                                str21 = "warning";
                            }
                            String str46 = str21;
                            num13 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۲۲k0);
                            if (num13 != null) {
                                iIntValue13 = num13.intValue();
                            } else {
                                iIntValue13 = 0;
                            }
                            bool14 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۲۴l0);
                            if (bool14 != null) {
                                zBooleanValue14 = bool14.booleanValue();
                            } else {
                                zBooleanValue14 = true;
                            }
                            bool15 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۲۶m0);
                            if (bool15 != null) {
                                zBooleanValue15 = bool15.booleanValue();
                            } else {
                                zBooleanValue15 = true;
                            }
                            bool16 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۲۸n0);
                            if (bool16 != null) {
                                zBooleanValue16 = bool16.booleanValue();
                            } else {
                                zBooleanValue16 = false;
                            }
                            num14 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۳۰o0);
                            if (num14 != null) {
                                iIntValue14 = num14.intValue();
                            } else {
                                iIntValue14 = 2;
                            }
                            int i5 = iIntValue14;
                            str34 = (String) bVar.c(AbstractC۰۲۳۶a.p0);
                            if (str34 == null) {
                                str34 = "";
                            }
                            objS2 = EnumC۰۲۶۸f0.valueOf(str34);
                            if (!(objS2 instanceof Y1.i)) {
                                obj2 = objS2;
                            }
                            EnumC۰۲۶۸f0 r67 = (EnumC۰۲۶۸f0) obj2;
                            str33 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۳۳q0);
                            if (str33 == null) {
                                str33 = "";
                            }
                            objS3 = U.valueOf(str33);
                            if (!(objS3 instanceof Y1.i)) {
                                obj3 = objS3;
                            }
                            U u4 = (U) obj3;
                            num15 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۳۵r0);
                            if (num15 != null) {
                                iIntValue15 = num15.intValue();
                            } else {
                                iIntValue15 = 443;
                            }
                            int i6 = iIntValue15;
                            str22 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۳۷s0);
                            if (str22 == null) {
                                str23 = "tgju.org";
                            } else {
                                str23 = str22;
                            }
                            str32 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۳۹t0);
                            if (str32 == null) {
                                str32 = "";
                            }
                            objS4 = T.valueOf(str32);
                            if (!(objS4 instanceof Y1.i)) {
                                obj4 = objS4;
                            }
                            T t3 = (T) obj4;
                            bool17 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۴۱u0);
                            if (bool17 != null) {
                                zBooleanValue17 = bool17.booleanValue();
                            } else {
                                zBooleanValue17 = true;
                            }
                            num16 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۴۳v0);
                            if (num16 != null) {
                                iIntValue16 = num16.intValue();
                            } else {
                                iIntValue16 = 1280;
                            }
                            int iA2 = n.a(iIntValue16);
                            num17 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۴۵w0);
                            if (num17 != null) {
                                iIntValue17 = num17.intValue();
                            } else {
                                iIntValue17 = 5;
                            }
                            int i7 = iIntValue17;
                            num18 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۴۷x0);
                            if (num18 != null) {
                                iIntValue18 = num18.intValue();
                            } else {
                                iIntValue18 = 1;
                            }
                            C۰۲۶۵e0 r4 = new C۰۲۶۵e0(r67, u4, i6, str23, t3, zBooleanValue17, iA2, i7, iIntValue18);
                            bool18 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۴۹y0);
                            if (bool18 != null) {
                                zBooleanValue18 = bool18.booleanValue();
                            } else {
                                zBooleanValue18 = true;
                            }
                            bool19 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۵۱z0);
                            if (bool19 != null) {
                                zBooleanValue19 = bool19.booleanValue();
                            } else {
                                zBooleanValue19 = false;
                            }
                            bool20 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۵۶A0);
                            if (bool20 != null) {
                                zBooleanValue20 = bool20.booleanValue();
                            } else {
                                zBooleanValue20 = false;
                            }
                            bool21 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۵۸B0);
                            if (bool21 != null) {
                                zBooleanValue21 = bool21.booleanValue();
                            } else {
                                zBooleanValue21 = false;
                            }
                            str24 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۵۹C0);
                            if (str24 == null) {
                                str25 = "";
                            } else {
                                str25 = str24;
                            }
                            str26 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۱D0);
                            if (str26 == null) {
                                str27 = "";
                            } else {
                                str27 = str26;
                            }
                            num19 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۳E0);
                            if (num19 != null) {
                                iIntValue19 = num19.intValue();
                            } else {
                                iIntValue19 = 8;
                            }
                            num20 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۵F0);
                            if (num20 != null) {
                                iIntValue20 = num20.intValue();
                            } else {
                                iIntValue20 = 8;
                            }
                            bool22 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۷G0);
                            if (bool22 != null) {
                                zBooleanValue22 = bool22.booleanValue();
                            } else {
                                zBooleanValue22 = true;
                            }
                            bool23 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۹H0);
                            if (bool23 != null) {
                                zBooleanValue23 = bool23.booleanValue();
                            } else {
                                zBooleanValue23 = false;
                            }
                            num21 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۱I0);
                            if (num21 != null) {
                                iIntValue21 = num21.intValue();
                            } else {
                                iIntValue21 = 0;
                            }
                            str28 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۳J0);
                            if (str28 == null) {
                                str29 = "";
                            } else {
                                str29 = str28;
                            }
                            bool24 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۵K0);
                            if (bool24 != null) {
                                zBooleanValue24 = bool24.booleanValue();
                            } else {
                                zBooleanValue24 = false;
                            }
                            bool25 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۷L0);
                            if (bool25 != null) {
                                zBooleanValue25 = bool25.booleanValue();
                            } else {
                                zBooleanValue25 = false;
                            }
                            str30 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۹M0);
                            if (str30 == null) {
                                str30 = "warn";
                            }
                            String str47 = str30;
                            num22 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۱N0);
                            if (num22 != null) {
                                iIntValue22 = num22.intValue();
                            } else {
                                iIntValue22 = 300;
                            }
                            int i8 = iIntValue22;
                            num23 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۳O0);
                            if (num23 != null) {
                                iIntValue23 = num23.intValue();
                            } else {
                                iIntValue23 = 60;
                            }
                            int i9 = iIntValue23;
                            num24 = (Integer) bVar.c(AbstractC۰۲۳۶a.P0);
                            if (num24 != null) {
                                iIntValue24 = num24.intValue();
                            } else {
                                iIntValue24 = 0;
                            }
                            bool26 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۶Q0);
                            if (bool26 != null) {
                                zBooleanValue26 = bool26.booleanValue();
                            } else {
                                zBooleanValue26 = false;
                            }
                            bool27 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۸R0);
                            if (bool27 != null) {
                                zBooleanValue27 = bool27.booleanValue();
                            } else {
                                zBooleanValue27 = true;
                            }
                            bool28 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۰S0);
                            if (bool28 != null) {
                                zBooleanValue28 = bool28.booleanValue();
                            } else {
                                zBooleanValue28 = false;
                            }
                            str31 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۲T0);
                            if (str31 == null) {
                                str31 = "bridge:VEC-27";
                            }
                            String str48 = str31;
                            num25 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۴U0);
                            if (num25 != null) {
                                iIntValue25 = num25.intValue();
                            } else {
                                iIntValue25 = 20;
                            }
                            int i10 = iIntValue25;
                            num26 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۶V0);
                            if (num26 != null) {
                                iIntValue26 = num26.intValue();
                            } else {
                                iIntValue26 = 10819;
                            }
                            return new o(zBooleanValue29, z3, str37, str39, str41, str43, jLongValue2, iIntValue, iIntValue2, iIntValue3, str2, str4, jLongValue, str6, str8, str10, zBooleanValue, iIntValue4, jLongValue3, iIntValue5, y3, zBooleanValue2, iIntValue6, str12, str14, str16, zBooleanValue3, iA, zBooleanValue4, zBooleanValue5, iIntValue8, set2, str44, str45, zBooleanValue6, zBooleanValue7, zBooleanValue8, i3, i4, zBooleanValue9, iIntValue11, iIntValue12, str20, zBooleanValue10, zBooleanValue11, zBooleanValue12, zBooleanValue13, str46, iIntValue13, zBooleanValue14, zBooleanValue15, zBooleanValue16, i5, r4, zBooleanValue18, zBooleanValue19, zBooleanValue20, zBooleanValue21, str25, str27, iIntValue19, iIntValue20, zBooleanValue22, zBooleanValue23, iIntValue21, str29, zBooleanValue24, zBooleanValue25, str47, i8, i9, iIntValue24, zBooleanValue26, zBooleanValue27, zBooleanValue28, str48, i10, iIntValue26);
                        }
                        zA = p۰۴۵m2.j.a(Locale.getDefault().getLanguage(), "fa");
                        str33 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۳۳q0);
                        if (str33 == null) {
                            str33 = "";
                        }
                        objS3 = U.valueOf(str33);
                    } catch (Throwable th) {
                        objS3 = Y0.d.s(th);
                    }
                    str34 = (String) bVar.c(AbstractC۰۲۳۶a.p0);
                    if (str34 == null) {
                        str34 = "";
                    }
                    objS2 = EnumC۰۲۶۸f0.valueOf(str34);
                } catch (Throwable th2) {
                    objS2 = Y0.d.s(th2);
                }
                str32 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۳۹t0);
                if (str32 == null) {
                    str32 = "";
                }
                objS4 = T.valueOf(str32);
            } catch (Throwable th3) {
                objS4 = Y0.d.s(th3);
            }
            str35 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۰I);
            if (str35 == null) {
                str35 = "";
            }
            objS = Y0.valueOf(str35);
        } catch (Throwable th4) {
            objS = Y0.d.s(th4);
        }
        z3 = zA;
        num = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۴۲v);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        num2 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۴۴w);
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        num3 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۴۶x);
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = 0;
        }
        str = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۴۸y);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        str3 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۵۰z);
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        l3 = (Long) bVar.c(AbstractC۰۲۳۶a.f۳۰۵۵A);
        if (l3 != null) {
            jLongValue = l3.longValue();
        } else {
            jLongValue = 0;
        }
        str5 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۵۷B);
        if (str5 == null) {
            str6 = "";
        } else {
            str6 = str5;
        }
        str7 = (String) bVar.c(AbstractC۰۲۳۶a.C);
        if (str7 == null) {
            str8 = "";
        } else {
            str8 = str7;
        }
        str9 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۰D);
        if (str9 == null) {
            str10 = "";
        } else {
            str10 = str9;
        }
        bool = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۲E);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        num4 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۴F);
        if (num4 != null) {
            iIntValue4 = num4.intValue();
        } else {
            iIntValue4 = 0;
        }
        Long l6 = (Long) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۶G);
        long jLongValue4 = l6 != null ? l6.longValue() : 0L;
        num5 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۸H);
        if (num5 != null) {
            iIntValue5 = num5.intValue();
        } else {
            iIntValue5 = 0;
        }
        if (!(objS instanceof Y1.i)) {
            obj = objS;
        }
        Y0 y4 = (Y0) obj;
        bool2 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۲J);
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        num6 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۴K);
        if (num6 != null) {
            iIntValue6 = num6.intValue();
        } else {
            iIntValue6 = 0;
        }
        str11 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۶L);
        if (str11 == null) {
            str12 = "";
        } else {
            str12 = str11;
        }
        str13 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۸M);
        if (str13 == null) {
            str14 = "";
        } else {
            str14 = str13;
        }
        str15 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۰N);
        if (str15 == null) {
            str16 = "";
        } else {
            str16 = str15;
        }
        bool3 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۲O);
        if (bool3 != null) {
            zBooleanValue3 = bool3.booleanValue();
        } else {
            zBooleanValue3 = true;
        }
        num7 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۴P);
        if (num7 != null) {
            iIntValue7 = num7.intValue();
        } else {
            iIntValue7 = 1500;
        }
        int iA3 = n.a(iIntValue7);
        bool4 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۵Q);
        if (bool4 != null) {
            zBooleanValue4 = bool4.booleanValue();
        } else {
            zBooleanValue4 = true;
        }
        bool5 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۷R);
        if (bool5 != null) {
            zBooleanValue5 = bool5.booleanValue();
        } else {
            zBooleanValue5 = true;
        }
        num8 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۹S);
        if (num8 != null) {
            iIntValue8 = num8.intValue();
        } else {
            iIntValue8 = 0;
        }
        set = (Set) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۱T);
        if (set == null) {
            set2 = yVar;
        } else {
            set2 = set;
        }
        str17 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۳U);
        if (str17 == null) {
            str17 = "https://cloudflare-dns.com/dns-query";
        }
        String str49 = str17;
        str18 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۵V);
        if (str18 == null) {
            str18 = "8.8.8.8";
        }
        String str410 = str18;
        bool6 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۷W);
        if (bool6 != null) {
            zBooleanValue6 = bool6.booleanValue();
        } else {
            zBooleanValue6 = false;
        }
        bool7 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۸X);
        if (bool7 != null) {
            zBooleanValue7 = bool7.booleanValue();
        } else {
            zBooleanValue7 = false;
        }
        bool8 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۹Y);
        if (bool8 != null) {
            zBooleanValue8 = bool8.booleanValue();
        } else {
            zBooleanValue8 = false;
        }
        num9 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۰۰Z);
        if (num9 != null) {
            iIntValue9 = num9.intValue();
        } else {
            iIntValue9 = 10808;
        }
        int i11 = iIntValue9;
        num10 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۰۲a0);
        if (num10 != null) {
            iIntValue10 = num10.intValue();
        } else {
            iIntValue10 = 10809;
        }
        int i12 = iIntValue10;
        bool9 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۰۴b0);
        if (bool9 != null) {
            zBooleanValue9 = bool9.booleanValue();
        } else {
            zBooleanValue9 = false;
        }
        num11 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۰۶c0);
        if (num11 != null) {
            iIntValue11 = num11.intValue();
        } else {
            iIntValue11 = 0;
        }
        num12 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۰۸d0);
        if (num12 != null) {
            iIntValue12 = num12.intValue();
        } else {
            iIntValue12 = 0;
        }
        str19 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۱۰e0);
        if (str19 == null) {
            str20 = "";
        } else {
            str20 = str19;
        }
        bool10 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۱۲f0);
        if (bool10 != null) {
            zBooleanValue10 = bool10.booleanValue();
        } else {
            zBooleanValue10 = false;
        }
        bool11 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۱۴g0);
        if (bool11 != null) {
            zBooleanValue11 = bool11.booleanValue();
        } else {
            zBooleanValue11 = true;
        }
        bool12 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۱۶h0);
        if (bool12 != null) {
            zBooleanValue12 = bool12.booleanValue();
        } else {
            zBooleanValue12 = false;
        }
        bool13 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۱۸i0);
        if (bool13 != null) {
            zBooleanValue13 = bool13.booleanValue();
        } else {
            zBooleanValue13 = true;
        }
        str21 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۲۰j0);
        if (str21 == null) {
            str21 = "warning";
        }
        String str411 = str21;
        num13 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۲۲k0);
        if (num13 != null) {
            iIntValue13 = num13.intValue();
        } else {
            iIntValue13 = 0;
        }
        bool14 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۲۴l0);
        if (bool14 != null) {
            zBooleanValue14 = bool14.booleanValue();
        } else {
            zBooleanValue14 = true;
        }
        bool15 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۲۶m0);
        if (bool15 != null) {
            zBooleanValue15 = bool15.booleanValue();
        } else {
            zBooleanValue15 = true;
        }
        bool16 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۲۸n0);
        if (bool16 != null) {
            zBooleanValue16 = bool16.booleanValue();
        } else {
            zBooleanValue16 = false;
        }
        num14 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۳۰o0);
        if (num14 != null) {
            iIntValue14 = num14.intValue();
        } else {
            iIntValue14 = 2;
        }
        int i13 = iIntValue14;
        if (!(objS2 instanceof Y1.i)) {
            obj2 = objS2;
        }
        EnumC۰۲۶۸f0 r68 = (EnumC۰۲۶۸f0) obj2;
        if (!(objS3 instanceof Y1.i)) {
            obj3 = objS3;
        }
        U u5 = (U) obj3;
        num15 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۳۵r0);
        if (num15 != null) {
            iIntValue15 = num15.intValue();
        } else {
            iIntValue15 = 443;
        }
        int i14 = iIntValue15;
        str22 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۳۷s0);
        if (str22 == null) {
            str23 = "tgju.org";
        } else {
            str23 = str22;
        }
        if (!(objS4 instanceof Y1.i)) {
            obj4 = objS4;
        }
        T t4 = (T) obj4;
        bool17 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۴۱u0);
        if (bool17 != null) {
            zBooleanValue17 = bool17.booleanValue();
        } else {
            zBooleanValue17 = true;
        }
        num16 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۴۳v0);
        if (num16 != null) {
            iIntValue16 = num16.intValue();
        } else {
            iIntValue16 = 1280;
        }
        int iA4 = n.a(iIntValue16);
        num17 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۴۵w0);
        if (num17 != null) {
            iIntValue17 = num17.intValue();
        } else {
            iIntValue17 = 5;
        }
        int i15 = iIntValue17;
        num18 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۱۴۷x0);
        if (num18 != null) {
            iIntValue18 = num18.intValue();
        } else {
            iIntValue18 = 1;
        }
        C۰۲۶۵e0 r5 = new C۰۲۶۵e0(r68, u5, i14, str23, t4, zBooleanValue17, iA4, i15, iIntValue18);
        bool18 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۴۹y0);
        if (bool18 != null) {
            zBooleanValue18 = bool18.booleanValue();
        } else {
            zBooleanValue18 = true;
        }
        bool19 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۵۱z0);
        if (bool19 != null) {
            zBooleanValue19 = bool19.booleanValue();
        } else {
            zBooleanValue19 = false;
        }
        bool20 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۵۶A0);
        if (bool20 != null) {
            zBooleanValue20 = bool20.booleanValue();
        } else {
            zBooleanValue20 = false;
        }
        bool21 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۵۸B0);
        if (bool21 != null) {
            zBooleanValue21 = bool21.booleanValue();
        } else {
            zBooleanValue21 = false;
        }
        str24 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۵۹C0);
        if (str24 == null) {
            str25 = "";
        } else {
            str25 = str24;
        }
        str26 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۱D0);
        if (str26 == null) {
            str27 = "";
        } else {
            str27 = str26;
        }
        num19 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۳E0);
        if (num19 != null) {
            iIntValue19 = num19.intValue();
        } else {
            iIntValue19 = 8;
        }
        num20 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۵F0);
        if (num20 != null) {
            iIntValue20 = num20.intValue();
        } else {
            iIntValue20 = 8;
        }
        bool22 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۷G0);
        if (bool22 != null) {
            zBooleanValue22 = bool22.booleanValue();
        } else {
            zBooleanValue22 = true;
        }
        bool23 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۶۹H0);
        if (bool23 != null) {
            zBooleanValue23 = bool23.booleanValue();
        } else {
            zBooleanValue23 = false;
        }
        num21 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۱I0);
        if (num21 != null) {
            iIntValue21 = num21.intValue();
        } else {
            iIntValue21 = 0;
        }
        str28 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۳J0);
        if (str28 == null) {
            str29 = "";
        } else {
            str29 = str28;
        }
        bool24 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۵K0);
        if (bool24 != null) {
            zBooleanValue24 = bool24.booleanValue();
        } else {
            zBooleanValue24 = false;
        }
        bool25 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۷L0);
        if (bool25 != null) {
            zBooleanValue25 = bool25.booleanValue();
        } else {
            zBooleanValue25 = false;
        }
        str30 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۷۹M0);
        if (str30 == null) {
            str30 = "warn";
        }
        String str412 = str30;
        num22 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۱N0);
        if (num22 != null) {
            iIntValue22 = num22.intValue();
        } else {
            iIntValue22 = 300;
        }
        int i16 = iIntValue22;
        num23 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۳O0);
        if (num23 != null) {
            iIntValue23 = num23.intValue();
        } else {
            iIntValue23 = 60;
        }
        int i17 = iIntValue23;
        num24 = (Integer) bVar.c(AbstractC۰۲۳۶a.P0);
        if (num24 != null) {
            iIntValue24 = num24.intValue();
        } else {
            iIntValue24 = 0;
        }
        bool26 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۶Q0);
        if (bool26 != null) {
            zBooleanValue26 = bool26.booleanValue();
        } else {
            zBooleanValue26 = false;
        }
        bool27 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۸۸R0);
        if (bool27 != null) {
            zBooleanValue27 = bool27.booleanValue();
        } else {
            zBooleanValue27 = true;
        }
        bool28 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۰S0);
        if (bool28 != null) {
            zBooleanValue28 = bool28.booleanValue();
        } else {
            zBooleanValue28 = false;
        }
        str31 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۲T0);
        if (str31 == null) {
            str31 = "bridge:VEC-27";
        }
        String str413 = str31;
        num25 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۴U0);
        if (num25 != null) {
            iIntValue25 = num25.intValue();
        } else {
            iIntValue25 = 20;
        }
        int i18 = iIntValue25;
        num26 = (Integer) bVar.c(AbstractC۰۲۳۶a.f۳۰۹۶V0);
        if (num26 != null) {
            iIntValue26 = num26.intValue();
        } else {
            iIntValue26 = 10819;
        }
        return new o(zBooleanValue29, z3, str37, str39, str41, str43, jLongValue2, iIntValue, iIntValue2, iIntValue3, str2, str4, jLongValue, str6, str8, str10, zBooleanValue, iIntValue4, jLongValue4, iIntValue5, y4, zBooleanValue2, iIntValue6, str12, str14, str16, zBooleanValue3, iA3, zBooleanValue4, zBooleanValue5, iIntValue8, set2, str49, str410, zBooleanValue6, zBooleanValue7, zBooleanValue8, i11, i12, zBooleanValue9, iIntValue11, iIntValue12, str20, zBooleanValue10, zBooleanValue11, zBooleanValue12, zBooleanValue13, str411, iIntValue13, zBooleanValue14, zBooleanValue15, zBooleanValue16, i13, r5, zBooleanValue18, zBooleanValue19, zBooleanValue20, zBooleanValue21, str25, str27, iIntValue19, iIntValue20, zBooleanValue22, zBooleanValue23, iIntValue21, str29, zBooleanValue24, zBooleanValue25, str412, i16, i17, iIntValue24, zBooleanValue26, zBooleanValue27, zBooleanValue28, str413, i18, iIntValue26);
    }

    public static void e(p۰۴۱l2.c cVar) {
        V v3 = f۳۱۸۴d;
        o oVar = (o) v3.getValue();
        o oVarC = c((o) cVar.i(oVar));
        v3.getClass();
        v3.l(null, oVarC);
        AtomicBoolean atomicBoolean = y.f۳۳۰۲a;
        p۰۴۵m2.j.f(oVar, "before");
        if (!o.a(oVarC, oVar.f۳۲۱۳a, oVar.f۳۲۱۵b, oVar.f۳۲۱۷c, oVar.f۳۲۱۹d, oVar.f۳۲۲۱e, oVar.f۳۲۲۳f, oVar.f۳۲۲۵g, oVar.f۳۲۲۷h, oVar.f۳۲۲۹i, oVar.f۳۲۳۱j, oVar.f۳۲۳۳k, oVar.f۳۲۳۵l, oVar.f۳۲۳۷m, oVar.f۳۲۳۹n, oVar.f۳۲۴۱o, oVar.f۳۲۴۳p, oVar.f۳۲۴۴q, oVar.f۳۲۴۶r, oVar.f۳۲۴۸s, 0, null, false, 0, null, null, null, false, 0, false, false, 0, null, null, null, false, false, false, 0, 0, false, oVar.f۳۲۰۱O, oVar.f۳۲۰۲P, oVar.f۳۲۰۳Q, false, false, false, false, null, 0, false, false, false, oVar.f۳۲۱۴a0, oVar.f۳۲۱۶b0, oVar.f۳۲۱۸c0, oVar.f۳۲۲۰d0, false, false, null, null, 0, 0, false, false, 0, null, false, false, null, 0, 0, 0, false, false, false, null, 0, 0, -524288, -15730433, 16383).equals(oVar)) {
            y.f۳۳۰۲a.set(true);
        }
        InterfaceC۰۵۶۹i r3 = f۳۱۸۳c;
        if (r3 == null) {
            return;
        }
        AbstractC۰۸۸۳z.r(f۳۱۸۲b, null, 0, new l(r3, cVar, null), 3);
    }
}
