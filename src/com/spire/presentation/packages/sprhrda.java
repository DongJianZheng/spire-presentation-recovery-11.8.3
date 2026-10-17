package com.spire.presentation.packages;


import com.spire.presentation.packages.sprafba;
import com.spire.presentation.packages.sprmvda;
import com.spire.presentation.packages.sprxqda;
import java.util.Iterator;

public final class sprhrda {
   public static final boolean spr_u203C_ = !sprhrda.class.desiredAssertionStatus();

   public float spr_u2021_;
   public float spr_u2022_;
   public float spr_u00AE_;
   public float spr_u00A9_;
   public float spr_u2019_;
   public float spr_u00B6_;
   public float spr_u201C_;
   public float spr_u2018_;
   public float spr_u2020_;
   public float spr_u2026_;
   public float spr_u201D_;
   public float spr_u2031_;

   public static Iterator<Integer> spr_u222B__u2120_/* $VF was: spr∫℠ */(float[] afloat, int i, float[] afloat1, int j) {
      if (spr_u203C_ || afloat.length >= 2 * i && j <= afloat1.length) {
         return new sprmvda(i, j, afloat1, afloat);
      } else {
         throw new AssertionError();
      }
   }

   public int spr_u2019__u2121_/* $VF was: spr’℡ */(float[] afloat, int i, float f, float f1) {
      if (spr_u203C_ || i <= 6 && afloat.length >= 10) {
         int j = i;
         int k = this.spr_u201D__u2121_/* $VF was: spr”℡ */(afloat, i);
         float f2 = 0.0F;
         float f3 = this.spr_u2531__u2121_/* $VF was: spr┱℡ */(0.0F) - f * f;
         int j1 = i + k;
         k++;
         afloat[j1] = 1.0F;

         int l;
         for (int i1 = l = i; i1 < i + k; i1 = l) {
            float f4;
            float f5 = this.spr_u2531__u2121_/* $VF was: spr┱℡ */(f4 = afloat[l]) - f * f;
            float f6;
            if (f3 == 0.0F) {
               afloat[j++] = f2;
               f6 = f4;
            } else {
               if (f5 * f3 < 0.0F) {
                  afloat[j++] = this.spr_u2586__u2121_/* $VF was: spr▆℡ */(f2, f4, f * f, f1);
               }

               f6 = f4;
            }

            f2 = f6;
            l++;
            f3 = f5;
         }

         return j - i;
      } else {
         throw new AssertionError();
      }
   }

   public int spr_u2545__u2121_/* $VF was: spr╅℡ */(float[] afloat, int i) {
      return sprxqda.spr_u25A0__u2121_/* $VF was: spr■℡ */(this.spr_u2020_, this.spr_u00B6_, this.spr_u201D_, afloat, i);
   }

   public float spr_u21AE__u2120_/* $VF was: spr↮℠ */(float f) {
      return f * (f * this.spr_u2019_ + this.spr_u2022_) + this.spr_u00AE_;
   }

   public int spr_u2018__u2121_/* $VF was: spr‘℡ */(float[] afloat, int i) {
      return sprxqda.spr_u25A0__u2121_/* $VF was: spr■℡ */(this.spr_u2019_, this.spr_u2022_, this.spr_u00AE_, afloat, i);
   }

   public int spr_u2247__u2120_/* $VF was: spr≇℠ */(float[] afloat, int i) {
      float f = this.spr_u2020_ * this.spr_u2022_ - this.spr_u00B6_ * this.spr_u2019_;
      float f1 = 2.0F * (this.spr_u00AE_ * this.spr_u2020_ - this.spr_u2019_ * this.spr_u201D_);
      float f2 = this.spr_u00AE_ * this.spr_u00B6_ - this.spr_u201D_ * this.spr_u2022_;
      return sprxqda.spr_u25A0__u2121_/* $VF was: spr■℡ */(f, f1, f2, afloat, i);
   }

   public void spr_u2023__u2121_/* $VF was: spr‣℡ */(float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7) {
      this.spr_u2026_ = 3.0F * (f2 - f4) + f6 - f;
      this.spr_u2018_ = 3.0F * (f3 - f5) + f7 - f1;
      this.spr_u00A9_ = 3.0F * (f - 2.0F * f2 + f4);
      this.spr_u2021_ = 3.0F * (f1 - 2.0F * f3 + f5);
      this.spr_u201D_ = 3.0F * (f2 - f);
      this.spr_u00AE_ = 3.0F * (f3 - f1);
      this.spr_u2031_ = f;
      this.spr_u201C_ = f1;
      this.spr_u2020_ = 3.0F * this.spr_u2026_;
      this.spr_u2019_ = 3.0F * this.spr_u2018_;
      this.spr_u00B6_ = 2.0F * this.spr_u00A9_;
      this.spr_u2022_ = 2.0F * this.spr_u2021_;
   }

   public float spr_u257C__u2121_/* $VF was: spr╼℡ */(float f) {
      return f * (f * this.spr_u2020_ + this.spr_u00B6_) + this.spr_u201D_;
   }

   public void spr_u2242__u2121_/* $VF was: spr≂℡ */(float[] afloat, int i) {
      switch (i) {
         case 6:

            this.spr_u251B__u2121_/* $VF was: spr┛℡ */(afloat[0], afloat[1], afloat[2], afloat[3], afloat[4], afloat[5]);
            return;
         case 8:
            this.spr_u2023__u2121_/* $VF was: spr‣℡ */(afloat[0], afloat[1], afloat[2], afloat[3], afloat[4], afloat[5], afloat[6], afloat[7]);
            return;
         default:
            throw new InternalError(
               sprafba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u00154\u0016#\u0013f\u0013.\u000f3\f\"@$\u0005f\u00033\u0002/\u0003f\u000f4@7\u0015'\u00044\u00012\t%")
            );
      }
   }

   public float spr_u215D__u2121_/* $VF was: spr⅝℡ */(float f) {
      return f * (f * (f * this.spr_u2018_ + this.spr_u2021_) + this.spr_u00AE_) + this.spr_u201C_;
   }

   public void spr_u251B__u2121_/* $VF was: spr┛℡ */(float f, float f1, float f2, float f3, float f4, float f5) {
      this.spr_u2026_ = this.spr_u2018_ = 0.0F;
      this.spr_u00A9_ = f - 2.0F * f2 + f4;
      this.spr_u2021_ = f1 - 2.0F * f3 + f5;
      this.spr_u201D_ = 2.0F * (f2 - f);
      this.spr_u00AE_ = 2.0F * (f3 - f1);
      this.spr_u2031_ = f;
      this.spr_u201C_ = f1;
      this.spr_u2020_ = 0.0F;
      this.spr_u2019_ = 0.0F;
      this.spr_u00B6_ = 2.0F * this.spr_u00A9_;
      this.spr_u2022_ = 2.0F * this.spr_u2021_;
   }

   public float spr_u232E__u2120_/* $VF was: spr⌮℠ */(float f) {
      return f * (f * (f * this.spr_u2026_ + this.spr_u00A9_) + this.spr_u201D_) + this.spr_u2031_;
   }

   private /* synthetic */ float spr_u2531__u2121_(float arg0) {
        float f;
        float f2 = arg0;
        float f3 = f2 * (f2 * this.spr_u2020_ + this.spr_u00B6_) + this.spr_u201D_;
        float f4 = arg0;
        float f5 = f4 * (f4 * this.spr_u2019_ + this.spr_u2022_) + this.spr_u00AE_;
        float f6 = 2.0f * this.spr_u2020_ * arg0 + this.spr_u00B6_;
        float f7 = 2.0f * this.spr_u2019_ * arg0 + this.spr_u2022_;
        float f8 = f3;
        float f9 = f5;
        float f10 = f = f8 * f8 + f9 * f9;
        float f11 = f6;
        float f12 = f7;
        return (float)((double)f * ((double)(f10 * f10) / ((double)(f * (f11 * f11 + f12 * f12)) - Math.pow(f6 * f3 + f7 * f5, 2.0))));
    }

   private int spr_u201D__u2121_(float[] arg0, int arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprhrda.spr_u203C_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         float recoveredValue1 = this.spr_u2020_;
         float recoveredValue2 = this.spr_u2020_;
         float recoveredValue3 = (recoveredValue1 * recoveredValue2);
         float recoveredValue4 = this.spr_u2019_;
         float recoveredValue5 = this.spr_u2019_;
         float recoveredValue6 = (recoveredValue4 * recoveredValue5);
         float recoveredValue7 = (recoveredValue3 + recoveredValue6);
         float recoveredValue8 = (2.0F * recoveredValue7);
         float recoveredValue9 = recoveredValue8;
         float recoveredValue10 = this.spr_u2020_;
         float recoveredValue11 = this.spr_u00B6_;
         float recoveredValue12 = (recoveredValue10 * recoveredValue11);
         float recoveredValue13 = this.spr_u2019_;
         float recoveredValue14 = this.spr_u2022_;
         float recoveredValue15 = (recoveredValue13 * recoveredValue14);
         float recoveredValue16 = (recoveredValue12 + recoveredValue15);
         float recoveredValue17 = (3.0F * recoveredValue16);
         float recoveredValue18 = recoveredValue17;
         float recoveredValue19 = this.spr_u2020_;
         float recoveredValue20 = this.spr_u201D_;
         float recoveredValue21 = (recoveredValue19 * recoveredValue20);
         float recoveredValue22 = this.spr_u2019_;
         float recoveredValue23 = this.spr_u00AE_;
         float recoveredValue24 = (recoveredValue22 * recoveredValue23);
         float recoveredValue25 = (recoveredValue21 + recoveredValue24);
         float recoveredValue26 = (2.0F * recoveredValue25);
         float recoveredValue27 = this.spr_u00B6_;
         float recoveredValue28 = this.spr_u00B6_;
         float recoveredValue29 = (recoveredValue27 * recoveredValue28);
         float recoveredValue30 = (recoveredValue26 + recoveredValue29);
         float recoveredValue31 = this.spr_u2022_;
         float recoveredValue32 = this.spr_u2022_;
         float recoveredValue33 = (recoveredValue31 * recoveredValue32);
         float recoveredValue34 = (recoveredValue30 + recoveredValue33);
         float recoveredValue35 = recoveredValue34;
         float recoveredValue36 = this.spr_u00B6_;
         float recoveredValue37 = this.spr_u201D_;
         float recoveredValue38 = (recoveredValue36 * recoveredValue37);
         float recoveredValue39 = this.spr_u2022_;
         float recoveredValue40 = this.spr_u00AE_;
         float recoveredValue41 = (recoveredValue39 * recoveredValue40);
         float recoveredValue42 = (recoveredValue38 + recoveredValue41);
         float recoveredValue43 = recoveredValue42;
         int recoveredValue44 = com.spire.presentation.packages.sprxqda.spr_u233E__u2120_((float)(recoveredValue9), (float)(recoveredValue18), (float)(recoveredValue35), (float)(recoveredValue43), (float[])(arg0), (int)(arg1), (float)(0.0F), (float)(1.0F));
         return (int)(recoveredValue44);
      } else {
         int recoveredValue45 = arg0.length;
         int recoveredValue46 = (arg1 + 4);
         if (recoveredValue45 >= recoveredValue46) {
            float recoveredValue47 = this.spr_u2020_;
            float recoveredValue48 = this.spr_u2020_;
            float recoveredValue49 = (recoveredValue47 * recoveredValue48);
            float recoveredValue50 = this.spr_u2019_;
            float recoveredValue51 = this.spr_u2019_;
            float recoveredValue52 = (recoveredValue50 * recoveredValue51);
            float recoveredValue53 = (recoveredValue49 + recoveredValue52);
            float recoveredValue54 = (2.0F * recoveredValue53);
            float recoveredValue55 = recoveredValue54;
            float recoveredValue56 = this.spr_u2020_;
            float recoveredValue57 = this.spr_u00B6_;
            float recoveredValue58 = (recoveredValue56 * recoveredValue57);
            float recoveredValue59 = this.spr_u2019_;
            float recoveredValue60 = this.spr_u2022_;
            float recoveredValue61 = (recoveredValue59 * recoveredValue60);
            float recoveredValue62 = (recoveredValue58 + recoveredValue61);
            float recoveredValue63 = (3.0F * recoveredValue62);
            float recoveredValue64 = recoveredValue63;
            float recoveredValue65 = this.spr_u2020_;
            float recoveredValue66 = this.spr_u201D_;
            float recoveredValue67 = (recoveredValue65 * recoveredValue66);
            float recoveredValue68 = this.spr_u2019_;
            float recoveredValue69 = this.spr_u00AE_;
            float recoveredValue70 = (recoveredValue68 * recoveredValue69);
            float recoveredValue71 = (recoveredValue67 + recoveredValue70);
            float recoveredValue72 = (2.0F * recoveredValue71);
            float recoveredValue73 = this.spr_u00B6_;
            float recoveredValue74 = this.spr_u00B6_;
            float recoveredValue75 = (recoveredValue73 * recoveredValue74);
            float recoveredValue76 = (recoveredValue72 + recoveredValue75);
            float recoveredValue77 = this.spr_u2022_;
            float recoveredValue78 = this.spr_u2022_;
            float recoveredValue79 = (recoveredValue77 * recoveredValue78);
            float recoveredValue80 = (recoveredValue76 + recoveredValue79);
            float recoveredValue81 = recoveredValue80;
            float recoveredValue82 = this.spr_u00B6_;
            float recoveredValue83 = this.spr_u201D_;
            float recoveredValue84 = (recoveredValue82 * recoveredValue83);
            float recoveredValue85 = this.spr_u2022_;
            float recoveredValue86 = this.spr_u00AE_;
            float recoveredValue87 = (recoveredValue85 * recoveredValue86);
            float recoveredValue88 = (recoveredValue84 + recoveredValue87);
            float recoveredValue89 = recoveredValue88;
            int recoveredValue90 = com.spire.presentation.packages.sprxqda.spr_u233E__u2120_((float)(recoveredValue55), (float)(recoveredValue64), (float)(recoveredValue81), (float)(recoveredValue89), (float[])(arg0), (int)(arg1), (float)(0.0F), (float)(1.0F));
            return (int)(recoveredValue90);
         } else {
            java.lang.AssertionError recoveredValue92 = new java.lang.AssertionError();
            throw recoveredValue92;
         }
      }
   }

   private float spr_u2586__u2121_(float arg0, float arg1, float arg2, float arg3) {
      int recoveredValue0 = 0;
      float recoveredValue1 = arg1;
      float recoveredValue2 = this.spr_u2531__u2121_((float)(recoveredValue1));
      float recoveredValue3 = (recoveredValue2 - arg2);
      float recoveredValue4 = com.spire.presentation.packages.sprhrda.spr_u258B__u2121_((float)(recoveredValue3));
      float recoveredValue5 = recoveredValue4;
      float recoveredValue6 = arg0;
      float recoveredValue7 = this.spr_u2531__u2121_((float)(arg0));
      float recoveredValue8 = (recoveredValue7 - arg2);
      float recoveredValue9 = com.spire.presentation.packages.sprhrda.spr_u258B__u2121_((float)(recoveredValue8));
      float recoveredValue10 = recoveredValue9;
      float recoveredValue11 = recoveredValue6;
      int recoveredValue12 = 0;
      int recoveredValue13 = (int)(recoveredValue0);
      float recoveredValue14 = (float)(recoveredValue1);
      float recoveredValue15 = (float)(recoveredValue5);
      float recoveredValue16 = (float)(recoveredValue6);
      float recoveredValue17 = (float)(recoveredValue10);
      float recoveredValue18 = (float)(recoveredValue11);
      int recoveredValue19 = (int)(recoveredValue12);
      int recoveredValue20 = (int)(0);
      looprecoveredValue21: while (true) {
         if (recoveredValue20 >= 100) {
            return (float)(recoveredValue18);
         } else {
            float recoveredValue22 = (recoveredValue14 - recoveredValue16);
            float recoveredValue23 = java.lang.Math.abs((float)(recoveredValue22));
            float recoveredValue24 = (recoveredValue14 + recoveredValue16);
            float recoveredValue25 = java.lang.Math.abs((float)(recoveredValue24));
            float recoveredValue26 = (arg3 * recoveredValue25);
            int recoveredValue27 = (recoveredValue23 > recoveredValue26 ? 1 : recoveredValue23 == recoveredValue26 ? 0 : -1);
            if (recoveredValue27 <= 0) {
               return (float)(recoveredValue18);
            } else {
               float recoveredValue28 = (recoveredValue17 * recoveredValue14);
               float recoveredValue29 = (recoveredValue15 * recoveredValue16);
               float recoveredValue30 = (recoveredValue28 - recoveredValue29);
               float recoveredValue31 = (recoveredValue17 - recoveredValue15);
               float recoveredValue32 = (recoveredValue30 / recoveredValue31);
               float recoveredValue33 = recoveredValue32;
               float recoveredValue34 = this.spr_u2531__u2121_((float)(recoveredValue33));
               float recoveredValue35 = (recoveredValue34 - arg2);
               float recoveredValue36 = recoveredValue35;
               int recoveredValue37 = (recoveredValue35 < 0.0F ? -1 : recoveredValue35 == 0.0F ? 0 : 1);
               if (recoveredValue37 >= 0) {
                  int recoveredValue38 = (recoveredValue36 > 0.0F ? 1 : recoveredValue36 == 0.0F ? 0 : -1);
                  if (recoveredValue38 <= 0) {
                     float recoveredValue39 = (recoveredValue36 * recoveredValue17);
                     int recoveredValue40 = (recoveredValue39 > 0.0F ? 1 : recoveredValue39 == 0.0F ? 0 : -1);
                     if (recoveredValue40 <= 0) {
                        return (float)(recoveredValue33);
                     } else {
                        float recoveredValue41 = recoveredValue36;
                        float recoveredValue42 = recoveredValue33;
                        if (recoveredValue13 <= 0) {
                           int recoveredValue43 = 1;
                           int recoveredValue44 = recoveredValue19 + (1);
                           int recoveredValue45 = (int)(recoveredValue43);
                           float recoveredValue46 = (float)(recoveredValue14);
                           float recoveredValue47 = (float)(recoveredValue15);
                           float recoveredValue48 = (float)(recoveredValue42);
                           float recoveredValue49 = (float)(recoveredValue41);
                           float recoveredValue50 = (float)(recoveredValue33);
                           int recoveredValue51 = (int)(recoveredValue44);
                           int recoveredValue52 = (int)(recoveredValue44);
                           recoveredValue13 = recoveredValue45;
                           recoveredValue14 = recoveredValue46;
                           recoveredValue15 = recoveredValue47;
                           recoveredValue16 = recoveredValue48;
                           recoveredValue17 = recoveredValue49;
                           recoveredValue18 = recoveredValue50;
                           recoveredValue19 = recoveredValue51;
                           recoveredValue20 = recoveredValue52;
                           continue looprecoveredValue21;
                        } else {
                           int recoveredValue53 = (1 << recoveredValue13);
                           int recoveredValue54 = recoveredValue13 + (1);
                           float recoveredValue55 = (float)(recoveredValue53);
                           float recoveredValue56 = (recoveredValue15 / recoveredValue55);
                           float recoveredValue57 = recoveredValue56;
                           int recoveredValue58 = recoveredValue19 + (1);
                           int recoveredValue59 = (int)(recoveredValue54);
                           float recoveredValue60 = (float)(recoveredValue14);
                           float recoveredValue61 = (float)(recoveredValue57);
                           float recoveredValue62 = (float)(recoveredValue42);
                           float recoveredValue63 = (float)(recoveredValue41);
                           float recoveredValue64 = (float)(recoveredValue33);
                           int recoveredValue65 = (int)(recoveredValue58);
                           int recoveredValue66 = (int)(recoveredValue58);
                           recoveredValue13 = recoveredValue59;
                           recoveredValue14 = recoveredValue60;
                           recoveredValue15 = recoveredValue61;
                           recoveredValue16 = recoveredValue62;
                           recoveredValue17 = recoveredValue63;
                           recoveredValue18 = recoveredValue64;
                           recoveredValue19 = recoveredValue65;
                           recoveredValue20 = recoveredValue66;
                           continue looprecoveredValue21;
                        }
                     }
                  } else {
                     int recoveredValue67 = (recoveredValue15 > 0.0F ? 1 : recoveredValue15 == 0.0F ? 0 : -1);
                     if (recoveredValue67 <= 0) {
                        float recoveredValue68 = (recoveredValue36 * recoveredValue17);
                        int recoveredValue69 = (recoveredValue68 > 0.0F ? 1 : recoveredValue68 == 0.0F ? 0 : -1);
                        if (recoveredValue69 <= 0) {
                           return (float)(recoveredValue33);
                        } else {
                           float recoveredValue70 = recoveredValue36;
                           float recoveredValue71 = recoveredValue33;
                           if (recoveredValue13 <= 0) {
                              int recoveredValue72 = 1;
                              int recoveredValue73 = recoveredValue19 + (1);
                              int recoveredValue74 = (int)(recoveredValue72);
                              float recoveredValue75 = (float)(recoveredValue14);
                              float recoveredValue76 = (float)(recoveredValue15);
                              float recoveredValue77 = (float)(recoveredValue71);
                              float recoveredValue78 = (float)(recoveredValue70);
                              float recoveredValue79 = (float)(recoveredValue33);
                              int recoveredValue80 = (int)(recoveredValue73);
                              int recoveredValue81 = (int)(recoveredValue73);
                              recoveredValue13 = recoveredValue74;
                              recoveredValue14 = recoveredValue75;
                              recoveredValue15 = recoveredValue76;
                              recoveredValue16 = recoveredValue77;
                              recoveredValue17 = recoveredValue78;
                              recoveredValue18 = recoveredValue79;
                              recoveredValue19 = recoveredValue80;
                              recoveredValue20 = recoveredValue81;
                              continue looprecoveredValue21;
                           } else {
                              int recoveredValue82 = (1 << recoveredValue13);
                              int recoveredValue83 = recoveredValue13 + (1);
                              float recoveredValue84 = (float)(recoveredValue82);
                              float recoveredValue85 = (recoveredValue15 / recoveredValue84);
                              float recoveredValue86 = recoveredValue85;
                              int recoveredValue87 = recoveredValue19 + (1);
                              int recoveredValue88 = (int)(recoveredValue83);
                              float recoveredValue89 = (float)(recoveredValue14);
                              float recoveredValue90 = (float)(recoveredValue86);
                              float recoveredValue91 = (float)(recoveredValue71);
                              float recoveredValue92 = (float)(recoveredValue70);
                              float recoveredValue93 = (float)(recoveredValue33);
                              int recoveredValue94 = (int)(recoveredValue87);
                              int recoveredValue95 = (int)(recoveredValue87);
                              recoveredValue13 = recoveredValue88;
                              recoveredValue14 = recoveredValue89;
                              recoveredValue15 = recoveredValue90;
                              recoveredValue16 = recoveredValue91;
                              recoveredValue17 = recoveredValue92;
                              recoveredValue18 = recoveredValue93;
                              recoveredValue19 = recoveredValue94;
                              recoveredValue20 = recoveredValue95;
                              continue looprecoveredValue21;
                           }
                        }
                     } else {
                        float recoveredValue96 = recoveredValue36;
                        float recoveredValue97 = recoveredValue33;
                        if (recoveredValue13 >= 0) {
                           int recoveredValue98 = -1;
                           int recoveredValue99 = recoveredValue19 + (1);
                           int recoveredValue100 = (int)(recoveredValue98);
                           float recoveredValue101 = (float)(recoveredValue97);
                           float recoveredValue102 = (float)(recoveredValue96);
                           float recoveredValue103 = (float)(recoveredValue16);
                           float recoveredValue104 = (float)(recoveredValue17);
                           float recoveredValue105 = (float)(recoveredValue33);
                           int recoveredValue106 = (int)(recoveredValue99);
                           int recoveredValue107 = (int)(recoveredValue99);
                           recoveredValue13 = recoveredValue100;
                           recoveredValue14 = recoveredValue101;
                           recoveredValue15 = recoveredValue102;
                           recoveredValue16 = recoveredValue103;
                           recoveredValue17 = recoveredValue104;
                           recoveredValue18 = recoveredValue105;
                           recoveredValue19 = recoveredValue106;
                           recoveredValue20 = recoveredValue107;
                           continue looprecoveredValue21;
                        } else {
                           int recoveredValue108 = -(recoveredValue13);
                           int recoveredValue109 = (1 << recoveredValue108);
                           int recoveredValue110 = recoveredValue13 + (-1);
                           float recoveredValue111 = (float)(recoveredValue109);
                           float recoveredValue112 = (recoveredValue17 / recoveredValue111);
                           float recoveredValue113 = recoveredValue112;
                           int recoveredValue114 = recoveredValue19 + (1);
                           int recoveredValue115 = (int)(recoveredValue110);
                           float recoveredValue116 = (float)(recoveredValue97);
                           float recoveredValue117 = (float)(recoveredValue96);
                           float recoveredValue118 = (float)(recoveredValue16);
                           float recoveredValue119 = (float)(recoveredValue113);
                           float recoveredValue120 = (float)(recoveredValue33);
                           int recoveredValue121 = (int)(recoveredValue114);
                           int recoveredValue122 = (int)(recoveredValue114);
                           recoveredValue13 = recoveredValue115;
                           recoveredValue14 = recoveredValue116;
                           recoveredValue15 = recoveredValue117;
                           recoveredValue16 = recoveredValue118;
                           recoveredValue17 = recoveredValue119;
                           recoveredValue18 = recoveredValue120;
                           recoveredValue19 = recoveredValue121;
                           recoveredValue20 = recoveredValue122;
                           continue looprecoveredValue21;
                        }
                     }
                  }
               } else {
                  int recoveredValue123 = (recoveredValue15 < 0.0F ? -1 : recoveredValue15 == 0.0F ? 0 : 1);
                  if (recoveredValue123 < 0) {
                     float recoveredValue124 = recoveredValue36;
                     float recoveredValue125 = recoveredValue33;
                     if (recoveredValue13 >= 0) {
                        int recoveredValue126 = -1;
                        int recoveredValue127 = recoveredValue19 + (1);
                        int recoveredValue128 = (int)(recoveredValue126);
                        float recoveredValue129 = (float)(recoveredValue125);
                        float recoveredValue130 = (float)(recoveredValue124);
                        float recoveredValue131 = (float)(recoveredValue16);
                        float recoveredValue132 = (float)(recoveredValue17);
                        float recoveredValue133 = (float)(recoveredValue33);
                        int recoveredValue134 = (int)(recoveredValue127);
                        int recoveredValue135 = (int)(recoveredValue127);
                        recoveredValue13 = recoveredValue128;
                        recoveredValue14 = recoveredValue129;
                        recoveredValue15 = recoveredValue130;
                        recoveredValue16 = recoveredValue131;
                        recoveredValue17 = recoveredValue132;
                        recoveredValue18 = recoveredValue133;
                        recoveredValue19 = recoveredValue134;
                        recoveredValue20 = recoveredValue135;
                        continue looprecoveredValue21;
                     } else {
                        int recoveredValue136 = -(recoveredValue13);
                        int recoveredValue137 = (1 << recoveredValue136);
                        int recoveredValue138 = recoveredValue13 + (-1);
                        float recoveredValue139 = (float)(recoveredValue137);
                        float recoveredValue140 = (recoveredValue17 / recoveredValue139);
                        float recoveredValue141 = recoveredValue140;
                        int recoveredValue142 = recoveredValue19 + (1);
                        int recoveredValue143 = (int)(recoveredValue138);
                        float recoveredValue144 = (float)(recoveredValue125);
                        float recoveredValue145 = (float)(recoveredValue124);
                        float recoveredValue146 = (float)(recoveredValue16);
                        float recoveredValue147 = (float)(recoveredValue141);
                        float recoveredValue148 = (float)(recoveredValue33);
                        int recoveredValue149 = (int)(recoveredValue142);
                        int recoveredValue150 = (int)(recoveredValue142);
                        recoveredValue13 = recoveredValue143;
                        recoveredValue14 = recoveredValue144;
                        recoveredValue15 = recoveredValue145;
                        recoveredValue16 = recoveredValue146;
                        recoveredValue17 = recoveredValue147;
                        recoveredValue18 = recoveredValue148;
                        recoveredValue19 = recoveredValue149;
                        recoveredValue20 = recoveredValue150;
                        continue looprecoveredValue21;
                     }
                  } else {
                     int recoveredValue151 = (recoveredValue36 > 0.0F ? 1 : recoveredValue36 == 0.0F ? 0 : -1);
                     if (recoveredValue151 <= 0) {
                        float recoveredValue152 = (recoveredValue36 * recoveredValue17);
                        int recoveredValue153 = (recoveredValue152 > 0.0F ? 1 : recoveredValue152 == 0.0F ? 0 : -1);
                        if (recoveredValue153 <= 0) {
                           return (float)(recoveredValue33);
                        } else {
                           float recoveredValue154 = recoveredValue36;
                           float recoveredValue155 = recoveredValue33;
                           if (recoveredValue13 <= 0) {
                              int recoveredValue156 = 1;
                              int recoveredValue157 = recoveredValue19 + (1);
                              int recoveredValue158 = (int)(recoveredValue156);
                              float recoveredValue159 = (float)(recoveredValue14);
                              float recoveredValue160 = (float)(recoveredValue15);
                              float recoveredValue161 = (float)(recoveredValue155);
                              float recoveredValue162 = (float)(recoveredValue154);
                              float recoveredValue163 = (float)(recoveredValue33);
                              int recoveredValue164 = (int)(recoveredValue157);
                              int recoveredValue165 = (int)(recoveredValue157);
                              recoveredValue13 = recoveredValue158;
                              recoveredValue14 = recoveredValue159;
                              recoveredValue15 = recoveredValue160;
                              recoveredValue16 = recoveredValue161;
                              recoveredValue17 = recoveredValue162;
                              recoveredValue18 = recoveredValue163;
                              recoveredValue19 = recoveredValue164;
                              recoveredValue20 = recoveredValue165;
                              continue looprecoveredValue21;
                           } else {
                              int recoveredValue166 = (1 << recoveredValue13);
                              int recoveredValue167 = recoveredValue13 + (1);
                              float recoveredValue168 = (float)(recoveredValue166);
                              float recoveredValue169 = (recoveredValue15 / recoveredValue168);
                              float recoveredValue170 = recoveredValue169;
                              int recoveredValue171 = recoveredValue19 + (1);
                              int recoveredValue172 = (int)(recoveredValue167);
                              float recoveredValue173 = (float)(recoveredValue14);
                              float recoveredValue174 = (float)(recoveredValue170);
                              float recoveredValue175 = (float)(recoveredValue155);
                              float recoveredValue176 = (float)(recoveredValue154);
                              float recoveredValue177 = (float)(recoveredValue33);
                              int recoveredValue178 = (int)(recoveredValue171);
                              int recoveredValue179 = (int)(recoveredValue171);
                              recoveredValue13 = recoveredValue172;
                              recoveredValue14 = recoveredValue173;
                              recoveredValue15 = recoveredValue174;
                              recoveredValue16 = recoveredValue175;
                              recoveredValue17 = recoveredValue176;
                              recoveredValue18 = recoveredValue177;
                              recoveredValue19 = recoveredValue178;
                              recoveredValue20 = recoveredValue179;
                              continue looprecoveredValue21;
                           }
                        }
                     } else {
                        int recoveredValue180 = (recoveredValue15 > 0.0F ? 1 : recoveredValue15 == 0.0F ? 0 : -1);
                        if (recoveredValue180 <= 0) {
                           float recoveredValue181 = (recoveredValue36 * recoveredValue17);
                           int recoveredValue182 = (recoveredValue181 > 0.0F ? 1 : recoveredValue181 == 0.0F ? 0 : -1);
                           if (recoveredValue182 <= 0) {
                              return (float)(recoveredValue33);
                           } else {
                              float recoveredValue183 = recoveredValue36;
                              float recoveredValue184 = recoveredValue33;
                              if (recoveredValue13 <= 0) {
                                 int recoveredValue185 = 1;
                                 int recoveredValue186 = recoveredValue19 + (1);
                                 int recoveredValue187 = (int)(recoveredValue185);
                                 float recoveredValue188 = (float)(recoveredValue14);
                                 float recoveredValue189 = (float)(recoveredValue15);
                                 float recoveredValue190 = (float)(recoveredValue184);
                                 float recoveredValue191 = (float)(recoveredValue183);
                                 float recoveredValue192 = (float)(recoveredValue33);
                                 int recoveredValue193 = (int)(recoveredValue186);
                                 int recoveredValue194 = (int)(recoveredValue186);
                                 recoveredValue13 = recoveredValue187;
                                 recoveredValue14 = recoveredValue188;
                                 recoveredValue15 = recoveredValue189;
                                 recoveredValue16 = recoveredValue190;
                                 recoveredValue17 = recoveredValue191;
                                 recoveredValue18 = recoveredValue192;
                                 recoveredValue19 = recoveredValue193;
                                 recoveredValue20 = recoveredValue194;
                                 continue looprecoveredValue21;
                              } else {
                                 int recoveredValue195 = (1 << recoveredValue13);
                                 int recoveredValue196 = recoveredValue13 + (1);
                                 float recoveredValue197 = (float)(recoveredValue195);
                                 float recoveredValue198 = (recoveredValue15 / recoveredValue197);
                                 float recoveredValue199 = recoveredValue198;
                                 int recoveredValue200 = recoveredValue19 + (1);
                                 int recoveredValue201 = (int)(recoveredValue196);
                                 float recoveredValue202 = (float)(recoveredValue14);
                                 float recoveredValue203 = (float)(recoveredValue199);
                                 float recoveredValue204 = (float)(recoveredValue184);
                                 float recoveredValue205 = (float)(recoveredValue183);
                                 float recoveredValue206 = (float)(recoveredValue33);
                                 int recoveredValue207 = (int)(recoveredValue200);
                                 int recoveredValue208 = (int)(recoveredValue200);
                                 recoveredValue13 = recoveredValue201;
                                 recoveredValue14 = recoveredValue202;
                                 recoveredValue15 = recoveredValue203;
                                 recoveredValue16 = recoveredValue204;
                                 recoveredValue17 = recoveredValue205;
                                 recoveredValue18 = recoveredValue206;
                                 recoveredValue19 = recoveredValue207;
                                 recoveredValue20 = recoveredValue208;
                                 continue looprecoveredValue21;
                              }
                           }
                        } else {
                           float recoveredValue209 = recoveredValue36;
                           float recoveredValue210 = recoveredValue33;
                           if (recoveredValue13 >= 0) {
                              int recoveredValue211 = -1;
                              int recoveredValue212 = recoveredValue19 + (1);
                              int recoveredValue213 = (int)(recoveredValue211);
                              float recoveredValue214 = (float)(recoveredValue210);
                              float recoveredValue215 = (float)(recoveredValue209);
                              float recoveredValue216 = (float)(recoveredValue16);
                              float recoveredValue217 = (float)(recoveredValue17);
                              float recoveredValue218 = (float)(recoveredValue33);
                              int recoveredValue219 = (int)(recoveredValue212);
                              int recoveredValue220 = (int)(recoveredValue212);
                              recoveredValue13 = recoveredValue213;
                              recoveredValue14 = recoveredValue214;
                              recoveredValue15 = recoveredValue215;
                              recoveredValue16 = recoveredValue216;
                              recoveredValue17 = recoveredValue217;
                              recoveredValue18 = recoveredValue218;
                              recoveredValue19 = recoveredValue219;
                              recoveredValue20 = recoveredValue220;
                              continue looprecoveredValue21;
                           } else {
                              int recoveredValue221 = -(recoveredValue13);
                              int recoveredValue222 = (1 << recoveredValue221);
                              int recoveredValue223 = recoveredValue13 + (-1);
                              float recoveredValue224 = (float)(recoveredValue222);
                              float recoveredValue225 = (recoveredValue17 / recoveredValue224);
                              float recoveredValue226 = recoveredValue225;
                              int recoveredValue227 = recoveredValue19 + (1);
                              int recoveredValue228 = (int)(recoveredValue223);
                              float recoveredValue229 = (float)(recoveredValue210);
                              float recoveredValue230 = (float)(recoveredValue209);
                              float recoveredValue231 = (float)(recoveredValue16);
                              float recoveredValue232 = (float)(recoveredValue226);
                              float recoveredValue233 = (float)(recoveredValue33);
                              int recoveredValue234 = (int)(recoveredValue227);
                              int recoveredValue235 = (int)(recoveredValue227);
                              recoveredValue13 = recoveredValue228;
                              recoveredValue14 = recoveredValue229;
                              recoveredValue15 = recoveredValue230;
                              recoveredValue16 = recoveredValue231;
                              recoveredValue17 = recoveredValue232;
                              recoveredValue18 = recoveredValue233;
                              recoveredValue19 = recoveredValue234;
                              recoveredValue20 = recoveredValue235;
                              continue looprecoveredValue21;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static float spr_u258B__u2121_(float arg0) {
      int recoveredValue0 = (arg0 > java.lang.Float.intBitsToFloat(2139095040) ? 1 : arg0 == java.lang.Float.intBitsToFloat(2139095040) ? 0 : -1);
      if (recoveredValue0 != 0) {
         int recoveredValue1 = (arg0 > java.lang.Float.intBitsToFloat(-8388608) ? 1 : arg0 == java.lang.Float.intBitsToFloat(-8388608) ? 0 : -1);
         if (recoveredValue1 != 0) {
            return (float)(arg0);
         } else {
            return (float)(1.401298464324817e-45F);
         }
      } else {
         return (float)(3.4028234663852886e+38F);
      }
   }
}
