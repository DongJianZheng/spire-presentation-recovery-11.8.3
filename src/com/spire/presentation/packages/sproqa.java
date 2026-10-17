package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.SecureRandom;

public class sproqa implements sprd {
   private int spr_u2026_;
   private int[] spr_u203C_;
   private static final int spr_u201D_ = 11;
   private int[] spr_u2031_;

   @Override
   public sprama spr_u21A0_/* $VF was: spr↠ */(sprama sprama) {
      int[] aint = sprama.spr_u2026_;
      if (sprama.spr_u2026_.length != this.spr_u2026_) {
         throw new IllegalArgumentException(
            sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "8a\u001bv\u0013fV{\u00104\u0015{\u0013r\u0010}\u0015}\u0013z\u0002gVy\u0003g\u00024\u0014qV`\u001eqVg\u0017y\u0013"
            )
         );
      }

      int[] aint2 = new int[this.spr_u2026_];
      int l2 = 1;
      int[] aint1 = aint2;

      int i;
      for (int l1 = i = 0; l1 != this.spr_u2031_.length; l1 = ++i) {
         int j = this.spr_u2031_[i];
         int k = this.spr_u2026_ - 1 - j;

         int l;
         for (int i2 = l = this.spr_u2026_ - 1; i2 >= 0; i2 = --l) {
            l2 = aint1[l] + aint[k];
            k--;
            aint1[l] = l2;
            if (k < 0) {
               k = this.spr_u2026_ - 1;
            }
         }
      }

      for (int j2 = i = 0; j2 != this.spr_u203C_.length; j2 = ++i) {
         int i1 = this.spr_u203C_[i];
         int j1 = this.spr_u2026_ - 1 - i1;

         int k1;
         for (int k2 = k1 = this.spr_u2026_ - 1; k2 >= 0; k2 = --k1) {
            l2 = aint1[k1] - aint[j1];
            j1--;
            aint1[k1] = l2;
            if (j1 < 0) {
               j1 = this.spr_u2026_ - 1;
            }
         }
      }

      return new sprama(aint1);
   }

   @Override
   public void spr_u222D_/* $VF was: spr∭ */() {
      int i;
      for (int k = i = 0; k < this.spr_u2031_.length; k = i) {
         this.spr_u2031_[i++] = 0;
      }

      for (int j = i = 0; j < this.spr_u203C_.length; j = i) {
         this.spr_u203C_[i++] = 0;
      }
   }

   public sproqa(int[] aint) {
      this.spr_u2026_ = aint.length;
      int[] aint2 = new int[this.spr_u2026_];
      boolean flag1 = true;
      this.spr_u2031_ = aint2;
      int[] aint1 = new int[this.spr_u2026_];
      boolean flag = true;
      this.spr_u203C_ = aint1;
      int i = 0;
      int j = 0;

      int k;
      for (int i1 = k = 0; i1 < this.spr_u2026_; i1 = ++k) {
         int l;
         switch (l = aint[k]) {
            case -1:

               this.spr_u203C_[j++] = k;
            case 0:
               break;
            case 1:
               this.spr_u2031_[i++] = k;
               break;
            default:
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprpgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\tm\u0000f\u0004mEw\u0004m\u0010d_!"))
                     .append(l)
                     .append(sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z4\u001ba\u0005`Vv\u00134\u0019z\u00134\u0019rVo[%Z4F8V%\u000b"))
                     .toString()
               );
         }
      }

      this.spr_u2031_ = sprzra.spr_u250E__u2021_/* $VF was: spr┎‡ */(this.spr_u2031_, i);
      this.spr_u203C_ = sprzra.spr_u250E__u2021_/* $VF was: spr┎‡ */(this.spr_u203C_, j);
   }

   @Override
   public int[] spr_u224B_/* $VF was: spr≋ */() {
      return this.spr_u203C_;
   }

   public sproqa(int i, int[] aint, int[] aint1) {
      this.spr_u2026_ = i;
      this.spr_u2031_ = aint;
      this.spr_u203C_ = aint1;
   }

   @Override
   public sprwna spr_u222F_/* $VF was: spr∯ */(sprwna sprwna) {
      BigInteger[] abiginteger = sprwna.spr_u201D_;
      if (sprwna.spr_u201D_.length != this.spr_u2026_) {
         throw new IllegalArgumentException(
            sprpgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u0010l\u0007d\u0017!\ngEb\nd\u0003g\fb\fd\u000bu\u0016!\bt\u0016uEc\u0000!\u0011i\u0000!\u0016`\bd")
         );
      }

      BigInteger[] abiginteger2 = new BigInteger[this.spr_u2026_];
      boolean flag = true;
      BigInteger[] abiginteger1 = abiginteger2;

      int i;
      for (int l1 = i = 0; l1 < this.spr_u2026_; l1 = i) {
         abiginteger1[i++] = BigInteger.ZERO;
      }

      for (int i2 = i = 0; i2 != this.spr_u2031_.length; i2 = ++i) {
         int j = this.spr_u2031_[i];
         int k = this.spr_u2026_ - 1 - j;

         int l;
         for (int j2 = l = this.spr_u2026_ - 1; j2 >= 0; j2 = --l) {
            BigInteger biginteger = abiginteger1[l].add(abiginteger[k]);
            k--;
            abiginteger1[l] = biginteger;
            if (k < 0) {
               k = this.spr_u2026_ - 1;
            }
         }
      }

      for (int k2 = i = 0; k2 != this.spr_u203C_.length; k2 = ++i) {
         int i1 = this.spr_u203C_[i];
         int j1 = this.spr_u2026_ - 1 - i1;

         int k1;
         for (int l2 = k1 = this.spr_u2026_ - 1; l2 >= 0; l2 = --k1) {
            BigInteger biginteger1 = abiginteger1[k1].subtract(abiginteger[j1]);
            j1--;
            abiginteger1[k1] = biginteger1;
            if (j1 < 0) {
               j1 = this.spr_u2026_ - 1;
            }
         }
      }

      return new sprwna(abiginteger1);
   }

   public byte[] spr_u25A9__u2021_/* $VF was: spr▩‡ */() {
      short short1 = 2048;
      byte[] abyte = sprona.spr_u2102__u2021_/* $VF was: sprℂ‡ */(this.spr_u2031_, short1);
      byte[] abyte1 = sprona.spr_u2102__u2021_/* $VF was: sprℂ‡ */(this.spr_u203C_, short1);
      byte[] abyte2 = sprzra.spr_u2023__u201D_/* $VF was: spr‣” */(abyte, abyte.length + abyte1.length);
      System.arraycopy(abyte1, 0, abyte2, abyte.length, abyte1.length);
      return abyte2;
   }

   @Override
   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2026_;
   }

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + this.spr_u2026_;
      i = 31 * i + sprzra.spr_u215E__u201D_/* $VF was: spr⅞” */(this.spr_u203C_);
      return 31 * i + sprzra.spr_u215E__u201D_/* $VF was: spr⅞” */(this.spr_u2031_);
   }

   public static sproqa spr_u2581__u2021_/* $VF was: spr▁‡ */(InputStream inputstream, int i, int j, int k) throws IOException {
      short short1 = 2048;
      int l = 32 - Integer.numberOfLeadingZeros(short1 - 1);
      int i1 = (j * l + 7) / 8;
      int[] aint = sprona.spr_u00A7__u2020_/* $VF was: spr§† */(sprhpa.spr_u201D__u2020_/* $VF was: spr”† */(inputstream, i1), j, short1);
      int[] aint1 = sprona.spr_u00A7__u2020_/* $VF was: spr§† */(sprhpa.spr_u201D__u2020_/* $VF was: spr”† */(inputstream, (k * l + 7) / 8), k, short1);
      return new sproqa(i, aint, aint1);
   }

   @Override
   public sprama spr_u2247_/* $VF was: spr≇ */() {
      int[] aint1 = new int[this.spr_u2026_];
      boolean flag = true;
      int[] aint = aint1;

      int i;
      for (int l = i = 0; l != this.spr_u2031_.length; l = i) {
         int j;
         int k1 = j = this.spr_u2031_[i];
         i++;
         aint[k1] = 1;
      }

      for (int i1 = i = 0; i1 != this.spr_u203C_.length; i1 = i) {
         int k;
         int j1 = k = this.spr_u203C_[i];
         i++;
         aint[j1] = -1;
      }

      return new sprama(aint);
   }

   public sproqa(sprama sprama) {
      this(sprama.spr_u2026_);
   }

   public static sproqa spr_u2440__u2020_/* $VF was: spr⑀† */(int i, int j, int k, SecureRandom securerandom) {
      int[] aint = sprhpa.spr_u2530__u2021_/* $VF was: spr┰‡ */(i, j, k, securerandom);
      return new sproqa(aint);
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else if (object == null) {
         return false;
      } else if (this.getClass() != object.getClass()) {
         return false;
      } else {
         sproqa sproqa = (sproqa)object;
         if (this.spr_u2026_ != sproqa.spr_u2026_) {
            return false;
         } else {
            return !sprzra.spr_u2447__u201D_/* $VF was: spr⑇” */(this.spr_u203C_, sproqa.spr_u203C_) ? false : sprzra.spr_u2447__u201D_/* $VF was: spr⑇” */(this.spr_u2031_, sproqa.spr_u2031_);
         }
      }
   }

   @Override
   public sprama spr_u222C_/* $VF was: spr∬ */(sprama sprama, int i) {
      sprama spramax = this.spr_u21A0_/* $VF was: spr↠ */(sprama);
      spramax.spr_u2507__u2020_/* $VF was: spr┇† */(i);
      return spramax;
   }

   @Override
   public int[] spr_u232D_/* $VF was: spr⌭ */() {
      return this.spr_u2031_;
   }
}
