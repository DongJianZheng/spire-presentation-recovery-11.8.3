package com.spire.presentation.packages;

public class spridfa {
   private int[] spr_u2122_;
   private int[] spr_u2021_;
   private byte spr_u2022_;
   private int[] spr_u00AE_;
   private int[] spr_u00A9_;
   private int[] spr_u2019_;
   private int[] spr_u00B6_;
   private int[] spr_u201C_;
   private boolean spr_u2018_;
   private byte[] spr_u2020_;
   private byte[] spr_u2026_;
   private short[] spr_u203C_;
   private byte[] spr_u201D_;
   public byte spr_u2031_;

   public void spr_u00AE__u2018__uFEFF__u2014_/* $VF was: spr®‘﻿— */(int[] aint) {
      this.spr_u201C_ = aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l1 = 2 << 3 ^ 2 ^ 5;
      int i2 = (2 ^ 5) << 4 ^ 2 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int j1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int k1 = 3;
      int l = j1;
      int i = l1;

      while (l >= 0) {
         int i1 = j;
         char c0 = s.charAt(j);
         j--;
         achar[i1] = (char)(c0 ^ i);
         if (j < 0) {
            break;
         }

         k1 = j--;
         achar[k1] = (char)(s.charAt(k1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public int[] spr_u232E__u2026__uFEFF__u2014_/* $VF was: spr⌮…﻿— */() {
      return this.spr_u00AE_;
   }

   public void spr_u222D__u2026__uFEFF__u2014_/* $VF was: spr∭…﻿— */(int[] aint) {
      this.spr_u2019_ = aint;
   }

   public byte[] spr_u25CF__u203B_/* $VF was: spr●※ */() {
      return this.spr_u201D_;
   }

   public void spr_u232D__u2026__uFEFF__u2014_/* $VF was: spr⌭…﻿— */(int[] aint) {
      this.spr_u00B6_ = aint;
   }

   public void spr_u2550__u2026__uFEFF__u2014_/* $VF was: spr═…﻿— */(byte[] abyte) {
      this.spr_u201D_ = abyte;
   }

   public void spr_u2155__u2026__uFEFF__u2014_/* $VF was: spr⅕…﻿— */(int[] aint) {
      this.spr_u2021_ = aint;
   }

   public int[] spr_u00A9__u2018__uFEFF__u2014_/* $VF was: spr©‘﻿— */() {
      return this.spr_u2019_;
   }

   public boolean spr_u2534__u2026__uFEFF__u2014_/* $VF was: spr┴…﻿— */() {
      return this.spr_u2018_;
   }

   public void spr_u250F__u2026__uFEFF__u2014_/* $VF was: spr┏…﻿— */(int[] aint) {
      this.spr_u00A9_ = aint;
   }

   public short[] spr_u2592__u00B6__uFEFF__u2014_/* $VF was: spr▒¶﻿— */() {
      return this.spr_u203C_;
   }

   public static spridfa[] spr_u2590__u00A7__uFEFF__u2014_/* $VF was: spr▐§﻿— */(spregfa spregfa) {
      sprvrx sprvrx = new sprvrx();
      int i = 0;
      int j = 2;
      int[] aint4 = new int[1];
      int k2 = 1;
      aint4[0] = i;
      int[] aint = aint4;
      spregfa.spr_u2440__u00B6__uFEFF__u2014_/* $VF was: spr⑀¶﻿— */(aint);
      i = aint[0];
      int k1 = j;

      while (k1 < i) {
         spridfa spridfa = new spridfa();
         byte b0 = 0;
         aint4 = new int[1];
         k2 = 1;
         aint4[0] = b0;
         int[] aint1 = aint4;
         spregfa.spr_u2520__u00A7__uFEFF__u2014_/* $VF was: spr┠§﻿— */(aint1);
         k2 = aint1[0];
         int l2 = aint1[0];
         j++;
         spridfa.spr_u2031_ = (byte)k2;
         int k = 0;
         int l = 1;

         for (int l1 = l; l1 <= 16; l1 = l) {
            int i1 = 0;
            aint4 = new int[1];
            byte b1 = 1;
            aint4[0] = i1;
            int[] aint2 = aint4;
            spregfa.spr_u2520__u00A7__uFEFF__u2014_/* $VF was: spr┠§﻿— */(aint2);
            i1 = aint2[0];
            spridfa.spr_u201D_[l] = (byte)i1;
            b1 = spridfa.spr_u201D_[l];
            l++;
            k += b1 & 255;
         }

         j += 16;

         for (int i2 = l = 0; i2 < k; i2 = l) {
            int j1 = 0;
            aint4 = new int[1];
            int j2 = 1;
            aint4[0] = j1;
            int[] aint3 = aint4;
            spregfa.spr_u2520__u00A7__uFEFF__u2014_/* $VF was: spr┠§﻿— */(aint3);
            j1 = aint3[0];
            j2 = l;
            byte b2 = (byte)j1;
            l++;
            spridfa.spr_u2026_[j2] = b2;
         }

         k1 = j = j + k;
         spridfa.spr_u3181__u2026__uFEFF__u2014_/* $VF was: sprㆁ…﻿— */();
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spridfa);
      }

      spridfa[] aspridfa = new spridfa[0];
      boolean flag = true;
      return (com.spire.presentation.packages.spridfa[])sprvrx.toArray(aspridfa);
   }

   public spridfa(byte[] abyte, byte[] abyte1) {
      int[] aint3 = new int[256];
      boolean flag4 = true;
      this.spr_u00A9_ = aint3;
      int[] aint2 = new int[256];
      boolean flag3 = true;
      this.spr_u00AE_ = aint2;
      byte[] abyte2 = new byte[256];
      boolean flag2 = true;
      this.spr_u2026_ = abyte2;
      int[] aint1 = new int[256];
      boolean flag1 = true;
      this.spr_u2021_ = aint1;
      int[] aint = new int[256];
      boolean flag = true;
      this.spr_u2122_ = aint;
      this.spr_u201D_ = abyte;
      this.spr_u2026_ = abyte1;
   }

   public int[] spr_u2503__u2026__uFEFF__u2014_/* $VF was: spr┃…﻿— */() {
      return this.spr_u00B6_;
   }

   public byte[] spr_u2553__u00B6__uFEFF__u2014_/* $VF was: spr╓¶﻿— */() {
      return this.spr_u2020_;
   }

   public void spr_u3181__u2026__uFEFF__u2014_() {
      this.spr_u2508__u2026__uFEFF__u2014_();
      this.spr_u252C__u2026__uFEFF__u2014_();
      this.spr_u2507__u2026__uFEFF__u2014_();
      this.spr_u25A1__u2026__uFEFF__u2014_();
      this.spr_u2581__u2026__uFEFF__u2014_();
      return;
   }

   public void spr_u2590__u2026__uFEFF__u2014_/* $VF was: spr▐…﻿— */(short[] ashort) {
      this.spr_u203C_ = ashort;
   }

   public int[] spr_u2590__u00B6__uFEFF__u2014_/* $VF was: spr▐¶﻿— */() {
      return this.spr_u2122_;
   }

   public spridfa(byte i, byte j, byte[] abyte, byte[] abyte1) {
      int[] aint3 = new int[256];
      boolean flag4 = true;
      this.spr_u00A9_ = aint3;
      int[] aint2 = new int[256];
      boolean flag3 = true;
      this.spr_u00AE_ = aint2;
      byte[] abyte2 = new byte[256];
      boolean flag2 = true;
      this.spr_u2026_ = abyte2;
      int[] aint1 = new int[256];
      boolean flag1 = true;
      this.spr_u2021_ = aint1;
      int[] aint = new int[256];
      boolean flag = true;
      this.spr_u2122_ = aint;
      this.spr_u2243__u2026__uFEFF__u2014_/* $VF was: spr≃…﻿— */((byte)j);
      this.spr_u2513__u2026__uFEFF__u2014_/* $VF was: spr┓…﻿— */((byte)i);
      this.spr_u201D_ = abyte;
      this.spr_u2026_ = abyte1;
      this.spr_u3181__u2026__uFEFF__u2014_/* $VF was: sprㆁ…﻿— */();
   }

   public spridfa() {
      int[] aint3 = new int[256];
      boolean flag5 = true;
      this.spr_u00A9_ = aint3;
      int[] aint2 = new int[256];
      boolean flag4 = true;
      this.spr_u00AE_ = aint2;
      byte[] abyte1 = new byte[256];
      boolean flag3 = true;
      this.spr_u2026_ = abyte1;
      int[] aint1 = new int[256];
      boolean flag2 = true;
      this.spr_u2021_ = aint1;
      int[] aint = new int[256];
      boolean flag1 = true;
      this.spr_u2122_ = aint;
      byte[] abyte = new byte[17];
      boolean flag = true;
      this.spr_u201D_ = abyte;
   }

   public byte spr_u00B6__u250D_/* $VF was: spr¶┍ */() {
      return (byte)(this.spr_u2031_ & 0xFF & 15);
   }

   public byte spr_u2542__u2026__uFEFF__u2014_/* $VF was: spr╂…﻿— */() {
      return this.spr_u2022_;
   }

   public void spr_u233B__u2026__uFEFF__u2014_/* $VF was: spr⌻…﻿— */(int[] aint) {
      this.spr_u00AE_ = aint;
   }

   public static void spr_u2556__u2026__uFEFF__u2014_/* $VF was: spr╖…﻿— */(sprvffa sprvffa, spridfa[] aspridfa) {
      sprpdja sprpdja = new sprpdja();
      sprvffa.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-1);
      sprvffa.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-60);
      spridfa[] aspridfa1 = aspridfa;
      int i = aspridfa.length;

      int j;
      for (int k1 = j = 0; k1 < i; k1 = j) {
         spridfa spridfa = aspridfa1[j];
         sprpdja.spr_u00AE__u2503_/* $VF was: spr®┃ */(spridfa.spr_u2031_);
         int k = 0;

         int l;
         for (int i1 = l = 1; i1 <= 16; i1 = l) {
            sprpdja.spr_u00AE__u2503_/* $VF was: spr®┃ */(spridfa.spr_u201D_[l]);
            byte b0 = spridfa.spr_u201D_[l];
            l++;
            k += b0 & 255;
         }

         for (int j1 = l = 0; j1 < k; j1 = l) {
            sprpdja.spr_u00AE__u2503_/* $VF was: spr®┃ */(spridfa.spr_u2026_[l++]);
         }

         j++;
         spridfa.spr_u2018_ = true;
      }

      sprvffa.spr_u2022__u00AE_/* $VF was: spr•® */((int)(sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */() + 2L & 65535L));
      sprvffa.spr_u25A1__u00A9_/* $VF was: spr□© */(sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */());
   }

   public byte[] spr_u25A6__u2026__uFEFF__u2014_/* $VF was: spr▦…﻿— */() {
      return this.spr_u2026_;
   }

   public int[] spr_u00AE__u2026__uFEFF__u2014_/* $VF was: spr®…﻿— */() {
      return this.spr_u00A9_;
   }

   public void spr_u25A4__u00B6__uFEFF__u2014_/* $VF was: spr▤¶﻿— */(byte[] abyte) {
      this.spr_u2026_ = abyte;
   }

   public int[] spr_u322C__u20DD__u00B6__uFEFF__u2014_/* $VF was: spr㈬⃝¶﻿— */() {
      return this.spr_u2021_;
   }

   public void spr_u2513__u2026__uFEFF__u2014_/* $VF was: spr┓…﻿— */(byte i) {
      this.spr_u2031_ = (byte)(this.spr_u2031_ & 0xFF | (i & 0xFF) << 4);
   }

   public void spr_u2019__u2026__uFEFF__u2014_/* $VF was: spr’…﻿— */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   public byte spr_u2109__u00B6__uFEFF__u2014_/* $VF was: spr℉¶﻿— */() {
      return (byte)((this.spr_u2031_ & 255) >> 4);
   }

   public void spr_u215A__u00B6__uFEFF__u2014_/* $VF was: spr⅚¶﻿— */(byte[] abyte) {
      this.spr_u2020_ = abyte;
   }

   public void spr_u252B__u2026__uFEFF__u2014_/* $VF was: spr┫…﻿— */(int[] aint) {
      this.spr_u2122_ = aint;
   }

   public int[] spr_u2021__u2026__uFEFF__u2014_/* $VF was: spr‡…﻿— */() {
      return this.spr_u201C_;
   }

   public void spr_u2243__u2026__uFEFF__u2014_/* $VF was: spr≃…﻿— */(byte i) {
      this.spr_u2031_ = (byte)(this.spr_u2031_ & 0xFF & 240 | i & 0xFF);
   }

   public void spr_u215A__u2026__uFEFF__u2014_/* $VF was: spr⅚…﻿— */(byte i) {
      this.spr_u2022_ = (byte)i;
   }

   private void spr_u2507__u2026__uFEFF__u2014_() {
      short[] recoveredValue0 = new short[18];
      ((com.spire.presentation.packages.spridfa)(this)).spr_u203C_ = recoveredValue0;
      int[] recoveredValue1 = new int[18];
      ((com.spire.presentation.packages.spridfa)(this)).spr_u2019_ = recoveredValue1;
      int[] recoveredValue2 = new int[18];
      ((com.spire.presentation.packages.spridfa)(this)).spr_u00B6_ = recoveredValue2;
      int recoveredValue3 = 0;
      int recoveredValue4 = 1;
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(recoveredValue4);
      int recoveredValue7 = (int)(1);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 > 16) {
            int[] recoveredValue9 = ((com.spire.presentation.packages.spridfa)(this)).spr_u2019_;
            recoveredValue9[17] = 2147483647;
            return;
         } else {
            byte[] recoveredValue10 = ((com.spire.presentation.packages.spridfa)(this)).spr_u201D_;
            byte recoveredValue11 = recoveredValue10[recoveredValue6];
            int recoveredValue12 = (recoveredValue11 & 255);
            if (recoveredValue12 == 0) {
               int[] recoveredValue13 = ((com.spire.presentation.packages.spridfa)(this)).spr_u2019_;
               recoveredValue13[recoveredValue6] = -1;
               int recoveredValue14 = recoveredValue6 + (1);
               int recoveredValue15 = (int)(recoveredValue5);
               int recoveredValue16 = (int)(recoveredValue14);
               int recoveredValue17 = (int)(recoveredValue14);
               recoveredValue5 = recoveredValue15;
               recoveredValue6 = recoveredValue16;
               recoveredValue7 = recoveredValue17;
               continue looprecoveredValue8;
            } else {
               int[] recoveredValue18 = ((com.spire.presentation.packages.spridfa)(this)).spr_u00B6_;
               int[] recoveredValue19 = ((com.spire.presentation.packages.spridfa)(this)).spr_u201C_;
               int recoveredValue20 = recoveredValue19[recoveredValue5];
               int recoveredValue21 = (recoveredValue5 - recoveredValue20);
               recoveredValue18[recoveredValue6] = recoveredValue21;
               byte[] recoveredValue22 = ((com.spire.presentation.packages.spridfa)(this)).spr_u201D_;
               byte recoveredValue23 = recoveredValue22[recoveredValue6];
               int recoveredValue24 = (recoveredValue23 & 255);
               int recoveredValue25 = (recoveredValue5 + recoveredValue24);
               int recoveredValue26 = recoveredValue25;
               int[] recoveredValue27 = ((com.spire.presentation.packages.spridfa)(this)).spr_u2019_;
               int[] recoveredValue28 = ((com.spire.presentation.packages.spridfa)(this)).spr_u201C_;
               int recoveredValue29 = (recoveredValue26 - 1);
               int recoveredValue30 = recoveredValue28[recoveredValue29];
               recoveredValue27[recoveredValue6] = recoveredValue30;
               int recoveredValue31 = recoveredValue6 + (1);
               int recoveredValue32 = (int)(recoveredValue26);
               int recoveredValue33 = (int)(recoveredValue31);
               int recoveredValue34 = (int)(recoveredValue31);
               recoveredValue5 = recoveredValue32;
               recoveredValue6 = recoveredValue33;
               recoveredValue7 = recoveredValue34;
               continue looprecoveredValue8;
            }
         }
      }
   }

   private void spr_u25A1__u2026__uFEFF__u2014_() {
      int[] recoveredValue0 = new int[257];
      ((com.spire.presentation.packages.spridfa)(this)).spr_u00A9_ = recoveredValue0;
      int[] recoveredValue1 = new int[257];
      ((com.spire.presentation.packages.spridfa)(this)).spr_u00AE_ = recoveredValue1;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         byte recoveredValue6 = ((com.spire.presentation.packages.spridfa)(this)).spr_u2022_;
         int recoveredValue7 = (recoveredValue6 & 255);
         if (recoveredValue4 >= recoveredValue7) {
            return;
         } else {
            byte[] recoveredValue8 = ((com.spire.presentation.packages.spridfa)(this)).spr_u2026_;
            byte recoveredValue9 = recoveredValue8[recoveredValue3];
            int recoveredValue10 = (recoveredValue9 & 255);
            int recoveredValue11 = recoveredValue10;
            int[] recoveredValue12 = ((com.spire.presentation.packages.spridfa)(this)).spr_u00A9_;
            int[] recoveredValue13 = ((com.spire.presentation.packages.spridfa)(this)).spr_u201C_;
            int recoveredValue14 = recoveredValue13[recoveredValue3];
            recoveredValue12[recoveredValue11] = recoveredValue14;
            int[] recoveredValue15 = ((com.spire.presentation.packages.spridfa)(this)).spr_u00AE_;
            byte[] recoveredValue16 = ((com.spire.presentation.packages.spridfa)(this)).spr_u2020_;
            byte recoveredValue17 = recoveredValue16[recoveredValue3];
            int recoveredValue18 = (recoveredValue17 & 255);
            int recoveredValue19 = recoveredValue3 + (1);
            recoveredValue15[recoveredValue11] = recoveredValue18;
            int recoveredValue20 = (int)(recoveredValue19);
            int recoveredValue21 = (int)(recoveredValue19);
            recoveredValue3 = recoveredValue20;
            recoveredValue4 = recoveredValue21;
            continue looprecoveredValue5;
         }
      }
   }

   private void spr_u252C__u2026__uFEFF__u2014_() {
      int[] recoveredValue0 = new int[257];
      ((com.spire.presentation.packages.spridfa)(this)).spr_u201C_ = recoveredValue0;
      int recoveredValue1 = 0;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.spridfa)(this)).spr_u2020_;
      byte recoveredValue3 = recoveredValue2[0];
      int recoveredValue4 = (recoveredValue3 & 255);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue1);
      int recoveredValue8 = (int)(recoveredValue5);
      int recoveredValue9 = (int)(recoveredValue6);
      com.spire.presentation.packages.spridfa recoveredValue10 = (com.spire.presentation.packages.spridfa)(this);
      looprecoveredValue11: while (true) {
         byte[] recoveredValue12 = ((com.spire.presentation.packages.spridfa)(recoveredValue10)).spr_u2020_;
         byte recoveredValue13 = recoveredValue12[recoveredValue9];
         int recoveredValue14 = (recoveredValue13 & 255);
         if (recoveredValue14 == 0) {
            return;
         } else {
            int recoveredValue15 = (int)(recoveredValue7);
            int recoveredValue16 = (int)(recoveredValue9);
            com.spire.presentation.packages.spridfa recoveredValue17 = (com.spire.presentation.packages.spridfa)(this);
            looprecoveredValue18: while (true) {
               byte[] recoveredValue19 = ((com.spire.presentation.packages.spridfa)(recoveredValue17)).spr_u2020_;
               byte recoveredValue20 = recoveredValue19[recoveredValue16];
               int recoveredValue21 = (recoveredValue20 & 255);
               if (recoveredValue21 != recoveredValue8) {
                  int recoveredValue22 = recoveredValue8 + (1);
                  int recoveredValue23 = (recoveredValue15 << 1);
                  int recoveredValue24 = recoveredValue23;
                  int recoveredValue25 = (int)(recoveredValue24);
                  int recoveredValue26 = (int)(recoveredValue22);
                  int recoveredValue27 = (int)(recoveredValue16);
                  com.spire.presentation.packages.spridfa recoveredValue28 = (com.spire.presentation.packages.spridfa)(this);
                  recoveredValue7 = recoveredValue25;
                  recoveredValue8 = recoveredValue26;
                  recoveredValue9 = recoveredValue27;
                  recoveredValue10 = recoveredValue28;
                  continue looprecoveredValue11;
               } else {
                  int[] recoveredValue29 = ((com.spire.presentation.packages.spridfa)(this)).spr_u201C_;
                  int recoveredValue30 = recoveredValue16 + (1);
                  int recoveredValue31 = recoveredValue15 + (1);
                  recoveredValue29[recoveredValue16] = recoveredValue15;
                  int recoveredValue32 = (int)(recoveredValue31);
                  int recoveredValue33 = (int)(recoveredValue30);
                  com.spire.presentation.packages.spridfa recoveredValue34 = (com.spire.presentation.packages.spridfa)(this);
                  recoveredValue15 = recoveredValue32;
                  recoveredValue16 = recoveredValue33;
                  recoveredValue17 = recoveredValue34;
                  continue looprecoveredValue18;
               }
            }
         }
      }
   }

   private void spr_u2581__u2026__uFEFF__u2014_() {
      int[] recoveredValue0 = ((com.spire.presentation.packages.spridfa)(this)).spr_u322C__u20DD__u00B6__uFEFF__u2014_();
      int[] recoveredValue1 = ((com.spire.presentation.packages.spridfa)(this)).spr_u322C__u20DD__u00B6__uFEFF__u2014_();
      int recoveredValue2 = recoveredValue1.length;
      com.spire.presentation.packages.sprsmfa.spr_u2532__u201D__uFEFF__u2014_((int[])(recoveredValue0), (int)(0), (int)(recoveredValue2));
      int recoveredValue3 = 0;
      int recoveredValue4 = 1;
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(recoveredValue4);
      int recoveredValue7 = (int)(1);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 > 8) {
            return;
         } else {
            int recoveredValue9 = 1;
            int recoveredValue10 = (int)(recoveredValue5);
            int recoveredValue11 = (int)(recoveredValue9);
            int recoveredValue12 = (int)(1);
            looprecoveredValue13: while (true) {
               byte[] recoveredValue14 = ((com.spire.presentation.packages.spridfa)(this)).spr_u201D_;
               byte recoveredValue15 = recoveredValue14[recoveredValue6];
               int recoveredValue16 = (recoveredValue15 & 255);
               if (recoveredValue12 > recoveredValue16) {
                  int recoveredValue17 = recoveredValue6 + (1);
                  int recoveredValue18 = (int)(recoveredValue10);
                  int recoveredValue19 = (int)(recoveredValue17);
                  int recoveredValue20 = (int)(recoveredValue17);
                  recoveredValue5 = recoveredValue18;
                  recoveredValue6 = recoveredValue19;
                  recoveredValue7 = recoveredValue20;
                  continue looprecoveredValue8;
               } else {
                  int[] recoveredValue21 = ((com.spire.presentation.packages.spridfa)(this)).spr_u201C_;
                  int recoveredValue22 = recoveredValue21[recoveredValue10];
                  int recoveredValue23 = (8 - recoveredValue6);
                  int recoveredValue24 = (recoveredValue22 << recoveredValue23);
                  int recoveredValue25 = recoveredValue24;
                  int recoveredValue26 = (8 - recoveredValue6);
                  int recoveredValue27 = (1 << recoveredValue26);
                  int recoveredValue28 = recoveredValue27;
                  int recoveredValue29 = (int)(recoveredValue25);
                  int recoveredValue30 = (int)(recoveredValue28);
                  int recoveredValue31 = (int)(recoveredValue27);
                  looprecoveredValue32: while (true) {
                     if (recoveredValue31 <= 0) {
                        int recoveredValue33 = recoveredValue11 + (1);
                        int recoveredValue34 = recoveredValue10 + (1);
                        int recoveredValue35 = (int)(recoveredValue34);
                        int recoveredValue36 = (int)(recoveredValue33);
                        int recoveredValue37 = (int)(recoveredValue33);
                        recoveredValue10 = recoveredValue35;
                        recoveredValue11 = recoveredValue36;
                        recoveredValue12 = recoveredValue37;
                        continue looprecoveredValue13;
                     } else {
                        int[] recoveredValue38 = ((com.spire.presentation.packages.spridfa)(this)).spr_u2021_;
                        short recoveredValue39 = (short)(recoveredValue6);
                        recoveredValue38[recoveredValue29] = recoveredValue39;
                        int[] recoveredValue40 = ((com.spire.presentation.packages.spridfa)(this)).spr_u2122_;
                        byte[] recoveredValue41 = ((com.spire.presentation.packages.spridfa)(this)).spr_u2026_;
                        byte recoveredValue42 = recoveredValue41[recoveredValue10];
                        int recoveredValue43 = (recoveredValue42 & 255);
                        int recoveredValue44 = recoveredValue29 + (1);
                        recoveredValue40[recoveredValue29] = recoveredValue43;
                        int recoveredValue45 = recoveredValue30 + (-1);
                        int recoveredValue46 = (int)(recoveredValue44);
                        int recoveredValue47 = (int)(recoveredValue45);
                        int recoveredValue48 = (int)(recoveredValue45);
                        recoveredValue29 = recoveredValue46;
                        recoveredValue30 = recoveredValue47;
                        recoveredValue31 = recoveredValue48;
                        continue looprecoveredValue32;
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u2508__u2026__uFEFF__u2014_() {
      byte[] recoveredValue0 = new byte[257];
      ((com.spire.presentation.packages.spridfa)(this)).spr_u2020_ = recoveredValue0;
      int recoveredValue1 = 0;
      int recoveredValue2 = 1;
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(recoveredValue2);
      int recoveredValue5 = (int)(1);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = (recoveredValue5 & 255);
         if (recoveredValue7 > 16) {
            byte[] recoveredValue8 = ((com.spire.presentation.packages.spridfa)(this)).spr_u2020_;
            int recoveredValue9 = (recoveredValue3 & 255);
            recoveredValue8[recoveredValue9] = (byte)(0);
            ((com.spire.presentation.packages.spridfa)(this)).spr_u2022_ = (byte)(recoveredValue3);
            return;
         } else {
            int recoveredValue10 = 1;
            int recoveredValue11 = (int)(recoveredValue3);
            int recoveredValue12 = (int)(recoveredValue10);
            int recoveredValue13 = (int)(1);
            looprecoveredValue14: while (true) {
               byte[] recoveredValue15 = ((com.spire.presentation.packages.spridfa)(this)).spr_u201D_;
               int recoveredValue16 = (recoveredValue4 & 255);
               byte recoveredValue17 = recoveredValue15[recoveredValue16];
               int recoveredValue18 = (recoveredValue17 & 255);
               if (recoveredValue13 > recoveredValue18) {
                  int recoveredValue19 = (recoveredValue4 + 1);
                  byte recoveredValue20 = (byte)(recoveredValue19);
                  byte recoveredValue21 = recoveredValue20;
                  int recoveredValue22 = (int)(recoveredValue11);
                  int recoveredValue23 = (int)(recoveredValue21);
                  int recoveredValue24 = (int)(recoveredValue20);
                  recoveredValue3 = recoveredValue22;
                  recoveredValue4 = recoveredValue23;
                  recoveredValue5 = recoveredValue24;
                  continue looprecoveredValue6;
               } else {
                  byte[] recoveredValue25 = ((com.spire.presentation.packages.spridfa)(this)).spr_u2020_;
                  int recoveredValue26 = (recoveredValue11 + 1);
                  byte recoveredValue27 = (byte)(recoveredValue26);
                  byte recoveredValue28 = recoveredValue27;
                  int recoveredValue29 = (recoveredValue11 & 255);
                  int recoveredValue30 = recoveredValue12 + (1);
                  recoveredValue25[recoveredValue29] = (byte)(recoveredValue4);
                  int recoveredValue31 = (int)(recoveredValue28);
                  int recoveredValue32 = (int)(recoveredValue30);
                  int recoveredValue33 = (int)(recoveredValue30);
                  recoveredValue11 = recoveredValue31;
                  recoveredValue12 = recoveredValue32;
                  recoveredValue13 = recoveredValue33;
                  continue looprecoveredValue14;
               }
            }
         }
      }
   }
}
