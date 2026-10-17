package com.spire.presentation.packages;

@sprtea
public class sprqgp {
   public static final int spr_u2030_ = 64;
   public static final int spr_uFE3C_ = 1;
   private float spr_u2023_;
   public static final int spr_u2013_ = 2;
   private float spr_uFEFF__u2014_;
   public static final int spr_u00AC_ = 6;
   private static final int spr_uFE3B_ = 4;
   private float spr_u203B_;
   public static final int spr_u00A7_ = 0;
   private static final int spr_u2046_ = 0;
   private static int[] spr_u2122_;
   public static final int spr_u2021_ = 32;
   private float spr_u2022_;
   private static final int spr_u00AE_ = 1;
   private float spr_u00A9_;
   private float spr_u2019_;
   private int spr_u00B6_;
   public static final int spr_u201C_ = 8;
   public static final int spr_u2018_ = 4;
   public static final int spr_u2020_ = 24;
   private int spr_u2026_;
   private static final int spr_u203C_ = 2;
   private static final int spr_u201D_ = -1;
   public static final int spr_u2031_ = 16;

   public void spr_u252F__u00A9_/* $VF was: spr┯© */(float f, float f1) {
      switch (this.spr_u00B6_) {
         case 0:

            this.spr_u2022_ = f;
            this.spr_u00A9_ = f1;
            if (f != 0.0F || f1 != 0.0F) {
               this.spr_u2026_ = this.spr_u00B6_ = 1;
            }

            return;
         case 1:
            this.spr_u2022_ += f;
            this.spr_u00A9_ += f1;
            if (this.spr_u2022_ == 0.0F && this.spr_u00A9_ == 0.0F) {
               this.spr_u00B6_ = 0;
               this.spr_u2026_ = 0;
            }

            return;
         case 2:
            this.spr_u2022_ = f * this.spr_u203B_;
            this.spr_u00A9_ = f1 * this.spr_u2023_;
            if (this.spr_u2022_ != 0.0 || this.spr_u00A9_ != 0.0) {
               this.spr_u00B6_ = 3;
               this.spr_u2026_ |= 1;
            }

            return;
         case 3:
            this.spr_u2022_ = f * this.spr_u203B_ + this.spr_u2022_;
            this.spr_u00A9_ = f1 * this.spr_u2023_ + this.spr_u00A9_;
            if (this.spr_u2022_ == 0.0 && this.spr_u00A9_ == 0.0) {
               this.spr_u00B6_ = 2;
               if (this.spr_u2026_ != -1) {
                  this.spr_u2026_--;
               }
            }

            return;
         case 4:
            this.spr_u2022_ = f1 * this.spr_uFEFF__u2014_;
            this.spr_u00A9_ = f * this.spr_u2019_;
            if (this.spr_u2022_ != 0.0 || this.spr_u00A9_ != 0.0) {
               this.spr_u00B6_ = 5;
               this.spr_u2026_ |= 1;
            }

            return;
         case 5:
            this.spr_u2022_ = f1 * this.spr_uFEFF__u2014_ + this.spr_u2022_;
            this.spr_u00A9_ = f * this.spr_u2019_ + this.spr_u00A9_;
            if (this.spr_u2022_ == 0.0 && this.spr_u00A9_ == 0.0) {
               this.spr_u00B6_ = 4;
               if (this.spr_u2026_ != -1) {
                  this.spr_u2026_--;
               }
            }

            return;
         case 6:
            this.spr_u2022_ = f * this.spr_u203B_ + f1 * this.spr_uFEFF__u2014_;
            this.spr_u00A9_ = f * this.spr_u2019_ + f1 * this.spr_u2023_;
            if (this.spr_u2022_ != 0.0 || this.spr_u00A9_ != 0.0) {
               this.spr_u00B6_ = 7;
               this.spr_u2026_ |= 1;
            }

            return;
         case 7:
            this.spr_u2022_ = f * this.spr_u203B_ + f1 * this.spr_uFEFF__u2014_ + this.spr_u2022_;
            this.spr_u00A9_ = f * this.spr_u2019_ + f1 * this.spr_u2023_ + this.spr_u00A9_;
            if (this.spr_u2022_ == 0.0 && this.spr_u00A9_ == 0.0) {
               this.spr_u00B6_ = 6;
               if (this.spr_u2026_ != -1) {
                  this.spr_u2026_--;
               }
            }

            return;
         default:
            spr_u2543__u2520_/* $VF was: spr╃┠ */();
      }
   }

      public static boolean spr_u252D__u2520_(com.spire.presentation.packages.sprqgp arg0, com.spire.presentation.packages.sprqgp arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprqgp.spr_u2509__u2520_((com.spire.presentation.packages.sprqgp)(arg0), (com.spire.presentation.packages.sprqgp)(arg1));
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   public static sprqgp spr_u253E__u2527_/* $VF was: spr┾┧ */(sprgeja sprgeja, sprsuja[] asprsuja) {
      if (asprsuja == null) {
         throw new NullPointerException(sprmvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("%W5t V H-A-K&V I"));
      }

      if (asprsuja.length != 3) {
         throw new IllegalArgumentException(sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("|<^<@1I1C:^<A}\\2E3X.\f<^/M$\f.D2Y1H}O2B)M4B}\u001f}\\2E3X.\u0002"));
      }

      sprsuja sprsujaxxx = asprsuja[0];
      sprsuja sprsujax = asprsuja[1];
      sprsuja sprsujaxx;
      sprsuja sprsujaxxx__local131_15 = sprsujaxx = asprsuja[2];
      float f = (sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprsujaxxx__local131_15.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) / sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      float f1 = (sprsujax.spr_u3181_() - sprsujaxxx__local131_15.spr_u3181_()) / sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      float f2 = (sprsujaxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprsujaxxx__local131_15.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) / sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      float f3 = (sprsujaxxx__local131_15.spr_u3181_() - sprsujaxxx__local131_15.spr_u3181_()) / sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      float f4 = sprsujaxxx__local131_15.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - (f * sprgeja.spr_u2580__u2509_/* $VF was: spr▀┉ */() + f2 * sprgeja.spr_u250E__u250A_/* $VF was: spr┎┊ */());
      float f5 = sprsujaxxx__local131_15.spr_u3181_() - (f1 * sprgeja.spr_u2580__u2509_/* $VF was: spr▀┉ */() + f3 * sprgeja.spr_u250E__u250A_/* $VF was: spr┎┊ */());
      return new sprqgp(f, f1, f2, f3, f4, f5);
   }

   @sprtea
   public sprsuja spr_u2587__u2527_/* $VF was: spr▇┧ */(float f) {
      double d0;
      float f5;
      double d1 = Math.cos(d0 = (f5 = f % 360.0F) * Math.PI / 180.0);
      double d2 = Math.sin(d0);
      float f1 = 168.0F;
      float f2 = 115.25F;
      float f3 = (int)Math.max(Math.abs(f1 * d1 - f2 * d2), Math.abs(f1 * d1 + f2 * d2));
      float f4 = (int)Math.max(Math.abs(f1 * d2 - f2 * d1), Math.abs(f1 * d2 + f2 * d1));
      return new sprsuja((f3 - f1) / 2.0F, (f4 - f2) / 2.0F);
   }

   public void spr_u2545__u2527_/* $VF was: spr╅┧ */(float f, float f1, int i) {
      if (i == 0) {
         this.spr_u2539__u2520_/* $VF was: spr┹┠ */(f, f1);
      } else {
         if (this.spr_u00B6_ == 1 || this.spr_u00B6_ == 0) {
            this.spr_u00B6_ |= 2;
         }

         sprqgp sprqgp;
         label25: {
            if ((this.spr_u00B6_ & 4) != 0) {
               this.spr_uFEFF__u2014_ *= f;
               this.spr_u2019_ *= f1;
               if ((this.spr_u00B6_ & 2) != 0) {
                  sprqgp = this;
                  this.spr_u203B_ *= f;
                  this.spr_u2023_ *= f1;
                  break label25;
               }
            } else {
               this.spr_u203B_ *= f;
               this.spr_u2023_ *= f1;
            }

            sprqgp = this;
         }

         if ((sprqgp.spr_u00B6_ & 1) != 0) {
            this.spr_u2022_ *= f;
            this.spr_u00A9_ *= f1;
         }

         this.spr_u2026_ = -1;
      }
   }

   public void spr_u252C__u2527_/* $VF was: spr┬┧ */(sprsuja[] asprsuja, int i, int j) {
      int k;
      if ((k = i + j) > asprsuja.length) {
         k = asprsuja.length;
      }

      int l;
      for (int i1 = l = i; i1 < k; i1 = l) {
         int j1 = l;
         sprsuja sprsuja = this.spr_u2513__u2518_/* $VF was: spr┓┘ */(asprsuja[l]);
         l++;
         asprsuja[j1] = sprsuja;
      }
   }

   public float spr_u2578__u2520_/* $VF was: spr╸┠ */() {
      return this.spr_uFEFF__u2014_;
   }

   public void spr_u2544__u2520_/* $VF was: spr╄┠ */(sprqgp sprqgp, int i) {
      if (i == 0) {
         this.spr_u2551__u2527_/* $VF was: spr║┧ */(sprqgp);
      } else {
         int j = this.spr_u00B6_;
         int k = sprqgp.spr_u00B6_;
         switch (sprqgp.spr_u00B6_) {
            case 0:
               return;
            case 1:
               switch (j) {
                  case 0:
                  case 2:
                  case 4:
                  case 6:

                     this.spr_u2022_ = sprqgp.spr_u2022_;
                     this.spr_u00A9_ = sprqgp.spr_u00A9_;
                     this.spr_u00B6_ = j | 1;
                     this.spr_u2026_ |= 1;
                     return;
                  case 1:
                  case 3:
                  case 5:
                  case 7:
                     this.spr_u2022_ = this.spr_u2022_ + sprqgp.spr_u2022_;
                     this.spr_u00A9_ = this.spr_u00A9_ + sprqgp.spr_u00A9_;
                     return;
                  default:
                     return;
               }
            case 2:
               if (j == 1 || j == 0) {
                  this.spr_u00B6_ = j | 2;
               }

               float f13;
               float f16;
               int l;
               label71: {
                  f13 = sprqgp.spr_u203B_;
                  f16 = sprqgp.spr_u2023_;
                  if ((j & 4) != 0) {
                     this.spr_uFEFF__u2014_ *= f13;
                     this.spr_u2019_ *= f16;
                     if ((j & 2) != 0) {
                        l = j;
                        this.spr_u203B_ *= f13;
                        this.spr_u2023_ *= f16;
                        break label71;
                     }
                  } else {
                     this.spr_u203B_ *= f13;
                     this.spr_u2023_ *= f16;
                  }

                  l = j;
               }

               if ((l & 1) != 0) {
                  this.spr_u2022_ *= f13;
                  this.spr_u00A9_ *= f16;
               }

               this.spr_u2026_ = -1;
               return;
            case 3:
            default:
               float f2 = sprqgp.spr_u203B_;
               float f14 = sprqgp.spr_uFEFF__u2014_;
               float f6 = sprqgp.spr_u2022_;
               float f15 = sprqgp.spr_u2019_;
               float f5 = sprqgp.spr_u2023_;
               float f7 = sprqgp.spr_u00A9_;
               if ((j & 1) != 0) {
                  float f8 = this.spr_u2022_;
                  float f1 = this.spr_u00A9_;
                  f6 = f6 + f8 * f2 + f1 * f14;
                  f7 = f7 + f8 * f15 + f1 * f5;
               }

               sprqgp sprqgpx;
               switch (j) {
                  case 0:
                  case 1:

                     this.spr_u2022_ = f6;
                     this.spr_u00A9_ = f7;
                     this.spr_u203B_ = f2;
                     this.spr_u2019_ = f15;
                     this.spr_uFEFF__u2014_ = f14;
                     this.spr_u2023_ = f5;
                     this.spr_u00B6_ = j | k;
                     this.spr_u2026_ = -1;
                     return;
                  case 2:
                  case 3:
                     sprqgpx = this;
                     this.spr_u2022_ = f6;
                     this.spr_u00A9_ = f7;
                     float f11 = this.spr_u203B_;
                     this.spr_u203B_ *= f2;
                     this.spr_u2019_ = f11 * f15;
                     f11 = this.spr_u2023_;
                     this.spr_uFEFF__u2014_ = this.spr_u2023_ * f14;
                     this.spr_u2023_ = f11 * f5;
                     break;
                  case 4:
                  case 5:
                     sprqgpx = this;
                     this.spr_u2022_ = f6;
                     this.spr_u00A9_ = f7;
                     float f10 = this.spr_u2019_;
                     this.spr_u203B_ = this.spr_u2019_ * f14;
                     this.spr_u2019_ = f10 * f5;
                     f10 = this.spr_uFEFF__u2014_;
                     this.spr_uFEFF__u2014_ *= f2;
                     this.spr_u2023_ = f10 * f15;
                     break;
                  case 6:
                  case 7:
                     sprqgpx = this;
                     this.spr_u2022_ = f6;
                     this.spr_u00A9_ = f7;
                     float f9 = this.spr_u203B_;
                     float f12 = this.spr_u2019_;
                     this.spr_u203B_ = f9 * f2 + f12 * f14;
                     this.spr_u2019_ = f9 * f15 + f12 * f5;
                     f9 = this.spr_uFEFF__u2014_;
                     f12 = this.spr_u2023_;
                     this.spr_uFEFF__u2014_ = f9 * f2 + f12 * f14;
                     this.spr_u2023_ = f9 * f15 + f12 * f5;
                     break;
                  default:
                     spr_u2543__u2520_/* $VF was: spr╃┠ */();
                     sprqgpx = this;
               }

               sprqgpx.spr_u2582__u2527_/* $VF was: spr▂┧ */();
               return;
            case 4:
               if (j == 5 || j == 4) {
                  j |= 2;
                  this.spr_u00B6_ = j ^ 4;
               }

               if (j == 1 || j == 0 || j == 3 || j == 2) {
                  this.spr_u00B6_ = j ^ 4;
               }

               float f3 = sprqgp.spr_uFEFF__u2014_;
               float f4 = sprqgp.spr_u2019_;
               float f = this.spr_u203B_;
               this.spr_u203B_ = this.spr_u2019_ * f3;
               this.spr_u2019_ = f * f4;
               f = this.spr_uFEFF__u2014_;
               this.spr_uFEFF__u2014_ = this.spr_u2023_ * f3;
               this.spr_u2023_ = f * f4;
               f = this.spr_u2022_;
               this.spr_u2022_ = this.spr_u00A9_ * f3;
               this.spr_u00A9_ = f * f4;
               this.spr_u2026_ = -1;
         }
      }
   }

   public sprqgp spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprqgp sprqgp = new sprqgp();
      sprqgp.spr_u203B_ = this.spr_u203B_;
      sprqgp.spr_u2019_ = this.spr_u2019_;
      sprqgp.spr_uFEFF__u2014_ = this.spr_uFEFF__u2014_;
      sprqgp.spr_u2023_ = this.spr_u2023_;
      sprqgp.spr_u2022_ = this.spr_u2022_;
      sprqgp.spr_u00A9_ = this.spr_u00A9_;
      sprqgp.spr_u00B6_ = this.spr_u00B6_;
      sprqgp.spr_u2026_ = this.spr_u2026_;
      return sprqgp;
   }

   @Override
   public String toString() {
      String s = sprmvz.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u0014<\ba_pYm\u0004:\u0016<\ba_rYm\u0004:\u0010<\ba_tY");
      Object[] aobject = new Object[6];
      boolean flag = true;
      aobject[0] = this.spr_u203B_;
      aobject[1] = this.spr_u2019_;
      aobject[2] = this.spr_uFEFF__u2014_;
      aobject[3] = this.spr_u2023_;
      aobject[4] = this.spr_u2022_;
      aobject[5] = this.spr_u00A9_;
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }

   public void spr_u2444__u2520_/* $VF was: spr⑄┠ */(float f, float f1, int i) {
      if (i == 0) {
         this.spr_u252F__u00A9_/* $VF was: spr┯© */(f, f1);
      } else {
         switch (this.spr_u00B6_) {
            case 0:
            case 2:
            case 4:
            case 6:

               this.spr_u2022_ = f;
               this.spr_u00A9_ = f1;
               this.spr_u00B6_ |= 1;
               this.spr_u2026_ |= 1;
               return;
            case 1:
            case 3:
            case 5:
            case 7:
               this.spr_u2022_ += f;
               this.spr_u00A9_ += f1;
               return;
         }
      }
   }

   public static sprqgp spr_u322E__u20DE__u2517_/* $VF was: spr㈮⃞┗ */(sprfqja sprfqja) {
      return sprsro.spr_u322E__u20DE__u2517_/* $VF was: spr㈮⃞┗ */(sprfqja);
   }

   public void spr_u25D0__u2527_/* $VF was: spr◐┧ */(float f) {
      this.spr_u2022_ = f;
   }

   public void spr_u2525__u2515_/* $VF was: spr┥┕ */(sprsuja[] asprsuja) {
      this.spr_u252C__u2527_/* $VF was: spr┬┧ */(asprsuja, 0, asprsuja.length);
   }

      public static boolean spr_u2509__u2520_(com.spire.presentation.packages.sprqgp arg0, com.spire.presentation.packages.sprqgp arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(arg0), (java.lang.Object)(arg1));
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         return ((1 & 1) != 0);
      }
      boolean recoveredValue1 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(null), (java.lang.Object)(arg0));
      if (!((recoveredValue1 ? 1 : 0) == 0)) {
         return ((0 & 1) != 0);
      }
      boolean recoveredValue2 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(null), (java.lang.Object)(arg1));
      if (!((recoveredValue2 ? 1 : 0) == 0)) {
         return ((0 & 1) != 0);
      }
      float recoveredValue3 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u203B_;
      float recoveredValue4 = ((com.spire.presentation.packages.sprqgp)(arg1)).spr_u203B_;
      int recoveredValue5 = (recoveredValue3 > recoveredValue4 ? 1 : recoveredValue3 == recoveredValue4 ? 0 : -1);
      if (recoveredValue5 != 0) {
         return ((0 & 1) != 0);
      } else {
         float recoveredValue6 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u2019_;
         float recoveredValue7 = ((com.spire.presentation.packages.sprqgp)(arg1)).spr_u2019_;
         int recoveredValue8 = (recoveredValue6 > recoveredValue7 ? 1 : recoveredValue6 == recoveredValue7 ? 0 : -1);
         if (recoveredValue8 != 0) {
            return ((0 & 1) != 0);
         } else {
            float recoveredValue9 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_uFEFF__u2014_;
            float recoveredValue10 = ((com.spire.presentation.packages.sprqgp)(arg1)).spr_uFEFF__u2014_;
            int recoveredValue11 = (recoveredValue9 > recoveredValue10 ? 1 : recoveredValue9 == recoveredValue10 ? 0 : -1);
            if (recoveredValue11 != 0) {
               return ((0 & 1) != 0);
            } else {
               float recoveredValue12 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u2023_;
               float recoveredValue13 = ((com.spire.presentation.packages.sprqgp)(arg1)).spr_u2023_;
               int recoveredValue14 = (recoveredValue12 > recoveredValue13 ? 1 : recoveredValue12 == recoveredValue13 ? 0 : -1);
               if (recoveredValue14 != 0) {
                  return ((0 & 1) != 0);
               } else {
                  float recoveredValue15 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u2022_;
                  float recoveredValue16 = ((com.spire.presentation.packages.sprqgp)(arg1)).spr_u2022_;
                  int recoveredValue17 = (recoveredValue15 > recoveredValue16 ? 1 : recoveredValue15 == recoveredValue16 ? 0 : -1);
                  if (recoveredValue17 != 0) {
                     return ((0 & 1) != 0);
                  } else {
                     float recoveredValue18 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u00A9_;
                     float recoveredValue19 = ((com.spire.presentation.packages.sprqgp)(arg1)).spr_u00A9_;
                     int recoveredValue20 = (recoveredValue18 > recoveredValue19 ? 1 : recoveredValue18 == recoveredValue19 ? 0 : -1);
                     if (!(recoveredValue20 != 0)) {
                        return ((1 & 1) != 0);
                     }
                     return ((0 & 1) != 0);
                  }
               }
            }
         }
      }
   }


   public void spr_uFE34__u2520_/* $VF was: spr︴┠ */(float f) {
      if (f != 0.0F) {
         if (f == 90.0F || f == -270.0F) {
            this.spr_u2590__u2527_/* $VF was: spr▐┧ */();
         } else if (f == -90.0F || f == 270.0F) {
            this.spr_u222C__u2520_/* $VF was: spr∬┠ */();
         } else if (f != 180.0F && f != -180.0F) {
            double d0;
            double d1 = sprrgga.spr_u2023__u203B__uFEFF__u2014_/* $VF was: spr‣※﻿— */(d0 = spryxp.spr_u2594__u2523_/* $VF was: spr▔┣ */(f));
            double d2;
            if ((d2 = sprrgga.spr_u2513__u2042__uFEFF__u2014_/* $VF was: spr┓⁂﻿— */(d0)) != 1.0) {
               float f1 = this.spr_u203B_;
               float f2 = this.spr_uFEFF__u2014_;
               this.spr_u203B_ = (float)(d2 * f1 + d1 * f2);
               this.spr_uFEFF__u2014_ = (float)(-d1 * f1 + d2 * f2);
               f1 = this.spr_u2019_;
               f2 = this.spr_u2023_;
               this.spr_u2019_ = (float)(d2 * f1 + d1 * f2);
               this.spr_u2023_ = (float)(-d1 * f1 + d2 * f2);
               this.spr_u2582__u2527_/* $VF was: spr▂┧ */();
            }
         } else {
            this.spr_u2517__u2520_/* $VF was: spr┗┠ */();
         }
      }
   }

      public static com.spire.presentation.packages.sprqgp spr_u2508__u2520_(com.spire.presentation.packages.sprgeja arg0, com.spire.presentation.packages.sprgeja arg1) {
      com.spire.presentation.packages.sprqgp recoveredValue1 = new com.spire.presentation.packages.sprqgp();
      com.spire.presentation.packages.sprqgp recoveredValue2 = recoveredValue1;
      float recoveredValue3 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue4 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u222B__u00AC_();
      float recoveredValue5 = (recoveredValue4 / 2.0F);
      float recoveredValue6 = (recoveredValue3 + recoveredValue5);
      float recoveredValue7 = recoveredValue6;
      float recoveredValue8 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u3181_();
      float recoveredValue9 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u2525__uFEFF__u2014_();
      float recoveredValue10 = (recoveredValue9 / 2.0F);
      float recoveredValue11 = (recoveredValue8 + recoveredValue10);
      float recoveredValue12 = recoveredValue11;
      float recoveredValue13 = -(recoveredValue7);
      float recoveredValue14 = -(recoveredValue12);
      ((com.spire.presentation.packages.sprqgp)(recoveredValue2)).spr_u252F__u00A9_((float)(recoveredValue13), (float)(recoveredValue14));
      float recoveredValue15 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u222B__u00AC_();
      float recoveredValue16 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u222B__u00AC_();
      float recoveredValue17 = (recoveredValue15 / recoveredValue16);
      float recoveredValue18 = recoveredValue17;
      float recoveredValue19 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2525__uFEFF__u2014_();
      float recoveredValue20 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u2525__uFEFF__u2014_();
      float recoveredValue21 = (recoveredValue19 / recoveredValue20);
      float recoveredValue22 = recoveredValue21;
      ((com.spire.presentation.packages.sprqgp)(recoveredValue2)).spr_u2545__u2527_((float)(recoveredValue18), (float)(recoveredValue22), (int)(1));
      float recoveredValue23 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue24 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u222B__u00AC_();
      float recoveredValue25 = (recoveredValue24 / 2.0F);
      float recoveredValue26 = (recoveredValue23 + recoveredValue25);
      float recoveredValue27 = recoveredValue26;
      float recoveredValue28 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u3181_();
      float recoveredValue29 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2525__uFEFF__u2014_();
      float recoveredValue30 = (recoveredValue29 / 2.0F);
      float recoveredValue31 = (recoveredValue28 + recoveredValue30);
      float recoveredValue32 = recoveredValue31;
      ((com.spire.presentation.packages.sprqgp)(recoveredValue2)).spr_u2444__u2520_((float)(recoveredValue27), (float)(recoveredValue32), (int)(1));
      return (com.spire.presentation.packages.sprqgp)(recoveredValue2);
   }


   public double spr_u2538__u2527_/* $VF was: spr┸┧ */() {
      return this.spr_u203B_ * this.spr_u2023_ - this.spr_uFEFF__u2014_ * this.spr_u2019_;
   }

   public void spr_u2539__u2520_/* $VF was: spr┹┠ */(float f, float f1) {
      int i = this.spr_u00B6_;
      if ((this.spr_u00B6_ & 2) != 0) {
         this.spr_u203B_ *= f;
         this.spr_u2023_ *= f1;
      }

      switch (i) {
         case 0:
         case 1:

            this.spr_u203B_ = f;
            this.spr_u2023_ = f1;
            if (f != 1.0F || f1 != 1.0F) {
               this.spr_u00B6_ = i | 2;
               this.spr_u2026_ = -1;
            }

            return;
         case 2:
         case 3:
            if (this.spr_u203B_ == 1.0F && this.spr_u2023_ == 1.0F) {
               int j;
               int k = j = i & 1;
               this.spr_u00B6_ = j;
               this.spr_u2026_ = k == 0 ? 0 : 1;
               return;
            }

            this.spr_u2026_ = -1;
            return;
         case 4:
         case 5:
         case 6:
         case 7:
            this.spr_uFEFF__u2014_ *= f1;
            this.spr_u2019_ *= f;
            if (this.spr_uFEFF__u2014_ == 0.0F && this.spr_u2019_ == 0.0F) {
               i &= 1;
               sprqgp sprqgp;
               if (this.spr_u203B_ == 1.0F && this.spr_u2023_ == 1.0F) {
                  this.spr_u2026_ = i == 0 ? 0 : 1;
                  sprqgp = this;
               } else {
                  i |= 2;
                  sprqgp = this;
                  this.spr_u2026_ = -1;
               }

               sprqgp.spr_u00B6_ = i;
            }

            return;
         default:
            spr_u2543__u2520_/* $VF was: spr╃┠ */();
      }
   }

   public float spr_u254B__u2527_/* $VF was: spr╋┧ */() {
      return this.spr_u203B_;
   }

   public void spr_u2531__u2527_/* $VF was: spr┱┧ */(float f) {
      this.spr_uFEFF__u2014_ = f;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203B_ = this.spr_u2023_ = 1.0F;
      this.spr_u2019_ = this.spr_uFEFF__u2014_ = this.spr_u2022_ = this.spr_u00A9_ = 0.0F;
      this.spr_u00B6_ = 0;
      this.spr_u2026_ = 0;
   }

   public void spr_u2551__u2527_/* $VF was: spr║┧ */(sprqgp sprqgp) {
      int i = this.spr_u00B6_;
      int j = sprqgp.spr_u00B6_;
      if (i == 0) {
         this.spr_u203B_ = sprqgp.spr_u203B_;
         this.spr_u2023_ = sprqgp.spr_u2023_;
         this.spr_uFEFF__u2014_ = sprqgp.spr_uFEFF__u2014_;
         this.spr_u2019_ = sprqgp.spr_u2019_;
         this.spr_u2022_ = sprqgp.spr_u2022_;
         this.spr_u00A9_ = sprqgp.spr_u00A9_;
         this.spr_u00B6_ = j;
         this.spr_u2026_ = sprqgp.spr_u2026_;
      } else {
         switch (j) {
            case 0:
               return;
            case 1:
               this.spr_u252F__u00A9_/* $VF was: spr┯© */(sprqgp.spr_u2022_, sprqgp.spr_u00A9_);
               return;
            case 2:
               this.spr_u2539__u2520_/* $VF was: spr┹┠ */(sprqgp.spr_u203B_, sprqgp.spr_u2023_);
               return;
            case 3:
            default:
               break;
            case 4:
               switch (i) {
                  case 1:

                     this.spr_u203B_ = 0.0F;
                     this.spr_uFEFF__u2014_ = sprqgp.spr_uFEFF__u2014_;
                     this.spr_u2019_ = sprqgp.spr_u2019_;
                     this.spr_u2023_ = 0.0F;
                     this.spr_u00B6_ = 5;
                     this.spr_u2026_ = -1;
                     return;
                  case 2:
                  case 3:
                     this.spr_uFEFF__u2014_ = this.spr_u203B_ * sprqgp.spr_uFEFF__u2014_;
                     this.spr_u203B_ = 0.0F;
                     this.spr_u2019_ = this.spr_u2023_ * sprqgp.spr_u2019_;
                     this.spr_u2023_ = 0.0F;
                     this.spr_u00B6_ = i ^ 6;
                     this.spr_u2026_ = -1;
                     return;
                  case 4:
                  case 5:
                     this.spr_u203B_ = this.spr_uFEFF__u2014_ * sprqgp.spr_u2019_;
                     this.spr_uFEFF__u2014_ = 0.0F;
                     this.spr_u2023_ = this.spr_u2019_ * sprqgp.spr_uFEFF__u2014_;
                     this.spr_u2019_ = 0.0F;
                     this.spr_u00B6_ = i ^ 6;
                     this.spr_u2026_ = -1;
                     return;
                  case 6:
                  case 7:
                     float f3 = sprqgp.spr_uFEFF__u2014_;
                     float f4 = sprqgp.spr_u2019_;
                     float f = this.spr_u203B_;
                     this.spr_u203B_ = this.spr_uFEFF__u2014_ * f4;
                     this.spr_uFEFF__u2014_ = f * f3;
                     f = this.spr_u2019_;
                     this.spr_u2019_ = this.spr_u2023_ * f4;
                     this.spr_u2023_ = f * f3;
                     this.spr_u2026_ = -1;
                     return;
               }
         }

         float f2 = sprqgp.spr_u203B_;
         float f11 = sprqgp.spr_uFEFF__u2014_;
         float f6 = sprqgp.spr_u2022_;
         float f12 = sprqgp.spr_u2019_;
         float f5 = sprqgp.spr_u2023_;
         float f7 = sprqgp.spr_u00A9_;
         sprqgp sprqgpx;
         switch (i) {
            case 1:

               this.spr_u203B_ = f2;
               this.spr_uFEFF__u2014_ = f11;
               this.spr_u2022_ += f6;
               this.spr_u2019_ = f12;
               this.spr_u2023_ = f5;
               this.spr_u00A9_ += f7;
               this.spr_u00B6_ = j | 1;
               this.spr_u2026_ = -1;
               return;
            case 2:
            case 3:
               sprqgpx = this;
               float f10 = this.spr_u203B_;
               this.spr_u203B_ = f2 * f10;
               this.spr_uFEFF__u2014_ = f11 * f10;
               this.spr_u2022_ += f6 * f10;
               f10 = this.spr_u2023_;
               this.spr_u2019_ = f12 * f10;
               this.spr_u2023_ = f5 * f10;
               this.spr_u00A9_ += f7 * f10;
               break;
            case 4:
            case 5:
               sprqgpx = this;
               float f9 = this.spr_uFEFF__u2014_;
               this.spr_u203B_ = f12 * f9;
               this.spr_uFEFF__u2014_ = f5 * f9;
               this.spr_u2022_ += f7 * f9;
               f9 = this.spr_u2019_;
               this.spr_u2019_ = f2 * f9;
               this.spr_u2023_ = f11 * f9;
               this.spr_u00A9_ += f6 * f9;
               break;
            case 6:
            case 7:
               if (i == 6) {
                  this.spr_u00B6_ = i | j;
               }

               float f8 = this.spr_u203B_;
               float f1 = this.spr_uFEFF__u2014_;
               this.spr_u203B_ = f2 * f8 + f12 * f1;
               this.spr_uFEFF__u2014_ = f11 * f8 + f5 * f1;
               this.spr_u2022_ = this.spr_u2022_ + f6 * f8 + f7 * f1;
               f8 = this.spr_u2019_;
               f1 = this.spr_u2023_;
               this.spr_u2019_ = f2 * f8 + f12 * f1;
               this.spr_u2023_ = f11 * f8 + f5 * f1;
               this.spr_u00A9_ = this.spr_u00A9_ + f6 * f8 + f7 * f1;
               this.spr_u2026_ = -1;
               return;
            default:
               spr_u2543__u2520_/* $VF was: spr╃┠ */();
               sprqgpx = this;
         }

         sprqgpx.spr_u2582__u2527_/* $VF was: spr▂┧ */();
      }
   }

   public float spr_u2539__u2527_/* $VF was: spr┹┧ */() {
      return this.spr_u2023_;
   }

   public sprqgp spr_u215E__u2527_/* $VF was: spr⅞┧ */() {
      double d0;
      if ((d0 = this.spr_u2538__u2527_/* $VF was: spr┸┧ */()) == 0.0) {
         throw new IllegalStateException(sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eM3\u000b)\f4B+I/X}X/M3_;C/A"));
      }

      double d1 = this.spr_u2023_ / d0;
      double d2 = -this.spr_u2019_ / d0;
      double d3 = -this.spr_uFEFF__u2014_ / d0;
      double d4 = this.spr_u203B_ / d0;
      double d5 = (this.spr_uFEFF__u2014_ * this.spr_u00A9_ - this.spr_u2022_ * this.spr_u2023_) / d0;
      double d6 = (-this.spr_u203B_ * this.spr_u00A9_ + this.spr_u2019_ * this.spr_u2022_) / d0;
      return new sprqgp((float)d1, (float)d2, (float)d3, (float)d4, (float)d5, (float)d6);
   }

   public sprsuja spr_u2513__u2518_/* $VF was: spr┓┘ */(sprsuja sprsuja) {
      sprsuja sprsujax;
      sprsuja sprsujaxx = sprsujax = new sprsuja(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_());
      int i = this.spr_u00B6_;
      float f = sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      float f1 = sprsujaxx.spr_u3181_();
      switch (i) {
         case 1:
            return new sprsuja(f + this.spr_u2022_, f1 + this.spr_u00A9_);
         case 2:
            return new sprsuja(f * this.spr_u203B_, f1 * this.spr_u2023_);
         case 3:
            return new sprsuja(f * this.spr_u203B_ + this.spr_u2022_, f1 * this.spr_u2023_ + this.spr_u00A9_);
         case 4:
            return new sprsuja(f1 * this.spr_uFEFF__u2014_, f * this.spr_u2019_);
         case 5:
            return new sprsuja(f1 * this.spr_uFEFF__u2014_ + this.spr_u2022_, f * this.spr_u2019_ + this.spr_u00A9_);
         case 6:
            return new sprsuja(f * this.spr_u203B_ + f1 * this.spr_uFEFF__u2014_, f * this.spr_u2019_ + f1 * this.spr_u2023_);
         case 7:
            return new sprsuja(f * this.spr_u203B_ + f1 * this.spr_uFEFF__u2014_ + this.spr_u2022_, f * this.spr_u2019_ + f1 * this.spr_u2023_ + this.spr_u00A9_);
         default:
            spr_u2543__u2520_/* $VF was: spr╃┠ */();
         case 0:
            return sprsujax;
      }
   }

   public void spr_u252C__u2520_/* $VF was: spr┬┠ */(sprktp sprktp) {
      int i;
      for (int j = i = 0; j < sprktp.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = i) {
         sprktp.spr_u2513__u2521_/* $VF was: spr┓┡ */(i, this.spr_u2513__u2518_/* $VF was: spr┓┘ */(sprktp.spr_u2534_/* $VF was: spr┴ */(i++)));
      }
   }

      public static boolean spr_u2242__u2520_(com.spire.presentation.packages.sprqgp arg0, com.spire.presentation.packages.sprqgp arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprqgp.spr_u2509__u2520_((com.spire.presentation.packages.sprqgp)(arg0), (com.spire.presentation.packages.sprqgp)(arg1));
      return recoveredValue0;
   }


   public sprsuja[] spr_u250A__u2520_/* $VF was: spr┊┠ */(sprgeja sprgeja) {
      sprsuja[] asprsuja1 = new sprsuja[4];
      boolean flag = true;
      sprsuja[] asprsuja = asprsuja1;
      boolean flag1 = false;
      asprsuja[0] = new sprsuja(sprgeja.spr_u2580__u2509_/* $VF was: spr▀┉ */(), sprgeja.spr_u250E__u250A_/* $VF was: spr┎┊ */());
      asprsuja[1] = new sprsuja(sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */(), sprgeja.spr_u250E__u250A_/* $VF was: spr┎┊ */());
      asprsuja[2] = new sprsuja(sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */(), sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */());
      asprsuja[3] = new sprsuja(sprgeja.spr_u2580__u2509_/* $VF was: spr▀┉ */(), sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */());
      this.spr_u2525__u2515_/* $VF was: spr┥┕ */(asprsuja);
      return asprsuja;
   }

   public void spr_u250B__u2520_/* $VF was: spr┋┠ */(float f) {
      this.spr_u00A9_ = f;
   }

      public com.spire.presentation.packages.sprgeja spr_u25A4__u250C_(com.spire.presentation.packages.sprgeja arg0) {
      com.spire.presentation.packages.sprsuja recoveredValue3 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprgeja)(arg0)).spr_u2580__u2509_())), (float)((((com.spire.presentation.packages.sprgeja)(arg0)).spr_u250E__u250A_())));
      com.spire.presentation.packages.sprsuja recoveredValue4 = ((com.spire.presentation.packages.sprqgp)(this)).spr_u2513__u2518_((com.spire.presentation.packages.sprsuja)(recoveredValue3));
      com.spire.presentation.packages.sprsuja recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprsuja recoveredValue9 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprgeja)(arg0)).spr_u2109__u2513_())), (float)((((com.spire.presentation.packages.sprgeja)(arg0)).spr_u2518__u250A_())));
      com.spire.presentation.packages.sprsuja recoveredValue10 = ((com.spire.presentation.packages.sprqgp)(this)).spr_u2513__u2518_((com.spire.presentation.packages.sprsuja)(recoveredValue9));
      com.spire.presentation.packages.sprsuja recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprsuja[] recoveredValue12 = new com.spire.presentation.packages.sprsuja[2];
      ((java.lang.Object[])(recoveredValue12))[0] = recoveredValue5;
      ((java.lang.Object[])(recoveredValue12))[1] = recoveredValue11;
      com.spire.presentation.packages.sprgeja recoveredValue13 = com.spire.presentation.packages.sprzlp.spr_u25A4__u2527_((com.spire.presentation.packages.sprsuja[])(recoveredValue12));
      return (com.spire.presentation.packages.sprgeja)(recoveredValue13);
   }


   public void spr_u251E__u2527_/* $VF was: spr┞┧ */(float f) {
      this.spr_u2023_ = f;
   }

   public float[] spr_u2247__u00A9_/* $VF was: spr≇© */() {
      float[] afloat = new float[6];
      boolean flag = true;
      afloat[0] = this.spr_u203B_;
      afloat[1] = this.spr_u2019_;
      afloat[2] = this.spr_uFEFF__u2014_;
      afloat[3] = this.spr_u2023_;
      afloat[4] = this.spr_u2022_;
      afloat[5] = this.spr_u00A9_;
      return afloat;
   }

   public void spr_u2327__u2520_/* $VF was: spr⌧┠ */(float f, int i) {
      if (f != 0.0F) {
         if (i == 0) {
            this.spr_uFE34__u2520_/* $VF was: spr︴┠ */(f);
         } else if (f == 90.0F || f == -270.0F) {
            this.spr_u2510__u2527_/* $VF was: spr┐┧ */();
         } else if (f == -90.0F || f == 270.0F) {
            this.spr_u250F__u2527_/* $VF was: spr┏┧ */();
         } else if (f != 180.0F && f != -180.0F) {
            double d0;
            double d1 = sprrgga.spr_u2023__u203B__uFEFF__u2014_/* $VF was: spr‣※﻿— */(d0 = spryxp.spr_u2594__u2523_/* $VF was: spr▔┣ */(f));
            double d2;
            if ((d2 = sprrgga.spr_u2513__u2042__uFEFF__u2014_/* $VF was: spr┓⁂﻿— */(d0)) != 1.0) {
               float f1 = this.spr_u203B_;
               float f2 = this.spr_u2019_;
               this.spr_u203B_ = (float)(d2 * f1 - d1 * f2);
               this.spr_u2019_ = (float)(d1 * f1 + d2 * f2);
               f1 = this.spr_uFEFF__u2014_;
               f2 = this.spr_u2023_;
               this.spr_uFEFF__u2014_ = (float)(d2 * f1 - d1 * f2);
               this.spr_u2023_ = (float)(d1 * f1 + d2 * f2);
               f1 = this.spr_u2022_;
               f2 = this.spr_u00A9_;
               this.spr_u2022_ = (float)(d2 * f1 - d1 * f2);
               this.spr_u00A9_ = (float)(d1 * f1 + d2 * f2);
               this.spr_u2582__u2527_/* $VF was: spr▂┧ */();
            }
         } else {
            this.spr_u21AE__u2520_/* $VF was: spr↮┠ */();
         }
      }
   }

   public void spr_u203C__u2520_/* $VF was: spr‼┠ */(float f, sprsuja sprsuja) {
      this.spr_u252F__u00A9_/* $VF was: spr┯© */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_());
      this.spr_uFE34__u2520_/* $VF was: spr︴┠ */(f);
      this.spr_u252F__u00A9_/* $VF was: spr┯© */(-sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), -sprsuja.spr_u3181_());
   }

   @Override
   public int hashCode() {
      long i;
      return (int)(
            i = (
                     (
                              ((Float.floatToIntBits(this.spr_u203B_) * 31L + Float.floatToIntBits(this.spr_uFEFF__u2014_)) * 31L + Float.floatToIntBits(this.spr_u2022_)) * 31L
                                 + Float.floatToIntBits(this.spr_u2019_)
                           )
                           * 31L
                        + Float.floatToIntBits(this.spr_u2023_)
                  )
                  * 31L
               + Float.floatToIntBits(this.spr_u00A9_)
         )
         ^ (int)(i >> 32);
   }

   public boolean spr_u2555__u2527_/* $VF was: spr╕┧ */() {
      return this.spr_u203B_ == 1.0F && this.spr_u2019_ == 0.0F && this.spr_uFEFF__u2014_ == 0.0F && this.spr_u2023_ == 1.0F && this.spr_u2022_ == 0.0F && this.spr_u00A9_ == 0.0F;
   }

   public sprqgp() {
      this.spr_u203B_ = this.spr_u2023_ = 1.0F;
   }

   public sprfqja spr_u222E__u2520_/* $VF was: spr∮┠ */() {
      return sprsro.spr_u25A9__u2517_/* $VF was: spr▩┗ */(this);
   }

   public static boolean spr_u2506__u2520_/* $VF was: spr┆┠ */(sprqgp sprqgp) {
      return sprqgp == null || sprqgp.spr_u2555__u2527_/* $VF was: spr╕┧ */();
   }

   static {
      int[] aint = new int[8];
      boolean flag = true;
      aint[0] = 4;
      aint[1] = 5;
      aint[2] = 4;
      aint[3] = 5;
      aint[4] = 2;
      aint[5] = 3;
      aint[6] = 6;
      aint[7] = 7;
      spr_u2122_ = aint;
   }

   @Override
   public boolean equals(Object object) {
      return object instanceof sprqgp && spr_u2509__u2520_/* $VF was: spr┉┠ */(this, (sprqgp)object);
   }

   public void spr_u215B__u2527_/* $VF was: spr⅛┧ */(float f) {
      this.spr_u2019_ = f;
   }

   public void spr_u2530__u2527_/* $VF was: spr┰┧ */(float f) {
      this.spr_u203B_ = f;
   }

   public float spr_u2534__u2520_/* $VF was: spr┴┠ */() {
      return this.spr_u2019_;
   }

   public float spr_u251F__u2520_/* $VF was: spr┟┠ */() {
      return this.spr_u2022_;
   }

   public float spr_u2505__u2527_/* $VF was: spr┅┧ */() {
      return this.spr_u00A9_;
   }

   public sprqgp(float f, float f1, float f2, float f3, float f4, float f5) {
      this.spr_u203B_ = f;
      this.spr_u2019_ = f1;
      this.spr_uFEFF__u2014_ = f2;
      this.spr_u2023_ = f3;
      this.spr_u2022_ = f4;
      this.spr_u00A9_ = f5;
      this.spr_u2582__u2527_/* $VF was: spr▂┧ */();
   }

   public void spr_u250D__u2520_/* $VF was: spr┍┠ */(float f, sprsuja sprsuja, int i) {
      if (i == 0) {
         this.spr_u203C__u2520_/* $VF was: spr‼┠ */(f, sprsuja);
      } else {
         this.spr_u2444__u2520_/* $VF was: spr⑄┠ */(-sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), -sprsuja.spr_u3181_(), 1);
         this.spr_u2327__u2520_/* $VF was: spr⌧┠ */(f, 1);
         this.spr_u2444__u2520_/* $VF was: spr⑄┠ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_(), 1);
      }
   }

   private static void spr_u2543__u2520_() {
      throw new IllegalStateException(sprdjy.spr_u2156__u201C_("a4_.E3K}O<_8\f4B}X/M3_;C/A}_)M)I}_*E)O5\u0002"));
   }

   private void spr_u2582__u2527_() {
      if (this.spr_uFEFF__u2014_ == 0.0F && this.spr_u2019_ == 0.0F) {
         if (this.spr_u203B_ == 1.0F && this.spr_u2023_ == 1.0F) {
            if (this.spr_u2022_ == 0.0F && this.spr_u00A9_ == 0.0F) {
               this.spr_u00B6_ = 0;
               this.spr_u2026_ = 0;
            } else {
               this.spr_u2026_ = this.spr_u00B6_ = 1;
            }
         } else if (this.spr_u2022_ == 0.0F && this.spr_u00A9_ == 0.0F) {
            this.spr_u00B6_ = 2;
            this.spr_u2026_ = -1;
         } else {
            this.spr_u00B6_ = 3;
            this.spr_u2026_ = -1;
         }
      } else if (this.spr_u203B_ == 0.0F && this.spr_u2023_ == 0.0F) {
         if (this.spr_u2022_ == 0.0F && this.spr_u00A9_ == 0.0F) {
            this.spr_u00B6_ = 4;
            this.spr_u2026_ = -1;
         } else {
            this.spr_u00B6_ = 5;
            this.spr_u2026_ = -1;
         }
      } else if (this.spr_u2022_ == 0.0F && this.spr_u00A9_ == 0.0F) {
         this.spr_u00B6_ = 6;
         this.spr_u2026_ = -1;
      } else {
         this.spr_u00B6_ = 7;
         this.spr_u2026_ = -1;
      }
   }

   private void spr_u2590__u2527_() {
      float f = this.spr_u203B_;
      this.spr_u203B_ = this.spr_uFEFF__u2014_;
      this.spr_uFEFF__u2014_ = -f;
      f = this.spr_u2019_;
      this.spr_u2019_ = this.spr_u2023_;
      this.spr_u2023_ = -f;
      int i = spr_u2122_[this.spr_u00B6_];
      if ((i & 6) == 2 && this.spr_u203B_ == 1.0F && this.spr_u2023_ == 1.0F) {
         i -= 2;
      }
      this.spr_u00B6_ = i;
      this.spr_u2026_ = -1;
   }

   private void spr_u222C__u2520_() {
      float f = this.spr_u203B_;
      this.spr_u203B_ = -this.spr_uFEFF__u2014_;
      this.spr_uFEFF__u2014_ = f;
      f = this.spr_u2019_;
      this.spr_u2019_ = -this.spr_u2023_;
      this.spr_u2023_ = f;
      int i = spr_u2122_[this.spr_u00B6_];
      if ((i & 6) == 2 && this.spr_u203B_ == 1.0F && this.spr_u2023_ == 1.0F) {
         i -= 2;
      }
      this.spr_u00B6_ = i;
      this.spr_u2026_ = -1;
   }

   private void spr_u2517__u2520_() {
      this.spr_u203B_ = -this.spr_u203B_;
      this.spr_u2023_ = -this.spr_u2023_;
      int i = this.spr_u00B6_;
      if ((i & 4) != 0) {
         this.spr_uFEFF__u2014_ = -this.spr_uFEFF__u2014_;
         this.spr_u2019_ = -this.spr_u2019_;
      } else if (this.spr_u203B_ == 1.0F && this.spr_u2023_ == 1.0F) {
         this.spr_u00B6_ = i & -3;
      } else {
         this.spr_u00B6_ = i | 2;
      }
      this.spr_u2026_ = -1;
   }

   private void spr_u2510__u2527_() {
      float f = this.spr_u203B_;
      this.spr_u203B_ = -this.spr_u2019_;
      this.spr_u2019_ = f;
      f = this.spr_uFEFF__u2014_;
      this.spr_uFEFF__u2014_ = -this.spr_u2023_;
      this.spr_u2023_ = f;
      f = this.spr_u2022_;
      this.spr_u2022_ = -this.spr_u00A9_;
      this.spr_u00A9_ = f;
      this.spr_u2582__u2527_();
   }

   private void spr_u250F__u2527_() {
      float f = this.spr_u203B_;
      this.spr_u203B_ = this.spr_u2019_;
      this.spr_u2019_ = -f;
      f = this.spr_uFEFF__u2014_;
      this.spr_uFEFF__u2014_ = this.spr_u2023_;
      this.spr_u2023_ = -f;
      f = this.spr_u2022_;
      this.spr_u2022_ = this.spr_u00A9_;
      this.spr_u00A9_ = -f;
      this.spr_u2582__u2527_();
   }

   private void spr_u21AE__u2520_() {
      this.spr_u203B_ = -this.spr_u203B_;
      this.spr_uFEFF__u2014_ = -this.spr_uFEFF__u2014_;
      this.spr_u2019_ = -this.spr_u2019_;
      this.spr_u2023_ = -this.spr_u2023_;
      this.spr_u2022_ = -this.spr_u2022_;
      this.spr_u00A9_ = -this.spr_u00A9_;
      this.spr_u2582__u2527_();
   }
}
