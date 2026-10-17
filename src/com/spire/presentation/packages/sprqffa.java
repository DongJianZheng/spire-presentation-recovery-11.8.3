package com.spire.presentation.packages;


import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprgefa;
import com.spire.presentation.packages.sprgmfa;
import com.spire.presentation.packages.sprhqba;
import com.spire.presentation.packages.sprkkfa;
import com.spire.presentation.packages.sprppba;
public abstract class sprqffa extends sprgefa {
   private sprkkfa[] spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2020_;
   private boolean spr_u203C_ = true;
   private int spr_u201D_;
   private int spr_u2031_;

   public sprqffa(int i, int j) {
      super(i, j);
   }

   public sprgmfa spr_u2507__u2018__uFEFF__u2014_/* $VF was: spr┇‘﻿— */() {
      return this.spr_u258C__u215D_/* $VF was: spr▌⅝ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public abstract sprgmfa spr_u258C__u215D_/* $VF was: spr▌⅝ */();

   public sprgmfa spr_u2449__u2018__uFEFF__u2014_/* $VF was: spr⑉‘﻿— */(byte[] abyte, int i) {
      String s = null;
      boolean flag = true;
      int j = 0;
      boolean flag1;
      if (this.spr_u203C_) {
         sprgmfa sprgmfax;
         sprqffa sprqffax;
         if (!(sprgmfax = this.spr_u2507__u2018__uFEFF__u2014_/* $VF was: spr┇‘﻿— */().spr_u215C__u2530_/* $VF was: spr⅜┰ */()).spr_u203C_) {
            flag = false;
            s = sprgmfax.spr_u2026_;
            sprqffax = this;
         } else {
            int k;
            if ((k = sprgmfax.spr_u201D_) == this.spr_u2154__u2018__uFEFF__u2014_/* $VF was: spr⅔‘﻿— */()) {
               sprqffax = this;
               this.spr_u2026__u2019__uFEFF__u2014_/* $VF was: spr…’﻿— */();
               this.spr_u2019_ = spr_u2247__u2019__uFEFF__u2014_/* $VF was: spr≇’﻿— */(4096 - this.spr_u252B__u2018__uFEFF__u2014_/* $VF was: spr┫‘﻿— */());
               this.spr_u201C_ = 0;
               this.spr_u2020_ = -1;
               this.spr_u00B6_ = 1 << this.spr_uFE3C__u2019__uFEFF__u2014_/* $VF was: spr︼’﻿— */();
            } else if (k == this.spr_u2157__u2018__uFEFF__u2014_/* $VF was: spr⅗‘﻿— */()) {
               i = 0;
               sprqffax = this;
            } else {
               flag = false;
               s = sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006u)x%p``/4$q#{$qn4\u0014|%4&}2g44#{-d2q3g){.4#{$q`g({5x$4\"q`(\u0003W~:`@!v,q`}34.{442q!p9:");
               sprqffax = this;
            }
         }

         sprqffax.spr_u203C_ = false;
         flag1 = flag;
      } else {
         int[] aint7 = new int[1];
         boolean flag6 = true;
         aint7[0] = j;
         int[] aint2 = aint7;
         this.spr_u2031__u2018__uFEFF__u2014_/* $VF was: spr‱‘﻿— */(abyte, aint2, i);
         j = aint7[0];
         flag1 = flag;
      }

      if (flag1) {
         while (j < i) {
            if (this.spr_u201C_ >= this.spr_u2538__u2018__uFEFF__u2014_/* $VF was: spr┸‘﻿— */()) {
               this.spr_u2501__u2019__uFEFF__u2014_/* $VF was: spr━’﻿— */();
            }

            sprgmfa sprgmfaxx;
            if (!(sprgmfaxx = this.spr_u258C__u215D_/* $VF was: spr▌⅝ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */()).spr_u203C_) {
               flag = false;
               s = sprgmfaxx.spr_u2026_;
               break;
            }

            int l;
            if ((l = sprgmfaxx.spr_u201D_) == this.spr_u2154__u2018__uFEFF__u2014_/* $VF was: spr⅔‘﻿— */()) {
               this.spr_u2026__u2019__uFEFF__u2014_/* $VF was: spr…’﻿— */();
               this.spr_u2020_ = -1;
               this.spr_u201C_ = 0;
            } else {
               if (l == this.spr_u2157__u2018__uFEFF__u2014_/* $VF was: spr⅗‘﻿— */()) {
                  break;
               }

               if (l < this.spr_u2154__u2018__uFEFF__u2014_/* $VF was: spr⅔‘﻿— */()) {
                  byte b0 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(l, 9);
                  abyte[j++] = b0;
                  int[] aint8 = new int[1];
                  boolean flag2 = true;
                  aint8[0] = this.spr_u201C_;
                  int[] aint = aint8;
                  spr_u21A1__u2018__uFEFF__u2014_/* $VF was: spr↡‘﻿— */(b0, this.spr_u2019_, aint, this.spr_u2020_, this.spr_u00B6_);
                  this.spr_u201C_ = aint[0];
                  this.spr_u2020_ = l;
               } else {
                  int i1;
                  sprqffa sprqffa;
                  if ((i1 = l - this.spr_u252B__u2018__uFEFF__u2014_/* $VF was: spr┫‘﻿— */()) < this.spr_u201C_) {
                     int[] aint9 = new int[1];
                     boolean flag3 = true;
                     aint9[0] = j;
                     int[] aint3 = aint9;
                     sprqffa = this;
                     byte b1 = this.spr_u244A__u2019__uFEFF__u2014_/* $VF was: spr⑊’﻿— */(i1, abyte, aint3, i);
                     j = aint9[0];
                     int[] aint13 = new int[1];
                     boolean flag8 = true;
                     aint13[0] = this.spr_u201C_;
                     int[] aint1 = aint13;
                     spr_u21A1__u2018__uFEFF__u2014_/* $VF was: spr↡‘﻿— */(b1, this.spr_u2019_, aint1, this.spr_u2020_, this.spr_u00B6_);
                     this.spr_u201C_ = aint1[0];
                  } else {
                     i1 = this.spr_u201C_;
                     if (this.spr_u2020_ >= this.spr_u00B6_) {
                        sprkkfa sprkkfa = this.spr_u2019_[this.spr_u2020_ - this.spr_u00B6_].spr_u215C__u2530_/* $VF was: spr⅜┰ */();
                        int[] aint12 = new int[1];
                        boolean flag7 = true;
                        aint12[0] = this.spr_u201C_;
                        int[] aint6 = aint12;
                        spr_u21A1__u2018__uFEFF__u2014_/* $VF was: spr↡‘﻿— */(sprkkfa.spr_u203C_, this.spr_u2019_, aint6, this.spr_u2020_, this.spr_u00B6_);
                        this.spr_u201C_ = aint12[0];
                     } else {
                        if (this.spr_u2020_ < 0) {
                           flag = false;
                           s = sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                              "oW^\u001f]VILO\u001fXPVOIZHL^[\u001b\\T[^\u001fRL\u001bVU\\TMIZXK\u0015\u001fhKIVUX\u001bKZ]WZ\u001bVH\u001fUPO\u001fXM^^OZ_\u001fBZO\u0011"
                           );
                           break;
                        }

                        int[] aint10 = new int[1];
                        boolean flag4 = true;
                        aint10[0] = this.spr_u201C_;
                        int[] aint4 = aint10;
                        spr_u21A1__u2018__uFEFF__u2014_/* $VF was: spr↡‘﻿— */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(this.spr_u2020_, 9), this.spr_u2019_, aint4, this.spr_u2020_, this.spr_u00B6_);
                        this.spr_u201C_ = aint10[0];
                     }

                     int[] aint11 = new int[1];
                     boolean flag5 = true;
                     aint11[0] = j;
                     int[] aint5 = aint11;
                     sprqffa = this;
                     this.spr_u244A__u2019__uFEFF__u2014_/* $VF was: spr⑊’﻿— */(this.spr_u201C_ - 1, abyte, aint5, i);
                     j = aint5[0];
                  }

                  sprqffa.spr_u2020_ = this.spr_u00B6_ + i1;
               }
            }
         }
      }

      sprgmfa sprgmfa = new sprgmfa();
      sprgmfa.spr_u203C_ = flag;
      sprgmfa.spr_u201D_ = j;
      sprgmfa.spr_u2026_ = s;
      return sprgmfa;
   }

   public void spr_u2555__u2018__uFEFF__u2014_/* $VF was: spr╕‘﻿— */() {
   }

   private static void spr_u21A1__u2018__uFEFF__u2014_(byte arg0, sprkkfa[] arg1, int[] arg2, int arg3, int arg4) {
      if (arg2[0] < arg1.length) {
         if (arg3 >= arg4) {
            int var8 = arg3 - arg4;
            sprkkfa var6 = arg1[var8].spr_u215C__u2530_();
            sprkkfa var7 = new sprkkfa();
            var7.spr_u2031_ = (byte)arg0;
            var7.spr_u201D_ = var6.spr_u201D_ + 1;
            var7.spr_u2026_ = arg2[0] - var8;
            var7.spr_u203C_ = var6.spr_u203C_;
            var7.spr_u25A8__u2018__uFEFF__u2014_(arg1[arg2[0]++]);
            return;
         }

         if (arg3 >= 0) {
            sprkkfa var5 = new sprkkfa();
            var5.spr_u2031_ = (byte)arg0;
            var5.spr_u2026_ = arg2[0] + arg3 + 1;
            var5.spr_u201D_ = 1;
            var5.spr_u203C_ = spresca.spr_u2507__u2158_(arg3, 9);
            var5.spr_u25A8__u2018__uFEFF__u2014_(arg1[arg2[0]++]);
         }
      }

   }

   private /* synthetic */ byte spr_u244A__u2019__uFEFF__u2014_(int arg0, byte[] arg1, int[] arg2, int arg3) {
        int n;
        int n2;
        int n3;
        sprkkfa sprkkfa2;
        block5: {
            sprkkfa sprkkfa3 = sprkkfa2 = this.spr_u2019_[arg0].spr_u215C__u2530_();
            n3 = arg2[0] + sprkkfa3.spr_u201D_;
            n2 = sprkkfa3.spr_u201D_ + 1;
            if (n3 >= arg3) {
                this.spr_u201D_ = n3 - arg3 + 1;
                n2 -= this.spr_u201D_;
                this.spr_u2031_ = arg0;
                int n4 = n3;
                while (n4 >= arg3) {
                    --n3;
                    if ((arg0 -= sprkkfa2.spr_u2026_) < 0) {
                        n = arg0;
                        break block5;
                    }
                    this.spr_u2019_[arg0].spr_u25A8__u2018__uFEFF__u2014_(sprkkfa2);
                    n4 = n3;
                }
            } else {
                this.spr_u201D_ = 0;
                arg1[n3--] = sprkkfa2.spr_u2031_;
                arg0 -= sprkkfa2.spr_u2026_;
            }
            n = arg0;
        }
        while (n >= 0) {
            int n5 = n3--;
            this.spr_u2019_[arg0].spr_u25A8__u2018__uFEFF__u2014_(sprkkfa2);
            arg1[n5] = sprkkfa2.spr_u2031_;
            n = arg0 - sprkkfa2.spr_u2026_;
        }
        arg1[arg2[0]] = sprkkfa2.spr_u203C_;
        arg2[0] = arg2[0] + n2;
        return sprkkfa2.spr_u203C_;
    }

   private static com.spire.presentation.packages.sprkkfa[] spr_u2247__u2019__uFEFF__u2014_(int arg0) {
      com.spire.presentation.packages.sprkkfa[] recoveredValue0 = new com.spire.presentation.packages.sprkkfa[arg0];
      com.spire.presentation.packages.sprkkfa[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= arg0) {
            return (com.spire.presentation.packages.sprkkfa[])(recoveredValue1);
         } else {
            com.spire.presentation.packages.sprkkfa recoveredValue7 = new com.spire.presentation.packages.sprkkfa();
            int recoveredValue8 = recoveredValue3 + (1);
            ((java.lang.Object[])(recoveredValue1))[recoveredValue3] = recoveredValue7;
            int recoveredValue9 = (int)(recoveredValue8);
            int recoveredValue10 = (int)(recoveredValue8);
            recoveredValue3 = recoveredValue9;
            recoveredValue4 = recoveredValue10;
            continue looprecoveredValue5;
         }
      }
   }

   private void spr_u2031__u2018__uFEFF__u2014_(byte[] arg0, int[] arg1, int arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprqffa)(this)).spr_u201D_;
      if (recoveredValue0 <= 0) {
         return;
      } else {
         com.spire.presentation.packages.sprkkfa[] recoveredValue1 = ((com.spire.presentation.packages.sprqffa)(this)).spr_u2019_;
         int recoveredValue2 = ((com.spire.presentation.packages.sprqffa)(this)).spr_u2031_;
         com.spire.presentation.packages.sprkkfa recoveredValue3 = recoveredValue1[recoveredValue2];
         com.spire.presentation.packages.sprkkfa recoveredValue4 = ((com.spire.presentation.packages.sprkkfa)(recoveredValue3)).spr_u215C__u2530_();
         com.spire.presentation.packages.sprkkfa recoveredValue5 = recoveredValue4;
         int recoveredValue6 = 0;
         int recoveredValue7 = ((com.spire.presentation.packages.sprqffa)(this)).spr_u2031_;
         int recoveredValue8 = recoveredValue7;
         int recoveredValue9 = (int)(recoveredValue6);
         int recoveredValue10 = (int)(recoveredValue8);
         com.spire.presentation.packages.sprqffa recoveredValue11 = (com.spire.presentation.packages.sprqffa)(this);
         looprecoveredValue12: while (true) {
            int recoveredValue13 = ((com.spire.presentation.packages.sprqffa)(recoveredValue11)).spr_u201D_;
            if (recoveredValue13 <= arg2) {
               int recoveredValue14 = ((com.spire.presentation.packages.sprqffa)(this)).spr_u201D_;
               int recoveredValue15 = (recoveredValue14 - 1);
               arg1[0] = recoveredValue15;
               int recoveredValue16 = (int)(recoveredValue10);
               int[] recoveredValue17 = (int[])(arg1);
               looprecoveredValue18: while (true) {
                  int recoveredValue19 = recoveredValue17[0];
                  if (recoveredValue19 < 0) {
                     int recoveredValue20 = ((com.spire.presentation.packages.sprqffa)(this)).spr_u201D_;
                     arg1[0] = recoveredValue20;
                     ((com.spire.presentation.packages.sprqffa)(this)).spr_u201D_ = recoveredValue9;
                     return;
                  } else {
                     int recoveredValue21 = arg1[0];
                     int recoveredValue22 = (recoveredValue21 - 1);
                     arg1[0] = recoveredValue22;
                     byte recoveredValue23 = ((com.spire.presentation.packages.sprkkfa)(recoveredValue5)).spr_u2031_;
                     arg0[recoveredValue21] = recoveredValue23;
                     int recoveredValue24 = ((com.spire.presentation.packages.sprkkfa)(recoveredValue5)).spr_u2026_;
                     int recoveredValue25 = (recoveredValue16 - recoveredValue24);
                     int recoveredValue26 = recoveredValue25;
                     if (recoveredValue25 >= 0) {
                        com.spire.presentation.packages.sprkkfa[] recoveredValue27 = ((com.spire.presentation.packages.sprqffa)(this)).spr_u2019_;
                        com.spire.presentation.packages.sprkkfa recoveredValue28 = recoveredValue27[recoveredValue26];
                        ((com.spire.presentation.packages.sprkkfa)(recoveredValue28)).spr_u25A8__u2018__uFEFF__u2014_((com.spire.presentation.packages.sprkkfa)(recoveredValue5));
                        int recoveredValue29 = (int)(recoveredValue26);
                        int[] recoveredValue30 = (int[])(arg1);
                        recoveredValue16 = recoveredValue29;
                        recoveredValue17 = recoveredValue30;
                        continue looprecoveredValue18;
                     } else {
                        int recoveredValue31 = ((com.spire.presentation.packages.sprqffa)(this)).spr_u201D_;
                        arg1[0] = recoveredValue31;
                        ((com.spire.presentation.packages.sprqffa)(this)).spr_u201D_ = recoveredValue9;
                        return;
                     }
                  }
               }
            } else {
               int recoveredValue32 = ((com.spire.presentation.packages.sprqffa)(this)).spr_u201D_;
               int recoveredValue33 = (recoveredValue32 - 1);
               ((com.spire.presentation.packages.sprqffa)(this)).spr_u201D_ = recoveredValue33;
               int recoveredValue34 = recoveredValue9 + (1);
               int recoveredValue35 = ((com.spire.presentation.packages.sprkkfa)(recoveredValue5)).spr_u2026_;
               int recoveredValue36 = (recoveredValue10 - recoveredValue35);
               int recoveredValue37 = recoveredValue36;
               if (recoveredValue37 >= 0) {
                  com.spire.presentation.packages.sprkkfa[] recoveredValue38 = ((com.spire.presentation.packages.sprqffa)(this)).spr_u2019_;
                  com.spire.presentation.packages.sprkkfa recoveredValue39 = recoveredValue38[recoveredValue37];
                  ((com.spire.presentation.packages.sprkkfa)(recoveredValue39)).spr_u25A8__u2018__uFEFF__u2014_((com.spire.presentation.packages.sprkkfa)(recoveredValue5));
                  int recoveredValue40 = (int)(recoveredValue34);
                  int recoveredValue41 = (int)(recoveredValue37);
                  com.spire.presentation.packages.sprqffa recoveredValue42 = (com.spire.presentation.packages.sprqffa)(this);
                  recoveredValue9 = recoveredValue40;
                  recoveredValue10 = recoveredValue41;
                  recoveredValue11 = recoveredValue42;
                  continue looprecoveredValue12;
               } else {
                  int recoveredValue43 = ((com.spire.presentation.packages.sprqffa)(this)).spr_u201D_;
                  int recoveredValue44 = (recoveredValue43 - 1);
                  arg1[0] = recoveredValue44;
                  int recoveredValue45 = (int)(recoveredValue37);
                  int[] recoveredValue46 = (int[])(arg1);
                  looprecoveredValue47: while (true) {
                     int recoveredValue48 = recoveredValue46[0];
                     if (recoveredValue48 < 0) {
                        int recoveredValue49 = ((com.spire.presentation.packages.sprqffa)(this)).spr_u201D_;
                        arg1[0] = recoveredValue49;
                        ((com.spire.presentation.packages.sprqffa)(this)).spr_u201D_ = recoveredValue34;
                        return;
                     } else {
                        int recoveredValue50 = arg1[0];
                        int recoveredValue51 = (recoveredValue50 - 1);
                        arg1[0] = recoveredValue51;
                        byte recoveredValue52 = ((com.spire.presentation.packages.sprkkfa)(recoveredValue5)).spr_u2031_;
                        arg0[recoveredValue50] = recoveredValue52;
                        int recoveredValue53 = ((com.spire.presentation.packages.sprkkfa)(recoveredValue5)).spr_u2026_;
                        int recoveredValue54 = (recoveredValue45 - recoveredValue53);
                        int recoveredValue55 = recoveredValue54;
                        if (recoveredValue54 >= 0) {
                           com.spire.presentation.packages.sprkkfa[] recoveredValue56 = ((com.spire.presentation.packages.sprqffa)(this)).spr_u2019_;
                           com.spire.presentation.packages.sprkkfa recoveredValue57 = recoveredValue56[recoveredValue55];
                           ((com.spire.presentation.packages.sprkkfa)(recoveredValue57)).spr_u25A8__u2018__uFEFF__u2014_((com.spire.presentation.packages.sprkkfa)(recoveredValue5));
                           int recoveredValue58 = (int)(recoveredValue55);
                           int[] recoveredValue59 = (int[])(arg1);
                           recoveredValue45 = recoveredValue58;
                           recoveredValue46 = recoveredValue59;
                           continue looprecoveredValue47;
                        } else {
                           int recoveredValue60 = ((com.spire.presentation.packages.sprqffa)(this)).spr_u201D_;
                           arg1[0] = recoveredValue60;
                           ((com.spire.presentation.packages.sprqffa)(this)).spr_u201D_ = recoveredValue34;
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public int spr_u2154__u2018__uFEFF__u2014_() {
      int recoveredValue0 = super.spr_u2154__u2018__uFEFF__u2014_();
      return (int)(recoveredValue0);
   }

   public int spr_u252B__u2018__uFEFF__u2014_() {
      int recoveredValue0 = super.spr_u252B__u2018__uFEFF__u2014_();
      return (int)(recoveredValue0);
   }

   public int spr_uFE3C__u2019__uFEFF__u2014_() {
      int recoveredValue0 = super.spr_uFE3C__u2019__uFEFF__u2014_();
      return (int)(recoveredValue0);
   }

   public int spr_u2157__u2018__uFEFF__u2014_() {
      int recoveredValue0 = super.spr_u2157__u2018__uFEFF__u2014_();
      return (int)(recoveredValue0);
   }

   public int spr_u2527__u2018__uFEFF__u2014_() {
      int recoveredValue0 = super.spr_u2527__u2018__uFEFF__u2014_();
      return (int)(recoveredValue0);
   }

}
