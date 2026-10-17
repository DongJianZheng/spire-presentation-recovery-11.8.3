package com.spire.presentation.packages;


import com.spire.presentation.packages.spraq;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprfx;
import com.spire.presentation.packages.sprguk;
import com.spire.presentation.packages.sprraz;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprut;
import com.spire.presentation.packages.sprvwja;
import java.math.BigInteger;

public class sprxwk implements sprfx {
   private static final BigInteger spr_u00A9_ = BigInteger.valueOf(2L);
   private byte[] spr_u2019_;
   private byte[] spr_u00B6_;
   private final spraq spr_u201C_;
   private int spr_u2018_;
   private byte[] spr_u2020_;
   private static final BigInteger spr_u2026_ = BigInteger.valueOf(2147483647L);
   private byte[] spr_u203C_;
   private int spr_u201D_;
   private final int spr_u2031_;

   @Override
   public void spr_u2590__u2013_/* $VF was: spr▐– */(sprut sprut) {
      if (!(sprut instanceof sprguk)) {
         throw new IllegalArgumentException(sprraz.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u001dM\u0001EOV\u0016R\n\u0002\u0000DOC\u001dE\u001aO\nL\u001bQOE\u0006T\nL"));
      }

      sprguk sprgukx;
      sprguk sprgukx__local24_14 = sprgukx = (sprguk)sprut;
      this.spr_u201C_.spr_u2547__u2013_/* $VF was: spr╇– */(new sprtpk(sprgukx__local24_14.spr_u2535__uFE3B_/* $VF was: spr┵︻ */()));
      this.spr_u203C_ = sprgukx__local24_14.spr_u215D__uFE3C_/* $VF was: spr⅝︼ */();
      this.spr_u2019_ = sprgukx__local24_14.spr_u2580__uFE3C_/* $VF was: spr▀︼ */();
      int i;
      byte[] abyte = new byte[(i = sprgukx__local24_14.spr_u2557__uFE3C_/* $VF was: spr╗︼ */()) / 8];
      boolean flag = true;
      this.spr_u00B6_ = abyte;
      BigInteger biginteger;
      this.spr_u2018_ = (biginteger = spr_u00A9_.pow(i).multiply(BigInteger.valueOf(this.spr_u2031_))).compareTo(spr_u2026_) == 1 ? Integer.MAX_VALUE : biginteger.intValue();
      this.spr_u201D_ = 0;
   }

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprddl, IllegalArgumentException {
      int k;
      if ((k = this.spr_u201D_ + j) >= 0 && k < this.spr_u2018_) {
         if (this.spr_u201D_ % this.spr_u2031_ == 0) {
            this.spr_u258C__uFE3C_/* $VF was: spr▌︼ */();
         }

         int l = j;
         int i1 = this.spr_u201D_ % this.spr_u2031_;
         int j1 = Math.min(this.spr_u2031_ - this.spr_u201D_ % this.spr_u2031_, l);
         System.arraycopy(this.spr_u2020_, i1, abyte, i, j1);
         this.spr_u201D_ += j1;
         l -= j1;
         i += j1;

         for (int k1 = l; k1 > 0; k1 = l) {
            this.spr_u258C__uFE3C_/* $VF was: spr▌︼ */();
            j1 = Math.min(this.spr_u2031_, l);
            System.arraycopy(this.spr_u2020_, 0, abyte, i, j1);
            this.spr_u201D_ += j1;
            l -= j1;
            i += j1;
         }

         return j;
      } else {
         throw new sprddl(
            new StringBuilder()
               .insert(
                  0, sprraz.spr_u2156__u201C_/* $VF was: spr⅖“ */(",W\u001dP\nL\u001b\u0002$f)a;pOO\u000e[OM\u0001N\u0016\u0002\rGOW\u001cG\u000b\u0002\tM\u001d\u0002")
               )
               .append(this.spr_u2018_)
               .append(sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\u00004\u0016(\u0011"))
               .toString()
         );
      }
   }

   public sprxwk(spraq spraq) {
      this.spr_u201C_ = spraq;
      this.spr_u2031_ = spraq.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */();
      byte[] abyte = new byte[this.spr_u2031_];
      boolean flag = true;
      this.spr_u2020_ = abyte;
   }

   @Override
   public spraq spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u201C_;
   }

   private /* synthetic */ void spr_u258C__uFE3C_() {
        sprxwk sprxwk2 = this;
        int n = this.spr_u201D_ / sprxwk2.spr_u2031_ + 1;
        switch (sprxwk2.spr_u00B6_.length) {
            case 4: {
                this.spr_u00B6_[0] = (byte)(n >>> 24);
            }
            case 3: {
                sprxwk sprxwk3 = this;
                sprxwk3.spr_u00B6_[sprxwk3.spr_u00B6_.length - 3] = (byte)(n >>> 16);
            }
            case 2: {
                sprxwk sprxwk4 = this;
                sprxwk4.spr_u00B6_[sprxwk4.spr_u00B6_.length - 2] = (byte)(n >>> 8);
            }
            case 1: {
                sprxwk sprxwk5 = this;
                sprxwk5.spr_u00B6_[sprxwk5.spr_u00B6_.length - 1] = (byte)n;
                break;
            }
            default: {
                throw new IllegalStateException(sprvwja.spr_u2156__u201C_((String)"7#\u00118\u0012=\r?\u0016(\u0006m\u0011$\u0018(B\"\u0004m\u0001\"\u0017#\u0016(\u0010m\u000b"));
            }
        }
        this.spr_u201C_.spr_u2449_(this.spr_u203C_, 0, this.spr_u203C_.length);
        sprxwk sprxwk6 = this;
        sprxwk6.spr_u201C_.spr_u2449_(sprxwk6.spr_u00B6_, 0, this.spr_u00B6_.length);
        sprxwk sprxwk7 = this;
        sprxwk7.spr_u201C_.spr_u2449_(sprxwk7.spr_u2019_, 0, this.spr_u2019_.length);
        sprxwk sprxwk8 = this;
        sprxwk8.spr_u201C_.spr_u257E_(sprxwk8.spr_u2020_, 0);
    }
}
