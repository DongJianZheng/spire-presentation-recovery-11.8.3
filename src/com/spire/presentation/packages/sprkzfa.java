package com.spire.presentation.packages;

import java.util.Arrays;

public final class sprkzfa {
   public String spr_u2022_;
   public int spr_u00AE_;
   public int spr_u00A9_;
   public int spr_u2019_;
   public byte[] spr_u00B6_;
   public int spr_u201C_;
   public String spr_u2018_;
   public String spr_u2020_;
   public sprzyfa spr_u2026_;
   private static final int spr_u203C_ = 32;
   private static final int spr_u201D_ = 64;
   public int spr_u2031_;

   public sprkzfa() {
   }

   public sprkzfa(sprzyfa sprzyfa) {
      this.spr_u2026_ = new sprzyfa(sprzyfa);
      byte[] abyte = new byte[10];
      boolean flag = true;
      this.spr_u00B6_ = abyte;
      this.spr_u2022_ = sprzyfa.spr_u2022_;
      this.spr_u2018_ = "";
   }

   public int spr_u2542__u2020__uFEFF__u2014_/* $VF was: spr╂†﻿— */(byte[] abyte, int i) {
      int j = i;
      this.spr_u2026_ = new sprzyfa();
      i += this.spr_u2026_.spr_u2505__u2021__uFEFF__u2014_/* $VF was: spr┅‡﻿— */(abyte, i);
      byte[] abyte1 = new byte[10];
      boolean flag = true;
      this.spr_u00B6_ = abyte1;
      int i2;
      if (abyte.length - j <= 320) {
         int l = i + 128;
         this.spr_u2022_ = this.spr_u2031__u2020__uFEFF__u2014_/* $VF was: spr‱†﻿— */(abyte, i, 64);
         i = l + 64;
         this.spr_u2018_ = this.spr_u2031__u2020__uFEFF__u2014_/* $VF was: spr‱†﻿— */(abyte, l, 32);
         int i1 = i + 4;
         this.spr_u2031_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
         i = i1 + 4;
         this.spr_u00AE_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i1);
         int j1 = i + 8;
         this.spr_u2019_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
         i = j1 + 4;
         this.spr_u201C_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, j1);
         this.spr_u00A9_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
         int k;
         i2 = k = 0;
         i += 4;

         while (i2 < 10) {
            int j2 = k;
            byte b0 = abyte[i];
            i++;
            k++;
            this.spr_u00B6_[j2] = b0;
            i2 = k;
         }

         i += 2;
         i2 = i;
      } else {
         int k1 = i + 128;
         this.spr_u2022_ = this.spr_u2031__u2020__uFEFF__u2014_/* $VF was: spr‱†﻿— */(abyte, i, 64);
         i = k1 + 64;
         this.spr_u2018_ = this.spr_u2031__u2020__uFEFF__u2014_/* $VF was: spr‱†﻿— */(abyte, k1, 32);
         int l1 = i + 64;
         this.spr_u2020_ = this.spr_u2031__u2020__uFEFF__u2014_/* $VF was: spr‱†﻿— */(abyte, i, 32);
         i2 = l1;
      }

      return i2 - j;
   }

   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u2026_.spr_u2523__u2021__uFEFF__u2014_/* $VF was: spr┣‡﻿— */() + 192 + 34;
   }

   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      i = this.spr_u2026_.spr_u2526__u2021__uFEFF__u2014_/* $VF was: spr┦‡﻿— */(abyte, i);
      int j = this.spr_u2022_.length() < 64 ? this.spr_u2022_.length() : 64;

      int k;
      for (int l1 = k = 0; l1 < j; l1 = k) {
         sprjsfa.spr_u2544__u2021__uFEFF__u2014_/* $VF was: spr╄‡﻿— */(abyte, i, this.spr_u2022_.charAt(k++));
         i += 2;
      }

      if (j < 64) {
         Arrays.fill(abyte, i, i + (64 - j) * 2, (byte)0);
      }

      i += (64 - j) * 2;
      j = this.spr_u2018_.length() < 32 ? this.spr_u2018_.length() : 32;

      for (int k1 = k = 0; k1 < j; k1 = k) {
         sprjsfa.spr_u2544__u2021__uFEFF__u2014_/* $VF was: spr╄‡﻿— */(abyte, i, this.spr_u2018_.charAt(k++));
         i += 2;
      }

      if (j < 32) {
         Arrays.fill(abyte, i, i + (32 - j) * 2, (byte)0);
      }

      i += (32 - j) * 2;
      int l = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u2031_);
      i = l + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, l, this.spr_u00AE_);
      int i1 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u2019_);
      i = i1 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i1, 0);
      int j1 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u201C_);
      i = j1 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j1, this.spr_u00A9_);
      System.arraycopy(this.spr_u00B6_, 0, abyte, i, 10);
      return i + 10;
   }

   private String spr_u2031__u2020__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) {
      char[] var10000 = new char[arg2];
      char var10002 = '\u0001';
      char[] var4 = var10000;

      int var5;
      for(int var9 = var5 = 0; var9 < arg2; var9 = var5) {
         int var10001 = var5;
         var10002 = sprjsfa.spr_u250A__u2020__uFEFF__u2014_(arg0, arg1);
         ++var5;
         var4[var10001] = var10002;
         arg1 += 2;
      }

      for(int var10 = var5 = 0; var10 < arg2 && var4[var5] != 0; var10 = var5) {
         ++var5;
      }

      if (var5 < arg2) {
         var10000 = new char[var5];
         var10002 = '\u0001';
         char[] var6 = var10000;

         int var7;
         for(int var12 = var7 = 0; var12 < var5; var12 = var7) {
            int var13 = var7;
            var10002 = var4[var7];
            ++var7;
            var6[var13] = var10002;
         }

         var4 = var6;
      }

      return new String(var4);
   }
}
