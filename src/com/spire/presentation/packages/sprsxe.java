package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.SecureRandom;

public class sprsxe implements spral {
   private int[] spr_u2026_;
   private static final int spr_u203C_ = 11;
   private int spr_u201D_;
   private int[] spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else if (object == null) {
         return false;
      } else if (this.getClass() != object.getClass()) {
         return false;
      } else {
         sprsxe sprsxe = (sprsxe)object;
         if (this.spr_u201D_ != sprsxe.spr_u201D_) {
            return false;
         } else {
            return !sproze.spr_u2447__u201D_/* $VF was: spr⑇” */(this.spr_u2026_, sprsxe.spr_u2026_) ? false : sproze.spr_u2447__u201D_/* $VF was: spr⑇” */(this.spr_u2031_, sprsxe.spr_u2031_);
         }
      }
   }

   public sprsxe(int i, int[] aint, int[] aint1) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = aint;
      this.spr_u2026_ = aint1;
   }

   public static sprsxe spr_u2581__u2021_/* $VF was: spr▁‡ */(InputStream inputstream, int i, int j, int k) throws IOException {
      short short1 = 2048;
      int l = 32 - Integer.numberOfLeadingZeros(short1 - 1);
      int i1 = (j * l + 7) / 8;
      int[] aint = sprzbf.spr_u00A7__u2020_/* $VF was: spr§† */(sprmdf.spr_u201D__u2020_/* $VF was: spr”† */(inputstream, i1), j, short1);
      int[] aint1 = sprzbf.spr_u00A7__u2020_/* $VF was: spr§† */(sprmdf.spr_u201D__u2020_/* $VF was: spr”† */(inputstream, (k * l + 7) / 8), k, short1);
      return new sprsxe(i, aint, aint1);
   }

   public byte[] spr_u25A9__u2021_/* $VF was: spr▩‡ */() {
      short short1 = 2048;
      byte[] abyte = sprzbf.spr_u2102__u2021_/* $VF was: sprℂ‡ */(this.spr_u2031_, short1);
      byte[] abyte1 = sprzbf.spr_u2102__u2021_/* $VF was: sprℂ‡ */(this.spr_u2026_, short1);
      byte[] abyte2 = sproze.spr_u2023__u201D_/* $VF was: spr‣” */(abyte, abyte.length + abyte1.length);
      System.arraycopy(abyte1, 0, abyte2, abyte.length, abyte1.length);
      return abyte2;
   }

   @Override
   public sprsgf spr_u2541_/* $VF was: spr╁ */(sprsgf sprsgf) {
      BigInteger[] abiginteger = sprsgf.spr_u201D_;
      if (sprsgf.spr_u201D_.length != this.spr_u201D_) {
         throw new IllegalArgumentException(
            spruuc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "'\u0004\u0004\u0013\f\u0003I\u001e\u000fQ\n\u001e\f\u0017\u000f\u0018\n\u0018\f\u001f\u001d\u0002I\u001c\u001c\u0002\u001dQ\u000b\u0014I\u0005\u0001\u0014I\u0002\b\u001c\f"
            )
         );
      }

      BigInteger[] abiginteger2 = new BigInteger[this.spr_u201D_];
      boolean flag = true;
      BigInteger[] abiginteger1 = abiginteger2;

      int i;
      for (int l1 = i = 0; l1 < this.spr_u201D_; l1 = i) {
         abiginteger1[i++] = BigInteger.ZERO;
      }

      for (int i2 = i = 0; i2 != this.spr_u2031_.length; i2 = ++i) {
         int j = this.spr_u2031_[i];
         int k = this.spr_u201D_ - 1 - j;

         int l;
         for (int j2 = l = this.spr_u201D_ - 1; j2 >= 0; j2 = --l) {
            BigInteger biginteger = abiginteger1[l].add(abiginteger[k]);
            k--;
            abiginteger1[l] = biginteger;
            if (k < 0) {
               k = this.spr_u201D_ - 1;
            }
         }
      }

      for (int k2 = i = 0; k2 != this.spr_u2026_.length; k2 = ++i) {
         int i1 = this.spr_u2026_[i];
         int j1 = this.spr_u201D_ - 1 - i1;

         int k1;
         for (int l2 = k1 = this.spr_u201D_ - 1; l2 >= 0; l2 = --k1) {
            BigInteger biginteger1 = abiginteger1[k1].subtract(abiginteger[j1]);
            j1--;
            abiginteger1[k1] = biginteger1;
            if (j1 < 0) {
               j1 = this.spr_u201D_ - 1;
            }
         }
      }

      return new sprsgf(abiginteger1);
   }

   @Override
   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprhgf spr_u215C_/* $VF was: spr⅜ */(sprhgf sprhgf) {
      int[] aint = sprhgf.spr_u201D_;
      if (sprhgf.spr_u201D_.length != this.spr_u201D_) {
         throw new IllegalArgumentException(
            sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "_\u0007|\u0010t\u00001\u001dwRr\u001dt\u0014w\u001br\u001bt\u001ce\u00011\u001fd\u0001eRs\u00171\u0006y\u00171\u0001p\u001ft"
            )
         );
      }

      int[] aint2 = new int[this.spr_u201D_];
      int l2 = 1;
      int[] aint1 = aint2;

      int i;
      for (int l1 = i = 0; l1 != this.spr_u2031_.length; l1 = ++i) {
         int j = this.spr_u2031_[i];
         int k = this.spr_u201D_ - 1 - j;

         int l;
         for (int i2 = l = this.spr_u201D_ - 1; i2 >= 0; i2 = --l) {
            l2 = aint1[l] + aint[k];
            k--;
            aint1[l] = l2;
            if (k < 0) {
               k = this.spr_u201D_ - 1;
            }
         }
      }

      for (int j2 = i = 0; j2 != this.spr_u2026_.length; j2 = ++i) {
         int i1 = this.spr_u2026_[i];
         int j1 = this.spr_u201D_ - 1 - i1;

         int k1;
         for (int k2 = k1 = this.spr_u201D_ - 1; k2 >= 0; k2 = --k1) {
            l2 = aint1[k1] - aint[j1];
            j1--;
            aint1[k1] = l2;
            if (j1 < 0) {
               j1 = this.spr_u201D_ - 1;
            }
         }
      }

      return new sprhgf(aint1);
   }

   public sprsxe(sprhgf sprhgf) {
      this(sprhgf.spr_u201D_);
   }

   @Override
   public sprhgf spr_u222E__uFEFF__u2014_/* $VF was: spr∮﻿— */(sprhgf sprhgf, int i) {
      sprhgf sprhgfx = this.spr_u215C_/* $VF was: spr⅜ */(sprhgf);
      sprhgfx.spr_u2507__u2020_/* $VF was: spr┇† */(i);
      return sprhgfx;
   }

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + this.spr_u201D_;
      i = 31 * i + sproze.spr_u215E__u201D_/* $VF was: spr⅞” */(this.spr_u2026_);
      return 31 * i + sproze.spr_u215E__u201D_/* $VF was: spr⅞” */(this.spr_u2031_);
   }

   public sprsxe(int[] aint) {
      this.spr_u201D_ = aint.length;
      int[] aint2 = new int[this.spr_u201D_];
      boolean flag1 = true;
      this.spr_u2031_ = aint2;
      int[] aint1 = new int[this.spr_u201D_];
      boolean flag = true;
      this.spr_u2026_ = aint1;
      int i = 0;
      int j = 0;

      int k;
      for (int i1 = k = 0; i1 < this.spr_u201D_; i1 = ++k) {
         int l;
         switch (l = aint[k]) {
            case -1:

               this.spr_u2026_[j++] = k;
            case 0:
               break;
            case 1:
               this.spr_u2031_[i++] = k;
               break;
            default:
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, spruuc.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u001d\u0005\u0014\u000e\u0010\u0005Q\u001f\u0010\u0005\u0004\fKI"))
                     .append(l)
                     .append(sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("=R|\u0007b\u00061\u0010tR~\u001ctR~\u00141\t<C=R!^1Cl"))
                     .toString()
               );
         }
      }

      this.spr_u2031_ = sproze.spr_u250E__u2021_/* $VF was: spr┎‡ */(this.spr_u2031_, i);
      this.spr_u2026_ = sproze.spr_u250E__u2021_/* $VF was: spr┎‡ */(this.spr_u2026_, j);
   }

   public static sprsxe spr_u2440__u2020_/* $VF was: spr⑀† */(int i, int j, int k, SecureRandom securerandom) {
      int[] aint = sprmdf.spr_u2530__u2021_/* $VF was: spr┰‡ */(i, j, k, securerandom);
      return new sprsxe(aint);
   }

   @Override
   public void spr_u222D_/* $VF was: spr∭ */() {
      int i;
      for (int k = i = 0; k < this.spr_u2031_.length; k = i) {
         this.spr_u2031_[i++] = 0;
      }

      for (int j = i = 0; j < this.spr_u2026_.length; j = i) {
         this.spr_u2026_[i++] = 0;
      }
   }

   @Override
   public int[] spr_u224B_/* $VF was: spr≋ */() {
      return this.spr_u2026_;
   }

   @Override
   public int[] spr_u232D_/* $VF was: spr⌭ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprhgf spr_u2247_/* $VF was: spr≇ */() {
      int[] aint1 = new int[this.spr_u201D_];
      boolean flag = true;
      int[] aint = aint1;

      int i;
      for (int l = i = 0; l != this.spr_u2031_.length; l = i) {
         int j;
         int k1 = j = this.spr_u2031_[i];
         i++;
         aint[k1] = 1;
      }

      for (int i1 = i = 0; i1 != this.spr_u2026_.length; i1 = i) {
         int k;
         int j1 = k = this.spr_u2026_[i];
         i++;
         aint[j1] = -1;
      }

      return new sprhgf(aint);
   }
}
