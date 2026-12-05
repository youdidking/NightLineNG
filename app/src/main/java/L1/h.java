package L1;

import A.k;
import I1.C۰۳۱۷w;
import Z1.m;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SecureRandom f۴۴۳۴a = new SecureRandom();

    public static g a(String str, boolean z3) throws JSONException, NoSuchAlgorithmException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArr = new byte[32];
        SecureRandom secureRandom = f۴۴۳۴a;
        secureRandom.nextBytes(bArr);
        String strC = c(bArr);
        byte[] bArr2 = new byte[16];
        secureRandom.nextBytes(bArr2);
        char[] charArray = str.toCharArray();
        j.e(charArray, "toCharArray(...)");
        byte[] encoded = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(new PBEKeySpec(charArray, bArr2, 10000, 256)).getEncoded();
        JSONObject jSONObjectPut = new JSONObject().put("salt", c(bArr2));
        j.c(encoded);
        JSONObject jSONObjectPut2 = jSONObjectPut.put("hash", c(encoded)).put("iter", 10000);
        j.e(jSONObjectPut2, "put(...)");
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("secret", strC).put("ver", 1).put("createdAt", jCurrentTimeMillis);
        String string = UUID.randomUUID().toString();
        j.e(string, "toString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        j.e(lowerCase, "toLowerCase(...)");
        String strB = b(14, "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz23456789");
        String strB2 = b(16, "abcdefghjkmnpqrstuvwxyz23456789");
        JSONObject jSONObjectPut4 = new JSONObject().put("id", "u_".concat(b(10, "abcdefghjkmnpqrstuvwxyz23456789"))).put("name", p۰۷۱u2.g.c0(48, "مدیر NIGHTLINE رایگان")).put("note", "حسابِ پیش\u200cفرض مدیریت").put("enabled", true).put("uuid", lowerCase).put("trojanPassword", strB);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-224");
        byte[] bytes = strB.getBytes(p۰۷۱u2.a.f۱۱۶۰۰a);
        j.e(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        j.e(bArrDigest, "digest(...)");
        JSONObject jSONObjectPut5 = jSONObjectPut4.put("trojanHash", c(bArrDigest)).put("subToken", strB2).put("trafficLimitGB", 0).put("usedUpBytes", 0).put("usedDownBytes", 0).put("connections", 0).put("expiryDays", 0).put("expiresAt", 0).put("startOnFirstUse", false).put("firstConnectedAt", 0).put("lastSeenAt", 0).put("createdAt", jCurrentTimeMillis);
        JSONObject jSONObject = new JSONObject("{\"enableVless\":true,\"enableTrojan\":true,\"killSwitch\":false,\"wsPath\":\"/\",\"earlyData\":2048,\"tlsPorts\":[443,8443,2053,2083,2087,2096],\"httpPorts\":[80,8080,8880,2052,2082,2086,2095],\"enableHttpPorts\":false,\"fingerprint\":\"chrome\",\"alpn\":\"http/1.1\",\"enableECH\":false,\"cleanIPs\":[\"www.speedtest.net#Speedtest\"],\"customDomains\":[],\"proxyIPs\":[\"ProxyIP.NL.CMLiussss.net\",\"ProxyIP.DE.CMLiussss.net\",\"ProxyIP.US.CMLiussss.net\",\"nima.nscl.ir\"],\"enableNAT64\":true,\"nat64Prefixes\":[\"2a02:898:146:64::\",\"2602:fc59:b0:64::\",\"2602:fc59:11:64::\"],\"chainProxy\":\"\",\"enableTgProxy\":true,\"tgProxySecret\":\"\",\"tgProxyDomain\":\"\",\"enableFragment\":true,\"fragmentMode\":\"tlshello\",\"fragmentPackets\":\"tlshello\",\"fragmentLength\":\"100-200\",\"fragmentInterval\":\"1-3\",\"enableNoise\":false,\"upstreamDoH\":\"https://1.1.1.1/dns-query\",\"remoteDnsMode\":\"private-doh\",\"directDns\":\"8.8.8.8\",\"bypassIran\":true,\"bypassLAN\":true,\"bypassChina\":false,\"bypassRussia\":false,\"blockQuic\":true,\"blockAds\":true,\"blockAdult\":false,\"sanctionBypass\":true,\"customDirectDomains\":[],\"customProxyDomains\":[\"chatgpt.com\",\"openai.com\",\"claude.ai\",\"anthropic.com\",\"gemini.google.com\",\"docker.io\",\"github.com\",\"gitlab.com\"],\"customBlockDomains\":[],\"showSubInfoNodes\":true,\"subUpdateHours\":6,\"rootMode\":\"panel\",\"fallbackDomain\":\"\"}");
        if (z3) {
            jSONObject.put("tlsPorts", new JSONArray((Collection) X.d.F(443)));
            jSONObject.put("earlyData", 0);
            jSONObject.put("alpn", "http/1.1");
        }
        JSONArray jSONArrayPut = new JSONArray().put(new JSONObject().put("ts", jCurrentTimeMillis).put("event", "setup").put("detail", "راه\u200cاندازی اولیه پنل NIGHTLINE انجام شد"));
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String string2 = new JSONObject().put("version", 3).put("revision", 1).put("configRevision", 1).put("updatedAt", jCurrentTimeMillis).put("auth", jSONObjectPut3).put("cfApi", k.n("token", "", "accountId", "").put("accountName", "").put("scriptName", "").put("dailyLimit", 100000).put("canEditWorkers", false).put("updatedAt", 0)).put("settings", jSONObject).put("users", new JSONArray().put(jSONObjectPut5)).put("logs", jSONArrayPut).put("usageHistory", new JSONObject()).put("usageActors", new JSONObject()).put("writeStats", new JSONObject().put("day", simpleDateFormat.format(new Date(jCurrentTimeMillis))).put("count", 1).put("lastFlushAt", jCurrentTimeMillis)).toString();
        j.e(string2, "toString(...)");
        return new g(string2, lowerCase, strB2, strB);
    }

    public static String b(int i3, String str) {
        byte[] bArr = new byte[i3];
        f۴۴۳۴a.nextBytes(bArr);
        StringBuilder sb = new StringBuilder(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append(str.charAt((bArr[i4] & 255) % str.length()));
        }
        String string = sb.toString();
        j.e(string, "toString(...)");
        return string;
    }

    public static String c(byte[] bArr) {
        return m.i0(bArr, "", null, null, new C۰۳۱۷w(21), 30);
    }
}
