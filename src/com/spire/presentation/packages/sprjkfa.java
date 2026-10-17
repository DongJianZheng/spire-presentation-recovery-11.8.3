package com.spire.presentation.packages;

public abstract class sprjkfa {
   public final int[] spr_u201C_;
   public sprjjfa spr_u2018_;
   public static final int spr_u2020_ = 32;
   private static final int[] spr_u2026_;
   private static final int[] spr_u203C_;
   public static final int spr_u201D_ = 25;
   public final spregfa spr_u2031_;

   public abstract void spr_u2512__u00A7__uFEFF__u2014_/* $VF was: spr┒§﻿— */();

   public static int spr_u2120__u00A7__uFEFF__u2014_/* $VF was: spr℠§﻿— */(int i, int j) {
      return i < spr_u203C_[j] ? i + spr_u2026_[j] : i;
   }

   public static int spr_u253B__u00A7__uFEFF__u2014_/* $VF was: spr┻§﻿— */(int i, sprsifa[] asprsifa) {
      asprsifa[0].spr_u201D_ -= i;
      return asprsifa[0].spr_u203C_ >> asprsifa[0].spr_u201D_ & (1 << i) - 1;
   }

   static {
      int[] aint = new int[16];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = -1;
      aint[2] = -3;
      aint[3] = -7;
      aint[4] = -15;
      aint[5] = -31;
      aint[6] = -63;
      aint[7] = -127;
      aint[8] = -255;
      aint[9] = -511;
      aint[10] = -1023;
      aint[11] = -2047;
      aint[12] = -4095;
      aint[13] = -8191;
      aint[14] = -16383;
      aint[15] = -32767;
      spr_u2026_ = aint;
      aint = new int[16];
      flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 4;
      aint[4] = 8;
      aint[5] = 16;
      aint[6] = 32;
      aint[7] = 64;
      aint[8] = 128;
      aint[9] = 256;
      aint[10] = 512;
      aint[11] = 1024;
      aint[12] = 2048;
      aint[13] = 4096;
      aint[14] = 8192;
      aint[15] = 16384;
      spr_u203C_ = aint;
   }

   public static int spr_u2247__u00B6__uFEFF__u2014_/* $VF was: spr≇¶﻿— */(int i, sprsifa sprsifa) {
      return sprsifa.spr_u203C_ >> sprsifa.spr_u201D_ - i & (1 << i) - 1;
   }

   public boolean spr_u322E__u20DE__u00A7__uFEFF__u2014_/* $VF was: spr㈮⃞§﻿— */(sprsifa[] asprsifa, int i) {
      boolean flag1;
      label41: {
         boolean flag = false;
         if (this.spr_u2031_.spr_uFE3C__u00B6__uFEFF__u2014_/* $VF was: spr︼¶﻿— */() == 0) {
            for (sprsifa[] asprsifa2 = asprsifa; asprsifa2[0].spr_u201D_ < 25; asprsifa[0].spr_u201D_ += 8) {
               int j = 0;
               int[] aint1 = new int[1];
               boolean flag2 = true;
               aint1[0] = j;
               int[] aint = aint1;
               this.spr_u2031_.spr_u2520__u00A7__uFEFF__u2014_/* $VF was: spr┠§﻿— */(aint);
               j = aint[0];
               sprsifa[] asprsifa1;
               if (j != 255) {
                  asprsifa1 = asprsifa;
               } else {
                  do {
                     aint[0] = j;
                     this.spr_u2031_.spr_u2520__u00A7__uFEFF__u2014_/* $VF was: spr┠§﻿— */(aint);
                     j = aint[0];
                  } while (j == 255);

                  if (j != 0) {
                     this.spr_u2031_.spr_u00AC__u2018__uFEFF__u2014_/* $VF was: spr¬‘﻿— */(j);
                     flag1 = flag = true;
                     break label41;
                  }

                  j = 255;
                  asprsifa1 = asprsifa;
               }

               asprsifa1[0].spr_u203C_ = asprsifa[0].spr_u203C_ << 8 | j;
               asprsifa2 = asprsifa;
            }
         }

         flag1 = flag;
      }

      if (flag1 && i > asprsifa[0].spr_u201D_) {
         asprsifa[0].spr_u203C_ = asprsifa[0].spr_u203C_ << 25 - asprsifa[0].spr_u201D_;
         asprsifa[0].spr_u201D_ = 25;
      }

      return true;
   }

   public static int spr_u2578__u00A7__uFEFF__u2014_/* $VF was: spr╸§﻿— */(spridfa spridfa) {
      throw new sprrdia();
   }

   public static void spr_u2154__u00A7__uFEFF__u2014_/* $VF was: spr⅔§﻿— */(int i, int[] aint) {
      aint[0] -= i;
   }

   public boolean spr_u2542__u00B6__uFEFF__u2014_/* $VF was: spr╂¶﻿— */(int i, sprsifa[] asprsifa) {
      return asprsifa[0].spr_u201D_ >= i || this.spr_u322E__u20DE__u00A7__uFEFF__u2014_/* $VF was: spr㈮⃞§﻿— */(asprsifa, i);
   }

   public sprjkfa(sprjjfa sprjjfa) {
      this.spr_u2018_ = sprjjfa;
      this.spr_u2031_ = sprjjfa.spr_u2528__u2026__uFEFF__u2014_/* $VF was: spr┨…﻿— */();
      int[] aint = new int[sprnafa.spr_u2026_];
      boolean flag = true;
      this.spr_u201C_ = aint;
   }

   public abstract boolean spr_u252F__u00B6__uFEFF__u2014_/* $VF was: spr┯¶﻿— */(spracfa spracfa);

   public sprjjfa spr_u244A__u00A7__uFEFF__u2014_/* $VF was: spr⑊§﻿— */() {
      return this.spr_u2018_;
   }

   public boolean spr_u233C__u00B6__uFEFF__u2014_/* $VF was: spr⌼¶﻿— */(spridfa spridfa, int[] aint, sprsifa[] asprsifa) {
      int i = 0;
      boolean flag = false;
      if (asprsifa[0].spr_u201D_ < sprnafa.spr_u2018_) {
         if (!this.spr_u322E__u20DE__u00A7__uFEFF__u2014_/* $VF was: spr㈮⃞§﻿— */(asprsifa, 0)) {
            aint[0] = -1;
            return false;
         }

         if (asprsifa[0].spr_u201D_ < sprnafa.spr_u2018_) {
            i = 1;
            flag = true;
         }
      }

      if (!flag) {
         int j = spr_u2247__u00B6__uFEFF__u2014_/* $VF was: spr≇¶﻿— */(sprnafa.spr_u2018_, asprsifa[0].spr_u215C__u2530_/* $VF was: spr⅜┰ */());
         if ((i = spridfa.spr_u322C__u20DD__u00B6__uFEFF__u2014_/* $VF was: spr㈬⃝¶﻿— */()[j]) != 0) {
            int[] aint2 = new int[1];
            boolean flag1 = true;
            aint2[0] = asprsifa[0].spr_u201D_;
            int[] aint1 = aint2;
            spr_u2154__u00A7__uFEFF__u2014_/* $VF was: spr⅔§﻿— */(i, aint1);
            asprsifa[0].spr_u201D_ = aint1[0];
            aint[0] = spridfa.spr_u2590__u00B6__uFEFF__u2014_/* $VF was: spr▐¶﻿— */()[j];
            return true;
         }

         i = sprnafa.spr_u2018_ + 1;
      }

      aint[0] = this.spr_u2446__u00A7__uFEFF__u2014_/* $VF was: spr⑆§﻿— */(asprsifa, spridfa, i);
      return aint[0] >= 0;
   }

   public int spr_u2446__u00A7__uFEFF__u2014_/* $VF was: spr⑆§﻿— */(sprsifa[] asprsifa, spridfa spridfa, int i) {
      int j = i;
      if (!this.spr_u2542__u00B6__uFEFF__u2014_/* $VF was: spr╂¶﻿— */(j, asprsifa)) {
         return -1;
      }

      int k;
      for (int l = k = spr_u253B__u00A7__uFEFF__u2014_/* $VF was: spr┻§﻿— */(j, asprsifa); l > spridfa.spr_u00A9__u2018__uFEFF__u2014_/* $VF was: spr©‘﻿— */()[j]; l = k) {
         k <<= 1;
         if (!this.spr_u2542__u00B6__uFEFF__u2014_/* $VF was: spr╂¶﻿— */(1, asprsifa)) {
            return -1;
         }

         j++;
         k |= spr_u253B__u00A7__uFEFF__u2014_/* $VF was: spr┻§﻿— */(1, asprsifa);
      }

      return j > 16 ? 0 : spridfa.spr_u25A6__u2026__uFEFF__u2014_/* $VF was: spr▦…﻿— */()[k + spridfa.spr_u2503__u2026__uFEFF__u2014_/* $VF was: spr┃…﻿— */()[j]] & 0xFF;
   }
}
