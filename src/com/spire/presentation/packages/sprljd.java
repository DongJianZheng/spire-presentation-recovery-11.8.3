package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcmd;
import com.spire.presentation.packages.spreid;
import com.spire.presentation.packages.sprfap;
import com.spire.presentation.packages.sprff;
import com.spire.presentation.packages.sprffd;
import com.spire.presentation.packages.sprjcz;
import com.spire.presentation.packages.sprjgd;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprnjd;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprpj;
import com.spire.presentation.packages.sprpjd;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprxfd;
import com.spire.presentation.packages.sprzra;
public class sprljd implements sprpj {
   private sprjgd spr_u00A9_ = new sprjgd(this);
   private byte[] spr_u2019_;
   private int spr_u00B6_;
   private boolean spr_u201C_;
   private byte[] spr_u2018_;
   private byte[] spr_u2020_;
   private int spr_u2026_;
   private sprt spr_u203C_;
   private sprff spr_u201D_;
   private sprjgd spr_u2031_ = new sprjgd(this);

   @Override
   public void spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(byte[] abyte, int i, int j) {
      this.spr_u00A9_.write(abyte, i, j);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws IllegalStateException, sprpjd {
      int j = this.spr_u232B__uFE3C_/* $VF was: spr⌫︼ */(this.spr_u2031_.spr_u2157__uFE3B_/* $VF was: spr⅗︻ */(), 0, this.spr_u2031_.size(), abyte, i);
      this.spr_u2504_/* $VF was: spr┄ */();
      return j;
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprjkd, IllegalStateException {
      this.spr_u2031_.write(i);
      return 0;
   }

   public byte[] spr_u2554__uFE3B_/* $VF was: spr╔︻ */(byte[] abyte, int i, int j) throws IllegalStateException, sprpjd {
      byte[] abyte1;
      sprljd sprljd;
      if (this.spr_u201C_) {
         byte[] abyte3 = new byte[j + this.spr_u2026_];
         boolean flag1 = true;
         abyte1 = abyte3;
         sprljd = this;
      } else {
         if (j < this.spr_u2026_) {
            throw new sprpjd(sprfap.spr_u2156__u201C_/* $VF was: spr⅖“ */("WUGU\u0013@\\[\u0013G[[A@"));
         }

         byte[] abyte2 = new byte[j - this.spr_u2026_];
         boolean flag = true;
         abyte1 = abyte2;
         sprljd = this;
      }

      sprljd.spr_u232B__uFE3C_/* $VF was: spr⌫︼ */(abyte, i, j, abyte1, 0);
      return abyte1;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u201D_.spr_u2589_/* $VF was: spr▉ */()).append(sprjcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("YL5B")).toString();
   }

   public int spr_u232B__uFE3C_/* $VF was: spr⌫︼ */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws IllegalStateException, sprpjd, sprjkd {
      if (this.spr_u203C_ == null) {
         throw new IllegalStateException(sprfap.spr_u2156__u201C_/* $VF was: spr⅖“ */("wpy\u0013WZD[QA\u0014FZZ@ZU_]IQW\u001a"));
      }

      int l = this.spr_u2019_.length;
      int i1;
      if ((i1 = 15 - l) < 4) {
         int j1 = 1 << 8 * i1;
         if (j >= j1) {
            throw new IllegalStateException(
               sprjcz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "L5BV\u007f\u0017l\u001dj\u0002/\u0002`\u0019/\u001an\u0004h\u0013/\u0010`\u0004/\u0015g\u0019f\u0015jV`\u0010/\u0007!"
               )
            );
         }
      }

      byte[] abyte8 = new byte[this.spr_u00B6_];
      boolean flag1 = true;
      byte[] abyte3 = abyte8;
      abyte8[0] = (byte)(i1 - 1 & 7);
      System.arraycopy(this.spr_u2019_, 0, abyte3, 1, this.spr_u2019_.length);
      sprcmd sprcmd = new sprcmd(this.spr_u201D_);
      sprcmd.spr_u2510_/* $VF was: spr┐ */(this.spr_u201C_, new sprnjd(this.spr_u203C_, abyte3));
      int l1 = i;
      int i2 = k;
      if (this.spr_u201C_) {
         int k2 = j + this.spr_u2026_;
         if (abyte1.length < k2 + k) {
            throw new spreid(sprfap.spr_u2156__u201C_/* $VF was: spr⅖“ */("|AGDF@\u0013VFRUQA\u0014G[\\\u0014@\\\\FG\u001a"));
         }

         this.spr_u252E__uFE3C_/* $VF was: spr┮︼ */(abyte, i, j, this.spr_u2020_);
         sprcmd.spr_u2543_/* $VF was: spr╃ */(this.spr_u2020_, 0, this.spr_u2020_, 0);

         for (int i3 = l1; i3 < i + j - this.spr_u00B6_; i3 = l1) {
            sprcmd.spr_u2543_/* $VF was: spr╃ */(abyte, l1, abyte1, i2);
            i2 += this.spr_u00B6_;
            l1 += this.spr_u00B6_;
         }

         byte[] abyte6 = new byte[this.spr_u00B6_];
         boolean flag = true;
         byte[] abyte5 = abyte6;
         System.arraycopy(abyte, l1, abyte5, 0, j + i - l1);
         sprcmd.spr_u2543_/* $VF was: spr╃ */(abyte5, 0, abyte5, 0);
         System.arraycopy(abyte5, 0, abyte1, i2, j + i - l1);
         System.arraycopy(this.spr_u2020_, 0, abyte1, k + j, this.spr_u2026_);
         return k2;
      } else {
         if (j < this.spr_u2026_) {
            throw new sprpjd(sprjcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012n\u0002nV{\u0019`V|\u001e`\u0004{"));
         }

         int k1 = j - this.spr_u2026_;
         if (abyte1.length < k1 + k) {
            throw new spreid(sprfap.spr_u2156__u201C_/* $VF was: spr⅖“ */("|AGDF@\u0013VFRUQA\u0014G[\\\u0014@\\\\FG\u001a"));
         }

         System.arraycopy(abyte, i + k1, this.spr_u2020_, 0, this.spr_u2026_);
         sprcmd.spr_u2543_/* $VF was: spr╃ */(this.spr_u2020_, 0, this.spr_u2020_, 0);
         int j2 = this.spr_u2026_;

         for (int j3 = j2; j3 != this.spr_u2020_.length; j3 = j2) {
            this.spr_u2020_[j2++] = 0;
         }

         for (int l2 = l1; l2 < i + k1 - this.spr_u00B6_; l2 = l1) {
            sprcmd.spr_u2543_/* $VF was: spr╃ */(abyte, l1, abyte1, i2);
            i2 += this.spr_u00B6_;
            l1 += this.spr_u00B6_;
         }

         abyte8 = new byte[this.spr_u00B6_];
         flag1 = true;
         byte[] abyte4 = abyte8;
         System.arraycopy(abyte, l1, abyte4, 0, k1 - (l1 - i));
         sprcmd.spr_u2543_/* $VF was: spr╃ */(abyte4, 0, abyte4, 0);
         System.arraycopy(abyte4, 0, abyte1, i2, k1 - (l1 - i));
         byte[] abyte7 = new byte[this.spr_u00B6_];
         boolean flag2 = true;
         byte[] abyte2 = abyte7;
         this.spr_u252E__uFE3C_/* $VF was: spr┮︼ */(abyte1, k, k1, abyte2);
         if (!sprzra.spr_u233C__u2021_/* $VF was: spr⌼‡ */(this.spr_u2020_, abyte2)) {
            throw new sprpjd(sprjcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0017lVl\u001ej\u0015dVf\u0018/5L;/\u0010n\u001fc\u0013k"));
         } else {
            return k1;
         }
      }
   }

   @Override
   public sprff spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u00A9_.reset();
      this.spr_u2031_.reset();
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      int j = i + this.spr_u2031_.size();
      if (this.spr_u201C_) {
         return j + this.spr_u2026_;
      } else {
         return j < this.spr_u2026_ ? 0 : j - this.spr_u2026_;
      }
   }

   public sprljd(sprff sprff) {
      this.spr_u201D_ = sprff;
      this.spr_u00B6_ = sprff.spr_u257C_/* $VF was: spr╼ */();
      byte[] abyte = new byte[this.spr_u00B6_];
      boolean flag = true;
      this.spr_u2020_ = abyte;
      if (this.spr_u00B6_ != 16) {
         throw new IllegalArgumentException(
            sprfap.spr_u2156__u201C_/* $VF was: spr⅖“ */("P]C\\VF\u0013FVEF]AQW\u0014D]G\\\u0013U\u0013V_[P_\u0013GZNV\u0014\\R\u0013\u0005\u0005\u001a")
         );
      }
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      this.spr_u201C_ = (boolean)i;
      sprt sprtxx;
      sprt sprtx;
      if (sprt instanceof sprxfd) {
         sprxfd sprxfd = (sprxfd)sprt;
         this.spr_u2019_ = sprxfd.spr_u2587__u2013_/* $VF was: spr▇– */();
         this.spr_u2018_ = sprxfd.spr_u232C__uFE3C_/* $VF was: spr⌬︼ */();
         this.spr_u2026_ = sprxfd.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() / 8;
         sprtx = sprtxx = sprxfd.spr_u2447_/* $VF was: spr⑇ */();
      } else {
         if (!(sprt instanceof sprnjd)) {
            throw new IllegalArgumentException(
               sprjcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fa\u0000n\u001af\u0012/\u0006n\u0004n\u001bj\u0002j\u0004|V\u007f\u0017|\u0005j\u0012/\u0002`VL5B")
            );
         }

         sprnjd sprnjd = (sprnjd)sprt;
         this.spr_u2019_ = sprnjd.spr_u252A_/* $VF was: spr┪ */();
         this.spr_u2018_ = null;
         this.spr_u2026_ = this.spr_u2020_.length / 2;
         sprtx = sprtxx = sprnjd.spr_u25D1_/* $VF was: spr◑ */();
      }

      if (sprtx != null) {
         this.spr_u203C_ = sprtxx;
      }

      if (this.spr_u2019_ != null && this.spr_u2019_.length >= 7 && this.spr_u2019_.length <= 13) {
         this.spr_u2504_/* $VF was: spr┄ */();
      } else {
         throw new IllegalArgumentException(
            sprfap.spr_u2156__u201C_/* $VF was: spr⅖“ */("][]WV\u0014^A@@\u0013\\RBV\u0014_Q]SG\\\u0013RA[^\u0014\u0004\u0014G[\u0013\u0005\u0000\u0014\\WGQGG")
         );
      }
   }

   @Override
   public void spr_u2555_/* $VF was: spr╕ */(byte i) {
      this.spr_u00A9_.write(i);
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      byte[] abyte1 = new byte[this.spr_u2026_];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u2020_, 0, abyte, 0, abyte.length);
      return abyte;
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      return 0;
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprjkd, IllegalStateException {
      if (abyte.length < i + j) {
         throw new sprjkd(sprjcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("?a\u0006z\u0002/\u0014z\u0010i\u0013}V{\u0019`V|\u001e`\u0004{"));
      }

      this.spr_u2031_.write(abyte, i, j);
      return 0;
   }

   private /* synthetic */ int spr_u252E__uFE3C_(byte[] arg0, int arg1, int arg2, byte[] arg3) {
        sprljd sprljd2 = this;
        sprffd sprffd2 = new sprffd(sprljd2.spr_u201D_, sprljd2.spr_u2026_ * 8);
        sprffd2.spr_u25A2__uFEFF__u2014_(this.spr_u203C_);
        byte[] byArray = new byte[16];
        if (this.spr_u2520__uFE3C_()) {
            byArray[0] = (byte)(byArray[0] | 0x40);
        }
        byte[] byArray2 = byArray;
        byArray2[0] = (byte)(byArray2[0] | ((sprffd2.spr_u2542__uFEFF__u2014_() - 2) / 2 & 7) << 3);
        byArray[0] = (byte)(byArray[0] | 15 - this.spr_u2019_.length - 1 & 7);
        System.arraycopy(this.spr_u2019_, 0, byArray, 1, this.spr_u2019_.length);
        int n = arg2;
        int n2 = 1;
        int n3 = n;
        while (n3 > 0) {
            byArray[byArray.length - n2] = (byte)(n & 0xFF);
            ++n2;
            n3 = n >>>= 8;
        }
        sprffd2.spr_u2449_(byArray, 0, byArray.length);
        if (this.spr_u2520__uFE3C_()) {
            int n4;
            sprljd sprljd3;
            int n5 = this.spr_u2587__uFE3C_();
            if (n5 < 65280) {
                sprljd3 = this;
                sprffd sprffd3 = sprffd2;
                sprffd3.spr_u244A_((byte)(n5 >> 8));
                sprffd3.spr_u244A_((byte)n5);
                n4 = 2;
            } else {
                sprffd sprffd4 = sprffd2;
                int n6 = n5;
                sprffd sprffd5 = sprffd2;
                sprffd sprffd6 = sprffd2;
                sprffd6.spr_u244A_((byte)-1);
                sprffd6.spr_u244A_((byte)-2);
                sprffd5.spr_u244A_((byte)(n5 >> 24));
                sprffd5.spr_u244A_((byte)(n5 >> 16));
                sprffd4.spr_u244A_((byte)(n6 >> 8));
                sprffd4.spr_u244A_((byte)n6);
                n4 = 6;
                sprljd3 = this;
            }
            if (sprljd3.spr_u2018_ != null) {
                sprffd2.spr_u2449_(this.spr_u2018_, 0, this.spr_u2018_.length);
            }
            if (this.spr_u00A9_.size() > 0) {
                sprffd2.spr_u2449_(this.spr_u00A9_.spr_u2157__uFE3B_(), 0, this.spr_u00A9_.size());
            }
            if ((n4 = (n4 + n5) % 16) != 0) {
                int n7;
                int n8 = n7 = n4;
                while (n8 != 16) {
                    sprffd2.spr_u244A_((byte)0);
                    n8 = ++n7;
                }
            }
        }
        sprffd2.spr_u2449_(arg0, arg1, arg2);
        return sprffd2.spr_u257E_(arg3, 0);
    }

   private /* synthetic */ boolean spr_u2520__uFE3C_() {
        return this.spr_u2587__uFE3C_() > 0;
    }

   private /* synthetic */ int spr_u2587__uFE3C_() {
        return this.spr_u00A9_.size() + (this.spr_u2018_ == null ? 0 : this.spr_u2018_.length);
    }
}
