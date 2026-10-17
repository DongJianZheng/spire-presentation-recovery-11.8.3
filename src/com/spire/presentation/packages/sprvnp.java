package com.spire.presentation.packages;


import java.util.Arrays;import java.io.IOException;
import java.io.OutputStream;

public final class sprvnp extends sprvrp {
   public final transient int[] spr_u201D_;
   public final transient byte[][] spr_u2031_;

   @Override
   public sprvrp spr_u224C__u2536_/* $VF was: spr≌┶ */(int i, int j) {
      return this.spr_u251F__u2536_/* $VF was: spr┟┶ */().spr_u224C__u2536_/* $VF was: spr≌┶ */(i, j);
   }

   @Override
   public boolean equals(Object object) {
      return object == this
         ? true
         : object instanceof sprvrp
            && ((sprvrp)object).spr_u2339_/* $VF was: spr⌹ */() == this.spr_u2339_/* $VF was: spr⌹ */()
            && this.spr_u21AE__u2536_/* $VF was: spr↮┶ */(0, (sprvrp)object, 0, this.spr_u2339_/* $VF was: spr⌹ */());
   }

   @Override
   public sprvrp spr_u215A__u2536_/* $VF was: spr⅚┶ */() {
      return this.spr_u251F__u2536_/* $VF was: spr┟┶ */().spr_u215A__u2536_/* $VF was: spr⅚┶ */();
   }

   @Override
   public sprvrp spr_u2026__u2536_/* $VF was: spr…┶ */(int i) {
      return this.spr_u251F__u2536_/* $VF was: spr┟┶ */().spr_u2026__u2536_/* $VF was: spr…┶ */(i);
   }

   @Override
   public sprvrp spr_u215C__u252B_/* $VF was: spr⅜┫ */() {
      return this.spr_u251F__u2536_/* $VF was: spr┟┶ */().spr_u215C__u252B_/* $VF was: spr⅜┫ */();
   }

   @Override
   public void spr_u2519__u2536_/* $VF was: spr┙┶ */(sprhrp sprhrp) {
      int i = 0;
      int j = 0;
      int k = this.spr_u2031_.length;

      for (int j1 = j; j1 < k; j1 = ++j) {
         int l = this.spr_u201D_[k + j];
         int i1 = this.spr_u201D_[j];
         sprdwp sprdwp = new sprdwp(this.spr_u2031_[j], l, l + i1 - i);
         if (sprhrp.spr_u201D_ == null) {
            sprhrp.spr_u201D_ = sprdwp.spr_u2018_ = sprdwp.spr_u00B6_ = sprdwp;
            j1 = i1;
         } else {
            sprhrp.spr_u201D_.spr_u00B6_.spr_u257C__u252B_/* $VF was: spr╼┫ */(sprdwp);
            j1 = i1;
         }

         i = j1;
      }

      sprhrp.spr_u2031_ += i;
   }

   @Override
   public String spr_u257F__u2536_/* $VF was: spr╿┶ */() {
      return this.spr_u251F__u2536_/* $VF was: spr┟┶ */().spr_u257F__u2536_/* $VF was: spr╿┶ */();
   }

   @Override
   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u201D_[this.spr_u2031_.length - 1];
   }

   @Override
   public String spr_u3180__u252B_/* $VF was: sprㆀ┫ */() {
      return this.spr_u251F__u2536_/* $VF was: spr┟┶ */().spr_u3180__u252B_/* $VF was: sprㆀ┫ */();
   }

   @Override
   public boolean spr_u2449__u2536_/* $VF was: spr⑉┶ */(int i, byte[] abyte, int j, int k) {
      if (i <= this.spr_u2339_/* $VF was: spr⌹ */() - k && j <= abyte.length - k) {
         int l = this.spr_u257F__u252B_/* $VF was: spr╿┫ */(i);

         for (int j2 = k; j2 > 0; j2 = k) {
            int i1 = l == 0 ? 0 : this.spr_u201D_[l - 1];
            int j1 = this.spr_u201D_[l] - i1;
            int k1 = Math.min(k, i1 + j1 - i);
            int l1 = this.spr_u201D_[this.spr_u2031_.length + l];
            int i2 = i - i1 + l1;
            if (!sprdtp.spr_u2504__u2536_/* $VF was: spr┄┶ */(this.spr_u2031_[l], i2, abyte, j, k1)) {
               return false;
            }

            i += k1;
            j += k1;
            l++;
            k -= k1;
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public sprvrp spr_u21A1__u2536_/* $VF was: spr↡┶ */() {
      return this.spr_u251F__u2536_/* $VF was: spr┟┶ */().spr_u21A1__u2536_/* $VF was: spr↡┶ */();
   }

   @Override
   public String spr_u3020__u252B_/* $VF was: spr〠┫ */() {
      return this.spr_u251F__u2536_/* $VF was: spr┟┶ */().spr_u3020__u252B_/* $VF was: spr〠┫ */();
   }

   @Override
   public byte spr_u2583__u224C_/* $VF was: spr▃≌ */(int i) {
      sprdtp.spr_u232D__u252B_/* $VF was: spr⌭┫ */(this.spr_u201D_[this.spr_u2031_.length - 1], i, 1L);
      int j;
      int k = (j = this.spr_u257F__u252B_/* $VF was: spr╿┫ */(i)) == 0 ? 0 : this.spr_u201D_[j - 1];
      int l = this.spr_u201D_[j + this.spr_u2031_.length];
      return this.spr_u2031_[j][i - k + l];
   }

   public sprvnp(sprhrp sprhrp, int i) {
      super(null);
      sprdtp.spr_u232D__u252B_/* $VF was: spr⌭┫ */(sprhrp.spr_u2031_, 0L, i);
      int j = 0;
      int k = 0;
      sprdwp sprdwp = sprhrp.spr_u201D_;

      for (int i1 = j; i1 < i; i1 = j) {
         if (sprdwp.spr_u201C_ == sprdwp.spr_u2020_) {
            throw new AssertionError(sprcwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fr\u00105\u00115\b|Aa\\/R,\u0013/"));
         }

         k++;
         j += sprdwp.spr_u201C_ - sprdwp.spr_u2020_;
         sprdwp = sprdwp.spr_u2018_;
      }

      byte[][] abyte = new byte[k][];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      int[] aint = new int[k * 2];
      boolean flag1 = true;
      this.spr_u201D_ = aint;
      j = 0;
      k = 0;
      sprdwp = sprhrp.spr_u201D_;

      for (int l = j; l < i; l = j) {
         this.spr_u2031_[k] = sprdwp.spr_u2026_;
         j += sprdwp.spr_u201C_ - sprdwp.spr_u2020_;
         this.spr_u201D_[k] = j;
         this.spr_u201D_[k + this.spr_u2031_.length] = sprdwp.spr_u2020_;
         k++;
         sprdwp.spr_u201D_ = true;
         sprdwp = sprdwp.spr_u2018_;
      }
   }

   @Override
   public sprvrp spr_u2020__u2535_/* $VF was: spr†┵ */() {
      return this.spr_u251F__u2536_/* $VF was: spr┟┶ */().spr_u2020__u2535_/* $VF was: spr†┵ */();
   }

   @Override
   public boolean spr_u21AE__u2536_/* $VF was: spr↮┶ */(int i, sprvrp sprvrp, int j, int k) {
      if (i > this.spr_u2339_/* $VF was: spr⌹ */() - k) {
         return false;
      }

      int l = this.spr_u257F__u252B_/* $VF was: spr╿┫ */(i);

      for (int j2 = k; j2 > 0; j2 = k) {
         int i1 = l == 0 ? 0 : this.spr_u201D_[l - 1];
         int j1 = this.spr_u201D_[l] - i1;
         int k1 = Math.min(k, i1 + j1 - i);
         int l1 = this.spr_u201D_[this.spr_u2031_.length + l];
         int i2 = i - i1 + l1;
         if (!sprvrp.spr_u2449__u2536_/* $VF was: spr⑉┶ */(j, this.spr_u2031_[l], i2, k1)) {
            return false;
         }

         i += k1;
         j += k1;
         l++;
         k -= k1;
      }

      return true;
   }

   @Override
   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      byte[] abyte1 = new byte[this.spr_u201D_[this.spr_u2031_.length - 1]];
      boolean flag = true;
      byte[] abyte = abyte1;
      int i = 0;
      int j = 0;
      int k = this.spr_u2031_.length;

      for (int j1 = j; j1 < k; j1 = j) {
         int l = this.spr_u201D_[k + j];
         int i1 = this.spr_u201D_[j];
         abyte1 = this.spr_u2031_[j];
         int k1 = i1 - i;
         j++;
         System.arraycopy(abyte1, l, abyte, i, k1);
         i = i1;
      }

      return abyte;
   }

   @Override
   public String toString() {
      return this.spr_u251F__u2536_/* $VF was: spr┟┶ */().toString();
   }

   @Override
   public int hashCode() {
      int i = super.spr_u2031_;
      if (super.spr_u2031_ != 0) {
         return i;
      }

      i = 1;
      int j = 0;
      int k = 0;
      int l = this.spr_u2031_.length;

      for (int k2 = k; k2 < l; k2 = k) {
         byte[] abyte = this.spr_u2031_[k];
         int i1 = this.spr_u201D_[l + k];
         int j1;
         int k1 = (j1 = this.spr_u201D_[k]) - j;
         int l1 = i1;
         int i2 = i1 + k1;

         for (int j2 = l1; j2 < i2; j2 = l1) {
            i = 31 * i + abyte[l1++];
         }

         k++;
         j = j1;
      }

      return super.spr_u2031_ = i;
   }

   @Override
   public String spr_u215C__u2536_/* $VF was: spr⅜┶ */() {
      return this.spr_u251F__u2536_/* $VF was: spr┟┶ */().spr_u215C__u2536_/* $VF was: spr⅜┶ */();
   }

   @Override
   public void spr_u21AE__uFEFF__u2014_/* $VF was: spr↮﻿— */(OutputStream outputstream) throws IOException {
      if (outputstream == null) {
         throw new IllegalArgumentException(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("MQV\u0004\u001f\u0019\u0002JWHN"));
      }

      int i = 0;
      int j = 0;
      int k = this.spr_u2031_.length;

      for (int j1 = j; j1 < k; j1 = j) {
         int l = this.spr_u201D_[k + j];
         int i1 = this.spr_u201D_[j];
         byte[] abyte = this.spr_u2031_[j];
         int k1 = i1 - i;
         j++;
         outputstream.write(abyte, l, k1);
         i = i1;
      }
   }

   private sprvrp spr_u251F__u2536_() {
      return new sprvrp(this.spr_u21C7_());
   }

   private int spr_u257F__u252B_(int arg0) {
      int var2;
      return (var2 = Arrays.binarySearch(this.spr_u201D_, 0, this.spr_u2031_.length, arg0 + 1)) >= 0 ? var2 : ~var2;
   }
}
