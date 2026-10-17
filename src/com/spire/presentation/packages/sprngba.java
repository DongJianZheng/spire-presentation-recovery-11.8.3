package com.spire.presentation.packages;

public class sprngba extends sprdaba {
   private int spr_u2018_;
   private sprqaba spr_u2020_;
   private int spr_u2026_ = 0;
   private int[] spr_u2031__int_array_;
   private static int spr_u2031_ = 109;

   @Override
   public int spr_u2042__u2122_/* $VF was: spr⁂™ */(int i) {
      return (int)Math.ceil((this.spr_u2031__int_array_.length - spr_u2031_) * 4.0 / i);
   }

   public byte[] spr_u3181__u322C__u20DD_/* $VF was: sprㆁ㈬⃝ */() {
      byte[] abyte1 = new byte[spr_u2031_ * 4];
      byte b0 = 1;
      byte[] a = abyte1;
      int j = 0;
      spraqaa.spr_u222F__u25A4_/* $VF was: spr∯▤ */(a, (byte)((byte)sprljba.spr_u2026_.spr_u2540_/* $VF was: spr╀ */() & 0xFF));

      for (int ax = 0; j < this.spr_u2542__u322C__u20DD_/* $VF was: spr╂㈬⃝ */() && ax < spr_u2031_; j = ax) {
         a[4 * ax] = (byte)(this.spr_u2031__int_array_[ax] & 0xFF);
         a[4 * ax + 1] = (byte)(this.spr_u2031__int_array_[ax] >> 8 & 0xFF);
         a[4 * ax + 2] = (byte)(this.spr_u2031__int_array_[ax] >> 16 & 0xFF);
         int k = 4 * ax + 3;
         b0 = (byte)(this.spr_u2031__int_array_[ax] >> 24 & 0xFF);
         ax++;
         a[k] = b0;
      }

      return a;
   }

   public void spr_u00B6__u322F__u20E0_/* $VF was: spr¶㈯⃠ */(int i) {
      sprngba sprngba;
      label33: {
         if (this.spr_u2026_ > this.spr_u2031__int_array_.length - 1 && this.spr_u2031__int_array_.length == spr_u2031_ || this.spr_u2026_ > this.spr_u2031__int_array_.length - 2 && this.spr_u2031__int_array_.length != spr_u2031_) {
            if (this.spr_u2031__int_array_.length == spr_u2031_) {
               sprngba = this;
               this.spr_uFE3B__u322C__u20DD_/* $VF was: spr︻㈬⃝ */();
               this.spr_u2018_ = this.spr_u2020_.spr_u2327__u322F__u20E0_/* $VF was: spr⌧㈯⃠ */();
               break label33;
            }

            this.spr_uFE3B__u322C__u20DD_/* $VF was: spr︻㈬⃝ */();
            this.spr_u2031__int_array_[this.spr_u2026_] = this.spr_u2020_.spr_u2327__u322F__u20E0_/* $VF was: spr⌧㈯⃠ */();
            this.spr_u2026_++;
         }

         sprngba = this;
      }

      this.spr_u2031__int_array_[this.spr_u2026_] = i;
      this.spr_u2026_++;
   }

   public void spr_u2535__u322C__u20DD_/* $VF was: spr┵㈬⃝ */(sprpea sprpea, int i) {
      int a;
      int l = a = i;

      while (l > -1 && this.spr_u203C_ < this.spr_u2031__int_array_.length) {
         sprxiba ax;
         int axx = Math.min((ax = sprpea.spr_u250B__u2122_/* $VF was: spr┋™ */(a)).spr_u2534__u00AE_/* $VF was: spr┴® */().length, (this.spr_u2031__int_array_.length - this.spr_u203C_) * 4);
         this.spr_u233A__u322C__u20DD_/* $VF was: spr⌺㈬⃝ */(ax, axx);
         l = a = this.spr_u253F__u322C__u20DD_/* $VF was: spr┿㈬⃝ */(ax);
      }

      this.spr_u203C_ = spr_u2031_;
      this.spr_u2540__u322C__u20DD_/* $VF was: spr╀㈬⃝ */();
      this.spr_u222B__u322C__u20DD_/* $VF was: spr∫㈬⃝ */();
   }

   public void spr_u25CD__u322C__u20DD_/* $VF was: spr◍㈬⃝ */(spreen spreen) throws Exception {
      int a;
      for (int j = a = 0; j < spr_u2031_; j = a) {
         sprujo sprujo = new sprujo(spreen);
         int[] aint = this.spr_u2031__int_array_;
         int k = a;
         int l = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
         a++;
         aint[k] = l;
      }

      if (a == spr_u2031_) {
         this.spr_u201D_ = spr_u2031_;
      } else {
         this.spr_u222B__u322C__u20DD_/* $VF was: spr∫㈬⃝ */();
      }
   }

   public int spr_uFE34__u322C__u20DD_/* $VF was: spr︴㈬⃝ */() {
      return this.spr_u2018_;
   }

   @Override
   public int[] spr_u224B__u322F__u20E0_/* $VF was: spr≋㈯⃠ */() {
      sprwvn sprwvn = new sprdbba(this);

      int a;
      for (int j = a = 0; j < this.spr_u2031__int_array_.length; j = ++a) {
         if (a - spr_u2031_ + 1 <= 0 || (a - spr_u2031_ + 1) % 128 != 0) {
            sprwvn.add(this.spr_u2031__int_array_[a]);
         }
      }

      return sprsgq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u2542__u2530_/* $VF was: spr╂┰ */(sprwvn.toArray());
   }

   @Override
   public sprwvn spr_u2247__u2122_/* $VF was: spr≇™ */(int i) {
      int j = this.spr_u2542__u322C__u20DD_/* $VF was: spr╂㈬⃝ */();
      sprwvn sprwvn = new sprhcba(this);
      if (j <= spr_u2031_) {
         return new sprsiba(this);
      }

      int a;
      for (int k1 = a = spr_u2031_; k1 < j; k1 = a) {
         byte[] abyte1 = new byte[i];
         byte b0 = 1;
         byte[] ax = abyte1;
         spraqaa.spr_u222F__u25A4_/* $VF was: spr∯▤ */(ax, (byte)((byte)sprljba.spr_u2026_.spr_u2540_/* $VF was: spr╀ */() & 0xFF));
         int l = 0;
         int i1 = a * 4 + i < j * 4 ? i : (j - a) * 4;

         for (int j1 = l; j1 < i1; j1 = l) {
            ax[l] = (byte)(this.spr_u2031__int_array_[a] & 0xFF);
            ax[l + 1] = (byte)(this.spr_u2031__int_array_[a] >> 8 & 0xFF);
            ax[l + 2] = (byte)(this.spr_u2031__int_array_[a] >> 16 & 0xFF);
            int l1 = l + 3;
            b0 = (byte)(this.spr_u2031__int_array_[a] >> 24 & 0xFF);
            l += 4;
            ax[l1] = b0;
            a++;
         }

         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, new sprxiba(ax));
      }

      return sprwvn;
   }

   public void spr_u232D__u322F__u20E0_/* $VF was: spr⌭㈯⃠ */(sprqaba sprqaba) {
      this.spr_u2020_ = sprqaba;
   }

   public sprngba(int i) {
      this(0, i);
   }

   public sprngba(int i, int j) {
      this.spr_u2020_ = null;
      this.spr_u2018_ = sprljba.spr_u203C_.spr_u2540_/* $VF was: spr╀ */();
      this.spr_u203C_ = spr_u2031_;
      sprngba sprngba;
      if (i > 0) {
         sprngba = this;
         int[] aint1 = new int[spr_u2031_ + j / 4 * i];
         boolean flag1 = true;
         this.spr_u2031__int_array_ = aint1;
      } else {
         sprngba = this;
         int[] aint = new int[spr_u2031_];
         boolean flag = true;
         this.spr_u2031__int_array_ = aint;
      }

      spraqaa.spr_u21A1__u25A4_/* $VF was: spr↡▤ */(this.spr_u2031__int_array_, sprljba.spr_u203C_.spr_u2540_/* $VF was: spr╀ */());
      this.spr_u2026_ = 0;
   }

   @Override
   public int spr_u2542__u322C__u20DD_/* $VF was: spr╂㈬⃝ */() {
      this.spr_u222B__u322C__u20DD_/* $VF was: spr∫㈬⃝ */();
      return this.spr_u201D_;
   }

   private void spr_u222B__u322C__u20DD_() {
      sprngba var10000 = this;

      for(this.spr_u201D_ = -1; var10000.spr_u2031__int_array_.length > ++this.spr_u201D_ && this.spr_u2031__int_array_[this.spr_u201D_] >= 0; var10000 = this) {
      }

   }

   private int spr_u253F__u322C__u20DD_(com.spire.presentation.packages.sprxiba arg0) {
      byte[] recoveredValue0 = new byte[4];
      byte[] recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprxiba)(arg0)).spr_u2534__u00AE_();
      byte[] recoveredValue3 = ((com.spire.presentation.packages.sprxiba)(arg0)).spr_u2534__u00AE_();
      int recoveredValue4 = recoveredValue3.length;
      int recoveredValue5 = (recoveredValue4 - 4);
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue2), (int)(recoveredValue5), (java.lang.Object)(recoveredValue1), (int)(0), (int)(4));
      int recoveredValue6 = com.spire.presentation.packages.sprtxaa.spr_u2539__u25A5_((byte[])(recoveredValue1));
      return (int)(recoveredValue6);
   }

   private void spr_u2540__u322C__u20DD_() {
      int recoveredValue0 = 109;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(109);
      looprecoveredValue3: while (true) {
         int[] recoveredValue4 = ((com.spire.presentation.packages.sprdaba)(this)).spr_u2031_;
         int recoveredValue5 = recoveredValue4.length;
         if (recoveredValue2 >= recoveredValue5) {
            int[] recoveredValue6 = ((com.spire.presentation.packages.sprdaba)(this)).spr_u2031_;
            int recoveredValue7 = recoveredValue6.length;
            if (recoveredValue7 <= 109) {
               return;
            } else {
               int[] recoveredValue8 = ((com.spire.presentation.packages.sprdaba)(this)).spr_u2031_;
               int[] recoveredValue9 = ((com.spire.presentation.packages.sprdaba)(this)).spr_u2031_;
               int recoveredValue10 = recoveredValue9.length;
               int recoveredValue11 = (recoveredValue10 - 1);
               com.spire.presentation.packages.sprljba recoveredValue12 = com.spire.presentation.packages.sprljba.spr_u203C_;
               int recoveredValue13 = ((com.spire.presentation.packages.sprljba)(recoveredValue12)).spr_u2540_();
               recoveredValue8[recoveredValue11] = recoveredValue13;
               return;
            }
         } else {
            int[] recoveredValue14 = ((com.spire.presentation.packages.sprdaba)(this)).spr_u2031_;
            int recoveredValue15 = recoveredValue14[recoveredValue1];
            if (recoveredValue15 != 0) {
               int recoveredValue16 = recoveredValue1 + (1);
               int recoveredValue17 = (int)(recoveredValue16);
               int recoveredValue18 = (int)(recoveredValue16);
               recoveredValue1 = recoveredValue17;
               recoveredValue2 = recoveredValue18;
               continue looprecoveredValue3;
            } else {
               int[] recoveredValue19 = ((com.spire.presentation.packages.sprdaba)(this)).spr_u2031_;
               com.spire.presentation.packages.sprljba recoveredValue20 = com.spire.presentation.packages.sprljba.spr_u2026_;
               int recoveredValue21 = ((com.spire.presentation.packages.sprljba)(recoveredValue20)).spr_u2540_();
               recoveredValue19[recoveredValue1] = recoveredValue21;
               int recoveredValue22 = recoveredValue1 + (1);
               int recoveredValue23 = (int)(recoveredValue22);
               int recoveredValue24 = (int)(recoveredValue22);
               recoveredValue1 = recoveredValue23;
               recoveredValue2 = recoveredValue24;
               continue looprecoveredValue3;
            }
         }
      }
   }
}
