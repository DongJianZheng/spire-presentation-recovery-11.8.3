/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprasy;
import com.spire.presentation.packages.spreid;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprnjd;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprqas;
import com.spire.presentation.packages.sprqk;
import com.spire.presentation.packages.sprt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class sprpnd
implements sprqk {
    private int[] spr_u00B6_;
    private boolean spr_u201C_;
    private byte[] spr_u2018_;
    private int spr_u2020_;
    private int[] spr_u2026_;
    private int spr_u203C_;
    private byte[] spr_u201D_;
    private byte[] spr_u2031_;

    private static /* synthetic */ int spr_u201D__u21A1_(int arg0) {
        return arg0 & 0x1FF;
    }

    private /* synthetic */ int spr_u250C__u21A1_(int arg0) {
        return this.spr_u00B6_[arg0 & 0xFF] + this.spr_u00B6_[(arg0 >> 16 & 0xFF) + 256];
    }

    private static /* synthetic */ int spr_u2550__u201D_(int arg0, int arg1) {
        return arg0 >>> arg1 | arg0 << -arg1;
    }

    public byte spr_u2536_(byte arg0) {
        return (byte)(arg0 ^ this.spr_u2020__u21A1_());
    }

    public sprpnd() {
        sprpnd sprpnd2 = this;
        sprpnd sprpnd3 = this;
        this.spr_u2026_ = new int[512];
        sprpnd3.spr_u00B6_ = new int[512];
        sprpnd3.spr_u2020_ = 0;
        sprpnd2.spr_u201D_ = new byte[4];
        sprpnd2.spr_u203C_ = 0;
    }

    private static /* synthetic */ int spr_u2507__u21A1_(int arg0) {
        return sprpnd.spr_u2550__u201D_(arg0, 7) ^ sprpnd.spr_u2550__u201D_(arg0, 18) ^ arg0 >>> 3;
    }

    private /* synthetic */ int spr_u2326__u06E9_(int arg0, int arg1, int arg2) {
        return (sprpnd.spr_u2550__u201D_(arg0, 10) ^ sprpnd.spr_u2550__u201D_(arg2, 23)) + sprpnd.spr_u2550__u201D_(arg1, 8);
    }

    private static /* synthetic */ int spr_u00AE__u2021_(int arg0, int arg1) {
        return arg0 << arg1 | arg0 >>> -arg1;
    }

    private /* synthetic */ byte spr_u2020__u21A1_() {
        int n;
        if (this.spr_u203C_ == 0) {
            sprpnd sprpnd2 = this;
            n = sprpnd2.spr_u2589__u06E9_();
            sprpnd2.spr_u201D_[0] = (byte)(n & 0xFF);
            sprpnd2.spr_u201D_[1] = (byte)((n >>= 8) & 0xFF);
            sprpnd2.spr_u201D_[2] = (byte)((n >>= 8) & 0xFF);
            sprpnd2.spr_u201D_[3] = (byte)((n >>= 8) & 0xFF);
        }
        sprpnd sprpnd3 = this;
        n = this.spr_u201D_[sprpnd3.spr_u203C_];
        this.spr_u203C_ = sprpnd3.spr_u203C_ + 1 & 3;
        return (byte)n;
    }

    public int spr_u257E__uFEFF__u2014_(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4) throws sprjkd {
        int n;
        if (!this.spr_u201C_) {
            throw new IllegalStateException(new StringBuilder().insert(0, this.spr_u2589_()).append(sprqas.spr_u2156__u201C_((String)"b\u0012-\bb\u0015,\u00156\u0015#\u0010+\u000f'\u0018")).toString());
        }
        if (arg1 + arg2 > arg0.length) {
            throw new sprjkd(sprasy.spr_u2156__u201C_((String)"<F%]!\b7]3N0Zu\\:Gu[=G'\\"));
        }
        if (arg4 + arg2 > arg3.length) {
            throw new spreid(sprqas.spr_u2156__u201C_((String)"\u00137\b2\t6\\ \t$\u001a'\u000eb\b-\u0013b\u000f*\u00130\b"));
        }
        int n2 = n = 0;
        while (n2 < arg2) {
            int n3 = arg4 + n;
            byte by = (byte)(arg0[arg1 + n] ^ this.spr_u2020__u21A1_());
            arg3[n3] = by;
            n2 = ++n;
        }
        return arg2;
    }

    private static /* synthetic */ int spr_u201D__u06E9_(int arg0) {
        return sprpnd.spr_u2550__u201D_(arg0, 17) ^ sprpnd.spr_u2550__u201D_(arg0, 19) ^ arg0 >>> 10;
    }

    private /* synthetic */ int spr_u25A8__u06E9_(int arg0) {
        return this.spr_u2026_[arg0 & 0xFF] + this.spr_u2026_[(arg0 >> 16 & 0xFF) + 256];
    }

    private static /* synthetic */ int spr_u2501__u21A1_(int arg0) {
        return arg0 & 0x3FF;
    }

    private /* synthetic */ int spr_u2589__u06E9_() {
        int n;
        sprpnd sprpnd2;
        sprpnd sprpnd3 = this;
        int n2 = sprpnd.spr_u201D__u21A1_(sprpnd3.spr_u2020_);
        if (sprpnd3.spr_u2020_ < 512) {
            sprpnd sprpnd4 = this;
            sprpnd2 = sprpnd4;
            int n3 = n2;
            sprpnd sprpnd5 = this;
            sprpnd4.spr_u2026_[n3] = sprpnd4.spr_u2026_[n3] + sprpnd5.spr_u2326__u06E9_(this.spr_u2026_[sprpnd.spr_u201D__u21A1_(n2 - 3)], this.spr_u2026_[sprpnd.spr_u201D__u21A1_(n2 - 10)], sprpnd5.spr_u2026_[sprpnd.spr_u201D__u21A1_(n2 - 511)]);
            n = sprpnd4.spr_u250C__u21A1_(sprpnd4.spr_u2026_[sprpnd.spr_u201D__u21A1_(n2 - 12)]) ^ this.spr_u2026_[n2];
        } else {
            sprpnd sprpnd6 = this;
            sprpnd2 = sprpnd6;
            int n4 = n2;
            sprpnd sprpnd7 = this;
            sprpnd6.spr_u00B6_[n4] = sprpnd6.spr_u00B6_[n4] + sprpnd7.spr_u2328__u21A1_(this.spr_u00B6_[sprpnd.spr_u201D__u21A1_(n2 - 3)], this.spr_u00B6_[sprpnd.spr_u201D__u21A1_(n2 - 10)], sprpnd7.spr_u00B6_[sprpnd.spr_u201D__u21A1_(n2 - 511)]);
            n = sprpnd6.spr_u25A8__u06E9_(sprpnd6.spr_u00B6_[sprpnd.spr_u201D__u21A1_(n2 - 12)]) ^ this.spr_u00B6_[n2];
        }
        sprpnd2.spr_u2020_ = sprpnd.spr_u2501__u21A1_(this.spr_u2020_ + 1);
        return n;
    }

    public String spr_u2589_() {
        return sprasy.spr_u2156__u201C_((String)"\u001dkx\u0019g\u0010");
    }

    private /* synthetic */ int spr_u2328__u21A1_(int arg0, int arg1, int arg2) {
        return (sprpnd.spr_u00AE__u2021_(arg0, 10) ^ sprpnd.spr_u00AE__u2021_(arg2, 23)) + sprpnd.spr_u00AE__u2021_(arg1, 8);
    }

    private /* synthetic */ void spr_u2523__u2013_() {
        int n;
        if (this.spr_u2031_.length != 16) {
            throw new IllegalArgumentException(sprqas.spr_u2156__u201C_((String)"(*\u0019b\u0017'\u0005b\u00117\u000f6\\ \u0019bMpDb\u001e+\b1\\.\u0013,\u001b"));
        }
        this.spr_u203C_ = 0;
        this.spr_u2020_ = 0;
        int[] nArray = new int[1280];
        int n2 = n = 0;
        while (n2 < 16) {
            int n3 = n >> 2;
            int n4 = nArray[n3] | (this.spr_u2031_[n] & 0xFF) << 8 * (n & 3);
            nArray[n3] = n4;
            n2 = ++n;
        }
        System.arraycopy(nArray, 0, nArray, 4, 4);
        int n5 = n = 0;
        while (n5 < this.spr_u2018_.length && n < 16) {
            int n6 = (n >> 2) + 8;
            int n7 = nArray[n6] | (this.spr_u2018_[n] & 0xFF) << 8 * (n & 3);
            nArray[n6] = n7;
            n5 = ++n;
        }
        System.arraycopy(nArray, 8, nArray, 12, 4);
        int n8 = n = 16;
        while (n8 < 1280) {
            int n9 = n;
            int n10 = sprpnd.spr_u201D__u06E9_(nArray[n9 - 2]) + nArray[n - 7] + sprpnd.spr_u2507__u21A1_(nArray[n - 15]) + nArray[n - 16] + n;
            nArray[n9] = n10;
            n8 = ++n;
        }
        System.arraycopy(nArray, 256, this.spr_u2026_, 0, 512);
        System.arraycopy(nArray, 768, this.spr_u00B6_, 0, 512);
        int n11 = n = 0;
        while (n11 < 512) {
            this.spr_u2026_[n++] = this.spr_u2589__u06E9_();
            n11 = n;
        }
        int n12 = n = 0;
        while (n12 < 512) {
            this.spr_u00B6_[n++] = this.spr_u2589__u06E9_();
            n12 = n;
        }
        this.spr_u2020_ = 0;
    }

    public void spr_u2510_(boolean arg0, sprt arg1) throws IllegalArgumentException {
        sprt sprt2;
        sprt sprt3 = arg1;
        if (sprt3 instanceof sprnjd) {
            this.spr_u2018_ = ((sprnjd)arg1).spr_u252A_();
            sprt2 = sprt3 = ((sprnjd)arg1).spr_u25D1_();
        } else {
            this.spr_u2018_ = new byte[0];
            sprt2 = sprt3;
        }
        if (!(sprt2 instanceof sprnld)) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprasy.spr_u2156__u201C_((String)"a;^4D<LuX4Z4E0\\0ZuX4[&M1\b!Gu`\u0016\u0019g\u0010uA;A!\bx\b")).append(arg1.getClass().getName()).toString());
        }
        this.spr_u2031_ = ((sprnld)sprt3).spr_u2447_();
        this.spr_u2523__u2013_();
        this.spr_u201C_ = true;
    }

    public void spr_u2504_() {
        this.spr_u2523__u2013_();
    }
}

