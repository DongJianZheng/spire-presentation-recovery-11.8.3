package com.spire.presentation.packages;

public class sprbgfa {
   public byte spr_u00B6_;
   public int[] spr_u201C_;
   public byte spr_u2018_;
   private int[] spr_u2020_;
   private int spr_u2026_;
   public byte spr_u203C_ = 63;
   private int spr_u201D_;
   private int spr_u2031_;

   public int spr_u252C__u00B6__uFEFF__u2014_/* $VF was: spr┬¶﻿— */() {
      return spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2018_, 6) & 15, 9), 6);
   }

   public int spr_u00A9__u00B6__uFEFF__u2014_/* $VF was: spr©¶﻿— */() {
      return this.spr_u201D_;
   }

   public sprbgfa(byte i, byte j, int k, int l, int[] aint) {
      int[] aint1 = new int[10];
      boolean flag = true;
      this.spr_u2020_ = aint1;
      this.spr_u06E9__u00B6__uFEFF__u2014_/* $VF was: spr۩¶﻿— */(k);
      this.spr_u2500__u00B6__uFEFF__u2014_/* $VF was: spr─¶﻿— */(l);
      this.spr_u00B6_ = (byte)i;
      this.spr_u203C_ = (byte)j;
      this.spr_u201C_ = aint;
   }

   public int spr_u2544__u00B6__uFEFF__u2014_/* $VF was: spr╄¶﻿— */() {
      return this.spr_u2026_;
   }

   public int spr_u215C__u00A7__uFEFF__u2014_/* $VF was: spr⅜§﻿— */() {
      return spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2018_, 6) >> 4, 9), 6);
   }

   public void spr_u2500__u00B6__uFEFF__u2014_/* $VF was: spr─¶﻿— */(int i) {
      this.spr_u2018_ = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2018_, 6) & 240 | i, 9);
   }

   public void spr_u2525__u00A7__uFEFF__u2014_/* $VF was: spr┥§﻿— */(int i) {
      this.spr_u2026_ = i;
   }

   public int spr_u2531__u00A7__uFEFF__u2014_/* $VF was: spr┱§﻿— */() {
      return this.spr_u2031_;
   }

   public int[] spr_uFE34__u00B6__uFEFF__u2014_/* $VF was: spr︴¶﻿— */() {
      return this.spr_u2020_;
   }

   public void spr_u2534__u00A7__uFEFF__u2014_/* $VF was: spr┴§﻿— */(int i) {
      this.spr_u201D_ = i;
   }

   public static void spr_u2546__u00A7__uFEFF__u2014_/* $VF was: spr╆§﻿— */(sprvffa sprvffa, sprsafa sprsafa, sprbgfa sprbgfa) {
      sprvffa.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-1);
      sprvffa.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-38);
      sprvffa.spr_u2022__u00AE_/* $VF was: spr•® */(6 + 2 * sprbgfa.spr_u201C_.length & 65535);
      sprvffa.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)sprbgfa.spr_u201C_.length);

      int i;
      for (int j = i = 0; j < sprbgfa.spr_u201C_.length; j = i) {
         sprvffa.spr_u00AE__u2503_/* $VF was: spr®┃ */(sprsafa.spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[sprbgfa.spr_u201C_[i]].spr_u2539__u2018_/* $VF was: spr┹‘ */());
         int k = (sprsafa.spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[sprbgfa.spr_u201C_[i]].spr_u224C__u2026__uFEFF__u2014_/* $VF was: spr≌…﻿— */() & 255) << 4;
         int l = sprsafa.spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[sprbgfa.spr_u201C_[i]].spr_u251B__u2026__uFEFF__u2014_/* $VF was: spr┛…﻿— */() & 255;
         i++;
         sprvffa.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(k + l));
      }

      sprvffa.spr_u00AE__u2503_/* $VF was: spr®┃ */(sprbgfa.spr_u00B6_);
      sprvffa.spr_u00AE__u2503_/* $VF was: spr®┃ */(sprbgfa.spr_u203C_);
      sprvffa.spr_u00AE__u2503_/* $VF was: spr®┃ */(sprbgfa.spr_u2018_);
   }

   public sprbgfa(byte i, byte j, int k, int l, int i1) {
this((byte)i, (byte)j, k, l, new int[i1]);
   }

   public sprbgfa() {
      int[] aint = new int[10];
      boolean flag = true;
      this.spr_u2020_ = aint;
   }

   public static sprbgfa spr_u2519__u00A7__uFEFF__u2014_/* $VF was: spr┙§﻿— */(spregfa spregfa, sprsafa sprsafa) {
      sprbgfa sprbgfa = new sprbgfa();
      spregfa.spr_u233E__u00A7__uFEFF__u2014_/* $VF was: spr⌾§﻿— */(2);
      int i = 0;
      int[] aint9 = new int[1];
      boolean flag5 = true;
      aint9[0] = i;
      int[] aint = aint9;
      spregfa.spr_u2520__u00A7__uFEFF__u2014_/* $VF was: spr┠§﻿— */(aint9);
      int[] aint10 = new int[i = aint[0]];
      int k2 = 1;
      sprbgfa.spr_u201C_ = aint10;
      int j = 0;

      for (int j2 = j; j2 < i; j2 = j) {
         int k = 0;
         int[] aint6 = new int[1];
         boolean flag2 = true;
         aint6[0] = k;
         int[] aint1 = aint6;
         spregfa.spr_u2520__u00A7__uFEFF__u2014_/* $VF was: spr┠§﻿— */(aint1);
         k = aint1[0];
         boolean flag = false;
      boolean flag1;
         int l = 0;
         int i1 = 0;
         j2 = i1;

         while (true) {
            if (j2 >= sprsafa.spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */().length) {
               flag1 = flag;
               break;
            }

            if ((sprsafa.spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[i1].spr_u2539__u2018_/* $VF was: spr┹‘ */() & 255) == k) {
               flag = true;
               l = i1;
               flag1 = flag;
               break;
            }

            j2 = ++i1;
         }

         if (!flag1) {
            throw new sprfifa(
               sprraia.spr_u201D_,
               new sprxifa(
                  sprali.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     ".R\u001fO\u0018M\u0019X\t\u001d'M\bZMN\u000e\\\u0003\u001d\u000eR\u0000M\u0002S\bS\u0019\u001d\u0004YMY\b[\u0004S\u0004I\u0004R\u0003\u0013M~\fS\u0003R\u0019\u001d\u0001R\fYMT\u0000\\\nXC"
                  )
               )
            );
         }

         sprbgfa.spr_u201C_[j] = k;
         int i2 = 0;
         int[] aint7 = new int[1];
         boolean flag3 = true;
         aint7[0] = i2;
         int[] aint2 = aint7;
         spregfa.spr_u2520__u00A7__uFEFF__u2014_/* $VF was: spr┠§﻿— */(aint2);
         i2 = aint2[0];
         sprgffa sprgffa = sprsafa.spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[l];
         byte b0 = (byte)i2;
         j++;
         sprgffa.spr_uFE3B__u2026__uFEFF__u2014_/* $VF was: spr︻…﻿— */(b0 & 255);
      }

      int j1 = 0;
      int k1 = 0;
      int l1 = 0;
      int[] aint8 = new int[1];
      boolean flag4 = true;
      aint8[0] = j1;
      int[] aint3 = aint8;
      spregfa.spr_u2520__u00A7__uFEFF__u2014_/* $VF was: spr┠§﻿— */(aint3);
      j1 = aint3[0];
      aint9 = new int[1];
      flag5 = true;
      aint9[0] = k1;
      int[] aint4 = aint9;
      spregfa.spr_u2520__u00A7__uFEFF__u2014_/* $VF was: spr┠§﻿— */(aint4);
      k1 = aint4[0];
      aint10 = new int[1];
      k2 = 1;
      aint10[0] = l1;
      int[] aint5 = aint10;
      spregfa.spr_u2520__u00A7__uFEFF__u2014_/* $VF was: spr┠§﻿— */(aint5);
      k2 = l1 = aint5[0];
      sprbgfa.spr_u00B6_ = (byte)j1;
      sprbgfa.spr_u203C_ = (byte)k1;
      sprbgfa.spr_u2018_ = (byte)k2;
      return sprbgfa;
   }

   public void spr_u2513__u00A7__uFEFF__u2014_/* $VF was: spr┓§﻿— */(int i) {
      this.spr_u2031_ = i;
   }

   public void spr_u06E9__u00B6__uFEFF__u2014_/* $VF was: spr۩¶﻿— */(int i) {
      this.spr_u2018_ = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2018_, 6) | i << 4, 9);
   }

   public void spr_u251A__u00B6__uFEFF__u2014_/* $VF was: spr┚¶﻿— */(int[] aint) {
      this.spr_u2020_ = aint;
   }
}
