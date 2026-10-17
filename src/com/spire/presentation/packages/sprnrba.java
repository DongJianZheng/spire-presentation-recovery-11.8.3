package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcta;
import com.spire.presentation.packages.sprhxy;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sproeb;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprsvda;
import com.spire.presentation.packages.sprvfja;
public class sprnrba {
   private sprmqja[] spr_u2031_;

   public sprmqja spr_u2018__u2581_/* $VF was: spr‘▁ */() {
      return this.spr_u2031_[6];
   }

   public sprmqja spr_u3180__u2103_/* $VF was: sprㆀ℃ */(sprmqja sprmqja, double d0) {
      int[] aint1 = new int[3];
      int l = 1;
      int[] a = aint1;
      int j = 0;
      a[0] = sprmqja.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */();
      a[1] = sprmqja.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */();
      a[2] = sprmqja.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */();

      for (int ax = 0; j < 3; j = ax) {
         double axx;
         if ((axx = this.spr_u25A0__u2103_/* $VF was: spr■℃ */(a[ax]) * d0) < 0.0) {
            axx = 0.0;
            aint1 = a;
         } else {
            if (axx > 1.0) {
               axx = 1.0;
            }

            aint1 = a;
         }

         int k = ax;
         l = this.spr_u2515__u2103_/* $VF was: spr┕℃ */(axx);
         ax++;
         aint1[k] = l;
      }

      return sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(a[0], a[1], a[2]);
   }

   public sprmqja spr_u250A__u2103_/* $VF was: spr┊℃ */() {
      return this.spr_u2031_[3];
   }

   public sprmqja spr_u2586__u2103_/* $VF was: spr▆℃ */() {
      return this.spr_u2031_[11];
   }

   public sprmqja spr_u233B__u2580_/* $VF was: spr⌻▀ */() {
      return this.spr_u2031_[8];
   }

   public sprmqja spr_u201C__u2109_/* $VF was: spr“℉ */() {
      return this.spr_u2031_[1];
   }

   public sprmqja spr_u00AE__u250A_/* $VF was: spr®┊ */() {
      return this.spr_u2031_[10];
   }

   public sprmqja spr_u258E__u2580_/* $VF was: spr▎▀ */() {
      return this.spr_u2031_[9];
   }

   public sprmqja spr_u21C6__u2109_/* $VF was: spr⇆℉ */() {
      return this.spr_u2031_[0];
   }

   public sprmqja spr_u224B__u2109_/* $VF was: spr≋℉ */() {
      return this.spr_u2031_[1];
   }

   public sprmqja spr_u232D__u2581_/* $VF was: spr⌭▁ */() {
      return this.spr_u2031_[4];
   }

   public sprnrba() {
      sprmqja[] asprmqja = new sprmqja[12];
      boolean flag = true;
      this.spr_u2031_ = asprmqja;
      this.spr_u2579__u2109_/* $VF was: spr╹℉ */();
   }

   public sprmqja spr_u2159__u2103_/* $VF was: spr⅙℃ */() {
      return this.spr_u2031_[2];
   }

   public sprmqja[] spr_u2020__u250D_/* $VF was: spr†┍ */() {
      return this.spr_u2031_;
   }

   public sprmqja spr_u244A__u2109_/* $VF was: spr⑊℉ */() {
      return this.spr_u2031_[3];
   }

   public sprmqja spr_u251E__u2580_/* $VF was: spr┞▀ */() {
      return this.spr_u2031_[5];
   }

   public sprmqja spr_u2022__u2581_/* $VF was: spr•▁ */() {
      return this.spr_u2031_[7];
   }

   public void spr_u2538__u2026_/* $VF was: spr┸… */(sprmqja[] asprmqja) {
      if (asprmqja != null) {
         if (asprmqja.length == 0) {
            return;
         }

         int a;
         for (int k = a = 0; k < asprmqja.length && a < this.spr_u2031_.length; k = ++a) {
            if (asprmqja[a] != null && asprmqja[a] != sprmqja.spr_u2031_) {
               this.spr_u2031_[a] = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, asprmqja[a]);
            } else {
               this.spr_u2031_[a] = this.spr_u25A7__u2103_/* $VF was: spr▧℃ */(a);
            }
         }

         if (a < this.spr_u2031_.length) {
            for (int j = a; j < this.spr_u2031_.length; j = a) {
               sprmqja[] asprmqja1 = this.spr_u2031_;
               int l = a;
               sprmqja sprmqja = this.spr_u25A7__u2103_/* $VF was: spr▧℃ */(a);
               a++;
               asprmqja1[l] = sprmqja;
            }
         }
      }
   }

   public sprmqja[] spr_u233C__u2109_/* $VF was: spr⌼℉ */(int i, int j) {
      if (j <= 0) {
         return null;
      }

      sprmqja[] asprmqja8 = new sprmqja[6];
      boolean flag5 = true;
      sprmqja[] asprmqja = asprmqja8;

      int a;
      for (int j1 = a = 1; j1 < 7; j1 = a) {
         int k2 = a - 1;
         sprmqja sprmqjaxx = this.spr_u2532__u2109_/* $VF was: spr┲℉ */("accent" + a);
         a++;
         asprmqja[k2] = sprmqjaxx;
      }

      sprmqja[] ax;
      sprnrba sprnrba;
      switch (a = i % 8) {
         case 0:

            sprmqja[] asprmqja7 = new sprmqja[1];
            boolean flag4 = true;
            asprmqja7[0] = asprmqja[5];
            ax = this.spr_u222E__u2109_/* $VF was: spr∮℉ */(asprmqja7, a, j);
            sprnrba = this;
            break;
         case 1:
            sprmqja sprmqja = this.spr_u2532__u2109_/* $VF was: spr┲℉ */("dk1");
            if (i == 41) {
               double[] adouble3 = new double[6];
               flag5 = true;
               double[] adouble1 = adouble3;
               int l1 = 0;
               adouble1[0] = 0.05;
               adouble1[1] = 0.55;
               adouble1[2] = 0.78;
               adouble1[3] = 0.15;
               adouble1[4] = 0.7;
               adouble1[5] = 0.3;

               for (int i1 = 0; l1 < 6; l1 = i1) {
                  int j2 = i1;
                  sprmqja sprmqjax = this.spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, adouble1[i1]);
                  i1++;
                  asprmqja[j2] = sprmqjax;
               }

               return this.spr_u222E__u2109_/* $VF was: spr∮℉ */(asprmqja, a, j);
            }

            double[] adouble2 = new double[6];
            flag5 = true;
            double[] axx = adouble2;
            int k1 = 0;
            axx[0] = 0.88;
            axx[1] = 0.55;
            axx[2] = 0.78;
            axx[3] = 0.92;
            axx[4] = 0.7;
            axx[5] = 0.3;

            for (int axxx = 0; k1 < 6; k1 = axxx) {
               int i2 = axxx;
               sprmqja sprmqjax = this.spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, axx[axxx]);
               axxx++;
               asprmqja[i2] = sprmqjax;
            }

            sprnrba = this;
            ax = this.spr_u222E__u2109_/* $VF was: spr∮℉ */(asprmqja, a, j);
            break;
         case 2:
            sprnrba = this;
            ax = this.spr_u222E__u2109_/* $VF was: spr∮℉ */(asprmqja, a, j);
            break;
         case 3:
            sprmqja[] asprmqja6 = new sprmqja[1];
            boolean flag3 = true;
            asprmqja6[0] = asprmqja[0];
            ax = this.spr_u222E__u2109_/* $VF was: spr∮℉ */(asprmqja6, a, j);
            sprnrba = this;
            break;
         case 4:
            sprmqja[] asprmqja5 = new sprmqja[1];
            boolean flag2 = true;
            asprmqja5[0] = asprmqja[1];
            ax = this.spr_u222E__u2109_/* $VF was: spr∮℉ */(asprmqja5, a, j);
            sprnrba = this;
            break;
         case 5:
            sprmqja[] asprmqja4 = new sprmqja[1];
            boolean flag1 = true;
            asprmqja4[0] = asprmqja[2];
            ax = this.spr_u222E__u2109_/* $VF was: spr∮℉ */(asprmqja4, a, j);
            sprnrba = this;
            break;
         case 6:
            sprmqja[] asprmqja3 = new sprmqja[1];
            boolean flag = true;
            asprmqja3[0] = asprmqja[3];
            ax = this.spr_u222E__u2109_/* $VF was: spr∮℉ */(asprmqja3, a, j);
            sprnrba = this;
            break;
         case 7:
            sprmqja[] asprmqja2 = new sprmqja[1];
            boolean flag6 = true;
            asprmqja2[0] = asprmqja[4];
            ax = this.spr_u222E__u2109_/* $VF was: spr∮℉ */(asprmqja2, a, j);
            sprnrba = this;
            break;
         default:
            sprnrba = this;
            ax = this.spr_u222E__u2109_/* $VF was: spr∮℉ */(asprmqja, a, j);
      }

      sprnrba.spr_u2525__u2109_/* $VF was: spr┥℉ */(ax);
      return ax;
   }

   public sprmqja spr_u2532__u2109_/* $VF was: spr┲℉ */(String s) {
      int a = this.spr_u2153__u2103_/* $VF was: spr⅓℃ */(s);
      return this.spr_u2031_[a];
   }

   public sprmqja spr_u232C__u2109_/* $VF was: spr⌬℉ */() {
      return this.spr_u2031_[0];
   }

   public sprmqja spr_u2158__u2103_/* $VF was: spr⅘℃ */() {
      return this.spr_u2031_[2];
   }

   public sprmqja spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja sprmqja, double d0) {
      int[] aint1 = new int[3];
      int l = 1;
      int[] a = aint1;
      int j = 0;
      a[0] = sprmqja.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */();
      a[1] = sprmqja.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */();
      a[2] = sprmqja.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */();

      for (int ax = 0; j < 3; j = ax) {
         double axx;
         double d2 = (axx = this.spr_u25A0__u2103_/* $VF was: spr■℃ */(a[ax])) * (1.0 + (1.0 - d0));
         if (d0 > 0.0) {
            d2 = axx * (1.0 - (1.0 - d0)) + (1.0 - d0);
         }

         int k = ax;
         l = this.spr_u2515__u2103_/* $VF was: spr┕℃ */(d2);
         ax++;
         a[k] = l;
      }

      return sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(a[0], a[1], a[2]);
   }

   private /* synthetic */ sprmqja[] spr_u222E__u2109_(sprmqja[] colors, int styleIdx, int count) {
        sprmqja a;
        double a2;
        int a3;
        sprmqja[] a4 = new sprmqja[count];
        int a5 = 0;
        if ((styleIdx == 1 || styleIdx == 2) && colors.length == 6 || (styleIdx == 0 || styleIdx > 2) && colors.length == 1) {
            if (colors.length == 6) {
                if (count < colors.length) {
                    int n = a5;
                    while (n < count) {
                        int n2 = a5++;
                        a4[n2] = colors[n2];
                        n = a5;
                    }
                    return a4;
                }
            } else if (styleIdx > 2 && count == 1) {
                a4[0] = colors[0];
                return a4;
            }
        } else {
            return null;
        }
        int a6 = 1;
        int a7 = (int)((double)(colors.length == 6 ? (a6 = count / 6 + 1) : (a6 = count)) / 2.0 + 0.5);
        int n = a3 = 1;
        while (n < a7 + 1 && a5 < count) {
            a2 = Math.floor(30.0 + 140.0 * (double)a3 / ((double)a6 + 1.0)) / 100.0;
            if (colors.length == 6) {
                int a8;
                int n3 = a8 = 0;
                while (n3 < 6 && a5 < count) {
                    a = this.spr_u3180__u2103_(colors[a8], a2);
                    a4[a5++] = a;
                    n3 = ++a8;
                }
            } else {
                sprmqja a9 = this.spr_u3180__u2103_(colors[0], a2);
                a4[a5++] = a9;
            }
            n = ++a3;
        }
        int n4 = a3;
        while (n4 < a6 + 1 && a5 < count) {
            a2 = Math.ceil(170.0 - 140.0 * (double)a3 / ((double)a6 + 1.0)) / 100.0;
            if (colors.length == 6) {
                int a10;
                int n5 = a10 = 0;
                while (n5 < 6 && a5 < count) {
                    a = this.spr_u2328__u2109_(colors[a10], a2);
                    a4[a5++] = a;
                    n5 = ++a10;
                }
            } else {
                sprmqja a11 = this.spr_u2328__u2109_(colors[0], a2);
                a4[a5++] = a11;
            }
            n4 = ++a3;
        }
        return a4;
    }

   private double spr_u25A0__u2103_(int srgbValue) {
      double a = (double)srgbValue / (double)255.0F;
      double a__local358_14 = (double)0.0F;
      if (a__local358_14 < (double)0.0F) {
         a__local358_14 = (double)0.0F;
         return (double)0.0F;
      } else if (a__local358_14 <= 0.04045) {
         return a__local358_14 = a__local358_14 / 12.92;
      } else if (a__local358_14 <= (double)1.0F) {
         return Math.pow((a__local358_14 + 0.055) / 1.055, 2.4);
      } else {
         a__local358_14 = (double)1.0F;
         return (double)1.0F;
      }
   }

   private int spr_u2515__u2103_(double scrgbValue) {
      double a = (double)0.0F;
      double var6;
      double var7;
      return (int)sprrgga.spr_u253E__u2042__uFEFF__u2014_((scrgbValue < (double)0.0F ? (a = (double)0.0F) : (scrgbValue <= 0.0031308 ? (var6 = scrgbValue * 12.92) : (scrgbValue < (double)1.0F ? 1.055 * Math.pow(scrgbValue, 0.4166666666666667) - 0.055 : (var7 = (double)1.0F)))) * (double)255.0F, 0, (short)1);
   }

   private sprmqja spr_u25A7__u2103_(int index) {
      switch (index) {
         case 0:

            return spr_u252D__u2103_(sproeb.spr_u2156__u201C_(" y y y"));
         case 1:
            return spr_u252D__u2103_(sprhxy.spr_u2156__u201C_("'\u0004'\u0004'\u0004"));
         case 2:
            return spr_u252D__u2103_(sproeb.spr_u2156__u201C_("\u0003Z\u0003\\\u0003."));
         case 3:
            return spr_u252D__u2103_(sprhxy.spr_u2156__u201C_("&r#\r p"));
         case 4:
            return spr_u252D__u2103_(sproeb.spr_u2156__u201C_("rY~.\u0004["));
         case 5:
            return spr_u252D__u2103_(sprhxy.spr_u2156__u201C_("T\u0004\"\u0004#p"));
         case 6:
            return spr_u252D__u2103_(sproeb.spr_u2156__u201C_("\u007f]\u0004]s&"));
         case 7:
            return spr_u252D__u2103_(sprhxy.spr_u2156__u201C_("/\u0004!\u0000V\u0006"));
         case 8:
            return spr_u252D__u2103_(sproeb.spr_u2156__u201C_("r]\u0007\\\u0005)"));
         case 9:
            return spr_u252D__u2103_(sprhxy.spr_u2156__u201C_("Q\u0003.\u0002#\u0002"));
         case 10:
            return spr_u252D__u2103_(sproeb.spr_u2156__u201C_("v/v/\u0000Y"));
         case 11:
            return spr_u252D__u2103_(sprhxy.spr_u2156__u201C_("/\u0004'\u0004/\u0004"));
         default:
            return spr_u252D__u2103_(sproeb.spr_u2156__u201C_("v/v/v/"));
      }
   }

   private static /* synthetic */ sprmqja spr_u252D__u2103_(String str) {
        sprmqja a = sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)sprsvda.spr_u25A1__u215A_((String)str, (int)515, (sprcta)sprvfja.spr_u2042__u2243__uFEFF__u2014_()));
        a = sprmqja.spr_u2020__u233E__uFEFF__u2014_((int)255, (sprmqja)a);
        return a;
    }


   private /* synthetic */ void spr_u2525__u2109_(sprmqja[] colors) {
           int a;
           if (colors == null) {
               return;
           }
           int n = a = 0;
           while (n < colors.length) {
               sprmqja a2 = colors[a];
               colors[a++] = sprmqja.spr_u2020__u233E__uFEFF__u2014_((int)255, (sprmqja)a2);
               n = a;
           }
       }

   private /* synthetic */ int spr_u2153__u2103_(String name) {
           int a = 0;
           if (name.equals("lt1") || name.equals("bg1")) {
               a = 0;
               return 0;
           }
           if (name.equals("dk1") || name.equals("tx1")) {
               a = 1;
               return 1;
           }
           if (name.equals("lt2") || name.equals("bg2")) {
               a = 2;
               return 2;
           }
           if (name.equals("dk2") || name.equals("tx2")) {
               a = 3;
               return 3;
           }
           if (name.equals("accent1")) {
               a = 4;
               return 4;
           }
           if (name.equals("accent2")) {
               a = 5;
               return 5;
           }
           if (name.equals("accent3")) {
               a = 6;
               return 6;
           }
           if (name.equals("accent4")) {
               a = 7;
               return 7;
           }
           if (name.equals("accent5")) {
               a = 8;
               return 8;
           }
           if (name.equals("accent6")) {
               a = 9;
               return 9;
           }
           if (name.equals("hlink")) {
               a = 10;
               return 10;
           }
           if (name.equals("folHlink")) {
               a = 11;
               return 11;
           }
           a = 11;
           return a;
       }

   private /* synthetic */ void spr_u2579__u2109_() {
           int a;
           int n = a = 0;
           while (n < this.spr_u2031_.length) {
               int n2 = a++;
               this.spr_u2031_[n2] = this.spr_u25A7__u2103_(n2);
               n = a;
           }
       }
}
