package com.spire.presentation.packages;


import com.spire.presentation.packages.spresy;
import com.spire.presentation.packages.sprixda;
import com.spire.presentation.packages.sprjea;
import com.spire.presentation.packages.sprxqda;
public final class sprxyda implements sprjea {
   private int spr_uFE3B_;
   private final float spr_u203B_;
   private boolean spr_u00A7_;
   private float spr_u2046_;
   private boolean spr_u2122_;
   private boolean spr_u2021_;
   private float spr_u2022_;
   private final int spr_u00AE_;
   private float spr_u00A9_;
   private float spr_u2019_;
   private final float[] spr_u00B6_;
   private final sprjea spr_u201C_;
   private float spr_u2018_;
   private sprixda spr_u2020_;
   private float[] spr_u2026_;
   private final float[] spr_u203C_;
   private int spr_u201D_;
   private final boolean spr_u2031_;

   @Override
   public void spr_u2243__u00A9_/* $VF was: spr≃© */(float f, float f1) {
      float f2 = f - this.spr_u2018_;
      float f3 = f1 - this.spr_u00A9_;
      float f4;
      if ((f4 = (float)Math.sqrt(f2 * f2 + f3 * f3)) != 0.0F) {
         float f5 = f2 / f4;
         float f6 = f3 / f4;
         sprxyda sprxyda = this;

         while (true) {
            float f7 = sprxyda.spr_u203C_[this.spr_u201D_] - this.spr_u2046_;
            if (f4 <= f7) {
               this.spr_u00B6_[0] = f;
               this.spr_u00B6_[1] = f1;
               this.spr_u222F__u2120_/* $VF was: spr∯℠ */(this.spr_u00B6_, 0, 4);
               this.spr_u2046_ += f4;
               if (f4 == f7) {
                  this.spr_u2046_ = 0.0F;
                  this.spr_u201D_ = (this.spr_u201D_ + 1) % this.spr_u203C_.length;
                  this.spr_u2021_ = !this.spr_u2021_;
               }

               return;
            }

            float f8 = this.spr_u203C_[this.spr_u201D_] * f5;
            float f9 = this.spr_u203C_[this.spr_u201D_] * f6;
            if (this.spr_u2046_ == 0.0F) {
               this.spr_u00B6_[0] = this.spr_u2018_ + f8;
               sprxyda = this;
               this.spr_u00B6_[1] = this.spr_u00A9_ + f9;
            } else {
               float f10 = f7 / this.spr_u203C_[this.spr_u201D_];
               this.spr_u00B6_[0] = this.spr_u2018_ + f10 * f8;
               sprxyda = this;
               this.spr_u00B6_[1] = this.spr_u00A9_ + f10 * f9;
            }

            sprxyda.spr_u222F__u2120_/* $VF was: spr∯℠ */(this.spr_u00B6_, 0, 4);
            f4 -= f7;
            this.spr_u201D_ = (this.spr_u201D_ + 1) % this.spr_u203C_.length;
            this.spr_u2021_ = !this.spr_u2021_;
            sprxyda = this;
            this.spr_u2046_ = 0.0F;
         }
      }
   }

   @Override
   public void spr_u21C6__u2019_/* $VF was: spr⇆’ */(float f, float f1, float f2, float f3, float f4, float f5) {
      this.spr_u00B6_[0] = this.spr_u2018_;
      this.spr_u00B6_[1] = this.spr_u00A9_;
      this.spr_u00B6_[2] = f;
      this.spr_u00B6_[3] = f1;
      this.spr_u00B6_[4] = f2;
      this.spr_u00B6_[5] = f3;
      this.spr_u00B6_[6] = f4;
      this.spr_u00B6_[7] = f5;
      this.spr_u257E__u2121_/* $VF was: spr╾℡ */(8);
   }

   @Override
   public void spr_u2509__u2018_/* $VF was: spr┉‘ */() {
      if (this.spr_uFE3B_ > 0) {
         this.spr_u201C_.spr_u250F__u2013_/* $VF was: spr┏– */(this.spr_u2022_, this.spr_u2019_);
         this.spr_u2591__u2121_/* $VF was: spr░℡ */();
      }

      this.spr_u201C_.spr_u2509__u2018_/* $VF was: spr┉‘ */();
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u2243__u00A9_/* $VF was: spr≃© */(this.spr_u2022_, this.spr_u2019_);
      if (this.spr_uFE3B_ > 0) {
         if (!this.spr_u2021_ || this.spr_u2122_) {
            this.spr_u201C_.spr_u250F__u2013_/* $VF was: spr┏– */(this.spr_u2022_, this.spr_u2019_);
         }

         this.spr_u2591__u2121_/* $VF was: spr░℡ */();
      }

      this.spr_u250F__u2013_/* $VF was: spr┏– */(this.spr_u2022_, this.spr_u2019_);
   }

   @Override
   public void spr_u257D__u2018_/* $VF was: spr╽‘ */(float f, float f1, float f2, float f3) {
      this.spr_u00B6_[0] = this.spr_u2018_;
      this.spr_u00B6_[1] = this.spr_u00A9_;
      this.spr_u00B6_[2] = f;
      this.spr_u00B6_[3] = f1;
      this.spr_u00B6_[4] = f2;
      this.spr_u00B6_[5] = f3;
      this.spr_u257E__u2121_/* $VF was: spr╾℡ */(6);
   }

   public sprxyda(sprjea sprjea, float[] afloat, float f) {
      float[] afloat2 = new float[7];
      boolean flag1 = true;
      this.spr_u2026_ = afloat2;
      this.spr_uFE3B_ = 0;
      this.spr_u2020_ = null;
      if (f < 0.0F) {
         throw new IllegalArgumentException(spresy.spr_u2156__u201C_/* $VF was: spr⅖“ */("QP@KD\u0018\u001d\u0018\u0011\u0018\u0000"));
      }

      this.spr_u201C_ = sprjea;
      int i = 0;
      this.spr_u2021_ = true;

      float f1;
      for (float f2 = f; f2 >= (f1 = afloat[i]); f2 = f) {
         f -= f1;
         i = (i + 1) % afloat.length;
         this.spr_u2021_ = !this.spr_u2021_;
      }

      this.spr_u203C_ = afloat;
      this.spr_u203B_ = this.spr_u2046_ = f;
      this.spr_u2031_ = this.spr_u2021_;
      this.spr_u00AE_ = i;
      this.spr_u00A7_ = true;
      float[] afloat1 = new float[16];
      boolean flag = true;
      this.spr_u00B6_ = afloat1;
   }

   @Override
   public void spr_u250F__u2013_/* $VF was: spr┏– */(float f, float f1) {
      this.spr_u2122_ = true;
      this.spr_u201D_ = this.spr_u00AE_;
      this.spr_u2021_ = this.spr_u2031_;
      this.spr_u2046_ = this.spr_u203B_;
      this.spr_u2022_ = this.spr_u2018_ = f;
      this.spr_u2019_ = this.spr_u00A9_ = f1;
      this.spr_u00A7_ = true;
      this.spr_u2122_ = false;
      this.spr_u201C_.spr_u250F__u2013_/* $VF was: spr┏– */(this.spr_u2022_, this.spr_u2019_);
   }

   private void spr_u257E__u2121_(int arg0) {
      float[] recoveredValue0 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u00B6_;
      boolean recoveredValue1 = com.spire.presentation.packages.sprxyda.spr_u2449__u2121_((float[])(recoveredValue0), (int)(arg0));
      if ((recoveredValue1 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprixda recoveredValue2 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2020_;
         if (recoveredValue2 != null) {
            com.spire.presentation.packages.sprixda recoveredValue3 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2020_;
            float[] recoveredValue4 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u00B6_;
            ((com.spire.presentation.packages.sprixda)(recoveredValue3)).spr_u2023__u2120_((float[])(recoveredValue4), (int)(arg0));
            int recoveredValue5 = 0;
            float recoveredValue6 = 0.0F;
            float recoveredValue7 = 0.0F;
            float[] recoveredValue8 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u203C_;
            int recoveredValue9 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_;
            float recoveredValue10 = recoveredValue8[recoveredValue9];
            float recoveredValue11 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2046_;
            float recoveredValue12 = (recoveredValue10 - recoveredValue11);
            float recoveredValue13 = recoveredValue12;
            int recoveredValue14 = (int)(recoveredValue5);
            float recoveredValue15 = (float)(recoveredValue6);
            float recoveredValue16 = (float)(recoveredValue7);
            float recoveredValue17 = (float)(recoveredValue13);
            com.spire.presentation.packages.sprxyda recoveredValue18 = (com.spire.presentation.packages.sprxyda)(this);
            looprecoveredValue19: while (true) {
               com.spire.presentation.packages.sprixda recoveredValue20 = ((com.spire.presentation.packages.sprxyda)(recoveredValue18)).spr_u2020_;
               float recoveredValue21 = ((com.spire.presentation.packages.sprixda)(recoveredValue20)).spr_u2518__u2121_((float)(recoveredValue17));
               float recoveredValue22 = recoveredValue21;
               int recoveredValue23 = (recoveredValue21 < 1.0F ? -1 : recoveredValue21 == 1.0F ? 0 : 1);
               if (recoveredValue23 >= 0) {
                  float[] recoveredValue24 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u00B6_;
                  int recoveredValue25 = (recoveredValue14 + 2);
                  this.spr_u222F__u2120_((float[])(recoveredValue24), (int)(recoveredValue25), (int)(arg0));
                  float recoveredValue26 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2046_;
                  com.spire.presentation.packages.sprixda recoveredValue27 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2020_;
                  float recoveredValue28 = ((com.spire.presentation.packages.sprixda)(recoveredValue27)).spr_uFE3C__u2121_();
                  float recoveredValue29 = (recoveredValue26 + recoveredValue28);
                  ((com.spire.presentation.packages.sprxyda)(this)).spr_u2046_ = recoveredValue29;
                  float recoveredValue30 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2046_;
                  float[] recoveredValue31 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u203C_;
                  int recoveredValue32 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_;
                  float recoveredValue33 = recoveredValue31[recoveredValue32];
                  int recoveredValue34 = (recoveredValue30 > recoveredValue33 ? 1 : recoveredValue30 == recoveredValue33 ? 0 : -1);
                  if (recoveredValue34 < 0) {
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprxyda)(this)).spr_u2046_ = 0.0F;
                     int recoveredValue35 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_;
                     int recoveredValue36 = (recoveredValue35 + 1);
                     float[] recoveredValue37 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u203C_;
                     int recoveredValue38 = recoveredValue37.length;
                     int recoveredValue39 = (recoveredValue36 % recoveredValue38);
                     ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_ = recoveredValue39;
                     boolean recoveredValue40 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2021_;
                     if ((recoveredValue40 ? 1 : 0) != 0) {
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2021_ = ((0 & 1) != 0);
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2021_ = ((1 & 1) != 0);
                        return;
                     }
                  }
               } else {
                  int recoveredValue41 = (recoveredValue22 > 0.0F ? 1 : recoveredValue22 == 0.0F ? 0 : -1);
                  if (recoveredValue41 == 0) {
                     int recoveredValue42 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_;
                     int recoveredValue43 = (recoveredValue42 + 1);
                     float[] recoveredValue44 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u203C_;
                     int recoveredValue45 = recoveredValue44.length;
                     int recoveredValue46 = (recoveredValue43 % recoveredValue45);
                     ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_ = recoveredValue46;
                     boolean recoveredValue47 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2021_;
                     if ((recoveredValue47 ? 1 : 0) != 0) {
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2021_ = ((0 & 1) != 0);
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2046_ = 0.0F;
                        float[] recoveredValue48 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u203C_;
                        int recoveredValue49 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_;
                        float recoveredValue50 = recoveredValue48[recoveredValue49];
                        float recoveredValue51 = recoveredValue50;
                        int recoveredValue52 = (int)(recoveredValue14);
                        float recoveredValue53 = (float)(recoveredValue15);
                        float recoveredValue54 = (float)(recoveredValue22);
                        float recoveredValue55 = (float)(recoveredValue51);
                        com.spire.presentation.packages.sprxyda recoveredValue56 = (com.spire.presentation.packages.sprxyda)(this);
                        recoveredValue14 = recoveredValue52;
                        recoveredValue15 = recoveredValue53;
                        recoveredValue16 = recoveredValue54;
                        recoveredValue17 = recoveredValue55;
                        recoveredValue18 = recoveredValue56;
                        continue looprecoveredValue19;
                     } else {
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2021_ = ((1 & 1) != 0);
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2046_ = 0.0F;
                        float[] recoveredValue57 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u203C_;
                        int recoveredValue58 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_;
                        float recoveredValue59 = recoveredValue57[recoveredValue58];
                        float recoveredValue60 = recoveredValue59;
                        int recoveredValue61 = (int)(recoveredValue14);
                        float recoveredValue62 = (float)(recoveredValue15);
                        float recoveredValue63 = (float)(recoveredValue22);
                        float recoveredValue64 = (float)(recoveredValue60);
                        com.spire.presentation.packages.sprxyda recoveredValue65 = (com.spire.presentation.packages.sprxyda)(this);
                        recoveredValue14 = recoveredValue61;
                        recoveredValue15 = recoveredValue62;
                        recoveredValue16 = recoveredValue63;
                        recoveredValue17 = recoveredValue64;
                        recoveredValue18 = recoveredValue65;
                        continue looprecoveredValue19;
                     }
                  } else {
                     float recoveredValue66 = (recoveredValue22 - recoveredValue15);
                     float recoveredValue67 = (1.0F - recoveredValue15);
                     float recoveredValue68 = (recoveredValue66 / recoveredValue67);
                     float[] recoveredValue69 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u00B6_;
                     float[] recoveredValue70 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u00B6_;
                     float[] recoveredValue71 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u00B6_;
                     com.spire.presentation.packages.sprxqda.spr_u2158__u2121_((float)(recoveredValue68), (float[])(recoveredValue69), (int)(recoveredValue14), (float[])(recoveredValue70), (int)(0), (float[])(recoveredValue71), (int)(arg0), (int)(arg0));
                     float recoveredValue72 = recoveredValue22;
                     float[] recoveredValue73 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u00B6_;
                     this.spr_u222F__u2120_((float[])(recoveredValue73), (int)(2), (int)(arg0));
                     int recoveredValue74 = arg0;
                     int recoveredValue75 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_;
                     int recoveredValue76 = (recoveredValue75 + 1);
                     float[] recoveredValue77 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u203C_;
                     int recoveredValue78 = recoveredValue77.length;
                     int recoveredValue79 = (recoveredValue76 % recoveredValue78);
                     ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_ = recoveredValue79;
                     boolean recoveredValue80 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2021_;
                     if ((recoveredValue80 ? 1 : 0) != 0) {
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2021_ = ((0 & 1) != 0);
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2046_ = 0.0F;
                        float[] recoveredValue81 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u203C_;
                        int recoveredValue82 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_;
                        float recoveredValue83 = recoveredValue81[recoveredValue82];
                        float recoveredValue84 = recoveredValue83;
                        int recoveredValue85 = (int)(recoveredValue74);
                        float recoveredValue86 = (float)(recoveredValue72);
                        float recoveredValue87 = (float)(recoveredValue22);
                        float recoveredValue88 = (float)(recoveredValue84);
                        com.spire.presentation.packages.sprxyda recoveredValue89 = (com.spire.presentation.packages.sprxyda)(this);
                        recoveredValue14 = recoveredValue85;
                        recoveredValue15 = recoveredValue86;
                        recoveredValue16 = recoveredValue87;
                        recoveredValue17 = recoveredValue88;
                        recoveredValue18 = recoveredValue89;
                        continue looprecoveredValue19;
                     } else {
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2021_ = ((1 & 1) != 0);
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2046_ = 0.0F;
                        float[] recoveredValue90 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u203C_;
                        int recoveredValue91 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_;
                        float recoveredValue92 = recoveredValue90[recoveredValue91];
                        float recoveredValue93 = recoveredValue92;
                        int recoveredValue94 = (int)(recoveredValue74);
                        float recoveredValue95 = (float)(recoveredValue72);
                        float recoveredValue96 = (float)(recoveredValue22);
                        float recoveredValue97 = (float)(recoveredValue93);
                        com.spire.presentation.packages.sprxyda recoveredValue98 = (com.spire.presentation.packages.sprxyda)(this);
                        recoveredValue14 = recoveredValue94;
                        recoveredValue15 = recoveredValue95;
                        recoveredValue16 = recoveredValue96;
                        recoveredValue17 = recoveredValue97;
                        recoveredValue18 = recoveredValue98;
                        continue looprecoveredValue19;
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprixda recoveredValue100 = new com.spire.presentation.packages.sprixda((int)(4), (float)(0.009999999776482582F));
            ((com.spire.presentation.packages.sprxyda)(this)).spr_u2020_ = recoveredValue100;
            com.spire.presentation.packages.sprixda recoveredValue101 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2020_;
            float[] recoveredValue102 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u00B6_;
            ((com.spire.presentation.packages.sprixda)(recoveredValue101)).spr_u2023__u2120_((float[])(recoveredValue102), (int)(arg0));
            int recoveredValue103 = 0;
            float recoveredValue104 = 0.0F;
            float recoveredValue105 = 0.0F;
            float[] recoveredValue106 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u203C_;
            int recoveredValue107 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_;
            float recoveredValue108 = recoveredValue106[recoveredValue107];
            float recoveredValue109 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2046_;
            float recoveredValue110 = (recoveredValue108 - recoveredValue109);
            float recoveredValue111 = recoveredValue110;
            int recoveredValue112 = (int)(recoveredValue103);
            float recoveredValue113 = (float)(recoveredValue104);
            float recoveredValue114 = (float)(recoveredValue105);
            float recoveredValue115 = (float)(recoveredValue111);
            com.spire.presentation.packages.sprxyda recoveredValue116 = (com.spire.presentation.packages.sprxyda)(this);
            looprecoveredValue117: while (true) {
               com.spire.presentation.packages.sprixda recoveredValue118 = ((com.spire.presentation.packages.sprxyda)(recoveredValue116)).spr_u2020_;
               float recoveredValue119 = ((com.spire.presentation.packages.sprixda)(recoveredValue118)).spr_u2518__u2121_((float)(recoveredValue115));
               float recoveredValue120 = recoveredValue119;
               int recoveredValue121 = (recoveredValue119 < 1.0F ? -1 : recoveredValue119 == 1.0F ? 0 : 1);
               if (recoveredValue121 >= 0) {
                  float[] recoveredValue122 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u00B6_;
                  int recoveredValue123 = (recoveredValue112 + 2);
                  this.spr_u222F__u2120_((float[])(recoveredValue122), (int)(recoveredValue123), (int)(arg0));
                  float recoveredValue124 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2046_;
                  com.spire.presentation.packages.sprixda recoveredValue125 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2020_;
                  float recoveredValue126 = ((com.spire.presentation.packages.sprixda)(recoveredValue125)).spr_uFE3C__u2121_();
                  float recoveredValue127 = (recoveredValue124 + recoveredValue126);
                  ((com.spire.presentation.packages.sprxyda)(this)).spr_u2046_ = recoveredValue127;
                  float recoveredValue128 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2046_;
                  float[] recoveredValue129 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u203C_;
                  int recoveredValue130 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_;
                  float recoveredValue131 = recoveredValue129[recoveredValue130];
                  int recoveredValue132 = (recoveredValue128 > recoveredValue131 ? 1 : recoveredValue128 == recoveredValue131 ? 0 : -1);
                  if (recoveredValue132 < 0) {
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprxyda)(this)).spr_u2046_ = 0.0F;
                     int recoveredValue133 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_;
                     int recoveredValue134 = (recoveredValue133 + 1);
                     float[] recoveredValue135 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u203C_;
                     int recoveredValue136 = recoveredValue135.length;
                     int recoveredValue137 = (recoveredValue134 % recoveredValue136);
                     ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_ = recoveredValue137;
                     boolean recoveredValue138 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2021_;
                     if ((recoveredValue138 ? 1 : 0) != 0) {
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2021_ = ((0 & 1) != 0);
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2021_ = ((1 & 1) != 0);
                        return;
                     }
                  }
               } else {
                  int recoveredValue139 = (recoveredValue120 > 0.0F ? 1 : recoveredValue120 == 0.0F ? 0 : -1);
                  if (recoveredValue139 == 0) {
                     int recoveredValue140 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_;
                     int recoveredValue141 = (recoveredValue140 + 1);
                     float[] recoveredValue142 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u203C_;
                     int recoveredValue143 = recoveredValue142.length;
                     int recoveredValue144 = (recoveredValue141 % recoveredValue143);
                     ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_ = recoveredValue144;
                     boolean recoveredValue145 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2021_;
                     if ((recoveredValue145 ? 1 : 0) != 0) {
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2021_ = ((0 & 1) != 0);
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2046_ = 0.0F;
                        float[] recoveredValue146 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u203C_;
                        int recoveredValue147 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_;
                        float recoveredValue148 = recoveredValue146[recoveredValue147];
                        float recoveredValue149 = recoveredValue148;
                        int recoveredValue150 = (int)(recoveredValue112);
                        float recoveredValue151 = (float)(recoveredValue113);
                        float recoveredValue152 = (float)(recoveredValue120);
                        float recoveredValue153 = (float)(recoveredValue149);
                        com.spire.presentation.packages.sprxyda recoveredValue154 = (com.spire.presentation.packages.sprxyda)(this);
                        recoveredValue112 = recoveredValue150;
                        recoveredValue113 = recoveredValue151;
                        recoveredValue114 = recoveredValue152;
                        recoveredValue115 = recoveredValue153;
                        recoveredValue116 = recoveredValue154;
                        continue looprecoveredValue117;
                     } else {
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2021_ = ((1 & 1) != 0);
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2046_ = 0.0F;
                        float[] recoveredValue155 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u203C_;
                        int recoveredValue156 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_;
                        float recoveredValue157 = recoveredValue155[recoveredValue156];
                        float recoveredValue158 = recoveredValue157;
                        int recoveredValue159 = (int)(recoveredValue112);
                        float recoveredValue160 = (float)(recoveredValue113);
                        float recoveredValue161 = (float)(recoveredValue120);
                        float recoveredValue162 = (float)(recoveredValue158);
                        com.spire.presentation.packages.sprxyda recoveredValue163 = (com.spire.presentation.packages.sprxyda)(this);
                        recoveredValue112 = recoveredValue159;
                        recoveredValue113 = recoveredValue160;
                        recoveredValue114 = recoveredValue161;
                        recoveredValue115 = recoveredValue162;
                        recoveredValue116 = recoveredValue163;
                        continue looprecoveredValue117;
                     }
                  } else {
                     float recoveredValue164 = (recoveredValue120 - recoveredValue113);
                     float recoveredValue165 = (1.0F - recoveredValue113);
                     float recoveredValue166 = (recoveredValue164 / recoveredValue165);
                     float[] recoveredValue167 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u00B6_;
                     float[] recoveredValue168 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u00B6_;
                     float[] recoveredValue169 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u00B6_;
                     com.spire.presentation.packages.sprxqda.spr_u2158__u2121_((float)(recoveredValue166), (float[])(recoveredValue167), (int)(recoveredValue112), (float[])(recoveredValue168), (int)(0), (float[])(recoveredValue169), (int)(arg0), (int)(arg0));
                     float recoveredValue170 = recoveredValue120;
                     float[] recoveredValue171 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u00B6_;
                     this.spr_u222F__u2120_((float[])(recoveredValue171), (int)(2), (int)(arg0));
                     int recoveredValue172 = arg0;
                     int recoveredValue173 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_;
                     int recoveredValue174 = (recoveredValue173 + 1);
                     float[] recoveredValue175 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u203C_;
                     int recoveredValue176 = recoveredValue175.length;
                     int recoveredValue177 = (recoveredValue174 % recoveredValue176);
                     ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_ = recoveredValue177;
                     boolean recoveredValue178 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2021_;
                     if ((recoveredValue178 ? 1 : 0) != 0) {
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2021_ = ((0 & 1) != 0);
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2046_ = 0.0F;
                        float[] recoveredValue179 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u203C_;
                        int recoveredValue180 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_;
                        float recoveredValue181 = recoveredValue179[recoveredValue180];
                        float recoveredValue182 = recoveredValue181;
                        int recoveredValue183 = (int)(recoveredValue172);
                        float recoveredValue184 = (float)(recoveredValue170);
                        float recoveredValue185 = (float)(recoveredValue120);
                        float recoveredValue186 = (float)(recoveredValue182);
                        com.spire.presentation.packages.sprxyda recoveredValue187 = (com.spire.presentation.packages.sprxyda)(this);
                        recoveredValue112 = recoveredValue183;
                        recoveredValue113 = recoveredValue184;
                        recoveredValue114 = recoveredValue185;
                        recoveredValue115 = recoveredValue186;
                        recoveredValue116 = recoveredValue187;
                        continue looprecoveredValue117;
                     } else {
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2021_ = ((1 & 1) != 0);
                        ((com.spire.presentation.packages.sprxyda)(this)).spr_u2046_ = 0.0F;
                        float[] recoveredValue188 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u203C_;
                        int recoveredValue189 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201D_;
                        float recoveredValue190 = recoveredValue188[recoveredValue189];
                        float recoveredValue191 = recoveredValue190;
                        int recoveredValue192 = (int)(recoveredValue172);
                        float recoveredValue193 = (float)(recoveredValue170);
                        float recoveredValue194 = (float)(recoveredValue120);
                        float recoveredValue195 = (float)(recoveredValue191);
                        com.spire.presentation.packages.sprxyda recoveredValue196 = (com.spire.presentation.packages.sprxyda)(this);
                        recoveredValue112 = recoveredValue192;
                        recoveredValue113 = recoveredValue193;
                        recoveredValue114 = recoveredValue194;
                        recoveredValue115 = recoveredValue195;
                        recoveredValue116 = recoveredValue196;
                        continue looprecoveredValue117;
                     }
                  }
               }
            }
         }
      } else {
         return;
      }
   }

   private void spr_u2591__u2121_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprxyda)(this)).spr_uFE3B_;
         if (recoveredValue2 >= recoveredValue4) {
            ((com.spire.presentation.packages.sprxyda)(this)).spr_uFE3B_ = 0;
            return;
         } else {
            float[] recoveredValue5 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2026_;
            int recoveredValue6 = (recoveredValue1 + 1);
            float[] recoveredValue7 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2026_;
            float recoveredValue8 = recoveredValue7[recoveredValue1];
            int recoveredValue9 = (int)(recoveredValue8);
            this.spr_uFE3B__u2121_((float[])(recoveredValue5), (int)(recoveredValue6), (int)(recoveredValue9));
            float[] recoveredValue10 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u2026_;
            float recoveredValue11 = recoveredValue10[recoveredValue1];
            int recoveredValue12 = (int)(recoveredValue11);
            int recoveredValue13 = (recoveredValue12 - 1);
            int recoveredValue14 = (recoveredValue1 + recoveredValue13);
            int recoveredValue15 = recoveredValue14;
            int recoveredValue16 = (int)(recoveredValue15);
            int recoveredValue17 = (int)(recoveredValue14);
            recoveredValue1 = recoveredValue16;
            recoveredValue2 = recoveredValue17;
            continue looprecoveredValue3;
         }
      }
   }


   private void spr_u222F__u2120_(float[] arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg1 + arg2);
      int recoveredValue1 = (recoveredValue0 - 4);
      float recoveredValue2 = arg0[recoveredValue1];
      float recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (arg1 + arg2);
      int recoveredValue5 = (recoveredValue4 - 3);
      float recoveredValue6 = arg0[recoveredValue5];
      float recoveredValue7 = recoveredValue6;
      boolean recoveredValue8 = this.spr_u2021_;
      if ((recoveredValue8 ? 1 : 0) == 0) {
         this.spr_u00A7_ = ((0 & 1) != 0);
         this.spr_u2122_ = ((1 & 1) != 0);
         this.spr_u2018_ = recoveredValue3;
         this.spr_u00A9_ = recoveredValue7;
         return;
      } else {
         boolean recoveredValue9 = this.spr_u00A7_;
         if ((recoveredValue9 ? 1 : 0) == 0) {
            boolean recoveredValue10 = this.spr_u2122_;
            if ((recoveredValue10 ? 1 : 0) == 0) {
               this.spr_uFE3B__u2121_((float[])(arg0), (int)(arg1), (int)(arg2));
               this.spr_u2018_ = recoveredValue3;
               this.spr_u00A9_ = recoveredValue7;
               return;
            } else {
               com.spire.presentation.packages.sprjea recoveredValue11 = this.spr_u201C_;
               float recoveredValue12 = this.spr_u2018_;
               float recoveredValue13 = this.spr_u00A9_;
               ((com.spire.presentation.packages.sprjea)(recoveredValue11)).spr_u250F__u2013_((float)(recoveredValue12), (float)(recoveredValue13));
               this.spr_u2122_ = ((0 & 1) != 0);
               this.spr_uFE3B__u2121_((float[])(arg0), (int)(arg1), (int)(arg2));
               this.spr_u2018_ = recoveredValue3;
               this.spr_u00A9_ = recoveredValue7;
               return;
            }
         } else {
            float[] recoveredValue14 = this.spr_u2026_;
            int recoveredValue15 = this.spr_uFE3B_;
            int recoveredValue16 = (arg2 - 2);
            float[] recoveredValue17 = com.spire.presentation.packages.sprxqda.spr_u253B__u2121_((float[])(recoveredValue14), (int)(recoveredValue15), (int)(recoveredValue16));
            this.spr_u2026_ = recoveredValue17;
            float[] recoveredValue18 = this.spr_u2026_;
            int recoveredValue19 = this.spr_uFE3B_;
            int recoveredValue20 = (recoveredValue19 + 1);
            this.spr_uFE3B_ = recoveredValue20;
            float recoveredValue21 = (float)(arg2);
            recoveredValue18[recoveredValue19] = recoveredValue21;
            float[] recoveredValue22 = this.spr_u2026_;
            int recoveredValue23 = this.spr_uFE3B_;
            int recoveredValue24 = (arg2 - 2);
            java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(recoveredValue22), (int)(recoveredValue23), (int)(recoveredValue24));
            int recoveredValue25 = this.spr_uFE3B_;
            int recoveredValue26 = (arg2 - 2);
            int recoveredValue27 = (recoveredValue25 + recoveredValue26);
            this.spr_uFE3B_ = recoveredValue27;
            this.spr_u2591__u2121_();
            this.spr_u2018_ = recoveredValue3;
            this.spr_u00A9_ = recoveredValue7;
            return;
         }
      }
   }

   private static boolean spr_u2449__u2121_(float[] arg0, int arg1) {
      int recoveredValue0 = 2;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(2);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg1) {
            return ((1 & 1) != 0);
         } else {
            float recoveredValue4 = arg0[recoveredValue1];
            int recoveredValue5 = (recoveredValue1 - 2);
            float recoveredValue6 = arg0[recoveredValue5];
            int recoveredValue7 = (recoveredValue4 > recoveredValue6 ? 1 : recoveredValue4 == recoveredValue6 ? 0 : -1);
            if (recoveredValue7 == 0) {
               int recoveredValue8 = recoveredValue1 + (1);
               int recoveredValue9 = (int)(recoveredValue8);
               int recoveredValue10 = (int)(recoveredValue8);
               recoveredValue1 = recoveredValue9;
               recoveredValue2 = recoveredValue10;
               continue looprecoveredValue3;
            } else {
               return ((0 & 1) != 0);
            }
         }
      }
   }

   private void spr_uFE3B__u2121_(float[] arg0, int arg1, int arg2) {
      switch (arg2) {
         case 4: {
         com.spire.presentation.packages.sprxyda recoveredValue0 = (com.spire.presentation.packages.sprxyda)(this);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprxyda recoveredValue2 = (com.spire.presentation.packages.sprxyda)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               com.spire.presentation.packages.sprjea recoveredValue3 = ((com.spire.presentation.packages.sprxyda)(recoveredValue0)).spr_u201C_;
               float recoveredValue4 = arg0[arg1];
               int recoveredValue5 = (arg1 + 1);
               float recoveredValue6 = arg0[recoveredValue5];
               ((com.spire.presentation.packages.sprjea)(recoveredValue3)).spr_u2243__u00A9_((float)(recoveredValue4), (float)(recoveredValue6));
               return;
            }
         }
         }
         case 5: case 7: default: {
         return;
         }
         case 6: {
         com.spire.presentation.packages.sprjea recoveredValue7 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201C_;
         int recoveredValue8 = (arg1 + 0);
         float recoveredValue9 = arg0[recoveredValue8];
         int recoveredValue10 = (arg1 + 1);
         float recoveredValue11 = arg0[recoveredValue10];
         int recoveredValue12 = (arg1 + 2);
         float recoveredValue13 = arg0[recoveredValue12];
         int recoveredValue14 = (arg1 + 3);
         float recoveredValue15 = arg0[recoveredValue14];
         ((com.spire.presentation.packages.sprjea)(recoveredValue7)).spr_u257D__u2018_((float)(recoveredValue9), (float)(recoveredValue11), (float)(recoveredValue13), (float)(recoveredValue15));
         return;
         }
         case 8: {
         com.spire.presentation.packages.sprjea recoveredValue16 = ((com.spire.presentation.packages.sprxyda)(this)).spr_u201C_;
         int recoveredValue17 = (arg1 + 0);
         float recoveredValue18 = arg0[recoveredValue17];
         int recoveredValue19 = (arg1 + 1);
         float recoveredValue20 = arg0[recoveredValue19];
         int recoveredValue21 = (arg1 + 2);
         float recoveredValue22 = arg0[recoveredValue21];
         int recoveredValue23 = (arg1 + 3);
         float recoveredValue24 = arg0[recoveredValue23];
         int recoveredValue25 = (arg1 + 4);
         float recoveredValue26 = arg0[recoveredValue25];
         int recoveredValue27 = (arg1 + 5);
         float recoveredValue28 = arg0[recoveredValue27];
         ((com.spire.presentation.packages.sprjea)(recoveredValue16)).spr_u21C6__u2019_((float)(recoveredValue18), (float)(recoveredValue20), (float)(recoveredValue22), (float)(recoveredValue24), (float)(recoveredValue26), (float)(recoveredValue28));
         return;
         }
      }
   }
}
