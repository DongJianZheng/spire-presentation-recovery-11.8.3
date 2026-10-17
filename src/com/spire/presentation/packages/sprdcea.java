/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprccea;
import com.spire.presentation.packages.sprdhea;
import com.spire.presentation.packages.sprggp;
import com.spire.presentation.packages.sprhka;
import com.spire.presentation.packages.sprjcea;
import com.spire.presentation.packages.sprjnea;
import com.spire.presentation.packages.sprklea;
import com.spire.presentation.packages.sprnmea;
import com.spire.presentation.packages.sproeea;
import com.spire.presentation.packages.sprqeea;
import com.spire.presentation.packages.sprygaa;
import java.awt.color.ICC_ColorSpace;
import java.awt.color.ICC_Profile;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprdcea {
    public static final int spr_u203C_ = 1633907568;
    private static final sprhka spr_u201D_ = sprklea.spr_u2500_();
    public static final int spr_u2031_ = 128;

    public static byte[] spr_u2502__u2120_(ICC_Profile arg0) {
        return sprdcea.spr_u2554__uFEFF__u2014__uFEFF__u2014_(arg0.getData());
    }

    public static ICC_Profile spr_u2551__uFEFF__u2014__uFEFF__u2014_(byte[] arg0) {
        int n = sprdcea.spr_u2042__uFEFF__u2014__uFEFF__u2014_(arg0);
        byte[] byArray = sprdcea.spr_u2554__uFEFF__u2014__uFEFF__u2014_(arg0);
        ICC_Profile iCC_Profile = sprdcea.spr_u251C__uFEFF__u2014__uFEFF__u2014_(byArray);
        if (iCC_Profile != null) {
            return iCC_Profile;
        }
        ICC_ColorSpace iCC_ColorSpace = sprjnea.spr_u2594__u2120_((byte[])byArray);
        if (iCC_ColorSpace != null) {
            return iCC_ColorSpace.getProfile();
        }
        return sprjnea.spr_u2518__u2120_((ICC_Profile)ICC_Profile.getInstance(sprdcea.spr_u25CF__u2120_(arg0, n))).getProfile();
    }

    public static boolean spr_u246B__uFEFF__u2014__uFEFF__u2014_(ICC_Profile arg0) {
        ICC_Profile iCC_Profile = arg0;
        sprdhea.spr_u2042__u2121_((Object)iCC_Profile, (String)sprygaa.spr_u2156__u201C_((String)"FBYV_\\S"));
        return iCC_Profile.getColorSpaceType() == 5 && Arrays.equals(sprdcea.spr_u2502__u2120_(arg0), sprnmea.spr_u2031_);
    }

    private /* synthetic */ sprdcea() {
    }

    private static /* synthetic */ ICC_Profile spr_u251C__uFEFF__u2014__uFEFF__u2014_(byte[] arg0) {
        int n = sprdcea.spr_u2554__u2120_(arg0);
        if (n == 5 && Arrays.equals(arg0, sprnmea.spr_u2031_)) {
            return ICC_Profile.getInstance(1000);
        }
        if (n == 6 && Arrays.equals(arg0, sproeea.spr_u2031_)) {
            return ICC_Profile.getInstance(1003);
        }
        if (n == 13 && Arrays.equals(arg0, sprccea.spr_u2031_)) {
            return ICC_Profile.getInstance(1002);
        }
        if (n == 5 && Arrays.equals(arg0, sprqeea.spr_u2031_)) {
            return ICC_Profile.getInstance(1004);
        }
        if (n == 0 && Arrays.equals(arg0, sprjcea.spr_u2031_)) {
            return ICC_Profile.getInstance(1001);
        }
        return null;
    }

    public static boolean spr_u257A__u2018_() {
        return spr_u201D_.spr_u257A__u2018_();
    }

    public static boolean spr_u253D__uFEFF__u2014__uFEFF__u2014_(ICC_Profile arg0) {
        ICC_Profile iCC_Profile = arg0;
        sprdhea.spr_u2042__u2121_((Object)iCC_Profile, (String)sprggp.spr_u2156__u201C_((String)"\u0010\b\u000f\u001c\t\u0016\u0005"));
        return iCC_Profile.getColorSpaceType() == 6 && Arrays.equals(sprdcea.spr_u2502__u2120_(arg0), sproeea.spr_u2031_);
    }

    public static ICC_Profile spr_u232C__uFEFF__u2014__uFEFF__u2014_(byte[] arg0) {
        return ICC_Profile.getInstance(sprdcea.spr_u25CF__u2120_(arg0, sprdcea.spr_u2536__u2120_(arg0)));
    }

    private static /* synthetic */ int spr_u2042__uFEFF__u2014__uFEFF__u2014_(byte[] arg0) {
        int n = sprdcea.spr_u2536__u2120_(arg0);
        if (n < 0 || n > arg0.length) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprygaa.spr_u2156__u201C_((String)"bBC^UQBUR\u0010\u007fsu\u0010FBYV_\\S\u0010RQBQ\u001a\u0010ZUXWBX\u0016\f\u0016")).append(n).append(": ").append(arg0.length).toString());
        }
        return n;
    }

    public static byte[] spr_u2554__uFEFF__u2014__uFEFF__u2014_(byte[] arg0) {
        byte[] byArray = Arrays.copyOf(arg0, 128);
        Arrays.fill(byArray, 4, 8, (byte)0);
        Arrays.fill(byArray, 40, 44, (byte)0);
        Arrays.fill(byArray, 64, 68, (byte)0);
        Arrays.fill(byArray, 80, 84, (byte)0);
        Arrays.fill(byArray, 84, 100, (byte)0);
        byte[] byArray2 = sprdcea.spr_u2595__u2120_(byArray, arg0);
        System.arraycopy(byArray2, 0, byArray, 84, byArray2.length);
        return byArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static /* synthetic */ int spr_u2554__u2120_(byte[] arg0) {
        int n = sprdcea.spr_u2504__uFEFF__u2014__uFEFF__u2014_(arg0, 16);
        switch (n) {
            case 1482250784: {
                return 0;
            }
            case 1281450528: {
                return 1;
            }
            case 1282766368: {
                return 2;
            }
            case 1497588338: {
                return 3;
            }
            case 1501067552: {
                return 4;
            }
            case 1380401696: {
                return 5;
            }
            case 1196573017: {
                return 6;
            }
            case 1213421088: {
                return 7;
            }
            case 1212961568: {
                return 8;
            }
            case 1129142603: {
                return 9;
            }
            case 1129142560: {
                return 11;
            }
            case 843271250: {
                return 12;
            }
            case 860048466: {
                return 13;
            }
            case 876825682: {
                return 14;
            }
            case 893602898: {
                return 15;
            }
            case 910380114: {
                return 16;
            }
            case 927157330: {
                return 17;
            }
            case 943934546: {
                return 18;
            }
            case 960711762: {
                return 19;
            }
            case 1094929490: {
                return 20;
            }
            case 1111706706: {
                return 21;
            }
            case 1128483922: {
                return 22;
            }
            case 1145261138: {
                return 23;
            }
            case 1162038354: {
                return 24;
            }
            case 1178815570: {
                return 25;
            }
        }
        throw new IllegalArgumentException(new StringBuilder().insert(0, sprggp.spr_u2156__u201C_((String)")\u0014\u0016\u001b\f\u0013\u0004Z)9#Z\u0003\u0015\f\u0015\u0012Z\u0013\n\u0001\u0019\u0005Z\u0013\u0013\u0007\u0014\u0001\u000e\u0015\b\u0005@@")).append(n).toString());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ICC_Profile spr_u25A7__u2120_(String arg0) {
        if (arg0 == null) return null;
        try {
            return ICC_Profile.getInstance(arg0);
        }
        catch (SecurityException securityException) {
            return null;
        }
        catch (IOException iOException) {
            // empty catch block
        }
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ICC_Profile spr_u2440__uFEFF__u2014__uFEFF__u2014_(String arg0) throws IOException {
        InputStream inputStream = sprjnea.class.getResourceAsStream(arg0);
        if (inputStream == null) return null;
        try {
            ICC_Profile iCC_Profile = ICC_Profile.getInstance(inputStream);
            return iCC_Profile;
        }
        catch (IOException iOException) {
            return null;
        }
        finally {
            inputStream.close();
        }
    }

    public static void spr_u3180__u2018_(ICC_Profile arg0) {
        spr_u201D_.spr_u3180__u2018_(arg0);
    }

    private static /* synthetic */ byte[] spr_u25CF__u2120_(byte[] arg0, int arg1) {
        if (arg0.length == arg1) {
            return arg0;
        }
        return Arrays.copyOf(arg0, arg1);
    }

    private static /* synthetic */ int spr_u2536__u2120_(byte[] arg0) {
        sprdhea.spr_u2042__u2121_((Object)arg0, (String)sprygaa.spr_u2156__u201C_((String)"_^FEB"));
        if (arg0.length < 128) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprggp.spr_u2156__u201C_((String)".\u0012\u000f\u000e\u0019\u0001\u000e\u0005\u001e@3#9@\n\u0012\u0015\u0006\u0013\f\u001f@\u001e\u0001\u000e\u0001V@\u0016\u0005\u0014\u0007\u000e\bZ\\ZQHX@@")).append(arg0.length).toString());
        }
        int n = sprdcea.spr_u2504__uFEFF__u2014__uFEFF__u2014_(arg0, 0);
        if (sprdcea.spr_u2504__uFEFF__u2014__uFEFF__u2014_(arg0, 36) != 1633907568) {
            throw new IllegalArgumentException(sprygaa.spr_u2156__u201C_((String)"~YD\u0016QX\u0010\u007fsu\u0010FBYV_\\S\u001c\u0016]_CEYXW\u0016V_\\S\u0010EYQ^WDCBS"));
        }
        return n;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ byte[] spr_u2595__u2120_(byte[] arg0, byte[] arg1) {
        try {
            MessageDigest messageDigest;
            MessageDigest messageDigest2 = messageDigest = MessageDigest.getInstance("MD5");
            messageDigest2.update(arg0, 0, 128);
            messageDigest2.update(arg1, 128, arg1.length - 128);
            return messageDigest.digest();
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            throw new IllegalStateException(sprggp.spr_u2156__u201C_((String)"-\u0013\u0013\t\t\u0014\u0007Z->UZ-\u001f\u0013\t\u0001\u001d\u0005>\t\u001d\u0005\t\u0014"));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ICC_Profile spr_u2510__uFEFF__u2014__uFEFF__u2014_(InputStream arg0) throws IOException {
        sprdhea.spr_u2042__u2121_((Object)arg0, (String)sprygaa.spr_u2156__u201C_((String)"_^FEB"));
        DataInputStream dataInputStream = new DataInputStream(arg0);
        byte[] byArray = new byte[128];
        try {
            dataInputStream.readFully(byArray);
            int n = sprdcea.spr_u2536__u2120_(byArray);
            byte[] byArray2 = Arrays.copyOf(byArray, n);
            dataInputStream.readFully(byArray2, byArray.length, n - byArray.length);
            return sprdcea.spr_u2551__uFEFF__u2014__uFEFF__u2014_(byArray2);
        }
        catch (EOFException eOFException) {
            throw new IllegalArgumentException(sprggp.spr_u2156__u201C_((String)".\u0012\u000f\u000e\u0019\u0001\u000e\u0005\u001e@3#9@*\u0012\u0015\u0006\u0013\f\u001f@\u001e\u0001\u000e\u0001"), eOFException);
        }
    }

    private static /* synthetic */ int spr_u2504__uFEFF__u2014__uFEFF__u2014_(byte[] arg0, int arg1) {
        return (arg0[arg1] & 0xFF) << 24 | (arg0[arg1 + 1] & 0xFF) << 16 | (arg0[arg1 + 2] & 0xFF) << 8 | arg0[arg1 + 3] & 0xFF;
    }
}

