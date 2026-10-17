package com.spire.presentation.packages;


import com.spire.presentation.packages.sprccg;
import com.spire.presentation.packages.sprcyf;
import com.spire.presentation.packages.sprddg;
import com.spire.presentation.packages.sprduf;
import com.spire.presentation.packages.sprecg;
import com.spire.presentation.packages.sprfbg;
import com.spire.presentation.packages.sprjeg;
import com.spire.presentation.packages.sprkuf;
import com.spire.presentation.packages.sprlxf;
import com.spire.presentation.packages.sprmeg;
import com.spire.presentation.packages.sprnil;
import com.spire.presentation.packages.sprpbg;
import com.spire.presentation.packages.sprpcg;
import com.spire.presentation.packages.sprpeg;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprqbg;
import com.spire.presentation.packages.sprqtf;
import com.spire.presentation.packages.sprquf;
import com.spire.presentation.packages.sprtrda;
import com.spire.presentation.packages.sprubg;
import com.spire.presentation.packages.sprvco;
import com.spire.presentation.packages.sprvvf;
import com.spire.presentation.packages.sprxcg;
import com.spire.presentation.packages.sprxwf;
import com.spire.presentation.packages.sprxyf;
import com.spire.presentation.packages.sprywf;
import com.spire.presentation.packages.sprzfl;
import java.math.BigInteger;
import java.security.SecureRandom;

public class sprrtf {
   public final int spr_u2447_;
   public final int spr_u246B_;
   public final int spr_u233C_;
   public final int spr_u2508_;
   public final int spr_u2501_;
   public final int spr_u2449_;
   public final int spr_u2500_;
   public final int spr_u2503_;
   public final int spr_u2507_;
   public final int spr_u2444_;
   public int spr_u2440_;
   public final int spr_u2505_;
   public final int spr_u2504_;
   public final int spr_u250A_;
   public final int spr_u250B_ = 64;
   public sprzfl spr_u250C_;
   public final int spr_u2506_;
   public int spr_u250D_;
   public final int spr_u2511_;
   public sprecg spr_u2510_;
   public final int spr_u244A_;
   public final int spr_u222F_;
   public final int spr_u2242_ = 4;
   public final int spr_u21C7_;
   public int spr_u21AE_;
   public final int spr_u2247_;
   public int spr_u222D_;
   public final int spr_u21A1_;
   public final boolean spr_u2328_;
   public int spr_u232E_;
   public int spr_u222B_;
   public final int spr_u21C6_;
   public int spr_u06E9_;
   public int spr_u233A_;
   public final int spr_u222C_;
   public final int spr_u2326_;
   public int spr_u2243_;
   public final int spr_u2327_;
   public final int spr_u232B_;
   public final int spr_u2339_;
   public final int spr_u21A0_;
   public final long spr_u233B_;
   public final int spr_u224C_;
   public sprpbg spr_u232D_;
   public sprpeg spr_u222E_;
   public final int spr_u232C_;
   public int spr_u224B_;
   public final long spr_uFE34_;
   public final int spr_u2042_;
   public int spr_u2030_;
   public final int spr_uFE3C_;
   public int spr_u2023_;
   public final int spr_u2013_;
   public final int spr_uFEFF__u2014_;
   public int spr_u00AC_;
   public sprpbg spr_uFE3B_;
   public int spr_u203B_;
   private SecureRandom spr_u00A7_;
   public int spr_u2046_;
   public int spr_u2122_;
   public final int spr_u2021_;
   public final int spr_u2022_;
   private int spr_u00AE_;
   public final int spr_u00A9_;
   public final int spr_u2019_;
   public final int spr_u00B6_;
   public int spr_u201C_;
   public final int spr_u2018_;
   public final int spr_u2020_;
   public final int spr_u2026_;
   public final int spr_u203C_;
   public final int spr_u201D_;
   public final int spr_u2031_;

   public void spr_u2030__u2247_/* $VF was: spr‰≇ */(byte[] abyte, sprvvf sprvvf, byte[] abyte1) {
      int j = 0;
      int k = 0;
      this.spr_u25A0__u224C_/* $VF was: spr■≌ */(abyte, abyte1, this.spr_u21A0_);

      for (int i = 0; k < this.spr_u00AC_; k = ++i) {
         j = sprvvf.spr_u322B__u20E1__u224C_/* $VF was: spr㈫⃡≌ */(abyte, j, this.spr_u2506_);
         if (this.spr_u21A0_ != 0) {
            sprvvf.spr_u2514__u2247_/* $VF was: spr└≇ */();
         }
      }
   }

   public void spr_u2529__u224C_/* $VF was: spr┩≌ */(byte[] abyte, sprvvf sprvvf, byte[] abyte1) {
      int j = this.spr_u21A0_ - 1;
      long i1 = 0L;
      this.spr_u25A0__u224C_/* $VF was: spr■≌ */(abyte, abyte1, j);
      int j1 = this.spr_u2508_ + j * this.spr_u2500_;
      int k1 = j * this.spr_u2500_;
      int k = this.spr_u215B__u224C_/* $VF was: spr⅛≌ */(abyte, abyte1, j1, k1, this.spr_u2449_);
      int l = this.spr_u2449_;
      k = this.spr_u2511__u2247_/* $VF was: spr┑≇ */(abyte, abyte1, l, j1, k1, k, this.spr_u2449_ - 1, this.spr_u2031_);
      j = this.spr_u2031_ - 1;
      l = this.spr_u00AE_;

      for (int j2 = j; j2 >= 0; j2 = j) {
         i1 ^= (long)(abyte1[k1 + (l >>> 3)] >>> (l & 7) & 1) << this.spr_u2031_ - 1 - j;
         l += j--;
         k++;
      }

      j1 = this.spr_u2508_ - 1;

      for (int l1 = j = 0; l1 < this.spr_u21A0_ - 1; l1 = j) {
         j1 += this.spr_u2500_;
         byte b0 = (byte)(abyte[j1] ^ (byte)(i1 >>> j * this.spr_u21C7_) << this.spr_u2042_);
         j++;
         abyte[j1] = b0;
      }

      sprvvf.spr_u250C__u2247_/* $VF was: spr┌≇ */();
      int i = 0;
      j1 = 0;

      for (int i2 = i; i2 < this.spr_u00AC_; i2 = i) {
         i++;
         j1 = sprvvf.spr_u322B__u20E1__u224C_/* $VF was: spr㈫⃡≌ */(abyte, j1, this.spr_u2506_);
         sprvvf.spr_u2514__u2247_/* $VF was: spr└≇ */();
      }
   }

   public void spr_u2046__u2247_/* $VF was: spr⁆≇ */(sprpbg sprpbg, sprpbg sprpbg2) {
      sprpbg sprpbgx = new sprpbg(this.spr_u222D_);
      sprpbg sprpbgxx = new sprpbg((this.spr_u2022_ + 1) * (this.spr_u222F_ + 1) * this.spr_u222D_);
      sprpbg sprpbgxxx = new sprpbg(sprpbg, this.spr_u2122_);

      int i;
      for (int i4 = i = 0; i4 <= this.spr_u2022_; i4 = i) {
         int k;
         for (int k2 = k = 0; k2 <= this.spr_u222F_; k2 = k) {
            int j4 = (k * (this.spr_u2022_ + 1) + i) * this.spr_u222D_;
            k++;
            sprpbgxx.spr_u322D__u20DF__u224C_/* $VF was: spr㈭⃟≌ */(j4, sprpbgxxx, 0, this.spr_u222D_);
            sprpbgxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
         }

         sprpbgxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(i++ * this.spr_u222D_);
      }

      sprpbg sprpbgxxxx = new sprpbg(this.spr_u2026_ * (this.spr_u2013_ - 1) * this.spr_u222D_);

      for (int l2 = i = 1; l2 < this.spr_u2013_; l2 = i) {
         l2 = 0;
         sprpbgxxxx.spr_u00AC__u224C_/* $VF was: spr¬≌ */(i >>> 6, 1L << (i & 63));

         for (int j = 0; l2 < this.spr_u2022_; l2 = j) {
            j++;
            this.spr_u21A1__u224C_/* $VF was: spr↡≌ */(sprpbgxxxx, this.spr_u222D_, sprpbgxxxx, 0);
            sprpbgxxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
         }

         i++;
         sprpbgxxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
      }

      sprpbgxxxx.spr_u250C__u2247_/* $VF was: spr┌≇ */();
      sprpbg.spr_u00A9__u2247_/* $VF was: spr©≇ */(sprpbg, this.spr_u222D_);
      sprpbg.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u2122_);
      sprpbg.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
      sprpbg sprpbgxxxxx = new sprpbg(this.spr_u2022_ * this.spr_u2013_ * this.spr_u222D_);
      this.spr_u2153__u224C_/* $VF was: spr⅓≌ */(sprpbgxxxxx, sprpbg, sprpbgxxxx);
      sprpbg sprpbgxxxxxx = new sprpbg(sprpbgxxxxx);
      sprpbg sprpbgxxxxxxx;
      sprpbg.spr_u00A9__u2247_/* $VF was: spr©≇ */(sprpbgxxxxxxx = new sprpbg(sprpbgxxxxx), this.spr_u222D_);
      sprpbgxxxxxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
      sprpbg.spr_u2013__u2247_/* $VF was: spr–≇ */(sprpbgxxxxxxx, this.spr_u222D_, this.spr_u2022_ - 1);
      sprpbgxxx.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(sprpbgxx);
      sprpbg.spr_u2476__u224C_/* $VF was: spr⑶≌ */(sprpbgxxx, this.spr_u222D_, this.spr_u2022_ + 1);
      sprpbg sprpbgxxxxxxxx = new sprpbg(sprpbgxxxx, this.spr_u222D_);

      int l;
      for (int i3 = l = 1; i3 < this.spr_u2013_; i3 = l) {
         this.spr_u2022__u2247_/* $VF was: spr•≇ */(sprpbg, sprpbgxxxxxxxx, sprpbgxxxxxx, this.spr_u2022_);
         sprpbgxxxxxxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u2026_ * this.spr_u222D_);
         l++;
         sprpbg.spr_u2476__u224C_/* $VF was: spr⑶≌ */(sprpbgxxxxxxx, this.spr_u222D_, this.spr_u2022_);
      }

      for (int j3 = l; j3 < this.spr_u2449_; j3 = l) {
         sprpbg.spr_u00A9__u2247_/* $VF was: spr©≇ */(sprpbgxxx, this.spr_u222D_);
         sprpbgxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
         l++;
         sprpbg.spr_u2476__u224C_/* $VF was: spr⑶≌ */(sprpbgxxx, this.spr_u222D_, this.spr_u2022_);
      }

      sprpbg sprpbgxxxxxxxxx = new sprpbg(sprpbgxxxx, this.spr_u222D_);
      sprpbg sprpbgxxxxxxxxxx = new sprpbg(this.spr_u203C_);

      int j2;
      for (int k3 = j2 = 1; k3 < this.spr_u2013_; k3 = j2) {
         k3 = 1;
         sprpbgxxxxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u2022_ * this.spr_u222D_);
         sprpbgxxxxxxxx.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(sprpbgxxxxxxxxx);
         sprpbgxxxxxxx.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(sprpbgxxxxxx);
         this.spr_u222E_.spr_u224B__u2247_/* $VF was: spr≋≇ */(this.spr_u232D_, sprpbgxx, new sprpbg(sprpbgxxxxxxxx, -this.spr_u222D_));

         for (int i2 = 1; k3 <= this.spr_u2022_; k3 = i2) {
            sprpbgx.spr_u2156__u224C_/* $VF was: spr⅖≌ */(0, sprpbgxxxxxxx, 0, sprpbgxx, i2 * this.spr_u222D_, this.spr_u222D_);
            this.spr_u250F__u224C_/* $VF was: spr┏≌ */(this.spr_u232D_, sprpbgx, sprpbgxxxxxxxx);
            i2++;
            sprpbgxxxxxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
            sprpbgxxxxxxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
         }

         sprpbgxxxxxxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
         this.spr_u246B__u224C_/* $VF was: spr⑫≌ */(sprpbg, 0, this.spr_u232D_);
         sprpbg.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);

         for (int l3 = l = j2 + 1; l3 < this.spr_u2013_; l3 = l) {
            int i1 = sprpbgxxxxxxxx.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
            int j1 = sprpbgxxxxxx.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
            int k1 = sprpbgxxxxxxxxx.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
            int l1 = sprpbgxxxxxxx.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
            this.spr_u250E__u224C_/* $VF was: spr┎≌ */(sprpbgxxxxxxxxxx, sprpbgxxxxxxxx, sprpbgxxxxxx);
            this.spr_u2505__u224C_/* $VF was: spr┅≌ */(sprpbgxxxxxxxxxx, sprpbgxxxxxxxx, sprpbgxxxxxx, this.spr_u2022_ - 1);
            this.spr_u2505__u224C_/* $VF was: spr┅≌ */(sprpbgxxxxxxxxxx, sprpbgxxxxxxxxx, sprpbgxxxxxxx, this.spr_u2022_);
            this.spr_u246B__u224C_/* $VF was: spr⑫≌ */(sprpbg, 0, sprpbgxxxxxxxxxx);
            sprpbgxxxxxxxx.spr_u2531__u224C_/* $VF was: spr┱≌ */(i1 + this.spr_u2026_ * this.spr_u222D_);
            sprpbgxxxxxx.spr_u2531__u224C_/* $VF was: spr┱≌ */(j1);
            sprpbgxxxxxxxxx.spr_u2531__u224C_/* $VF was: spr┱≌ */(k1);
            sprpbgxxxxxxx.spr_u2531__u224C_/* $VF was: spr┱≌ */(l1 + this.spr_u2022_ * this.spr_u222D_);
            l++;
            sprpbg.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
         }

         sprpbgxxx.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(sprpbgxx);
         k3 = l;
         sprpbgxxxxxxxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(-this.spr_u222D_);

         while (k3 < this.spr_u2449_) {
            sprpbgxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */((this.spr_u2022_ + 1) * this.spr_u222D_);
            int k4 = this.spr_u2022_ + 1;
            l++;
            this.spr_u2022__u2247_/* $VF was: spr•≇ */(sprpbg, sprpbgxxxxxxxxx, sprpbgxxx, k4);
            sprpbg.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
            k3 = l;
         }

         j2++;
         sprpbgxxxxxxxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_ + this.spr_u2026_ * this.spr_u222D_);
      }

      sprpbg.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_ - this.spr_u2122_);
      sprpbg.spr_u00A9__u2247_/* $VF was: spr©≇ */(sprpbg, this.spr_u222D_ * (this.spr_u250D_ - 1));
      sprpbg.spr_u250C__u2247_/* $VF was: spr┌≇ */();
      sprpbg.spr_u250C__u2247_/* $VF was: spr┌≇ */();
   }

   public void spr_u00A7__u224C_/* $VF was: spr§≌ */(sprpbg sprpbg) {
      int i;
      for (int j = i = this.spr_u222D_ - 1; j < this.spr_u233A_; j = i += this.spr_u222D_) {
         sprpbg.spr_u203B__u224C_/* $VF was: spr※≌ */(i, this.spr_uFE34_);
      }
   }

      public void spr_u21A0__u2247_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprpbg arg1) {
      com.spire.presentation.packages.sprpbg recoveredValue2 = new com.spire.presentation.packages.sprpbg((int)((((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_)));
      com.spire.presentation.packages.sprpbg recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprpbg recoveredValue6 = new com.spire.presentation.packages.sprpbg((int)((((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_)));
      com.spire.presentation.packages.sprpbg recoveredValue7 = recoveredValue6;
      int recoveredValue8 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u250D__uFEFF__u2014_();
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
      this.spr_u21A1__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue3), (int)(0), (com.spire.presentation.packages.sprpbg)(arg1), (int)(recoveredValue10));
      this.spr_u257C__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprpbg)(recoveredValue3), (int)(0));
      ((com.spire.presentation.packages.sprrtf)(this)).spr_u251D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue3), (com.spire.presentation.packages.sprpbg)(arg1), (com.spire.presentation.packages.sprpbg)(arg0));
      ((com.spire.presentation.packages.sprrtf)(this)).spr_u252A__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue7), (com.spire.presentation.packages.sprpbg)(recoveredValue3));
      int recoveredValue11 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
      ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u25CF__u224C_((int)(recoveredValue11));
      ((com.spire.presentation.packages.sprrtf)(this)).spr_u251D__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprpbg)(recoveredValue7), (com.spire.presentation.packages.sprpbg)(arg1));
      int recoveredValue12 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
      int recoveredValue13 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
      ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2156__u224C_((int)(recoveredValue12), (com.spire.presentation.packages.sprpbg)(arg0), (int)(0), (com.spire.presentation.packages.sprpbg)(arg1), (int)(0), (int)(recoveredValue13));
      ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2531__u224C_((int)(recoveredValue9));
      return;
   }


      public void spr_u2505__u224C_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprpbg arg1, com.spire.presentation.packages.sprpbg arg2, int arg3) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg3) {
            return;
         } else {
            com.spire.presentation.packages.sprpeg recoveredValue4 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222E_;
            ((com.spire.presentation.packages.sprpeg)(recoveredValue4)).spr_u2510__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprpbg)(arg1), (com.spire.presentation.packages.sprpbg)(arg2));
            int recoveredValue5 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
            int recoveredValue6 = recoveredValue1 + (1);
            ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u25CF__u224C_((int)(recoveredValue5));
            int recoveredValue7 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
            ((com.spire.presentation.packages.sprpbg)(arg2)).spr_u25CF__u224C_((int)(recoveredValue7));
            int recoveredValue8 = (int)(recoveredValue6);
            int recoveredValue9 = (int)(recoveredValue6);
            recoveredValue1 = recoveredValue8;
            recoveredValue2 = recoveredValue9;
            continue looprecoveredValue3;
         }
      }
   }


   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2553__u224C_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprpbg arg1, com.spire.presentation.packages.sprpbg arg2, com.spire.presentation.packages.sprpcg arg3) {
      com.spire.presentation.packages.sprpbg recoveredValue1 = new com.spire.presentation.packages.sprpbg((com.spire.presentation.packages.sprpbg)(arg1));
      com.spire.presentation.packages.sprpbg recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprpbg recoveredValue4 = new com.spire.presentation.packages.sprpbg((com.spire.presentation.packages.sprpbg)(arg1));
      com.spire.presentation.packages.sprpbg recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprpbg recoveredValue7 = new com.spire.presentation.packages.sprpbg((com.spire.presentation.packages.sprpbg)(arg2));
      com.spire.presentation.packages.sprpbg recoveredValue8 = recoveredValue7;
      int[] recoveredValue9 = com.spire.presentation.packages.sprduf.spr_u2031_;
      int recoveredValue10 = ((com.spire.presentation.packages.sprpcg)(arg3)).ordinal();
      int recoveredValue11 = recoveredValue9[recoveredValue10];
      switch (recoveredValue11) {
         case 1: {
         com.spire.presentation.packages.sprpbg recoveredValue12 = (com.spire.presentation.packages.sprpbg)(arg0);
         looprecoveredValue13: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprpbg recoveredValue14 = (com.spire.presentation.packages.sprpbg)(recoveredValue12);
               recoveredValue12 = recoveredValue14;
               continue looprecoveredValue13;
            } else {
               int recoveredValue15 = ((com.spire.presentation.packages.sprrtf)(this)).spr_uFE3C_;
               ((com.spire.presentation.packages.sprpbg)(recoveredValue12)).spr_u2594__u224C_((int)(0), (int)(recoveredValue15));
               int recoveredValue16 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u246B_;
               int recoveredValue17 = recoveredValue16;
               int recoveredValue18 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2013_;
               int recoveredValue19 = (recoveredValue18 - 1);
               int recoveredValue20 = recoveredValue19;
               int recoveredValue21 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
               int recoveredValue22 = recoveredValue21;
               int recoveredValue23 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2327_;
               int recoveredValue24 = recoveredValue23;
               int recoveredValue25 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2020_;
               int recoveredValue26 = recoveredValue25;
               com.spire.presentation.packages.sprpbg recoveredValue28 = new com.spire.presentation.packages.sprpbg((com.spire.presentation.packages.sprpbg)(arg0));
               com.spire.presentation.packages.sprpbg recoveredValue29 = recoveredValue28;
               com.spire.presentation.packages.sprpbg recoveredValue31 = new com.spire.presentation.packages.sprpbg((com.spire.presentation.packages.sprpbg)(arg0));
               com.spire.presentation.packages.sprpbg recoveredValue32 = recoveredValue31;
               int recoveredValue33 = 0;
               int recoveredValue34 = 0;
               int recoveredValue35 = (int)(recoveredValue33);
               int recoveredValue36 = (int)(recoveredValue34);
               int recoveredValue37 = (int)(0);
               looprecoveredValue38: while (true) {
                  if (recoveredValue37 >= recoveredValue17) {
                     if (recoveredValue24 <= 1) {
                        if (recoveredValue24 != 1) {
                           ((com.spire.presentation.packages.sprpbg)(recoveredValue8)).spr_u25CF__u224C_((int)(recoveredValue26));
                           int recoveredValue39 = recoveredValue20;
                           int recoveredValue40 = (int)(recoveredValue39);
                           int recoveredValue41 = (int)(recoveredValue20);
                           looprecoveredValue42: while (true) {
                              if (recoveredValue41 <= 0) {
                                 return;
                              } else {
                                 int recoveredValue43 = (recoveredValue40 >>> 6);
                                 int recoveredValue44 = (-1 - recoveredValue43);
                                 ((com.spire.presentation.packages.sprpbg)(recoveredValue8)).spr_u25CF__u224C_((int)(recoveredValue44));
                                 int recoveredValue45 = -(recoveredValue22);
                                 ((com.spire.presentation.packages.sprpbg)(recoveredValue29)).spr_u25CF__u224C_((int)(recoveredValue45));
                                 ((com.spire.presentation.packages.sprpbg)(recoveredValue32)).spr_uFE3C__u2247_((com.spire.presentation.packages.sprpbg)(arg0));
                                 int recoveredValue46 = 0;
                                 int recoveredValue47 = (int)(recoveredValue46);
                                 int recoveredValue48 = (int)(0);
                                 looprecoveredValue49: while (true) {
                                    if (recoveredValue48 >= recoveredValue40) {
                                       int recoveredValue50 = recoveredValue40 + (-1);
                                       int recoveredValue51 = (int)(recoveredValue50);
                                       int recoveredValue52 = (int)(recoveredValue50);
                                       recoveredValue40 = recoveredValue51;
                                       recoveredValue41 = recoveredValue52;
                                       continue looprecoveredValue42;
                                    } else {
                                       int recoveredValue53 = (recoveredValue47 >>> 6);
                                       long recoveredValue54 = ((com.spire.presentation.packages.sprpbg)(recoveredValue8)).spr_u2534_((int)(recoveredValue53));
                                       int recoveredValue55 = (recoveredValue47 & 63);
                                       long recoveredValue56 = (recoveredValue54 >>> recoveredValue55);
                                       long recoveredValue57 = (recoveredValue56 & 1L);
                                       int recoveredValue58 = recoveredValue47 + (1);
                                       long recoveredValue59 = -(recoveredValue57);
                                       ((com.spire.presentation.packages.sprpbg)(recoveredValue32)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue29), (int)(recoveredValue22), (long)(recoveredValue59));
                                       ((com.spire.presentation.packages.sprpbg)(recoveredValue32)).spr_u25CF__u224C_((int)(recoveredValue22));
                                       int recoveredValue60 = (int)(recoveredValue58);
                                       int recoveredValue61 = (int)(recoveredValue58);
                                       recoveredValue47 = recoveredValue60;
                                       recoveredValue48 = recoveredValue61;
                                       continue looprecoveredValue49;
                                    }
                                 }
                              }
                           }
                        } else {
                           ((com.spire.presentation.packages.sprpbg)(recoveredValue29)).spr_u00AC__u224C_((int)(recoveredValue36), (long)(1L));
                           ((com.spire.presentation.packages.sprpbg)(recoveredValue29)).spr_u25CF__u224C_((int)(recoveredValue22));
                           ((com.spire.presentation.packages.sprpbg)(recoveredValue8)).spr_u25CF__u224C_((int)(recoveredValue26));
                           int recoveredValue62 = recoveredValue20;
                           int recoveredValue63 = (int)(recoveredValue62);
                           int recoveredValue64 = (int)(recoveredValue20);
                           looprecoveredValue65: while (true) {
                              if (recoveredValue64 <= 0) {
                                 return;
                              } else {
                                 int recoveredValue66 = (recoveredValue63 >>> 6);
                                 int recoveredValue67 = (-1 - recoveredValue66);
                                 ((com.spire.presentation.packages.sprpbg)(recoveredValue8)).spr_u25CF__u224C_((int)(recoveredValue67));
                                 int recoveredValue68 = -(recoveredValue22);
                                 ((com.spire.presentation.packages.sprpbg)(recoveredValue29)).spr_u25CF__u224C_((int)(recoveredValue68));
                                 ((com.spire.presentation.packages.sprpbg)(recoveredValue32)).spr_uFE3C__u2247_((com.spire.presentation.packages.sprpbg)(arg0));
                                 int recoveredValue69 = 0;
                                 int recoveredValue70 = (int)(recoveredValue69);
                                 int recoveredValue71 = (int)(0);
                                 looprecoveredValue72: while (true) {
                                    if (recoveredValue71 >= recoveredValue63) {
                                       int recoveredValue73 = recoveredValue63 + (-1);
                                       int recoveredValue74 = (int)(recoveredValue73);
                                       int recoveredValue75 = (int)(recoveredValue73);
                                       recoveredValue63 = recoveredValue74;
                                       recoveredValue64 = recoveredValue75;
                                       continue looprecoveredValue65;
                                    } else {
                                       int recoveredValue76 = (recoveredValue70 >>> 6);
                                       long recoveredValue77 = ((com.spire.presentation.packages.sprpbg)(recoveredValue8)).spr_u2534_((int)(recoveredValue76));
                                       int recoveredValue78 = (recoveredValue70 & 63);
                                       long recoveredValue79 = (recoveredValue77 >>> recoveredValue78);
                                       long recoveredValue80 = (recoveredValue79 & 1L);
                                       int recoveredValue81 = recoveredValue70 + (1);
                                       long recoveredValue82 = -(recoveredValue80);
                                       ((com.spire.presentation.packages.sprpbg)(recoveredValue32)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue29), (int)(recoveredValue22), (long)(recoveredValue82));
                                       ((com.spire.presentation.packages.sprpbg)(recoveredValue32)).spr_u25CF__u224C_((int)(recoveredValue22));
                                       int recoveredValue83 = (int)(recoveredValue81);
                                       int recoveredValue84 = (int)(recoveredValue81);
                                       recoveredValue70 = recoveredValue83;
                                       recoveredValue71 = recoveredValue84;
                                       continue looprecoveredValue72;
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue85 = (recoveredValue24 - 1);
                        int recoveredValue86 = this.spr_u2327__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue29), (com.spire.presentation.packages.sprpbg)(recoveredValue32), (com.spire.presentation.packages.sprpbg)(recoveredValue2), (com.spire.presentation.packages.sprpbg)(recoveredValue5), (int)(recoveredValue35), (int)(recoveredValue36), (int)(recoveredValue85), (int)(recoveredValue20), (int)(recoveredValue22));
                        int recoveredValue87 = (recoveredValue24 - 1);
                        long recoveredValue88 = (1L << recoveredValue87);
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue29)).spr_u2042__u2247_((int)(recoveredValue36), (long)(recoveredValue88));
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue29)).spr_u25CF__u224C_((int)(recoveredValue22));
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue8)).spr_u25CF__u224C_((int)(recoveredValue26));
                        int recoveredValue89 = recoveredValue20;
                        int recoveredValue90 = (int)(recoveredValue89);
                        int recoveredValue91 = (int)(recoveredValue20);
                        looprecoveredValue92: while (true) {
                           if (recoveredValue91 <= 0) {
                              return;
                           } else {
                              int recoveredValue93 = (recoveredValue90 >>> 6);
                              int recoveredValue94 = (-1 - recoveredValue93);
                              ((com.spire.presentation.packages.sprpbg)(recoveredValue8)).spr_u25CF__u224C_((int)(recoveredValue94));
                              int recoveredValue95 = -(recoveredValue22);
                              ((com.spire.presentation.packages.sprpbg)(recoveredValue29)).spr_u25CF__u224C_((int)(recoveredValue95));
                              ((com.spire.presentation.packages.sprpbg)(recoveredValue32)).spr_uFE3C__u2247_((com.spire.presentation.packages.sprpbg)(arg0));
                              int recoveredValue96 = 0;
                              int recoveredValue97 = (int)(recoveredValue96);
                              int recoveredValue98 = (int)(0);
                              looprecoveredValue99: while (true) {
                                 if (recoveredValue98 >= recoveredValue90) {
                                    int recoveredValue100 = recoveredValue90 + (-1);
                                    int recoveredValue101 = (int)(recoveredValue100);
                                    int recoveredValue102 = (int)(recoveredValue100);
                                    recoveredValue90 = recoveredValue101;
                                    recoveredValue91 = recoveredValue102;
                                    continue looprecoveredValue92;
                                 } else {
                                    int recoveredValue103 = (recoveredValue97 >>> 6);
                                    long recoveredValue104 = ((com.spire.presentation.packages.sprpbg)(recoveredValue8)).spr_u2534_((int)(recoveredValue103));
                                    int recoveredValue105 = (recoveredValue97 & 63);
                                    long recoveredValue106 = (recoveredValue104 >>> recoveredValue105);
                                    long recoveredValue107 = (recoveredValue106 & 1L);
                                    int recoveredValue108 = recoveredValue97 + (1);
                                    long recoveredValue109 = -(recoveredValue107);
                                    ((com.spire.presentation.packages.sprpbg)(recoveredValue32)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue29), (int)(recoveredValue22), (long)(recoveredValue109));
                                    ((com.spire.presentation.packages.sprpbg)(recoveredValue32)).spr_u25CF__u224C_((int)(recoveredValue22));
                                    int recoveredValue110 = (int)(recoveredValue108);
                                    int recoveredValue111 = (int)(recoveredValue108);
                                    recoveredValue97 = recoveredValue110;
                                    recoveredValue98 = recoveredValue111;
                                    continue looprecoveredValue99;
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue112 = recoveredValue36 + (1);
                     int recoveredValue113 = this.spr_u2327__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue29), (com.spire.presentation.packages.sprpbg)(recoveredValue32), (com.spire.presentation.packages.sprpbg)(recoveredValue2), (com.spire.presentation.packages.sprpbg)(recoveredValue5), (int)(recoveredValue35), (int)(recoveredValue36), (int)(64), (int)(recoveredValue20), (int)(recoveredValue22));
                     int recoveredValue114 = recoveredValue113;
                     ((com.spire.presentation.packages.sprpbg)(recoveredValue5)).spr_u251C__u224C_();
                     int recoveredValue115 = (int)(recoveredValue114);
                     int recoveredValue116 = (int)(recoveredValue112);
                     int recoveredValue117 = (int)(recoveredValue112);
                     recoveredValue35 = recoveredValue115;
                     recoveredValue36 = recoveredValue116;
                     recoveredValue37 = recoveredValue117;
                     continue looprecoveredValue38;
                  }
               }
            }
         }
         }
         case 2: {
         int recoveredValue118 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
         int recoveredValue119 = recoveredValue118;
         int recoveredValue120 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2449_;
         int recoveredValue121 = (recoveredValue120 - 1);
         int recoveredValue122 = recoveredValue121;
         int recoveredValue123 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u06E9_;
         int recoveredValue124 = recoveredValue123;
         int recoveredValue125 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
         int recoveredValue126 = recoveredValue125;
         int recoveredValue127 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u203B_;
         int recoveredValue128 = recoveredValue127;
         com.spire.presentation.packages.sprpbg recoveredValue130 = new com.spire.presentation.packages.sprpbg((com.spire.presentation.packages.sprpbg)(arg0));
         com.spire.presentation.packages.sprpbg recoveredValue131 = recoveredValue130;
         com.spire.presentation.packages.sprpbg recoveredValue133 = new com.spire.presentation.packages.sprpbg((com.spire.presentation.packages.sprpbg)(arg0));
         com.spire.presentation.packages.sprpbg recoveredValue134 = recoveredValue133;
         int recoveredValue135 = 0;
         int recoveredValue136 = 0;
         int recoveredValue137 = (int)(recoveredValue135);
         int recoveredValue138 = (int)(recoveredValue136);
         int recoveredValue139 = (int)(0);
         looprecoveredValue140: while (true) {
            if (recoveredValue139 >= recoveredValue119) {
               if (recoveredValue126 <= 1) {
                  if (recoveredValue126 != 1) {
                     ((com.spire.presentation.packages.sprpbg)(recoveredValue8)).spr_u25CF__u224C_((int)(recoveredValue128));
                     int recoveredValue141 = recoveredValue122;
                     int recoveredValue142 = (int)(recoveredValue141);
                     int recoveredValue143 = (int)(recoveredValue122);
                     looprecoveredValue144: while (true) {
                        if (recoveredValue143 <= 0) {
                           return;
                        } else {
                           int recoveredValue145 = (recoveredValue142 >>> 6);
                           int recoveredValue146 = (-1 - recoveredValue145);
                           ((com.spire.presentation.packages.sprpbg)(recoveredValue8)).spr_u25CF__u224C_((int)(recoveredValue146));
                           int recoveredValue147 = -(recoveredValue124);
                           ((com.spire.presentation.packages.sprpbg)(recoveredValue131)).spr_u25CF__u224C_((int)(recoveredValue147));
                           ((com.spire.presentation.packages.sprpbg)(recoveredValue134)).spr_uFE3C__u2247_((com.spire.presentation.packages.sprpbg)(arg0));
                           int recoveredValue148 = 0;
                           int recoveredValue149 = (int)(recoveredValue148);
                           int recoveredValue150 = (int)(0);
                           looprecoveredValue151: while (true) {
                              if (recoveredValue150 >= recoveredValue142) {
                                 int recoveredValue152 = recoveredValue142 + (-1);
                                 int recoveredValue153 = (int)(recoveredValue152);
                                 int recoveredValue154 = (int)(recoveredValue152);
                                 recoveredValue142 = recoveredValue153;
                                 recoveredValue143 = recoveredValue154;
                                 continue looprecoveredValue144;
                              } else {
                                 int recoveredValue155 = (recoveredValue149 >>> 6);
                                 long recoveredValue156 = ((com.spire.presentation.packages.sprpbg)(recoveredValue8)).spr_u2534_((int)(recoveredValue155));
                                 int recoveredValue157 = (recoveredValue149 & 63);
                                 long recoveredValue158 = (recoveredValue156 >>> recoveredValue157);
                                 long recoveredValue159 = (recoveredValue158 & 1L);
                                 int recoveredValue160 = recoveredValue149 + (1);
                                 long recoveredValue161 = -(recoveredValue159);
                                 ((com.spire.presentation.packages.sprpbg)(recoveredValue134)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue131), (int)(recoveredValue124), (long)(recoveredValue161));
                                 ((com.spire.presentation.packages.sprpbg)(recoveredValue134)).spr_u25CF__u224C_((int)(recoveredValue124));
                                 int recoveredValue162 = (int)(recoveredValue160);
                                 int recoveredValue163 = (int)(recoveredValue160);
                                 recoveredValue149 = recoveredValue162;
                                 recoveredValue150 = recoveredValue163;
                                 continue looprecoveredValue151;
                              }
                           }
                        }
                     }
                  } else {
                     ((com.spire.presentation.packages.sprpbg)(recoveredValue131)).spr_u00AC__u224C_((int)(recoveredValue138), (long)(1L));
                     ((com.spire.presentation.packages.sprpbg)(recoveredValue131)).spr_u25CF__u224C_((int)(recoveredValue124));
                     ((com.spire.presentation.packages.sprpbg)(recoveredValue8)).spr_u25CF__u224C_((int)(recoveredValue128));
                     int recoveredValue164 = recoveredValue122;
                     int recoveredValue165 = (int)(recoveredValue164);
                     int recoveredValue166 = (int)(recoveredValue122);
                     looprecoveredValue167: while (true) {
                        if (recoveredValue166 <= 0) {
                           return;
                        } else {
                           int recoveredValue168 = (recoveredValue165 >>> 6);
                           int recoveredValue169 = (-1 - recoveredValue168);
                           ((com.spire.presentation.packages.sprpbg)(recoveredValue8)).spr_u25CF__u224C_((int)(recoveredValue169));
                           int recoveredValue170 = -(recoveredValue124);
                           ((com.spire.presentation.packages.sprpbg)(recoveredValue131)).spr_u25CF__u224C_((int)(recoveredValue170));
                           ((com.spire.presentation.packages.sprpbg)(recoveredValue134)).spr_uFE3C__u2247_((com.spire.presentation.packages.sprpbg)(arg0));
                           int recoveredValue171 = 0;
                           int recoveredValue172 = (int)(recoveredValue171);
                           int recoveredValue173 = (int)(0);
                           looprecoveredValue174: while (true) {
                              if (recoveredValue173 >= recoveredValue165) {
                                 int recoveredValue175 = recoveredValue165 + (-1);
                                 int recoveredValue176 = (int)(recoveredValue175);
                                 int recoveredValue177 = (int)(recoveredValue175);
                                 recoveredValue165 = recoveredValue176;
                                 recoveredValue166 = recoveredValue177;
                                 continue looprecoveredValue167;
                              } else {
                                 int recoveredValue178 = (recoveredValue172 >>> 6);
                                 long recoveredValue179 = ((com.spire.presentation.packages.sprpbg)(recoveredValue8)).spr_u2534_((int)(recoveredValue178));
                                 int recoveredValue180 = (recoveredValue172 & 63);
                                 long recoveredValue181 = (recoveredValue179 >>> recoveredValue180);
                                 long recoveredValue182 = (recoveredValue181 & 1L);
                                 int recoveredValue183 = recoveredValue172 + (1);
                                 long recoveredValue184 = -(recoveredValue182);
                                 ((com.spire.presentation.packages.sprpbg)(recoveredValue134)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue131), (int)(recoveredValue124), (long)(recoveredValue184));
                                 ((com.spire.presentation.packages.sprpbg)(recoveredValue134)).spr_u25CF__u224C_((int)(recoveredValue124));
                                 int recoveredValue185 = (int)(recoveredValue183);
                                 int recoveredValue186 = (int)(recoveredValue183);
                                 recoveredValue172 = recoveredValue185;
                                 recoveredValue173 = recoveredValue186;
                                 continue looprecoveredValue174;
                              }
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue187 = (recoveredValue126 - 1);
                  int recoveredValue188 = this.spr_u2327__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue131), (com.spire.presentation.packages.sprpbg)(recoveredValue134), (com.spire.presentation.packages.sprpbg)(recoveredValue2), (com.spire.presentation.packages.sprpbg)(recoveredValue5), (int)(recoveredValue137), (int)(recoveredValue138), (int)(recoveredValue187), (int)(recoveredValue122), (int)(recoveredValue124));
                  int recoveredValue189 = (recoveredValue126 - 1);
                  long recoveredValue190 = (1L << recoveredValue189);
                  ((com.spire.presentation.packages.sprpbg)(recoveredValue131)).spr_u2042__u2247_((int)(recoveredValue138), (long)(recoveredValue190));
                  ((com.spire.presentation.packages.sprpbg)(recoveredValue131)).spr_u25CF__u224C_((int)(recoveredValue124));
                  ((com.spire.presentation.packages.sprpbg)(recoveredValue8)).spr_u25CF__u224C_((int)(recoveredValue128));
                  int recoveredValue191 = recoveredValue122;
                  int recoveredValue192 = (int)(recoveredValue191);
                  int recoveredValue193 = (int)(recoveredValue122);
                  looprecoveredValue194: while (true) {
                     if (recoveredValue193 <= 0) {
                        return;
                     } else {
                        int recoveredValue195 = (recoveredValue192 >>> 6);
                        int recoveredValue196 = (-1 - recoveredValue195);
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue8)).spr_u25CF__u224C_((int)(recoveredValue196));
                        int recoveredValue197 = -(recoveredValue124);
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue131)).spr_u25CF__u224C_((int)(recoveredValue197));
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue134)).spr_uFE3C__u2247_((com.spire.presentation.packages.sprpbg)(arg0));
                        int recoveredValue198 = 0;
                        int recoveredValue199 = (int)(recoveredValue198);
                        int recoveredValue200 = (int)(0);
                        looprecoveredValue201: while (true) {
                           if (recoveredValue200 >= recoveredValue192) {
                              int recoveredValue202 = recoveredValue192 + (-1);
                              int recoveredValue203 = (int)(recoveredValue202);
                              int recoveredValue204 = (int)(recoveredValue202);
                              recoveredValue192 = recoveredValue203;
                              recoveredValue193 = recoveredValue204;
                              continue looprecoveredValue194;
                           } else {
                              int recoveredValue205 = (recoveredValue199 >>> 6);
                              long recoveredValue206 = ((com.spire.presentation.packages.sprpbg)(recoveredValue8)).spr_u2534_((int)(recoveredValue205));
                              int recoveredValue207 = (recoveredValue199 & 63);
                              long recoveredValue208 = (recoveredValue206 >>> recoveredValue207);
                              long recoveredValue209 = (recoveredValue208 & 1L);
                              int recoveredValue210 = recoveredValue199 + (1);
                              long recoveredValue211 = -(recoveredValue209);
                              ((com.spire.presentation.packages.sprpbg)(recoveredValue134)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue131), (int)(recoveredValue124), (long)(recoveredValue211));
                              ((com.spire.presentation.packages.sprpbg)(recoveredValue134)).spr_u25CF__u224C_((int)(recoveredValue124));
                              int recoveredValue212 = (int)(recoveredValue210);
                              int recoveredValue213 = (int)(recoveredValue210);
                              recoveredValue199 = recoveredValue212;
                              recoveredValue200 = recoveredValue213;
                              continue looprecoveredValue201;
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue214 = recoveredValue138 + (1);
               int recoveredValue215 = this.spr_u2327__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue131), (com.spire.presentation.packages.sprpbg)(recoveredValue134), (com.spire.presentation.packages.sprpbg)(recoveredValue2), (com.spire.presentation.packages.sprpbg)(recoveredValue5), (int)(recoveredValue137), (int)(recoveredValue138), (int)(64), (int)(recoveredValue122), (int)(recoveredValue124));
               int recoveredValue216 = recoveredValue215;
               ((com.spire.presentation.packages.sprpbg)(recoveredValue5)).spr_u251C__u224C_();
               int recoveredValue217 = (int)(recoveredValue216);
               int recoveredValue218 = (int)(recoveredValue214);
               int recoveredValue219 = (int)(recoveredValue214);
               recoveredValue137 = recoveredValue217;
               recoveredValue138 = recoveredValue218;
               recoveredValue139 = recoveredValue219;
               continue looprecoveredValue140;
            }
         }
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue223 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtrda.spr_u2156__u201C_((java.lang.String)(("\u0013 ,/6'>n\u0013 *;."))))));
         throw recoveredValue223;
         }
      }
   }

      public void spr_u251D__u224C_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprpbg arg1, com.spire.presentation.packages.sprpbg arg2) {
      com.spire.presentation.packages.sprpeg recoveredValue0 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222E_;
      com.spire.presentation.packages.sprpbg recoveredValue1 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232D_;
      ((com.spire.presentation.packages.sprpeg)(recoveredValue0)).spr_u224B__u2247_((com.spire.presentation.packages.sprpbg)(recoveredValue1), (com.spire.presentation.packages.sprpbg)(arg1), (com.spire.presentation.packages.sprpbg)(arg2));
      com.spire.presentation.packages.sprpbg recoveredValue2 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232D_;
      this.spr_u246B__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (int)(0), (com.spire.presentation.packages.sprpbg)(recoveredValue2));
      return;
   }


   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void spr_u3180__u224C_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprpbg arg1, com.spire.presentation.packages.sprpbg arg2, com.spire.presentation.packages.sprpcg arg3) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      com.spire.presentation.packages.sprpbg recoveredValue3 = new com.spire.presentation.packages.sprpbg((com.spire.presentation.packages.sprpbg)(arg2));
      com.spire.presentation.packages.sprpbg recoveredValue4 = recoveredValue3;
      int[] recoveredValue5 = com.spire.presentation.packages.sprduf.spr_u2031_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprpcg)(arg3)).ordinal();
      int recoveredValue7 = recoveredValue5[recoveredValue6];
      switch ((int)(recoveredValue7)) {
         case 1: {
         com.spire.presentation.packages.sprpbg recoveredValue8 = (com.spire.presentation.packages.sprpbg)(arg0);
         looprecoveredValue9: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprpbg recoveredValue10 = (com.spire.presentation.packages.sprpbg)(recoveredValue8);
               recoveredValue8 = recoveredValue10;
               continue looprecoveredValue9;
            } else {
               int recoveredValue11 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
               ((com.spire.presentation.packages.sprpbg)(recoveredValue8)).spr_u2594__u224C_((int)(0), (int)(recoveredValue11));
               int recoveredValue12 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
               int recoveredValue13 = recoveredValue12;
               int recoveredValue14 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
               int recoveredValue15 = recoveredValue14;
               int recoveredValue16 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u246B_;
               int recoveredValue17 = recoveredValue16;
               int recoveredValue18 = (int)(recoveredValue0);
               int recoveredValue19 = (int)(recoveredValue1);
               int recoveredValue20 = (int)(recoveredValue0);
               looprecoveredValue21: while (true) {
                  if (recoveredValue20 >= recoveredValue17) {
                     int[] recoveredValue22 = com.spire.presentation.packages.sprduf.spr_u2031_;
                     int recoveredValue23 = ((com.spire.presentation.packages.sprpcg)(arg3)).ordinal();
                     int recoveredValue24 = recoveredValue22[recoveredValue23];
                     switch ((int)(recoveredValue24)) {
                        case 1: case 4: {
                        if (0 != 0) {
                           com.spire.presentation.packages.sprpbg recoveredValue25 = (com.spire.presentation.packages.sprpbg)(arg1);
                           looprecoveredValue26: while (true) {
                              if (0 != 0) {
                                 com.spire.presentation.packages.sprpbg recoveredValue27 = (com.spire.presentation.packages.sprpbg)(recoveredValue25);
                                 recoveredValue25 = recoveredValue27;
                                 continue looprecoveredValue26;
                              } else {
                                 int recoveredValue28 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u246B_;
                                 long recoveredValue29 = ((com.spire.presentation.packages.sprpbg)(recoveredValue25)).spr_u2534_((int)(recoveredValue28));
                                 long recoveredValue30 = recoveredValue29;
                                 int recoveredValue31 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2327_;
                                 int recoveredValue32 = recoveredValue31;
                                 long recoveredValue33 = (long)(recoveredValue30);
                                 int recoveredValue34 = (int)(recoveredValue19);
                                 int recoveredValue35 = (int)(recoveredValue19);
                                 looprecoveredValue36: while (true) {
                                    if (recoveredValue35 >= recoveredValue32) {
                                       com.spire.presentation.packages.sprpcg recoveredValue37 = com.spire.presentation.packages.sprpcg.spr_u203C_;
                                       joinrecoveredValue38: {
                                 if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue37))) {
                                          
                                          break joinrecoveredValue38;
                                       } else {
                                          int recoveredValue40 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u244A_;
                                          if (recoveredValue40 == 0) {
                                             
                                             break joinrecoveredValue38;
                                          } else {
                                             int recoveredValue42 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                                             int recoveredValue43 = (recoveredValue42 - 1);
                                             long recoveredValue44 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233B_;
                                             ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue43), (long)(recoveredValue44));
                                             
                                             break joinrecoveredValue38;
                                          }
                                       }
                                       }
                                       return;
                                    } else {
                                       long recoveredValue46 = (recoveredValue33 & 1L);
                                       long recoveredValue47 = -(recoveredValue46);
                                       ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue13), (long)(recoveredValue47));
                                       ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue15));
                                       int recoveredValue48 = recoveredValue34 + (1);
                                       long recoveredValue49 = (recoveredValue33 >>> 1);
                                       long recoveredValue50 = recoveredValue49;
                                       long recoveredValue51 = (long)(recoveredValue50);
                                       int recoveredValue52 = (int)(recoveredValue48);
                                       int recoveredValue53 = (int)(recoveredValue48);
                                       recoveredValue33 = recoveredValue51;
                                       recoveredValue34 = recoveredValue52;
                                       recoveredValue35 = recoveredValue53;
                                       continue looprecoveredValue36;
                                    }
                                 }
                              }
                           }
                        } else {
                           int recoveredValue54 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u246B_;
                           long recoveredValue55 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue54));
                           long recoveredValue56 = recoveredValue55;
                           int recoveredValue57 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2327_;
                           int recoveredValue58 = recoveredValue57;
                           long recoveredValue59 = (long)(recoveredValue56);
                           int recoveredValue60 = (int)(recoveredValue19);
                           int recoveredValue61 = (int)(recoveredValue19);
                           looprecoveredValue62: while (true) {
                              if (recoveredValue61 >= recoveredValue58) {
                                 com.spire.presentation.packages.sprpcg recoveredValue63 = com.spire.presentation.packages.sprpcg.spr_u203C_;
                                 joinrecoveredValue64: {
                           if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue63))) {
                                    
                                    break joinrecoveredValue64;
                                 } else {
                                    int recoveredValue66 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u244A_;
                                    if (recoveredValue66 == 0) {
                                       
                                       break joinrecoveredValue64;
                                    } else {
                                       int recoveredValue68 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                                       int recoveredValue69 = (recoveredValue68 - 1);
                                       long recoveredValue70 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233B_;
                                       ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue69), (long)(recoveredValue70));
                                       
                                       break joinrecoveredValue64;
                                    }
                                 }
                                 }
                                 return;
                              } else {
                                 long recoveredValue72 = (recoveredValue59 & 1L);
                                 long recoveredValue73 = -(recoveredValue72);
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue13), (long)(recoveredValue73));
                                 ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue15));
                                 int recoveredValue74 = recoveredValue60 + (1);
                                 long recoveredValue75 = (recoveredValue59 >>> 1);
                                 long recoveredValue76 = recoveredValue75;
                                 long recoveredValue77 = (long)(recoveredValue76);
                                 int recoveredValue78 = (int)(recoveredValue74);
                                 int recoveredValue79 = (int)(recoveredValue74);
                                 recoveredValue59 = recoveredValue77;
                                 recoveredValue60 = recoveredValue78;
                                 recoveredValue61 = recoveredValue79;
                                 continue looprecoveredValue62;
                              }
                           }
                        }
                        }
                        case 2: {
                        int recoveredValue80 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                        if (!(recoveredValue80 != 0)) {
                           return;
                        }
                        int recoveredValue81 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                        long recoveredValue82 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue81));
                        long recoveredValue83 = recoveredValue82;
                        int recoveredValue84 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                        int recoveredValue85 = recoveredValue84;
                        long recoveredValue86 = (long)(recoveredValue83);
                        int recoveredValue87 = (int)(recoveredValue19);
                        int recoveredValue88 = (int)(recoveredValue19);
                        looprecoveredValue89: while (true) {
                           if (recoveredValue88 >= recoveredValue85) {
                              com.spire.presentation.packages.sprpcg recoveredValue90 = com.spire.presentation.packages.sprpcg.spr_u203C_;
                              joinrecoveredValue91: {
                        if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue90))) {
                                 
                                 break joinrecoveredValue91;
                              } else {
                                 int recoveredValue93 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u244A_;
                                 if (recoveredValue93 == 0) {
                                    
                                    break joinrecoveredValue91;
                                 } else {
                                    int recoveredValue95 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                                    int recoveredValue96 = (recoveredValue95 - 1);
                                    long recoveredValue97 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233B_;
                                    ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue96), (long)(recoveredValue97));
                                    
                                    break joinrecoveredValue91;
                                 }
                              }
                              }
                              return;
                           } else {
                              long recoveredValue99 = (recoveredValue86 & 1L);
                              long recoveredValue100 = -(recoveredValue99);
                              ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue13), (long)(recoveredValue100));
                              ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue15));
                              int recoveredValue101 = recoveredValue87 + (1);
                              long recoveredValue102 = (recoveredValue86 >>> 1);
                              long recoveredValue103 = recoveredValue102;
                              long recoveredValue104 = (long)(recoveredValue103);
                              int recoveredValue105 = (int)(recoveredValue101);
                              int recoveredValue106 = (int)(recoveredValue101);
                              recoveredValue86 = recoveredValue104;
                              recoveredValue87 = recoveredValue105;
                              recoveredValue88 = recoveredValue106;
                              continue looprecoveredValue89;
                           }
                        }
                        }
                        case 3: {
                        int recoveredValue107 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2447_;
                        if (!(recoveredValue107 != 0)) {
                           return;
                        }
                        int recoveredValue108 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232C_;
                        long recoveredValue109 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue108));
                        long recoveredValue110 = recoveredValue109;
                        int recoveredValue111 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2447_;
                        int recoveredValue112 = recoveredValue111;
                        long recoveredValue113 = (long)(recoveredValue110);
                        int recoveredValue114 = (int)(recoveredValue19);
                        int recoveredValue115 = (int)(recoveredValue19);
                        looprecoveredValue116: while (true) {
                           if (recoveredValue115 >= recoveredValue112) {
                              com.spire.presentation.packages.sprpcg recoveredValue117 = com.spire.presentation.packages.sprpcg.spr_u203C_;
                              joinrecoveredValue118: {
                        if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue117))) {
                                 
                                 break joinrecoveredValue118;
                              } else {
                                 int recoveredValue120 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u244A_;
                                 if (recoveredValue120 == 0) {
                                    
                                    break joinrecoveredValue118;
                                 } else {
                                    int recoveredValue122 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                                    int recoveredValue123 = (recoveredValue122 - 1);
                                    long recoveredValue124 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233B_;
                                    ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue123), (long)(recoveredValue124));
                                    
                                    break joinrecoveredValue118;
                                 }
                              }
                              }
                              return;
                           } else {
                              long recoveredValue126 = (recoveredValue113 & 1L);
                              long recoveredValue127 = -(recoveredValue126);
                              ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue13), (long)(recoveredValue127));
                              ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue15));
                              int recoveredValue128 = recoveredValue114 + (1);
                              long recoveredValue129 = (recoveredValue113 >>> 1);
                              long recoveredValue130 = recoveredValue129;
                              long recoveredValue131 = (long)(recoveredValue130);
                              int recoveredValue132 = (int)(recoveredValue128);
                              int recoveredValue133 = (int)(recoveredValue128);
                              recoveredValue113 = recoveredValue131;
                              recoveredValue114 = recoveredValue132;
                              recoveredValue115 = recoveredValue133;
                              continue looprecoveredValue116;
                           }
                        }
                        }
                        default: {
                        java.lang.IllegalArgumentException recoveredValue137 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtrda.spr_u2156__u201C_((java.lang.String)(("\u0013 ,/6'>n3 *;.n<!(n,+9\u0003;:\n<5*/-."))))));
                        throw recoveredValue137;
                        }
                     }
                  } else {
                     long recoveredValue138 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue18));
                     long recoveredValue139 = recoveredValue138;
                     long recoveredValue140 = (long)(recoveredValue139);
                     int recoveredValue141 = (int)(recoveredValue19);
                     int recoveredValue142 = (int)(recoveredValue19);
                     looprecoveredValue143: while (true) {
                        if (recoveredValue142 >= 64) {
                           int recoveredValue144 = recoveredValue18 + (1);
                           int recoveredValue145 = 0;
                           int recoveredValue146 = (int)(recoveredValue144);
                           int recoveredValue147 = (int)(recoveredValue145);
                           int recoveredValue148 = (int)(recoveredValue144);
                           recoveredValue18 = recoveredValue146;
                           recoveredValue19 = recoveredValue147;
                           recoveredValue20 = recoveredValue148;
                           continue looprecoveredValue21;
                        } else {
                           long recoveredValue149 = (recoveredValue140 & 1L);
                           long recoveredValue150 = -(recoveredValue149);
                           ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue13), (long)(recoveredValue150));
                           ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue15));
                           int recoveredValue151 = recoveredValue141 + (1);
                           long recoveredValue152 = (recoveredValue140 >>> 1);
                           long recoveredValue153 = recoveredValue152;
                           long recoveredValue154 = (long)(recoveredValue153);
                           int recoveredValue155 = (int)(recoveredValue151);
                           int recoveredValue156 = (int)(recoveredValue151);
                           recoveredValue140 = recoveredValue154;
                           recoveredValue141 = recoveredValue155;
                           recoveredValue142 = recoveredValue156;
                           continue looprecoveredValue143;
                        }
                     }
                  }
               }
            }
         }
         }
         case 2: {
         int recoveredValue157 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u06E9_;
         ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2594__u224C_((int)(0), (int)(recoveredValue157));
         int recoveredValue158 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
         int recoveredValue159 = recoveredValue158;
         int recoveredValue160 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u06E9_;
         int recoveredValue161 = recoveredValue160;
         int recoveredValue162 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u06E9_;
         int recoveredValue163 = recoveredValue162;
         int recoveredValue164 = (int)(recoveredValue0);
         int recoveredValue165 = (int)(recoveredValue1);
         int recoveredValue166 = (int)(recoveredValue0);
         looprecoveredValue167: while (true) {
            if (recoveredValue166 >= recoveredValue159) {
               int[] recoveredValue168 = com.spire.presentation.packages.sprduf.spr_u2031_;
               int recoveredValue169 = ((com.spire.presentation.packages.sprpcg)(arg3)).ordinal();
               int recoveredValue170 = recoveredValue168[recoveredValue169];
               switch ((int)(recoveredValue170)) {
                  case 1: case 4: {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprpbg recoveredValue171 = (com.spire.presentation.packages.sprpbg)(arg1);
                     looprecoveredValue172: while (true) {
                        if (0 != 0) {
                           com.spire.presentation.packages.sprpbg recoveredValue173 = (com.spire.presentation.packages.sprpbg)(recoveredValue171);
                           recoveredValue171 = recoveredValue173;
                           continue looprecoveredValue172;
                        } else {
                           int recoveredValue174 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u246B_;
                           long recoveredValue175 = ((com.spire.presentation.packages.sprpbg)(recoveredValue171)).spr_u2534_((int)(recoveredValue174));
                           long recoveredValue176 = recoveredValue175;
                           int recoveredValue177 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2327_;
                           int recoveredValue178 = recoveredValue177;
                           long recoveredValue179 = (long)(recoveredValue176);
                           int recoveredValue180 = (int)(recoveredValue165);
                           int recoveredValue181 = (int)(recoveredValue165);
                           looprecoveredValue182: while (true) {
                              if (recoveredValue181 >= recoveredValue178) {
                                 com.spire.presentation.packages.sprpcg recoveredValue183 = com.spire.presentation.packages.sprpcg.spr_u203C_;
                                 joinrecoveredValue184: {
                           if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue183))) {
                                    
                                    break joinrecoveredValue184;
                                 } else {
                                    int recoveredValue186 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u244A_;
                                    if (recoveredValue186 == 0) {
                                       
                                       break joinrecoveredValue184;
                                    } else {
                                       int recoveredValue188 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                                       int recoveredValue189 = (recoveredValue188 - 1);
                                       long recoveredValue190 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233B_;
                                       ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue189), (long)(recoveredValue190));
                                       
                                       break joinrecoveredValue184;
                                    }
                                 }
                                 }
                                 return;
                              } else {
                                 long recoveredValue192 = (recoveredValue179 & 1L);
                                 long recoveredValue193 = -(recoveredValue192);
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue161), (long)(recoveredValue193));
                                 ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue163));
                                 int recoveredValue194 = recoveredValue180 + (1);
                                 long recoveredValue195 = (recoveredValue179 >>> 1);
                                 long recoveredValue196 = recoveredValue195;
                                 long recoveredValue197 = (long)(recoveredValue196);
                                 int recoveredValue198 = (int)(recoveredValue194);
                                 int recoveredValue199 = (int)(recoveredValue194);
                                 recoveredValue179 = recoveredValue197;
                                 recoveredValue180 = recoveredValue198;
                                 recoveredValue181 = recoveredValue199;
                                 continue looprecoveredValue182;
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue200 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u246B_;
                     long recoveredValue201 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue200));
                     long recoveredValue202 = recoveredValue201;
                     int recoveredValue203 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2327_;
                     int recoveredValue204 = recoveredValue203;
                     long recoveredValue205 = (long)(recoveredValue202);
                     int recoveredValue206 = (int)(recoveredValue165);
                     int recoveredValue207 = (int)(recoveredValue165);
                     looprecoveredValue208: while (true) {
                        if (recoveredValue207 >= recoveredValue204) {
                           com.spire.presentation.packages.sprpcg recoveredValue209 = com.spire.presentation.packages.sprpcg.spr_u203C_;
                           joinrecoveredValue210: {
                     if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue209))) {
                              
                              break joinrecoveredValue210;
                           } else {
                              int recoveredValue212 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u244A_;
                              if (recoveredValue212 == 0) {
                                 
                                 break joinrecoveredValue210;
                              } else {
                                 int recoveredValue214 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                                 int recoveredValue215 = (recoveredValue214 - 1);
                                 long recoveredValue216 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233B_;
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue215), (long)(recoveredValue216));
                                 
                                 break joinrecoveredValue210;
                              }
                           }
                           }
                           return;
                        } else {
                           long recoveredValue218 = (recoveredValue205 & 1L);
                           long recoveredValue219 = -(recoveredValue218);
                           ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue161), (long)(recoveredValue219));
                           ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue163));
                           int recoveredValue220 = recoveredValue206 + (1);
                           long recoveredValue221 = (recoveredValue205 >>> 1);
                           long recoveredValue222 = recoveredValue221;
                           long recoveredValue223 = (long)(recoveredValue222);
                           int recoveredValue224 = (int)(recoveredValue220);
                           int recoveredValue225 = (int)(recoveredValue220);
                           recoveredValue205 = recoveredValue223;
                           recoveredValue206 = recoveredValue224;
                           recoveredValue207 = recoveredValue225;
                           continue looprecoveredValue208;
                        }
                     }
                  }
                  }
                  case 2: {
                  int recoveredValue226 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                  if (!(recoveredValue226 != 0)) {
                     return;
                  }
                  int recoveredValue227 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                  long recoveredValue228 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue227));
                  long recoveredValue229 = recoveredValue228;
                  int recoveredValue230 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                  int recoveredValue231 = recoveredValue230;
                  long recoveredValue232 = (long)(recoveredValue229);
                  int recoveredValue233 = (int)(recoveredValue165);
                  int recoveredValue234 = (int)(recoveredValue165);
                  looprecoveredValue235: while (true) {
                     if (recoveredValue234 >= recoveredValue231) {
                        com.spire.presentation.packages.sprpcg recoveredValue236 = com.spire.presentation.packages.sprpcg.spr_u203C_;
                        joinrecoveredValue237: {
                  if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue236))) {
                           
                           break joinrecoveredValue237;
                        } else {
                           int recoveredValue239 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u244A_;
                           if (recoveredValue239 == 0) {
                              
                              break joinrecoveredValue237;
                           } else {
                              int recoveredValue241 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                              int recoveredValue242 = (recoveredValue241 - 1);
                              long recoveredValue243 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233B_;
                              ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue242), (long)(recoveredValue243));
                              
                              break joinrecoveredValue237;
                           }
                        }
                        }
                        return;
                     } else {
                        long recoveredValue245 = (recoveredValue232 & 1L);
                        long recoveredValue246 = -(recoveredValue245);
                        ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue161), (long)(recoveredValue246));
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue163));
                        int recoveredValue247 = recoveredValue233 + (1);
                        long recoveredValue248 = (recoveredValue232 >>> 1);
                        long recoveredValue249 = recoveredValue248;
                        long recoveredValue250 = (long)(recoveredValue249);
                        int recoveredValue251 = (int)(recoveredValue247);
                        int recoveredValue252 = (int)(recoveredValue247);
                        recoveredValue232 = recoveredValue250;
                        recoveredValue233 = recoveredValue251;
                        recoveredValue234 = recoveredValue252;
                        continue looprecoveredValue235;
                     }
                  }
                  }
                  case 3: {
                  int recoveredValue253 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2447_;
                  if (!(recoveredValue253 != 0)) {
                     return;
                  }
                  int recoveredValue254 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232C_;
                  long recoveredValue255 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue254));
                  long recoveredValue256 = recoveredValue255;
                  int recoveredValue257 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2447_;
                  int recoveredValue258 = recoveredValue257;
                  long recoveredValue259 = (long)(recoveredValue256);
                  int recoveredValue260 = (int)(recoveredValue165);
                  int recoveredValue261 = (int)(recoveredValue165);
                  looprecoveredValue262: while (true) {
                     if (recoveredValue261 >= recoveredValue258) {
                        com.spire.presentation.packages.sprpcg recoveredValue263 = com.spire.presentation.packages.sprpcg.spr_u203C_;
                        joinrecoveredValue264: {
                  if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue263))) {
                           
                           break joinrecoveredValue264;
                        } else {
                           int recoveredValue266 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u244A_;
                           if (recoveredValue266 == 0) {
                              
                              break joinrecoveredValue264;
                           } else {
                              int recoveredValue268 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                              int recoveredValue269 = (recoveredValue268 - 1);
                              long recoveredValue270 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233B_;
                              ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue269), (long)(recoveredValue270));
                              
                              break joinrecoveredValue264;
                           }
                        }
                        }
                        return;
                     } else {
                        long recoveredValue272 = (recoveredValue259 & 1L);
                        long recoveredValue273 = -(recoveredValue272);
                        ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue161), (long)(recoveredValue273));
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue163));
                        int recoveredValue274 = recoveredValue260 + (1);
                        long recoveredValue275 = (recoveredValue259 >>> 1);
                        long recoveredValue276 = recoveredValue275;
                        long recoveredValue277 = (long)(recoveredValue276);
                        int recoveredValue278 = (int)(recoveredValue274);
                        int recoveredValue279 = (int)(recoveredValue274);
                        recoveredValue259 = recoveredValue277;
                        recoveredValue260 = recoveredValue278;
                        recoveredValue261 = recoveredValue279;
                        continue looprecoveredValue262;
                     }
                  }
                  }
                  default: {
                  java.lang.IllegalArgumentException recoveredValue283 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtrda.spr_u2156__u201C_((java.lang.String)(("\u0013 ,/6'>n3 *;.n<!(n,+9\u0003;:\n<5*/-."))))));
                  throw recoveredValue283;
                  }
               }
            } else {
               long recoveredValue284 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue164));
               long recoveredValue285 = recoveredValue284;
               long recoveredValue286 = (long)(recoveredValue285);
               int recoveredValue287 = (int)(recoveredValue165);
               int recoveredValue288 = (int)(recoveredValue165);
               looprecoveredValue289: while (true) {
                  if (recoveredValue288 >= 64) {
                     int recoveredValue290 = recoveredValue164 + (1);
                     int recoveredValue291 = 0;
                     int recoveredValue292 = (int)(recoveredValue290);
                     int recoveredValue293 = (int)(recoveredValue291);
                     int recoveredValue294 = (int)(recoveredValue290);
                     recoveredValue164 = recoveredValue292;
                     recoveredValue165 = recoveredValue293;
                     recoveredValue166 = recoveredValue294;
                     continue looprecoveredValue167;
                  } else {
                     long recoveredValue295 = (recoveredValue286 & 1L);
                     long recoveredValue296 = -(recoveredValue295);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue161), (long)(recoveredValue296));
                     ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue163));
                     int recoveredValue297 = recoveredValue287 + (1);
                     long recoveredValue298 = (recoveredValue286 >>> 1);
                     long recoveredValue299 = recoveredValue298;
                     long recoveredValue300 = (long)(recoveredValue299);
                     int recoveredValue301 = (int)(recoveredValue297);
                     int recoveredValue302 = (int)(recoveredValue297);
                     recoveredValue286 = recoveredValue300;
                     recoveredValue287 = recoveredValue301;
                     recoveredValue288 = recoveredValue302;
                     continue looprecoveredValue289;
                  }
               }
            }
         }
         }
         case 3: {
         int recoveredValue303 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
         ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2594__u224C_((int)(0), (int)(recoveredValue303));
         int recoveredValue304 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
         int recoveredValue305 = recoveredValue304;
         int recoveredValue306 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
         int recoveredValue307 = recoveredValue306;
         int recoveredValue308 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232C_;
         int recoveredValue309 = recoveredValue308;
         int recoveredValue310 = (int)(recoveredValue0);
         int recoveredValue311 = (int)(recoveredValue1);
         int recoveredValue312 = (int)(recoveredValue0);
         looprecoveredValue313: while (true) {
            if (recoveredValue312 >= recoveredValue309) {
               int[] recoveredValue314 = com.spire.presentation.packages.sprduf.spr_u2031_;
               int recoveredValue315 = ((com.spire.presentation.packages.sprpcg)(arg3)).ordinal();
               int recoveredValue316 = recoveredValue314[recoveredValue315];
               switch ((int)(recoveredValue316)) {
                  case 1: case 4: {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprpbg recoveredValue317 = (com.spire.presentation.packages.sprpbg)(arg1);
                     looprecoveredValue318: while (true) {
                        if (0 != 0) {
                           com.spire.presentation.packages.sprpbg recoveredValue319 = (com.spire.presentation.packages.sprpbg)(recoveredValue317);
                           recoveredValue317 = recoveredValue319;
                           continue looprecoveredValue318;
                        } else {
                           int recoveredValue320 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u246B_;
                           long recoveredValue321 = ((com.spire.presentation.packages.sprpbg)(recoveredValue317)).spr_u2534_((int)(recoveredValue320));
                           long recoveredValue322 = recoveredValue321;
                           int recoveredValue323 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2327_;
                           int recoveredValue324 = recoveredValue323;
                           long recoveredValue325 = (long)(recoveredValue322);
                           int recoveredValue326 = (int)(recoveredValue311);
                           int recoveredValue327 = (int)(recoveredValue311);
                           looprecoveredValue328: while (true) {
                              if (recoveredValue327 >= recoveredValue324) {
                                 com.spire.presentation.packages.sprpcg recoveredValue329 = com.spire.presentation.packages.sprpcg.spr_u203C_;
                                 joinrecoveredValue330: {
                           if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue329))) {
                                    
                                    break joinrecoveredValue330;
                                 } else {
                                    int recoveredValue332 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u244A_;
                                    if (recoveredValue332 == 0) {
                                       
                                       break joinrecoveredValue330;
                                    } else {
                                       int recoveredValue334 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                                       int recoveredValue335 = (recoveredValue334 - 1);
                                       long recoveredValue336 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233B_;
                                       ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue335), (long)(recoveredValue336));
                                       
                                       break joinrecoveredValue330;
                                    }
                                 }
                                 }
                                 return;
                              } else {
                                 long recoveredValue338 = (recoveredValue325 & 1L);
                                 long recoveredValue339 = -(recoveredValue338);
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue305), (long)(recoveredValue339));
                                 ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue307));
                                 int recoveredValue340 = recoveredValue326 + (1);
                                 long recoveredValue341 = (recoveredValue325 >>> 1);
                                 long recoveredValue342 = recoveredValue341;
                                 long recoveredValue343 = (long)(recoveredValue342);
                                 int recoveredValue344 = (int)(recoveredValue340);
                                 int recoveredValue345 = (int)(recoveredValue340);
                                 recoveredValue325 = recoveredValue343;
                                 recoveredValue326 = recoveredValue344;
                                 recoveredValue327 = recoveredValue345;
                                 continue looprecoveredValue328;
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue346 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u246B_;
                     long recoveredValue347 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue346));
                     long recoveredValue348 = recoveredValue347;
                     int recoveredValue349 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2327_;
                     int recoveredValue350 = recoveredValue349;
                     long recoveredValue351 = (long)(recoveredValue348);
                     int recoveredValue352 = (int)(recoveredValue311);
                     int recoveredValue353 = (int)(recoveredValue311);
                     looprecoveredValue354: while (true) {
                        if (recoveredValue353 >= recoveredValue350) {
                           com.spire.presentation.packages.sprpcg recoveredValue355 = com.spire.presentation.packages.sprpcg.spr_u203C_;
                           joinrecoveredValue356: {
                     if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue355))) {
                              
                              break joinrecoveredValue356;
                           } else {
                              int recoveredValue358 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u244A_;
                              if (recoveredValue358 == 0) {
                                 
                                 break joinrecoveredValue356;
                              } else {
                                 int recoveredValue360 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                                 int recoveredValue361 = (recoveredValue360 - 1);
                                 long recoveredValue362 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233B_;
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue361), (long)(recoveredValue362));
                                 
                                 break joinrecoveredValue356;
                              }
                           }
                           }
                           return;
                        } else {
                           long recoveredValue364 = (recoveredValue351 & 1L);
                           long recoveredValue365 = -(recoveredValue364);
                           ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue305), (long)(recoveredValue365));
                           ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue307));
                           int recoveredValue366 = recoveredValue352 + (1);
                           long recoveredValue367 = (recoveredValue351 >>> 1);
                           long recoveredValue368 = recoveredValue367;
                           long recoveredValue369 = (long)(recoveredValue368);
                           int recoveredValue370 = (int)(recoveredValue366);
                           int recoveredValue371 = (int)(recoveredValue366);
                           recoveredValue351 = recoveredValue369;
                           recoveredValue352 = recoveredValue370;
                           recoveredValue353 = recoveredValue371;
                           continue looprecoveredValue354;
                        }
                     }
                  }
                  }
                  case 2: {
                  int recoveredValue372 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                  if (!(recoveredValue372 != 0)) {
                     return;
                  }
                  int recoveredValue373 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                  long recoveredValue374 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue373));
                  long recoveredValue375 = recoveredValue374;
                  int recoveredValue376 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                  int recoveredValue377 = recoveredValue376;
                  long recoveredValue378 = (long)(recoveredValue375);
                  int recoveredValue379 = (int)(recoveredValue311);
                  int recoveredValue380 = (int)(recoveredValue311);
                  looprecoveredValue381: while (true) {
                     if (recoveredValue380 >= recoveredValue377) {
                        com.spire.presentation.packages.sprpcg recoveredValue382 = com.spire.presentation.packages.sprpcg.spr_u203C_;
                        joinrecoveredValue383: {
                  if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue382))) {
                           
                           break joinrecoveredValue383;
                        } else {
                           int recoveredValue385 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u244A_;
                           if (recoveredValue385 == 0) {
                              
                              break joinrecoveredValue383;
                           } else {
                              int recoveredValue387 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                              int recoveredValue388 = (recoveredValue387 - 1);
                              long recoveredValue389 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233B_;
                              ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue388), (long)(recoveredValue389));
                              
                              break joinrecoveredValue383;
                           }
                        }
                        }
                        return;
                     } else {
                        long recoveredValue391 = (recoveredValue378 & 1L);
                        long recoveredValue392 = -(recoveredValue391);
                        ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue305), (long)(recoveredValue392));
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue307));
                        int recoveredValue393 = recoveredValue379 + (1);
                        long recoveredValue394 = (recoveredValue378 >>> 1);
                        long recoveredValue395 = recoveredValue394;
                        long recoveredValue396 = (long)(recoveredValue395);
                        int recoveredValue397 = (int)(recoveredValue393);
                        int recoveredValue398 = (int)(recoveredValue393);
                        recoveredValue378 = recoveredValue396;
                        recoveredValue379 = recoveredValue397;
                        recoveredValue380 = recoveredValue398;
                        continue looprecoveredValue381;
                     }
                  }
                  }
                  case 3: {
                  int recoveredValue399 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2447_;
                  if (!(recoveredValue399 != 0)) {
                     return;
                  }
                  int recoveredValue400 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232C_;
                  long recoveredValue401 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue400));
                  long recoveredValue402 = recoveredValue401;
                  int recoveredValue403 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2447_;
                  int recoveredValue404 = recoveredValue403;
                  long recoveredValue405 = (long)(recoveredValue402);
                  int recoveredValue406 = (int)(recoveredValue311);
                  int recoveredValue407 = (int)(recoveredValue311);
                  looprecoveredValue408: while (true) {
                     if (recoveredValue407 >= recoveredValue404) {
                        com.spire.presentation.packages.sprpcg recoveredValue409 = com.spire.presentation.packages.sprpcg.spr_u203C_;
                        joinrecoveredValue410: {
                  if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue409))) {
                           
                           break joinrecoveredValue410;
                        } else {
                           int recoveredValue412 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u244A_;
                           if (recoveredValue412 == 0) {
                              
                              break joinrecoveredValue410;
                           } else {
                              int recoveredValue414 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                              int recoveredValue415 = (recoveredValue414 - 1);
                              long recoveredValue416 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233B_;
                              ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue415), (long)(recoveredValue416));
                              
                              break joinrecoveredValue410;
                           }
                        }
                        }
                        return;
                     } else {
                        long recoveredValue418 = (recoveredValue405 & 1L);
                        long recoveredValue419 = -(recoveredValue418);
                        ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue305), (long)(recoveredValue419));
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue307));
                        int recoveredValue420 = recoveredValue406 + (1);
                        long recoveredValue421 = (recoveredValue405 >>> 1);
                        long recoveredValue422 = recoveredValue421;
                        long recoveredValue423 = (long)(recoveredValue422);
                        int recoveredValue424 = (int)(recoveredValue420);
                        int recoveredValue425 = (int)(recoveredValue420);
                        recoveredValue405 = recoveredValue423;
                        recoveredValue406 = recoveredValue424;
                        recoveredValue407 = recoveredValue425;
                        continue looprecoveredValue408;
                     }
                  }
                  }
                  default: {
                  java.lang.IllegalArgumentException recoveredValue429 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtrda.spr_u2156__u201C_((java.lang.String)(("\u0013 ,/6'>n3 *;.n<!(n,+9\u0003;:\n<5*/-."))))));
                  throw recoveredValue429;
                  }
               }
            } else {
               long recoveredValue430 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue310));
               long recoveredValue431 = recoveredValue430;
               long recoveredValue432 = (long)(recoveredValue431);
               int recoveredValue433 = (int)(recoveredValue311);
               int recoveredValue434 = (int)(recoveredValue311);
               looprecoveredValue435: while (true) {
                  if (recoveredValue434 >= 64) {
                     int recoveredValue436 = recoveredValue310 + (1);
                     int recoveredValue437 = 0;
                     int recoveredValue438 = (int)(recoveredValue436);
                     int recoveredValue439 = (int)(recoveredValue437);
                     int recoveredValue440 = (int)(recoveredValue436);
                     recoveredValue310 = recoveredValue438;
                     recoveredValue311 = recoveredValue439;
                     recoveredValue312 = recoveredValue440;
                     continue looprecoveredValue313;
                  } else {
                     long recoveredValue441 = (recoveredValue432 & 1L);
                     long recoveredValue442 = -(recoveredValue441);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue305), (long)(recoveredValue442));
                     ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue307));
                     int recoveredValue443 = recoveredValue433 + (1);
                     long recoveredValue444 = (recoveredValue432 >>> 1);
                     long recoveredValue445 = recoveredValue444;
                     long recoveredValue446 = (long)(recoveredValue445);
                     int recoveredValue447 = (int)(recoveredValue443);
                     int recoveredValue448 = (int)(recoveredValue443);
                     recoveredValue432 = recoveredValue446;
                     recoveredValue433 = recoveredValue447;
                     recoveredValue434 = recoveredValue448;
                     continue looprecoveredValue435;
                  }
               }
            }
         }
         }
         case 4: {
         int recoveredValue449 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
         ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2594__u224C_((int)(0), (int)(recoveredValue449));
         int recoveredValue450 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u246B_;
         int recoveredValue451 = recoveredValue450;
         int recoveredValue452 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
         int recoveredValue453 = recoveredValue452;
         int recoveredValue454 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
         int recoveredValue455 = recoveredValue454;
         int recoveredValue456 = (int)(recoveredValue0);
         int recoveredValue457 = (int)(recoveredValue1);
         int recoveredValue458 = (int)(recoveredValue0);
         looprecoveredValue459: while (true) {
            if (recoveredValue458 >= recoveredValue451) {
               int[] recoveredValue460 = com.spire.presentation.packages.sprduf.spr_u2031_;
               int recoveredValue461 = ((com.spire.presentation.packages.sprpcg)(arg3)).ordinal();
               int recoveredValue462 = recoveredValue460[recoveredValue461];
               switch ((int)(recoveredValue462)) {
                  case 1: case 4: {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprpbg recoveredValue463 = (com.spire.presentation.packages.sprpbg)(arg1);
                     looprecoveredValue464: while (true) {
                        if (0 != 0) {
                           com.spire.presentation.packages.sprpbg recoveredValue465 = (com.spire.presentation.packages.sprpbg)(recoveredValue463);
                           recoveredValue463 = recoveredValue465;
                           continue looprecoveredValue464;
                        } else {
                           int recoveredValue466 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u246B_;
                           long recoveredValue467 = ((com.spire.presentation.packages.sprpbg)(recoveredValue463)).spr_u2534_((int)(recoveredValue466));
                           long recoveredValue468 = recoveredValue467;
                           int recoveredValue469 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2327_;
                           int recoveredValue470 = recoveredValue469;
                           long recoveredValue471 = (long)(recoveredValue468);
                           int recoveredValue472 = (int)(recoveredValue457);
                           int recoveredValue473 = (int)(recoveredValue457);
                           looprecoveredValue474: while (true) {
                              if (recoveredValue473 >= recoveredValue470) {
                                 com.spire.presentation.packages.sprpcg recoveredValue475 = com.spire.presentation.packages.sprpcg.spr_u203C_;
                                 joinrecoveredValue476: {
                           if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue475))) {
                                    
                                    break joinrecoveredValue476;
                                 } else {
                                    int recoveredValue478 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u244A_;
                                    if (recoveredValue478 == 0) {
                                       
                                       break joinrecoveredValue476;
                                    } else {
                                       int recoveredValue480 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                                       int recoveredValue481 = (recoveredValue480 - 1);
                                       long recoveredValue482 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233B_;
                                       ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue481), (long)(recoveredValue482));
                                       
                                       break joinrecoveredValue476;
                                    }
                                 }
                                 }
                                 return;
                              } else {
                                 long recoveredValue484 = (recoveredValue471 & 1L);
                                 long recoveredValue485 = -(recoveredValue484);
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue453), (long)(recoveredValue485));
                                 ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue455));
                                 int recoveredValue486 = recoveredValue472 + (1);
                                 long recoveredValue487 = (recoveredValue471 >>> 1);
                                 long recoveredValue488 = recoveredValue487;
                                 long recoveredValue489 = (long)(recoveredValue488);
                                 int recoveredValue490 = (int)(recoveredValue486);
                                 int recoveredValue491 = (int)(recoveredValue486);
                                 recoveredValue471 = recoveredValue489;
                                 recoveredValue472 = recoveredValue490;
                                 recoveredValue473 = recoveredValue491;
                                 continue looprecoveredValue474;
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue492 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u246B_;
                     long recoveredValue493 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue492));
                     long recoveredValue494 = recoveredValue493;
                     int recoveredValue495 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2327_;
                     int recoveredValue496 = recoveredValue495;
                     long recoveredValue497 = (long)(recoveredValue494);
                     int recoveredValue498 = (int)(recoveredValue457);
                     int recoveredValue499 = (int)(recoveredValue457);
                     looprecoveredValue500: while (true) {
                        if (recoveredValue499 >= recoveredValue496) {
                           com.spire.presentation.packages.sprpcg recoveredValue501 = com.spire.presentation.packages.sprpcg.spr_u203C_;
                           joinrecoveredValue502: {
                     if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue501))) {
                              
                              break joinrecoveredValue502;
                           } else {
                              int recoveredValue504 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u244A_;
                              if (recoveredValue504 == 0) {
                                 
                                 break joinrecoveredValue502;
                              } else {
                                 int recoveredValue506 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                                 int recoveredValue507 = (recoveredValue506 - 1);
                                 long recoveredValue508 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233B_;
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue507), (long)(recoveredValue508));
                                 
                                 break joinrecoveredValue502;
                              }
                           }
                           }
                           return;
                        } else {
                           long recoveredValue510 = (recoveredValue497 & 1L);
                           long recoveredValue511 = -(recoveredValue510);
                           ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue453), (long)(recoveredValue511));
                           ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue455));
                           int recoveredValue512 = recoveredValue498 + (1);
                           long recoveredValue513 = (recoveredValue497 >>> 1);
                           long recoveredValue514 = recoveredValue513;
                           long recoveredValue515 = (long)(recoveredValue514);
                           int recoveredValue516 = (int)(recoveredValue512);
                           int recoveredValue517 = (int)(recoveredValue512);
                           recoveredValue497 = recoveredValue515;
                           recoveredValue498 = recoveredValue516;
                           recoveredValue499 = recoveredValue517;
                           continue looprecoveredValue500;
                        }
                     }
                  }
                  }
                  case 2: {
                  int recoveredValue518 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                  if (!(recoveredValue518 != 0)) {
                     return;
                  }
                  int recoveredValue519 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                  long recoveredValue520 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue519));
                  long recoveredValue521 = recoveredValue520;
                  int recoveredValue522 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                  int recoveredValue523 = recoveredValue522;
                  long recoveredValue524 = (long)(recoveredValue521);
                  int recoveredValue525 = (int)(recoveredValue457);
                  int recoveredValue526 = (int)(recoveredValue457);
                  looprecoveredValue527: while (true) {
                     if (recoveredValue526 >= recoveredValue523) {
                        com.spire.presentation.packages.sprpcg recoveredValue528 = com.spire.presentation.packages.sprpcg.spr_u203C_;
                        joinrecoveredValue529: {
                  if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue528))) {
                           
                           break joinrecoveredValue529;
                        } else {
                           int recoveredValue531 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u244A_;
                           if (recoveredValue531 == 0) {
                              
                              break joinrecoveredValue529;
                           } else {
                              int recoveredValue533 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                              int recoveredValue534 = (recoveredValue533 - 1);
                              long recoveredValue535 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233B_;
                              ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue534), (long)(recoveredValue535));
                              
                              break joinrecoveredValue529;
                           }
                        }
                        }
                        return;
                     } else {
                        long recoveredValue537 = (recoveredValue524 & 1L);
                        long recoveredValue538 = -(recoveredValue537);
                        ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue453), (long)(recoveredValue538));
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue455));
                        int recoveredValue539 = recoveredValue525 + (1);
                        long recoveredValue540 = (recoveredValue524 >>> 1);
                        long recoveredValue541 = recoveredValue540;
                        long recoveredValue542 = (long)(recoveredValue541);
                        int recoveredValue543 = (int)(recoveredValue539);
                        int recoveredValue544 = (int)(recoveredValue539);
                        recoveredValue524 = recoveredValue542;
                        recoveredValue525 = recoveredValue543;
                        recoveredValue526 = recoveredValue544;
                        continue looprecoveredValue527;
                     }
                  }
                  }
                  case 3: {
                  int recoveredValue545 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2447_;
                  if (!(recoveredValue545 != 0)) {
                     return;
                  }
                  int recoveredValue546 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232C_;
                  long recoveredValue547 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue546));
                  long recoveredValue548 = recoveredValue547;
                  int recoveredValue549 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2447_;
                  int recoveredValue550 = recoveredValue549;
                  long recoveredValue551 = (long)(recoveredValue548);
                  int recoveredValue552 = (int)(recoveredValue457);
                  int recoveredValue553 = (int)(recoveredValue457);
                  looprecoveredValue554: while (true) {
                     if (recoveredValue553 >= recoveredValue550) {
                        com.spire.presentation.packages.sprpcg recoveredValue555 = com.spire.presentation.packages.sprpcg.spr_u203C_;
                        joinrecoveredValue556: {
                  if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue555))) {
                           
                           break joinrecoveredValue556;
                        } else {
                           int recoveredValue558 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u244A_;
                           if (recoveredValue558 == 0) {
                              
                              break joinrecoveredValue556;
                           } else {
                              int recoveredValue560 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                              int recoveredValue561 = (recoveredValue560 - 1);
                              long recoveredValue562 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233B_;
                              ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue561), (long)(recoveredValue562));
                              
                              break joinrecoveredValue556;
                           }
                        }
                        }
                        return;
                     } else {
                        long recoveredValue564 = (recoveredValue551 & 1L);
                        long recoveredValue565 = -(recoveredValue564);
                        ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue453), (long)(recoveredValue565));
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue455));
                        int recoveredValue566 = recoveredValue552 + (1);
                        long recoveredValue567 = (recoveredValue551 >>> 1);
                        long recoveredValue568 = recoveredValue567;
                        long recoveredValue569 = (long)(recoveredValue568);
                        int recoveredValue570 = (int)(recoveredValue566);
                        int recoveredValue571 = (int)(recoveredValue566);
                        recoveredValue551 = recoveredValue569;
                        recoveredValue552 = recoveredValue570;
                        recoveredValue553 = recoveredValue571;
                        continue looprecoveredValue554;
                     }
                  }
                  }
                  default: {
                  java.lang.IllegalArgumentException recoveredValue575 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtrda.spr_u2156__u201C_((java.lang.String)(("\u0013 ,/6'>n3 *;.n<!(n,+9\u0003;:\n<5*/-."))))));
                  throw recoveredValue575;
                  }
               }
            } else {
               long recoveredValue576 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue456));
               long recoveredValue577 = recoveredValue576;
               long recoveredValue578 = (long)(recoveredValue577);
               int recoveredValue579 = (int)(recoveredValue457);
               int recoveredValue580 = (int)(recoveredValue457);
               looprecoveredValue581: while (true) {
                  if (recoveredValue580 >= 64) {
                     int recoveredValue582 = recoveredValue456 + (1);
                     int recoveredValue583 = 0;
                     int recoveredValue584 = (int)(recoveredValue582);
                     int recoveredValue585 = (int)(recoveredValue583);
                     int recoveredValue586 = (int)(recoveredValue582);
                     recoveredValue456 = recoveredValue584;
                     recoveredValue457 = recoveredValue585;
                     recoveredValue458 = recoveredValue586;
                     continue looprecoveredValue459;
                  } else {
                     long recoveredValue587 = (recoveredValue578 & 1L);
                     long recoveredValue588 = -(recoveredValue587);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue4), (int)(recoveredValue453), (long)(recoveredValue588));
                     ((com.spire.presentation.packages.sprpbg)(recoveredValue4)).spr_u25CF__u224C_((int)(recoveredValue455));
                     int recoveredValue589 = recoveredValue579 + (1);
                     long recoveredValue590 = (recoveredValue578 >>> 1);
                     long recoveredValue591 = recoveredValue590;
                     long recoveredValue592 = (long)(recoveredValue591);
                     int recoveredValue593 = (int)(recoveredValue589);
                     int recoveredValue594 = (int)(recoveredValue589);
                     recoveredValue578 = recoveredValue592;
                     recoveredValue579 = recoveredValue593;
                     recoveredValue580 = recoveredValue594;
                     continue looprecoveredValue581;
                  }
               }
            }
         }
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue598 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprvco.spr_u2156__u201C_((java.lang.String)(("\u0019\u0005&\n<\u00024K9\u0005 \u001e$K6\u0004\"K&\u000e3&1\u001f\u0000\u0019?\u000f%\b$"))))));
         throw recoveredValue598;
         }
      }
   }


      public void spr_u2243__u224C_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprpbg arg1, int arg2, com.spire.presentation.packages.sprpbg arg3) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u250D__uFEFF__u2014_();
      int recoveredValue1 = recoveredValue0;
      ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u25CF__u224C_((int)(arg2));
      com.spire.presentation.packages.sprpeg recoveredValue2 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222E_;
      com.spire.presentation.packages.sprpbg recoveredValue3 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232D_;
      ((com.spire.presentation.packages.sprpeg)(recoveredValue2)).spr_u224B__u2247_((com.spire.presentation.packages.sprpbg)(recoveredValue3), (com.spire.presentation.packages.sprpbg)(arg1), (com.spire.presentation.packages.sprpbg)(arg3));
      ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2531__u224C_((int)(recoveredValue1));
      com.spire.presentation.packages.sprpbg recoveredValue4 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232D_;
      this.spr_u246B__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (int)(0), (com.spire.presentation.packages.sprpbg)(recoveredValue4));
      return;
   }


   public void spr_u253B__u224C_/* $VF was: spr┻≌ */(byte[] abyte, sprvvf sprvvf) {
      int i1 = 0;
      sprvvf.spr_u2544__u224C_/* $VF was: spr╄≌ */(this.spr_u2506_);
      sprvvf sprvvfx = new sprvvf(sprvvf);
      int j1 = this.spr_u00AC_ >>> 3;

      int i;
      for (int l2 = i = 0; l2 < this.spr_u21A0_; l2 = ++i) {
         l2 = 0;
         sprvvfx.spr_u233E__u224C_/* $VF was: spr⌾≌ */(sprvvf);

         for (int j = 0; l2 < j1; l2 = j) {
            int l = sprvvfx.spr_u2020__u21A1_/* $VF was: spr†↡ */() >>> i & 1;
            sprvvfx.spr_u2544__u224C_/* $VF was: spr╄≌ */(this.spr_u2326_);

            int k;
            for (int i2 = k = 1; i2 < 8; i2 = k) {
               l ^= (sprvvfx.spr_u2020__u21A1_/* $VF was: spr†↡ */() >>> i & 1) << k;
               k++;
               sprvvfx.spr_u2544__u224C_/* $VF was: spr╄≌ */(this.spr_u2326_);
            }

            int i3 = i1;
            byte b1 = (byte)l;
            i1++;
            j++;
            abyte[i3] = b1;
         }

         if (this.spr_u2042_ != 0) {
            long k1 = sprvvfx.spr_u2585__u224C_/* $VF was: spr▅≌ */() >>> i & 1L;
            sprvvfx.spr_u2544__u224C_/* $VF was: spr╄≌ */(this.spr_u2326_);

            int l1;
            for (int j2 = l1 = 1; j2 < this.spr_u2042_; j2 = l1) {
               k1 ^= (sprvvfx.spr_u2585__u224C_/* $VF was: spr▅≌ */() >>> i & 1L) << l1;
               l1++;
               sprvvfx.spr_u2544__u224C_/* $VF was: spr╄≌ */(this.spr_u2326_);
            }

            int k2 = i1;
            byte b0 = (byte)k1;
            i1++;
            abyte[k2] = b0;
         }
      }
   }

   public void spr_u2556__u224C_/* $VF was: spr╖≌ */(byte[] abyte, sprpbg sprpbg) {
      byte[] abyte1 = sprpbg.spr_u2578__u224C_/* $VF was: spr╸≌ */(sprpbg.spr_u2031__u2013_/* $VF was: spr‱– */() << 3);
      System.arraycopy(abyte1, 0, abyte, 0, this.spr_u2505_);
      int k = this.spr_u2449_;
      int l1 = (this.spr_u06E9_ << 3) + (this.spr_u2506_ & 7);

      int i;
      for (int i4 = i = 1; i4 < this.spr_u2511_; i4 = i) {
         int j1;
         label40: {
            j1 = Math.min(this.spr_u201D_ + this.spr_u222F_, 8 - (k & 7) & 7);
            if ((k & 7) != 0) {
               if (this.spr_u21A0_ != 0) {
                  abyte[k >>> 3] = (byte)(abyte[k >>> 3] ^ (abyte1[l1] & 255) >>> this.spr_u21A0_ << (k & 7));
                  int k1;
                  if ((k1 = j1 - this.spr_u21C6_) >= 0) {
                     l1++;
                  }

                  if (k1 > 0) {
                     k += this.spr_u21C6_;
                     abyte[k >>> 3] = (byte)(abyte[k >>> 3] ^ (abyte1[l1] & 255) << (k & 7));
                     k += k1;
                  } else {
                     k += j1;
                  }
                  break label40;
               }

               abyte[k >>> 3] = (byte)(abyte[k >>> 3] ^ (abyte1[l1] & 255) << (k & 7));
               k += j1;
            }

         }

         int l = this.spr_u201D_ + this.spr_u222F_ - j1;
         int i1;
         if ((i1 = this.spr_u2444_ + j1 & 7) != 0) {
            int i2;
            for (int k2 = i2 = 0; k2 < l - 1 >>> 3; k2 = ++i2) {
               int l2 = k >>> 3;
               byte b0 = (byte)((abyte1[l1] & 255) >>> i1 ^ (abyte1[++l1] & 255) << 8 - i1);
               k += 8;
               abyte[l2] = b0;
            }

            int i3 = k >>> 3;
            int k3 = abyte1[l1] & 255;
            l1++;
            abyte[i3] = (byte)(k3 >>> i1);
            if ((l = (l + 7 & 7) + 1) > 8 - i1) {
               i3 = k >>> 3;
               byte b1 = abyte[k >>> 3];
               int k4 = abyte1[l1] & 255;
               l1++;
               abyte[i3] = (byte)(b1 ^ (byte)(k4 << 8 - i1));
            }

            k += l;
            i4 = l1;
         } else {
            int j;
            for (int j2 = j = 0; j2 < l + 7 >>> 3; j2 = ++j) {
               int j4 = k >>> 3;
               byte b2 = abyte1[l1];
               l1++;
               k += 8;
               abyte[j4] = b2;
            }

            k -= 8 - (l & 7) & 7;
            i4 = l1;
         }

         int j3 = 8 - (this.spr_u2505_ & 7) & 7;
         int l3 = this.spr_u2506_ & 7;
         i++;
         l1 = i4 + j3 + l3;
      }
   }

   public void spr_u2546__u224C_/* $VF was: spr╆≌ */(sprpbg sprpbg, sprpbg sprpbg2) {
      sprpbg sprpbgx = new sprpbg();
      sprpbg sprpbgxx = new sprpbg(this.spr_u2449_ * this.spr_u2449_ * this.spr_u222D_);
      sprpbg sprpbgxxx = new sprpbg(sprpbg, this.spr_u222D_);
      sprpbg sprpbgxxxx = new sprpbg(sprpbgxx);
      sprpbg sprpbgxxxxx = new sprpbg(sprpbg);

      int k;
      for (int i5 = k = 0; i5 < this.spr_u2449_; i5 = ++k) {
         i5 = 0;
         sprpbgx.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(sprpbgxxx);

         for (int i = 0; i5 < this.spr_u2339_; i5 = i) {
            int j;
            for (int j2 = j = 0; j2 < 64; j2 = j) {
               this.spr_u2554__u224C_/* $VF was: spr╔≌ */(sprpbgx, sprpbgxxxx, sprpbgxxxxx.spr_u2500_/* $VF was: spr─ */() >>> j, j, 64);
               j++;
               this.spr_u21A1__u2247_/* $VF was: spr↡≇ */(sprpbgxxxx, sprpbgxxxxx, sprpbgx, 1, this.spr_u2339_ - i);
            }

            i++;
            sprpbgxxxxx.spr_u251C__u224C_/* $VF was: spr├≌ */();
         }

         if (this.spr_u232B_ != 0) {
            int l1;
            for (int k2 = l1 = 0; k2 < this.spr_u232B_; k2 = l1) {
               this.spr_u2554__u224C_/* $VF was: spr╔≌ */(sprpbgx, sprpbgxxxx, sprpbgxxxxx.spr_u2500_/* $VF was: spr─ */() >>> l1, l1++, this.spr_u232B_);
               sprpbgxxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
            }

            sprpbgxxxxx.spr_u251C__u224C_/* $VF was: spr├≌ */();
         }
      }

      sprpbgxxx.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(sprpbgxx);
      sprpbgxxxx.spr_u2521__u224C_/* $VF was: spr┡≌ */(sprpbg, this.spr_u222D_);
      sprpbg sprpbgxxxxxx = new sprpbg(sprpbg);

      int l;
      int i1;
      for (int l2 = l = 0; l2 < this.spr_u2339_; l2 = ++l) {
         for (int i3 = i1 = 0; i3 < 64; i3 = i1) {
            sprpbgxxxxx.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(sprpbgxxxxxx);
            this.spr_u222E__u224C_/* $VF was: spr∮≌ */(sprpbgxxxx, sprpbgx, sprpbgxxx, sprpbgxxxxx, i1, 64);

            int j1;
            for (int j3 = j1 = l + 1; j3 < this.spr_u2339_; j3 = j1) {
               j1++;
               this.spr_u222E__u224C_/* $VF was: spr∮≌ */(sprpbgxxxx, sprpbgx, sprpbgxxx, sprpbgxxxxx, 0, 64);
            }

            if (this.spr_u232B_ != 0) {
               this.spr_u222E__u224C_/* $VF was: spr∮≌ */(sprpbgxxxx, sprpbgx, sprpbgxxx, sprpbgxxxxx, 0, this.spr_u232B_);
            }

            sprpbgxxx.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(sprpbgx);
            i1++;
            sprpbgxxxxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u06E9_);
         }
      }

      if (this.spr_u232B_ != 0) {
         for (int k3 = i1 = 0; k3 < this.spr_u232B_; k3 = i1) {
            sprpbgxxxxx.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(sprpbgxxxxxx);
            sprpbgx.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(sprpbgxxx);
            this.spr_u222E__u224C_/* $VF was: spr∮≌ */(sprpbgxxxx, sprpbgx, sprpbgxxx, sprpbgxxxxx, i1, this.spr_u232B_);
            i1++;
            sprpbgxxx.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(sprpbgx);
            sprpbgxxxxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u06E9_);
         }
      }

      sprpbgxxx.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(sprpbgxx);
      int l3 = 0;
      sprpbgxxxx.spr_u2521__u224C_/* $VF was: spr┡≌ */(sprpbg, this.spr_u222D_);
      sprpbgxxxxx.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(sprpbg);

      for (int i2 = 0; l3 < this.spr_u2339_; l3 = ++i2) {
         for (int i4 = i1 = 0; i4 < 64; i4 = i1) {
            sprpbgxxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
            sprpbgxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u2449_ * this.spr_u222D_);
            sprpbgx.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(sprpbgxxx);
            this.spr_u25A1__u224C_/* $VF was: spr□≌ */(sprpbgxxxx, sprpbgxxxxx, sprpbgx, i1 + 1, 64);

            int k1;
            for (int j4 = k1 = i2 + 1; j4 < this.spr_u2339_; j4 = k1) {
               k1++;
               this.spr_u25A1__u224C_/* $VF was: spr□≌ */(sprpbgxxxx, sprpbgxxxxx, sprpbgx, 0, 64);
            }

            if (this.spr_u232B_ != 0) {
               this.spr_u25A1__u224C_/* $VF was: spr□≌ */(sprpbgxxxx, sprpbgxxxxx, sprpbgx, 0, this.spr_u232B_);
            }

            i1++;
            sprpbgxxxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u06E9_);
         }
      }

      if (this.spr_u232B_ != 0) {
         for (int k4 = i1 = 0; k4 < this.spr_u232B_ - 1; k4 = i1) {
            sprpbgxxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
            sprpbgxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u2449_ * this.spr_u222D_);
            sprpbgx.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(sprpbgxxx);
            int l4 = i1 + 1;
            i1++;
            this.spr_u25A1__u224C_/* $VF was: spr□≌ */(sprpbgxxxx, sprpbgxxxxx, sprpbgx, l4, this.spr_u232B_);
            sprpbgxxxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u06E9_);
         }
      }

      sprpbg.spr_u250C__u2247_/* $VF was: spr┌≇ */();
      sprpbg.spr_u250C__u2247_/* $VF was: spr┌≇ */();
   }

      public void spr_u232D__u2247_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprpbg arg1, com.spire.presentation.packages.sprpbg arg2) {
      com.spire.presentation.packages.sprpbg recoveredValue2 = new com.spire.presentation.packages.sprpbg((int)((((com.spire.presentation.packages.sprrtf)(this)).spr_u203C_)));
      com.spire.presentation.packages.sprpbg recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprpbg recoveredValue6 = new com.spire.presentation.packages.sprpbg((int)((((com.spire.presentation.packages.sprrtf)(this)).spr_u203C_)));
      com.spire.presentation.packages.sprpbg recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprpbg recoveredValue13 = new com.spire.presentation.packages.sprpbg((int)((((((((com.spire.presentation.packages.sprrtf)(this)).spr_u2022_) + 1)) * (((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_)))));
      com.spire.presentation.packages.sprpbg recoveredValue14 = recoveredValue13;
      com.spire.presentation.packages.sprpbg recoveredValue16 = new com.spire.presentation.packages.sprpbg();
      com.spire.presentation.packages.sprpbg recoveredValue17 = recoveredValue16;
      int recoveredValue18 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u250D__uFEFF__u2014_();
      int recoveredValue19 = recoveredValue18;
      com.spire.presentation.packages.sprpbg recoveredValue22 = new com.spire.presentation.packages.sprpbg((int)((((com.spire.presentation.packages.sprrtf)(this)).spr_u2504_)));
      com.spire.presentation.packages.sprpbg recoveredValue23 = recoveredValue22;
      com.spire.presentation.packages.sprpbg recoveredValue26 = new com.spire.presentation.packages.sprpbg((com.spire.presentation.packages.sprpbg)(recoveredValue14), (int)((((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_)));
      com.spire.presentation.packages.sprpbg recoveredValue27 = recoveredValue26;
      int recoveredValue28 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
      ((com.spire.presentation.packages.sprpbg)(recoveredValue14)).spr_u00A9__u2247_((com.spire.presentation.packages.sprpbg)(arg2), (int)(recoveredValue28));
      int recoveredValue29 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
      int recoveredValue30 = (recoveredValue29 - 1);
      long recoveredValue31 = ((com.spire.presentation.packages.sprrtf)(this)).spr_uFE34_;
      ((com.spire.presentation.packages.sprpbg)(recoveredValue14)).spr_u203B__u224C_((int)(recoveredValue30), (long)(recoveredValue31));
      int recoveredValue32 = 1;
      int recoveredValue33 = (int)(recoveredValue32);
      int recoveredValue34 = (int)(1);
      looprecoveredValue35: while (true) {
         int recoveredValue36 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2022_;
         if (recoveredValue34 > recoveredValue36) {
            int recoveredValue37 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
            int recoveredValue38 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2504_;
            int recoveredValue39 = (recoveredValue37 + recoveredValue38);
            int recoveredValue40 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u06E9_;
            int recoveredValue47;
            joinrecoveredValue41: {
      if (recoveredValue39 != recoveredValue40) {
               int recoveredValue42 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2504_;
               int recoveredValue43 = (recoveredValue42 - 1);
               recoveredValue47 = (int)(recoveredValue43);
               break joinrecoveredValue41;
            } else {
               int recoveredValue45 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2504_;
               recoveredValue47 = (int)(recoveredValue45);
               break joinrecoveredValue41;
            }
            }
            int recoveredValue48 = recoveredValue47;
            int recoveredValue49 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
            int recoveredValue50 = (recoveredValue49 - 1);
            int recoveredValue51 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2327_;
            int recoveredValue52 = (64 - recoveredValue51);
            ((com.spire.presentation.packages.sprpbg)(recoveredValue23)).spr_u2503__u224C_((int)(0), (com.spire.presentation.packages.sprpbg)(arg2), (int)(recoveredValue50), (int)(recoveredValue48), (int)(recoveredValue52));
            int recoveredValue53 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
            int recoveredValue54 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2504_;
            int recoveredValue55 = (recoveredValue53 + recoveredValue54);
            int recoveredValue56 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u06E9_;
            joinrecoveredValue57: {
      if (recoveredValue55 == recoveredValue56) {
               
               break joinrecoveredValue57;
            } else {
               int recoveredValue59 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
               int recoveredValue60 = (recoveredValue59 - 1);
               int recoveredValue61 = (recoveredValue60 + recoveredValue48);
               long recoveredValue62 = ((com.spire.presentation.packages.sprpbg)(arg2)).spr_u2534_((int)(recoveredValue61));
               int recoveredValue63 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2327_;
               long recoveredValue64 = (recoveredValue62 >>> recoveredValue63);
               ((com.spire.presentation.packages.sprpbg)(recoveredValue23)).spr_u00AC__u224C_((int)(recoveredValue48), (long)(recoveredValue64));
               
               break joinrecoveredValue57;
            }
            }
            ((com.spire.presentation.packages.sprrtf)(this)).spr_u203B__u2247_((com.spire.presentation.packages.sprpbg)(recoveredValue3), (com.spire.presentation.packages.sprpbg)(recoveredValue23), (com.spire.presentation.packages.sprpbg)(arg1));
            int recoveredValue66 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2122_;
            ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u25CF__u224C_((int)(recoveredValue66));
            this.spr_u2582__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue7), (com.spire.presentation.packages.sprpbg)(recoveredValue23), (com.spire.presentation.packages.sprpbg)(arg1));
            ((com.spire.presentation.packages.sprpbg)(recoveredValue27)).spr_uFE3C__u2247_((com.spire.presentation.packages.sprpbg)(recoveredValue14));
            ((com.spire.presentation.packages.sprrtf)(this)).spr_u250F__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue3), (com.spire.presentation.packages.sprpbg)(recoveredValue27), (com.spire.presentation.packages.sprpbg)(recoveredValue7));
            int recoveredValue67 = 1;
            int recoveredValue68 = (int)(recoveredValue67);
            int recoveredValue69 = (int)(1);
            looprecoveredValue70: while (true) {
               int recoveredValue71 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2022_;
               if (recoveredValue69 >= recoveredValue71) {
                  this.spr_u2582__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue7), (com.spire.presentation.packages.sprpbg)(recoveredValue23), (com.spire.presentation.packages.sprpbg)(arg1));
                  ((com.spire.presentation.packages.sprpbg)(recoveredValue17)).spr_uFE3C__u2247_((com.spire.presentation.packages.sprpbg)(recoveredValue27));
                  int recoveredValue72 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u00B6_;
                  joinrecoveredValue73: {
            if (recoveredValue72 == 0) {
                     int recoveredValue74 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
                     ((com.spire.presentation.packages.sprpbg)(recoveredValue7)).spr_u2523__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue7), (com.spire.presentation.packages.sprpbg)(recoveredValue17), (int)(recoveredValue74));
                     
                     break joinrecoveredValue73;
                  } else {
                     int recoveredValue76 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
                     int recoveredValue77 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u224B_;
                     int recoveredValue78 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
                     int recoveredValue79 = (recoveredValue77 - recoveredValue78);
                     ((com.spire.presentation.packages.sprpbg)(recoveredValue7)).spr_u2594__u224C_((int)(recoveredValue76), (int)(recoveredValue79));
                     int recoveredValue80 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u00B6_;
                     ((com.spire.presentation.packages.sprrtf)(this)).spr_u2505__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue7), (com.spire.presentation.packages.sprpbg)(arg1), (com.spire.presentation.packages.sprpbg)(recoveredValue17), (int)(recoveredValue80));
                     int recoveredValue81 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
                     ((com.spire.presentation.packages.sprpbg)(recoveredValue7)).spr_u2532__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue17), (int)(recoveredValue81));
                     this.spr_u246B__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue7), (int)(0), (com.spire.presentation.packages.sprpbg)(recoveredValue7));
                     
                     break joinrecoveredValue73;
                  }
                  }
                  int recoveredValue83 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2022_;
                  int recoveredValue84 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
                  int recoveredValue85 = (recoveredValue83 * recoveredValue84);
                  ((com.spire.presentation.packages.sprpbg)(recoveredValue27)).spr_u25CF__u224C_((int)(recoveredValue85));
                  ((com.spire.presentation.packages.sprrtf)(this)).spr_u250F__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue3), (com.spire.presentation.packages.sprpbg)(recoveredValue27), (com.spire.presentation.packages.sprpbg)(recoveredValue7));
                  this.spr_u246B__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (int)(0), (com.spire.presentation.packages.sprpbg)(recoveredValue3));
                  ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2531__u224C_((int)(recoveredValue19));
                  return;
               } else {
                  this.spr_u2582__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue7), (com.spire.presentation.packages.sprpbg)(recoveredValue23), (com.spire.presentation.packages.sprpbg)(arg1));
                  int recoveredValue86 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
                  int recoveredValue87 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u224B_;
                  int recoveredValue88 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
                  int recoveredValue89 = (recoveredValue87 - recoveredValue88);
                  ((com.spire.presentation.packages.sprpbg)(recoveredValue7)).spr_u2594__u224C_((int)(recoveredValue86), (int)(recoveredValue89));
                  ((com.spire.presentation.packages.sprpbg)(recoveredValue17)).spr_uFE3C__u2247_((com.spire.presentation.packages.sprpbg)(recoveredValue27));
                  ((com.spire.presentation.packages.sprrtf)(this)).spr_u2505__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue7), (com.spire.presentation.packages.sprpbg)(arg1), (com.spire.presentation.packages.sprpbg)(recoveredValue17), (int)(recoveredValue68));
                  int recoveredValue90 = recoveredValue68 + (1);
                  this.spr_u246B__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue7), (int)(0), (com.spire.presentation.packages.sprpbg)(recoveredValue7));
                  ((com.spire.presentation.packages.sprrtf)(this)).spr_u250F__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue3), (com.spire.presentation.packages.sprpbg)(recoveredValue17), (com.spire.presentation.packages.sprpbg)(recoveredValue7));
                  int recoveredValue91 = (int)(recoveredValue90);
                  int recoveredValue92 = (int)(recoveredValue90);
                  recoveredValue68 = recoveredValue91;
                  recoveredValue69 = recoveredValue92;
                  continue looprecoveredValue70;
               }
            }
         } else {
            int recoveredValue93 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
            int recoveredValue94 = -(recoveredValue93);
            int recoveredValue95 = recoveredValue33 + (1);
            this.spr_u21A1__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue27), (int)(0), (com.spire.presentation.packages.sprpbg)(recoveredValue27), (int)(recoveredValue94));
            int recoveredValue96 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
            ((com.spire.presentation.packages.sprpbg)(recoveredValue27)).spr_u25CF__u224C_((int)(recoveredValue96));
            int recoveredValue97 = (int)(recoveredValue95);
            int recoveredValue98 = (int)(recoveredValue95);
            recoveredValue33 = recoveredValue97;
            recoveredValue34 = recoveredValue98;
            continue looprecoveredValue35;
         }
      }
   }


   public void spr_u2584__u224C_/* $VF was: spr▄≌ */(SecureRandom securerandom, byte[] abyte, byte[] abyte1, int i, int j, byte[] abyte2) {
      this.spr_u00A7_ = securerandom;
      sprpbg sprpbgxxxx = new sprpbg(this.spr_u222D_);
      sprpbg sprpbgx = new sprpbg(this.spr_u233C_);
      sprpbg sprpbgxx = new sprpbg(this.spr_u233C_);
      sprpbg sprpbgxxx = new sprpbg(sprpbgxx);
      int k = this.spr_u222F_ & 7;
      int l = (this.spr_u222F_ >>> 3) + (k != 0 ? 1 : 0);
      long i1 = sprqbg.spr_u250F__u2247_/* $VF was: spr┏≇ */(this.spr_u2447_);
      long i2 = 0L;
      sprkuf sprkuf = new sprkuf(this);
      sprpbg sprpbgxxxx__local803_14 = new sprpbg(this.spr_u2504_);
      sprpbg[] asprpbg1 = new sprpbg[this.spr_u2022_ + 1];
      boolean flag = true;
      sprpbg[] asprpbg = asprpbg1;
      this.spr_u233B__u2247_/* $VF was: spr⌻≇ */(sprkuf, asprpbg, abyte2);
      sprpbg sprpbgxxxxx = new sprpbg(sprkuf.spr_u203C_.spr_u201D_);
      sprpbg sprpbgxxxxxx = new sprpbg(sprpbgx);
      byte[] abyte5 = new byte[this.spr_uFEFF__u2014_ >>> 3];
      boolean flag1 = true;
      byte[] abyte3 = abyte5;
      this.spr_u2515__u2247_/* $VF was: spr┕≇ */(sprpbgxxxxxx, 0, abyte3.length, abyte1, i, j, abyte3);
      sprpbg sprpbgxxxxxxx = new sprpbg(this.spr_u2501_);
      sprpbg sprpbgxxxxxxxx = new sprpbg(this.spr_u06E9_);
      sprvvf sprvvf = new sprvvf(sprpbgxxxxxxxx);

      int k1;
      for (int j2 = k1 = 1; j2 <= this.spr_u2511_; j2 = ++k1) {
         sprpbgxxxxxxxx.spr_u2523__u224C_/* $VF was: spr┣≌ */(sprpbgxxxxxxx, sprpbgxxxxxx, this.spr_u2023_);
         if (this.spr_u21A0_ != 0) {
            sprpbgxxxxxxxx.spr_u203B__u224C_/* $VF was: spr※≌ */(this.spr_u2023_ - 1, this.spr_u233B_);
            i2 = sprvvf.spr_u2583__u224C_/* $VF was: spr▃≌ */(this.spr_u2506_);
         }

         do {
            sprrtf sprrtf;
            if (this.spr_u21A0_ != 0) {
               sprrtf = this;
               sprvvf.spr_u2449__u224C_/* $VF was: spr⑉≌ */(this.spr_u2506_, securerandom, this.spr_u21A1_ - this.spr_u2326_ + 1);
               sprvvf.spr_u201D__u2247_/* $VF was: spr”≇ */(this.spr_u2506_, -(1L << this.spr_u21A0_), i2);
            } else {
               sprvvf.spr_u2449__u224C_/* $VF was: spr⑉≌ */(this.spr_u2326_, securerandom, this.spr_u21A1_ - this.spr_u2326_);
               sprrtf = this;
            }

            if ((sprrtf.spr_u2013_ & 7) != 0) {
               sprpbgxxxxxxxx.spr_u203B__u224C_/* $VF was: spr※≌ */(this.spr_u222D_ - 1, this.spr_uFE34_);
            }

            this.spr_u3180__u224C_/* $VF was: sprㆀ≌ */(sprpbgxxxx__local803_14, sprpbgxxxxxxxx, sprkuf.spr_u2020_, sprpcg.spr_u2026_);
            sprpbgxxxx__local803_14.spr_u2515__u224C_/* $VF was: spr┕≌ */(0, securerandom, l);
            if (k != 0) {
               sprpbgxxxx__local803_14.spr_u203B__u224C_/* $VF was: spr※≌ */(this.spr_u2504_ - 1, i1);
            }

            this.spr_u203B__u2247_/* $VF was: spr※≇ */(sprpbgxxxxx, sprpbgxxxx__local803_14, sprkuf.spr_u201D_);

            int j1;
            for (int k2 = j1 = 0; k2 <= this.spr_u2022_; k2 = j1) {
               this.spr_u3180__u224C_/* $VF was: sprㆀ≌ */(this.spr_uFE3B_, sprpbgxxxx__local803_14, new sprpbg(asprpbg[j1], this.spr_u222D_), sprpcg.spr_u2031_);
               int l2 = this.spr_u222D_ * ((j1 * (j1 + 1) >>> 1) + 1);
               sprpbg sprpbgxxxxxxxxx = asprpbg[j1];
               j1++;
               sprpbgxxxxx.spr_u2156__u224C_/* $VF was: spr⅖≌ */(l2, sprpbgxxxxxxxxx, 0, this.spr_uFE3B_, 0, this.spr_u222D_);
            }
         } while (this.spr_u2522__u224C_/* $VF was: spr┢≌ */(sprpbgxxxxxxxx, sprkuf.spr_u203C_, sprpbgxxxx__local803_14) == 0);

         sprpbgxxxxxxxx.spr_u2042__u2247_/* $VF was: spr⁂≇ */(this.spr_u222D_ - 1, sprpbgxxxx__local803_14.spr_u2500_/* $VF was: spr─ */() << this.spr_u2327_);
         sprpbgxxxxxxxx.spr_u2503__u224C_/* $VF was: spr┃≌ */(this.spr_u222D_, sprpbgxxxx__local803_14, 0, this.spr_u2504_ - 1, 64 - this.spr_u2327_);
         if (this.spr_u222D_ + this.spr_u2504_ == this.spr_u06E9_) {
            sprpbgxxxxxxxx.spr_u00AC__u224C_/* $VF was: spr¬≌ */(this.spr_u222D_ + this.spr_u2504_ - 1, sprpbgxxxx__local803_14.spr_u2534_/* $VF was: spr┴ */(this.spr_u2504_ - 1) >>> 64 - this.spr_u2327_);
         }

         this.spr_u3180__u224C_/* $VF was: sprㆀ≌ */(sprpbgxxxxxxx, sprpbgxxxxxxxx, sprkuf.spr_u2031_, sprpcg.spr_u201D_);
         if (k1 != this.spr_u2511_) {
            int l1;
            sprpbgxxxxxxx.spr_u322D__u20DF__u224C_/* $VF was: spr㈭⃟≌ */(l1 = this.spr_u06E9_ + (this.spr_u2511_ - 1 - k1) * this.spr_u2021_, sprpbgxxxxxxx, this.spr_u06E9_ - this.spr_u2021_, this.spr_u2021_);
            if (this.spr_u244A_ != 0) {
               sprpbgxxxxxxx.spr_u203B__u224C_/* $VF was: spr※≌ */(l1, ~this.spr_u233B_);
            }

            byte[] abyte4 = sprpbgxxxxxx.spr_u2578__u224C_/* $VF was: spr╸≌ */(this.spr_u222C_);
            this.spr_u2515__u2247_/* $VF was: spr┕≇ */(sprpbgxxx, 0, this.spr_u222C_, abyte4, 0, abyte4.length, abyte4);
            sprpbgxxx.spr_u258A__u224C_/* $VF was: spr▊≌ */(sprpbgxxxxxx);
         }
      }

      if (this.spr_u2511_ == 1) {
         System.arraycopy(sprpbgxxxxxxx.spr_u2578__u224C_/* $VF was: spr╸≌ */(sprpbgxxxxxxx.spr_u2031__u2013_/* $VF was: spr‱– */() << 3), 0, abyte, 0, this.spr_u2505_);
      } else {
         this.spr_u2556__u224C_/* $VF was: spr╖≌ */(abyte, sprpbgxxxxxxx);
      }
   }

      public void spr_u250E__u224C_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprpbg arg1, com.spire.presentation.packages.sprpbg arg2) {
      com.spire.presentation.packages.sprpeg recoveredValue0 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222E_;
      ((com.spire.presentation.packages.sprpeg)(recoveredValue0)).spr_u224B__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprpbg)(arg1), (com.spire.presentation.packages.sprpbg)(arg2));
      int recoveredValue1 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
      ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u25CF__u224C_((int)(recoveredValue1));
      int recoveredValue2 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
      ((com.spire.presentation.packages.sprpbg)(arg2)).spr_u25CF__u224C_((int)(recoveredValue2));
      return;
   }


   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2543__u224C_/* $VF was: spr╃≌ */(sprpbg sprpbg, sprpcg sprpcg) {
      int i;
      int j;
      switch (sprduf.spr_u2031_[sprpcg.ordinal()]) {
         case 1:

            i = this.spr_u246B_;
            j = this.spr_u2327_;
            break;
         case 2:
            i = this.spr_u2339_;
            j = this.spr_u232B_;
            break;
         default:
            throw new IllegalArgumentException("");
      }

      sprpbg sprpbgx = new sprpbg(sprpbg);

      int k;
      for (int l = k = 1; l <= i; l = k) {
         this.spr_u2031__u2247_/* $VF was: spr‱≇ */(sprpbgx, k++, 64);
         sprpbgx.spr_u251C__u224C_/* $VF was: spr├≌ */();
      }

      this.spr_u2031__u2247_/* $VF was: spr‱≇ */(sprpbgx, k, j);
   }

   public sprrtf(int i, int j, int k, int l, int i1, int j1, int k1, int l1) {
      this.spr_u2013_ = j;
      this.spr_u222F_ = k;
      this.spr_u201D_ = l;
      this.spr_u2511_ = i1;
      this.spr_u2507_ = j1;
      this.spr_u2022_ = k1;
      this.spr_u00B6_ = l1;
      this.spr_u21A1_ = (j >>> 3) + ((j & 7) != 0 ? 1 : 0);
      this.spr_u2026_ = k1 + 1;
      this.spr_u2449_ = j + k;
      this.spr_u246B_ = j >>> 6;
      this.spr_u2327_ = j & 63;
      this.spr_u2339_ = this.spr_u2449_ >>> 6;
      this.spr_u232B_ = this.spr_u2449_ & 63;
      this.spr_u250A_ = i >>> 3;
      this.spr_u203C_ = (j - 1 << 1 >>> 6) + 1;
      int l3;
      switch (this.spr_u203C_) {
         case 6:

            this.spr_u222E_ = new sprjeg();
            l3 = j;
            break;
         case 9:
            this.spr_u222E_ = new sprquf();
            l3 = j;
            break;
         case 12:
            this.spr_u222E_ = new sprddg();
            l3 = j;
            break;
         case 13:
            this.spr_u222E_ = new sprcyf();
            l3 = j;
            break;
         case 17:
            this.spr_u222E_ = new sprxwf();
         case 7:
         case 8:
         case 10:
         case 11:
         case 14:
         case 15:
         case 16:
         default:
            l3 = j;
      }

      int i2 = l3 & 63;
      int j2 = 64 - i2;
      this.spr_u2444_ = j - l;
      this.spr_u2247_ = this.spr_u2444_ >>> 6;
      this.spr_u244A_ = this.spr_u2444_ & 63;
      this.spr_u232C_ = k >>> 6;
      this.spr_u2447_ = k & 63;
      this.spr_u2504_ = this.spr_u2447_ != 0 ? this.spr_u232C_ + 1 : this.spr_u232C_;
      this.spr_u2506_ = this.spr_u2444_ >>> 3;
      this.spr_u21A0_ = this.spr_u2444_ & 7;
      this.spr_u2326_ = this.spr_u2506_ + (this.spr_u21A0_ != 0 ? 1 : 0);
      this.spr_u224C_ = (this.spr_u2339_ * (this.spr_u2339_ + 1) >>> 1) * 64 + (this.spr_u2339_ + 1) * this.spr_u232B_;
      this.spr_u2018_ = this.spr_u2449_ & 7;
      this.spr_u2505_ = (this.spr_u2449_ >>> 3) + (this.spr_u2018_ != 0 ? 1 : 0);
      this.spr_u21C6_ = Math.min(l + k, 8 - this.spr_u21A0_);
      this.spr_u233B_ = sprqbg.spr_u250F__u2247_/* $VF was: spr┏≇ */(this.spr_u244A_);
      this.spr_uFE34_ = sprqbg.spr_u250F__u2247_/* $VF was: spr┏≇ */(this.spr_u2327_);
      this.spr_u222D_ = this.spr_u246B_ + (this.spr_u2327_ != 0 ? 1 : 0);
      this.spr_u2020_ = (this.spr_u246B_ * (this.spr_u246B_ + 1) >>> 1) * 64 + this.spr_u222D_ * this.spr_u2327_;
      this.spr_uFE3C_ = j * this.spr_u222D_;
      this.spr_u06E9_ = this.spr_u2339_ + (this.spr_u232B_ != 0 ? 1 : 0);
      this.spr_u2503_ = this.spr_u2449_ * this.spr_u06E9_;
      this.spr_u203B_ = (this.spr_u2339_ * (this.spr_u2339_ + 1) >>> 1) * 64 + this.spr_u06E9_ * this.spr_u232B_;
      this.spr_u250D_ = (k * (k + 1) >>> 1) + 1;
      this.spr_u00AC_ = (this.spr_u2449_ * (this.spr_u2449_ + 1) >>> 1) + 1;
      this.spr_u2122_ = this.spr_u250D_ * this.spr_u222D_;
      this.spr_u2508_ = this.spr_u00AC_ * this.spr_u2506_;
      this.spr_u2500_ = this.spr_u00AC_ + 7 >>> 3;
      this.spr_u2042_ = this.spr_u00AC_ & 7;
      this.spr_u21C7_ = 8 - this.spr_u2042_ & 7;
      this.spr_u2031_ = (this.spr_u21A0_ - 1) * this.spr_u21C7_;
      this.spr_u224B_ = (j - 1 << 1 >>> 6) + 1;
      byte b0 = 0;
      byte b1 = 0;
      int k2 = 0;
      int l2 = 0;
      short short1;
      byte b2;
      switch (j) {
         case 174:

            short1 = 13;
            b2 = b1;
            break;
         case 175:
            short1 = 16;
            b2 = b1;
            break;
         case 177:
            short1 = 8;
            b2 = b1;
            break;
         case 178:
            short1 = 31;
            b2 = b1;
            break;
         case 265:
            short1 = 42;
            b2 = b1;
            break;
         case 266:
            short1 = 47;
            b2 = b1;
            break;
         case 268:
            short1 = 25;
            b2 = b1;
            break;
         case 270:
            short1 = 53;
            b2 = b1;
            break;
         case 271:
            short1 = 58;
            b2 = b1;
            break;
         case 354:
            short1 = 99;
            b2 = b1;
            break;
         case 358:
            short1 = 57;
            b2 = b1;
            break;
         case 364:
            short1 = 9;
            b2 = b1;
            break;
         case 366:
            short1 = 29;
            b2 = b1;
            break;
         case 402:
            short1 = 171;
            b2 = b1;
            break;
         case 537:
            short1 = 10;
            b1 = 2;
            b0 = 1;
            b2 = b1;
            break;
         case 544:
            short1 = 128;
            b1 = 3;
            b0 = 1;
            b2 = b1;
            break;
         default:
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprtrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("+(<5<`n4+?*z:5n;*>n);*>5<.n<!(n\u0012\b\u001f g")).append(j).toString()
            );
      }

      if (b2 != 0) {
         k2 = 64 - b0;
         l2 = 64 - b1;
      }

      int i3 = 64 - (short1 & 63);
      sprrtf sprrtfxxx;
      if ((j1 & 1) == 0) {
         this.spr_u2328_ = true;
         this.spr_u2440_ = (1 << k1) + 1;
         if ((j1 & 1) != 0) {
            throw new IllegalArgumentException(
               sprvco.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0018-\u0015/5\fp\u0002#K?\u000f4Gp\u0018?K$\u0004p\u00195\u0006?\u001d5K$\u00035K<\u000e1\u000f9\u00057K$\u000e\"\u0006p\u001c?\u001e<\u000fp\u000f5\b\"\u000e1\u00185K$\u00035K4\u000e7\u00195\u000e~"
               )
            );
         }

         if (this.spr_u2440_ > j1) {
            throw new IllegalArgumentException(sprtrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013:z')n/=?\"?=)n.!z<?#58?njn.+(#t"));
         }

         if (this.spr_u2440_ <= 1) {
            throw new IllegalArgumentException(
               sprvco.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0004\u00035K3\n#\u000ep\u001c8\u000e\"\u000ep\u001f8\u000ep\u001f5\u0019=K\b5cK9\u0018p\u00195\u0006?\u001d9\u00057K9\u0018p\u0005?\u001fp\u0002=\u001b<\u000e=\u000e>\u001f5\u000f~"
               )
            );
         }

         sprrtfxxx = this;
         this.spr_u21AE_ = 2 + l1 + (k1 * (k1 - 1) >>> 1) + k1;
      } else {
         sprrtfxxx = this;
         this.spr_u2328_ = false;
         this.spr_u21AE_ = 2 + l1 + (k1 * (k1 + 1) >>> 1);
      }

      sprrtfxxx.spr_u2023_ = this.spr_u2247_ + (this.spr_u244A_ != 0 ? 1 : 0);
      this.spr_u2021_ = this.spr_u06E9_ - this.spr_u2023_ + (this.spr_u244A_ != 0 ? 1 : 0);
      this.spr_u2501_ = this.spr_u06E9_ + (i1 - 1) * this.spr_u2021_;
      sprrtf sprrtfx;
      if (i <= 128) {
         sprrtfx = this;
         this.spr_u222C_ = 32;
         this.spr_u233C_ = 4;
         this.spr_u00A9_ = 128;
         this.spr_uFEFF__u2014_ = 256;
      } else if (i <= 192) {
         sprrtfx = this;
         this.spr_u222C_ = 48;
         this.spr_u233C_ = 6;
         this.spr_u00A9_ = 256;
         this.spr_uFEFF__u2014_ = 384;
      } else {
         sprrtfx = this;
         this.spr_u222C_ = 64;
         this.spr_u233C_ = 8;
         this.spr_u00A9_ = 256;
         this.spr_uFEFF__u2014_ = 512;
      }

      sprrtfx.spr_u250C_ = new sprzfl(this.spr_uFEFF__u2014_);
      this.spr_u233A_ = (this.spr_u21AE_ + (this.spr_u250D_ - 1) + (k1 + 1) * k) * this.spr_u222D_;
      this.spr_u2019_ = (k + 1) * this.spr_u222D_;
      if (j1 <= 34 || j > 196 && j1 < 256) {
         sprrtf sprrtfxx;
         if (j1 == 17) {
            sprrtfxx = this;
            this.spr_u2030_ = 4;
         } else {
            sprrtfxx = this;
            this.spr_u2030_ = 6;
         }

         sprrtfxx.spr_u222B_ = 1 << this.spr_u2030_;
         this.spr_u2243_ = (j1 >>> this.spr_u2030_) + (j1 % this.spr_u222B_ != 0 ? 1 : 0);
         this.spr_u232E_ = j1 - this.spr_u2243_;
      }

      sprrtf sprrtfxx;
      if (b1 != 0) {
         if (j == 544 && short1 == 128) {
            sprrtfxx = this;
            this.spr_u2510_ = new sprywf(b0, b1, i2, j2, k2, l2, this.spr_uFE34_);
         } else {
            sprrtfxx = this;
            this.spr_u2510_ = new sprubg(b0, b1, short1, i2, j2, k2, l2, i3, this.spr_uFE34_);
         }
      } else if (j > 256 && j < 289 && short1 > 32 && short1 < 64) {
         sprrtfxx = this;
         this.spr_u2510_ = new sprqtf(short1, i2, j2, i3, this.spr_uFE34_);
      } else if (j == 354) {
         sprrtfxx = this;
         this.spr_u2510_ = new sprccg(short1, i2, j2, i3, this.spr_uFE34_);
      } else if (j == 358) {
         sprrtfxx = this;
         this.spr_u2510_ = new sprxyf(short1, i2, j2, i3, this.spr_uFE34_);
      } else if (j == 402) {
         sprrtfxx = this;
         this.spr_u2510_ = new sprxcg(short1, i2, j2, i3, this.spr_uFE34_);
      } else {
         switch (this.spr_u203C_) {
            case 6:
               sprrtfxx = this;


               this.spr_u2510_ = new sprlxf(short1, i2, j2, i3, this.spr_uFE34_);
               break;
            case 9:
               sprrtfxx = this;
               this.spr_u2510_ = new sprqtf(short1, i2, j2, i3, this.spr_uFE34_);
               break;
            case 12:
               this.spr_u2510_ = new sprmeg(short1, i2, j2, i3, this.spr_uFE34_);
            default:
               sprrtfxx = this;
         }
      }

      sprrtfxx.spr_u232D_ = new sprpbg(this.spr_u203C_);
      this.spr_uFE3B_ = new sprpbg(this.spr_u222D_);
      this.spr_u2046_ = 31;

      int j3;
      for (int k3 = j3 = j - 1; k3 >>> this.spr_u2046_ == 0; this.spr_u2046_--) {
         k3 = j3;
      }

      int recoveredBitCount = j3 = j + 1 >>> 1;

      for (this.spr_u201C_ = 31; recoveredBitCount >>> this.spr_u201C_ == 0; this.spr_u201C_--) {
         recoveredBitCount = j3;
      }

      this.spr_u201C_--;
   }

   public void spr_u25A0__u224C_/* $VF was: spr■≌ */(byte[] abyte, byte[] abyte1, int i) {
      int l;
      for (int i1 = l = 0; i1 < i; i1 = l) {
         int j = this.spr_u2508_ + l * this.spr_u2500_;
         int k = l * this.spr_u2500_;
         l++;
         this.spr_u215B__u224C_/* $VF was: spr⅛≌ */(abyte, abyte1, j, k, this.spr_u2449_ + 1);
      }
   }

      public int spr_u224C__u224C_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprpbg arg1, com.spire.presentation.packages.sprpbg arg2) {
      com.spire.presentation.packages.sprpbg recoveredValue2 = new com.spire.presentation.packages.sprpbg((int)((((com.spire.presentation.packages.sprrtf)(this)).spr_u06E9_)));
      com.spire.presentation.packages.sprpbg recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprpbg recoveredValue5 = new com.spire.presentation.packages.sprpbg();
      com.spire.presentation.packages.sprpbg recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprpbg recoveredValue8 = new com.spire.presentation.packages.sprpbg();
      com.spire.presentation.packages.sprpbg recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprpbg recoveredValue14 = new com.spire.presentation.packages.sprpbg((int)((((((com.spire.presentation.packages.sprrtf)(this)).spr_u2449_) * (((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_)))));
      com.spire.presentation.packages.sprpbg recoveredValue15 = recoveredValue14;
      int recoveredValue16 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
      ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u00A9__u2247_((com.spire.presentation.packages.sprpbg)(arg1), (int)(recoveredValue16));
      com.spire.presentation.packages.sprpbg recoveredValue18 = new com.spire.presentation.packages.sprpbg((com.spire.presentation.packages.sprpbg)(arg2));
      com.spire.presentation.packages.sprpbg recoveredValue19 = recoveredValue18;
      com.spire.presentation.packages.sprpbg recoveredValue21 = new com.spire.presentation.packages.sprpbg((com.spire.presentation.packages.sprpbg)(recoveredValue15));
      com.spire.presentation.packages.sprpbg recoveredValue22 = recoveredValue21;
      int recoveredValue23 = 0;
      int recoveredValue24 = (int)(recoveredValue23);
      int recoveredValue25 = (int)(0);
      looprecoveredValue26: while (true) {
         int recoveredValue27 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2449_;
         if (recoveredValue25 >= recoveredValue27) {
            ((com.spire.presentation.packages.sprpbg)(recoveredValue19)).spr_uFE3C__u2247_((com.spire.presentation.packages.sprpbg)(arg2));
            ((com.spire.presentation.packages.sprpbg)(recoveredValue22)).spr_uFE3C__u2247_((com.spire.presentation.packages.sprpbg)(recoveredValue15));
            int recoveredValue28 = 0;
            int recoveredValue29 = (int)(recoveredValue28);
            int recoveredValue30 = (int)(0);
            looprecoveredValue31: while (true) {
               int recoveredValue32 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2449_;
               if (recoveredValue30 >= recoveredValue32) {
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u250C__u2247_();
                  return (int)(0);
               } else {
                  int recoveredValue33 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u25CF__u224C_((int)(recoveredValue33));
                  int recoveredValue34 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
                  ((com.spire.presentation.packages.sprpbg)(recoveredValue22)).spr_u2532__u224C_((com.spire.presentation.packages.sprpbg)(arg1), (int)(recoveredValue34));
                  int recoveredValue35 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u00A9__u2247_((com.spire.presentation.packages.sprpbg)(recoveredValue22), (int)(recoveredValue35));
                  ((com.spire.presentation.packages.sprpbg)(recoveredValue6)).spr_uFE3C__u2247_((com.spire.presentation.packages.sprpbg)(recoveredValue22));
                  ((com.spire.presentation.packages.sprpbg)(recoveredValue9)).spr_uFE3C__u2247_((com.spire.presentation.packages.sprpbg)(recoveredValue19));
                  int recoveredValue36 = (recoveredValue29 + 1);
                  int recoveredValue37 = recoveredValue36;
                  int recoveredValue38 = (int)(recoveredValue37);
                  int recoveredValue39 = (int)(recoveredValue36);
                  looprecoveredValue40: while (true) {
                     int recoveredValue41 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2449_;
                     if (recoveredValue39 >= recoveredValue41) {
                        int recoveredValue42 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue22)).spr_u25CF__u224C_((int)(recoveredValue42));
                        int recoveredValue43 = recoveredValue29 + (1);
                        int recoveredValue44 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u06E9_;
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue19)).spr_u25CF__u224C_((int)(recoveredValue44));
                        int recoveredValue45 = (int)(recoveredValue43);
                        int recoveredValue46 = (int)(recoveredValue43);
                        recoveredValue29 = recoveredValue45;
                        recoveredValue30 = recoveredValue46;
                        continue looprecoveredValue31;
                     } else {
                        int recoveredValue47 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
                        ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u25CF__u224C_((int)(recoveredValue47));
                        int recoveredValue48 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue6)).spr_u25CF__u224C_((int)(recoveredValue48));
                        int recoveredValue49 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u06E9_;
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue9)).spr_u25CF__u224C_((int)(recoveredValue49));
                        int recoveredValue50 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u06E9_;
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue3)).spr_u2523__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue19), (com.spire.presentation.packages.sprpbg)(recoveredValue9), (int)(recoveredValue50));
                        ((com.spire.presentation.packages.sprrtf)(this)).spr_u232D__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprpbg)(arg1), (com.spire.presentation.packages.sprpbg)(recoveredValue3));
                        int recoveredValue51 = recoveredValue38 + (1);
                        int recoveredValue52 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
                        ((com.spire.presentation.packages.sprpbg)(arg0)).spr_uFE3C__u224C_((int)(0), (com.spire.presentation.packages.sprpbg)(recoveredValue22), (int)(0), (com.spire.presentation.packages.sprpbg)(recoveredValue6), (int)(0), (int)(recoveredValue52));
                        int recoveredValue53 = (int)(recoveredValue51);
                        int recoveredValue54 = (int)(recoveredValue51);
                        recoveredValue38 = recoveredValue53;
                        recoveredValue39 = recoveredValue54;
                        continue looprecoveredValue40;
                     }
                  }
               }
            }
         } else {
            ((com.spire.presentation.packages.sprrtf)(this)).spr_u232D__u2247_((com.spire.presentation.packages.sprpbg)(recoveredValue22), (com.spire.presentation.packages.sprpbg)(arg1), (com.spire.presentation.packages.sprpbg)(recoveredValue19));
            int recoveredValue55 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
            int recoveredValue56 = recoveredValue24 + (1);
            ((com.spire.presentation.packages.sprpbg)(recoveredValue22)).spr_u25CF__u224C_((int)(recoveredValue55));
            int recoveredValue57 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u06E9_;
            ((com.spire.presentation.packages.sprpbg)(recoveredValue19)).spr_u25CF__u224C_((int)(recoveredValue57));
            int recoveredValue58 = (int)(recoveredValue56);
            int recoveredValue59 = (int)(recoveredValue56);
            recoveredValue24 = recoveredValue58;
            recoveredValue25 = recoveredValue59;
            continue looprecoveredValue26;
         }
      }
   }


      public void spr_u203B__u2247_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprpbg arg1, com.spire.presentation.packages.sprpbg arg2) {
      com.spire.presentation.packages.sprpbg recoveredValue2 = new com.spire.presentation.packages.sprpbg((int)((((com.spire.presentation.packages.sprrtf)(this)).spr_u222F_)));
      com.spire.presentation.packages.sprpbg recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222F_;
      int recoveredValue5 = (recoveredValue4 >>> 6);
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222F_;
      int recoveredValue8 = (recoveredValue7 & 63);
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2013_;
      int recoveredValue11 = (recoveredValue10 >>> 6);
      int recoveredValue12 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2013_;
      int recoveredValue13 = (recoveredValue12 & 63);
      int recoveredValue17;
      joinrecoveredValue14: {
if (recoveredValue13 == 0) {
         recoveredValue17 = (int)(0);
         break joinrecoveredValue14;
      } else {
         recoveredValue17 = (int)(1);
         break joinrecoveredValue14;
      }
      }
      int recoveredValue18 = (recoveredValue11 + recoveredValue17);
      int recoveredValue19 = recoveredValue18;
      int recoveredValue20 = ((com.spire.presentation.packages.sprpbg)(arg2)).spr_u250D__uFEFF__u2014_();
      int recoveredValue21 = recoveredValue20;
      com.spire.presentation.packages.sprpbg recoveredValue23 = new com.spire.presentation.packages.sprpbg((int)(recoveredValue19));
      com.spire.presentation.packages.sprpbg recoveredValue24 = recoveredValue23;
      int recoveredValue25 = 0;
      int recoveredValue26 = 0;
      int recoveredValue27 = (int)(recoveredValue25);
      int recoveredValue28 = (int)(recoveredValue26);
      int recoveredValue29 = (int)(recoveredValue25);
      looprecoveredValue30: while (true) {
         if (recoveredValue29 >= recoveredValue6) {
            joinrecoveredValue31: {
      if (recoveredValue9 == 0) {
               
               break joinrecoveredValue31;
            } else {
               long recoveredValue33 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue27));
               int recoveredValue34 = ((com.spire.presentation.packages.sprpbg)(recoveredValue3)).spr_u257F__u224C_((long)(recoveredValue33), (int)(recoveredValue28), (int)(recoveredValue9));
               
               break joinrecoveredValue31;
            }
            }
            ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u00A9__u2247_((com.spire.presentation.packages.sprpbg)(arg2), (int)(recoveredValue19));
            ((com.spire.presentation.packages.sprpbg)(arg2)).spr_u25CF__u224C_((int)(recoveredValue19));
            int recoveredValue36 = 0;
            int recoveredValue37 = (int)(recoveredValue36);
            int recoveredValue38 = (int)(0);
            looprecoveredValue39: while (true) {
               int recoveredValue40 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222F_;
               if (recoveredValue38 >= recoveredValue40) {
                  ((com.spire.presentation.packages.sprpbg)(arg2)).spr_u2531__u224C_((int)(recoveredValue21));
                  return;
               } else {
                  ((com.spire.presentation.packages.sprpbg)(recoveredValue24)).spr_u00A9__u2247_((com.spire.presentation.packages.sprpbg)(arg2), (int)(recoveredValue19));
                  ((com.spire.presentation.packages.sprpbg)(arg2)).spr_u25CF__u224C_((int)(recoveredValue19));
                  int recoveredValue41 = (recoveredValue37 + 1);
                  int recoveredValue42 = recoveredValue41;
                  int recoveredValue43 = (int)(recoveredValue42);
                  int recoveredValue44 = (int)(recoveredValue41);
                  looprecoveredValue45: while (true) {
                     int recoveredValue46 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222F_;
                     int recoveredValue47 = (recoveredValue46 - 3);
                     if (recoveredValue44 >= recoveredValue47) {
                        int recoveredValue48 = (int)(recoveredValue43);
                        int recoveredValue49 = (int)(recoveredValue43);
                        looprecoveredValue50: while (true) {
                           int recoveredValue51 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222F_;
                           if (recoveredValue49 >= recoveredValue51) {
                              int recoveredValue52 = recoveredValue37 + (1);
                              long recoveredValue53 = ((com.spire.presentation.packages.sprpbg)(recoveredValue3)).spr_u2534_((int)(recoveredValue37));
                              ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u252D__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue24), (int)(recoveredValue19), (long)(recoveredValue53));
                              int recoveredValue54 = (int)(recoveredValue52);
                              int recoveredValue55 = (int)(recoveredValue52);
                              recoveredValue37 = recoveredValue54;
                              recoveredValue38 = recoveredValue55;
                              continue looprecoveredValue39;
                           } else {
                              int recoveredValue56 = recoveredValue48 + (1);
                              long recoveredValue57 = ((com.spire.presentation.packages.sprpbg)(recoveredValue3)).spr_u2534_((int)(recoveredValue48));
                              ((com.spire.presentation.packages.sprpbg)(recoveredValue24)).spr_u2526__u224C_((com.spire.presentation.packages.sprpbg)(arg2), (int)(recoveredValue19), (long)(recoveredValue57));
                              int recoveredValue58 = (int)(recoveredValue56);
                              int recoveredValue59 = (int)(recoveredValue56);
                              recoveredValue48 = recoveredValue58;
                              recoveredValue49 = recoveredValue59;
                              continue looprecoveredValue50;
                           }
                        }
                     } else {
                        long recoveredValue60 = ((com.spire.presentation.packages.sprpbg)(recoveredValue3)).spr_u2534_((int)(recoveredValue43));
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue24)).spr_u2526__u224C_((com.spire.presentation.packages.sprpbg)(arg2), (int)(recoveredValue19), (long)(recoveredValue60));
                        int recoveredValue61 = (recoveredValue43 + 1);
                        long recoveredValue62 = ((com.spire.presentation.packages.sprpbg)(recoveredValue3)).spr_u2534_((int)(recoveredValue61));
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue24)).spr_u2526__u224C_((com.spire.presentation.packages.sprpbg)(arg2), (int)(recoveredValue19), (long)(recoveredValue62));
                        int recoveredValue63 = (recoveredValue43 + 2);
                        long recoveredValue64 = ((com.spire.presentation.packages.sprpbg)(recoveredValue3)).spr_u2534_((int)(recoveredValue63));
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue24)).spr_u2526__u224C_((com.spire.presentation.packages.sprpbg)(arg2), (int)(recoveredValue19), (long)(recoveredValue64));
                        int recoveredValue65 = recoveredValue43 + (4);
                        int recoveredValue66 = (recoveredValue43 + 3);
                        long recoveredValue67 = ((com.spire.presentation.packages.sprpbg)(recoveredValue3)).spr_u2534_((int)(recoveredValue66));
                        ((com.spire.presentation.packages.sprpbg)(recoveredValue24)).spr_u2526__u224C_((com.spire.presentation.packages.sprpbg)(arg2), (int)(recoveredValue19), (long)(recoveredValue67));
                        int recoveredValue68 = (int)(recoveredValue65);
                        int recoveredValue69 = (int)(recoveredValue65);
                        recoveredValue43 = recoveredValue68;
                        recoveredValue44 = recoveredValue69;
                        continue looprecoveredValue45;
                     }
                  }
               }
            }
         } else {
            long recoveredValue70 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue27));
            int recoveredValue71 = recoveredValue27 + (1);
            int recoveredValue72 = ((com.spire.presentation.packages.sprpbg)(recoveredValue3)).spr_u257F__u224C_((long)(recoveredValue70), (int)(recoveredValue28), (int)(64));
            int recoveredValue73 = recoveredValue72;
            int recoveredValue74 = (int)(recoveredValue71);
            int recoveredValue75 = (int)(recoveredValue73);
            int recoveredValue76 = (int)(recoveredValue71);
            recoveredValue27 = recoveredValue74;
            recoveredValue28 = recoveredValue75;
            recoveredValue29 = recoveredValue76;
            continue looprecoveredValue30;
         }
      }
   }


      public void spr_u250F__u224C_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprpbg arg1, com.spire.presentation.packages.sprpbg arg2) {
      com.spire.presentation.packages.sprpeg recoveredValue0 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222E_;
      ((com.spire.presentation.packages.sprpeg)(recoveredValue0)).spr_u2510__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprpbg)(arg1), (com.spire.presentation.packages.sprpbg)(arg2));
      return;
   }


      public int spr_u257A__u224C_(com.spire.presentation.packages.sprpbg arg0, int arg1, com.spire.presentation.packages.sprpbg arg2, int arg3) {
      com.spire.presentation.packages.sprpbg recoveredValue2 = new com.spire.presentation.packages.sprpbg((int)((((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_)));
      com.spire.presentation.packages.sprpbg recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprpbg recoveredValue6 = new com.spire.presentation.packages.sprpbg((int)((((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_)));
      com.spire.presentation.packages.sprpbg recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprpbg recoveredValue9 = new com.spire.presentation.packages.sprpbg((com.spire.presentation.packages.sprpbg)(arg0));
      com.spire.presentation.packages.sprpbg recoveredValue10 = recoveredValue9;
      int recoveredValue11 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
      int recoveredValue12 = (arg3 * recoveredValue11);
      this.spr_u257C__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue7), (com.spire.presentation.packages.sprpbg)(arg2), (int)(recoveredValue12));
      int recoveredValue13 = (int)(arg1);
      int recoveredValue14 = (int)(arg1);
      looprecoveredValue15: while (true) {
         if (recoveredValue14 < arg3) {
            int recoveredValue16 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
            int recoveredValue17 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u232E__u2247_((int)(recoveredValue13), (int)(1), (int)(recoveredValue16));
            int recoveredValue18 = recoveredValue17;
            return (int)(recoveredValue17);
         } else {
            int recoveredValue19 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
            int recoveredValue20 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u232E__u2247_((int)(recoveredValue13), (int)(arg3), (int)(recoveredValue19));
            int recoveredValue21 = recoveredValue20;
            if (recoveredValue20 >= arg3) {
               int recoveredValue22 = (recoveredValue21 - arg3);
               int recoveredValue23 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
               int recoveredValue24 = (recoveredValue22 * recoveredValue23);
               ((com.spire.presentation.packages.sprpbg)(recoveredValue10)).spr_u2531__u224C_((int)(recoveredValue24));
               int recoveredValue25 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
               int recoveredValue26 = (recoveredValue21 * recoveredValue25);
               ((com.spire.presentation.packages.sprrtf)(this)).spr_u2243__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue3), (com.spire.presentation.packages.sprpbg)(arg0), (int)(recoveredValue26), (com.spire.presentation.packages.sprpbg)(recoveredValue7));
               int recoveredValue27 = recoveredValue21 + (-1);
               this.spr_u2510__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue10), (com.spire.presentation.packages.sprpbg)(recoveredValue3), (com.spire.presentation.packages.sprpbg)(arg2), (int)(0), (int)(arg3));
               int recoveredValue28 = (int)(recoveredValue27);
               int recoveredValue29 = (int)(recoveredValue27);
               recoveredValue13 = recoveredValue28;
               recoveredValue14 = recoveredValue29;
               continue looprecoveredValue15;
            } else {
               int recoveredValue30 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
               int recoveredValue31 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u232E__u2247_((int)(recoveredValue21), (int)(1), (int)(recoveredValue30));
               int recoveredValue32 = recoveredValue31;
               return (int)(recoveredValue31);
            }
         }
      }
   }


      public void spr_u252A__u224C_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprpbg arg1) {
      com.spire.presentation.packages.sprpbg recoveredValue2 = new com.spire.presentation.packages.sprpbg((int)((((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_)));
      com.spire.presentation.packages.sprpbg recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2013_;
      int recoveredValue5 = (recoveredValue4 + 1);
      int recoveredValue6 = (recoveredValue5 >>> 1);
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
      ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u00A9__u2247_((com.spire.presentation.packages.sprpbg)(arg1), (int)(recoveredValue8));
      int recoveredValue9 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u201C_;
      int recoveredValue10 = recoveredValue9;
      int recoveredValue11 = 1;
      int recoveredValue12 = (int)(recoveredValue10);
      int recoveredValue13 = (int)(recoveredValue11);
      int recoveredValue14 = (int)(recoveredValue10);
      looprecoveredValue15: while (true) {
         if (recoveredValue14 == -1) {
            return;
         } else {
            int recoveredValue16 = (recoveredValue13 << 1);
            int recoveredValue17 = recoveredValue16;
            this.spr_u2590__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue3), (com.spire.presentation.packages.sprpbg)(arg0));
            int recoveredValue18 = 1;
            int recoveredValue19 = (int)(recoveredValue18);
            int recoveredValue20 = (int)(1);
            looprecoveredValue21: while (true) {
               if (recoveredValue20 >= recoveredValue17) {
                  int recoveredValue22 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2532__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue3), (int)(recoveredValue22));
                  int recoveredValue23 = (recoveredValue7 >>> recoveredValue12);
                  int recoveredValue24 = recoveredValue23;
                  int recoveredValue25 = (recoveredValue23 & 1);
                  joinrecoveredValue26: {
            if (recoveredValue25 == 0) {
                     
                     break joinrecoveredValue26;
                  } else {
                     this.spr_u2590__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue3), (com.spire.presentation.packages.sprpbg)(arg0));
                     this.spr_u2590__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprpbg)(recoveredValue3));
                     int recoveredValue28 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222D_;
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2532__u224C_((com.spire.presentation.packages.sprpbg)(arg1), (int)(recoveredValue28));
                     
                     break joinrecoveredValue26;
                  }
                  }
                  int recoveredValue30 = recoveredValue12 + (-1);
                  int recoveredValue31 = (int)(recoveredValue30);
                  int recoveredValue32 = (int)(recoveredValue24);
                  int recoveredValue33 = (int)(recoveredValue30);
                  recoveredValue12 = recoveredValue31;
                  recoveredValue13 = recoveredValue32;
                  recoveredValue14 = recoveredValue33;
                  continue looprecoveredValue15;
               } else {
                  int recoveredValue34 = recoveredValue19 + (1);
                  this.spr_u2590__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue3), (com.spire.presentation.packages.sprpbg)(recoveredValue3));
                  int recoveredValue35 = (int)(recoveredValue34);
                  int recoveredValue36 = (int)(recoveredValue34);
                  recoveredValue19 = recoveredValue35;
                  recoveredValue20 = recoveredValue36;
                  continue looprecoveredValue21;
               }
            }
         }
      }
   }


   public int spr_uFE34__u224C_(byte[] arg0, int arg1, byte[] arg2, com.spire.presentation.packages.sprvvf arg3, com.spire.presentation.packages.sprvvf arg4) {
      com.spire.presentation.packages.sprpbg recoveredValue2 = new com.spire.presentation.packages.sprpbg((int)((((com.spire.presentation.packages.sprrtf)(this)).spr_u2501_)));
      com.spire.presentation.packages.sprpbg recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprpbg recoveredValue6 = new com.spire.presentation.packages.sprpbg((int)((((com.spire.presentation.packages.sprrtf)(this)).spr_u06E9_)));
      com.spire.presentation.packages.sprpbg recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprpbg recoveredValue10 = new com.spire.presentation.packages.sprpbg((int)((((com.spire.presentation.packages.sprrtf)(this)).spr_u06E9_)));
      com.spire.presentation.packages.sprpbg recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprpbg recoveredValue13 = new com.spire.presentation.packages.sprpbg((com.spire.presentation.packages.sprpbg)(recoveredValue7));
      com.spire.presentation.packages.sprpbg recoveredValue14 = recoveredValue13;
      com.spire.presentation.packages.sprpbg recoveredValue16 = new com.spire.presentation.packages.sprpbg((com.spire.presentation.packages.sprpbg)(recoveredValue11));
      com.spire.presentation.packages.sprpbg recoveredValue17 = recoveredValue16;
      byte[] recoveredValue18 = new byte[64];
      byte[] recoveredValue19 = recoveredValue18;
      com.spire.presentation.packages.sprpbg recoveredValue24 = new com.spire.presentation.packages.sprpbg((int)((((((com.spire.presentation.packages.sprrtf)(this)).spr_u2511_) * (((com.spire.presentation.packages.sprrtf)(this)).spr_u233C_)))));
      com.spire.presentation.packages.sprpbg recoveredValue25 = recoveredValue24;
      int recoveredValue26 = 0;
      long recoveredValue27 = ((com.spire.presentation.packages.sprvvf)(arg4)).spr_u2500_();
      long recoveredValue28 = recoveredValue27;
      ((com.spire.presentation.packages.sprvvf)(arg4)).spr_u25CF__u224C_((int)(1));
      this.spr_u3020__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue3), (byte[])(arg2));
      this.spr_u2515__u2247_((com.spire.presentation.packages.sprpbg)(recoveredValue25), (int)(0), (int)(64), (byte[])(arg0), (int)(recoveredValue26), (int)(arg1), (byte[])(recoveredValue19));
      int recoveredValue29 = 1;
      int recoveredValue30 = (int)(recoveredValue29);
      int recoveredValue31 = (int)(1);
      looprecoveredValue32: while (true) {
         int recoveredValue33 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2511_;
         if (recoveredValue31 >= recoveredValue33) {
            int recoveredValue34 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233C_;
            int recoveredValue35 = (recoveredValue30 - 1);
            int recoveredValue36 = (recoveredValue34 * recoveredValue35);
            int recoveredValue37 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
            int recoveredValue38 = (recoveredValue36 + recoveredValue37);
            int recoveredValue39 = (recoveredValue38 - 1);
            long recoveredValue40 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233B_;
            ((com.spire.presentation.packages.sprpbg)(recoveredValue25)).spr_u203B__u224C_((int)(recoveredValue39), (long)(recoveredValue40));
            this.spr_u00B6__u2247_((com.spire.presentation.packages.sprpbg)(recoveredValue14), (com.spire.presentation.packages.sprpbg)(recoveredValue3), (com.spire.presentation.packages.sprvvf)(arg3), (com.spire.presentation.packages.sprvvf)(arg4));
            int recoveredValue41 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2247_;
            ((com.spire.presentation.packages.sprpbg)(recoveredValue14)).spr_u2042__u2247_((int)(recoveredValue41), (long)(recoveredValue28));
            int recoveredValue42 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2511_;
            int recoveredValue43 = (recoveredValue42 - 1);
            int recoveredValue44 = recoveredValue43;
            int recoveredValue45 = (int)(recoveredValue44);
            int recoveredValue46 = (int)(recoveredValue43);
            looprecoveredValue47: while (true) {
               if (recoveredValue46 <= 0) {
                  int recoveredValue48 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                  int recoveredValue49 = ((com.spire.presentation.packages.sprpbg)(recoveredValue14)).spr_u2540__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue25), (int)(recoveredValue48));
                  return (int)(recoveredValue49);
               } else {
                  int recoveredValue50 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233C_;
                  int recoveredValue51 = (recoveredValue45 * recoveredValue50);
                  int recoveredValue52 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                  ((com.spire.presentation.packages.sprpbg)(recoveredValue14)).spr_u2023__u2247_((com.spire.presentation.packages.sprpbg)(recoveredValue25), (int)(recoveredValue51), (int)(recoveredValue52));
                  int recoveredValue53 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u06E9_;
                  int recoveredValue54 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2511_;
                  int recoveredValue55 = (recoveredValue54 - 1);
                  int recoveredValue56 = (recoveredValue55 - recoveredValue45);
                  int recoveredValue57 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2021_;
                  int recoveredValue58 = (recoveredValue56 * recoveredValue57);
                  int recoveredValue59 = (recoveredValue53 + recoveredValue58);
                  int recoveredValue60 = recoveredValue59;
                  int recoveredValue61 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                  int recoveredValue62 = (recoveredValue61 - 1);
                  long recoveredValue63 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233B_;
                  ((com.spire.presentation.packages.sprpbg)(recoveredValue14)).spr_u203B__u224C_((int)(recoveredValue62), (long)(recoveredValue63));
                  int recoveredValue64 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                  int recoveredValue65 = (recoveredValue64 - 1);
                  long recoveredValue66 = ((com.spire.presentation.packages.sprpbg)(recoveredValue3)).spr_u2534_((int)(recoveredValue60));
                  ((com.spire.presentation.packages.sprpbg)(recoveredValue14)).spr_u2042__u2247_((int)(recoveredValue65), (long)(recoveredValue66));
                  int recoveredValue67 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2021_;
                  if (recoveredValue67 == 1) {
                     this.spr_u00B6__u2247_((com.spire.presentation.packages.sprpbg)(recoveredValue17), (com.spire.presentation.packages.sprpbg)(recoveredValue14), (com.spire.presentation.packages.sprvvf)(arg3), (com.spire.presentation.packages.sprvvf)(arg4));
                     int recoveredValue68 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2247_;
                     int recoveredValue69 = recoveredValue45 + (-1);
                     ((com.spire.presentation.packages.sprpbg)(recoveredValue17)).spr_u2042__u2247_((int)(recoveredValue68), (long)(recoveredValue28));
                     ((com.spire.presentation.packages.sprpbg)(recoveredValue17)).spr_u258A__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue14));
                     int recoveredValue70 = (int)(recoveredValue69);
                     int recoveredValue71 = (int)(recoveredValue69);
                     recoveredValue45 = recoveredValue70;
                     recoveredValue46 = recoveredValue71;
                     continue looprecoveredValue47;
                  } else {
                     int recoveredValue72 = recoveredValue60 + (1);
                     int recoveredValue73 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
                     int recoveredValue74 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2021_;
                     int recoveredValue75 = (recoveredValue74 - 1);
                     ((com.spire.presentation.packages.sprpbg)(recoveredValue14)).spr_u322D__u20DF__u224C_((int)(recoveredValue73), (com.spire.presentation.packages.sprpbg)(recoveredValue3), (int)(recoveredValue72), (int)(recoveredValue75));
                     this.spr_u00B6__u2247_((com.spire.presentation.packages.sprpbg)(recoveredValue17), (com.spire.presentation.packages.sprpbg)(recoveredValue14), (com.spire.presentation.packages.sprvvf)(arg3), (com.spire.presentation.packages.sprvvf)(arg4));
                     int recoveredValue76 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2247_;
                     int recoveredValue77 = recoveredValue45 + (-1);
                     ((com.spire.presentation.packages.sprpbg)(recoveredValue17)).spr_u2042__u2247_((int)(recoveredValue76), (long)(recoveredValue28));
                     ((com.spire.presentation.packages.sprpbg)(recoveredValue17)).spr_u258A__u224C_((com.spire.presentation.packages.sprpbg)(recoveredValue14));
                     int recoveredValue78 = (int)(recoveredValue77);
                     int recoveredValue79 = (int)(recoveredValue77);
                     recoveredValue45 = recoveredValue78;
                     recoveredValue46 = recoveredValue79;
                     continue looprecoveredValue47;
                  }
               }
            }
         } else {
            int recoveredValue80 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233C_;
            int recoveredValue81 = (recoveredValue30 * recoveredValue80);
            int recoveredValue82 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222C_;
            this.spr_u2515__u2247_((com.spire.presentation.packages.sprpbg)(recoveredValue25), (int)(recoveredValue81), (int)(64), (byte[])(recoveredValue19), (int)(0), (int)(recoveredValue82), (byte[])(recoveredValue19));
            int recoveredValue83 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233C_;
            int recoveredValue84 = (recoveredValue30 - 1);
            int recoveredValue85 = (recoveredValue83 * recoveredValue84);
            int recoveredValue86 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2023_;
            int recoveredValue87 = (recoveredValue85 + recoveredValue86);
            int recoveredValue88 = (recoveredValue87 - 1);
            int recoveredValue89 = recoveredValue30 + (1);
            long recoveredValue90 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u233B_;
            ((com.spire.presentation.packages.sprpbg)(recoveredValue25)).spr_u203B__u224C_((int)(recoveredValue88), (long)(recoveredValue90));
            int recoveredValue91 = (int)(recoveredValue89);
            int recoveredValue92 = (int)(recoveredValue89);
            recoveredValue30 = recoveredValue91;
            recoveredValue31 = recoveredValue92;
            continue looprecoveredValue32;
         }
      }
   }

      public void spr_u21AE__u224C_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprpbg arg1, com.spire.presentation.packages.sprpbg arg2, int arg3) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprpbg)(arg2)).spr_u250D__uFEFF__u2014_();
      int recoveredValue1 = recoveredValue0;
      ((com.spire.presentation.packages.sprpbg)(arg2)).spr_u25CF__u224C_((int)(arg3));
      com.spire.presentation.packages.sprpeg recoveredValue2 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222E_;
      com.spire.presentation.packages.sprpbg recoveredValue3 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232D_;
      ((com.spire.presentation.packages.sprpeg)(recoveredValue2)).spr_u224B__u2247_((com.spire.presentation.packages.sprpbg)(recoveredValue3), (com.spire.presentation.packages.sprpbg)(arg1), (com.spire.presentation.packages.sprpbg)(arg2));
      com.spire.presentation.packages.sprecg recoveredValue4 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2510_;
      long[] recoveredValue5 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u201D_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2031_;
      com.spire.presentation.packages.sprpbg recoveredValue7 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232D_;
      long[] recoveredValue8 = ((com.spire.presentation.packages.sprpbg)(recoveredValue7)).spr_u201D_;
      ((com.spire.presentation.packages.sprecg)(recoveredValue4)).spr_u215F__u224C_((long[])(recoveredValue5), (int)(recoveredValue6), (long[])(recoveredValue8));
      ((com.spire.presentation.packages.sprpbg)(arg2)).spr_u2531__u224C_((int)(recoveredValue1));
      return;
   }


   public void spr_u258E__u224C_/* $VF was: spr▎≌ */(sprpbg sprpbg, int i) {
      sprpbg sprpbgx = new sprpbg(this.spr_u222D_);
      sprpbg sprpbgxx = new sprpbg(this.spr_u222D_);
      sprpbg sprpbgxxx = new sprpbg();
      sprpbg sprpbgxxxx = new sprpbg();
      int i1;
      int j1 = i1 = sprqbg.spr_u250B__u224C_/* $VF was: spr┋≌ */(i - 1);

      for (int i3 = j1; i3 > 1; i3 = j1 >>>= 1) {
         int k = i / (j1 << 1);
         int l = Math.max(0, i - (j1 << 1) * k - j1);
         i3 = 0;
         sprpbgxxx.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(sprpbg);
         sprpbgxxxx.spr_u2521__u224C_/* $VF was: spr┡≌ */(sprpbg, j1 * this.spr_u222D_);

         for (int j = 0; i3 < k; i3 = j) {
            this.spr_u2534__u224C_/* $VF was: spr┴≌ */(sprpbgxxx, sprpbgxxxx, sprpbgxx, j1, 1);
            sprpbgxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(j1 * this.spr_u222D_);
            j++;
            sprpbgxxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(j1 * this.spr_u222D_);
         }

         this.spr_u2534__u224C_/* $VF was: spr┴≌ */(sprpbgxxx, sprpbgxxxx, sprpbgxx, l, 1);
         int k1 = i1;
         int l1 = 0;

         for (int j2 = k1; j2 > j1; j2 = k1 >>>= 1) {
            for (int k2 = l1; k2 < i - k1; k2 = ++l1) {
               if ((l1 & j1) == 0) {
                  sprpbgxxxx.spr_u2521__u224C_/* $VF was: spr┡≌ */(sprpbg, (l1 + j1) * this.spr_u222D_);
                  this.spr_u201C__u224C_/* $VF was: spr“≌ */(sprpbgx, sprpbgxxxx, sprpbg, sprpbgxxx, sprpbgxx, k1, l1);
                  sprpbgxxxx.spr_u00A9__u2247_/* $VF was: spr©≇ */(sprpbgx, this.spr_u222D_);
               }
            }
         }
      }

      sprpbgxxx.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(sprpbg);
      sprpbgxxxx.spr_u2521__u224C_/* $VF was: spr┡≌ */(sprpbg, this.spr_u222D_);
      this.spr_u2534__u224C_/* $VF was: spr┴≌ */(sprpbgxxx, sprpbgxxxx, sprpbgxx, i - 1, 2);
      sprpbgxxxx.spr_u2521__u224C_/* $VF was: spr┡≌ */(sprpbg, this.spr_u222D_);
      int i2 = i1;
      byte b0 = 0;

      for (int l2 = i2; l2 > 1; l2 = i2 >>>= 1) {
         for (byte b1 = b0; b1 < i - i2; b1 = b0) {
            this.spr_u201C__u224C_/* $VF was: spr“≌ */(sprpbgx, sprpbgxxxx, sprpbg, sprpbgxxx, sprpbgxx, i2, b0);
            sprpbgxxxx.spr_u00A9__u2247_/* $VF was: spr©≇ */(sprpbgx, this.spr_u222D_);
            b0 += 2;
            sprpbgxxxx.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_ << 1);
         }
      }
   }

   public int spr_u25CF__u2243_/* $VF was: spr●≃ */(byte[] abyte, byte[] abyte1, byte[] abyte2) {
      sprvvf sprvvfxx = new sprvvf(abyte);
      long j = 0L;
      if (this.spr_u2042_ != 0 && this.spr_u21A0_ > 1) {
         sprvvf sprvvfx = new sprvvf(sprvvfxx);
         int j1 = 0;
         sprvvfx.spr_u2544__u224C_/* $VF was: spr╄≌ */(this.spr_u2508_ - 1);

         for (int i = 0; j1 < this.spr_u21A0_ - 1; j1 = i) {
            sprvvfx.spr_u2544__u224C_/* $VF was: spr╄≌ */(this.spr_u2500_);
            long k1 = (sprvvfx.spr_u2020__u21A1_/* $VF was: spr†↡ */() & 255L) >>> this.spr_u2042_;
            int l1 = i * this.spr_u21C7_;
            i++;
            j ^= k1 << l1;
         }
      }

      if (this.spr_u21A0_ == 0) {
         sprpbg sprpbgx = new sprpbg(this.spr_u2501_);
         sprpbg sprpbgx__local1514_17 = new sprpbg(this.spr_u06E9_);
         sprpbg sprpbgxx = new sprpbg(sprpbgx__local1514_17);
         sprpbg sprpbgxxx = new sprpbg(this.spr_u233C_);
         sprpbgx__local1514_17.spr_u2339__u2247_/* $VF was: spr⌹≇ */(0, abyte2, 0, this.spr_u2505_);
         byte[] abyte4 = new byte[64];
         boolean flag = true;
         byte[] abyte3 = abyte4;
         this.spr_u2515__u2247_/* $VF was: spr┕≇ */(sprpbgxxx, 0, 64, abyte1, 0, abyte1.length, abyte3);
         this.spr_u25A2__u224C_/* $VF was: spr▢≌ */(sprpbgxx, sprpbgx__local1514_17, sprvvfxx);
         return sprpbgxx.spr_u2540__u224C_/* $VF was: spr╀≌ */(sprpbgxxx, this.spr_u2023_);
      }

      sprpbg sprpbgxxxx = new sprpbg(1 + this.spr_u224C_ * this.spr_u21A0_);
      long k = 0L;
      sprvvf sprvvfx = new sprvvf(sprvvfxx);

      int l;
      for (int i1 = l = 0; i1 < this.spr_u21A0_ - 1; i1 = l) {
         sprvvfx.spr_u2447__u224C_/* $VF was: spr⑇≌ */(this.spr_u2508_ + l * this.spr_u2500_);
         k ^= this.spr_u2021__u2247_/* $VF was: spr‡≇ */(new sprpbg(sprpbgxxxx, 1 + l * this.spr_u224C_), sprvvfx) << l++;
      }

      sprpbg sprpbgx;
      label36: {
         sprvvfx.spr_u2447__u224C_/* $VF was: spr⑇≌ */(this.spr_u2508_ + l * this.spr_u2500_);
         k ^= this.spr_u203C__u2247_/* $VF was: spr‼≇ */(new sprpbg(sprpbgxxxx, 1 + l * this.spr_u224C_), sprvvfx) << l;
         if (this.spr_u2042_ != 0) {
            if (this.spr_u232B_ == 0) {
               sprpbgx = sprpbgxxxx;
               sprpbgxxxx.spr_u2042__u2247_/* $VF was: spr⁂≇ */((l + 1) * this.spr_u224C_, j << 64 - this.spr_u2031_);
               break label36;
            }

            if (this.spr_u232B_ > this.spr_u2031_) {
               sprpbgx = sprpbgxxxx;
               sprpbgxxxx.spr_u2042__u2247_/* $VF was: spr⁂≇ */((l + 1) * this.spr_u224C_, j << this.spr_u232B_ - this.spr_u2031_);
               break label36;
            }

            if (this.spr_u232B_ == this.spr_u2031_) {
               sprpbgx = sprpbgxxxx;
               sprpbgxxxx.spr_u00AC__u224C_/* $VF was: spr¬≌ */((l + 1) * this.spr_u224C_, j);
               break label36;
            }

            sprpbgxxxx.spr_u2042__u2247_/* $VF was: spr⁂≇ */((l + 1) * this.spr_u224C_ - 1, j << 64 - (this.spr_u2031_ - this.spr_u232B_));
            sprpbgxxxx.spr_u00AC__u224C_/* $VF was: spr¬≌ */((l + 1) * this.spr_u224C_, j >>> this.spr_u2031_ - this.spr_u232B_);
         }

         sprpbgx = sprpbgxxxx;
      }

      sprpbgx.spr_u2247__u224C_/* $VF was: spr≇≌ */(k << this.spr_u244A_ - this.spr_u21A0_);
      return this.spr_uFE34__u224C_/* $VF was: spr︴≌ */(abyte1, abyte1.length, abyte2, sprvvfxx, new sprvvf(sprpbgxxxx));
   }

      public void spr_u2157__u224C_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprpbg arg1, com.spire.presentation.packages.sprpbg arg2) {
      com.spire.presentation.packages.sprpeg recoveredValue0 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222E_;
      com.spire.presentation.packages.sprpbg recoveredValue1 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232D_;
      ((com.spire.presentation.packages.sprpeg)(recoveredValue0)).spr_u224B__u2247_((com.spire.presentation.packages.sprpbg)(recoveredValue1), (com.spire.presentation.packages.sprpbg)(arg1), (com.spire.presentation.packages.sprpbg)(arg2));
      com.spire.presentation.packages.sprecg recoveredValue2 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2510_;
      long[] recoveredValue3 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u201D_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2031_;
      com.spire.presentation.packages.sprpbg recoveredValue5 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232D_;
      long[] recoveredValue6 = ((com.spire.presentation.packages.sprpbg)(recoveredValue5)).spr_u201D_;
      ((com.spire.presentation.packages.sprecg)(recoveredValue2)).spr_u215F__u224C_((long[])(recoveredValue3), (int)(recoveredValue4), (long[])(recoveredValue6));
      return;
   }


   private void spr_u246B__u224C_(sprpbg arg0, int arg1, sprpbg arg2) {
      arg1 += arg0.spr_u250D__uFEFF__u2014_();
      this.spr_u2510_.spr_u2509__u224C_(arg0.spr_u201D_, arg1, arg2.spr_u201D_);
   }

   private void spr_u2515__u2247_(sprpbg arg0, int arg1, int arg2, byte[] arg3, int arg4, int arg5, byte[] arg6) {
      this.spr_u250C_.spr_u2449_(arg3, arg4, arg5);
      this.spr_u250C_.spr_u257E_(arg6, 0);
      arg0.spr_u2339__u2247_(arg1, arg6, 0, arg2);
   }

   private void spr_u222E__u224C_(sprpbg arg0, sprpbg arg1, sprpbg arg2, sprpbg arg3, int arg4, int arg5) {
      int var7;
      for(int var10000 = var7 = arg4; var10000 < arg5; var10000 = var7) {
         arg0.spr_u2594__u224C_(0, this.spr_u222D_);
         arg1.spr_uFE3C__u2247_(arg2);
         ++var7;
         this.spr_u21A1__u2247_(arg0, arg3, arg1, 0, this.spr_u2339_);
         arg3.spr_u25CF__u224C_(this.spr_u06E9_);
      }

   }

   private void spr_u25A1__u224C_(sprpbg arg0, sprpbg arg1, sprpbg arg2, int arg3, int arg4) {
      int var6;
      for(int var10000 = var6 = arg3; var10000 < arg4; var10000 = var6) {
         ++var6;
         this.spr_u21A1__u2247_(arg0, arg1, arg2, 0, this.spr_u2339_);
      }

   }

   private void spr_u2590__u224C_(sprpbg arg0, sprpbg arg1) {
      this.spr_u222E_.spr_u2122__u2247_(this.spr_u232D_.spr_u201D_, arg1.spr_u201D_, arg1.spr_u2031_);
      this.spr_u2510_.spr_u2509__u224C_(arg0.spr_u201D_, arg0.spr_u2031_, this.spr_u232D_.spr_u201D_);
   }

   private void spr_u21A1__u224C_(sprpbg arg0, int arg1, sprpbg arg2, int arg3) {
      arg3 += arg2.spr_u2031_;
      this.spr_u222E_.spr_u2122__u2247_(this.spr_u232D_.spr_u201D_, arg2.spr_u201D_, arg3);
      this.spr_u246B__u224C_(arg0, arg1, this.spr_u232D_);
   }

   private void spr_u21A1__u2247_(sprpbg arg0, sprpbg arg1, sprpbg arg2, int arg3, int arg4) {
      int var6;
      for(int var10000 = var6 = arg3; var10000 < arg4; var10000 = var6) {
         long var10003 = arg1.spr_u2534_(var6);
         ++var6;
         this.spr_u2554__u224C_(arg2, arg0, var10003, 0, 64);
      }

      if (this.spr_u232B_ != 0) {
         this.spr_u2554__u224C_(arg2, arg0, arg1.spr_u2534_(arg4), 0, this.spr_u232B_);
      }

      arg0.spr_u25CF__u224C_(this.spr_u222D_);
   }

   private void spr_u2582__u224C_(sprpbg arg0, sprpbg arg1, sprpbg arg2) {
      this.spr_u3180__u224C_(arg0, arg1, new sprpbg(arg2, this.spr_u222D_), sprpcg.spr_u2031_);
      arg0.spr_u2532__u224C_(arg2, this.spr_u222D_);
      arg2.spr_u25CF__u224C_(this.spr_u2019_);
   }

   private void spr_u2534__u224C_(sprpbg arg0, sprpbg arg1, sprpbg arg2, int arg3, int arg4) {
      int var6 = this.spr_u222D_ * arg4;

      int var7;
      for(int var10000 = var7 = 0; var10000 < arg3; var10000 = var7 += arg4) {
         this.spr_u232B__u2247_(arg0, arg1, arg2);
         arg0.spr_u25CF__u224C_(var6);
         arg1.spr_u25CF__u224C_(var6);
      }

   }

   private void spr_u2554__u224C_(sprpbg arg0, sprpbg arg1, long arg2, int arg3, int arg4) {
      int var7;
      for(int var10000 = var7 = arg3; var10000 < arg4; var10000 = var7) {
         arg1.spr_u2526__u224C_(arg0, this.spr_u222D_, -(arg2 & 1L));
         ++var7;
         arg2 >>>= 1;
      }

   }


   private void spr_u2476__u2247_/* $VF was: spr⑶≇ */(sprpbg arg0, sprpbg arg1, sprpbg arg2, int arg3) {
      this.spr_u2022__u2247_/* $VF was: spr•≇ */(arg0, arg2, arg1, arg3);
      arg0.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
      arg1.spr_u25CF__u224C_/* $VF was: spr●≌ */((arg3 + this.spr_u222F_ + 1) * this.spr_u222D_);
   }


   private void spr_u2519__u2247_/* $VF was: spr┙≇ */(sprpbg arg0, int arg1, int arg2, sprfbg arg3, sprpbg arg4) {
      int var6;
      for (int var10000 = var6 = arg1; var10000 < arg2; var10000 = var6) {
         this.spr_u2595__u224C_/* $VF was: spr▕≌ */(arg0, this.spr_u2507_ - 1);
         int var10002 = this.spr_u2507_ - 1 << 1;
         int var10003 = this.spr_u2507_ - 1 << 1;
         var6++;
         this.spr_u2019__u2247_/* $VF was: spr’≇ */(arg0, var10002, var10003, this.spr_u2507_, arg3, arg4);
      }
   }


   private void spr_u233E__u2247_/* $VF was: spr⌾≇ */(sprpbg arg0, sprpbg arg1, int arg2) {
      if (arg2 == 1) {
         arg0.spr_u00A9__u2247_/* $VF was: spr©≇ */(arg1, this.spr_u222D_);
      } else if ((this.spr_u2013_ & 1) != 0 && arg2 == 2) {
         this.spr_u21A0__u2247_/* $VF was: spr↠≇ */(arg0, arg1);
      } else {
         sprpbg var7 = new sprpbg(((arg2 << 1) - 1) * this.spr_u222D_);
         sprpbg var8 = new sprpbg(arg2 * this.spr_u222D_);
         sprpbg var9 = new sprpbg((arg2 + 1) * this.spr_u222D_);
         sprpbg var10 = new sprpbg(this.spr_u222D_);

         int var4;
         int var5;
         do {
            var7.spr_u2594__u224C_/* $VF was: spr▔≌ */(0, ((arg2 << 1) - 1) * this.spr_u222D_);
            var8.spr_u2594__u224C_/* $VF was: spr▔≌ */(0, arg2 * this.spr_u222D_);

            do {
               var8.spr_u2515__u224C_/* $VF was: spr┕≌ */(this.spr_u222D_, this.spr_u00A7_, this.spr_u21A1_);
               var8.spr_u203B__u224C_/* $VF was: spr※≌ */((this.spr_u222D_ << 1) - 1, this.spr_uFE34_);
            } while (var8.spr_u2440__u2247_/* $VF was: spr⑀≇ */(this.spr_u222D_, this.spr_u222D_) != 0);

            var9.spr_u00A9__u2247_/* $VF was: spr©≇ */(arg1, (arg2 + 1) * this.spr_u222D_);
            this.spr_u2507__u224C_/* $VF was: spr┇≌ */(var8, var7, var9, arg2);
            int var6 = var8.spr_u232E__u2247_/* $VF was: spr⌮≇ */(arg2 - 1, 1, this.spr_u222D_);
            var5 = this.spr_u2513__u2247_/* $VF was: spr┓≇ */(var9, arg2, var8, var6);
            var4 = this.spr_u00AE_;
         } while (var5 == 0 || var5 == arg2);

         if (var4 != 0) {
            var8.spr_u258A__u224C_/* $VF was: spr▊≌ */(var9);
         }

         this.spr_u257C__u224C_/* $VF was: spr╼≌ */(var10, var9, var5 * this.spr_u222D_);
         var9.spr_u252E__u224C_/* $VF was: spr┮≌ */(var5 * this.spr_u222D_, this.spr_u222D_);
         this.spr_u2541__u224C_/* $VF was: spr╁≌ */(var9, var10, var5 - 1);
         this.spr_u257E__u224C_/* $VF was: spr╾≌ */(arg1, arg2, var9, var5);
         this.spr_u233E__u2247_/* $VF was: spr⌾≇ */(arg0, var9, var5);
         this.spr_u233E__u2247_/* $VF was: spr⌾≇ */(new sprpbg(arg0, var5 * this.spr_u222D_), new sprpbg(arg1, var5 * this.spr_u222D_), arg2 - var5);
      }
   }


   private void spr_u2031__u2247_/* $VF was: spr‱≇ */(sprpbg arg0, int arg1, int arg2) {
      long var4 = 0L;

      int var6;
      for (int var10000 = var6 = 0; var10000 < arg2; var10000 = var6) {
         arg0.spr_u233B__u224C_/* $VF was: spr⌻≌ */(var4);
         arg0.spr_u203C__u224C_/* $VF was: spr‼≌ */(1L << var6);
         long var7;
         long var10001 = (var7 = var4 << 1) + 1L;
         var6++;
         var4 = var10001;
         arg0.spr_u25CF__u224C_/* $VF was: spr●≌ */(arg1);
      }
   }


   private void spr_u2530__u224C_/* $VF was: spr┰≌ */(sprpbg arg0, sprfbg arg1, sprpbg arg2) {
      sprpbg var4 = new sprpbg();
      sprpbg var5 = new sprpbg(this.spr_u2507_ * this.spr_u222D_);
      sprpbg var6 = new sprpbg();
      sprpbg var10 = new sprpbg((this.spr_u232E_ * this.spr_u2507_ + this.spr_u222B_) * this.spr_u222D_);
      int var8 = this.spr_u222B_ * this.spr_u2243_ - this.spr_u2507_;
      sprpbg var11 = new sprpbg(var10, this.spr_u222D_ * var8);
      var11.spr_u00A9__u2247_/* $VF was: spr©≇ */(arg2, this.spr_u222D_);
      this.spr_u21C7__u2247_/* $VF was: spr⇇≇ */(var11, arg1);
      this.spr_u2019__u2247_/* $VF was: spr’≇ */(var10, var8 - 1 + this.spr_u2507_, var8 - 1, 0, arg1, arg2);

      int var9;
      for (int var10000 = var9 = this.spr_u2243_ + 1; var10000 < this.spr_u2507_; var10000 = var9) {
         var11.spr_u2521__u224C_/* $VF was: spr┡≌ */(var10, this.spr_u2507_ * this.spr_u222D_);
         var11.spr_u2594__u224C_/* $VF was: spr▔≌ */(0, this.spr_u222B_ * this.spr_u222D_);
         var11.spr_u322D__u20DF__u224C_/* $VF was: spr㈭⃟≌ */(this.spr_u222B_ * this.spr_u222D_, var10, 0, this.spr_u2507_ * this.spr_u222D_);
         var10.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(var11);
         int var10002 = this.spr_u222B_ - 1 + this.spr_u2507_;
         int var10003 = this.spr_u222B_ - 1;
         var9++;
         this.spr_u2019__u2247_/* $VF was: spr’≇ */(var10, var10002, var10003, 0, arg1, arg2);
      }

      var10.spr_u250C__u2247_/* $VF was: spr┌≇ */();
      int var17 = 0;
      arg0.spr_u322D__u20DF__u224C_/* $VF was: spr㈭⃟≌ */(0, var10, ((1 << this.spr_u2022_) - this.spr_u2243_) * this.spr_u2507_ * this.spr_u222D_, this.spr_u2507_ * this.spr_u222D_);

      for (int var7 = 0; var17 < (this.spr_u2013_ - this.spr_u2022_ - this.spr_u2030_) / this.spr_u2030_; var17 = ++var7) {
         var17 = 1;
         this.spr_u2508__u2247_/* $VF was: spr┈≇ */(var5, arg0);

         for (int var12 = 1; var17 < this.spr_u2030_; var17 = var12) {
            var12++;
            this.spr_u2508__u2247_/* $VF was: spr┈≇ */(var5, var5);
         }

         var6.spr_u2521__u224C_/* $VF was: spr┡≌ */(var5, this.spr_u2243_ * this.spr_u222D_);
         var17 = 0;
         var11.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(var10);
         var4.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(arg0);

         for (int var15 = 0; var17 < this.spr_u2507_; var17 = var15) {
            this.spr_u251D__u224C_/* $VF was: spr┝≌ */(var4, var11, var6);
            var15++;
            var4.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
            var11.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
         }

         for (var17 = var8 = this.spr_u2243_ + 1; var17 < this.spr_u2507_; var17 = ++var8) {
            var17 = 0;
            var6.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
            var4.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(arg0);

            for (int var16 = 0; var17 < this.spr_u2507_; var17 = var16) {
               this.spr_u2157__u224C_/* $VF was: spr⅗≌ */(var4, var11, var6);
               var16++;
               var4.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
               var11.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
            }
         }

         for (int var22 = var8 = 0; var22 < this.spr_u2243_; var22 = var8) {
            int var10001 = var8 * this.spr_u222B_ * this.spr_u222D_;
            int var23 = var8 * this.spr_u222D_;
            var8++;
            arg0.spr_u2440__u224C_/* $VF was: spr⑀≌ */(var10001, var5, var23, this.spr_u222D_);
         }
      }

      this.spr_u2519__u2247_/* $VF was: spr┙≇ */(arg0, 0, (this.spr_u2013_ - this.spr_u2022_) % this.spr_u2030_, arg1, arg2);
   }


   private void spr_u232B__u2247_/* $VF was: spr⌫≇ */(sprpbg arg0, sprpbg arg1, sprpbg arg2) {
      int var10 = this.spr_u222D_ - 1;
      long var8 = 0L;
      long var4 = 0L;

      for (int var10000 = var10; var10000 > 0; var10000 = var10) {
         long var6 = sprqbg.spr_u251F__u224C_/* $VF was: spr┟≌ */(arg1.spr_u2534_/* $VF was: spr┴ */(var10) ^ arg0.spr_u2534_/* $VF was: spr┴ */(var10));
         var8 |= var6;
         var10--;
         var4 += var8;
      }

      var10 = 0;
      var8 = 0L;

      for (int var14 = var10; var14 < this.spr_u222D_; var14 = var10) {
         long var11 = sprqbg.spr_u2326__u2247_/* $VF was: spr⌦≇ */(var10 ^ var4);
         long var10001 = -var11;
         long var10002 = sprqbg.spr_u2586__u224C_/* $VF was: spr▆≌ */(arg1.spr_u2534_/* $VF was: spr┴ */(var10), arg0.spr_u2534_/* $VF was: spr┴ */(var10));
         var10++;
         var8 |= var10001 & var10002;
      }

      arg2.spr_u2243__u2247_/* $VF was: spr≃≇ */(arg0, arg1, -var8, this.spr_u222D_);
   }


   private int spr_u2327__u224C_/* $VF was: spr⌧≌ */(sprpbg arg0, sprpbg arg1, sprpbg arg2, sprpbg arg3, int arg4, int arg5, int arg6, int arg7, int arg8) {
      int var11;
      for (int var10000 = var11 = 0; var10000 < arg6; var10000 = var11) {
         var10000 = arg4;
         arg0.spr_u2042__u2247_/* $VF was: spr⁂≇ */(arg5, 1L << var11);
         arg1.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(arg0);
         arg2.spr_uFE3C__u2247_/* $VF was: spr︼≇ */(arg3);

         for (int var10 = arg4; var10000 < arg7; var10000 = var10) {
            arg1.spr_u25CF__u224C_/* $VF was: spr●≌ */(arg8);
            arg2.spr_u25CF__u224C_/* $VF was: spr●≌ */((var10 >>> 6) + 1);
            int var10002 = arg5 + 1;
            long var10003 = arg2.spr_u2500_/* $VF was: spr─ */() >>> var11;
            var10++;
            arg1.spr_u252D__u224C_/* $VF was: spr┭≌ */(arg0, var10002, -(var10003 & 1L));
         }

         arg0.spr_u25CF__u224C_/* $VF was: spr●≌ */(arg8);
         var11++;
         arg3.spr_u25CF__u224C_/* $VF was: spr●≌ */(arg5 + 1);
         arg4++;
      }

      return arg4;
   }


   private void spr_u2510__u224C_/* $VF was: spr┐≌ */(sprpbg arg0, sprpbg arg1, sprpbg arg2, int arg3, int arg4) {
      int var6 = arg3;
      int var7 = arg3 * this.spr_u222D_;

      for (int var10000 = var6; var10000 < arg4; var10000 = var6) {
         var6++;
         this.spr_u21AE__u224C_/* $VF was: spr↮≌ */(arg0, arg1, arg2, var7);
         arg0.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
         var7 += this.spr_u222D_;
      }
   }


   private void spr_u2541__u224C_/* $VF was: spr╁≌ */(sprpbg arg0, sprpbg arg1, int arg2) {
      sprpbg var4 = new sprpbg(arg0, arg2 * this.spr_u222D_);

      int var5;
      for (int var10000 = var5 = arg2; var10000 != -1; var10000 = var5) {
         this.spr_u251D__u224C_/* $VF was: spr┝≌ */(var4, var4, arg1);
         var5--;
         var4.spr_u25CF__u224C_/* $VF was: spr●≌ */(-this.spr_u222D_);
      }
   }


   private void spr_u2022__u2247_/* $VF was: spr•≇ */(sprpbg arg0, sprpbg arg1, sprpbg arg2, int arg3) {
      sprpbg var5 = new sprpbg(this.spr_u203C_);
      int var6 = arg1.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
      int var7 = arg2.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
      this.spr_u250E__u224C_/* $VF was: spr┎≌ */(var5, arg1, arg2);
      this.spr_u2505__u224C_/* $VF was: spr┅≌ */(var5, arg1, arg2, arg3 - 1);
      this.spr_u246B__u224C_/* $VF was: spr⑫≌ */(arg0, 0, var5);
      arg1.spr_u2531__u224C_/* $VF was: spr┱≌ */(var6);
      arg2.spr_u2531__u224C_/* $VF was: spr┱≌ */(var7);
   }


   private void spr_u257C__u224C_/* $VF was: spr╼≌ */(sprpbg arg0, sprpbg arg1, int arg2) {
      int var4 = arg1.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
      arg1.spr_u25CF__u224C_/* $VF was: spr●≌ */(arg2);
      sprpbg var5 = new sprpbg(this.spr_u222D_);
      arg0.spr_u00A9__u2247_/* $VF was: spr©≇ */(arg1, this.spr_u222D_);

      int var7;
      for (int var10000 = var7 = this.spr_u2046_ - 1; var10000 != -1; var10000 = --var7) {
         int var6 = this.spr_u2013_ - 1 >>> var7 + 1;
         this.spr_u2590__u224C_/* $VF was: spr▐≌ */(var5, arg0);

         int var8;
         for (int var9 = var8 = 1; var9 < var6; var9 = var8) {
            var8++;
            this.spr_u2590__u224C_/* $VF was: spr▐≌ */(var5, var5);
         }

         this.spr_u251D__u224C_/* $VF was: spr┝≌ */(arg0, arg0, var5);
         if ((this.spr_u2013_ - 1 >>> var7 & 1) != 0) {
            this.spr_u2590__u224C_/* $VF was: spr▐≌ */(var5, arg0);
            this.spr_u251D__u224C_/* $VF was: spr┝≌ */(arg0, arg1, var5);
         }
      }

      this.spr_u2590__u224C_/* $VF was: spr▐≌ */(arg0, arg0);
      arg1.spr_u2531__u224C_/* $VF was: spr┱≌ */(var4);
   }


   private void spr_u254B__u224C_/* $VF was: spr╋≌ */(sprpbg arg0, sprvvf arg1, int arg2, int arg3) {
      if ((arg2 & 63) != 0) {
         arg0.spr_u2328__u224C_/* $VF was: spr⌨≌ */(arg1, arg3 + 1, arg2 & 63);
      } else {
         arg0.spr_u215A__u224C_/* $VF was: spr⅚≌ */(arg1, arg3 + 1);
      }
   }


   private void spr_u2328__u2247_/* $VF was: spr⌨≇ */(sprpbg arg0, sprvvf arg1, int arg2, long arg3, int arg4, int arg5) {
      if (this.spr_u232B_ < 8) {
         this.spr_u2592__u224C_/* $VF was: spr▒≌ */(arg0, arg1, arg2, this.spr_u232B_, arg3, arg4, arg5);
      } else {
         this.spr_u233A__u224C_/* $VF was: spr⌺≌ */(arg0, arg1, arg2, this.spr_u232B_, arg3, arg4, arg5);
      }
   }


   private void spr_u233B__u2247_/* $VF was: spr⌻≇ */(sprkuf arg0, sprpbg[] arg1, byte[] arg2) {
      this.spr_u2507__u2247_/* $VF was: spr┇≇ */(arg0, arg2);
      this.spr_u00A7__u2247_/* $VF was: spr§≇ */(arg0.spr_u203C_.spr_u2031_);
      sprpbg var7 = new sprpbg(arg0.spr_u201D_);
      int var8 = this.spr_u21AE_ * this.spr_u222D_;
      sprpbg var9 = new sprpbg(var8);
      boolean var10006 = false;
      arg1[0] = new sprpbg(var7, this.spr_u2122_);
      var7.spr_u2521__u224C_/* $VF was: spr┡≌ */(arg1[0], this.spr_u2019_);
      sprpbg var4 = new sprpbg(var9, 2 * this.spr_u222D_);

      int var5;
      for (int var10000 = var5 = 0; var10000 < this.spr_u2022_; var10000 = var5) {
         int var6 = var5 - ((1 << var5) + 1 > this.spr_u2440_ && this.spr_u2328_ ? 1 : 0);
         var4.spr_u00A9__u2247_/* $VF was: spr©≇ */(var7, var6 * this.spr_u222D_);
         var7.spr_u25CF__u224C_/* $VF was: spr●≌ */(var6 * this.spr_u222D_);
         var4.spr_u25CF__u224C_/* $VF was: spr●≌ */(var6 * this.spr_u222D_);
         arg1[var5 + 1] = new sprpbg(var7);
         var5++;
         var7.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u2019_);
         var4.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
      }

      if (this.spr_u00B6_ != 0) {
         int var10 = (1 << var5) + 1 <= this.spr_u2440_ ? 0 : 1;
         var4.spr_u00A9__u2247_/* $VF was: spr©≇ */(var7, (this.spr_u00B6_ - var10) * this.spr_u222D_);
      }

      arg0.spr_u203C_.spr_u201D_ = new sprpbg(var9);
   }


   private void spr_u2595__u224C_/* $VF was: spr▕≌ */(sprpbg arg0, int arg1) {
      int var3 = this.spr_u222D_ * arg1;
      int var4 = arg0.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
      arg0.spr_u25CF__u224C_/* $VF was: spr●≌ */(var3);
      sprpbg var5 = new sprpbg(arg0, var3);

      for (int var10000 = var3 = 0; var10000 < arg1; var10000 = var3) {
         this.spr_u2590__u224C_/* $VF was: spr▐≌ */(var5, arg0);
         arg0.spr_u25CF__u224C_/* $VF was: spr●≌ */(-this.spr_u222D_);
         var5.spr_u25CF__u224C_/* $VF was: spr●≌ */(-this.spr_u222D_);
         var5.spr_u2594__u224C_/* $VF was: spr▔≌ */(0, this.spr_u222D_);
         var3++;
         var5.spr_u25CF__u224C_/* $VF was: spr●≌ */(-this.spr_u222D_);
      }

      this.spr_u2590__u224C_/* $VF was: spr▐≌ */(arg0, arg0);
      arg0.spr_u2531__u224C_/* $VF was: spr┱≌ */(var4);
   }


   private void spr_u2517__u224C_/* $VF was: spr┗≌ */(sprpbg arg0, sprpbg arg1, int arg2) {
      arg0.spr_u00A9__u2247_/* $VF was: spr©≇ */(arg1, this.spr_u222D_);
      arg1.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
      arg0.spr_u2476__u224C_/* $VF was: spr⑶≌ */(arg1, this.spr_u222D_, arg2);
      arg1.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_ * (this.spr_u222F_ + 1));
   }


   private void spr_u233A__u2247_/* $VF was: spr⌺≇ */(sprpbg arg0, sprpbg arg1, sprpbg arg2, int arg3, int arg4, int arg5, int arg6, boolean arg7) {
      int var10;
      for (int var10000 = var10 = 0; var10000 < arg3; var10000 = var10) {
         sprpbg var11 = new sprpbg(arg2);

         int var9;
         for (int var12 = var9 = 1; var12 <= arg4; var12 = var9) {
            this.spr_u2023__u224C_/* $VF was: spr‣≌ */(arg0, arg1, var11, 64, arg6, var9++);
         }

         if (arg7) {
            this.spr_u2023__u224C_/* $VF was: spr‣≌ */(arg0, arg1, var11, arg5, arg6, var9);
         }

         var10++;
         arg1.spr_u25CF__u224C_/* $VF was: spr●≌ */(arg6);
      }
   }


   private long spr_u2021__u2247_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprvvf arg1) {
      com.spire.presentation.packages.sprvvf recoveredValue1 = new com.spire.presentation.packages.sprvvf((com.spire.presentation.packages.sprvvf)(arg1));
      com.spire.presentation.packages.sprvvf recoveredValue2 = recoveredValue1;
      int recoveredValue3 = this.spr_u2339_;
      int recoveredValue4 = this.spr_u2109__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue2), (int)(recoveredValue3));
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = this.spr_u232B_;
      if (recoveredValue6 == 0) {
         long recoveredValue7 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
         long recoveredValue8 = (recoveredValue7 & 1L);
         return (long)(recoveredValue8);
      } else {
         int recoveredValue9 = this.spr_u2339_;
         int recoveredValue10 = this.spr_u232B_;
         int recoveredValue11 = (recoveredValue10 + 1);
         int recoveredValue12 = this.spr_u2449__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue2), (int)(recoveredValue5), (int)(recoveredValue9), (int)(recoveredValue11));
         long recoveredValue13 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
         long recoveredValue14 = (recoveredValue13 & 1L);
         return (long)(recoveredValue14);
      }
   }


   private int spr_u322E__u20DE__u224C_/* $VF was: spr㈮⃞≌ */(int[] arg0, int arg1, int arg2, int arg3) {
      int var5;
      for (int var10000 = var5 = arg2; var10000 < arg3; var10000 = var5) {
         int var10001 = arg1++;
         int var10002 = this.spr_u222D_ << var5;
         var5++;
         arg0[var10001] = var10002;
      }

      return arg1;
   }


   private void spr_u2019__u224C_/* $VF was: spr’≌ */(sprpbg arg0, sprpbg arg1, sprpbg arg2, sprpcg arg3) {
      int var9 = arg0.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
      int var5;
      int var6;
      boolean var8;
      switch (sprduf.spr_u2031_[arg3.ordinal()]) {
         case 1:

            var5 = this.spr_u246B_;
            var6 = this.spr_u2327_;
            var8 = true;
            break;
         case 2:
            var5 = this.spr_u2339_;
            var6 = this.spr_u232B_;
            var8 = this.spr_u232B_ != 0;
            break;
         default:
            throw new IllegalArgumentException(
               sprvco.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0019\u0005&\n<\u00024K \n\"\n=\u000e$\u000e\"K6\u0004\"K\u001d>\u001c&\u0011?\u0002\"\u0013.\u0003'\u00054\u0017-b"
               )
            );
      }

      sprpbg var10 = new sprpbg(arg1);

      int var7;
      for (int var10000 = var7 = 1; var10000 <= var5; var10000 = var7) {
         this.spr_u233A__u2247_/* $VF was: spr⌺≇ */(arg0, var10, arg2, 64, var5, var6, var7++, var8);
      }

      this.spr_u233A__u2247_/* $VF was: spr⌺≇ */(arg0, var10, arg2, var6, var5, var6, var7, var8);
      arg0.spr_u2531__u224C_/* $VF was: spr┱≌ */(var9);
   }


   private long spr_u2020__u224C_/* $VF was: spr†≌ */(sprpbg arg0, sprvvf arg1) {
      long var3 = 0L;
      int var6 = 64;
      sprvvf var7 = new sprvvf(arg1);
      long var8 = arg0.spr_u2500_/* $VF was: spr─ */();

      int var5;
      for (int var10000 = var5 = 0; var10000 < var6; var10000 = ++var5) {
         if ((var8 >>> var5 & 1L) != 0L) {
            var3 ^= var7.spr_u2534_/* $VF was: spr┴ */(var5) & var8;
         }
      }

      var7.spr_u25CF__u224C_/* $VF was: spr●≌ */(64);

      int var10;
      for (int var14 = var10 = 1; var14 < this.spr_u06E9_; var14 = ++var10) {
         var6 = this.spr_u06E9_ == var10 + 1 && this.spr_u232B_ != 0 ? this.spr_u232B_ : 64;
         var8 = arg0.spr_u2534_/* $VF was: spr┴ */(var10);

         for (int var15 = var5 = 0; var15 < var6; var15 = var5) {
            if ((var8 >>> var5 & 1L) != 0L) {
               var3 ^= var7.spr_u25D0__u224C_/* $VF was: spr◐≌ */(0, arg0, 0, var10 + 1);
            }

            var5++;
            var7.spr_u25CF__u224C_/* $VF was: spr●≌ */(var10 + 1);
         }
      }

      return sprqbg.spr_u250A__u2247_/* $VF was: spr┊≇ */(var3);
   }


   private void spr_u233A__u224C_/* $VF was: spr⌺≌ */(sprpbg arg0, sprvvf arg1, int arg2, int arg3, long arg4, int arg5, int arg6) {
      int var9;
      for (int var10000 = var9 = arg2; var10000 < arg3 - 4 + 1; var10000 = var9) {
         var9 += 4;
         arg4 = this.spr_u2592__u224C_/* $VF was: spr▒≌ */(arg0, arg1, 0, 4, arg4, arg5, arg6);
      }

      this.spr_u2592__u224C_/* $VF was: spr▒≌ */(arg0, arg1, var9, arg3, arg4, arg5, arg6);
   }


   private void spr_u2153__u224C_/* $VF was: spr⅓≌ */(sprpbg arg0, sprpbg arg1, sprpbg arg2) {
      int var6 = arg1.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
      arg1.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_ * (this.spr_u222F_ + 1) << 1);
      arg0.spr_u00A9__u2247_/* $VF was: spr©≇ */(arg1, this.spr_u222D_);
      arg0.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
      sprpbg var7 = new sprpbg(arg1, this.spr_u222D_ * (this.spr_u222F_ + 2));

      int var4;
      for (int var10000 = var4 = 2; var10000 < this.spr_u2026_ - 1; var10000 = var4) {
         this.spr_u2517__u224C_/* $VF was: spr┗≌ */(arg0, var7, var4++ - 1);
      }

      if (this.spr_u2328_) {
         for (int var9 = var4; var9 < this.spr_u2026_ - 1; var9 = var4) {
            this.spr_u2517__u224C_/* $VF was: spr┗≌ */(arg0, var7, var4++ - 2);
         }
      }

      arg0.spr_u252E__u224C_/* $VF was: spr┮≌ */(0, this.spr_u222D_);
      arg0.spr_u2476__u224C_/* $VF was: spr⑶≌ */(var7, this.spr_u222D_, this.spr_u00B6_);

      int var5;
      for (int var10 = var5 = 0; var10 < this.spr_u2013_ - 1; var10 = ++var5) {
         var10 = 2;
         this.spr_u251D__u224C_/* $VF was: spr┝≌ */(arg0, arg2, arg1);
         arg0.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
         var7.spr_u2521__u224C_/* $VF was: spr┡≌ */(arg1, this.spr_u222D_ * (this.spr_u222F_ + 2));

         for (var4 = 2; var10 < this.spr_u2022_; var10 = var4) {
            this.spr_u2476__u2247_/* $VF was: spr⑶≇ */(arg0, var7, arg2, var4++);
         }

         if (this.spr_u2328_) {
            var10 = var4;
            arg2.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);

            while (var10 < this.spr_u2026_ - 1) {
               this.spr_u2476__u2247_/* $VF was: spr⑶≇ */(arg0, var7, arg2, var4++ - 1);
               var10 = var4;
            }

            arg2.spr_u25CF__u224C_/* $VF was: spr●≌ */(-this.spr_u222D_);
         }

         if (this.spr_u00B6_ == 0) {
            arg0.spr_u00A9__u2247_/* $VF was: spr©≇ */(arg2, this.spr_u222D_);
            arg0.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u222D_);
            arg2.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u2026_ * this.spr_u222D_);
         } else {
            this.spr_u2022__u2247_/* $VF was: spr•≇ */(arg0, arg2, var7, this.spr_u00B6_);
            arg2.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u00B6_ * this.spr_u222D_);
            arg0.spr_u215C__u224C_/* $VF was: spr⅜≌ */(arg2, this.spr_u222D_);
            arg2.spr_u25CF__u224C_/* $VF was: spr●≌ */((this.spr_u2026_ - this.spr_u00B6_) * this.spr_u222D_);
         }
      }

      arg0.spr_u250C__u2247_/* $VF was: spr┌≇ */();
      arg1.spr_u2531__u224C_/* $VF was: spr┱≌ */(var6);
      arg2.spr_u250C__u2247_/* $VF was: spr┌≇ */();
   }


   private int spr_u252F__u224C_/* $VF was: spr┯≌ */(sprpbg arg0, int arg1, sprpbg arg2, int arg3) {
      sprpbg var5 = new sprpbg();
      sprpbg var6 = new sprpbg();
      int var10000 = arg1;

      while (true) {
         if (var10000 < arg3) {
            var10000 = arg1;
            break;
         }

         if ((arg1 = arg0.spr_u232E__u2247_/* $VF was: spr⌮≇ */(arg1, arg3, this.spr_u222D_)) < arg3) {
            var10000 = arg1;
            break;
         }

         var5.spr_u2521__u224C_/* $VF was: spr┡≌ */(arg0, arg1 * this.spr_u222D_);
         var6.spr_u2521__u224C_/* $VF was: spr┡≌ */(var5, -arg3 * this.spr_u222D_);
         arg1--;
         this.spr_u2510__u224C_/* $VF was: spr┐≌ */(var6, var5, arg2, 0, arg3);
         var10000 = arg1;
      }

      if (var10000 == -1) {
         arg1++;
      }

      return arg0.spr_u232E__u2247_/* $VF was: spr⌮≇ */(arg1, 1, this.spr_u222D_);
   }


   private int spr_u2513__u2247_/* $VF was: spr┓≇ */(sprpbg arg0, int arg1, sprpbg arg2, int arg3) {
      sprpbg var5 = new sprpbg(this.spr_u222D_);
      int var10000 = arg3;

      for (this.spr_u00AE_ = 0; var10000 != 0; this.spr_u00AE_ = 1 - this.spr_u00AE_) {
         sprpbg var8;
         if (arg3 << 1 > arg1) {
            var8 = arg0;
            arg1 = this.spr_u257A__u224C_/* $VF was: spr╺≌ */(arg0, arg1, arg2, arg3);
         } else {
            this.spr_u257C__u224C_/* $VF was: spr╼≌ */(var5, arg2, arg3 * this.spr_u222D_);
            arg2.spr_u252E__u224C_/* $VF was: spr┮≌ */(arg3 * this.spr_u222D_, this.spr_u222D_);
            this.spr_u2541__u224C_/* $VF was: spr╁≌ */(arg2, var5, arg3 - 1);
            arg1 = this.spr_u252F__u224C_/* $VF was: spr┯≌ */(arg0, arg1, arg2, arg3);
            var8 = arg0;
         }

         sprpbg var6 = var8;
         arg0 = arg2;
         arg2 = var6;
         var10000 = arg1;
         arg1 = arg3;
         arg3 = arg1;
      }

      return arg1;
   }


   private static long spr_u00AE__u224C_/* $VF was: spr®≌ */(long arg0, long arg1) {
      return arg0 > 0L && arg1 > 0L
         ? arg0 % arg1
         : new BigInteger(1, sprpxe.spr_u201C__u2021_/* $VF was: spr“‡ */(arg0)).mod(new BigInteger(1, sprpxe.spr_u201C__u2021_/* $VF was: spr“‡ */(arg1))).longValue();
   }


   private void spr_u2508__u2247_/* $VF was: spr┈≇ */(sprpbg arg0, sprpbg arg1) {
      int var3;
      for (int var10000 = var3 = 0; var10000 < this.spr_u2507_; var10000 = var3) {
         this.spr_u21A1__u224C_/* $VF was: spr↡≌ */(arg0, var3 * this.spr_u222D_, arg1, var3++ * this.spr_u222D_);
      }
   }


   private void spr_u21C7__u2247_/* $VF was: spr⇇≇ */(sprpbg arg0, sprfbg arg1) {
      int var3 = 1;
      int var4 = this.spr_u222D_;

      for (int var10000 = var3; var10000 < this.spr_u21AE_; var10000 = var3) {
         arg0.spr_u25CF__u224C_/* $VF was: spr●≌ */(arg1.spr_u2031_[var3]);
         int var10003 = var3 * this.spr_u222D_;
         var3++;
         arg0.spr_u322D__u20DF__u224C_/* $VF was: spr㈭⃟≌ */(0, arg1.spr_u201D_, var10003, this.spr_u222D_);
         var4 += this.spr_u222D_;
      }
   }


   private void spr_u201C__u224C_/* $VF was: spr“≌ */(sprpbg arg0, sprpbg arg1, sprpbg arg2, sprpbg arg3, sprpbg arg4, int arg5, int arg6) {
      int var10000 = arg5;
      arg0.spr_u00A9__u2247_/* $VF was: spr©≇ */(arg1, this.spr_u222D_);

      for (int var8 = arg5; var10000 > 1; var10000 = var8 >>>= 1) {
         arg3.spr_u2521__u224C_/* $VF was: spr┡≌ */(arg2, (arg6 + var8) * this.spr_u222D_);
         this.spr_u232B__u2247_/* $VF was: spr⌫≇ */(arg0, arg3, arg4);
      }
   }


   private int spr_u215B__u224C_/* $VF was: spr⅛≌ */(byte[] arg0, byte[] arg1, int arg2, int arg3, int arg4) {
      arg0[arg2] = (byte)(arg1[arg3] & 3);
      int var7 = 2;

      int var6;
      for (int var10000 = var6 = 2; var10000 < arg4; var10000 = var6) {
         var7 = this.spr_u2511__u2247_/* $VF was: spr┑≇ */(arg0, arg1, var6, arg2, arg3, var7, this.spr_u2449_ - 1, this.spr_u2449_ - var6++);
      }

      return var7;
   }


   private void spr_u2019__u2247_/* $VF was: spr’≇ */(sprpbg arg0, int arg1, int arg2, int arg3, sprfbg arg4, sprpbg arg5) {
      sprpbg var7 = new sprpbg(arg0, arg1 * this.spr_u222D_);
      sprpbg var8 = new sprpbg();

      int var9;
      for (int var10000 = var9 = arg2; var10000 >= arg3; var10000 = var9) {
         var10000 = 1;
         var8.spr_u2521__u224C_/* $VF was: spr┡≌ */(var7, -this.spr_u2507_ * this.spr_u222D_);
         this.spr_u2157__u224C_/* $VF was: spr⅗≌ */(var8, var7, arg5);

         for (int var10 = 1; var10000 < this.spr_u21AE_; var10000 = var10) {
            var8.spr_u25CF__u224C_/* $VF was: spr●≌ */(arg4.spr_u2031_[var10]);
            this.spr_u21AE__u224C_/* $VF was: spr↮≌ */(var8, var7, arg4.spr_u201D_, var10++ * this.spr_u222D_);
         }

         var9--;
         var7.spr_u25CF__u224C_/* $VF was: spr●≌ */(-this.spr_u222D_);
      }
   }


   private void spr_u2023__u224C_/* $VF was: spr‣≌ */(sprpbg arg0, sprpbg arg1, sprpbg arg2, int arg3, int arg4, int arg5) {
      int var7 = Math.min(arg4, arg5);
      int var10000 = 0;
      arg0.spr_u2247__u224C_/* $VF was: spr≇≌ */(0L);

      for (int var10 = 0; var10000 < arg3; var10000 = var10) {
         long var10002 = sprqbg.spr_u250A__u2247_/* $VF was: spr┊≇ */(arg1.spr_u25D0__u224C_/* $VF was: spr◐≌ */(0, arg2, 0, var7)) << var10;
         var10++;
         arg0.spr_u203C__u224C_/* $VF was: spr‼≌ */(var10002);
         arg2.spr_u25CF__u224C_/* $VF was: spr●≌ */(arg5);
      }

      arg0.spr_u251C__u224C_/* $VF was: spr├≌ */();
   }


   private void spr_u2533__u224C_/* $VF was: spr┳≌ */(sprpbg arg0, int arg1, sprpbg arg2, int arg3) {
      sprpbg var5 = new sprpbg();
      int var6 = arg0.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
      arg0.spr_u25CF__u224C_/* $VF was: spr●≌ */(arg1 * this.spr_u222D_);

      for (int var10000 = arg1; var10000 >= arg3; var10000 = arg1) {
         var5.spr_u2521__u224C_/* $VF was: spr┡≌ */(arg0, -arg3 * this.spr_u222D_);
         this.spr_u2510__u224C_/* $VF was: spr┐≌ */(var5, arg0, arg2, 0, arg3);
         arg1--;
         arg0.spr_u25CF__u224C_/* $VF was: spr●≌ */(-this.spr_u222D_);
      }

      arg0.spr_u2531__u224C_/* $VF was: spr┱≌ */(var6);
   }


   private long spr_u2592__u224C_/* $VF was: spr▒≌ */(sprpbg arg0, sprvvf arg1, int arg2, int arg3, long arg4, int arg5, int arg6) {
      int var9;
      for (int var10000 = var9 = arg2; var10000 < arg3; var10000 = var9) {
         if ((arg4 & 1L) != 0L) {
            arg0.spr_u222E__u2247_/* $VF was: spr∮≇ */(0, arg1, 0, arg6);
         }

         arg1.spr_u2544__u224C_/* $VF was: spr╄≌ */(arg5);
         var9++;
         arg4 >>>= 1;
      }

      return arg4;
   }


   private void spr_u257E__u224C_/* $VF was: spr╾≌ */(sprpbg arg0, int arg1, sprpbg arg2, int arg3) {
      sprpbg var5 = new sprpbg();
      sprpbg var6 = new sprpbg();

      for (int var10000 = arg1; var10000 >= arg3; var10000 = arg1) {
         if ((arg1 = arg0.spr_u232E__u2247_/* $VF was: spr⌮≇ */(arg1, arg3, this.spr_u222D_)) < arg3) {
            return;
         }

         var5.spr_u2521__u224C_/* $VF was: spr┡≌ */(arg0, arg1 * this.spr_u222D_);
         int var7 = Math.max(0, (arg3 << 1) - arg1);
         var6.spr_u2521__u224C_/* $VF was: spr┡≌ */(arg0, (arg1 - arg3 + var7) * this.spr_u222D_);
         arg1--;
         this.spr_u2510__u224C_/* $VF was: spr┐≌ */(var6, var5, arg2, var7, arg3);
      }
   }


   private int spr_u2511__u2247_/* $VF was: spr┑≇ */(byte[] arg0, byte[] arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7) {
      int var9;
      for (int var10000 = var9 = arg6; var10000 >= arg7; var10000 = var9) {
         arg0[arg3 + (arg5 >>> 3)] = (byte)(arg0[arg3 + (arg5 >>> 3)] ^ (arg1[arg4 + (arg2 >>> 3)] >>> (arg2 & 7) & 1) << (arg5 & 7));
         arg2 += var9--;
         arg5++;
      }

      this.spr_u00AE_ = arg2;
      return arg5;
   }


   private void spr_u2507__u224C_/* $VF was: spr┇≌ */(sprpbg arg0, sprpbg arg1, sprpbg arg2, int arg3) {
      int var5 = 1;

      while (1 << var5 < arg3) {
         this.spr_u21A1__u224C_/* $VF was: spr↡≌ */(arg0, this.spr_u222D_ << var5, arg0, this.spr_u222D_ << var5++ - 1);
      }

      if (var5 < this.spr_u2013_) {
         this.spr_u21A1__u224C_/* $VF was: spr↡≌ */(arg1, this.spr_u222D_ << var5, arg0, this.spr_u222D_ << var5 - 1);
         this.spr_u2533__u224C_/* $VF was: spr┳≌ */(arg1, 1 << var5, arg2, arg3);
         var5++;
         arg0.spr_u2532__u224C_/* $VF was: spr┲≌ */(arg1, arg3 * this.spr_u222D_);

         for (int var10000 = var5; var10000 < this.spr_u2013_; var10000 = var5) {
            this.spr_u2595__u224C_/* $VF was: spr▕≌ */(arg1, arg3 - 1);
            this.spr_u2533__u224C_/* $VF was: spr┳≌ */(arg1, arg3 - 1 << 1, arg2, arg3);
            var5++;
            arg0.spr_u2532__u224C_/* $VF was: spr┲≌ */(arg1, arg3 * this.spr_u222D_);
         }
      }
   }


   private int spr_u2109__u224C_/* $VF was: spr℉≌ */(sprpbg arg0, sprvvf arg1, int arg2) {
      int var4 = 1;

      int var5;
      for (int var10000 = var5 = 0; var10000 < arg2; var10000 = var5) {
         var4 = this.spr_u2449__u2247_/* $VF was: spr⑉≇ */(arg0, arg1, var4, var5, 64);
         this.spr_u254B__u224C_/* $VF was: spr╋≌ */(arg0, arg1, var4, var5);
         arg1.spr_u25CF__u224C_/* $VF was: spr●≌ */(var5 + 1);
         arg0.spr_u25CF__u224C_/* $VF was: spr●≌ */(var5 + 1);
         int var10001 = var5 + 1;
         var5++;
         var4 += var10001 << 6;
      }

      return var4;
   }


   private long spr_u203C__u2247_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprvvf arg1) {
      com.spire.presentation.packages.sprvvf recoveredValue1 = new com.spire.presentation.packages.sprvvf((com.spire.presentation.packages.sprvvf)(arg1));
      com.spire.presentation.packages.sprvvf recoveredValue2 = recoveredValue1;
      int recoveredValue3 = this.spr_u2449_;
      int recoveredValue4 = (recoveredValue3 - 1);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (recoveredValue4 >>> 6);
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (recoveredValue5 & 63);
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = this.spr_u2109__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue2), (int)(recoveredValue7));
      int recoveredValue11 = recoveredValue10;
      if (recoveredValue9 == 0) {
         int recoveredValue12 = this.spr_u2449_;
         int recoveredValue13 = this.spr_u2031_;
         int recoveredValue14 = (recoveredValue12 - recoveredValue13);
         int recoveredValue15 = recoveredValue14;
         int recoveredValue16 = (recoveredValue14 >>> 6);
         int recoveredValue17 = recoveredValue16;
         int recoveredValue18 = (recoveredValue15 & 63);
         int recoveredValue19 = recoveredValue18;
         int recoveredValue20 = recoveredValue17;
         if (recoveredValue19 == 0) {
            if (recoveredValue17 == 0) {
               long recoveredValue21 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
               long recoveredValue22 = (recoveredValue21 & 1L);
               return (long)(recoveredValue22);
            } else {
               int recoveredValue23 = (recoveredValue11 & 63);
               if (recoveredValue23 == 0) {
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u215A__u224C_((com.spire.presentation.packages.sprvvf)(recoveredValue2), (int)(recoveredValue20));
                  long recoveredValue24 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                  long recoveredValue25 = (recoveredValue24 & 1L);
                  return (long)(recoveredValue25);
               } else {
                  int recoveredValue26 = this.spr_u00AC_;
                  int recoveredValue27 = this.spr_u2031_;
                  int recoveredValue28 = (recoveredValue26 - recoveredValue27);
                  int recoveredValue29 = (recoveredValue28 + 7);
                  int recoveredValue30 = (recoveredValue29 >>> 3);
                  int recoveredValue31 = (recoveredValue30 & 7);
                  if (recoveredValue31 == 0) {
                     int recoveredValue32 = (recoveredValue11 & 63);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2328__u224C_((com.spire.presentation.packages.sprvvf)(recoveredValue2), (int)(recoveredValue20), (int)(recoveredValue32));
                     long recoveredValue33 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                     long recoveredValue34 = (recoveredValue33 & 1L);
                     return (long)(recoveredValue34);
                  } else {
                     int recoveredValue35 = (recoveredValue20 - 1);
                     int recoveredValue36 = (recoveredValue11 & 63);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2328__u224C_((com.spire.presentation.packages.sprvvf)(recoveredValue2), (int)(recoveredValue35), (int)(recoveredValue36));
                     int recoveredValue37 = (recoveredValue20 - 1);
                     int recoveredValue38 = recoveredValue37;
                     long recoveredValue39 = ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2534_((int)(recoveredValue38));
                     int recoveredValue40 = (recoveredValue11 & 63);
                     long recoveredValue41 = (recoveredValue39 >>> recoveredValue40);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u00AC__u224C_((int)(recoveredValue38), (long)(recoveredValue41));
                     int recoveredValue42 = (recoveredValue38 + 1);
                     long recoveredValue43 = ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_uFE3B__u224C_((int)(recoveredValue42));
                     int recoveredValue44 = (recoveredValue11 & 63);
                     int recoveredValue45 = (64 - recoveredValue44);
                     long recoveredValue46 = (recoveredValue43 << recoveredValue45);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2042__u2247_((int)(recoveredValue38), (long)(recoveredValue46));
                     long recoveredValue47 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                     long recoveredValue48 = (recoveredValue47 & 1L);
                     return (long)(recoveredValue48);
                  }
               }
            }
         } else {
            int recoveredValue49 = recoveredValue19;
            int recoveredValue50 = (recoveredValue11 & 63);
            if (recoveredValue50 == 0) {
               int recoveredValue51 = this.spr_u00AC_;
               int recoveredValue52 = this.spr_u2031_;
               int recoveredValue53 = (recoveredValue51 - recoveredValue52);
               int recoveredValue54 = (recoveredValue53 + 7);
               int recoveredValue55 = (recoveredValue54 >>> 3);
               int recoveredValue56 = (recoveredValue55 & 7);
               if (recoveredValue56 == 0) {
                  int recoveredValue57 = (recoveredValue20 + 1);
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u215A__u224C_((com.spire.presentation.packages.sprvvf)(recoveredValue2), (int)(recoveredValue57));
                  long recoveredValue58 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                  long recoveredValue59 = (recoveredValue58 & 1L);
                  return (long)(recoveredValue59);
               } else {
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u215A__u224C_((com.spire.presentation.packages.sprvvf)(recoveredValue2), (int)(recoveredValue20));
                  long recoveredValue60 = ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_uFE3B__u224C_((int)(recoveredValue20));
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u00AC__u224C_((int)(recoveredValue20), (long)(recoveredValue60));
                  long recoveredValue61 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                  long recoveredValue62 = (recoveredValue61 & 1L);
                  return (long)(recoveredValue62);
               }
            } else {
               int recoveredValue63 = this.spr_u00AC_;
               int recoveredValue64 = this.spr_u2031_;
               int recoveredValue65 = (recoveredValue63 - recoveredValue64);
               int recoveredValue66 = (recoveredValue65 + 7);
               int recoveredValue67 = (recoveredValue66 >>> 3);
               int recoveredValue68 = (recoveredValue67 & 7);
               if (recoveredValue68 == 0) {
                  int recoveredValue69 = (recoveredValue11 & 63);
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2328__u224C_((com.spire.presentation.packages.sprvvf)(recoveredValue2), (int)(recoveredValue20), (int)(recoveredValue69));
                  long recoveredValue70 = ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2534_((int)(recoveredValue20));
                  int recoveredValue71 = (recoveredValue11 & 63);
                  long recoveredValue72 = (recoveredValue70 >>> recoveredValue71);
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u00AC__u224C_((int)(recoveredValue20), (long)(recoveredValue72));
                  int recoveredValue73 = (recoveredValue11 & 63);
                  int recoveredValue74 = (recoveredValue73 + recoveredValue49);
                  if (recoveredValue74 <= 64) {
                     long recoveredValue75 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                     long recoveredValue76 = (recoveredValue75 & 1L);
                     return (long)(recoveredValue76);
                  } else {
                     int recoveredValue77 = (recoveredValue20 + 1);
                     long recoveredValue78 = ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2534_((int)(recoveredValue77));
                     int recoveredValue79 = (recoveredValue11 & 63);
                     int recoveredValue80 = (64 - recoveredValue79);
                     long recoveredValue81 = (recoveredValue78 << recoveredValue80);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2042__u2247_((int)(recoveredValue20), (long)(recoveredValue81));
                     long recoveredValue82 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                     long recoveredValue83 = (recoveredValue82 & 1L);
                     return (long)(recoveredValue83);
                  }
               } else {
                  int recoveredValue84 = this.spr_u2449_;
                  int recoveredValue85 = this.spr_u00AC_;
                  int recoveredValue86 = this.spr_u2031_;
                  int recoveredValue87 = (recoveredValue85 - recoveredValue86);
                  int recoveredValue88 = this.spr_u232B_;
                  int recoveredValue89 = (recoveredValue87 - recoveredValue88);
                  int recoveredValue90 = (recoveredValue89 & 63);
                  int recoveredValue91 = (64 - recoveredValue90);
                  int recoveredValue92 = (recoveredValue91 & 63);
                  int recoveredValue93 = (recoveredValue84 - recoveredValue92);
                  int recoveredValue94 = (recoveredValue93 >>> 6);
                  int recoveredValue95 = recoveredValue94;
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2159__u224C_((com.spire.presentation.packages.sprvvf)(recoveredValue2), (int)(recoveredValue95), (int)(recoveredValue11));
                  int recoveredValue96 = recoveredValue94;
                  long recoveredValue97 = ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_uFE3B__u224C_((int)(recoveredValue96));
                  int recoveredValue98 = (recoveredValue11 & 63);
                  long recoveredValue99 = (recoveredValue97 >>> recoveredValue98);
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u00AC__u224C_((int)(recoveredValue96), (long)(recoveredValue99));
                  if (recoveredValue95 >= recoveredValue17) {
                     int recoveredValue100 = (recoveredValue11 & 63);
                     int recoveredValue101 = (recoveredValue100 + recoveredValue49);
                     if (recoveredValue101 <= 64) {
                        long recoveredValue102 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                        long recoveredValue103 = (recoveredValue102 & 1L);
                        return (long)(recoveredValue103);
                     } else {
                        int recoveredValue104 = (recoveredValue96 + 1);
                        long recoveredValue105 = ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_uFE3B__u224C_((int)(recoveredValue104));
                        int recoveredValue106 = (recoveredValue11 & 63);
                        int recoveredValue107 = (64 - recoveredValue106);
                        long recoveredValue108 = (recoveredValue105 << recoveredValue107);
                        ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2042__u2247_((int)(recoveredValue96), (long)(recoveredValue108));
                        long recoveredValue109 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                        long recoveredValue110 = (recoveredValue109 & 1L);
                        return (long)(recoveredValue110);
                     }
                  } else {
                     int recoveredValue111 = (recoveredValue96 + 1);
                     long recoveredValue112 = ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_uFE3B__u224C_((int)(recoveredValue111));
                     long recoveredValue113 = recoveredValue112;
                     int recoveredValue114 = (recoveredValue11 & 63);
                     int recoveredValue115 = (64 - recoveredValue114);
                     long recoveredValue116 = (recoveredValue113 << recoveredValue115);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2042__u2247_((int)(recoveredValue96), (long)(recoveredValue116));
                     int recoveredValue117 = (recoveredValue96 + 1);
                     int recoveredValue118 = (recoveredValue11 & 63);
                     long recoveredValue119 = (recoveredValue113 >>> recoveredValue118);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u00AC__u224C_((int)(recoveredValue117), (long)(recoveredValue119));
                     long recoveredValue120 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                     long recoveredValue121 = (recoveredValue120 & 1L);
                     return (long)(recoveredValue121);
                  }
               }
            }
         }
      } else {
         int recoveredValue122 = (recoveredValue9 + 1);
         int recoveredValue123 = this.spr_u2449__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue2), (int)(recoveredValue11), (int)(recoveredValue7), (int)(recoveredValue122));
         int recoveredValue124 = recoveredValue123;
         int recoveredValue125 = this.spr_u2449_;
         int recoveredValue126 = this.spr_u2031_;
         int recoveredValue127 = (recoveredValue125 - recoveredValue126);
         int recoveredValue128 = recoveredValue127;
         int recoveredValue129 = (recoveredValue127 >>> 6);
         int recoveredValue130 = recoveredValue129;
         int recoveredValue131 = (recoveredValue128 & 63);
         int recoveredValue132 = recoveredValue131;
         int recoveredValue133 = recoveredValue130;
         if (recoveredValue132 == 0) {
            if (recoveredValue130 == 0) {
               long recoveredValue134 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
               long recoveredValue135 = (recoveredValue134 & 1L);
               return (long)(recoveredValue135);
            } else {
               int recoveredValue136 = (recoveredValue124 & 63);
               if (recoveredValue136 == 0) {
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u215A__u224C_((com.spire.presentation.packages.sprvvf)(recoveredValue2), (int)(recoveredValue133));
                  long recoveredValue137 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                  long recoveredValue138 = (recoveredValue137 & 1L);
                  return (long)(recoveredValue138);
               } else {
                  int recoveredValue139 = this.spr_u00AC_;
                  int recoveredValue140 = this.spr_u2031_;
                  int recoveredValue141 = (recoveredValue139 - recoveredValue140);
                  int recoveredValue142 = (recoveredValue141 + 7);
                  int recoveredValue143 = (recoveredValue142 >>> 3);
                  int recoveredValue144 = (recoveredValue143 & 7);
                  if (recoveredValue144 == 0) {
                     int recoveredValue145 = (recoveredValue124 & 63);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2328__u224C_((com.spire.presentation.packages.sprvvf)(recoveredValue2), (int)(recoveredValue133), (int)(recoveredValue145));
                     long recoveredValue146 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                     long recoveredValue147 = (recoveredValue146 & 1L);
                     return (long)(recoveredValue147);
                  } else {
                     int recoveredValue148 = (recoveredValue133 - 1);
                     int recoveredValue149 = (recoveredValue124 & 63);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2328__u224C_((com.spire.presentation.packages.sprvvf)(recoveredValue2), (int)(recoveredValue148), (int)(recoveredValue149));
                     int recoveredValue150 = (recoveredValue133 - 1);
                     int recoveredValue151 = recoveredValue150;
                     long recoveredValue152 = ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2534_((int)(recoveredValue151));
                     int recoveredValue153 = (recoveredValue124 & 63);
                     long recoveredValue154 = (recoveredValue152 >>> recoveredValue153);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u00AC__u224C_((int)(recoveredValue151), (long)(recoveredValue154));
                     int recoveredValue155 = (recoveredValue151 + 1);
                     long recoveredValue156 = ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_uFE3B__u224C_((int)(recoveredValue155));
                     int recoveredValue157 = (recoveredValue124 & 63);
                     int recoveredValue158 = (64 - recoveredValue157);
                     long recoveredValue159 = (recoveredValue156 << recoveredValue158);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2042__u2247_((int)(recoveredValue151), (long)(recoveredValue159));
                     long recoveredValue160 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                     long recoveredValue161 = (recoveredValue160 & 1L);
                     return (long)(recoveredValue161);
                  }
               }
            }
         } else {
            int recoveredValue162 = recoveredValue132;
            int recoveredValue163 = (recoveredValue124 & 63);
            if (recoveredValue163 == 0) {
               int recoveredValue164 = this.spr_u00AC_;
               int recoveredValue165 = this.spr_u2031_;
               int recoveredValue166 = (recoveredValue164 - recoveredValue165);
               int recoveredValue167 = (recoveredValue166 + 7);
               int recoveredValue168 = (recoveredValue167 >>> 3);
               int recoveredValue169 = (recoveredValue168 & 7);
               if (recoveredValue169 == 0) {
                  int recoveredValue170 = (recoveredValue133 + 1);
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u215A__u224C_((com.spire.presentation.packages.sprvvf)(recoveredValue2), (int)(recoveredValue170));
                  long recoveredValue171 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                  long recoveredValue172 = (recoveredValue171 & 1L);
                  return (long)(recoveredValue172);
               } else {
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u215A__u224C_((com.spire.presentation.packages.sprvvf)(recoveredValue2), (int)(recoveredValue133));
                  long recoveredValue173 = ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_uFE3B__u224C_((int)(recoveredValue133));
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u00AC__u224C_((int)(recoveredValue133), (long)(recoveredValue173));
                  long recoveredValue174 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                  long recoveredValue175 = (recoveredValue174 & 1L);
                  return (long)(recoveredValue175);
               }
            } else {
               int recoveredValue176 = this.spr_u00AC_;
               int recoveredValue177 = this.spr_u2031_;
               int recoveredValue178 = (recoveredValue176 - recoveredValue177);
               int recoveredValue179 = (recoveredValue178 + 7);
               int recoveredValue180 = (recoveredValue179 >>> 3);
               int recoveredValue181 = (recoveredValue180 & 7);
               if (recoveredValue181 == 0) {
                  int recoveredValue182 = (recoveredValue124 & 63);
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2328__u224C_((com.spire.presentation.packages.sprvvf)(recoveredValue2), (int)(recoveredValue133), (int)(recoveredValue182));
                  long recoveredValue183 = ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2534_((int)(recoveredValue133));
                  int recoveredValue184 = (recoveredValue124 & 63);
                  long recoveredValue185 = (recoveredValue183 >>> recoveredValue184);
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u00AC__u224C_((int)(recoveredValue133), (long)(recoveredValue185));
                  int recoveredValue186 = (recoveredValue124 & 63);
                  int recoveredValue187 = (recoveredValue186 + recoveredValue162);
                  if (recoveredValue187 <= 64) {
                     long recoveredValue188 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                     long recoveredValue189 = (recoveredValue188 & 1L);
                     return (long)(recoveredValue189);
                  } else {
                     int recoveredValue190 = (recoveredValue133 + 1);
                     long recoveredValue191 = ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2534_((int)(recoveredValue190));
                     int recoveredValue192 = (recoveredValue124 & 63);
                     int recoveredValue193 = (64 - recoveredValue192);
                     long recoveredValue194 = (recoveredValue191 << recoveredValue193);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2042__u2247_((int)(recoveredValue133), (long)(recoveredValue194));
                     long recoveredValue195 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                     long recoveredValue196 = (recoveredValue195 & 1L);
                     return (long)(recoveredValue196);
                  }
               } else {
                  int recoveredValue197 = this.spr_u2449_;
                  int recoveredValue198 = this.spr_u00AC_;
                  int recoveredValue199 = this.spr_u2031_;
                  int recoveredValue200 = (recoveredValue198 - recoveredValue199);
                  int recoveredValue201 = this.spr_u232B_;
                  int recoveredValue202 = (recoveredValue200 - recoveredValue201);
                  int recoveredValue203 = (recoveredValue202 & 63);
                  int recoveredValue204 = (64 - recoveredValue203);
                  int recoveredValue205 = (recoveredValue204 & 63);
                  int recoveredValue206 = (recoveredValue197 - recoveredValue205);
                  int recoveredValue207 = (recoveredValue206 >>> 6);
                  int recoveredValue208 = recoveredValue207;
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2159__u224C_((com.spire.presentation.packages.sprvvf)(recoveredValue2), (int)(recoveredValue208), (int)(recoveredValue124));
                  int recoveredValue209 = recoveredValue207;
                  long recoveredValue210 = ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_uFE3B__u224C_((int)(recoveredValue209));
                  int recoveredValue211 = (recoveredValue124 & 63);
                  long recoveredValue212 = (recoveredValue210 >>> recoveredValue211);
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u00AC__u224C_((int)(recoveredValue209), (long)(recoveredValue212));
                  if (recoveredValue208 >= recoveredValue130) {
                     int recoveredValue213 = (recoveredValue124 & 63);
                     int recoveredValue214 = (recoveredValue213 + recoveredValue162);
                     if (recoveredValue214 <= 64) {
                        long recoveredValue215 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                        long recoveredValue216 = (recoveredValue215 & 1L);
                        return (long)(recoveredValue216);
                     } else {
                        int recoveredValue217 = (recoveredValue209 + 1);
                        long recoveredValue218 = ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_uFE3B__u224C_((int)(recoveredValue217));
                        int recoveredValue219 = (recoveredValue124 & 63);
                        int recoveredValue220 = (64 - recoveredValue219);
                        long recoveredValue221 = (recoveredValue218 << recoveredValue220);
                        ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2042__u2247_((int)(recoveredValue209), (long)(recoveredValue221));
                        long recoveredValue222 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                        long recoveredValue223 = (recoveredValue222 & 1L);
                        return (long)(recoveredValue223);
                     }
                  } else {
                     int recoveredValue224 = (recoveredValue209 + 1);
                     long recoveredValue225 = ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_uFE3B__u224C_((int)(recoveredValue224));
                     long recoveredValue226 = recoveredValue225;
                     int recoveredValue227 = (recoveredValue124 & 63);
                     int recoveredValue228 = (64 - recoveredValue227);
                     long recoveredValue229 = (recoveredValue226 << recoveredValue228);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2042__u2247_((int)(recoveredValue209), (long)(recoveredValue229));
                     int recoveredValue230 = (recoveredValue209 + 1);
                     int recoveredValue231 = (recoveredValue124 & 63);
                     long recoveredValue232 = (recoveredValue226 >>> recoveredValue231);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u00AC__u224C_((int)(recoveredValue230), (long)(recoveredValue232));
                     long recoveredValue233 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2500_();
                     long recoveredValue234 = (recoveredValue233 & 1L);
                     return (long)(recoveredValue234);
                  }
               }
            }
         }
      }
   }


   private void spr_u00B6__u2247_/* $VF was: spr¶≇ */(sprpbg arg0, sprpbg arg1, sprvvf arg2, sprvvf arg3) {
      sprvvf var5 = new sprvvf(arg3);
      this.spr_u25A2__u224C_/* $VF was: spr▢≌ */(arg0, arg1, arg2);
      if (this.spr_u244A_ < 8) {
         arg0.spr_u00AC__u224C_/* $VF was: spr¬≌ */(this.spr_u2247_, 0L);
      }

      int var6;
      for (int var10000 = var6 = this.spr_u244A_ - this.spr_u21A0_; var10000 < this.spr_u244A_; var10000 = var6) {
         int var10003 = this.spr_u2247_;
         long var10004 = this.spr_u2020__u224C_/* $VF was: spr†≌ */(arg1, var5) << var6;
         var6++;
         arg0.spr_u2042__u2247_/* $VF was: spr⁂≇ */(var10003, var10004);
         var5.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u224C_);
      }
   }


   private void spr_u2042__u224C_/* $VF was: spr⁂≌ */(sprpbg arg0, int arg1) {
      sprpbg var3 = new sprpbg(this.spr_u222D_);
      int var4 = arg0.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
      arg0.spr_u25CF__u224C_/* $VF was: spr●≌ */(arg1 * this.spr_u222D_);
      this.spr_u257C__u224C_/* $VF was: spr╼≌ */(var3, arg0, 0);
      arg0.spr_u252E__u224C_/* $VF was: spr┮≌ */(0, this.spr_u222D_);

      int var5;
      for (int var10000 = var5 = arg1 - 1; var10000 != -1; var10000 = var5) {
         arg0.spr_u25CF__u224C_/* $VF was: spr●≌ */(-this.spr_u222D_);
         var5--;
         this.spr_u251D__u224C_/* $VF was: spr┝≌ */(arg0, arg0, var3);
      }

      arg0.spr_u2531__u224C_/* $VF was: spr┱≌ */(var4);
   }


   private int spr_u2522__u224C_/* $VF was: spr┢≌ */(sprpbg arg0, sprfbg arg1, sprpbg arg2) {
      sprpbg var4 = new sprpbg(this.spr_u233C_);
      sprpbg var5 = new sprpbg(((this.spr_u2507_ << 1) - 1) * this.spr_u222D_);
      sprpbg var6 = new sprpbg((this.spr_u2507_ + 1) * this.spr_u222D_);
      sprpbg var7 = new sprpbg(this.spr_u222D_);
      var7.spr_u2523__u224C_/* $VF was: spr┣≌ */(arg1.spr_u201D_, arg2, this.spr_u222D_);
      sprpbg var10000;
      if (this.spr_u2507_ > 34 && (this.spr_u2013_ <= 196 || this.spr_u2507_ >= 256)) {
         int var8 = 2 << this.spr_u2022_;
         var10000 = var5;
         var5.spr_u00AC__u224C_/* $VF was: spr¬≌ */(var8 * this.spr_u222D_, 1L);
         this.spr_u2019__u2247_/* $VF was: spr’≇ */(var5, var8, var8, this.spr_u2507_, arg1, var7);
         this.spr_u2519__u2247_/* $VF was: spr┙≇ */(var5, this.spr_u2022_ + 1, this.spr_u2013_, arg1, var7);
      } else {
         this.spr_u2530__u224C_/* $VF was: spr┰≌ */(var5, arg1, var7);
         var10000 = var5;
      }

      var10000.spr_u2042__u2247_/* $VF was: spr⁂≇ */(this.spr_u222D_, 1L);
      int var10 = var6.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
      var6.spr_u00A9__u2247_/* $VF was: spr©≇ */(arg1.spr_u201D_, this.spr_u222D_);
      this.spr_u21C7__u2247_/* $VF was: spr⇇≇ */(var6, arg1);
      var6.spr_u2531__u224C_/* $VF was: spr┱≌ */(var10);
      var6.spr_u00AC__u224C_/* $VF was: spr¬≌ */(this.spr_u2507_ * this.spr_u222D_, 1L);
      var6.spr_u2532__u224C_/* $VF was: spr┲≌ */(arg2, this.spr_u222D_);
      var10 = var5.spr_u25CD__u224C_/* $VF was: spr◍≌ */(this.spr_u222D_, this.spr_u2507_ - 1);
      var10 = this.spr_u2513__u2247_/* $VF was: spr┓≇ */(var6, this.spr_u2507_, var5, var10);
      if (this.spr_u00AE_ != 0) {
         var5.spr_u258A__u224C_/* $VF was: spr▊≌ */(var6);
      }

      if (var5.spr_u2440__u2247_/* $VF was: spr⑀≇ */(0, this.spr_u222D_) == 0) {
         return 0;
      } else {
         this.spr_u2042__u224C_/* $VF was: spr⁂≌ */(var6, var10);
         sprpbg var9;
         this.spr_u233E__u2247_/* $VF was: spr⌾≇ */(var9 = new sprpbg(var10 * this.spr_u222D_), var6, var10);
         if (var10 == 1) {
            arg0.spr_u00A9__u2247_/* $VF was: spr©≇ */(var9, this.spr_u222D_);
            return var10;
         } else {
            this.spr_u258E__u224C_/* $VF was: spr▎≌ */(var9, var10);
            int var10002 = this.spr_uFEFF__u2014_ >>> 3;
            byte[] var10004 = arg2.spr_u2578__u224C_/* $VF was: spr╸≌ */(this.spr_u21A1_);
            byte[] var10007 = new byte[this.spr_uFEFF__u2014_ >>> 3];
            boolean var10009 = true;
            this.spr_u2515__u2247_/* $VF was: spr┕≇ */(var4, 0, var10002, var10004, 0, this.spr_u21A1_, var10007);
            arg0.spr_u322D__u20DF__u224C_/* $VF was: spr㈭⃟≌ */(0, var9, (int)spr_u00AE__u224C_/* $VF was: spr®≌ */(var4.spr_u2500_/* $VF was: spr─ */(), var10) * this.spr_u222D_, this.spr_u222D_);
            return var10;
         }
      }
   }


   private void spr_u2507__u2247_/* $VF was: spr┇≇ */(sprkuf arg0, byte[] arg1) {
      int var5 = this.spr_u233A_ + (this.spr_u203B_ + this.spr_u2020_ << 1);
      arg0.spr_u2026_ = new sprpbg(var5 + this.spr_u2503_ + this.spr_uFE3C_);
      sprnil var6 = new sprnil(this.spr_u00A9_);
      var6.spr_u2449_/* $VF was: spr⑉ */(arg1, 0, this.spr_u250A_);
      byte[] var10001 = new byte[var5 << 3];
      boolean var10003 = true;
      byte[] var7 = var10001;
      var6.spr_u2543__u2013_/* $VF was: spr╃– */(var7, 0, var7.length);
      arg0.spr_u2026_.spr_u2339__u2247_/* $VF was: spr⌹≇ */(0, var7, 0, var7.length);
      arg0.spr_u2031_ = new sprpbg(arg0.spr_u2026_, var5);
      arg0.spr_u2020_ = new sprpbg(arg0.spr_u2031_, this.spr_u2503_);
      arg0.spr_u201D_ = new sprpbg(arg0.spr_u2026_);
      this.spr_u00A7__u224C_/* $VF was: spr§≌ */(arg0.spr_u201D_);
      sprpbg var3 = new sprpbg(arg0.spr_u2026_, this.spr_u233A_);
      sprpbg var4 = new sprpbg(var3, this.spr_u203B_);
      this.spr_u2543__u224C_/* $VF was: spr╃≌ */(var3, sprpcg.spr_u201D_);
      this.spr_u2543__u224C_/* $VF was: spr╃≌ */(var4, sprpcg.spr_u201D_);
      this.spr_u2019__u224C_/* $VF was: spr’≌ */(arg0.spr_u2031_, var3, var4, sprpcg.spr_u201D_);
      var3.spr_u25CF__u224C_/* $VF was: spr●≌ */(this.spr_u203B_ << 1);
      var4.spr_u2521__u224C_/* $VF was: spr┡≌ */(var3, this.spr_u2020_);
      this.spr_u2543__u224C_/* $VF was: spr╃≌ */(var3, sprpcg.spr_u2026_);
      this.spr_u2543__u224C_/* $VF was: spr╃≌ */(var4, sprpcg.spr_u2026_);
      this.spr_u2019__u224C_/* $VF was: spr’≌ */(arg0.spr_u2020_, var3, var4, sprpcg.spr_u2026_);
   }


   private void spr_u00A7__u2247_/* $VF was: spr§≇ */(int[] arg0) {
      int var3 = 2;
      int var10000 = 0;
      arg0[1] = this.spr_u222D_;

      int var2;
      for (var2 = 0; var10000 < this.spr_u2022_; var10000 = ++var2) {
         if (this.spr_u2328_ && (1 << var2) + 1 > this.spr_u2440_) {
            if (var2 != 0) {
               arg0[var3++] = this.spr_u222D_ << 1;
            }

            var3 = this.spr_u322E__u20DE__u224C_/* $VF was: spr㈮⃞≌ */(arg0, var3, 1, var2);
         } else {
            arg0[var3++] = this.spr_u222D_;
            var3 = this.spr_u322E__u20DE__u224C_/* $VF was: spr㈮⃞≌ */(arg0, var3, 0, var2);
         }
      }

      if (this.spr_u00B6_ != 0) {
         if (this.spr_u2328_ && (1 << var2) + 1 > this.spr_u2440_) {
            arg0[var3++] = this.spr_u222D_ << 1;
            this.spr_u322E__u20DE__u224C_/* $VF was: spr㈮⃞≌ */(arg0, var3, 1, this.spr_u00B6_ - 1);
            return;
         }

         arg0[var3++] = this.spr_u222D_;
         this.spr_u322E__u20DE__u224C_/* $VF was: spr㈮⃞≌ */(arg0, var3, 0, this.spr_u00B6_ - 1);
      }
   }

   private void spr_u25A2__u224C_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprpbg arg1, com.spire.presentation.packages.sprvvf arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2449_;
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2444_;
      int recoveredValue3 = (recoveredValue2 >>> 3);
      if (recoveredValue3 == 0) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2444_;
         int recoveredValue5 = recoveredValue4;
         int recoveredValue6 = (recoveredValue5 & 7);
         if (recoveredValue6 == 0) {
            int recoveredValue7 = (recoveredValue5 >>> 3);
            int recoveredValue8 = recoveredValue7;
            int recoveredValue9 = (recoveredValue8 >>> 3);
            int recoveredValue10 = (recoveredValue8 & 7);
            if (recoveredValue10 == 0) {
               int recoveredValue11 = (recoveredValue9 + 0);
               int recoveredValue12 = recoveredValue11;
               com.spire.presentation.packages.sprvvf recoveredValue14 = new com.spire.presentation.packages.sprvvf((com.spire.presentation.packages.sprvvf)(arg2));
               com.spire.presentation.packages.sprvvf recoveredValue15 = recoveredValue14;
               long[] recoveredValue16 = ((com.spire.presentation.packages.sprvvf)(recoveredValue15)).spr_u2339__u224C_();
               long[] recoveredValue17 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2339__u224C_();
               int recoveredValue18 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u250D__uFEFF__u2014_();
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue16), (int)(0), (java.lang.Object)(recoveredValue17), (int)(recoveredValue18), (int)(recoveredValue12));
               ((com.spire.presentation.packages.sprvvf)(recoveredValue15)).spr_u2544__u224C_((int)(recoveredValue8));
               int recoveredValue19 = 0;
               int recoveredValue20 = (int)(recoveredValue19);
               int recoveredValue21 = (int)(recoveredValue1);
               int recoveredValue22 = (int)(0);
               looprecoveredValue23: while (true) {
                  int recoveredValue24 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                  if (recoveredValue22 >= recoveredValue24) {
                     int recoveredValue25 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                     if (recoveredValue25 == 0) {
                        int recoveredValue26 = (recoveredValue5 & 63);
                        if (recoveredValue26 == 0) {
                           return;
                        } else {
                           int recoveredValue27 = (recoveredValue12 - 1);
                           int recoveredValue28 = (recoveredValue5 & 63);
                           long recoveredValue29 = (1L << recoveredValue28);
                           long recoveredValue30 = (recoveredValue29 - 1L);
                           ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue27), (long)(recoveredValue30));
                           return;
                        }
                     } else {
                        int recoveredValue31 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                        long recoveredValue32 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue31));
                        long recoveredValue33 = recoveredValue32;
                        int recoveredValue34 = 0;
                        long recoveredValue35 = (long)(recoveredValue33);
                        int recoveredValue36 = (int)(recoveredValue34);
                        int recoveredValue37 = (int)(recoveredValue21);
                        int recoveredValue38 = (int)(0);
                        looprecoveredValue39: while (true) {
                           int recoveredValue40 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                           if (recoveredValue38 >= recoveredValue40) {
                              int recoveredValue41 = (recoveredValue5 & 63);
                              if (recoveredValue41 == 0) {
                                 return;
                              } else {
                                 int recoveredValue42 = (recoveredValue12 - 1);
                                 int recoveredValue43 = (recoveredValue5 & 63);
                                 long recoveredValue44 = (1L << recoveredValue43);
                                 long recoveredValue45 = (recoveredValue44 - 1L);
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue42), (long)(recoveredValue45));
                                 return;
                              }
                           } else {
                              long recoveredValue46 = (recoveredValue35 & 1L);
                              int recoveredValue47 = (recoveredValue46 > 0L ? 1 : recoveredValue46 == 0L ? 0 : -1);
                              if (recoveredValue47 == 0) {
                                 int recoveredValue48 = (recoveredValue37 * recoveredValue8);
                                 ((com.spire.presentation.packages.sprvvf)(recoveredValue15)).spr_u2544__u224C_((int)(recoveredValue48));
                                 int recoveredValue49 = recoveredValue36 + (1);
                                 long recoveredValue50 = (recoveredValue35 >>> 1);
                                 long recoveredValue51 = recoveredValue50;
                                 int recoveredValue52 = recoveredValue37 + (-1);
                                 long recoveredValue53 = (long)(recoveredValue51);
                                 int recoveredValue54 = (int)(recoveredValue49);
                                 int recoveredValue55 = (int)(recoveredValue52);
                                 int recoveredValue56 = (int)(recoveredValue49);
                                 recoveredValue35 = recoveredValue53;
                                 recoveredValue36 = recoveredValue54;
                                 recoveredValue37 = recoveredValue55;
                                 recoveredValue38 = recoveredValue56;
                                 continue looprecoveredValue39;
                              } else {
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u222E__u2247_((int)(0), (com.spire.presentation.packages.sprvvf)(recoveredValue15), (int)(0), (int)(recoveredValue12));
                                 ((com.spire.presentation.packages.sprvvf)(recoveredValue15)).spr_u2544__u224C_((int)(recoveredValue8));
                                 int recoveredValue57 = (recoveredValue36 + 1);
                                 long recoveredValue58 = (recoveredValue35 >>> 1);
                                 this.spr_u2328__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue15), (int)(recoveredValue57), (long)(recoveredValue58), (int)(recoveredValue8), (int)(recoveredValue12));
                                 int recoveredValue59 = recoveredValue36 + (1);
                                 long recoveredValue60 = (recoveredValue35 >>> 1);
                                 long recoveredValue61 = recoveredValue60;
                                 int recoveredValue62 = recoveredValue37 + (-1);
                                 long recoveredValue63 = (long)(recoveredValue61);
                                 int recoveredValue64 = (int)(recoveredValue59);
                                 int recoveredValue65 = (int)(recoveredValue62);
                                 int recoveredValue66 = (int)(recoveredValue59);
                                 recoveredValue35 = recoveredValue63;
                                 recoveredValue36 = recoveredValue64;
                                 recoveredValue37 = recoveredValue65;
                                 recoveredValue38 = recoveredValue66;
                                 continue looprecoveredValue39;
                              }
                           }
                        }
                     }
                  } else {
                     long recoveredValue67 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue20));
                     long recoveredValue68 = recoveredValue67;
                     int recoveredValue69 = 0;
                     long recoveredValue70 = (long)(recoveredValue68);
                     int recoveredValue71 = (int)(recoveredValue69);
                     int recoveredValue72 = (int)(recoveredValue21);
                     int recoveredValue73 = (int)(0);
                     looprecoveredValue74: while (true) {
                        if (recoveredValue73 >= 64) {
                           int recoveredValue75 = recoveredValue20 + (1);
                           int recoveredValue76 = (int)(recoveredValue75);
                           int recoveredValue77 = (int)(recoveredValue72);
                           int recoveredValue78 = (int)(recoveredValue75);
                           recoveredValue20 = recoveredValue76;
                           recoveredValue21 = recoveredValue77;
                           recoveredValue22 = recoveredValue78;
                           continue looprecoveredValue23;
                        } else {
                           long recoveredValue79 = (recoveredValue70 & 1L);
                           int recoveredValue80 = (recoveredValue79 > 0L ? 1 : recoveredValue79 == 0L ? 0 : -1);
                           if (recoveredValue80 == 0) {
                              int recoveredValue81 = (recoveredValue72 * recoveredValue8);
                              ((com.spire.presentation.packages.sprvvf)(recoveredValue15)).spr_u2544__u224C_((int)(recoveredValue81));
                              int recoveredValue82 = recoveredValue71 + (1);
                              long recoveredValue83 = (recoveredValue70 >>> 1);
                              long recoveredValue84 = recoveredValue83;
                              int recoveredValue85 = recoveredValue72 + (-1);
                              long recoveredValue86 = (long)(recoveredValue84);
                              int recoveredValue87 = (int)(recoveredValue82);
                              int recoveredValue88 = (int)(recoveredValue85);
                              int recoveredValue89 = (int)(recoveredValue82);
                              recoveredValue70 = recoveredValue86;
                              recoveredValue71 = recoveredValue87;
                              recoveredValue72 = recoveredValue88;
                              recoveredValue73 = recoveredValue89;
                              continue looprecoveredValue74;
                           } else {
                              ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u222E__u2247_((int)(0), (com.spire.presentation.packages.sprvvf)(recoveredValue15), (int)(0), (int)(recoveredValue12));
                              ((com.spire.presentation.packages.sprvvf)(recoveredValue15)).spr_u2544__u224C_((int)(recoveredValue8));
                              long recoveredValue90 = (recoveredValue70 >>> 1);
                              long recoveredValue91 = recoveredValue90;
                              int recoveredValue92 = (recoveredValue71 + 1);
                              this.spr_u233A__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue15), (int)(recoveredValue92), (int)(64), (long)(recoveredValue91), (int)(recoveredValue8), (int)(recoveredValue12));
                              int recoveredValue93 = (recoveredValue20 + 1);
                              int recoveredValue94 = recoveredValue93;
                              long recoveredValue95 = (long)(recoveredValue91);
                              int recoveredValue96 = (int)(recoveredValue94);
                              int recoveredValue97 = (int)(recoveredValue93);
                              looprecoveredValue98: while (true) {
                                 int recoveredValue99 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                                 if (recoveredValue97 >= recoveredValue99) {
                                    int recoveredValue100 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                                    if (recoveredValue100 == 0) {
                                       int recoveredValue101 = recoveredValue71 + (1);
                                       long recoveredValue102 = (recoveredValue70 >>> 1);
                                       long recoveredValue103 = recoveredValue102;
                                       int recoveredValue104 = recoveredValue72 + (-1);
                                       long recoveredValue105 = (long)(recoveredValue103);
                                       int recoveredValue106 = (int)(recoveredValue101);
                                       int recoveredValue107 = (int)(recoveredValue104);
                                       int recoveredValue108 = (int)(recoveredValue101);
                                       recoveredValue70 = recoveredValue105;
                                       recoveredValue71 = recoveredValue106;
                                       recoveredValue72 = recoveredValue107;
                                       recoveredValue73 = recoveredValue108;
                                       continue looprecoveredValue74;
                                    } else {
                                       int recoveredValue109 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                                       long recoveredValue110 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue109));
                                       this.spr_u2328__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue15), (int)(0), (long)(recoveredValue110), (int)(recoveredValue8), (int)(recoveredValue12));
                                       int recoveredValue111 = recoveredValue71 + (1);
                                       long recoveredValue112 = (recoveredValue70 >>> 1);
                                       long recoveredValue113 = recoveredValue112;
                                       int recoveredValue114 = recoveredValue72 + (-1);
                                       long recoveredValue115 = (long)(recoveredValue113);
                                       int recoveredValue116 = (int)(recoveredValue111);
                                       int recoveredValue117 = (int)(recoveredValue114);
                                       int recoveredValue118 = (int)(recoveredValue111);
                                       recoveredValue70 = recoveredValue115;
                                       recoveredValue71 = recoveredValue116;
                                       recoveredValue72 = recoveredValue117;
                                       recoveredValue73 = recoveredValue118;
                                       continue looprecoveredValue74;
                                    }
                                 } else {
                                    long recoveredValue119 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue96));
                                    long recoveredValue120 = recoveredValue119;
                                    int recoveredValue121 = recoveredValue96 + (1);
                                    this.spr_u233A__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue15), (int)(0), (int)(64), (long)(recoveredValue120), (int)(recoveredValue8), (int)(recoveredValue12));
                                    long recoveredValue122 = (long)(recoveredValue120);
                                    int recoveredValue123 = (int)(recoveredValue121);
                                    int recoveredValue124 = (int)(recoveredValue121);
                                    recoveredValue95 = recoveredValue122;
                                    recoveredValue96 = recoveredValue123;
                                    recoveredValue97 = recoveredValue124;
                                    continue looprecoveredValue98;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue125 = (recoveredValue9 + 1);
               int recoveredValue126 = recoveredValue125;
               com.spire.presentation.packages.sprvvf recoveredValue128 = new com.spire.presentation.packages.sprvvf((com.spire.presentation.packages.sprvvf)(arg2));
               com.spire.presentation.packages.sprvvf recoveredValue129 = recoveredValue128;
               long[] recoveredValue130 = ((com.spire.presentation.packages.sprvvf)(recoveredValue129)).spr_u2339__u224C_();
               long[] recoveredValue131 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2339__u224C_();
               int recoveredValue132 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u250D__uFEFF__u2014_();
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue130), (int)(0), (java.lang.Object)(recoveredValue131), (int)(recoveredValue132), (int)(recoveredValue126));
               ((com.spire.presentation.packages.sprvvf)(recoveredValue129)).spr_u2544__u224C_((int)(recoveredValue8));
               int recoveredValue133 = 0;
               int recoveredValue134 = (int)(recoveredValue133);
               int recoveredValue135 = (int)(recoveredValue1);
               int recoveredValue136 = (int)(0);
               looprecoveredValue137: while (true) {
                  int recoveredValue138 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                  if (recoveredValue136 >= recoveredValue138) {
                     int recoveredValue139 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                     if (recoveredValue139 == 0) {
                        int recoveredValue140 = (recoveredValue5 & 63);
                        if (recoveredValue140 == 0) {
                           return;
                        } else {
                           int recoveredValue141 = (recoveredValue126 - 1);
                           int recoveredValue142 = (recoveredValue5 & 63);
                           long recoveredValue143 = (1L << recoveredValue142);
                           long recoveredValue144 = (recoveredValue143 - 1L);
                           ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue141), (long)(recoveredValue144));
                           return;
                        }
                     } else {
                        int recoveredValue145 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                        long recoveredValue146 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue145));
                        long recoveredValue147 = recoveredValue146;
                        int recoveredValue148 = 0;
                        long recoveredValue149 = (long)(recoveredValue147);
                        int recoveredValue150 = (int)(recoveredValue148);
                        int recoveredValue151 = (int)(recoveredValue135);
                        int recoveredValue152 = (int)(0);
                        looprecoveredValue153: while (true) {
                           int recoveredValue154 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                           if (recoveredValue152 >= recoveredValue154) {
                              int recoveredValue155 = (recoveredValue5 & 63);
                              if (recoveredValue155 == 0) {
                                 return;
                              } else {
                                 int recoveredValue156 = (recoveredValue126 - 1);
                                 int recoveredValue157 = (recoveredValue5 & 63);
                                 long recoveredValue158 = (1L << recoveredValue157);
                                 long recoveredValue159 = (recoveredValue158 - 1L);
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue156), (long)(recoveredValue159));
                                 return;
                              }
                           } else {
                              long recoveredValue160 = (recoveredValue149 & 1L);
                              int recoveredValue161 = (recoveredValue160 > 0L ? 1 : recoveredValue160 == 0L ? 0 : -1);
                              if (recoveredValue161 == 0) {
                                 int recoveredValue162 = (recoveredValue151 * recoveredValue8);
                                 ((com.spire.presentation.packages.sprvvf)(recoveredValue129)).spr_u2544__u224C_((int)(recoveredValue162));
                                 int recoveredValue163 = recoveredValue150 + (1);
                                 long recoveredValue164 = (recoveredValue149 >>> 1);
                                 long recoveredValue165 = recoveredValue164;
                                 int recoveredValue166 = recoveredValue151 + (-1);
                                 long recoveredValue167 = (long)(recoveredValue165);
                                 int recoveredValue168 = (int)(recoveredValue163);
                                 int recoveredValue169 = (int)(recoveredValue166);
                                 int recoveredValue170 = (int)(recoveredValue163);
                                 recoveredValue149 = recoveredValue167;
                                 recoveredValue150 = recoveredValue168;
                                 recoveredValue151 = recoveredValue169;
                                 recoveredValue152 = recoveredValue170;
                                 continue looprecoveredValue153;
                              } else {
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u222E__u2247_((int)(0), (com.spire.presentation.packages.sprvvf)(recoveredValue129), (int)(0), (int)(recoveredValue126));
                                 ((com.spire.presentation.packages.sprvvf)(recoveredValue129)).spr_u2544__u224C_((int)(recoveredValue8));
                                 int recoveredValue171 = (recoveredValue150 + 1);
                                 long recoveredValue172 = (recoveredValue149 >>> 1);
                                 this.spr_u2328__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue129), (int)(recoveredValue171), (long)(recoveredValue172), (int)(recoveredValue8), (int)(recoveredValue126));
                                 int recoveredValue173 = recoveredValue150 + (1);
                                 long recoveredValue174 = (recoveredValue149 >>> 1);
                                 long recoveredValue175 = recoveredValue174;
                                 int recoveredValue176 = recoveredValue151 + (-1);
                                 long recoveredValue177 = (long)(recoveredValue175);
                                 int recoveredValue178 = (int)(recoveredValue173);
                                 int recoveredValue179 = (int)(recoveredValue176);
                                 int recoveredValue180 = (int)(recoveredValue173);
                                 recoveredValue149 = recoveredValue177;
                                 recoveredValue150 = recoveredValue178;
                                 recoveredValue151 = recoveredValue179;
                                 recoveredValue152 = recoveredValue180;
                                 continue looprecoveredValue153;
                              }
                           }
                        }
                     }
                  } else {
                     long recoveredValue181 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue134));
                     long recoveredValue182 = recoveredValue181;
                     int recoveredValue183 = 0;
                     long recoveredValue184 = (long)(recoveredValue182);
                     int recoveredValue185 = (int)(recoveredValue183);
                     int recoveredValue186 = (int)(recoveredValue135);
                     int recoveredValue187 = (int)(0);
                     looprecoveredValue188: while (true) {
                        if (recoveredValue187 >= 64) {
                           int recoveredValue189 = recoveredValue134 + (1);
                           int recoveredValue190 = (int)(recoveredValue189);
                           int recoveredValue191 = (int)(recoveredValue186);
                           int recoveredValue192 = (int)(recoveredValue189);
                           recoveredValue134 = recoveredValue190;
                           recoveredValue135 = recoveredValue191;
                           recoveredValue136 = recoveredValue192;
                           continue looprecoveredValue137;
                        } else {
                           long recoveredValue193 = (recoveredValue184 & 1L);
                           int recoveredValue194 = (recoveredValue193 > 0L ? 1 : recoveredValue193 == 0L ? 0 : -1);
                           if (recoveredValue194 == 0) {
                              int recoveredValue195 = (recoveredValue186 * recoveredValue8);
                              ((com.spire.presentation.packages.sprvvf)(recoveredValue129)).spr_u2544__u224C_((int)(recoveredValue195));
                              int recoveredValue196 = recoveredValue185 + (1);
                              long recoveredValue197 = (recoveredValue184 >>> 1);
                              long recoveredValue198 = recoveredValue197;
                              int recoveredValue199 = recoveredValue186 + (-1);
                              long recoveredValue200 = (long)(recoveredValue198);
                              int recoveredValue201 = (int)(recoveredValue196);
                              int recoveredValue202 = (int)(recoveredValue199);
                              int recoveredValue203 = (int)(recoveredValue196);
                              recoveredValue184 = recoveredValue200;
                              recoveredValue185 = recoveredValue201;
                              recoveredValue186 = recoveredValue202;
                              recoveredValue187 = recoveredValue203;
                              continue looprecoveredValue188;
                           } else {
                              ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u222E__u2247_((int)(0), (com.spire.presentation.packages.sprvvf)(recoveredValue129), (int)(0), (int)(recoveredValue126));
                              ((com.spire.presentation.packages.sprvvf)(recoveredValue129)).spr_u2544__u224C_((int)(recoveredValue8));
                              long recoveredValue204 = (recoveredValue184 >>> 1);
                              long recoveredValue205 = recoveredValue204;
                              int recoveredValue206 = (recoveredValue185 + 1);
                              this.spr_u233A__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue129), (int)(recoveredValue206), (int)(64), (long)(recoveredValue205), (int)(recoveredValue8), (int)(recoveredValue126));
                              int recoveredValue207 = (recoveredValue134 + 1);
                              int recoveredValue208 = recoveredValue207;
                              long recoveredValue209 = (long)(recoveredValue205);
                              int recoveredValue210 = (int)(recoveredValue208);
                              int recoveredValue211 = (int)(recoveredValue207);
                              looprecoveredValue212: while (true) {
                                 int recoveredValue213 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                                 if (recoveredValue211 >= recoveredValue213) {
                                    int recoveredValue214 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                                    if (recoveredValue214 == 0) {
                                       int recoveredValue215 = recoveredValue185 + (1);
                                       long recoveredValue216 = (recoveredValue184 >>> 1);
                                       long recoveredValue217 = recoveredValue216;
                                       int recoveredValue218 = recoveredValue186 + (-1);
                                       long recoveredValue219 = (long)(recoveredValue217);
                                       int recoveredValue220 = (int)(recoveredValue215);
                                       int recoveredValue221 = (int)(recoveredValue218);
                                       int recoveredValue222 = (int)(recoveredValue215);
                                       recoveredValue184 = recoveredValue219;
                                       recoveredValue185 = recoveredValue220;
                                       recoveredValue186 = recoveredValue221;
                                       recoveredValue187 = recoveredValue222;
                                       continue looprecoveredValue188;
                                    } else {
                                       int recoveredValue223 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                                       long recoveredValue224 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue223));
                                       this.spr_u2328__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue129), (int)(0), (long)(recoveredValue224), (int)(recoveredValue8), (int)(recoveredValue126));
                                       int recoveredValue225 = recoveredValue185 + (1);
                                       long recoveredValue226 = (recoveredValue184 >>> 1);
                                       long recoveredValue227 = recoveredValue226;
                                       int recoveredValue228 = recoveredValue186 + (-1);
                                       long recoveredValue229 = (long)(recoveredValue227);
                                       int recoveredValue230 = (int)(recoveredValue225);
                                       int recoveredValue231 = (int)(recoveredValue228);
                                       int recoveredValue232 = (int)(recoveredValue225);
                                       recoveredValue184 = recoveredValue229;
                                       recoveredValue185 = recoveredValue230;
                                       recoveredValue186 = recoveredValue231;
                                       recoveredValue187 = recoveredValue232;
                                       continue looprecoveredValue188;
                                    }
                                 } else {
                                    long recoveredValue233 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue210));
                                    long recoveredValue234 = recoveredValue233;
                                    int recoveredValue235 = recoveredValue210 + (1);
                                    this.spr_u233A__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue129), (int)(0), (int)(64), (long)(recoveredValue234), (int)(recoveredValue8), (int)(recoveredValue126));
                                    long recoveredValue236 = (long)(recoveredValue234);
                                    int recoveredValue237 = (int)(recoveredValue235);
                                    int recoveredValue238 = (int)(recoveredValue235);
                                    recoveredValue209 = recoveredValue236;
                                    recoveredValue210 = recoveredValue237;
                                    recoveredValue211 = recoveredValue238;
                                    continue looprecoveredValue212;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue239 = (recoveredValue5 >>> 3);
            int recoveredValue240 = (recoveredValue239 + 1);
            int recoveredValue241 = recoveredValue240;
            int recoveredValue242 = (recoveredValue241 >>> 3);
            int recoveredValue243 = (recoveredValue241 & 7);
            if (recoveredValue243 == 0) {
               int recoveredValue244 = (recoveredValue242 + 0);
               int recoveredValue245 = recoveredValue244;
               com.spire.presentation.packages.sprvvf recoveredValue247 = new com.spire.presentation.packages.sprvvf((com.spire.presentation.packages.sprvvf)(arg2));
               com.spire.presentation.packages.sprvvf recoveredValue248 = recoveredValue247;
               long[] recoveredValue249 = ((com.spire.presentation.packages.sprvvf)(recoveredValue248)).spr_u2339__u224C_();
               long[] recoveredValue250 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2339__u224C_();
               int recoveredValue251 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u250D__uFEFF__u2014_();
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue249), (int)(0), (java.lang.Object)(recoveredValue250), (int)(recoveredValue251), (int)(recoveredValue245));
               ((com.spire.presentation.packages.sprvvf)(recoveredValue248)).spr_u2544__u224C_((int)(recoveredValue241));
               int recoveredValue252 = 0;
               int recoveredValue253 = (int)(recoveredValue252);
               int recoveredValue254 = (int)(recoveredValue1);
               int recoveredValue255 = (int)(0);
               looprecoveredValue256: while (true) {
                  int recoveredValue257 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                  if (recoveredValue255 >= recoveredValue257) {
                     int recoveredValue258 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                     if (recoveredValue258 == 0) {
                        int recoveredValue259 = (recoveredValue5 & 63);
                        if (recoveredValue259 == 0) {
                           return;
                        } else {
                           int recoveredValue260 = (recoveredValue245 - 1);
                           int recoveredValue261 = (recoveredValue5 & 63);
                           long recoveredValue262 = (1L << recoveredValue261);
                           long recoveredValue263 = (recoveredValue262 - 1L);
                           ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue260), (long)(recoveredValue263));
                           return;
                        }
                     } else {
                        int recoveredValue264 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                        long recoveredValue265 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue264));
                        long recoveredValue266 = recoveredValue265;
                        int recoveredValue267 = 0;
                        long recoveredValue268 = (long)(recoveredValue266);
                        int recoveredValue269 = (int)(recoveredValue267);
                        int recoveredValue270 = (int)(recoveredValue254);
                        int recoveredValue271 = (int)(0);
                        looprecoveredValue272: while (true) {
                           int recoveredValue273 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                           if (recoveredValue271 >= recoveredValue273) {
                              int recoveredValue274 = (recoveredValue5 & 63);
                              if (recoveredValue274 == 0) {
                                 return;
                              } else {
                                 int recoveredValue275 = (recoveredValue245 - 1);
                                 int recoveredValue276 = (recoveredValue5 & 63);
                                 long recoveredValue277 = (1L << recoveredValue276);
                                 long recoveredValue278 = (recoveredValue277 - 1L);
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue275), (long)(recoveredValue278));
                                 return;
                              }
                           } else {
                              long recoveredValue279 = (recoveredValue268 & 1L);
                              int recoveredValue280 = (recoveredValue279 > 0L ? 1 : recoveredValue279 == 0L ? 0 : -1);
                              if (recoveredValue280 == 0) {
                                 int recoveredValue281 = (recoveredValue270 * recoveredValue241);
                                 ((com.spire.presentation.packages.sprvvf)(recoveredValue248)).spr_u2544__u224C_((int)(recoveredValue281));
                                 int recoveredValue282 = recoveredValue269 + (1);
                                 long recoveredValue283 = (recoveredValue268 >>> 1);
                                 long recoveredValue284 = recoveredValue283;
                                 int recoveredValue285 = recoveredValue270 + (-1);
                                 long recoveredValue286 = (long)(recoveredValue284);
                                 int recoveredValue287 = (int)(recoveredValue282);
                                 int recoveredValue288 = (int)(recoveredValue285);
                                 int recoveredValue289 = (int)(recoveredValue282);
                                 recoveredValue268 = recoveredValue286;
                                 recoveredValue269 = recoveredValue287;
                                 recoveredValue270 = recoveredValue288;
                                 recoveredValue271 = recoveredValue289;
                                 continue looprecoveredValue272;
                              } else {
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u222E__u2247_((int)(0), (com.spire.presentation.packages.sprvvf)(recoveredValue248), (int)(0), (int)(recoveredValue245));
                                 ((com.spire.presentation.packages.sprvvf)(recoveredValue248)).spr_u2544__u224C_((int)(recoveredValue241));
                                 int recoveredValue290 = (recoveredValue269 + 1);
                                 long recoveredValue291 = (recoveredValue268 >>> 1);
                                 this.spr_u2328__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue248), (int)(recoveredValue290), (long)(recoveredValue291), (int)(recoveredValue241), (int)(recoveredValue245));
                                 int recoveredValue292 = recoveredValue269 + (1);
                                 long recoveredValue293 = (recoveredValue268 >>> 1);
                                 long recoveredValue294 = recoveredValue293;
                                 int recoveredValue295 = recoveredValue270 + (-1);
                                 long recoveredValue296 = (long)(recoveredValue294);
                                 int recoveredValue297 = (int)(recoveredValue292);
                                 int recoveredValue298 = (int)(recoveredValue295);
                                 int recoveredValue299 = (int)(recoveredValue292);
                                 recoveredValue268 = recoveredValue296;
                                 recoveredValue269 = recoveredValue297;
                                 recoveredValue270 = recoveredValue298;
                                 recoveredValue271 = recoveredValue299;
                                 continue looprecoveredValue272;
                              }
                           }
                        }
                     }
                  } else {
                     long recoveredValue300 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue253));
                     long recoveredValue301 = recoveredValue300;
                     int recoveredValue302 = 0;
                     long recoveredValue303 = (long)(recoveredValue301);
                     int recoveredValue304 = (int)(recoveredValue302);
                     int recoveredValue305 = (int)(recoveredValue254);
                     int recoveredValue306 = (int)(0);
                     looprecoveredValue307: while (true) {
                        if (recoveredValue306 >= 64) {
                           int recoveredValue308 = recoveredValue253 + (1);
                           int recoveredValue309 = (int)(recoveredValue308);
                           int recoveredValue310 = (int)(recoveredValue305);
                           int recoveredValue311 = (int)(recoveredValue308);
                           recoveredValue253 = recoveredValue309;
                           recoveredValue254 = recoveredValue310;
                           recoveredValue255 = recoveredValue311;
                           continue looprecoveredValue256;
                        } else {
                           long recoveredValue312 = (recoveredValue303 & 1L);
                           int recoveredValue313 = (recoveredValue312 > 0L ? 1 : recoveredValue312 == 0L ? 0 : -1);
                           if (recoveredValue313 == 0) {
                              int recoveredValue314 = (recoveredValue305 * recoveredValue241);
                              ((com.spire.presentation.packages.sprvvf)(recoveredValue248)).spr_u2544__u224C_((int)(recoveredValue314));
                              int recoveredValue315 = recoveredValue304 + (1);
                              long recoveredValue316 = (recoveredValue303 >>> 1);
                              long recoveredValue317 = recoveredValue316;
                              int recoveredValue318 = recoveredValue305 + (-1);
                              long recoveredValue319 = (long)(recoveredValue317);
                              int recoveredValue320 = (int)(recoveredValue315);
                              int recoveredValue321 = (int)(recoveredValue318);
                              int recoveredValue322 = (int)(recoveredValue315);
                              recoveredValue303 = recoveredValue319;
                              recoveredValue304 = recoveredValue320;
                              recoveredValue305 = recoveredValue321;
                              recoveredValue306 = recoveredValue322;
                              continue looprecoveredValue307;
                           } else {
                              ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u222E__u2247_((int)(0), (com.spire.presentation.packages.sprvvf)(recoveredValue248), (int)(0), (int)(recoveredValue245));
                              ((com.spire.presentation.packages.sprvvf)(recoveredValue248)).spr_u2544__u224C_((int)(recoveredValue241));
                              long recoveredValue323 = (recoveredValue303 >>> 1);
                              long recoveredValue324 = recoveredValue323;
                              int recoveredValue325 = (recoveredValue304 + 1);
                              this.spr_u233A__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue248), (int)(recoveredValue325), (int)(64), (long)(recoveredValue324), (int)(recoveredValue241), (int)(recoveredValue245));
                              int recoveredValue326 = (recoveredValue253 + 1);
                              int recoveredValue327 = recoveredValue326;
                              long recoveredValue328 = (long)(recoveredValue324);
                              int recoveredValue329 = (int)(recoveredValue327);
                              int recoveredValue330 = (int)(recoveredValue326);
                              looprecoveredValue331: while (true) {
                                 int recoveredValue332 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                                 if (recoveredValue330 >= recoveredValue332) {
                                    int recoveredValue333 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                                    if (recoveredValue333 == 0) {
                                       int recoveredValue334 = recoveredValue304 + (1);
                                       long recoveredValue335 = (recoveredValue303 >>> 1);
                                       long recoveredValue336 = recoveredValue335;
                                       int recoveredValue337 = recoveredValue305 + (-1);
                                       long recoveredValue338 = (long)(recoveredValue336);
                                       int recoveredValue339 = (int)(recoveredValue334);
                                       int recoveredValue340 = (int)(recoveredValue337);
                                       int recoveredValue341 = (int)(recoveredValue334);
                                       recoveredValue303 = recoveredValue338;
                                       recoveredValue304 = recoveredValue339;
                                       recoveredValue305 = recoveredValue340;
                                       recoveredValue306 = recoveredValue341;
                                       continue looprecoveredValue307;
                                    } else {
                                       int recoveredValue342 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                                       long recoveredValue343 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue342));
                                       this.spr_u2328__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue248), (int)(0), (long)(recoveredValue343), (int)(recoveredValue241), (int)(recoveredValue245));
                                       int recoveredValue344 = recoveredValue304 + (1);
                                       long recoveredValue345 = (recoveredValue303 >>> 1);
                                       long recoveredValue346 = recoveredValue345;
                                       int recoveredValue347 = recoveredValue305 + (-1);
                                       long recoveredValue348 = (long)(recoveredValue346);
                                       int recoveredValue349 = (int)(recoveredValue344);
                                       int recoveredValue350 = (int)(recoveredValue347);
                                       int recoveredValue351 = (int)(recoveredValue344);
                                       recoveredValue303 = recoveredValue348;
                                       recoveredValue304 = recoveredValue349;
                                       recoveredValue305 = recoveredValue350;
                                       recoveredValue306 = recoveredValue351;
                                       continue looprecoveredValue307;
                                    }
                                 } else {
                                    long recoveredValue352 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue329));
                                    long recoveredValue353 = recoveredValue352;
                                    int recoveredValue354 = recoveredValue329 + (1);
                                    this.spr_u233A__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue248), (int)(0), (int)(64), (long)(recoveredValue353), (int)(recoveredValue241), (int)(recoveredValue245));
                                    long recoveredValue355 = (long)(recoveredValue353);
                                    int recoveredValue356 = (int)(recoveredValue354);
                                    int recoveredValue357 = (int)(recoveredValue354);
                                    recoveredValue328 = recoveredValue355;
                                    recoveredValue329 = recoveredValue356;
                                    recoveredValue330 = recoveredValue357;
                                    continue looprecoveredValue331;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue358 = (recoveredValue242 + 1);
               int recoveredValue359 = recoveredValue358;
               com.spire.presentation.packages.sprvvf recoveredValue361 = new com.spire.presentation.packages.sprvvf((com.spire.presentation.packages.sprvvf)(arg2));
               com.spire.presentation.packages.sprvvf recoveredValue362 = recoveredValue361;
               long[] recoveredValue363 = ((com.spire.presentation.packages.sprvvf)(recoveredValue362)).spr_u2339__u224C_();
               long[] recoveredValue364 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2339__u224C_();
               int recoveredValue365 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u250D__uFEFF__u2014_();
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue363), (int)(0), (java.lang.Object)(recoveredValue364), (int)(recoveredValue365), (int)(recoveredValue359));
               ((com.spire.presentation.packages.sprvvf)(recoveredValue362)).spr_u2544__u224C_((int)(recoveredValue241));
               int recoveredValue366 = 0;
               int recoveredValue367 = (int)(recoveredValue366);
               int recoveredValue368 = (int)(recoveredValue1);
               int recoveredValue369 = (int)(0);
               looprecoveredValue370: while (true) {
                  int recoveredValue371 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                  if (recoveredValue369 >= recoveredValue371) {
                     int recoveredValue372 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                     if (recoveredValue372 == 0) {
                        int recoveredValue373 = (recoveredValue5 & 63);
                        if (recoveredValue373 == 0) {
                           return;
                        } else {
                           int recoveredValue374 = (recoveredValue359 - 1);
                           int recoveredValue375 = (recoveredValue5 & 63);
                           long recoveredValue376 = (1L << recoveredValue375);
                           long recoveredValue377 = (recoveredValue376 - 1L);
                           ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue374), (long)(recoveredValue377));
                           return;
                        }
                     } else {
                        int recoveredValue378 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                        long recoveredValue379 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue378));
                        long recoveredValue380 = recoveredValue379;
                        int recoveredValue381 = 0;
                        long recoveredValue382 = (long)(recoveredValue380);
                        int recoveredValue383 = (int)(recoveredValue381);
                        int recoveredValue384 = (int)(recoveredValue368);
                        int recoveredValue385 = (int)(0);
                        looprecoveredValue386: while (true) {
                           int recoveredValue387 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                           if (recoveredValue385 >= recoveredValue387) {
                              int recoveredValue388 = (recoveredValue5 & 63);
                              if (recoveredValue388 == 0) {
                                 return;
                              } else {
                                 int recoveredValue389 = (recoveredValue359 - 1);
                                 int recoveredValue390 = (recoveredValue5 & 63);
                                 long recoveredValue391 = (1L << recoveredValue390);
                                 long recoveredValue392 = (recoveredValue391 - 1L);
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue389), (long)(recoveredValue392));
                                 return;
                              }
                           } else {
                              long recoveredValue393 = (recoveredValue382 & 1L);
                              int recoveredValue394 = (recoveredValue393 > 0L ? 1 : recoveredValue393 == 0L ? 0 : -1);
                              if (recoveredValue394 == 0) {
                                 int recoveredValue395 = (recoveredValue384 * recoveredValue241);
                                 ((com.spire.presentation.packages.sprvvf)(recoveredValue362)).spr_u2544__u224C_((int)(recoveredValue395));
                                 int recoveredValue396 = recoveredValue383 + (1);
                                 long recoveredValue397 = (recoveredValue382 >>> 1);
                                 long recoveredValue398 = recoveredValue397;
                                 int recoveredValue399 = recoveredValue384 + (-1);
                                 long recoveredValue400 = (long)(recoveredValue398);
                                 int recoveredValue401 = (int)(recoveredValue396);
                                 int recoveredValue402 = (int)(recoveredValue399);
                                 int recoveredValue403 = (int)(recoveredValue396);
                                 recoveredValue382 = recoveredValue400;
                                 recoveredValue383 = recoveredValue401;
                                 recoveredValue384 = recoveredValue402;
                                 recoveredValue385 = recoveredValue403;
                                 continue looprecoveredValue386;
                              } else {
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u222E__u2247_((int)(0), (com.spire.presentation.packages.sprvvf)(recoveredValue362), (int)(0), (int)(recoveredValue359));
                                 ((com.spire.presentation.packages.sprvvf)(recoveredValue362)).spr_u2544__u224C_((int)(recoveredValue241));
                                 int recoveredValue404 = (recoveredValue383 + 1);
                                 long recoveredValue405 = (recoveredValue382 >>> 1);
                                 this.spr_u2328__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue362), (int)(recoveredValue404), (long)(recoveredValue405), (int)(recoveredValue241), (int)(recoveredValue359));
                                 int recoveredValue406 = recoveredValue383 + (1);
                                 long recoveredValue407 = (recoveredValue382 >>> 1);
                                 long recoveredValue408 = recoveredValue407;
                                 int recoveredValue409 = recoveredValue384 + (-1);
                                 long recoveredValue410 = (long)(recoveredValue408);
                                 int recoveredValue411 = (int)(recoveredValue406);
                                 int recoveredValue412 = (int)(recoveredValue409);
                                 int recoveredValue413 = (int)(recoveredValue406);
                                 recoveredValue382 = recoveredValue410;
                                 recoveredValue383 = recoveredValue411;
                                 recoveredValue384 = recoveredValue412;
                                 recoveredValue385 = recoveredValue413;
                                 continue looprecoveredValue386;
                              }
                           }
                        }
                     }
                  } else {
                     long recoveredValue414 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue367));
                     long recoveredValue415 = recoveredValue414;
                     int recoveredValue416 = 0;
                     long recoveredValue417 = (long)(recoveredValue415);
                     int recoveredValue418 = (int)(recoveredValue416);
                     int recoveredValue419 = (int)(recoveredValue368);
                     int recoveredValue420 = (int)(0);
                     looprecoveredValue421: while (true) {
                        if (recoveredValue420 >= 64) {
                           int recoveredValue422 = recoveredValue367 + (1);
                           int recoveredValue423 = (int)(recoveredValue422);
                           int recoveredValue424 = (int)(recoveredValue419);
                           int recoveredValue425 = (int)(recoveredValue422);
                           recoveredValue367 = recoveredValue423;
                           recoveredValue368 = recoveredValue424;
                           recoveredValue369 = recoveredValue425;
                           continue looprecoveredValue370;
                        } else {
                           long recoveredValue426 = (recoveredValue417 & 1L);
                           int recoveredValue427 = (recoveredValue426 > 0L ? 1 : recoveredValue426 == 0L ? 0 : -1);
                           if (recoveredValue427 == 0) {
                              int recoveredValue428 = (recoveredValue419 * recoveredValue241);
                              ((com.spire.presentation.packages.sprvvf)(recoveredValue362)).spr_u2544__u224C_((int)(recoveredValue428));
                              int recoveredValue429 = recoveredValue418 + (1);
                              long recoveredValue430 = (recoveredValue417 >>> 1);
                              long recoveredValue431 = recoveredValue430;
                              int recoveredValue432 = recoveredValue419 + (-1);
                              long recoveredValue433 = (long)(recoveredValue431);
                              int recoveredValue434 = (int)(recoveredValue429);
                              int recoveredValue435 = (int)(recoveredValue432);
                              int recoveredValue436 = (int)(recoveredValue429);
                              recoveredValue417 = recoveredValue433;
                              recoveredValue418 = recoveredValue434;
                              recoveredValue419 = recoveredValue435;
                              recoveredValue420 = recoveredValue436;
                              continue looprecoveredValue421;
                           } else {
                              ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u222E__u2247_((int)(0), (com.spire.presentation.packages.sprvvf)(recoveredValue362), (int)(0), (int)(recoveredValue359));
                              ((com.spire.presentation.packages.sprvvf)(recoveredValue362)).spr_u2544__u224C_((int)(recoveredValue241));
                              long recoveredValue437 = (recoveredValue417 >>> 1);
                              long recoveredValue438 = recoveredValue437;
                              int recoveredValue439 = (recoveredValue418 + 1);
                              this.spr_u233A__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue362), (int)(recoveredValue439), (int)(64), (long)(recoveredValue438), (int)(recoveredValue241), (int)(recoveredValue359));
                              int recoveredValue440 = (recoveredValue367 + 1);
                              int recoveredValue441 = recoveredValue440;
                              long recoveredValue442 = (long)(recoveredValue438);
                              int recoveredValue443 = (int)(recoveredValue441);
                              int recoveredValue444 = (int)(recoveredValue440);
                              looprecoveredValue445: while (true) {
                                 int recoveredValue446 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                                 if (recoveredValue444 >= recoveredValue446) {
                                    int recoveredValue447 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                                    if (recoveredValue447 == 0) {
                                       int recoveredValue448 = recoveredValue418 + (1);
                                       long recoveredValue449 = (recoveredValue417 >>> 1);
                                       long recoveredValue450 = recoveredValue449;
                                       int recoveredValue451 = recoveredValue419 + (-1);
                                       long recoveredValue452 = (long)(recoveredValue450);
                                       int recoveredValue453 = (int)(recoveredValue448);
                                       int recoveredValue454 = (int)(recoveredValue451);
                                       int recoveredValue455 = (int)(recoveredValue448);
                                       recoveredValue417 = recoveredValue452;
                                       recoveredValue418 = recoveredValue453;
                                       recoveredValue419 = recoveredValue454;
                                       recoveredValue420 = recoveredValue455;
                                       continue looprecoveredValue421;
                                    } else {
                                       int recoveredValue456 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                                       long recoveredValue457 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue456));
                                       this.spr_u2328__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue362), (int)(0), (long)(recoveredValue457), (int)(recoveredValue241), (int)(recoveredValue359));
                                       int recoveredValue458 = recoveredValue418 + (1);
                                       long recoveredValue459 = (recoveredValue417 >>> 1);
                                       long recoveredValue460 = recoveredValue459;
                                       int recoveredValue461 = recoveredValue419 + (-1);
                                       long recoveredValue462 = (long)(recoveredValue460);
                                       int recoveredValue463 = (int)(recoveredValue458);
                                       int recoveredValue464 = (int)(recoveredValue461);
                                       int recoveredValue465 = (int)(recoveredValue458);
                                       recoveredValue417 = recoveredValue462;
                                       recoveredValue418 = recoveredValue463;
                                       recoveredValue419 = recoveredValue464;
                                       recoveredValue420 = recoveredValue465;
                                       continue looprecoveredValue421;
                                    }
                                 } else {
                                    long recoveredValue466 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue443));
                                    long recoveredValue467 = recoveredValue466;
                                    int recoveredValue468 = recoveredValue443 + (1);
                                    this.spr_u233A__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue362), (int)(0), (int)(64), (long)(recoveredValue467), (int)(recoveredValue241), (int)(recoveredValue359));
                                    long recoveredValue469 = (long)(recoveredValue467);
                                    int recoveredValue470 = (int)(recoveredValue468);
                                    int recoveredValue471 = (int)(recoveredValue468);
                                    recoveredValue442 = recoveredValue469;
                                    recoveredValue443 = recoveredValue470;
                                    recoveredValue444 = recoveredValue471;
                                    continue looprecoveredValue445;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue472 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2444_;
         int recoveredValue473 = (recoveredValue472 >>> 3);
         int recoveredValue474 = (recoveredValue473 << 3);
         int recoveredValue475 = recoveredValue474;
         int recoveredValue476 = (recoveredValue475 & 7);
         if (recoveredValue476 == 0) {
            int recoveredValue477 = (recoveredValue475 >>> 3);
            int recoveredValue478 = recoveredValue477;
            int recoveredValue479 = (recoveredValue478 >>> 3);
            int recoveredValue480 = (recoveredValue478 & 7);
            if (recoveredValue480 == 0) {
               int recoveredValue481 = (recoveredValue479 + 0);
               int recoveredValue482 = recoveredValue481;
               com.spire.presentation.packages.sprvvf recoveredValue484 = new com.spire.presentation.packages.sprvvf((com.spire.presentation.packages.sprvvf)(arg2));
               com.spire.presentation.packages.sprvvf recoveredValue485 = recoveredValue484;
               long[] recoveredValue486 = ((com.spire.presentation.packages.sprvvf)(recoveredValue485)).spr_u2339__u224C_();
               long[] recoveredValue487 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2339__u224C_();
               int recoveredValue488 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u250D__uFEFF__u2014_();
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue486), (int)(0), (java.lang.Object)(recoveredValue487), (int)(recoveredValue488), (int)(recoveredValue482));
               ((com.spire.presentation.packages.sprvvf)(recoveredValue485)).spr_u2544__u224C_((int)(recoveredValue478));
               int recoveredValue489 = 0;
               int recoveredValue490 = (int)(recoveredValue489);
               int recoveredValue491 = (int)(recoveredValue1);
               int recoveredValue492 = (int)(0);
               looprecoveredValue493: while (true) {
                  int recoveredValue494 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                  if (recoveredValue492 >= recoveredValue494) {
                     int recoveredValue495 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                     if (recoveredValue495 == 0) {
                        int recoveredValue496 = (recoveredValue475 & 63);
                        if (recoveredValue496 == 0) {
                           return;
                        } else {
                           int recoveredValue497 = (recoveredValue482 - 1);
                           int recoveredValue498 = (recoveredValue475 & 63);
                           long recoveredValue499 = (1L << recoveredValue498);
                           long recoveredValue500 = (recoveredValue499 - 1L);
                           ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue497), (long)(recoveredValue500));
                           return;
                        }
                     } else {
                        int recoveredValue501 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                        long recoveredValue502 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue501));
                        long recoveredValue503 = recoveredValue502;
                        int recoveredValue504 = 0;
                        long recoveredValue505 = (long)(recoveredValue503);
                        int recoveredValue506 = (int)(recoveredValue504);
                        int recoveredValue507 = (int)(recoveredValue491);
                        int recoveredValue508 = (int)(0);
                        looprecoveredValue509: while (true) {
                           int recoveredValue510 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                           if (recoveredValue508 >= recoveredValue510) {
                              int recoveredValue511 = (recoveredValue475 & 63);
                              if (recoveredValue511 == 0) {
                                 return;
                              } else {
                                 int recoveredValue512 = (recoveredValue482 - 1);
                                 int recoveredValue513 = (recoveredValue475 & 63);
                                 long recoveredValue514 = (1L << recoveredValue513);
                                 long recoveredValue515 = (recoveredValue514 - 1L);
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue512), (long)(recoveredValue515));
                                 return;
                              }
                           } else {
                              long recoveredValue516 = (recoveredValue505 & 1L);
                              int recoveredValue517 = (recoveredValue516 > 0L ? 1 : recoveredValue516 == 0L ? 0 : -1);
                              if (recoveredValue517 == 0) {
                                 int recoveredValue518 = (recoveredValue507 * recoveredValue478);
                                 ((com.spire.presentation.packages.sprvvf)(recoveredValue485)).spr_u2544__u224C_((int)(recoveredValue518));
                                 int recoveredValue519 = recoveredValue506 + (1);
                                 long recoveredValue520 = (recoveredValue505 >>> 1);
                                 long recoveredValue521 = recoveredValue520;
                                 int recoveredValue522 = recoveredValue507 + (-1);
                                 long recoveredValue523 = (long)(recoveredValue521);
                                 int recoveredValue524 = (int)(recoveredValue519);
                                 int recoveredValue525 = (int)(recoveredValue522);
                                 int recoveredValue526 = (int)(recoveredValue519);
                                 recoveredValue505 = recoveredValue523;
                                 recoveredValue506 = recoveredValue524;
                                 recoveredValue507 = recoveredValue525;
                                 recoveredValue508 = recoveredValue526;
                                 continue looprecoveredValue509;
                              } else {
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u222E__u2247_((int)(0), (com.spire.presentation.packages.sprvvf)(recoveredValue485), (int)(0), (int)(recoveredValue482));
                                 ((com.spire.presentation.packages.sprvvf)(recoveredValue485)).spr_u2544__u224C_((int)(recoveredValue478));
                                 int recoveredValue527 = (recoveredValue506 + 1);
                                 long recoveredValue528 = (recoveredValue505 >>> 1);
                                 this.spr_u2328__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue485), (int)(recoveredValue527), (long)(recoveredValue528), (int)(recoveredValue478), (int)(recoveredValue482));
                                 int recoveredValue529 = recoveredValue506 + (1);
                                 long recoveredValue530 = (recoveredValue505 >>> 1);
                                 long recoveredValue531 = recoveredValue530;
                                 int recoveredValue532 = recoveredValue507 + (-1);
                                 long recoveredValue533 = (long)(recoveredValue531);
                                 int recoveredValue534 = (int)(recoveredValue529);
                                 int recoveredValue535 = (int)(recoveredValue532);
                                 int recoveredValue536 = (int)(recoveredValue529);
                                 recoveredValue505 = recoveredValue533;
                                 recoveredValue506 = recoveredValue534;
                                 recoveredValue507 = recoveredValue535;
                                 recoveredValue508 = recoveredValue536;
                                 continue looprecoveredValue509;
                              }
                           }
                        }
                     }
                  } else {
                     long recoveredValue537 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue490));
                     long recoveredValue538 = recoveredValue537;
                     int recoveredValue539 = 0;
                     long recoveredValue540 = (long)(recoveredValue538);
                     int recoveredValue541 = (int)(recoveredValue539);
                     int recoveredValue542 = (int)(recoveredValue491);
                     int recoveredValue543 = (int)(0);
                     looprecoveredValue544: while (true) {
                        if (recoveredValue543 >= 64) {
                           int recoveredValue545 = recoveredValue490 + (1);
                           int recoveredValue546 = (int)(recoveredValue545);
                           int recoveredValue547 = (int)(recoveredValue542);
                           int recoveredValue548 = (int)(recoveredValue545);
                           recoveredValue490 = recoveredValue546;
                           recoveredValue491 = recoveredValue547;
                           recoveredValue492 = recoveredValue548;
                           continue looprecoveredValue493;
                        } else {
                           long recoveredValue549 = (recoveredValue540 & 1L);
                           int recoveredValue550 = (recoveredValue549 > 0L ? 1 : recoveredValue549 == 0L ? 0 : -1);
                           if (recoveredValue550 == 0) {
                              int recoveredValue551 = (recoveredValue542 * recoveredValue478);
                              ((com.spire.presentation.packages.sprvvf)(recoveredValue485)).spr_u2544__u224C_((int)(recoveredValue551));
                              int recoveredValue552 = recoveredValue541 + (1);
                              long recoveredValue553 = (recoveredValue540 >>> 1);
                              long recoveredValue554 = recoveredValue553;
                              int recoveredValue555 = recoveredValue542 + (-1);
                              long recoveredValue556 = (long)(recoveredValue554);
                              int recoveredValue557 = (int)(recoveredValue552);
                              int recoveredValue558 = (int)(recoveredValue555);
                              int recoveredValue559 = (int)(recoveredValue552);
                              recoveredValue540 = recoveredValue556;
                              recoveredValue541 = recoveredValue557;
                              recoveredValue542 = recoveredValue558;
                              recoveredValue543 = recoveredValue559;
                              continue looprecoveredValue544;
                           } else {
                              ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u222E__u2247_((int)(0), (com.spire.presentation.packages.sprvvf)(recoveredValue485), (int)(0), (int)(recoveredValue482));
                              ((com.spire.presentation.packages.sprvvf)(recoveredValue485)).spr_u2544__u224C_((int)(recoveredValue478));
                              long recoveredValue560 = (recoveredValue540 >>> 1);
                              long recoveredValue561 = recoveredValue560;
                              int recoveredValue562 = (recoveredValue541 + 1);
                              this.spr_u233A__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue485), (int)(recoveredValue562), (int)(64), (long)(recoveredValue561), (int)(recoveredValue478), (int)(recoveredValue482));
                              int recoveredValue563 = (recoveredValue490 + 1);
                              int recoveredValue564 = recoveredValue563;
                              long recoveredValue565 = (long)(recoveredValue561);
                              int recoveredValue566 = (int)(recoveredValue564);
                              int recoveredValue567 = (int)(recoveredValue563);
                              looprecoveredValue568: while (true) {
                                 int recoveredValue569 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                                 if (recoveredValue567 >= recoveredValue569) {
                                    int recoveredValue570 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                                    if (recoveredValue570 == 0) {
                                       int recoveredValue571 = recoveredValue541 + (1);
                                       long recoveredValue572 = (recoveredValue540 >>> 1);
                                       long recoveredValue573 = recoveredValue572;
                                       int recoveredValue574 = recoveredValue542 + (-1);
                                       long recoveredValue575 = (long)(recoveredValue573);
                                       int recoveredValue576 = (int)(recoveredValue571);
                                       int recoveredValue577 = (int)(recoveredValue574);
                                       int recoveredValue578 = (int)(recoveredValue571);
                                       recoveredValue540 = recoveredValue575;
                                       recoveredValue541 = recoveredValue576;
                                       recoveredValue542 = recoveredValue577;
                                       recoveredValue543 = recoveredValue578;
                                       continue looprecoveredValue544;
                                    } else {
                                       int recoveredValue579 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                                       long recoveredValue580 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue579));
                                       this.spr_u2328__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue485), (int)(0), (long)(recoveredValue580), (int)(recoveredValue478), (int)(recoveredValue482));
                                       int recoveredValue581 = recoveredValue541 + (1);
                                       long recoveredValue582 = (recoveredValue540 >>> 1);
                                       long recoveredValue583 = recoveredValue582;
                                       int recoveredValue584 = recoveredValue542 + (-1);
                                       long recoveredValue585 = (long)(recoveredValue583);
                                       int recoveredValue586 = (int)(recoveredValue581);
                                       int recoveredValue587 = (int)(recoveredValue584);
                                       int recoveredValue588 = (int)(recoveredValue581);
                                       recoveredValue540 = recoveredValue585;
                                       recoveredValue541 = recoveredValue586;
                                       recoveredValue542 = recoveredValue587;
                                       recoveredValue543 = recoveredValue588;
                                       continue looprecoveredValue544;
                                    }
                                 } else {
                                    long recoveredValue589 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue566));
                                    long recoveredValue590 = recoveredValue589;
                                    int recoveredValue591 = recoveredValue566 + (1);
                                    this.spr_u233A__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue485), (int)(0), (int)(64), (long)(recoveredValue590), (int)(recoveredValue478), (int)(recoveredValue482));
                                    long recoveredValue592 = (long)(recoveredValue590);
                                    int recoveredValue593 = (int)(recoveredValue591);
                                    int recoveredValue594 = (int)(recoveredValue591);
                                    recoveredValue565 = recoveredValue592;
                                    recoveredValue566 = recoveredValue593;
                                    recoveredValue567 = recoveredValue594;
                                    continue looprecoveredValue568;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue595 = (recoveredValue479 + 1);
               int recoveredValue596 = recoveredValue595;
               com.spire.presentation.packages.sprvvf recoveredValue598 = new com.spire.presentation.packages.sprvvf((com.spire.presentation.packages.sprvvf)(arg2));
               com.spire.presentation.packages.sprvvf recoveredValue599 = recoveredValue598;
               long[] recoveredValue600 = ((com.spire.presentation.packages.sprvvf)(recoveredValue599)).spr_u2339__u224C_();
               long[] recoveredValue601 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2339__u224C_();
               int recoveredValue602 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u250D__uFEFF__u2014_();
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue600), (int)(0), (java.lang.Object)(recoveredValue601), (int)(recoveredValue602), (int)(recoveredValue596));
               ((com.spire.presentation.packages.sprvvf)(recoveredValue599)).spr_u2544__u224C_((int)(recoveredValue478));
               int recoveredValue603 = 0;
               int recoveredValue604 = (int)(recoveredValue603);
               int recoveredValue605 = (int)(recoveredValue1);
               int recoveredValue606 = (int)(0);
               looprecoveredValue607: while (true) {
                  int recoveredValue608 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                  if (recoveredValue606 >= recoveredValue608) {
                     int recoveredValue609 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                     if (recoveredValue609 == 0) {
                        int recoveredValue610 = (recoveredValue475 & 63);
                        if (recoveredValue610 == 0) {
                           return;
                        } else {
                           int recoveredValue611 = (recoveredValue596 - 1);
                           int recoveredValue612 = (recoveredValue475 & 63);
                           long recoveredValue613 = (1L << recoveredValue612);
                           long recoveredValue614 = (recoveredValue613 - 1L);
                           ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue611), (long)(recoveredValue614));
                           return;
                        }
                     } else {
                        int recoveredValue615 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                        long recoveredValue616 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue615));
                        long recoveredValue617 = recoveredValue616;
                        int recoveredValue618 = 0;
                        long recoveredValue619 = (long)(recoveredValue617);
                        int recoveredValue620 = (int)(recoveredValue618);
                        int recoveredValue621 = (int)(recoveredValue605);
                        int recoveredValue622 = (int)(0);
                        looprecoveredValue623: while (true) {
                           int recoveredValue624 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                           if (recoveredValue622 >= recoveredValue624) {
                              int recoveredValue625 = (recoveredValue475 & 63);
                              if (recoveredValue625 == 0) {
                                 return;
                              } else {
                                 int recoveredValue626 = (recoveredValue596 - 1);
                                 int recoveredValue627 = (recoveredValue475 & 63);
                                 long recoveredValue628 = (1L << recoveredValue627);
                                 long recoveredValue629 = (recoveredValue628 - 1L);
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue626), (long)(recoveredValue629));
                                 return;
                              }
                           } else {
                              long recoveredValue630 = (recoveredValue619 & 1L);
                              int recoveredValue631 = (recoveredValue630 > 0L ? 1 : recoveredValue630 == 0L ? 0 : -1);
                              if (recoveredValue631 == 0) {
                                 int recoveredValue632 = (recoveredValue621 * recoveredValue478);
                                 ((com.spire.presentation.packages.sprvvf)(recoveredValue599)).spr_u2544__u224C_((int)(recoveredValue632));
                                 int recoveredValue633 = recoveredValue620 + (1);
                                 long recoveredValue634 = (recoveredValue619 >>> 1);
                                 long recoveredValue635 = recoveredValue634;
                                 int recoveredValue636 = recoveredValue621 + (-1);
                                 long recoveredValue637 = (long)(recoveredValue635);
                                 int recoveredValue638 = (int)(recoveredValue633);
                                 int recoveredValue639 = (int)(recoveredValue636);
                                 int recoveredValue640 = (int)(recoveredValue633);
                                 recoveredValue619 = recoveredValue637;
                                 recoveredValue620 = recoveredValue638;
                                 recoveredValue621 = recoveredValue639;
                                 recoveredValue622 = recoveredValue640;
                                 continue looprecoveredValue623;
                              } else {
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u222E__u2247_((int)(0), (com.spire.presentation.packages.sprvvf)(recoveredValue599), (int)(0), (int)(recoveredValue596));
                                 ((com.spire.presentation.packages.sprvvf)(recoveredValue599)).spr_u2544__u224C_((int)(recoveredValue478));
                                 int recoveredValue641 = (recoveredValue620 + 1);
                                 long recoveredValue642 = (recoveredValue619 >>> 1);
                                 this.spr_u2328__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue599), (int)(recoveredValue641), (long)(recoveredValue642), (int)(recoveredValue478), (int)(recoveredValue596));
                                 int recoveredValue643 = recoveredValue620 + (1);
                                 long recoveredValue644 = (recoveredValue619 >>> 1);
                                 long recoveredValue645 = recoveredValue644;
                                 int recoveredValue646 = recoveredValue621 + (-1);
                                 long recoveredValue647 = (long)(recoveredValue645);
                                 int recoveredValue648 = (int)(recoveredValue643);
                                 int recoveredValue649 = (int)(recoveredValue646);
                                 int recoveredValue650 = (int)(recoveredValue643);
                                 recoveredValue619 = recoveredValue647;
                                 recoveredValue620 = recoveredValue648;
                                 recoveredValue621 = recoveredValue649;
                                 recoveredValue622 = recoveredValue650;
                                 continue looprecoveredValue623;
                              }
                           }
                        }
                     }
                  } else {
                     long recoveredValue651 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue604));
                     long recoveredValue652 = recoveredValue651;
                     int recoveredValue653 = 0;
                     long recoveredValue654 = (long)(recoveredValue652);
                     int recoveredValue655 = (int)(recoveredValue653);
                     int recoveredValue656 = (int)(recoveredValue605);
                     int recoveredValue657 = (int)(0);
                     looprecoveredValue658: while (true) {
                        if (recoveredValue657 >= 64) {
                           int recoveredValue659 = recoveredValue604 + (1);
                           int recoveredValue660 = (int)(recoveredValue659);
                           int recoveredValue661 = (int)(recoveredValue656);
                           int recoveredValue662 = (int)(recoveredValue659);
                           recoveredValue604 = recoveredValue660;
                           recoveredValue605 = recoveredValue661;
                           recoveredValue606 = recoveredValue662;
                           continue looprecoveredValue607;
                        } else {
                           long recoveredValue663 = (recoveredValue654 & 1L);
                           int recoveredValue664 = (recoveredValue663 > 0L ? 1 : recoveredValue663 == 0L ? 0 : -1);
                           if (recoveredValue664 == 0) {
                              int recoveredValue665 = (recoveredValue656 * recoveredValue478);
                              ((com.spire.presentation.packages.sprvvf)(recoveredValue599)).spr_u2544__u224C_((int)(recoveredValue665));
                              int recoveredValue666 = recoveredValue655 + (1);
                              long recoveredValue667 = (recoveredValue654 >>> 1);
                              long recoveredValue668 = recoveredValue667;
                              int recoveredValue669 = recoveredValue656 + (-1);
                              long recoveredValue670 = (long)(recoveredValue668);
                              int recoveredValue671 = (int)(recoveredValue666);
                              int recoveredValue672 = (int)(recoveredValue669);
                              int recoveredValue673 = (int)(recoveredValue666);
                              recoveredValue654 = recoveredValue670;
                              recoveredValue655 = recoveredValue671;
                              recoveredValue656 = recoveredValue672;
                              recoveredValue657 = recoveredValue673;
                              continue looprecoveredValue658;
                           } else {
                              ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u222E__u2247_((int)(0), (com.spire.presentation.packages.sprvvf)(recoveredValue599), (int)(0), (int)(recoveredValue596));
                              ((com.spire.presentation.packages.sprvvf)(recoveredValue599)).spr_u2544__u224C_((int)(recoveredValue478));
                              long recoveredValue674 = (recoveredValue654 >>> 1);
                              long recoveredValue675 = recoveredValue674;
                              int recoveredValue676 = (recoveredValue655 + 1);
                              this.spr_u233A__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue599), (int)(recoveredValue676), (int)(64), (long)(recoveredValue675), (int)(recoveredValue478), (int)(recoveredValue596));
                              int recoveredValue677 = (recoveredValue604 + 1);
                              int recoveredValue678 = recoveredValue677;
                              long recoveredValue679 = (long)(recoveredValue675);
                              int recoveredValue680 = (int)(recoveredValue678);
                              int recoveredValue681 = (int)(recoveredValue677);
                              looprecoveredValue682: while (true) {
                                 int recoveredValue683 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                                 if (recoveredValue681 >= recoveredValue683) {
                                    int recoveredValue684 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                                    if (recoveredValue684 == 0) {
                                       int recoveredValue685 = recoveredValue655 + (1);
                                       long recoveredValue686 = (recoveredValue654 >>> 1);
                                       long recoveredValue687 = recoveredValue686;
                                       int recoveredValue688 = recoveredValue656 + (-1);
                                       long recoveredValue689 = (long)(recoveredValue687);
                                       int recoveredValue690 = (int)(recoveredValue685);
                                       int recoveredValue691 = (int)(recoveredValue688);
                                       int recoveredValue692 = (int)(recoveredValue685);
                                       recoveredValue654 = recoveredValue689;
                                       recoveredValue655 = recoveredValue690;
                                       recoveredValue656 = recoveredValue691;
                                       recoveredValue657 = recoveredValue692;
                                       continue looprecoveredValue658;
                                    } else {
                                       int recoveredValue693 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                                       long recoveredValue694 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue693));
                                       this.spr_u2328__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue599), (int)(0), (long)(recoveredValue694), (int)(recoveredValue478), (int)(recoveredValue596));
                                       int recoveredValue695 = recoveredValue655 + (1);
                                       long recoveredValue696 = (recoveredValue654 >>> 1);
                                       long recoveredValue697 = recoveredValue696;
                                       int recoveredValue698 = recoveredValue656 + (-1);
                                       long recoveredValue699 = (long)(recoveredValue697);
                                       int recoveredValue700 = (int)(recoveredValue695);
                                       int recoveredValue701 = (int)(recoveredValue698);
                                       int recoveredValue702 = (int)(recoveredValue695);
                                       recoveredValue654 = recoveredValue699;
                                       recoveredValue655 = recoveredValue700;
                                       recoveredValue656 = recoveredValue701;
                                       recoveredValue657 = recoveredValue702;
                                       continue looprecoveredValue658;
                                    }
                                 } else {
                                    long recoveredValue703 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue680));
                                    long recoveredValue704 = recoveredValue703;
                                    int recoveredValue705 = recoveredValue680 + (1);
                                    this.spr_u233A__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue599), (int)(0), (int)(64), (long)(recoveredValue704), (int)(recoveredValue478), (int)(recoveredValue596));
                                    long recoveredValue706 = (long)(recoveredValue704);
                                    int recoveredValue707 = (int)(recoveredValue705);
                                    int recoveredValue708 = (int)(recoveredValue705);
                                    recoveredValue679 = recoveredValue706;
                                    recoveredValue680 = recoveredValue707;
                                    recoveredValue681 = recoveredValue708;
                                    continue looprecoveredValue682;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue709 = (recoveredValue475 >>> 3);
            int recoveredValue710 = (recoveredValue709 + 1);
            int recoveredValue711 = recoveredValue710;
            int recoveredValue712 = (recoveredValue711 >>> 3);
            int recoveredValue713 = (recoveredValue711 & 7);
            if (recoveredValue713 == 0) {
               int recoveredValue714 = (recoveredValue712 + 0);
               int recoveredValue715 = recoveredValue714;
               com.spire.presentation.packages.sprvvf recoveredValue717 = new com.spire.presentation.packages.sprvvf((com.spire.presentation.packages.sprvvf)(arg2));
               com.spire.presentation.packages.sprvvf recoveredValue718 = recoveredValue717;
               long[] recoveredValue719 = ((com.spire.presentation.packages.sprvvf)(recoveredValue718)).spr_u2339__u224C_();
               long[] recoveredValue720 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2339__u224C_();
               int recoveredValue721 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u250D__uFEFF__u2014_();
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue719), (int)(0), (java.lang.Object)(recoveredValue720), (int)(recoveredValue721), (int)(recoveredValue715));
               ((com.spire.presentation.packages.sprvvf)(recoveredValue718)).spr_u2544__u224C_((int)(recoveredValue711));
               int recoveredValue722 = 0;
               int recoveredValue723 = (int)(recoveredValue722);
               int recoveredValue724 = (int)(recoveredValue1);
               int recoveredValue725 = (int)(0);
               looprecoveredValue726: while (true) {
                  int recoveredValue727 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                  if (recoveredValue725 >= recoveredValue727) {
                     int recoveredValue728 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                     if (recoveredValue728 == 0) {
                        int recoveredValue729 = (recoveredValue475 & 63);
                        if (recoveredValue729 == 0) {
                           return;
                        } else {
                           int recoveredValue730 = (recoveredValue715 - 1);
                           int recoveredValue731 = (recoveredValue475 & 63);
                           long recoveredValue732 = (1L << recoveredValue731);
                           long recoveredValue733 = (recoveredValue732 - 1L);
                           ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue730), (long)(recoveredValue733));
                           return;
                        }
                     } else {
                        int recoveredValue734 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                        long recoveredValue735 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue734));
                        long recoveredValue736 = recoveredValue735;
                        int recoveredValue737 = 0;
                        long recoveredValue738 = (long)(recoveredValue736);
                        int recoveredValue739 = (int)(recoveredValue737);
                        int recoveredValue740 = (int)(recoveredValue724);
                        int recoveredValue741 = (int)(0);
                        looprecoveredValue742: while (true) {
                           int recoveredValue743 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                           if (recoveredValue741 >= recoveredValue743) {
                              int recoveredValue744 = (recoveredValue475 & 63);
                              if (recoveredValue744 == 0) {
                                 return;
                              } else {
                                 int recoveredValue745 = (recoveredValue715 - 1);
                                 int recoveredValue746 = (recoveredValue475 & 63);
                                 long recoveredValue747 = (1L << recoveredValue746);
                                 long recoveredValue748 = (recoveredValue747 - 1L);
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue745), (long)(recoveredValue748));
                                 return;
                              }
                           } else {
                              long recoveredValue749 = (recoveredValue738 & 1L);
                              int recoveredValue750 = (recoveredValue749 > 0L ? 1 : recoveredValue749 == 0L ? 0 : -1);
                              if (recoveredValue750 == 0) {
                                 int recoveredValue751 = (recoveredValue740 * recoveredValue711);
                                 ((com.spire.presentation.packages.sprvvf)(recoveredValue718)).spr_u2544__u224C_((int)(recoveredValue751));
                                 int recoveredValue752 = recoveredValue739 + (1);
                                 long recoveredValue753 = (recoveredValue738 >>> 1);
                                 long recoveredValue754 = recoveredValue753;
                                 int recoveredValue755 = recoveredValue740 + (-1);
                                 long recoveredValue756 = (long)(recoveredValue754);
                                 int recoveredValue757 = (int)(recoveredValue752);
                                 int recoveredValue758 = (int)(recoveredValue755);
                                 int recoveredValue759 = (int)(recoveredValue752);
                                 recoveredValue738 = recoveredValue756;
                                 recoveredValue739 = recoveredValue757;
                                 recoveredValue740 = recoveredValue758;
                                 recoveredValue741 = recoveredValue759;
                                 continue looprecoveredValue742;
                              } else {
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u222E__u2247_((int)(0), (com.spire.presentation.packages.sprvvf)(recoveredValue718), (int)(0), (int)(recoveredValue715));
                                 ((com.spire.presentation.packages.sprvvf)(recoveredValue718)).spr_u2544__u224C_((int)(recoveredValue711));
                                 int recoveredValue760 = (recoveredValue739 + 1);
                                 long recoveredValue761 = (recoveredValue738 >>> 1);
                                 this.spr_u2328__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue718), (int)(recoveredValue760), (long)(recoveredValue761), (int)(recoveredValue711), (int)(recoveredValue715));
                                 int recoveredValue762 = recoveredValue739 + (1);
                                 long recoveredValue763 = (recoveredValue738 >>> 1);
                                 long recoveredValue764 = recoveredValue763;
                                 int recoveredValue765 = recoveredValue740 + (-1);
                                 long recoveredValue766 = (long)(recoveredValue764);
                                 int recoveredValue767 = (int)(recoveredValue762);
                                 int recoveredValue768 = (int)(recoveredValue765);
                                 int recoveredValue769 = (int)(recoveredValue762);
                                 recoveredValue738 = recoveredValue766;
                                 recoveredValue739 = recoveredValue767;
                                 recoveredValue740 = recoveredValue768;
                                 recoveredValue741 = recoveredValue769;
                                 continue looprecoveredValue742;
                              }
                           }
                        }
                     }
                  } else {
                     long recoveredValue770 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue723));
                     long recoveredValue771 = recoveredValue770;
                     int recoveredValue772 = 0;
                     long recoveredValue773 = (long)(recoveredValue771);
                     int recoveredValue774 = (int)(recoveredValue772);
                     int recoveredValue775 = (int)(recoveredValue724);
                     int recoveredValue776 = (int)(0);
                     looprecoveredValue777: while (true) {
                        if (recoveredValue776 >= 64) {
                           int recoveredValue778 = recoveredValue723 + (1);
                           int recoveredValue779 = (int)(recoveredValue778);
                           int recoveredValue780 = (int)(recoveredValue775);
                           int recoveredValue781 = (int)(recoveredValue778);
                           recoveredValue723 = recoveredValue779;
                           recoveredValue724 = recoveredValue780;
                           recoveredValue725 = recoveredValue781;
                           continue looprecoveredValue726;
                        } else {
                           long recoveredValue782 = (recoveredValue773 & 1L);
                           int recoveredValue783 = (recoveredValue782 > 0L ? 1 : recoveredValue782 == 0L ? 0 : -1);
                           if (recoveredValue783 == 0) {
                              int recoveredValue784 = (recoveredValue775 * recoveredValue711);
                              ((com.spire.presentation.packages.sprvvf)(recoveredValue718)).spr_u2544__u224C_((int)(recoveredValue784));
                              int recoveredValue785 = recoveredValue774 + (1);
                              long recoveredValue786 = (recoveredValue773 >>> 1);
                              long recoveredValue787 = recoveredValue786;
                              int recoveredValue788 = recoveredValue775 + (-1);
                              long recoveredValue789 = (long)(recoveredValue787);
                              int recoveredValue790 = (int)(recoveredValue785);
                              int recoveredValue791 = (int)(recoveredValue788);
                              int recoveredValue792 = (int)(recoveredValue785);
                              recoveredValue773 = recoveredValue789;
                              recoveredValue774 = recoveredValue790;
                              recoveredValue775 = recoveredValue791;
                              recoveredValue776 = recoveredValue792;
                              continue looprecoveredValue777;
                           } else {
                              ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u222E__u2247_((int)(0), (com.spire.presentation.packages.sprvvf)(recoveredValue718), (int)(0), (int)(recoveredValue715));
                              ((com.spire.presentation.packages.sprvvf)(recoveredValue718)).spr_u2544__u224C_((int)(recoveredValue711));
                              long recoveredValue793 = (recoveredValue773 >>> 1);
                              long recoveredValue794 = recoveredValue793;
                              int recoveredValue795 = (recoveredValue774 + 1);
                              this.spr_u233A__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue718), (int)(recoveredValue795), (int)(64), (long)(recoveredValue794), (int)(recoveredValue711), (int)(recoveredValue715));
                              int recoveredValue796 = (recoveredValue723 + 1);
                              int recoveredValue797 = recoveredValue796;
                              long recoveredValue798 = (long)(recoveredValue794);
                              int recoveredValue799 = (int)(recoveredValue797);
                              int recoveredValue800 = (int)(recoveredValue796);
                              looprecoveredValue801: while (true) {
                                 int recoveredValue802 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                                 if (recoveredValue800 >= recoveredValue802) {
                                    int recoveredValue803 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                                    if (recoveredValue803 == 0) {
                                       int recoveredValue804 = recoveredValue774 + (1);
                                       long recoveredValue805 = (recoveredValue773 >>> 1);
                                       long recoveredValue806 = recoveredValue805;
                                       int recoveredValue807 = recoveredValue775 + (-1);
                                       long recoveredValue808 = (long)(recoveredValue806);
                                       int recoveredValue809 = (int)(recoveredValue804);
                                       int recoveredValue810 = (int)(recoveredValue807);
                                       int recoveredValue811 = (int)(recoveredValue804);
                                       recoveredValue773 = recoveredValue808;
                                       recoveredValue774 = recoveredValue809;
                                       recoveredValue775 = recoveredValue810;
                                       recoveredValue776 = recoveredValue811;
                                       continue looprecoveredValue777;
                                    } else {
                                       int recoveredValue812 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                                       long recoveredValue813 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue812));
                                       this.spr_u2328__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue718), (int)(0), (long)(recoveredValue813), (int)(recoveredValue711), (int)(recoveredValue715));
                                       int recoveredValue814 = recoveredValue774 + (1);
                                       long recoveredValue815 = (recoveredValue773 >>> 1);
                                       long recoveredValue816 = recoveredValue815;
                                       int recoveredValue817 = recoveredValue775 + (-1);
                                       long recoveredValue818 = (long)(recoveredValue816);
                                       int recoveredValue819 = (int)(recoveredValue814);
                                       int recoveredValue820 = (int)(recoveredValue817);
                                       int recoveredValue821 = (int)(recoveredValue814);
                                       recoveredValue773 = recoveredValue818;
                                       recoveredValue774 = recoveredValue819;
                                       recoveredValue775 = recoveredValue820;
                                       recoveredValue776 = recoveredValue821;
                                       continue looprecoveredValue777;
                                    }
                                 } else {
                                    long recoveredValue822 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue799));
                                    long recoveredValue823 = recoveredValue822;
                                    int recoveredValue824 = recoveredValue799 + (1);
                                    this.spr_u233A__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue718), (int)(0), (int)(64), (long)(recoveredValue823), (int)(recoveredValue711), (int)(recoveredValue715));
                                    long recoveredValue825 = (long)(recoveredValue823);
                                    int recoveredValue826 = (int)(recoveredValue824);
                                    int recoveredValue827 = (int)(recoveredValue824);
                                    recoveredValue798 = recoveredValue825;
                                    recoveredValue799 = recoveredValue826;
                                    recoveredValue800 = recoveredValue827;
                                    continue looprecoveredValue801;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue828 = (recoveredValue712 + 1);
               int recoveredValue829 = recoveredValue828;
               com.spire.presentation.packages.sprvvf recoveredValue831 = new com.spire.presentation.packages.sprvvf((com.spire.presentation.packages.sprvvf)(arg2));
               com.spire.presentation.packages.sprvvf recoveredValue832 = recoveredValue831;
               long[] recoveredValue833 = ((com.spire.presentation.packages.sprvvf)(recoveredValue832)).spr_u2339__u224C_();
               long[] recoveredValue834 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2339__u224C_();
               int recoveredValue835 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u250D__uFEFF__u2014_();
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue833), (int)(0), (java.lang.Object)(recoveredValue834), (int)(recoveredValue835), (int)(recoveredValue829));
               ((com.spire.presentation.packages.sprvvf)(recoveredValue832)).spr_u2544__u224C_((int)(recoveredValue711));
               int recoveredValue836 = 0;
               int recoveredValue837 = (int)(recoveredValue836);
               int recoveredValue838 = (int)(recoveredValue1);
               int recoveredValue839 = (int)(0);
               looprecoveredValue840: while (true) {
                  int recoveredValue841 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                  if (recoveredValue839 >= recoveredValue841) {
                     int recoveredValue842 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                     if (recoveredValue842 == 0) {
                        int recoveredValue843 = (recoveredValue475 & 63);
                        if (recoveredValue843 == 0) {
                           return;
                        } else {
                           int recoveredValue844 = (recoveredValue829 - 1);
                           int recoveredValue845 = (recoveredValue475 & 63);
                           long recoveredValue846 = (1L << recoveredValue845);
                           long recoveredValue847 = (recoveredValue846 - 1L);
                           ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue844), (long)(recoveredValue847));
                           return;
                        }
                     } else {
                        int recoveredValue848 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                        long recoveredValue849 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue848));
                        long recoveredValue850 = recoveredValue849;
                        int recoveredValue851 = 0;
                        long recoveredValue852 = (long)(recoveredValue850);
                        int recoveredValue853 = (int)(recoveredValue851);
                        int recoveredValue854 = (int)(recoveredValue838);
                        int recoveredValue855 = (int)(0);
                        looprecoveredValue856: while (true) {
                           int recoveredValue857 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                           if (recoveredValue855 >= recoveredValue857) {
                              int recoveredValue858 = (recoveredValue475 & 63);
                              if (recoveredValue858 == 0) {
                                 return;
                              } else {
                                 int recoveredValue859 = (recoveredValue829 - 1);
                                 int recoveredValue860 = (recoveredValue475 & 63);
                                 long recoveredValue861 = (1L << recoveredValue860);
                                 long recoveredValue862 = (recoveredValue861 - 1L);
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(recoveredValue859), (long)(recoveredValue862));
                                 return;
                              }
                           } else {
                              long recoveredValue863 = (recoveredValue852 & 1L);
                              int recoveredValue864 = (recoveredValue863 > 0L ? 1 : recoveredValue863 == 0L ? 0 : -1);
                              if (recoveredValue864 == 0) {
                                 int recoveredValue865 = (recoveredValue854 * recoveredValue711);
                                 ((com.spire.presentation.packages.sprvvf)(recoveredValue832)).spr_u2544__u224C_((int)(recoveredValue865));
                                 int recoveredValue866 = recoveredValue853 + (1);
                                 long recoveredValue867 = (recoveredValue852 >>> 1);
                                 long recoveredValue868 = recoveredValue867;
                                 int recoveredValue869 = recoveredValue854 + (-1);
                                 long recoveredValue870 = (long)(recoveredValue868);
                                 int recoveredValue871 = (int)(recoveredValue866);
                                 int recoveredValue872 = (int)(recoveredValue869);
                                 int recoveredValue873 = (int)(recoveredValue866);
                                 recoveredValue852 = recoveredValue870;
                                 recoveredValue853 = recoveredValue871;
                                 recoveredValue854 = recoveredValue872;
                                 recoveredValue855 = recoveredValue873;
                                 continue looprecoveredValue856;
                              } else {
                                 ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u222E__u2247_((int)(0), (com.spire.presentation.packages.sprvvf)(recoveredValue832), (int)(0), (int)(recoveredValue829));
                                 ((com.spire.presentation.packages.sprvvf)(recoveredValue832)).spr_u2544__u224C_((int)(recoveredValue711));
                                 int recoveredValue874 = (recoveredValue853 + 1);
                                 long recoveredValue875 = (recoveredValue852 >>> 1);
                                 this.spr_u2328__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue832), (int)(recoveredValue874), (long)(recoveredValue875), (int)(recoveredValue711), (int)(recoveredValue829));
                                 int recoveredValue876 = recoveredValue853 + (1);
                                 long recoveredValue877 = (recoveredValue852 >>> 1);
                                 long recoveredValue878 = recoveredValue877;
                                 int recoveredValue879 = recoveredValue854 + (-1);
                                 long recoveredValue880 = (long)(recoveredValue878);
                                 int recoveredValue881 = (int)(recoveredValue876);
                                 int recoveredValue882 = (int)(recoveredValue879);
                                 int recoveredValue883 = (int)(recoveredValue876);
                                 recoveredValue852 = recoveredValue880;
                                 recoveredValue853 = recoveredValue881;
                                 recoveredValue854 = recoveredValue882;
                                 recoveredValue855 = recoveredValue883;
                                 continue looprecoveredValue856;
                              }
                           }
                        }
                     }
                  } else {
                     long recoveredValue884 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue837));
                     long recoveredValue885 = recoveredValue884;
                     int recoveredValue886 = 0;
                     long recoveredValue887 = (long)(recoveredValue885);
                     int recoveredValue888 = (int)(recoveredValue886);
                     int recoveredValue889 = (int)(recoveredValue838);
                     int recoveredValue890 = (int)(0);
                     looprecoveredValue891: while (true) {
                        if (recoveredValue890 >= 64) {
                           int recoveredValue892 = recoveredValue837 + (1);
                           int recoveredValue893 = (int)(recoveredValue892);
                           int recoveredValue894 = (int)(recoveredValue889);
                           int recoveredValue895 = (int)(recoveredValue892);
                           recoveredValue837 = recoveredValue893;
                           recoveredValue838 = recoveredValue894;
                           recoveredValue839 = recoveredValue895;
                           continue looprecoveredValue840;
                        } else {
                           long recoveredValue896 = (recoveredValue887 & 1L);
                           int recoveredValue897 = (recoveredValue896 > 0L ? 1 : recoveredValue896 == 0L ? 0 : -1);
                           if (recoveredValue897 == 0) {
                              int recoveredValue898 = (recoveredValue889 * recoveredValue711);
                              ((com.spire.presentation.packages.sprvvf)(recoveredValue832)).spr_u2544__u224C_((int)(recoveredValue898));
                              int recoveredValue899 = recoveredValue888 + (1);
                              long recoveredValue900 = (recoveredValue887 >>> 1);
                              long recoveredValue901 = recoveredValue900;
                              int recoveredValue902 = recoveredValue889 + (-1);
                              long recoveredValue903 = (long)(recoveredValue901);
                              int recoveredValue904 = (int)(recoveredValue899);
                              int recoveredValue905 = (int)(recoveredValue902);
                              int recoveredValue906 = (int)(recoveredValue899);
                              recoveredValue887 = recoveredValue903;
                              recoveredValue888 = recoveredValue904;
                              recoveredValue889 = recoveredValue905;
                              recoveredValue890 = recoveredValue906;
                              continue looprecoveredValue891;
                           } else {
                              ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u222E__u2247_((int)(0), (com.spire.presentation.packages.sprvvf)(recoveredValue832), (int)(0), (int)(recoveredValue829));
                              ((com.spire.presentation.packages.sprvvf)(recoveredValue832)).spr_u2544__u224C_((int)(recoveredValue711));
                              long recoveredValue907 = (recoveredValue887 >>> 1);
                              long recoveredValue908 = recoveredValue907;
                              int recoveredValue909 = (recoveredValue888 + 1);
                              this.spr_u233A__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue832), (int)(recoveredValue909), (int)(64), (long)(recoveredValue908), (int)(recoveredValue711), (int)(recoveredValue829));
                              int recoveredValue910 = (recoveredValue837 + 1);
                              int recoveredValue911 = recoveredValue910;
                              long recoveredValue912 = (long)(recoveredValue908);
                              int recoveredValue913 = (int)(recoveredValue911);
                              int recoveredValue914 = (int)(recoveredValue910);
                              looprecoveredValue915: while (true) {
                                 int recoveredValue916 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                                 if (recoveredValue914 >= recoveredValue916) {
                                    int recoveredValue917 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u232B_;
                                    if (recoveredValue917 == 0) {
                                       int recoveredValue918 = recoveredValue888 + (1);
                                       long recoveredValue919 = (recoveredValue887 >>> 1);
                                       long recoveredValue920 = recoveredValue919;
                                       int recoveredValue921 = recoveredValue889 + (-1);
                                       long recoveredValue922 = (long)(recoveredValue920);
                                       int recoveredValue923 = (int)(recoveredValue918);
                                       int recoveredValue924 = (int)(recoveredValue921);
                                       int recoveredValue925 = (int)(recoveredValue918);
                                       recoveredValue887 = recoveredValue922;
                                       recoveredValue888 = recoveredValue923;
                                       recoveredValue889 = recoveredValue924;
                                       recoveredValue890 = recoveredValue925;
                                       continue looprecoveredValue891;
                                    } else {
                                       int recoveredValue926 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2339_;
                                       long recoveredValue927 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue926));
                                       this.spr_u2328__u2247_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue832), (int)(0), (long)(recoveredValue927), (int)(recoveredValue711), (int)(recoveredValue829));
                                       int recoveredValue928 = recoveredValue888 + (1);
                                       long recoveredValue929 = (recoveredValue887 >>> 1);
                                       long recoveredValue930 = recoveredValue929;
                                       int recoveredValue931 = recoveredValue889 + (-1);
                                       long recoveredValue932 = (long)(recoveredValue930);
                                       int recoveredValue933 = (int)(recoveredValue928);
                                       int recoveredValue934 = (int)(recoveredValue931);
                                       int recoveredValue935 = (int)(recoveredValue928);
                                       recoveredValue887 = recoveredValue932;
                                       recoveredValue888 = recoveredValue933;
                                       recoveredValue889 = recoveredValue934;
                                       recoveredValue890 = recoveredValue935;
                                       continue looprecoveredValue891;
                                    }
                                 } else {
                                    long recoveredValue936 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2534_((int)(recoveredValue913));
                                    long recoveredValue937 = recoveredValue936;
                                    int recoveredValue938 = recoveredValue913 + (1);
                                    this.spr_u233A__u224C_((com.spire.presentation.packages.sprpbg)(arg0), (com.spire.presentation.packages.sprvvf)(recoveredValue832), (int)(0), (int)(64), (long)(recoveredValue937), (int)(recoveredValue711), (int)(recoveredValue829));
                                    long recoveredValue939 = (long)(recoveredValue937);
                                    int recoveredValue940 = (int)(recoveredValue938);
                                    int recoveredValue941 = (int)(recoveredValue938);
                                    recoveredValue912 = recoveredValue939;
                                    recoveredValue913 = recoveredValue940;
                                    recoveredValue914 = recoveredValue941;
                                    continue looprecoveredValue915;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private int spr_u2449__u2247_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprvvf arg1, int arg2, int arg3, int arg4) {
      int recoveredValue0 = 1;
      int recoveredValue1 = (int)(arg2);
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(1);
      looprecoveredValue4: while (true) {
         if (recoveredValue3 >= arg4) {
            return (int)(recoveredValue1);
         } else {
            int recoveredValue5 = (recoveredValue1 & 63);
            if (recoveredValue5 == 0) {
               int recoveredValue6 = (arg3 + 1);
               ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u215A__u224C_((com.spire.presentation.packages.sprvvf)(arg1), (int)(recoveredValue6));
               ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u25CF__u224C_((int)(arg3));
               long recoveredValue7 = (1L << recoveredValue2);
               long recoveredValue8 = (recoveredValue7 - 1L);
               ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(arg3), (long)(recoveredValue8));
               int recoveredValue9 = (arg3 + 1);
               ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u25CF__u224C_((int)(recoveredValue9));
               int recoveredValue10 = (arg3 << 6);
               int recoveredValue11 = recoveredValue2 + (1);
               int recoveredValue12 = (recoveredValue10 + recoveredValue2);
               int recoveredValue13 = (recoveredValue1 + recoveredValue12);
               int recoveredValue14 = recoveredValue13;
               int recoveredValue15 = (int)(recoveredValue14);
               int recoveredValue16 = (int)(recoveredValue11);
               int recoveredValue17 = (int)(recoveredValue11);
               recoveredValue1 = recoveredValue15;
               recoveredValue2 = recoveredValue16;
               recoveredValue3 = recoveredValue17;
               continue looprecoveredValue4;
            } else {
               int recoveredValue18 = (recoveredValue1 & 63);
               ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2328__u224C_((com.spire.presentation.packages.sprvvf)(arg1), (int)(arg3), (int)(recoveredValue18));
               long recoveredValue19 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2534_((int)(arg3));
               int recoveredValue20 = (recoveredValue1 & 63);
               long recoveredValue21 = (recoveredValue19 >>> recoveredValue20);
               ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u00AC__u224C_((int)(arg3), (long)(recoveredValue21));
               int recoveredValue22 = (recoveredValue1 & 63);
               int recoveredValue23 = (recoveredValue22 + recoveredValue2);
               if (recoveredValue23 <= 64) {
                  int recoveredValue24 = (recoveredValue1 & 63);
                  int recoveredValue25 = (recoveredValue24 + recoveredValue2);
                  if (recoveredValue25 < 64) {
                     ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u25CF__u224C_((int)(arg3));
                     long recoveredValue26 = (1L << recoveredValue2);
                     long recoveredValue27 = (recoveredValue26 - 1L);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(arg3), (long)(recoveredValue27));
                     int recoveredValue28 = (arg3 + 1);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u25CF__u224C_((int)(recoveredValue28));
                     int recoveredValue29 = (arg3 << 6);
                     int recoveredValue30 = recoveredValue2 + (1);
                     int recoveredValue31 = (recoveredValue29 + recoveredValue2);
                     int recoveredValue32 = (recoveredValue1 + recoveredValue31);
                     int recoveredValue33 = recoveredValue32;
                     int recoveredValue34 = (int)(recoveredValue33);
                     int recoveredValue35 = (int)(recoveredValue30);
                     int recoveredValue36 = (int)(recoveredValue30);
                     recoveredValue1 = recoveredValue34;
                     recoveredValue2 = recoveredValue35;
                     recoveredValue3 = recoveredValue36;
                     continue looprecoveredValue4;
                  } else {
                     ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u251C__u224C_();
                     ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u25CF__u224C_((int)(arg3));
                     long recoveredValue37 = (1L << recoveredValue2);
                     long recoveredValue38 = (recoveredValue37 - 1L);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(arg3), (long)(recoveredValue38));
                     int recoveredValue39 = (arg3 + 1);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u25CF__u224C_((int)(recoveredValue39));
                     int recoveredValue40 = (arg3 << 6);
                     int recoveredValue41 = recoveredValue2 + (1);
                     int recoveredValue42 = (recoveredValue40 + recoveredValue2);
                     int recoveredValue43 = (recoveredValue1 + recoveredValue42);
                     int recoveredValue44 = recoveredValue43;
                     int recoveredValue45 = (int)(recoveredValue44);
                     int recoveredValue46 = (int)(recoveredValue41);
                     int recoveredValue47 = (int)(recoveredValue41);
                     recoveredValue1 = recoveredValue45;
                     recoveredValue2 = recoveredValue46;
                     recoveredValue3 = recoveredValue47;
                     continue looprecoveredValue4;
                  }
               } else {
                  int recoveredValue48 = (arg3 + 1);
                  long recoveredValue49 = ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u2534_((int)(recoveredValue48));
                  int recoveredValue50 = (recoveredValue1 & 63);
                  int recoveredValue51 = (64 - recoveredValue50);
                  long recoveredValue52 = (recoveredValue49 << recoveredValue51);
                  ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2042__u2247_((int)(arg3), (long)(recoveredValue52));
                  int recoveredValue53 = (recoveredValue1 & 63);
                  int recoveredValue54 = (recoveredValue53 + recoveredValue2);
                  if (recoveredValue54 < 64) {
                     ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u25CF__u224C_((int)(arg3));
                     long recoveredValue55 = (1L << recoveredValue2);
                     long recoveredValue56 = (recoveredValue55 - 1L);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(arg3), (long)(recoveredValue56));
                     int recoveredValue57 = (arg3 + 1);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u25CF__u224C_((int)(recoveredValue57));
                     int recoveredValue58 = (arg3 << 6);
                     int recoveredValue59 = recoveredValue2 + (1);
                     int recoveredValue60 = (recoveredValue58 + recoveredValue2);
                     int recoveredValue61 = (recoveredValue1 + recoveredValue60);
                     int recoveredValue62 = recoveredValue61;
                     int recoveredValue63 = (int)(recoveredValue62);
                     int recoveredValue64 = (int)(recoveredValue59);
                     int recoveredValue65 = (int)(recoveredValue59);
                     recoveredValue1 = recoveredValue63;
                     recoveredValue2 = recoveredValue64;
                     recoveredValue3 = recoveredValue65;
                     continue looprecoveredValue4;
                  } else {
                     ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u251C__u224C_();
                     ((com.spire.presentation.packages.sprvvf)(arg1)).spr_u25CF__u224C_((int)(arg3));
                     long recoveredValue66 = (1L << recoveredValue2);
                     long recoveredValue67 = (recoveredValue66 - 1L);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u203B__u224C_((int)(arg3), (long)(recoveredValue67));
                     int recoveredValue68 = (arg3 + 1);
                     ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u25CF__u224C_((int)(recoveredValue68));
                     int recoveredValue69 = (arg3 << 6);
                     int recoveredValue70 = recoveredValue2 + (1);
                     int recoveredValue71 = (recoveredValue69 + recoveredValue2);
                     int recoveredValue72 = (recoveredValue1 + recoveredValue71);
                     int recoveredValue73 = recoveredValue72;
                     int recoveredValue74 = (int)(recoveredValue73);
                     int recoveredValue75 = (int)(recoveredValue70);
                     int recoveredValue76 = (int)(recoveredValue70);
                     recoveredValue1 = recoveredValue74;
                     recoveredValue2 = recoveredValue75;
                     recoveredValue3 = recoveredValue76;
                     continue looprecoveredValue4;
                  }
               }
            }
         }
      }
   }

   private void spr_u3020__u224C_(com.spire.presentation.packages.sprpbg arg0, byte[] arg1) {
      com.spire.presentation.packages.sprvvf recoveredValue1 = new com.spire.presentation.packages.sprvvf((com.spire.presentation.packages.sprpbg)(arg0));
      com.spire.presentation.packages.sprvvf recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2018_;
      int recoveredValue4 = (1 << recoveredValue3);
      int recoveredValue5 = (recoveredValue4 - 1);
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2505_;
      ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u25A4__u224C_((int)(0), (byte[])(arg1), (int)(0), (int)(recoveredValue7));
      int recoveredValue8 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2018_;
      joinrecoveredValue9: {
if (recoveredValue8 == 0) {
         
         break joinrecoveredValue9;
      } else {
         int recoveredValue11 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2505_;
         int recoveredValue12 = (recoveredValue11 - 1);
         long recoveredValue13 = (long)(recoveredValue6);
         ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2525__u224C_((int)(recoveredValue12), (long)(recoveredValue13));
         
         break joinrecoveredValue9;
      }
      }
      int recoveredValue15 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2449_;
      int recoveredValue16 = recoveredValue15;
      int recoveredValue17 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u06E9_;
      int recoveredValue18 = (recoveredValue17 << 3);
      int recoveredValue19 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2506_;
      int recoveredValue20 = (recoveredValue19 & 7);
      int recoveredValue21 = (recoveredValue18 + recoveredValue20);
      ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2544__u224C_((int)(recoveredValue21));
      int recoveredValue22 = 1;
      int recoveredValue23 = (int)(recoveredValue22);
      int recoveredValue24 = (int)(recoveredValue16);
      int recoveredValue25 = (int)(1);
      looprecoveredValue26: while (true) {
         int recoveredValue27 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2511_;
         if (recoveredValue25 >= recoveredValue27) {
            return;
         } else {
            int recoveredValue28 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u201D_;
            int recoveredValue29 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222F_;
            int recoveredValue30 = (recoveredValue28 + recoveredValue29);
            int recoveredValue31 = (recoveredValue24 & 7);
            int recoveredValue32 = (8 - recoveredValue31);
            int recoveredValue33 = (recoveredValue32 & 7);
            int recoveredValue34 = java.lang.Math.min((int)(recoveredValue30), (int)(recoveredValue33));
            int recoveredValue35 = recoveredValue34;
            int recoveredValue36 = (recoveredValue24 & 7);
            int recoveredValue66;
            joinrecoveredValue37: {
      if (recoveredValue36 == 0) {
               recoveredValue66 = (int)(recoveredValue24);
               break joinrecoveredValue37;
            } else {
               int recoveredValue39 = (recoveredValue24 >>> 3);
               byte recoveredValue40 = arg1[recoveredValue39];
               int recoveredValue41 = (recoveredValue40 & 255);
               int recoveredValue42 = (recoveredValue24 & 7);
               int recoveredValue43 = (recoveredValue41 >>> recoveredValue42);
               int recoveredValue44 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u21A0_;
               int recoveredValue45 = (recoveredValue43 << recoveredValue44);
               ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2503__u2247_((int)(recoveredValue45));
               int recoveredValue46 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u21C6_;
               int recoveredValue47 = (recoveredValue35 - recoveredValue46);
               int recoveredValue48 = recoveredValue47;
               joinrecoveredValue49: {
         if (recoveredValue47 < 0) {
                  
                  break joinrecoveredValue49;
               } else {
                  ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2514__u2247_();
                  
                  break joinrecoveredValue49;
               }
               }
               if (recoveredValue48 <= 0) {
                  int recoveredValue52 = (recoveredValue24 + recoveredValue35);
                  int recoveredValue53 = recoveredValue52;
                  recoveredValue66 = (int)(recoveredValue53);
                  break joinrecoveredValue37;
               } else {
                  int recoveredValue55 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u21C6_;
                  int recoveredValue56 = (recoveredValue24 + recoveredValue55);
                  int recoveredValue57 = recoveredValue56;
                  int recoveredValue58 = (recoveredValue57 >>> 3);
                  byte recoveredValue59 = arg1[recoveredValue58];
                  int recoveredValue60 = (recoveredValue59 & 255);
                  int recoveredValue61 = (recoveredValue57 & 7);
                  int recoveredValue62 = (recoveredValue60 >>> recoveredValue61);
                  ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2503__u2247_((int)(recoveredValue62));
                  int recoveredValue63 = (recoveredValue57 + recoveredValue48);
                  int recoveredValue64 = recoveredValue63;
                  recoveredValue66 = (int)(recoveredValue64);
                  break joinrecoveredValue37;
               }
            }
            }
            int recoveredValue67 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u201D_;
            int recoveredValue68 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u222F_;
            int recoveredValue69 = (recoveredValue67 + recoveredValue68);
            int recoveredValue70 = (recoveredValue69 - recoveredValue35);
            int recoveredValue71 = recoveredValue70;
            int recoveredValue72 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2444_;
            int recoveredValue73 = (recoveredValue72 + recoveredValue35);
            int recoveredValue74 = (recoveredValue73 & 7);
            int recoveredValue75 = recoveredValue74;
            if (recoveredValue74 == 0) {
               int recoveredValue76 = 0;
               int recoveredValue77 = (int)(recoveredValue76);
               int recoveredValue78 = (int)(recoveredValue66);
               int recoveredValue79 = (int)(0);
               looprecoveredValue80: while (true) {
                  int recoveredValue81 = (recoveredValue71 + 7);
                  int recoveredValue82 = (recoveredValue81 >>> 3);
                  if (recoveredValue79 >= recoveredValue82) {
                     int recoveredValue83 = (recoveredValue71 & 7);
                     int recoveredValue84 = (8 - recoveredValue83);
                     int recoveredValue85 = (recoveredValue84 & 7);
                     int recoveredValue86 = (recoveredValue78 - recoveredValue85);
                     int recoveredValue87 = recoveredValue86;
                     int recoveredValue88 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2018_;
                     joinrecoveredValue89: {
               if (recoveredValue88 == 0) {
                        
                        break joinrecoveredValue89;
                     } else {
                        long recoveredValue91 = (long)(recoveredValue6);
                        ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2525__u224C_((int)(-1), (long)(recoveredValue91));
                        
                        break joinrecoveredValue89;
                     }
                     }
                     int recoveredValue93 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2505_;
                     int recoveredValue94 = (recoveredValue93 & 7);
                     int recoveredValue95 = (8 - recoveredValue94);
                     int recoveredValue96 = (recoveredValue95 & 7);
                     int recoveredValue97 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2506_;
                     int recoveredValue98 = recoveredValue23 + (1);
                     int recoveredValue99 = (recoveredValue97 & 7);
                     int recoveredValue100 = (recoveredValue96 + recoveredValue99);
                     ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2544__u224C_((int)(recoveredValue100));
                     int recoveredValue101 = (int)(recoveredValue98);
                     int recoveredValue102 = (int)(recoveredValue87);
                     int recoveredValue103 = (int)(recoveredValue98);
                     recoveredValue23 = recoveredValue101;
                     recoveredValue24 = recoveredValue102;
                     recoveredValue25 = recoveredValue103;
                     continue looprecoveredValue26;
                  } else {
                     int recoveredValue104 = (recoveredValue78 >>> 3);
                     int recoveredValue105 = recoveredValue78 + (8);
                     int recoveredValue106 = recoveredValue77 + (1);
                     byte recoveredValue107 = arg1[recoveredValue104];
                     ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2444__u2247_((int)(recoveredValue107));
                     ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2514__u2247_();
                     int recoveredValue108 = (int)(recoveredValue106);
                     int recoveredValue109 = (int)(recoveredValue105);
                     int recoveredValue110 = (int)(recoveredValue106);
                     recoveredValue77 = recoveredValue108;
                     recoveredValue78 = recoveredValue109;
                     recoveredValue79 = recoveredValue110;
                     continue looprecoveredValue80;
                  }
               }
            } else {
               int recoveredValue111 = 0;
               int recoveredValue112 = (int)(recoveredValue111);
               int recoveredValue113 = (int)(recoveredValue66);
               int recoveredValue114 = (int)(0);
               looprecoveredValue115: while (true) {
                  int recoveredValue116 = (recoveredValue71 - 1);
                  int recoveredValue117 = (recoveredValue116 >>> 3);
                  if (recoveredValue114 >= recoveredValue117) {
                     int recoveredValue118 = (recoveredValue113 >>> 3);
                     byte recoveredValue119 = arg1[recoveredValue118];
                     int recoveredValue120 = (recoveredValue119 & 255);
                     int recoveredValue121 = (recoveredValue120 << recoveredValue75);
                     ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2503__u2247_((int)(recoveredValue121));
                     ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2514__u2247_();
                     int recoveredValue122 = (recoveredValue71 + 7);
                     int recoveredValue123 = (recoveredValue122 & 7);
                     int recoveredValue124 = (recoveredValue123 + 1);
                     int recoveredValue125 = recoveredValue124;
                     int recoveredValue126 = (8 - recoveredValue75);
                     joinrecoveredValue127: {
               if (recoveredValue124 <= recoveredValue126) {
                        
                        break joinrecoveredValue127;
                     } else {
                        int recoveredValue129 = (recoveredValue113 >>> 3);
                        byte recoveredValue130 = arg1[recoveredValue129];
                        int recoveredValue131 = (recoveredValue130 & 255);
                        int recoveredValue132 = (8 - recoveredValue75);
                        int recoveredValue133 = (recoveredValue131 >>> recoveredValue132);
                        ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2444__u2247_((int)(recoveredValue133));
                        ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2514__u2247_();
                        
                        break joinrecoveredValue127;
                     }
                     }
                     int recoveredValue135 = (recoveredValue113 + recoveredValue125);
                     int recoveredValue136 = recoveredValue135;
                     int recoveredValue137 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2018_;
                     joinrecoveredValue138: {
               if (recoveredValue137 == 0) {
                        
                        break joinrecoveredValue138;
                     } else {
                        long recoveredValue140 = (long)(recoveredValue6);
                        ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2525__u224C_((int)(-1), (long)(recoveredValue140));
                        
                        break joinrecoveredValue138;
                     }
                     }
                     int recoveredValue142 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2505_;
                     int recoveredValue143 = (recoveredValue142 & 7);
                     int recoveredValue144 = (8 - recoveredValue143);
                     int recoveredValue145 = (recoveredValue144 & 7);
                     int recoveredValue146 = ((com.spire.presentation.packages.sprrtf)(this)).spr_u2506_;
                     int recoveredValue147 = recoveredValue23 + (1);
                     int recoveredValue148 = (recoveredValue146 & 7);
                     int recoveredValue149 = (recoveredValue145 + recoveredValue148);
                     ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2544__u224C_((int)(recoveredValue149));
                     int recoveredValue150 = (int)(recoveredValue147);
                     int recoveredValue151 = (int)(recoveredValue136);
                     int recoveredValue152 = (int)(recoveredValue147);
                     recoveredValue23 = recoveredValue150;
                     recoveredValue24 = recoveredValue151;
                     recoveredValue25 = recoveredValue152;
                     continue looprecoveredValue26;
                  } else {
                     int recoveredValue153 = (recoveredValue113 >>> 3);
                     byte recoveredValue154 = arg1[recoveredValue153];
                     int recoveredValue155 = (recoveredValue154 & 255);
                     int recoveredValue156 = (recoveredValue155 << recoveredValue75);
                     ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2503__u2247_((int)(recoveredValue156));
                     ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2514__u2247_();
                     int recoveredValue157 = (recoveredValue113 >>> 3);
                     byte recoveredValue158 = arg1[recoveredValue157];
                     int recoveredValue159 = (recoveredValue158 & 255);
                     int recoveredValue160 = recoveredValue113 + (8);
                     int recoveredValue161 = (8 - recoveredValue75);
                     int recoveredValue162 = (recoveredValue159 >>> recoveredValue161);
                     ((com.spire.presentation.packages.sprvvf)(recoveredValue2)).spr_u2503__u2247_((int)(recoveredValue162));
                     int recoveredValue163 = recoveredValue112 + (1);
                     int recoveredValue164 = (int)(recoveredValue163);
                     int recoveredValue165 = (int)(recoveredValue160);
                     int recoveredValue166 = (int)(recoveredValue163);
                     recoveredValue112 = recoveredValue164;
                     recoveredValue113 = recoveredValue165;
                     recoveredValue114 = recoveredValue166;
                     continue looprecoveredValue115;
                  }
               }
            }
         }
      }
   }
}
