package com.spire.presentation.packages;

public class sprixda {
   private float spr_uFE3B_;
   private final sprmyda[] spr_u203B_;
   private int spr_u00A7_;
   private final float[][] spr_u2046_;
   private float spr_u2122_;
   private int spr_u2021_;
   private float spr_u2022_;
   private int spr_u00AE_;
   private final float[] spr_u00A9_;
   private final float spr_u2019_;
   private float spr_u00B6_;
   private final int spr_u201C_;
   private final float spr_u2018_;
   private final float[] spr_u2020_;
   private float spr_u2026_;
   private final float[] spr_u203C_;
   private boolean spr_u201D_;
   private float spr_u2031_;

   public float spr_uFE3C__u2121_/* $VF was: spr︼℡ */() {
      return this.spr_u2026_;
   }

   public sprixda(int i, float f) {
      float[] afloat2 = new float[3];
      boolean flag3 = true;
      this.spr_u2020_ = afloat2;
      this.spr_u00A7_ = -1;
      float[] afloat1 = new float[4];
      boolean flag2 = true;
      this.spr_u203C_ = afloat1;
      float[] afloat = new float[4];
      boolean flag = true;
      afloat[0] = 0.0F;
      afloat[1] = 0.0F;
      afloat[2] = -1.0F;
      afloat[3] = 0.0F;
      this.spr_u00A9_ = afloat;
      this.spr_u201C_ = i;
      this.spr_u2019_ = 1.0F / (1 << this.spr_u201C_);
      this.spr_u2018_ = f;
      this.spr_u2046_ = new float[i + 1][8];
      sprmyda[] asprmyda = new sprmyda[i];
      boolean flag1 = true;
      this.spr_u203B_ = asprmyda;
      this.spr_uFE3B_ = Float.MAX_VALUE;
      this.spr_u2031_ = Float.MAX_VALUE;
      this.spr_u2122_ = Float.MIN_VALUE;
      this.spr_u2021_ = Integer.MIN_VALUE;
      this.spr_u2026_ = Float.MAX_VALUE;
      this.spr_u201D_ = true;
   }

   public float spr_u2518__u2121_/* $VF was: spr┘℡ */(float f) {
      sprixda sprixda = this;
      float f1 = this.spr_u2122_ + f;

      while (sprixda.spr_u2031_ < f1) {
         if (this.spr_u201D_) {
            this.spr_u2026_ = this.spr_u2031_ - this.spr_u2122_;
            return 1.0F;
         }

         sprixda = this;
         this.spr_u253A__u2536_/* $VF was: spr┺┶ */();
      }

      this.spr_u2122_ = f1;
      float f2 = this.spr_u2031_ - this.spr_u2022_;
      float f3 = (f1 - this.spr_u2022_) / f2;
      if (!this.spr_u232C__u2121_/* $VF was: spr⌬℡ */(0.05F)) {
         label35: {
            if (this.spr_u00A9_[2] < 0.0F) {
               float f4;
               float f5 = (f4 = 0.0F + this.spr_u2020_[0]) + this.spr_u2020_[1];
               if (this.spr_u00AE_ == 8) {
                  float f6 = f5 + this.spr_u2020_[2];
                  sprixda = this;
                  this.spr_u00A9_[0] = 3.0F * (f4 - f5) + f6;
                  this.spr_u00A9_[1] = 3.0F * (f5 - 2.0F * f4);
                  this.spr_u00A9_[2] = 3.0F * f4;
                  this.spr_u00A9_[3] = -f6;
                  break label35;
               }

               if (this.spr_u00AE_ == 6) {
                  this.spr_u00A9_[0] = 0.0F;
                  this.spr_u00A9_[1] = f5 - 2.0F * f4;
                  this.spr_u00A9_[2] = 2.0F * f4;
                  this.spr_u00A9_[3] = -f5;
               }
            }

            sprixda = this;
         }

         float f8 = sprixda.spr_u00A9_[0];
         float f9 = this.spr_u00A9_[1];
         float f10 = this.spr_u00A9_[2];
         float f7 = f3 * this.spr_u00A9_[3];
         if (sprxqda.spr_u233E__u2120_/* $VF was: spr⌾℠ */(f8, f9, f10, f7, this.spr_u203C_, 0, 0.0F, 1.0F) == 1 && !Float.isNaN(this.spr_u203C_[0])) {
            f3 = this.spr_u203C_[0];
         }
      }

      if ((f3 = f3 * (this.spr_uFE3B_ - this.spr_u00B6_) + this.spr_u00B6_) >= 1.0F) {
         f3 = 1.0F;
         this.spr_u201D_ = true;
      }

      this.spr_u2026_ = f;
      return f3;
   }

   public void spr_u2023__u2120_/* $VF was: spr‣℠ */(float[] afloat, int i) {
      System.arraycopy(afloat, 0, this.spr_u2046_[0], 0, i);
      this.spr_u00AE_ = i;
      this.spr_u2021_ = 0;
      this.spr_u00B6_ = 0.0F;
      this.spr_u2022_ = 0.0F;
      this.spr_uFE3B_ = 0.0F;
      this.spr_u2031_ = 0.0F;
      this.spr_u222E__u2120_/* $VF was: spr∮℠ */();
      this.spr_u2122_ = 0.0F;
      sprixda sprixda;
      if (this.spr_u2021_ > 0) {
         sprixda = this;
         this.spr_u203B_[0] = sprmyda.spr_u201D_;
         this.spr_u201D_ = false;
      } else {
         sprixda = this;
         this.spr_u203B_[0] = sprmyda.spr_u203C_;
         this.spr_u201D_ = true;
      }

      sprixda.spr_u2026_ = 0.0F;
   }

   private boolean spr_u232C__u2121_(float arg0) {
      int recoveredValue0 = this.spr_u00A7_;
      if (recoveredValue0 != -1) {
         int recoveredValue1 = this.spr_u00A7_;
         if (recoveredValue1 != 1) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      } else {
         float[] recoveredValue2 = this.spr_u2020_;
         float recoveredValue3 = recoveredValue2[0];
         float recoveredValue4 = recoveredValue3;
         float[] recoveredValue5 = this.spr_u2020_;
         float recoveredValue6 = recoveredValue5[1];
         float recoveredValue7 = recoveredValue6;
         float recoveredValue8 = (arg0 * recoveredValue7);
         boolean recoveredValue9 = com.spire.presentation.packages.sprxqda.spr_u322C__u20DD__u2121_((float)(recoveredValue4), (float)(recoveredValue7), (float)(recoveredValue8));
         if ((recoveredValue9 ? 1 : 0) != 0) {
            int recoveredValue10 = this.spr_u00AE_;
            if (recoveredValue10 != 8) {
               this.spr_u00A7_ = 1;
               return ((1 & 1) != 0);
            } else {
               float[] recoveredValue11 = this.spr_u2020_;
               float recoveredValue12 = recoveredValue11[2];
               float recoveredValue13 = recoveredValue12;
               float recoveredValue14 = (arg0 * recoveredValue13);
               boolean recoveredValue15 = com.spire.presentation.packages.sprxqda.spr_u322C__u20DD__u2121_((float)(recoveredValue7), (float)(recoveredValue13), (float)(recoveredValue14));
               if ((recoveredValue15 ? 1 : 0) == 0) {
                  this.spr_u00A7_ = 0;
                  return ((0 & 1) != 0);
               } else {
                  float recoveredValue16 = (arg0 * recoveredValue13);
                  boolean recoveredValue17 = com.spire.presentation.packages.sprxqda.spr_u322C__u20DD__u2121_((float)(recoveredValue4), (float)(recoveredValue13), (float)(recoveredValue16));
                  if ((recoveredValue17 ? 1 : 0) != 0) {
                     this.spr_u00A7_ = 1;
                     return ((1 & 1) != 0);
                  } else {
                     this.spr_u00A7_ = 0;
                     return ((0 & 1) != 0);
                  }
               }
            }
         } else {
            this.spr_u00A7_ = 0;
            return ((0 & 1) != 0);
         }
      }
   }

   private void spr_u222E__u2120_() {
      float recoveredValue0 = this.spr_u253C__u2121_();
      float recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (recoveredValue0 > 0.0F ? 1 : recoveredValue0 == 0.0F ? 0 : -1);
      if (recoveredValue2 < 0) {
         float[][] recoveredValue3 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2046_;
         int recoveredValue4 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_;
         float[] recoveredValue5 = recoveredValue3[recoveredValue4];
         float[][] recoveredValue6 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2046_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_;
         int recoveredValue8 = (recoveredValue7 + 1);
         float[] recoveredValue9 = recoveredValue6[recoveredValue8];
         float[][] recoveredValue10 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2046_;
         int recoveredValue11 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_;
         float[] recoveredValue12 = recoveredValue10[recoveredValue11];
         int recoveredValue13 = ((com.spire.presentation.packages.sprixda)(this)).spr_u00AE_;
         com.spire.presentation.packages.sprxqda.spr_u25CD__u2121_((float[])(recoveredValue5), (int)(0), (float[])(recoveredValue9), (int)(0), (float[])(recoveredValue12), (int)(0), (int)(recoveredValue13));
         com.spire.presentation.packages.sprmyda[] recoveredValue14 = ((com.spire.presentation.packages.sprixda)(this)).spr_u203B_;
         int recoveredValue15 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_;
         com.spire.presentation.packages.sprmyda recoveredValue16 = com.spire.presentation.packages.sprmyda.spr_u201D_;
         ((java.lang.Object[])(recoveredValue14))[recoveredValue15] = recoveredValue16;
         int recoveredValue17 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_;
         int recoveredValue18 = (recoveredValue17 + 1);
         ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_ = recoveredValue18;
         this.spr_u222E__u2120_();
         return;
      } else {
         float recoveredValue19 = ((com.spire.presentation.packages.sprixda)(this)).spr_uFE3B_;
         ((com.spire.presentation.packages.sprixda)(this)).spr_u00B6_ = recoveredValue19;
         float recoveredValue20 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprixda)(this)).spr_u2022_ = recoveredValue20;
         float recoveredValue21 = ((com.spire.presentation.packages.sprixda)(this)).spr_uFE3B_;
         int recoveredValue22 = ((com.spire.presentation.packages.sprixda)(this)).spr_u201C_;
         int recoveredValue23 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_;
         int recoveredValue24 = (recoveredValue22 - recoveredValue23);
         int recoveredValue25 = (1 << recoveredValue24);
         float recoveredValue26 = (float)(recoveredValue25);
         float recoveredValue27 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2019_;
         float recoveredValue28 = (recoveredValue26 * recoveredValue27);
         float recoveredValue29 = (recoveredValue21 + recoveredValue28);
         ((com.spire.presentation.packages.sprixda)(this)).spr_uFE3B_ = recoveredValue29;
         float recoveredValue30 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2031_;
         float recoveredValue31 = (recoveredValue30 + recoveredValue1);
         ((com.spire.presentation.packages.sprixda)(this)).spr_u2031_ = recoveredValue31;
         float[] recoveredValue32 = ((com.spire.presentation.packages.sprixda)(this)).spr_u00A9_;
         recoveredValue32[2] = -1.0F;
         ((com.spire.presentation.packages.sprixda)(this)).spr_u00A7_ = -1;
         return;
      }
   }

   private void spr_u253A__u2536_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_;
      int recoveredValue1 = (recoveredValue0 - 1);
      ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_ = recoveredValue1;
      com.spire.presentation.packages.sprixda recoveredValue2 = (com.spire.presentation.packages.sprixda)(this);
      looprecoveredValue3: while (true) {
         com.spire.presentation.packages.sprmyda[] recoveredValue4 = ((com.spire.presentation.packages.sprixda)(recoveredValue2)).spr_u203B_;
         int recoveredValue5 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_;
         com.spire.presentation.packages.sprmyda recoveredValue6 = recoveredValue4[recoveredValue5];
         com.spire.presentation.packages.sprmyda recoveredValue7 = com.spire.presentation.packages.sprmyda.spr_u203C_;
         if (((java.lang.Object)(recoveredValue6)) != ((java.lang.Object)(recoveredValue7))) {
            com.spire.presentation.packages.sprmyda[] recoveredValue8 = ((com.spire.presentation.packages.sprixda)(this)).spr_u203B_;
            int recoveredValue9 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_;
            com.spire.presentation.packages.sprmyda recoveredValue10 = com.spire.presentation.packages.sprmyda.spr_u203C_;
            ((java.lang.Object[])(recoveredValue8))[recoveredValue9] = recoveredValue10;
            float[][] recoveredValue11 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2046_;
            int recoveredValue12 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_;
            float[] recoveredValue13 = recoveredValue11[recoveredValue12];
            float[][] recoveredValue14 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2046_;
            int recoveredValue15 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_;
            int recoveredValue16 = (recoveredValue15 + 1);
            float[] recoveredValue17 = recoveredValue14[recoveredValue16];
            int recoveredValue18 = ((com.spire.presentation.packages.sprixda)(this)).spr_u00AE_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue13), (int)(0), (java.lang.Object)(recoveredValue17), (int)(0), (int)(recoveredValue18));
            int recoveredValue19 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_;
            int recoveredValue20 = (recoveredValue19 + 1);
            ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_ = recoveredValue20;
            this.spr_u222E__u2120_();
            return;
         } else {
            int recoveredValue21 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_;
            if (recoveredValue21 != 0) {
               int recoveredValue22 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_;
               int recoveredValue23 = (recoveredValue22 - 1);
               ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_ = recoveredValue23;
               com.spire.presentation.packages.sprixda recoveredValue24 = (com.spire.presentation.packages.sprixda)(this);
               recoveredValue2 = recoveredValue24;
               continue looprecoveredValue3;
            } else {
               ((com.spire.presentation.packages.sprixda)(this)).spr_u201D_ = ((1 & 1) != 0);
               return;
            }
         }
      }
   }

   private float spr_u253C__u2121_() {
      float[][] recoveredValue0 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2046_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_;
      float[] recoveredValue2 = recoveredValue0[recoveredValue1];
      float[] recoveredValue3 = recoveredValue2;
      float recoveredValue4 = 0.0F;
      float recoveredValue5 = recoveredValue3[0];
      float recoveredValue6 = recoveredValue5;
      float recoveredValue7 = recoveredValue3[1];
      float recoveredValue8 = recoveredValue7;
      int recoveredValue9 = 2;
      float recoveredValue10 = (float)(recoveredValue4);
      float recoveredValue11 = (float)(recoveredValue6);
      float recoveredValue12 = (float)(recoveredValue8);
      int recoveredValue13 = (int)(recoveredValue9);
      int recoveredValue14 = (int)(2);
      looprecoveredValue15: while (true) {
         int recoveredValue16 = ((com.spire.presentation.packages.sprixda)(this)).spr_u00AE_;
         if (recoveredValue14 >= recoveredValue16) {
            float recoveredValue17 = recoveredValue3[0];
            float recoveredValue18 = recoveredValue3[1];
            int recoveredValue19 = ((com.spire.presentation.packages.sprixda)(this)).spr_u00AE_;
            int recoveredValue20 = (recoveredValue19 - 2);
            float recoveredValue21 = recoveredValue3[recoveredValue20];
            int recoveredValue22 = ((com.spire.presentation.packages.sprixda)(this)).spr_u00AE_;
            int recoveredValue23 = (recoveredValue22 - 1);
            float recoveredValue24 = recoveredValue3[recoveredValue23];
            float recoveredValue25 = com.spire.presentation.packages.sprudga.spr_u2585__u2046__uFEFF__u2014_((float)(recoveredValue17), (float)(recoveredValue18), (float)(recoveredValue21), (float)(recoveredValue24));
            float recoveredValue26 = recoveredValue25;
            float recoveredValue27 = (recoveredValue10 - recoveredValue26);
            float recoveredValue28 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2018_;
            int recoveredValue29 = (recoveredValue27 < recoveredValue28 ? -1 : recoveredValue27 == recoveredValue28 ? 0 : 1);
            if (recoveredValue29 < 0) {
               float recoveredValue30 = (recoveredValue10 + recoveredValue26);
               float recoveredValue31 = (recoveredValue30 / 2.0F);
               return (float)(recoveredValue31);
            } else {
               int recoveredValue32 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2021_;
               int recoveredValue33 = ((com.spire.presentation.packages.sprixda)(this)).spr_u201C_;
               if (recoveredValue32 != recoveredValue33) {
                  return (float)(-1.0F);
               } else {
                  float recoveredValue34 = (recoveredValue10 + recoveredValue26);
                  float recoveredValue35 = (recoveredValue34 / 2.0F);
                  return (float)(recoveredValue35);
               }
            }
         } else {
            float recoveredValue36 = recoveredValue3[recoveredValue13];
            float recoveredValue37 = recoveredValue36;
            int recoveredValue38 = (recoveredValue13 + 1);
            float recoveredValue39 = recoveredValue3[recoveredValue38];
            float recoveredValue40 = recoveredValue39;
            float recoveredValue41 = com.spire.presentation.packages.sprudga.spr_u2585__u2046__uFEFF__u2014_((float)(recoveredValue11), (float)(recoveredValue12), (float)(recoveredValue37), (float)(recoveredValue40));
            float recoveredValue42 = recoveredValue41;
            float recoveredValue43 = (recoveredValue10 + recoveredValue42);
            float recoveredValue44 = recoveredValue43;
            float[] recoveredValue45 = ((com.spire.presentation.packages.sprixda)(this)).spr_u2020_;
            int recoveredValue46 = (recoveredValue13 / 2);
            int recoveredValue47 = (recoveredValue46 - 1);
            recoveredValue45[recoveredValue47] = recoveredValue42;
            int recoveredValue48 = recoveredValue13 + (2);
            float recoveredValue49 = recoveredValue37;
            float recoveredValue50 = recoveredValue40;
            float recoveredValue51 = (float)(recoveredValue44);
            float recoveredValue52 = (float)(recoveredValue49);
            float recoveredValue53 = (float)(recoveredValue50);
            int recoveredValue54 = (int)(recoveredValue48);
            int recoveredValue55 = (int)(recoveredValue48);
            recoveredValue10 = recoveredValue51;
            recoveredValue11 = recoveredValue52;
            recoveredValue12 = recoveredValue53;
            recoveredValue13 = recoveredValue54;
            recoveredValue14 = recoveredValue55;
            continue looprecoveredValue15;
         }
      }
   }
}
