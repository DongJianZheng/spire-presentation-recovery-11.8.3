/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprcen;
import com.spire.presentation.packages.sprcf;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdye;
import com.spire.presentation.packages.sprdzl;
import com.spire.presentation.packages.sprffm;
import com.spire.presentation.packages.sprgbf;
import com.spire.presentation.packages.sprgem;
import com.spire.presentation.packages.sprhgm;
import com.spire.presentation.packages.sprito;
import com.spire.presentation.packages.sprjcf;
import com.spire.presentation.packages.sprjfn;
import com.spire.presentation.packages.sprkim;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprmfm;
import com.spire.presentation.packages.sprndm;
import com.spire.presentation.packages.sprnvm;
import com.spire.presentation.packages.sprpen;
import com.spire.presentation.packages.sprqqe;
import com.spire.presentation.packages.sprrdm;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprtfm;
import com.spire.presentation.packages.sprtpl;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprycn;
import com.spire.presentation.packages.sprypl;
import com.spire.presentation.packages.sprzdq;
import com.spire.presentation.packages.sprznl;
import java.io.IOException;
import java.io.OutputStream;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class sprzxl {
    private static Set spr_u201D_ = Collections.unmodifiableSet(new HashSet());
    private static List spr_u2031_ = Collections.unmodifiableList(new ArrayList());

    private static /* synthetic */ sprffm spr_u3180__u2476_(sprtfm arg0, sprddm arg1, byte[] arg2) {
        sprrvm sprrvm2;
        sprrvm sprrvm3 = sprrvm2 = new sprrvm();
        sprrvm3.spr_u2153__u2502_((sprco)arg0);
        sprrvm3.spr_u2153__u2502_((sprco)arg1);
        sprrvm sprrvm4 = sprrvm2;
        sprrvm3.spr_u2153__u2502_((sprco)new sprdye(arg2));
        return sprffm.spr_u2531__u201C_((Object)new sprcen(sprrvm2));
    }

    public static Set spr_u250A__u2476_(sprhgm arg0) {
        if (arg0 == null) {
            return spr_u201D_;
        }
        return Collections.unmodifiableSet(new HashSet<sprlem>(Arrays.asList(arg0.spr_u2515__u2021_())));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void spr_u2589__u222D_(sprgem arg0, sprlem arg1, boolean arg2, sprco arg3) throws sprznl {
        try {
            arg0.spr_u21C6__u222C_(arg1, arg2, arg3);
            return;
        }
        catch (IOException iOException) {
            throw new sprznl(new StringBuilder().insert(0, sprzdq.spr_u2156__u201C_((String)"xCuLtV;GuAtF~\u0002~ZoGuQrMu\u0018;")).append(iOException.getMessage()).toString(), (Throwable)iOException);
        }
    }

    public static boolean spr_u222D__u233C_(sprddm arg0, sprddm arg1) {
        if (!arg0.spr_u250F_().spr_u2327__u222E_((sprxgf)arg1.spr_u250F_())) {
            return false;
        }
        if (sprjcf.spr_u2042__u222D_((String)sprito.spr_u2156__u201C_((String)"a4ouq+k)gur(o4f>nuq>a.p2v\",#7k;uc7n4u\u0004c9q>l/]>s.k-]\u0015W\u0017N"))) {
            if (arg0.spr_u25D1_() == null) {
                return arg1.spr_u25D1_() == null || arg1.spr_u25D1_().equals(sprpen.spr_u2031_);
            }
            if (arg1.spr_u25D1_() == null) {
                return arg0.spr_u25D1_() == null || arg0.spr_u25D1_().equals(sprpen.spr_u2031_);
            }
        }
        if (arg0.spr_u25D1_() != null) {
            return arg0.spr_u25D1_().equals(arg1.spr_u25D1_());
        }
        if (arg1.spr_u25D1_() != null) {
            return arg1.spr_u25D1_().equals(arg0.spr_u25D1_());
        }
        return true;
    }

    private static /* synthetic */ byte[] spr_u2447__u2500_(sprcf arg0, sprqqe arg1) throws IOException {
        OutputStream outputStream;
        sprcf sprcf2 = arg0;
        OutputStream outputStream2 = outputStream = sprcf2.spr_u233C_();
        arg1.spr_u2512__u222D_(outputStream2, "DER");
        outputStream2.close();
        return sprcf2.spr_u2046_();
    }

    public static sprdye spr_u2580__u2019_(boolean[] arg0) {
        int n;
        byte[] byArray = new byte[(arg0.length + 7) / 8];
        int n2 = n = 0;
        while (n2 != arg0.length) {
            int n3 = n / 8;
            byArray[n3] = (byte)(byArray[n3] | (arg0[n] ? 1 << 7 - n % 8 : 0));
            n2 = ++n;
        }
        n = arg0.length % 8;
        if (n == 0) {
            return new sprdye(byArray);
        }
        return new sprdye(byArray, 8 - n);
    }

    public static Set spr_u258E__u2476_(sprhgm arg0) {
        if (arg0 == null) {
            return spr_u201D_;
        }
        return Collections.unmodifiableSet(new HashSet<sprlem>(Arrays.asList(arg0.spr_uFEFF__u2014__u2021_())));
    }

    public static List spr_u258B__u222E_(sprhgm arg0) {
        if (arg0 == null) {
            return spr_u2031_;
        }
        return Collections.unmodifiableList(Arrays.asList(arg0.spr_u322E__u20DE__u201D_()));
    }

    public static sprxgf spr_u2102__u2476_(byte[] arg0) throws IOException {
        sprxgf sprxgf2 = sprxgf.spr_u25D1__u2019_((byte[])arg0);
        if (sprxgf2 == null) {
            throw new IOException(sprzdq.spr_u2156__u201C_((String)"Lt\u0002xMuV~Lo\u0002}MnL\u007f"));
        }
        return sprxgf2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Date spr_u2580__u2476_(sprjfn arg0) {
        try {
            return arg0.spr_u2557__u2031_();
        }
        catch (ParseException parseException) {
            throw new IllegalStateException(new StringBuilder().insert(0, sprito.spr_u2156__u201C_((String)".l:`7g{v4\")g8m-g)\"?c/ga\"")).append(parseException.getMessage()).toString());
        }
    }

    private static /* synthetic */ sprndm spr_u257C__u2476_(sprdzl arg0, sprddm arg1, byte[] arg2) {
        sprrvm sprrvm2;
        sprrvm sprrvm3 = sprrvm2 = new sprrvm();
        sprrvm3.spr_u2153__u2502_((sprco)arg0);
        sprrvm3.spr_u2153__u2502_((sprco)arg1);
        sprrvm sprrvm4 = sprrvm2;
        sprrvm3.spr_u2153__u2502_((sprco)new sprdye(arg2));
        return sprndm.spr_u2531__u201C_((Object)new sprcen(sprrvm2));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static sprypl spr_u00B6__u2500_(sprcf arg0, sprmfm arg1) {
        try {
            sprmfm sprmfm2 = arg1;
            return new sprypl(sprzxl.spr_u2122__u2476_(sprmfm2, arg0.spr_u250C_(), sprzxl.spr_u2447__u2500_(arg0, (sprqqe)sprmfm2)));
        }
        catch (IOException iOException) {
            throw new IllegalStateException(sprzdq.spr_u2156__u201C_((String)"AzLuMo\u0002kPtFnA~\u0002zVoPr@nV~\u0002xGiVrDrAzV~\u0002hK|LzVnP~"));
        }
    }

    public static boolean[] spr_u2013__u2500_(sprgbf arg0) {
        if (arg0 != null) {
            int n;
            byte[] byArray = arg0.spr_u00A7__u00AC_();
            boolean[] blArray = new boolean[byArray.length * 8 - arg0.spr_u258C__uFEFF__u2014_()];
            int n2 = n = 0;
            while (n2 != blArray.length) {
                int n3 = n;
                blArray[n3] = (byArray[n / 8] & 128 >>> n3 % 8) != 0;
                n2 = ++n;
            }
            return blArray;
        }
        return null;
    }

    public static sprgem spr_u250D__u2500_(sprgem arg0, sprlem arg1) {
        boolean bl = false;
        sprhgm sprhgm2 = arg0.spr_u2023_();
        arg0 = new sprgem();
        Enumeration enumeration = sprhgm2.spr_u201C__u21C7_();
        while (enumeration.hasMoreElements()) {
            sprlem sprlem2 = (sprlem)enumeration.nextElement();
            if (sprlem2.spr_u2327__u222E_((sprxgf)arg1)) {
                bl = true;
                continue;
            }
            arg0.spr_u244A__u2500_(sprhgm2.spr_u2550__u222D_(sprlem2));
        }
        if (!bl) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprito.spr_u2156__u201C_((String)")g6m-g{/{g#v>l(k4l{*\u0014K\u001f\"f\"")).append(arg1).append(sprzdq.spr_u2156__u201C_((String)"2\u0002uMo\u0002}MnL\u007f")).toString());
        }
        return arg0;
    }

    public static sprgem spr_u2444__u2500_(sprgem arg0, sprrdm arg1) {
        boolean bl = false;
        sprhgm sprhgm2 = arg0.spr_u2023_();
        arg0 = new sprgem();
        Enumeration enumeration = sprhgm2.spr_u201C__u21C7_();
        while (enumeration.hasMoreElements()) {
            sprlem sprlem2 = (sprlem)enumeration.nextElement();
            if (sprlem2.spr_u2327__u222E_((sprxgf)arg1.spr_u2042__u21AE_())) {
                bl = true;
                arg0.spr_u244A__u2500_(arg1);
                continue;
            }
            arg0.spr_u244A__u2500_(sprhgm2.spr_u2550__u222D_(sprlem2));
        }
        if (!bl) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprito.spr_u2156__u201C_((String)")g+n:a>\"v\"4p2e2l:n{g#v>l(k4l{*\u0014K\u001f\"f\"")).append(arg1.spr_u2042__u21AE_()).append(sprzdq.spr_u2156__u201C_((String)"2\u0002uMo\u0002}MnL\u007f")).toString());
        }
        return arg0;
    }

    private static /* synthetic */ sprkim spr_u2122__u2476_(sprmfm arg0, sprddm arg1, byte[] arg2) {
        sprrvm sprrvm2;
        sprrvm sprrvm3 = sprrvm2 = new sprrvm();
        sprrvm3.spr_u2153__u2502_((sprco)arg0);
        sprrvm3.spr_u2153__u2502_((sprco)arg1);
        sprrvm sprrvm4 = sprrvm2;
        sprrvm3.spr_u2153__u2502_((sprco)new sprdye(arg2));
        return sprkim.spr_u2531__u201C_((Object)new sprcen(sprrvm2));
    }

    public static sprnvm spr_u2529__u2476_(int arg0, sprhgm arg1) {
        int n;
        sprszm sprszm2 = sprszm.spr_u2531__u201C_((Object)arg1.spr_u201C_());
        sprrvm sprrvm2 = new sprrvm();
        int n2 = n = 0;
        while (n2 != sprszm2.spr_u2339_()) {
            sprszm sprszm3 = sprszm.spr_u2531__u201C_((Object)sprszm2.spr_u2026__u222B_(n));
            if (!sprrdm.spr_u00B6_.spr_u2594__u222E_(sprszm3.spr_u2026__u222B_(0))) {
                sprrvm2.spr_u2153__u2502_((sprco)sprszm3);
            }
            n2 = ++n;
        }
        return new sprycn(true, arg0, (sprco)new sprcen(sprrvm2));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static sprtpl spr_u2551__u2476_(sprcf arg0, sprdzl arg1) {
        try {
            sprdzl sprdzl2 = arg1;
            return new sprtpl(sprzxl.spr_u257C__u2476_(sprdzl2, arg0.spr_u250C_(), sprzxl.spr_u2447__u2500_(arg0, (sprqqe)sprdzl2)));
        }
        catch (IOException iOException) {
            throw new IllegalStateException(sprito.spr_u2156__u201C_((String)"8c5l4v{r)m?w8g{a>p/k=k8c/g{q2e5c/w)g"));
        }
    }
}

