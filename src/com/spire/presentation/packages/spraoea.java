package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprcrfa;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfja;
import com.spire.presentation.packages.sprfsea;
import com.spire.presentation.packages.sprfzk;
import com.spire.presentation.packages.sprjrea;
import com.spire.presentation.packages.sprmmia;
import com.spire.presentation.packages.sprpwea;
import com.spire.presentation.packages.sprquea;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprxhea;
import com.spire.presentation.packages.sprxoea;
import com.spire.presentation.AppException;

public class spraoea extends sprjrea {
   private int spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;
   private int[] spr_u201C_;
   private int[] spr_u2018_;
   private int spr_u2020_;
   private sprquea spr_u2026_;
   private int spr_u203C_;
   private final sprxoea spr_u201D_ = new sprxoea(this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u25A2__u00A9__uFEFF__u2014_/* $VF was: spr▢©﻿— */() == 0);
   private int spr_u2031_;

   @Override
   public void spr_u203B__u00A7__uFEFF__u2014_/* $VF was: spr※§﻿— */(int[] aint, sprcrfa sprcrfa, sprfja sprfja) {
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = new sprquea(sprfja, this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
      }

      switch (this.spr_u2503__uFEFF__u2014_/* $VF was: spr┃﻿— */()) {
         case 2:

            this.spr_u2122__u2122__uFEFF__u2014_/* $VF was: spr™™﻿— */(aint, 0, aint.length, this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2026_, null, 0);
            return;
         case 3:
            long i1 = this.spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u2547__u00A9__uFEFF__u2014_/* $VF was: spr╇©﻿— */();
            boolean flag = false;
            int j1 = 1;
            if ((i1 & 1L) == 1L) {
               j1 = this.spr_u252F__u00AE__uFEFF__u2014_/* $VF was: spr┯®﻿— */();
            } else {
               if ((i1 & 2L) == 2L) {
                  throw new sprmmia(
                     sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u001d\r,E\u001c\u000b*\n$\u0015;\u0000:\u0016,\u0001i\n9\u0011 \n'\u0016i\u0004;\u0000i\u000b&\u0011i\u0016<\u00159\n;\u0011,\u0001i\u00070E\n&\u00001\u001dE*\n-\u0000*E(\u0011i\u0011!\u0000i\b&\b,\u000b=K"
                     )
                  );
               }

               flag = (i1 & 4L) == 4L;
            }

            int k1;
            int l1 = k1 = 0;

            while (l1 < aint.length) {
               int l = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(aint.length, k1 + this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
               if (this.spr_u00B6_ % this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() == 0) {
                  if (flag) {
                     sprfsea sprfsea = new sprfsea();
                     sprfsea.spr_u215C__u2122__uFEFF__u2014_/* $VF was: spr⅜™﻿— */(0);
                     sprfsea.spr_u2585__u2122__uFEFF__u2014_/* $VF was: spr▅™﻿— */(4);
                     this.spr_u2026_.spr_u2509__u2122__uFEFF__u2014_/* $VF was: spr┉™﻿— */(sprfsea);
                  }

                  this.spr_u2444__u2122__uFEFF__u2014_/* $VF was: spr⑄™﻿— */(this.spr_u2026_, i1, j1, this.spr_u00B6_ / this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                  this.spr_u00A9_ = 0;
               }

               if (this.spr_u00B6_ % (this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * j1) < this.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
                  if (this.spr_u00B6_ % this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() == 0) {
                     int[] aint20 = new int[this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + 1];
                     boolean flag5 = true;
                     this.spr_u2018_ = aint20;
                  }

                  this.spr_u00B6_ = this.spr_u00B6_ + this.spr_u2122__u2122__uFEFF__u2014_/* $VF was: spr™™﻿— */(aint, k1, l, this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2026_, this.spr_u2018_, this.spr_u00A9_);
                  l1 = k1;
               } else if (this.spr_u00B6_ % (this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * j1) < this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * (j1 - 1)) {
                  if (this.spr_u00B6_ % this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() == 0) {
                     int[] aint19 = new int[this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + 1];
                     boolean flag7 = true;
                     this.spr_u201C_ = aint19;
                     this.spr_u2020_ = 0;
                  }

                  int[] aint13 = new int[1];
                  boolean flag3 = true;
                  aint13[0] = this.spr_u00A9_;
                  int[] aint6 = aint13;
                  int[] aint14 = new int[1];
                  flag3 = true;
                  aint14[0] = this.spr_u2020_;
                  int[] aint3 = aint14;
                  l1 = k1;
                  this.spr_u00B6_ = this.spr_u00B6_
                     + this.spr_u25A8__u2122__uFEFF__u2014_/* $VF was: spr▨™﻿— */(
                        aint, k1, l, this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2026_, this.spr_u2018_, aint6, this.spr_u201C_, aint3, true, false
                     );
                  this.spr_u00A9_ = aint6[0];
                  this.spr_u2020_ = aint3[0];
                  this.spr_u2018_ = this.spr_u201C_;
               } else {
                  int[] aint15 = new int[1];
                  boolean flag4 = true;
                  aint15[0] = this.spr_u00A9_;
                  int[] aint7 = aint15;
                  int[] aint16 = new int[1];
                  flag4 = true;
                  aint16[0] = this.spr_u2020_;
                  int[] aint8 = aint16;
                  l1 = k1;
                  this.spr_u00B6_ = this.spr_u00B6_
                     + this.spr_u25A8__u2122__uFEFF__u2014_/* $VF was: spr▨™﻿— */(aint, k1, l, this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2026_, this.spr_u2018_, aint7, null, aint8, true, true);
                  this.spr_u00A9_ = aint7[0];
                  this.spr_u2020_ = aint8[0];
               }

               l1 = k1 = l1 + this.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            }
            break;
         case 4:
            int i = 0;
            int j = this.spr_u252F__u00AE__uFEFF__u2014_/* $VF was: spr┯®﻿— */();
            int i2 = i;

            while (i2 < aint.length) {
               if (this.spr_u00B6_ % this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() == 0) {
                  this.spr_u00A9_ = 0;
               }

               int k = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(aint.length, i + this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
               if (this.spr_u00B6_ % (this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * j) == 0) {
                  int[] aint17 = new int[1];
                  boolean flag8 = true;
                  this.spr_u2018_ = aint17;
                  this.spr_u2018_[0] = this.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               }

               if (this.spr_u00B6_ < (this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - 1) * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                  && this.spr_u00B6_ % (this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * j) < this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * (j - 1)) {
                  if (this.spr_u00B6_ % this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() == 0) {
                     int[] aint18 = new int[this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + 1];
                     boolean flag6 = true;
                     this.spr_u201C_ = aint18;
                     this.spr_u2020_ = 0;
                  }

                  int[] aint11 = new int[1];
                  boolean flag2 = true;
                  aint11[0] = this.spr_u00A9_;
                  int[] aint4 = aint11;
                  int[] aint12 = new int[1];
                  flag2 = true;
                  aint12[0] = this.spr_u2020_;
                  int[] aint5 = aint12;
                  i2 = i;
                  this.spr_u00B6_ = this.spr_u00B6_
                     + this.spr_u25A8__u2122__uFEFF__u2014_/* $VF was: spr▨™﻿— */(
                        aint, i, k, this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2026_, this.spr_u2018_, aint4, this.spr_u201C_, aint5, false, false
                     );
                  this.spr_u00A9_ = aint4[0];
                  this.spr_u2020_ = aint5[0];
                  this.spr_u2018_ = this.spr_u201C_;
               } else {
                  int[] aint9 = new int[1];
                  boolean flag1 = true;
                  aint9[0] = this.spr_u00A9_;
                  int[] aint1 = aint9;
                  int[] aint10 = new int[1];
                  flag1 = true;
                  aint10[0] = this.spr_u2020_;
                  int[] aint2 = aint10;
                  i2 = i;
                  this.spr_u00B6_ = this.spr_u00B6_
                     + this.spr_u25A8__u2122__uFEFF__u2014_/* $VF was: spr▨™﻿— */(aint, i, k, this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2026_, this.spr_u2018_, aint1, null, aint2, true, true);
                  this.spr_u00A9_ = aint1[0];
                  this.spr_u2020_ = aint2[0];
               }

               i2 = i = i2 + this.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            }
            break;
         default:
            String s = AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("f/H0W%V3L/K`^pX`L3\u0005.J4\u00053P0U/W4@$");
            Object[] aobject = new Object[1];
            boolean flag9 = true;
            aobject[0] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2503__uFEFF__u2014_/* $VF was: spr┃﻿— */());
            throw new sprawja(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }
   }

   public spraoea(sprxhea sprxhea, int i, int j) {
      super(sprxhea, i, j);
   }

   private int spr_u25A8__u2122__uFEFF__u2014_(int[] arg0, int arg1, int arg2, int arg3, sprquea arg4, int[] arg5, int[] arg6, int[] arg7, int[] arg8, boolean arg9, boolean arg10) {
      int var12 = this.spr_u201D_.spr_u2154__u00AE__uFEFF__u2014_();
      int var13 = this.spr_u2019_;
      int var14 = 0;
      boolean var15 = false;

      int var16;
      for(int var10000 = var16 = arg1; var10000 < arg2; var10000 = var16) {
         int var17;
         int var18 = (var17 = arg0[var16]) >> 16 & 255;
         int var19 = var17 >> 8 & 255;
         int var20 = var17 & 255;
         if (sprrgga.spr_u2538__u224B_(var18 * 30 + var19 * 59 + var20 * 11 - var12) > 12750) {
            if (arg7 != null) {
               int var10004 = arg8[0];
               int var10001 = arg8[0];
               arg8[0] = var10004 + 1;
               arg7[var10001] = var13;
            }

            spraoea var28;
            if (var15) {
               var28 = this;
               spr_u215A__u2122__uFEFF__u2014_(arg4, this.spr_u201D_, var14, var13);
               var15 = false;
            } else {
               int[] var29 = new int[1];
               boolean var10002 = true;
               var29[0] = var13;
               int[] var22 = var29;
               var29 = new int[1];
               var10002 = true;
               var29[0] = this.spr_u2031_;
               int[] var23 = var29;
               var15 = spr_u2589__u2122__uFEFF__u2014_(this.spr_u203C_ - var22[0], var22, var23, arg5, arg6, arg4);
               var13 = var22[0];
               this.spr_u2031_ = var29[0];
               if (var15) {
                  var14 = var13;
               }

               var28 = this;
            }

            var28.spr_u201D_.spr_u2520__u2122__uFEFF__u2014_();
            var12 = this.spr_u201D_.spr_u2154__u00AE__uFEFF__u2014_();
            var13 = 0;
         }

         ++var13;
         ++this.spr_u203C_;
         if (this.spr_u203C_ == arg3) {
            if (arg7 != null) {
               int var38 = arg8[0];
               int var34 = arg8[0];
               arg8[0] = var38 + 1;
               arg7[var34] = var13;
            }

            spraoea var31;
            if (var15) {
               var31 = this;
               spr_u215A__u2122__uFEFF__u2014_(arg4, this.spr_u201D_, var14, var13);
               var15 = false;
            } else {
               int[] var32 = new int[1];
               boolean var36 = true;
               var32[0] = var13;
               int[] var26 = var32;
               var32 = new int[1];
               var36 = true;
               var32[0] = this.spr_u2031_;
               int[] var27 = var32;
               var15 = spr_u2589__u2122__uFEFF__u2014_(this.spr_u203C_ - var26[0], var26, var27, arg5, arg6, arg4);
               var13 = var26[0];
               this.spr_u2031_ = var32[0];
               if (var15) {
                  this.spr_u201D_.spr_u2520__u2122__uFEFF__u2014_();
                  spr_u215A__u2122__uFEFF__u2014_(arg4, this.spr_u201D_, var13, 0);
               }

               var31 = this;
            }

            var31.spr_u201D_.spr_u322F__u20E0__u2122__uFEFF__u2014_();
            var12 = this.spr_u201D_.spr_u2154__u00AE__uFEFF__u2014_();
            if (arg9) {
               arg4.spr_u25A1__u2122__uFEFF__u2014_();
            }

            arg4.spr_u25A2__u00AE__uFEFF__u2014_();
            var13 = 0;
            this.spr_u203C_ = 0;
            this.spr_u2031_ = 0;
         }

         ++var16;
      }

      this.spr_u2019_ = var13;
      return arg2 - arg1;
   }

   private int spr_u2122__u2122__uFEFF__u2014_(int[] arg0, int arg1, int arg2, int arg3, sprquea arg4, int[] arg5, int arg6) {
      int var8 = this.spr_u201D_.spr_u2154__u00AE__uFEFF__u2014_();
      int var9 = this.spr_u2019_;

      int var10;
      for(int var10000 = var10 = arg1; var10000 < arg2; var10000 = var10) {
         int var11;
         int var12 = (var11 = arg0[var10]) >> 16 & 255;
         int var13 = var11 >> 8 & 255;
         int var14 = var11 & 255;
         if (sprrgga.spr_u2538__u224B_(var12 * 30 + var13 * 59 + var14 * 11 - var8) > 12750) {
            if (arg5 != null) {
               arg5[arg6++] = var9;
            }

            spr_u00A9__u00A7__uFEFF__u2014_(arg4, this.spr_u201D_.spr_u222B__u2122__uFEFF__u2014_(), var9);
            this.spr_u201D_.spr_u2520__u2122__uFEFF__u2014_();
            var8 = this.spr_u201D_.spr_u2154__u00AE__uFEFF__u2014_();
            var9 = 0;
         }

         ++var9;
         ++this.spr_u203C_;
         if (this.spr_u203C_ == arg3) {
            if (arg5 != null) {
               arg5[arg6++] = var9;
            }

            spr_u00A9__u00A7__uFEFF__u2014_(arg4, this.spr_u201D_.spr_u222B__u2122__uFEFF__u2014_(), var9);
            arg4.spr_u25A1__u2122__uFEFF__u2014_();
            arg4.spr_u25A2__u00AE__uFEFF__u2014_();
            this.spr_u201D_.spr_u322F__u20E0__u2122__uFEFF__u2014_();
            var8 = this.spr_u201D_.spr_u2154__u00AE__uFEFF__u2014_();
            var9 = 0;
            this.spr_u203C_ = 0;
         }

         ++var10;
      }

      this.spr_u2019_ = var9;
      return arg2 - arg1;
   }


   private static void spr_u215A__u2122__uFEFF__u2014_(com.spire.presentation.packages.sprquea arg0, com.spire.presentation.packages.sprxoea arg1, int arg2, int arg3) {
      com.spire.presentation.packages.sprfsea recoveredValue0 = com.spire.presentation.packages.sprfsea.spr_u25A5__u2122__uFEFF__u2014_();
      ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue0));
      int recoveredValue2 = ((com.spire.presentation.packages.sprxoea)(arg1)).spr_u25A9__u2122__uFEFF__u2014_();
      com.spire.presentation.packages.spraoea.spr_u00A9__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprquea)(arg0), (int)(recoveredValue2), (int)(arg2));
      int recoveredValue4 = ((com.spire.presentation.packages.sprxoea)(arg1)).spr_u222B__u2122__uFEFF__u2014_();
      com.spire.presentation.packages.spraoea.spr_u00A9__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprquea)(arg0), (int)(recoveredValue4), (int)(arg3));
      return;
   }

   private void spr_u2444__u2122__uFEFF__u2014_(com.spire.presentation.packages.sprquea arg0, long arg1, int arg2, int arg3) {
      com.spire.presentation.packages.sprfsea recoveredValue1 = new com.spire.presentation.packages.sprfsea();
      com.spire.presentation.packages.sprfsea recoveredValue2 = recoveredValue1;
      ((com.spire.presentation.packages.sprfsea)(recoveredValue2)).spr_u215C__u2122__uFEFF__u2014_((int)(1));
      ((com.spire.presentation.packages.sprfsea)(recoveredValue2)).spr_u2585__u2122__uFEFF__u2014_((int)(12));
      int recoveredValue3 = (arg1 > 1L ? 1 : arg1 == 1L ? 0 : -1);
      if (recoveredValue3 != 0) {
         ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue2));
         return;
      } else {
         int recoveredValue4 = ((com.spire.presentation.packages.sprfsea)(recoveredValue2)).spr_u2243__u00A7__uFEFF__u2014_();
         int recoveredValue5 = (recoveredValue4 * 2);
         ((com.spire.presentation.packages.sprfsea)(recoveredValue2)).spr_u215C__u2122__uFEFF__u2014_((int)(recoveredValue5));
         int recoveredValue6 = (arg3 % arg2);
         if (recoveredValue6 != 0) {
            int recoveredValue7 = ((com.spire.presentation.packages.sprfsea)(recoveredValue2)).spr_u250F__u2122__uFEFF__u2014_();
            int recoveredValue8 = (recoveredValue7 + 1);
            ((com.spire.presentation.packages.sprfsea)(recoveredValue2)).spr_u2585__u2122__uFEFF__u2014_((int)(recoveredValue8));
            ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue2));
            return;
         } else {
            int recoveredValue9 = ((com.spire.presentation.packages.sprfsea)(recoveredValue2)).spr_u2243__u00A7__uFEFF__u2014_();
            int recoveredValue10 = (recoveredValue9 + 1);
            ((com.spire.presentation.packages.sprfsea)(recoveredValue2)).spr_u215C__u2122__uFEFF__u2014_((int)(recoveredValue10));
            int recoveredValue11 = ((com.spire.presentation.packages.sprfsea)(recoveredValue2)).spr_u250F__u2122__uFEFF__u2014_();
            int recoveredValue12 = (recoveredValue11 + 1);
            ((com.spire.presentation.packages.sprfsea)(recoveredValue2)).spr_u2585__u2122__uFEFF__u2014_((int)(recoveredValue12));
            ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue2));
            return;
         }
      }
   }

   private static void spr_u00A9__u00A7__uFEFF__u2014_(com.spire.presentation.packages.sprquea arg0, int arg1, int arg2) {
      if (arg1 != 0) {
         int[] recoveredValue0 = com.spire.presentation.packages.sprpwea.spr_u322B__u20E1__u2122__uFEFF__u2014_();
         int[] recoveredValue1 = recoveredValue0;
         int[] recoveredValue2 = com.spire.presentation.packages.sprpwea.spr_u257A__u2122__uFEFF__u2014_();
         com.spire.presentation.packages.sprfsea recoveredValue3 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue2), (int)(12));
         com.spire.presentation.packages.sprfsea recoveredValue4 = recoveredValue3;
         int recoveredValue5 = (int)(arg2);
         int recoveredValue6 = (int)(arg2);
         looprecoveredValue7: while (true) {
            int recoveredValue8 = ((com.spire.presentation.packages.sprfsea)(recoveredValue4)).spr_u25A5__u00AE__uFEFF__u2014_();
            if (recoveredValue6 < recoveredValue8) {
               int[] recoveredValue9 = com.spire.presentation.packages.sprpwea.spr_u257A__u2122__uFEFF__u2014_();
               com.spire.presentation.packages.sprfsea recoveredValue10 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue9), (int)(0));
               com.spire.presentation.packages.sprfsea recoveredValue11 = recoveredValue10;
               int recoveredValue12 = ((com.spire.presentation.packages.sprfsea)(recoveredValue11)).spr_u25A5__u00AE__uFEFF__u2014_();
               if (recoveredValue5 < recoveredValue12) {
                  com.spire.presentation.packages.sprfsea recoveredValue13 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue1), (int)(64));
                  com.spire.presentation.packages.sprfsea recoveredValue14 = recoveredValue13;
                  int recoveredValue15 = ((com.spire.presentation.packages.sprfsea)(recoveredValue14)).spr_u25A5__u00AE__uFEFF__u2014_();
                  if (recoveredValue5 < recoveredValue15) {
                     com.spire.presentation.packages.sprfsea recoveredValue16 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue1), (int)(recoveredValue5));
                     com.spire.presentation.packages.sprfsea recoveredValue17 = recoveredValue16;
                     ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue17));
                     return;
                  } else {
                     int recoveredValue18 = (recoveredValue5 >> 6);
                     int recoveredValue19 = (recoveredValue18 + 63);
                     int recoveredValue20 = recoveredValue19;
                     com.spire.presentation.packages.sprfsea recoveredValue21 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue1), (int)(recoveredValue20));
                     com.spire.presentation.packages.sprfsea recoveredValue22 = recoveredValue21;
                     ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue22));
                     int recoveredValue23 = ((com.spire.presentation.packages.sprfsea)(recoveredValue22)).spr_u25A5__u00AE__uFEFF__u2014_();
                     int recoveredValue24 = (recoveredValue5 - recoveredValue23);
                     int recoveredValue25 = recoveredValue24;
                     com.spire.presentation.packages.sprfsea recoveredValue26 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue1), (int)(recoveredValue25));
                     com.spire.presentation.packages.sprfsea recoveredValue27 = recoveredValue26;
                     ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue27));
                     return;
                  }
               } else {
                  int recoveredValue28 = (recoveredValue5 >> 6);
                  int recoveredValue29 = (recoveredValue28 - 28);
                  int recoveredValue30 = recoveredValue29;
                  int[] recoveredValue31 = com.spire.presentation.packages.sprpwea.spr_u257A__u2122__uFEFF__u2014_();
                  com.spire.presentation.packages.sprfsea recoveredValue32 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue31), (int)(recoveredValue30));
                  com.spire.presentation.packages.sprfsea recoveredValue33 = recoveredValue32;
                  ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue33));
                  int recoveredValue34 = ((com.spire.presentation.packages.sprfsea)(recoveredValue33)).spr_u25A5__u00AE__uFEFF__u2014_();
                  int recoveredValue35 = (recoveredValue5 - recoveredValue34);
                  int recoveredValue36 = recoveredValue35;
                  com.spire.presentation.packages.sprfsea recoveredValue37 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue1), (int)(64));
                  com.spire.presentation.packages.sprfsea recoveredValue38 = recoveredValue37;
                  int recoveredValue39 = ((com.spire.presentation.packages.sprfsea)(recoveredValue38)).spr_u25A5__u00AE__uFEFF__u2014_();
                  if (recoveredValue36 < recoveredValue39) {
                     com.spire.presentation.packages.sprfsea recoveredValue40 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue1), (int)(recoveredValue36));
                     com.spire.presentation.packages.sprfsea recoveredValue41 = recoveredValue40;
                     ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue41));
                     return;
                  } else {
                     int recoveredValue42 = (recoveredValue36 >> 6);
                     int recoveredValue43 = (recoveredValue42 + 63);
                     int recoveredValue44 = recoveredValue43;
                     com.spire.presentation.packages.sprfsea recoveredValue45 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue1), (int)(recoveredValue44));
                     com.spire.presentation.packages.sprfsea recoveredValue46 = recoveredValue45;
                     ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue46));
                     int recoveredValue47 = ((com.spire.presentation.packages.sprfsea)(recoveredValue46)).spr_u25A5__u00AE__uFEFF__u2014_();
                     int recoveredValue48 = (recoveredValue36 - recoveredValue47);
                     int recoveredValue49 = recoveredValue48;
                     com.spire.presentation.packages.sprfsea recoveredValue50 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue1), (int)(recoveredValue49));
                     com.spire.presentation.packages.sprfsea recoveredValue51 = recoveredValue50;
                     ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue51));
                     return;
                  }
               }
            } else {
               int recoveredValue52 = ((com.spire.presentation.packages.sprfsea)(recoveredValue4)).spr_u25A5__u00AE__uFEFF__u2014_();
               int recoveredValue53 = (recoveredValue5 - recoveredValue52);
               int recoveredValue54 = recoveredValue53;
               ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue4));
               int recoveredValue55 = (int)(recoveredValue54);
               int recoveredValue56 = (int)(recoveredValue53);
               recoveredValue5 = recoveredValue55;
               recoveredValue6 = recoveredValue56;
               continue looprecoveredValue7;
            }
         }
      } else {
         int[] recoveredValue57 = com.spire.presentation.packages.sprpwea.spr_u233B__u00A7__uFEFF__u2014_();
         int[] recoveredValue58 = recoveredValue57;
         int[] recoveredValue59 = com.spire.presentation.packages.sprpwea.spr_u257A__u2122__uFEFF__u2014_();
         com.spire.presentation.packages.sprfsea recoveredValue60 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue59), (int)(12));
         com.spire.presentation.packages.sprfsea recoveredValue61 = recoveredValue60;
         int recoveredValue62 = (int)(arg2);
         int recoveredValue63 = (int)(arg2);
         looprecoveredValue64: while (true) {
            int recoveredValue65 = ((com.spire.presentation.packages.sprfsea)(recoveredValue61)).spr_u25A5__u00AE__uFEFF__u2014_();
            if (recoveredValue63 < recoveredValue65) {
               int[] recoveredValue66 = com.spire.presentation.packages.sprpwea.spr_u257A__u2122__uFEFF__u2014_();
               com.spire.presentation.packages.sprfsea recoveredValue67 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue66), (int)(0));
               com.spire.presentation.packages.sprfsea recoveredValue68 = recoveredValue67;
               int recoveredValue69 = ((com.spire.presentation.packages.sprfsea)(recoveredValue68)).spr_u25A5__u00AE__uFEFF__u2014_();
               if (recoveredValue62 < recoveredValue69) {
                  com.spire.presentation.packages.sprfsea recoveredValue70 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue58), (int)(64));
                  com.spire.presentation.packages.sprfsea recoveredValue71 = recoveredValue70;
                  int recoveredValue72 = ((com.spire.presentation.packages.sprfsea)(recoveredValue71)).spr_u25A5__u00AE__uFEFF__u2014_();
                  if (recoveredValue62 < recoveredValue72) {
                     com.spire.presentation.packages.sprfsea recoveredValue73 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue58), (int)(recoveredValue62));
                     com.spire.presentation.packages.sprfsea recoveredValue74 = recoveredValue73;
                     ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue74));
                     return;
                  } else {
                     int recoveredValue75 = (recoveredValue62 >> 6);
                     int recoveredValue76 = (recoveredValue75 + 63);
                     int recoveredValue77 = recoveredValue76;
                     com.spire.presentation.packages.sprfsea recoveredValue78 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue58), (int)(recoveredValue77));
                     com.spire.presentation.packages.sprfsea recoveredValue79 = recoveredValue78;
                     ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue79));
                     int recoveredValue80 = ((com.spire.presentation.packages.sprfsea)(recoveredValue79)).spr_u25A5__u00AE__uFEFF__u2014_();
                     int recoveredValue81 = (recoveredValue62 - recoveredValue80);
                     int recoveredValue82 = recoveredValue81;
                     com.spire.presentation.packages.sprfsea recoveredValue83 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue58), (int)(recoveredValue82));
                     com.spire.presentation.packages.sprfsea recoveredValue84 = recoveredValue83;
                     ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue84));
                     return;
                  }
               } else {
                  int recoveredValue85 = (recoveredValue62 >> 6);
                  int recoveredValue86 = (recoveredValue85 - 28);
                  int recoveredValue87 = recoveredValue86;
                  int[] recoveredValue88 = com.spire.presentation.packages.sprpwea.spr_u257A__u2122__uFEFF__u2014_();
                  com.spire.presentation.packages.sprfsea recoveredValue89 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue88), (int)(recoveredValue87));
                  com.spire.presentation.packages.sprfsea recoveredValue90 = recoveredValue89;
                  ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue90));
                  int recoveredValue91 = ((com.spire.presentation.packages.sprfsea)(recoveredValue90)).spr_u25A5__u00AE__uFEFF__u2014_();
                  int recoveredValue92 = (recoveredValue62 - recoveredValue91);
                  int recoveredValue93 = recoveredValue92;
                  com.spire.presentation.packages.sprfsea recoveredValue94 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue58), (int)(64));
                  com.spire.presentation.packages.sprfsea recoveredValue95 = recoveredValue94;
                  int recoveredValue96 = ((com.spire.presentation.packages.sprfsea)(recoveredValue95)).spr_u25A5__u00AE__uFEFF__u2014_();
                  if (recoveredValue93 < recoveredValue96) {
                     com.spire.presentation.packages.sprfsea recoveredValue97 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue58), (int)(recoveredValue93));
                     com.spire.presentation.packages.sprfsea recoveredValue98 = recoveredValue97;
                     ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue98));
                     return;
                  } else {
                     int recoveredValue99 = (recoveredValue93 >> 6);
                     int recoveredValue100 = (recoveredValue99 + 63);
                     int recoveredValue101 = recoveredValue100;
                     com.spire.presentation.packages.sprfsea recoveredValue102 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue58), (int)(recoveredValue101));
                     com.spire.presentation.packages.sprfsea recoveredValue103 = recoveredValue102;
                     ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue103));
                     int recoveredValue104 = ((com.spire.presentation.packages.sprfsea)(recoveredValue103)).spr_u25A5__u00AE__uFEFF__u2014_();
                     int recoveredValue105 = (recoveredValue93 - recoveredValue104);
                     int recoveredValue106 = recoveredValue105;
                     com.spire.presentation.packages.sprfsea recoveredValue107 = com.spire.presentation.packages.sprfsea.spr_u2153__u00AE__uFEFF__u2014_((int[])(recoveredValue58), (int)(recoveredValue106));
                     com.spire.presentation.packages.sprfsea recoveredValue108 = recoveredValue107;
                     ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue108));
                     return;
                  }
               }
            } else {
               int recoveredValue109 = ((com.spire.presentation.packages.sprfsea)(recoveredValue61)).spr_u25A5__u00AE__uFEFF__u2014_();
               int recoveredValue110 = (recoveredValue62 - recoveredValue109);
               int recoveredValue111 = recoveredValue110;
               ((com.spire.presentation.packages.sprquea)(arg0)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue61));
               int recoveredValue112 = (int)(recoveredValue111);
               int recoveredValue113 = (int)(recoveredValue110);
               recoveredValue62 = recoveredValue112;
               recoveredValue63 = recoveredValue113;
               continue looprecoveredValue64;
            }
         }
      }
   }

   private static boolean spr_u2589__u2122__uFEFF__u2014_(int arg0, int[] arg1, int[] arg2, int[] arg3, int[] arg4, com.spire.presentation.packages.sprquea arg5) {
      int recoveredValue0 = 0;
      int recoveredValue1 = arg1[0];
      int recoveredValue2 = (arg0 + recoveredValue1);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 1;
      int recoveredValue5 = (int)(arg0);
      int recoveredValue6 = (int)(recoveredValue4);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 == 0) {
            int recoveredValue8 = arg2[0];
            int recoveredValue9 = (recoveredValue8 - recoveredValue3);
            int recoveredValue10 = recoveredValue9;
            if (recoveredValue9 < -3) {
               int recoveredValue11 = arg2[0];
               int recoveredValue12 = arg4[0];
               int recoveredValue13 = (recoveredValue12 - 1);
               arg4[0] = recoveredValue13;
               int recoveredValue14 = arg3[recoveredValue13];
               int recoveredValue15 = (recoveredValue11 - recoveredValue14);
               arg2[0] = recoveredValue15;
               int recoveredValue16 = 1;
               return ((1 & 1) != 0);
            } else {
               if (!(recoveredValue10 > 3)) {
                  com.spire.presentation.packages.sprfsea recoveredValue17 = com.spire.presentation.packages.sprfsea.spr_u21C6__u2122__uFEFF__u2014_((int)(recoveredValue10));
                  com.spire.presentation.packages.sprfsea recoveredValue18 = recoveredValue17;
                  ((com.spire.presentation.packages.sprquea)(arg5)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue18));
                  return ((recoveredValue0 & 1) != 0);
               }
               int recoveredValue19 = arg2[0];
               int recoveredValue20 = arg4[0];
               int recoveredValue21 = (recoveredValue20 - 1);
               arg4[0] = recoveredValue21;
               int recoveredValue22 = arg3[recoveredValue21];
               int recoveredValue23 = (recoveredValue19 - recoveredValue22);
               arg2[0] = recoveredValue23;
               int recoveredValue24 = 1;
               return ((1 & 1) != 0);
            }
         } else {
            int recoveredValue25 = 0;
            int recoveredValue26 = arg4[0];
            int recoveredValue27 = arg3.length;
            joinrecoveredValue28: {
      if (recoveredValue26 >= recoveredValue27) {
               
               break joinrecoveredValue28;
            } else {
               int recoveredValue30 = arg2[0];
               int recoveredValue31 = arg4[0];
               int recoveredValue32 = (recoveredValue31 + 1);
               arg4[0] = recoveredValue32;
               int recoveredValue33 = arg3[recoveredValue31];
               int recoveredValue34 = (recoveredValue30 + recoveredValue33);
               arg2[0] = recoveredValue34;
               
               break joinrecoveredValue28;
            }
            }
            int[] recoveredValue36 = (int[])(arg2);
            looprecoveredValue37: while (true) {
               int recoveredValue38 = recoveredValue36[0];
               if (recoveredValue38 <= recoveredValue5) {
                  int recoveredValue39 = (int)(recoveredValue5);
                  looprecoveredValue40: while (true) {
                     if (recoveredValue39 <= 0) {
                        int recoveredValue41 = arg2[0];
                        int recoveredValue42 = recoveredValue41;
                        int recoveredValue43 = arg4[0];
                        int recoveredValue44 = arg3.length;
                        int recoveredValue52;
                        joinrecoveredValue45: {
                  if (recoveredValue43 >= recoveredValue44) {
                           recoveredValue52 = (int)(recoveredValue42);
                           break joinrecoveredValue45;
                        } else {
                           int recoveredValue47 = arg4[0];
                           int recoveredValue48 = arg3[recoveredValue47];
                           int recoveredValue49 = (recoveredValue42 + recoveredValue48);
                           int recoveredValue50 = recoveredValue49;
                           recoveredValue52 = (int)(recoveredValue50);
                           break joinrecoveredValue45;
                        }
                        }
                        if (recoveredValue52 >= recoveredValue3) {
                           int recoveredValue53 = (int)(recoveredValue5);
                           int recoveredValue54 = (int)(recoveredValue25);
                           recoveredValue5 = recoveredValue53;
                           recoveredValue6 = recoveredValue54;
                           continue looprecoveredValue7;
                        } else {
                           com.spire.presentation.packages.sprfsea recoveredValue55 = com.spire.presentation.packages.sprfsea.spr_u00AE__u2122__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprquea)(arg5)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue55));
                           int recoveredValue56 = arg1[0];
                           int recoveredValue57 = (recoveredValue52 - recoveredValue5);
                           int recoveredValue58 = (recoveredValue56 - recoveredValue57);
                           arg1[0] = recoveredValue58;
                           int recoveredValue59 = recoveredValue52;
                           arg2[0] = recoveredValue52;
                           int recoveredValue60 = arg4[0];
                           int recoveredValue61 = (recoveredValue60 + 1);
                           arg4[0] = recoveredValue61;
                           int recoveredValue62 = 1;
                           int recoveredValue63 = (int)(recoveredValue59);
                           int recoveredValue64 = (int)(recoveredValue62);
                           recoveredValue5 = recoveredValue63;
                           recoveredValue6 = recoveredValue64;
                           continue looprecoveredValue7;
                        }
                     } else {
                        int recoveredValue65 = arg2[0];
                        if (recoveredValue65 > recoveredValue5) {
                           int recoveredValue66 = arg2[0];
                           int recoveredValue67 = recoveredValue66;
                           int recoveredValue68 = arg4[0];
                           int recoveredValue69 = arg3.length;
                           int recoveredValue77;
                           joinrecoveredValue70: {
                     if (recoveredValue68 >= recoveredValue69) {
                              recoveredValue77 = (int)(recoveredValue67);
                              break joinrecoveredValue70;
                           } else {
                              int recoveredValue72 = arg4[0];
                              int recoveredValue73 = arg3[recoveredValue72];
                              int recoveredValue74 = (recoveredValue67 + recoveredValue73);
                              int recoveredValue75 = recoveredValue74;
                              recoveredValue77 = (int)(recoveredValue75);
                              break joinrecoveredValue70;
                           }
                           }
                           if (recoveredValue77 >= recoveredValue3) {
                              int recoveredValue78 = (int)(recoveredValue5);
                              int recoveredValue79 = (int)(recoveredValue25);
                              recoveredValue5 = recoveredValue78;
                              recoveredValue6 = recoveredValue79;
                              continue looprecoveredValue7;
                           } else {
                              com.spire.presentation.packages.sprfsea recoveredValue80 = com.spire.presentation.packages.sprfsea.spr_u00AE__u2122__uFEFF__u2014_();
                              ((com.spire.presentation.packages.sprquea)(arg5)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue80));
                              int recoveredValue81 = arg1[0];
                              int recoveredValue82 = (recoveredValue77 - recoveredValue5);
                              int recoveredValue83 = (recoveredValue81 - recoveredValue82);
                              arg1[0] = recoveredValue83;
                              int recoveredValue84 = recoveredValue77;
                              arg2[0] = recoveredValue77;
                              int recoveredValue85 = arg4[0];
                              int recoveredValue86 = (recoveredValue85 + 1);
                              arg4[0] = recoveredValue86;
                              int recoveredValue87 = 1;
                              int recoveredValue88 = (int)(recoveredValue84);
                              int recoveredValue89 = (int)(recoveredValue87);
                              recoveredValue5 = recoveredValue88;
                              recoveredValue6 = recoveredValue89;
                              continue looprecoveredValue7;
                           }
                        } else {
                           int recoveredValue90 = arg4[0];
                           int recoveredValue91 = arg3.length;
                           int recoveredValue92 = (recoveredValue91 - 1);
                           if (recoveredValue90 >= recoveredValue92) {
                              int recoveredValue93 = arg2[0];
                              int recoveredValue94 = recoveredValue93;
                              int recoveredValue95 = arg4[0];
                              int recoveredValue96 = arg3.length;
                              int recoveredValue104;
                              joinrecoveredValue97: {
                        if (recoveredValue95 >= recoveredValue96) {
                                 recoveredValue104 = (int)(recoveredValue94);
                                 break joinrecoveredValue97;
                              } else {
                                 int recoveredValue99 = arg4[0];
                                 int recoveredValue100 = arg3[recoveredValue99];
                                 int recoveredValue101 = (recoveredValue94 + recoveredValue100);
                                 int recoveredValue102 = recoveredValue101;
                                 recoveredValue104 = (int)(recoveredValue102);
                                 break joinrecoveredValue97;
                              }
                              }
                              if (recoveredValue104 >= recoveredValue3) {
                                 int recoveredValue105 = (int)(recoveredValue5);
                                 int recoveredValue106 = (int)(recoveredValue25);
                                 recoveredValue5 = recoveredValue105;
                                 recoveredValue6 = recoveredValue106;
                                 continue looprecoveredValue7;
                              } else {
                                 com.spire.presentation.packages.sprfsea recoveredValue107 = com.spire.presentation.packages.sprfsea.spr_u00AE__u2122__uFEFF__u2014_();
                                 ((com.spire.presentation.packages.sprquea)(arg5)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue107));
                                 int recoveredValue108 = arg1[0];
                                 int recoveredValue109 = (recoveredValue104 - recoveredValue5);
                                 int recoveredValue110 = (recoveredValue108 - recoveredValue109);
                                 arg1[0] = recoveredValue110;
                                 int recoveredValue111 = recoveredValue104;
                                 arg2[0] = recoveredValue104;
                                 int recoveredValue112 = arg4[0];
                                 int recoveredValue113 = (recoveredValue112 + 1);
                                 arg4[0] = recoveredValue113;
                                 int recoveredValue114 = 1;
                                 int recoveredValue115 = (int)(recoveredValue111);
                                 int recoveredValue116 = (int)(recoveredValue114);
                                 recoveredValue5 = recoveredValue115;
                                 recoveredValue6 = recoveredValue116;
                                 continue looprecoveredValue7;
                              }
                           } else {
                              int recoveredValue117 = arg2[0];
                              int recoveredValue118 = arg4[0];
                              int recoveredValue119 = (recoveredValue118 + 1);
                              arg4[0] = recoveredValue119;
                              int recoveredValue120 = arg3[recoveredValue118];
                              int recoveredValue121 = (recoveredValue117 + recoveredValue120);
                              arg2[0] = recoveredValue121;
                              int recoveredValue122 = arg2[0];
                              int recoveredValue123 = arg4[0];
                              int recoveredValue124 = (recoveredValue123 + 1);
                              arg4[0] = recoveredValue124;
                              int recoveredValue125 = arg3[recoveredValue123];
                              int recoveredValue126 = (recoveredValue122 + recoveredValue125);
                              arg2[0] = recoveredValue126;
                              int recoveredValue127 = (int)(recoveredValue5);
                              recoveredValue39 = recoveredValue127;
                              continue looprecoveredValue40;
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue128 = arg4[0];
                  if (recoveredValue128 <= 2) {
                     int recoveredValue129 = (int)(recoveredValue5);
                     looprecoveredValue130: while (true) {
                        if (recoveredValue129 <= 0) {
                           int recoveredValue131 = arg2[0];
                           int recoveredValue132 = recoveredValue131;
                           int recoveredValue133 = arg4[0];
                           int recoveredValue134 = arg3.length;
                           int recoveredValue142;
                           joinrecoveredValue135: {
                     if (recoveredValue133 >= recoveredValue134) {
                              recoveredValue142 = (int)(recoveredValue132);
                              break joinrecoveredValue135;
                           } else {
                              int recoveredValue137 = arg4[0];
                              int recoveredValue138 = arg3[recoveredValue137];
                              int recoveredValue139 = (recoveredValue132 + recoveredValue138);
                              int recoveredValue140 = recoveredValue139;
                              recoveredValue142 = (int)(recoveredValue140);
                              break joinrecoveredValue135;
                           }
                           }
                           if (recoveredValue142 >= recoveredValue3) {
                              int recoveredValue143 = (int)(recoveredValue5);
                              int recoveredValue144 = (int)(recoveredValue25);
                              recoveredValue5 = recoveredValue143;
                              recoveredValue6 = recoveredValue144;
                              continue looprecoveredValue7;
                           } else {
                              com.spire.presentation.packages.sprfsea recoveredValue145 = com.spire.presentation.packages.sprfsea.spr_u00AE__u2122__uFEFF__u2014_();
                              ((com.spire.presentation.packages.sprquea)(arg5)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue145));
                              int recoveredValue146 = arg1[0];
                              int recoveredValue147 = (recoveredValue142 - recoveredValue5);
                              int recoveredValue148 = (recoveredValue146 - recoveredValue147);
                              arg1[0] = recoveredValue148;
                              int recoveredValue149 = recoveredValue142;
                              arg2[0] = recoveredValue142;
                              int recoveredValue150 = arg4[0];
                              int recoveredValue151 = (recoveredValue150 + 1);
                              arg4[0] = recoveredValue151;
                              int recoveredValue152 = 1;
                              int recoveredValue153 = (int)(recoveredValue149);
                              int recoveredValue154 = (int)(recoveredValue152);
                              recoveredValue5 = recoveredValue153;
                              recoveredValue6 = recoveredValue154;
                              continue looprecoveredValue7;
                           }
                        } else {
                           int recoveredValue155 = arg2[0];
                           if (recoveredValue155 > recoveredValue5) {
                              int recoveredValue156 = arg2[0];
                              int recoveredValue157 = recoveredValue156;
                              int recoveredValue158 = arg4[0];
                              int recoveredValue159 = arg3.length;
                              int recoveredValue167;
                              joinrecoveredValue160: {
                        if (recoveredValue158 >= recoveredValue159) {
                                 recoveredValue167 = (int)(recoveredValue157);
                                 break joinrecoveredValue160;
                              } else {
                                 int recoveredValue162 = arg4[0];
                                 int recoveredValue163 = arg3[recoveredValue162];
                                 int recoveredValue164 = (recoveredValue157 + recoveredValue163);
                                 int recoveredValue165 = recoveredValue164;
                                 recoveredValue167 = (int)(recoveredValue165);
                                 break joinrecoveredValue160;
                              }
                              }
                              if (recoveredValue167 >= recoveredValue3) {
                                 int recoveredValue168 = (int)(recoveredValue5);
                                 int recoveredValue169 = (int)(recoveredValue25);
                                 recoveredValue5 = recoveredValue168;
                                 recoveredValue6 = recoveredValue169;
                                 continue looprecoveredValue7;
                              } else {
                                 com.spire.presentation.packages.sprfsea recoveredValue170 = com.spire.presentation.packages.sprfsea.spr_u00AE__u2122__uFEFF__u2014_();
                                 ((com.spire.presentation.packages.sprquea)(arg5)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue170));
                                 int recoveredValue171 = arg1[0];
                                 int recoveredValue172 = (recoveredValue167 - recoveredValue5);
                                 int recoveredValue173 = (recoveredValue171 - recoveredValue172);
                                 arg1[0] = recoveredValue173;
                                 int recoveredValue174 = recoveredValue167;
                                 arg2[0] = recoveredValue167;
                                 int recoveredValue175 = arg4[0];
                                 int recoveredValue176 = (recoveredValue175 + 1);
                                 arg4[0] = recoveredValue176;
                                 int recoveredValue177 = 1;
                                 int recoveredValue178 = (int)(recoveredValue174);
                                 int recoveredValue179 = (int)(recoveredValue177);
                                 recoveredValue5 = recoveredValue178;
                                 recoveredValue6 = recoveredValue179;
                                 continue looprecoveredValue7;
                              }
                           } else {
                              int recoveredValue180 = arg4[0];
                              int recoveredValue181 = arg3.length;
                              int recoveredValue182 = (recoveredValue181 - 1);
                              if (recoveredValue180 >= recoveredValue182) {
                                 int recoveredValue183 = arg2[0];
                                 int recoveredValue184 = recoveredValue183;
                                 int recoveredValue185 = arg4[0];
                                 int recoveredValue186 = arg3.length;
                                 int recoveredValue194;
                                 joinrecoveredValue187: {
                           if (recoveredValue185 >= recoveredValue186) {
                                    recoveredValue194 = (int)(recoveredValue184);
                                    break joinrecoveredValue187;
                                 } else {
                                    int recoveredValue189 = arg4[0];
                                    int recoveredValue190 = arg3[recoveredValue189];
                                    int recoveredValue191 = (recoveredValue184 + recoveredValue190);
                                    int recoveredValue192 = recoveredValue191;
                                    recoveredValue194 = (int)(recoveredValue192);
                                    break joinrecoveredValue187;
                                 }
                                 }
                                 if (recoveredValue194 >= recoveredValue3) {
                                    int recoveredValue195 = (int)(recoveredValue5);
                                    int recoveredValue196 = (int)(recoveredValue25);
                                    recoveredValue5 = recoveredValue195;
                                    recoveredValue6 = recoveredValue196;
                                    continue looprecoveredValue7;
                                 } else {
                                    com.spire.presentation.packages.sprfsea recoveredValue197 = com.spire.presentation.packages.sprfsea.spr_u00AE__u2122__uFEFF__u2014_();
                                    ((com.spire.presentation.packages.sprquea)(arg5)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue197));
                                    int recoveredValue198 = arg1[0];
                                    int recoveredValue199 = (recoveredValue194 - recoveredValue5);
                                    int recoveredValue200 = (recoveredValue198 - recoveredValue199);
                                    arg1[0] = recoveredValue200;
                                    int recoveredValue201 = recoveredValue194;
                                    arg2[0] = recoveredValue194;
                                    int recoveredValue202 = arg4[0];
                                    int recoveredValue203 = (recoveredValue202 + 1);
                                    arg4[0] = recoveredValue203;
                                    int recoveredValue204 = 1;
                                    int recoveredValue205 = (int)(recoveredValue201);
                                    int recoveredValue206 = (int)(recoveredValue204);
                                    recoveredValue5 = recoveredValue205;
                                    recoveredValue6 = recoveredValue206;
                                    continue looprecoveredValue7;
                                 }
                              } else {
                                 int recoveredValue207 = arg2[0];
                                 int recoveredValue208 = arg4[0];
                                 int recoveredValue209 = (recoveredValue208 + 1);
                                 arg4[0] = recoveredValue209;
                                 int recoveredValue210 = arg3[recoveredValue208];
                                 int recoveredValue211 = (recoveredValue207 + recoveredValue210);
                                 arg2[0] = recoveredValue211;
                                 int recoveredValue212 = arg2[0];
                                 int recoveredValue213 = arg4[0];
                                 int recoveredValue214 = (recoveredValue213 + 1);
                                 arg4[0] = recoveredValue214;
                                 int recoveredValue215 = arg3[recoveredValue213];
                                 int recoveredValue216 = (recoveredValue212 + recoveredValue215);
                                 arg2[0] = recoveredValue216;
                                 int recoveredValue217 = (int)(recoveredValue5);
                                 recoveredValue129 = recoveredValue217;
                                 continue looprecoveredValue130;
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue218 = arg2[0];
                     int recoveredValue219 = arg4[0];
                     int recoveredValue220 = (recoveredValue219 - 1);
                     int recoveredValue221 = arg3[recoveredValue220];
                     int recoveredValue222 = (recoveredValue218 - recoveredValue221);
                     int recoveredValue223 = arg4[0];
                     int recoveredValue224 = (recoveredValue223 - 2);
                     int recoveredValue225 = arg3[recoveredValue224];
                     int recoveredValue226 = (recoveredValue222 - recoveredValue225);
                     if (recoveredValue226 <= recoveredValue5) {
                        int recoveredValue227 = (int)(recoveredValue5);
                        looprecoveredValue228: while (true) {
                           if (recoveredValue227 <= 0) {
                              int recoveredValue229 = arg2[0];
                              int recoveredValue230 = recoveredValue229;
                              int recoveredValue231 = arg4[0];
                              int recoveredValue232 = arg3.length;
                              int recoveredValue240;
                              joinrecoveredValue233: {
                        if (recoveredValue231 >= recoveredValue232) {
                                 recoveredValue240 = (int)(recoveredValue230);
                                 break joinrecoveredValue233;
                              } else {
                                 int recoveredValue235 = arg4[0];
                                 int recoveredValue236 = arg3[recoveredValue235];
                                 int recoveredValue237 = (recoveredValue230 + recoveredValue236);
                                 int recoveredValue238 = recoveredValue237;
                                 recoveredValue240 = (int)(recoveredValue238);
                                 break joinrecoveredValue233;
                              }
                              }
                              if (recoveredValue240 >= recoveredValue3) {
                                 int recoveredValue241 = (int)(recoveredValue5);
                                 int recoveredValue242 = (int)(recoveredValue25);
                                 recoveredValue5 = recoveredValue241;
                                 recoveredValue6 = recoveredValue242;
                                 continue looprecoveredValue7;
                              } else {
                                 com.spire.presentation.packages.sprfsea recoveredValue243 = com.spire.presentation.packages.sprfsea.spr_u00AE__u2122__uFEFF__u2014_();
                                 ((com.spire.presentation.packages.sprquea)(arg5)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue243));
                                 int recoveredValue244 = arg1[0];
                                 int recoveredValue245 = (recoveredValue240 - recoveredValue5);
                                 int recoveredValue246 = (recoveredValue244 - recoveredValue245);
                                 arg1[0] = recoveredValue246;
                                 int recoveredValue247 = recoveredValue240;
                                 arg2[0] = recoveredValue240;
                                 int recoveredValue248 = arg4[0];
                                 int recoveredValue249 = (recoveredValue248 + 1);
                                 arg4[0] = recoveredValue249;
                                 int recoveredValue250 = 1;
                                 int recoveredValue251 = (int)(recoveredValue247);
                                 int recoveredValue252 = (int)(recoveredValue250);
                                 recoveredValue5 = recoveredValue251;
                                 recoveredValue6 = recoveredValue252;
                                 continue looprecoveredValue7;
                              }
                           } else {
                              int recoveredValue253 = arg2[0];
                              if (recoveredValue253 > recoveredValue5) {
                                 int recoveredValue254 = arg2[0];
                                 int recoveredValue255 = recoveredValue254;
                                 int recoveredValue256 = arg4[0];
                                 int recoveredValue257 = arg3.length;
                                 int recoveredValue265;
                                 joinrecoveredValue258: {
                           if (recoveredValue256 >= recoveredValue257) {
                                    recoveredValue265 = (int)(recoveredValue255);
                                    break joinrecoveredValue258;
                                 } else {
                                    int recoveredValue260 = arg4[0];
                                    int recoveredValue261 = arg3[recoveredValue260];
                                    int recoveredValue262 = (recoveredValue255 + recoveredValue261);
                                    int recoveredValue263 = recoveredValue262;
                                    recoveredValue265 = (int)(recoveredValue263);
                                    break joinrecoveredValue258;
                                 }
                                 }
                                 if (recoveredValue265 >= recoveredValue3) {
                                    int recoveredValue266 = (int)(recoveredValue5);
                                    int recoveredValue267 = (int)(recoveredValue25);
                                    recoveredValue5 = recoveredValue266;
                                    recoveredValue6 = recoveredValue267;
                                    continue looprecoveredValue7;
                                 } else {
                                    com.spire.presentation.packages.sprfsea recoveredValue268 = com.spire.presentation.packages.sprfsea.spr_u00AE__u2122__uFEFF__u2014_();
                                    ((com.spire.presentation.packages.sprquea)(arg5)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue268));
                                    int recoveredValue269 = arg1[0];
                                    int recoveredValue270 = (recoveredValue265 - recoveredValue5);
                                    int recoveredValue271 = (recoveredValue269 - recoveredValue270);
                                    arg1[0] = recoveredValue271;
                                    int recoveredValue272 = recoveredValue265;
                                    arg2[0] = recoveredValue265;
                                    int recoveredValue273 = arg4[0];
                                    int recoveredValue274 = (recoveredValue273 + 1);
                                    arg4[0] = recoveredValue274;
                                    int recoveredValue275 = 1;
                                    int recoveredValue276 = (int)(recoveredValue272);
                                    int recoveredValue277 = (int)(recoveredValue275);
                                    recoveredValue5 = recoveredValue276;
                                    recoveredValue6 = recoveredValue277;
                                    continue looprecoveredValue7;
                                 }
                              } else {
                                 int recoveredValue278 = arg4[0];
                                 int recoveredValue279 = arg3.length;
                                 int recoveredValue280 = (recoveredValue279 - 1);
                                 if (recoveredValue278 >= recoveredValue280) {
                                    int recoveredValue281 = arg2[0];
                                    int recoveredValue282 = recoveredValue281;
                                    int recoveredValue283 = arg4[0];
                                    int recoveredValue284 = arg3.length;
                                    int recoveredValue292;
                                    joinrecoveredValue285: {
                              if (recoveredValue283 >= recoveredValue284) {
                                       recoveredValue292 = (int)(recoveredValue282);
                                       break joinrecoveredValue285;
                                    } else {
                                       int recoveredValue287 = arg4[0];
                                       int recoveredValue288 = arg3[recoveredValue287];
                                       int recoveredValue289 = (recoveredValue282 + recoveredValue288);
                                       int recoveredValue290 = recoveredValue289;
                                       recoveredValue292 = (int)(recoveredValue290);
                                       break joinrecoveredValue285;
                                    }
                                    }
                                    if (recoveredValue292 >= recoveredValue3) {
                                       int recoveredValue293 = (int)(recoveredValue5);
                                       int recoveredValue294 = (int)(recoveredValue25);
                                       recoveredValue5 = recoveredValue293;
                                       recoveredValue6 = recoveredValue294;
                                       continue looprecoveredValue7;
                                    } else {
                                       com.spire.presentation.packages.sprfsea recoveredValue295 = com.spire.presentation.packages.sprfsea.spr_u00AE__u2122__uFEFF__u2014_();
                                       ((com.spire.presentation.packages.sprquea)(arg5)).spr_u2509__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprfsea)(recoveredValue295));
                                       int recoveredValue296 = arg1[0];
                                       int recoveredValue297 = (recoveredValue292 - recoveredValue5);
                                       int recoveredValue298 = (recoveredValue296 - recoveredValue297);
                                       arg1[0] = recoveredValue298;
                                       int recoveredValue299 = recoveredValue292;
                                       arg2[0] = recoveredValue292;
                                       int recoveredValue300 = arg4[0];
                                       int recoveredValue301 = (recoveredValue300 + 1);
                                       arg4[0] = recoveredValue301;
                                       int recoveredValue302 = 1;
                                       int recoveredValue303 = (int)(recoveredValue299);
                                       int recoveredValue304 = (int)(recoveredValue302);
                                       recoveredValue5 = recoveredValue303;
                                       recoveredValue6 = recoveredValue304;
                                       continue looprecoveredValue7;
                                    }
                                 } else {
                                    int recoveredValue305 = arg2[0];
                                    int recoveredValue306 = arg4[0];
                                    int recoveredValue307 = (recoveredValue306 + 1);
                                    arg4[0] = recoveredValue307;
                                    int recoveredValue308 = arg3[recoveredValue306];
                                    int recoveredValue309 = (recoveredValue305 + recoveredValue308);
                                    arg2[0] = recoveredValue309;
                                    int recoveredValue310 = arg2[0];
                                    int recoveredValue311 = arg4[0];
                                    int recoveredValue312 = (recoveredValue311 + 1);
                                    arg4[0] = recoveredValue312;
                                    int recoveredValue313 = arg3[recoveredValue311];
                                    int recoveredValue314 = (recoveredValue310 + recoveredValue313);
                                    arg2[0] = recoveredValue314;
                                    int recoveredValue315 = (int)(recoveredValue5);
                                    recoveredValue227 = recoveredValue315;
                                    continue looprecoveredValue228;
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue316 = arg2[0];
                        int recoveredValue317 = arg4[0];
                        int recoveredValue318 = (recoveredValue317 - 1);
                        int recoveredValue319 = arg3[recoveredValue318];
                        int recoveredValue320 = arg4[0];
                        int recoveredValue321 = (recoveredValue320 - 2);
                        int recoveredValue322 = arg3[recoveredValue321];
                        int recoveredValue323 = (recoveredValue319 + recoveredValue322);
                        int recoveredValue324 = (recoveredValue316 - recoveredValue323);
                        arg2[0] = recoveredValue324;
                        int recoveredValue325 = arg4[0];
                        int recoveredValue326 = (recoveredValue325 - 2);
                        arg4[0] = recoveredValue326;
                        int[] recoveredValue327 = (int[])(arg2);
                        recoveredValue36 = recoveredValue327;
                        continue looprecoveredValue37;
                     }
                  }
               }
            }
         }
      }
   }
}
