package com.spire.presentation.packages;


import com.spire.presentation.packages.sprel;
import com.spire.presentation.packages.sprfiz;
import com.spire.presentation.packages.sprihd;
import com.spire.presentation.packages.sprim;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprnuc;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.spruc;
import java.math.BigInteger;

public class sprsjd implements sprim {
   private byte[] spr_u00AE_;
   private byte[] spr_u00A9_;
   private boolean spr_u2019_;
   private static final BigInteger spr_u00B6_ = BigInteger.valueOf(2147483647L);
   private final int spr_u201C_;
   private byte[] spr_u2018_;
   private int spr_u2020_;
   private byte[] spr_u2026_;
   private int spr_u203C_;
   private final spruc spr_u201D_;
   private static final BigInteger spr_u2031_ = BigInteger.valueOf(2L);

   @Override
   public spruc spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u222D__uFEFF__u2014_/* $VF was: spr∭﻿— */(sprel sprel) {
      if (!(sprel instanceof sprihd)) {
         throw new IllegalArgumentException(
            sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "9\u0017\u0001\u000b\tE\u001a\u001c\u001e\u0000N\n\bE\u000f\u0017\t\u0010\u0003\u0000\u0000\u0011\u001dE\t\f\u0018\u0000\u0000"
            )
         );
      }

      sprihd sprihd = (sprihd)sprel;
      this.spr_u201D_.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(new sprnld(sprihd.spr_u2535__uFE3B_/* $VF was: spr┵︻ */()));
      this.spr_u2026_ = sprihd.spr_u253D__uFE34_/* $VF was: spr┽︴ */();
      int i;
      byte[] abyte = new byte[(i = sprihd.spr_u2557__uFE3C_/* $VF was: spr╗︼ */()) / 8];
      boolean flag = true;
      this.spr_u00AE_ = abyte;
      sprsjd sprsjd;
      if (sprihd.spr_u250B__uFE34_/* $VF was: spr┋︴ */()) {
         BigInteger biginteger = spr_u2031_.pow(i).multiply(BigInteger.valueOf(this.spr_u201C_));
         this.spr_u2020_ = biginteger.compareTo(spr_u00B6_) == 1 ? Integer.MAX_VALUE : biginteger.intValue();
         sprsjd = this;
      } else {
         sprsjd = this;
         this.spr_u2020_ = Integer.MAX_VALUE;
      }

      sprsjd.spr_u2019_ = sprihd.spr_u250B__uFE34_/* $VF was: spr┋︴ */();
      this.spr_u203C_ = 0;
   }

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprjkd, IllegalArgumentException {
      int k;
      if ((k = this.spr_u203C_ + j) >= 0 && k < this.spr_u2020_) {
         if (this.spr_u203C_ % this.spr_u201C_ == 0) {
            this.spr_u258C__uFE3C_/* $VF was: spr▌︼ */();
         }

         int l = j;
         int i1 = this.spr_u203C_ % this.spr_u201C_;
         int j1 = Math.min(this.spr_u201C_ - this.spr_u203C_ % this.spr_u201C_, l);
         System.arraycopy(this.spr_u00A9_, i1, abyte, i, j1);
         this.spr_u203C_ += j1;
         l -= j1;
         i += j1;

         for (int k1 = l; k1 > 0; k1 = l) {
            this.spr_u258C__uFE3C_/* $VF was: spr▌︼ */();
            j1 = Math.min(this.spr_u201C_, l);
            System.arraycopy(this.spr_u00A9_, 0, abyte, i, j1);
            this.spr_u203C_ += j1;
            l -= j1;
            i += j1;
         }

         return j;
      } else {
         throw new sprjkd(
            new StringBuilder()
               .insert(0, sprnuc.spr_u2156__u201C_/* $VF was: spr⅖“ */("UAdFsZb\u0014]pPwBf6YwM6[xXo\u0014tQ6AeQr\u0014p[d\u0014"))
               .append(this.spr_u2020_)
               .append(sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\f\u001c\u001a\u0000\u001d"))
               .toString()
         );
      }
   }

   public sprsjd(spruc spruc) {
      this.spr_u201D_ = spruc;
      this.spr_u201C_ = spruc.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */();
      byte[] abyte1 = new byte[this.spr_u201C_];
      boolean flag1 = true;
      this.spr_u2018_ = abyte1;
      byte[] abyte = new byte[this.spr_u201C_];
      boolean flag = true;
      this.spr_u00A9_ = abyte;
   }

   private /* synthetic */ void spr_u258C__uFE3C_() {
        sprsjd sprsjd2;
        if (this.spr_u203C_ == 0) {
            sprsjd sprsjd3 = this;
            sprsjd3.spr_u201D_.spr_u2449_(sprsjd3.spr_u2026_, 0, this.spr_u2026_.length);
            sprsjd sprsjd4 = this;
            sprsjd2 = sprsjd4;
            this.spr_u201D_.spr_u257E_(sprsjd4.spr_u2018_, 0);
        } else {
            sprsjd sprsjd5 = this;
            sprsjd5.spr_u201D_.spr_u2449_(sprsjd5.spr_u2018_, 0, this.spr_u2018_.length);
            sprsjd sprsjd6 = this;
            sprsjd2 = sprsjd6;
            this.spr_u201D_.spr_u257E_(sprsjd6.spr_u2018_, 0);
        }
        sprsjd2.spr_u201D_.spr_u2449_(this.spr_u2018_, 0, this.spr_u2018_.length);
        if (this.spr_u2019_) {
            sprsjd sprsjd7 = this;
            int n = this.spr_u203C_ / sprsjd7.spr_u201C_ + 1;
            switch (sprsjd7.spr_u00AE_.length) {
                case 4: {
                    this.spr_u00AE_[0] = (byte)(n >>> 24);
                }
                case 3: {
                    sprsjd sprsjd8 = this;
                    sprsjd8.spr_u00AE_[sprsjd8.spr_u00AE_.length - 3] = (byte)(n >>> 16);
                }
                case 2: {
                    sprsjd sprsjd9 = this;
                    sprsjd9.spr_u00AE_[sprsjd9.spr_u00AE_.length - 2] = (byte)(n >>> 8);
                }
                case 1: {
                    sprsjd sprsjd10 = this;
                    sprsjd10.spr_u00AE_[sprsjd10.spr_u00AE_.length - 1] = (byte)n;
                    break;
                }
                default: {
                    throw new IllegalStateException(sprnuc.spr_u2156__u201C_((String)"axGcDf[d@sP6G\u007fNs\u0014yR6WyAx@sF6]"));
                }
            }
            this.spr_u201D_.spr_u2449_(this.spr_u00AE_, 0, this.spr_u00AE_.length);
        }
        sprsjd sprsjd11 = this;
        sprsjd11.spr_u201D_.spr_u2449_(sprsjd11.spr_u2026_, 0, this.spr_u2026_.length);
        sprsjd sprsjd12 = this;
        sprsjd12.spr_u201D_.spr_u257E_(sprsjd12.spr_u00A9_, 0);
    }
}
