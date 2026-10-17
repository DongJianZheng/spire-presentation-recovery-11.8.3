package com.spire.presentation.packages;

import java.awt.Color;

public final class sprstaa {
   private Object spr_u203C_;
   private static final float spr_u201D_ = 12599.206F;
   private static int[][] spr_u2031_;

   public sprxdba spr_u222B__u25A2_/* $VF was: spr∫▢ */() {
      if (this.spr_u251F__u25A2_/* $VF was: spr┟▢ */() == 10000 && this.spr_u232E__u25A2_/* $VF was: spr⌮▢ */() == 10000) {
         int i = spr_u2031_.length;

         int a;
         for (int k = a = 0; k < i; k = ++a) {
            if (this.spr_u2328__u25A2_/* $VF was: spr⌨▢ */() == spr_u2031_[a][0]
               && this.spr_u215F__u25A4_/* $VF was: spr⅟▤ */() == spr_u2031_[a][1]
               && this.spr_u2579__u25A4_/* $VF was: spr╹▤ */() == spr_u2031_[a][2]
               && this.spr_u254B__u25A4_/* $VF was: spr╋▤ */() == spr_u2031_[a][3]) {
               return sprxdba.spr_u322E__u20DE__u322D__u20DF_/* $VF was: spr㈮⃞㈭⃟ */(a + 1);
            }
         }

         return sprxdba.spr_u00A9_;
      } else {
         return sprxdba.spr_u00A9_;
      }
   }

   public void spr_u233C__u25A2_/* $VF was: spr⌼▢ */(int i) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(728, i, 0);
   }

   public void spr_u2578__u25A2_/* $VF was: spr╸▢ */(float f) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(645, (int)(f * 12700.0F), 457200);
   }

   public void spr_u222E__u2513_/* $VF was: spr∮┓ */(boolean i) {
      int j = this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(703, 524288);
      sprstaa sprstaa;
      if (i) {
         j |= 8;
         sprstaa = this;
      } else {
         j &= -9;
         sprstaa = this;
      }

      sprstaa.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(703, j, 524288);
      if (i) {
         this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(575, 131072, 131072);
      }
   }

   public short spr_u2579__u25A2_/* $VF was: spr╹▢ */() {
      if (!this.spr_u2550__u25A4_/* $VF was: spr═▤ */().spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u215F__u00AC_/* $VF was: spr⅟¬ */(647)) {
         return -2;
      }

      long a;
      byte ax;
      if (((ax = (byte)(((a = this.spr_u3020__u25A4_/* $VF was: spr〠▤ */(647, 134217731L)) & 4294967295L) >> 24)) & 255 & 27) != 0) {
         if ((ax & 255 & 8) == 0 && (ax & 255 & 16) != 0) {
            return -1;
         } else {
            return (ax & 255 & 8) != 0 ? (short)(a & 4294967295L & 65535L) : (short)(ax & 0xFF);
         }
      } else {
         return (ax & 255 & 4) != 0 && (a & 4294967295L & 16777208L) == 0L ? ax : -1;
      }
   }

   public void spr_u2509__u25A2_/* $VF was: spr┉▢ */(float f) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(722, (int)(f * 65536.0F + 0.5), 20480);
   }

   public int spr_u251F__u25A2_/* $VF was: spr┟▢ */() {
      return this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(725, 10000);
   }

   public boolean spr_u25A8__u25A2_/* $VF was: spr▨▢ */() {
      return (this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(767, 262148) & 4) == 0;
   }

   public void spr_u2588__u25A2_/* $VF was: spr█▢ */(float f) {
      if (f != -360.0F) {
         f %= 360.0F;
      }

      if (f > 180.0F) {
         f -= 360.0F;
      }

      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(720, (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 65536.0F), -8847360);
   }

   public sprfaba spr_u201D__u25A2_/* $VF was: spr”▢ */() {
      int a;
      for (int j = a = 0; j < sprmcba.spr_u203C_.length; j = ++a) {
         if (sprmcba.spr_u203C_[a].spr_u2588__u25A4_/* $VF was: spr█▤ */(this)) {
            return sprfaba.spr_u2590__u322E__u20DE_/* $VF was: spr▐㈮⃞ */(a + 1);
         }
      }

      return sprfaba.spr_u2031_;
   }

   public void spr_u2585__u25A2_/* $VF was: spr▅▢ */(int i) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(729, i, 10000);
   }

   public boolean spr_u06E9__u250F_/* $VF was: spr۩┏ */() {
      return (this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(703, 524288) & 8) != 0;
   }

   public int spr_u3027__u25A4_/* $VF was: spr〧▤ */() {
      return this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(715, 1250000);
   }

   public void spr_u233A__u25A2_/* $VF was: spr⌺▢ */(float f) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(726, (int)(f * 65536.0F + 0.5), 36864);
   }

   public void spr_u2530__u25A2_/* $VF was: spr┰▢ */(float f) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(718, (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */((f - 0.5F) * 65536.0F), 32768);
   }

   public float spr_u2023__u25A2_/* $VF was: spr‣▢ */() {
      return this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(726, 36864) / 65536.0F;
   }

   public void spr_u25A5__u25A4_/* $VF was: spr▥▤ */(float f) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(705, (int)(f * 65536.0F), 0);
   }

   public void spr_uFE3C__u25A2_/* $VF was: spr︼▢ */(boolean i) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(767, i ? 262144 : 262148, 262148);
   }

   public int spr_u232E__u25A2_/* $VF was: spr⌮▢ */() {
      return this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(729, 10000);
   }

   public void spr_u2514__u25A2_/* $VF was: spr└▢ */(float f) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(730, (int)(f * 65536.0F + 0.5), 32768);
   }

   public float spr_u322F__u20E0__u25A2_/* $VF was: spr㈯⃠▢ */() {
      return this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(705, 0) / 65536.0F;
   }

   public void spr_u2578__u25A4_/* $VF was: spr╸▤ */(sprbsaa sprbsaa) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(713, sprbsaa.spr_u2540_/* $VF was: spr╀ */(), 0);
   }

   public short spr_u25A2__u25A4_/* $VF was: spr▢▤ */() {
      return (short)this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(721, 50);
   }

   public sprstaa(Object object) {
      this.spr_u203C_ = object;
   }

   public int spr_u215F__u25A4_/* $VF was: spr⅟▤ */() {
      return this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(724, 0);
   }

   public void spr_u2547__u25A2_/* $VF was: spr╇▢ */(float f) {
      this.spr_u2021__u25A2_/* $VF was: spr‡▢ */((int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 12599.206F));
   }

   public float spr_u2590__u25A2_/* $VF was: spr▐▢ */() {
      return this.spr_u2449__u25A2_/* $VF was: spr⑉▢ */() / 12599.206F;
   }

   public float spr_u2522__u25A2_/* $VF was: spr┢▢ */() {
      return this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(704, 0) / 65536.0F;
   }

   public sprbsaa spr_u3181__u25A2_/* $VF was: sprㆁ▢ */() {
      return sprbsaa.spr_u2589__u25A2_/* $VF was: spr▉▢ */(this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(713, 0));
   }

   public void spr_u25D0__u25A2_/* $VF was: spr◐▢ */(sprmqja sprmqja) {
      this.spr_u2546__u25A2_/* $VF was: spr╆▢ */(647, spraqaa.spr_u253C__u25A5_/* $VF was: spr┼▥ */(sprmqja) & 4294967295L | 4261412864L, 0L);
   }

   public float spr_u25A5__u25A2_/* $VF was: spr▥▢ */() {
      return this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(720, -8847360) / 65536.0F;
   }

   public float spr_u2595__u25A2_/* $VF was: spr▕▢ */() {
      return this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(641, 65536) / 65536.0F;
   }

   public void spr_u203B__u25A2_/* $VF was: spr※▢ */(sprfaba sprfaba) {
      int a;
      if ((a = sprfaba.spr_u2540_/* $VF was: spr╀ */() - 1) >= 0 && a <= sprmcba.spr_u203C_.length) {
         sprmcba.spr_u203C_[a].spr_u2538__u25A4_/* $VF was: spr┸▤ */(this);
      }
   }

   public int spr_u25A4__u25A4_/* $VF was: spr▤▤ */() {
      int a;
      for (int j = a = 0; j < sprquaa.spr_u00B6_.length; j = ++a) {
         if (sprquaa.spr_u00B6_[a].spr_u2588__u25A4_/* $VF was: spr█▤ */(this)) {
            return a + 1;
         }
      }

      return sprxtaa.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
   }

   public float spr_u2539__u25A2_/* $VF was: spr┹▢ */() {
      return this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(730, 32768) / 65536.0F;
   }

   public void spr_u322D__u20DF__u25A4_/* $VF was: spr㈭⃟▤ */(sprxdba sprxdba) {
      int a;
      if ((a = sprxdba.spr_u2540_/* $VF was: spr╀ */() - 1) >= 0 && a < spr_u2031_.length) {
         this.spr_u254B__u25A2_/* $VF was: spr╋▢ */(spr_u2031_[a][0]);
         this.spr_u257D__u25A2_/* $VF was: spr╽▢ */(spr_u2031_[a][1]);
         this.spr_u2247__u25A2_/* $VF was: spr≇▢ */(spr_u2031_[a][2]);
         this.spr_u233C__u25A2_/* $VF was: spr⌼▢ */(spr_u2031_[a][3]);
      }
   }

   public float spr_u2592__u25A4_/* $VF was: spr▒▤ */() {
      return this.spr_u3027__u25A4_/* $VF was: spr〧▤ */() / 12599.206F;
   }

   public int spr_u2449__u25A2_/* $VF was: spr⑉▢ */() {
      return this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(716, -1250000);
   }

   public void spr_u2585__u25A4_/* $VF was: spr▅▤ */(int i) {
      int a;
      if ((a = i - 1) >= 0 && a < sprquaa.spr_u00B6_.length) {
         sprquaa.spr_u00B6_[a].spr_u2538__u25A4_/* $VF was: spr┸▤ */(this);
      }
   }

   public void spr_u2512__u25A2_/* $VF was: spr┒▢ */(float f) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(640, (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 65536.0F), 0);
   }

   public void spr_u2339__u25A2_/* $VF was: spr⌹▢ */(float f) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(719, (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */((f - 0.5F) * 65536.0F), -32768);
   }

   public float spr_u2553__u25A2_/* $VF was: spr╓▢ */() {
      return this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(640, 0) / 65536.0F;
   }

   public void spr_u2545__u25A4_/* $VF was: spr╅▤ */(float f) {
      this.spr_u2590__u25A4_/* $VF was: spr▐▤ */((int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 12599.206F));
   }

   static {
      int[][] aint4 = new int[9][];
      boolean flag = true;
      int[] aint = new int[4];
      boolean flag1 = true;
      aint[0] = -50000;
      aint[1] = -50000;
      aint[2] = 50000;
      aint[3] = 0;
      aint4[0] = aint;
      int[] aint1 = new int[4];
      flag1 = true;
      aint1[0] = 0;
      aint1[1] = -50000;
      aint1[2] = 0;
      aint1[3] = 50000;
      aint4[1] = aint1;
      int[] aint2 = new int[4];
      flag1 = true;
      aint2[0] = 50000;
      aint2[1] = -50000;
      aint2[2] = -50000;
      aint2[3] = 0;
      aint4[2] = aint2;
      int[] aint3 = new int[4];
      flag1 = true;
      aint3[0] = 50000;
      aint3[1] = 0;
      aint3[2] = -50000;
      aint3[3] = 0;
      aint4[3] = aint3;
      int[] aint5 = new int[4];
      boolean flag2 = true;
      aint5[0] = 50000;
      aint5[1] = 50000;
      aint5[2] = -50000;
      aint5[3] = 0;
      aint4[4] = aint5;
      aint5 = new int[4];
      flag2 = true;
      aint5[0] = 0;
      aint5[1] = 50000;
      aint5[2] = 0;
      aint5[3] = -50000;
      aint4[5] = aint5;
      aint5 = new int[4];
      flag2 = true;
      aint5[0] = -50000;
      aint5[1] = 50000;
      aint5[2] = 50000;
      aint5[3] = 0;
      aint4[6] = aint5;
      aint5 = new int[4];
      flag2 = true;
      aint5[0] = -50000;
      aint5[1] = 0;
      aint5[2] = 50000;
      aint5[3] = 0;
      aint4[7] = aint5;
      aint5 = new int[4];
      flag2 = true;
      aint5[0] = 0;
      aint5[1] = 0;
      aint5[2] = 0;
      aint5[3] = 0;
      aint4[8] = aint5;
      spr_u2031_ = aint4;
   }

   public void spr_u254B__u25A2_/* $VF was: spr╋▢ */(int i) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(723, i, 50000);
   }

   public void spr_u2534__u25A2_/* $VF was: spr┴▢ */(short i) throws sprftaa {
      if (i < 0) {
         this.spr_u25D0__u25A2_/* $VF was: spr◐▢ */(this.spr_u253B__u2544_/* $VF was: spr┻╄ */());
      } else {
         this.spr_u2546__u25A2_/* $VF was: spr╆▢ */(513, 134217728 | i & 65535, 0L);
      }
   }

   public float spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */() {
      return this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(645, 457200) / 12700.0F;
   }

   public float spr_u21A0__u25A2_/* $VF was: spr↠▢ */() {
      return this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(719, -32768) / 65536.0F + 0.5F;
   }

   public float spr_u25A4__u25A2_/* $VF was: spr▤▢ */() {
      return this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(722, 20480) / 65536.0F;
   }

   public void spr_u2538__u25A2_/* $VF was: spr┸▢ */(float f) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(704, (int)(f * 65536.0F), 0);
   }

   public int spr_u2328__u25A2_/* $VF was: spr⌨▢ */() {
      return this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(723, 50000);
   }

   public void spr_u257D__u25A2_/* $VF was: spr╽▢ */(int i) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(724, i, 0);
   }

   public void spr_u2247__u25A2_/* $VF was: spr≇▢ */(int i) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(727, i, -50000);
   }

   public void spr_u25A0__u25A4_/* $VF was: spr■▤ */(float f) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(640, (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 65536.0F), 65536);
   }

   public void spr_u2582__u25A2_/* $VF was: spr▂▢ */(int i) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(725, i, 10000);
   }

   public int spr_u254B__u25A4_/* $VF was: spr╋▤ */() {
      return this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(728, 0);
   }

   public float spr_u2444__u25A2_/* $VF was: spr⑄▢ */() {
      return this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(718, 32768) / 65536.0F + 0.5F;
   }

   public int spr_u2579__u25A4_/* $VF was: spr╹▤ */() {
      return this.spr_u2447__u25A2_/* $VF was: spr⑇▢ */(727, -50000);
   }

   public void spr_u2590__u25A4_/* $VF was: spr▐▤ */(int i) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(716, i, -1250000);
   }

   public sprmqja spr_u253B__u2544_/* $VF was: spr┻╄ */() throws sprftaa {
      if (!this.spr_u2550__u25A4_/* $VF was: spr═▤ */().spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u215F__u00AC_/* $VF was: spr⅟¬ */(647)) {
         return sprmqja.spr_u2031_;
      }

      long a;
      if (((a = this.spr_u3020__u25A4_/* $VF was: spr〠▤ */(647, 134217731L)) & 4294967295L & 4261412864L) == 4261412864L) {
         a &= 16777215L;
      }

      if ((byte)((a & 4294967295L) >> 24) == 16) {
         return sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(Color.black);
      } else {
         return this.spr_u2579__u25A2_/* $VF was: spr╹▢ */() >= 0
            ? this.spr_u251D__u00AE_/* $VF was: spr┝® */().spr_u2513__u322D__u20DF_/* $VF was: spr┓㈭⃟ */(this.spr_u2579__u25A2_/* $VF was: spr╹▢ */())
            : spraqaa.spr_u252D__u25A5_/* $VF was: spr┭▥ */(a);
      }
   }

   public void spr_u2021__u25A2_/* $VF was: spr‡▢ */(int i) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(715, i, 1250000);
   }

   public void spr_u2543__u25A2_/* $VF was: spr╃▢ */(short i) {
      this.spr_uFEFF__u2014__u25A2_/* $VF was: spr﻿—▢ */(721, i, 50);
   }


   private void spr_uFEFF__u2014__u25A2_(int id, int value, int defValue) {
      this.spr_u2546__u25A2_(id, (long)value, (long)defValue);
   }

   private int spr_u2447__u25A2_(int id, int defValue) {
      return (int)(this.spr_u3020__u25A4_(id, (long)defValue) & 4294967295L);
   }

   private sprksaa spr_u2550__u25A4_() {
      return this.spr_u203C_ instanceof sprowaa ? ((sprowaa)this.spr_u203C_).spr_u2550__u25A4_() : ((sprxraa)this.spr_u203C_).spr_u2550__u25A4_();
   }

   private long spr_u3020__u25A4_(int id, long defValue) {
      try {
         return !this.spr_u2550__u25A4_().spr_u215E__u25A4_().spr_u25A5__u251F_().spr_u215F__u00AC_(id) ? defValue : ((sprotaa)spresca.spr_u2527__u2158_(this.spr_u2550__u25A4_().spr_u215E__u25A4_().spr_u25A5__u251F_().spr_u2447__u00A9_(id), sprotaa.class)).spr_u2540_();
      } catch (Exception var5) {
         spraqaa.spr_u232C__u25A4_(var5);
         return defValue;
      }
   }

   private void spr_u2546__u25A2_(int id, long value, long defValue) {
      try {
         if (value != defValue) {
            this.spr_u2550__u25A4_().spr_u215E__u25A4_().spr_u25A5__u251F_().spr_u257A__u00AC_(id, new sprotaa(id, false, value));
            return;
         }

         if (this.spr_u2550__u25A4_().spr_u215E__u25A4_().spr_u25A5__u251F_().spr_u215F__u00AC_(id)) {
            this.spr_u2550__u25A4_().spr_u215E__u25A4_().spr_u25A5__u251F_().spr_u2527__u00AC_(id);
            return;
         }
      } catch (Exception a) {
         spraqaa.spr_u232C__u25A4_(a);
      }

   }

   private sprvzaa spr_u251D__u00AE_() {
      return this.spr_u203C_ instanceof sprowaa ? ((sprowaa)this.spr_u203C_).spr_u25A6__u25A2_() : ((sprxraa)this.spr_u203C_).spr_u25A6__u25A2_();
   }
}
