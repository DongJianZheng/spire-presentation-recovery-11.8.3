package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprntf {
   public static final int spr_u2020_ = 1024;
   public static final int spr_u2026_ = 1824;
   public static final int spr_u203C_ = 2048;
   private static final boolean spr_u201D_ = false;
   public static final int spr_u2031_ = 32;

   public static void spr_u2154__u2243_/* $VF was: spr⅔≃ */(byte[] abyte) {
      sprzfl sprzfl = new sprzfl(256);
      sprzfl.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, 32);
      sprzfl.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
   }

   public static void spr_u25A0__u224B_/* $VF was: spr■≋ */(short[] ashort, byte[] abyte) {
      sprcbg.spr_u2516__u224B_/* $VF was: spr┖≋ */(ashort, abyte);
   }

   public static void spr_u251B__u224B_/* $VF was: spr┛≋ */(short[] ashort, short[] ashort1, byte[] abyte) {
      int l = 0;
      sprcbg.spr_u2588__u2243_/* $VF was: spr█≃ */(ashort, abyte);

      for (int i = 0; l < 256; l = i) {
         int j = 4 * i;
         int k = abyte[1792 + i] & 255;
         ashort1[j + 0] = (short)(k & 3);
         ashort1[j + 1] = (short)(k >>> 2 & 3);
         ashort1[j + 2] = (short)(k >>> 4 & 3);
         int i1 = j + 3;
         short short1 = (short)(k >>> 6);
         i++;
         ashort1[i1] = short1;
      }
   }

   public static void spr_u2585__u2243_/* $VF was: spr▅≃ */(short[] ashort, byte[] abyte, byte[] abyte1) {
      sprcbg.spr_u2588__u2243_/* $VF was: spr█≃ */(ashort, abyte1);
      System.arraycopy(abyte1, 1792, abyte, 0, 32);
   }

   public static void spr_u2587__u2243_/* $VF was: spr▇≃ */(SecureRandom securerandom, byte[] abyte, byte[] abyte1, byte[] abyte2) {
      short[] ashort12 = new short[1024];
      boolean flag = true;
      short[] ashort = ashort12;
      byte[] ashort8 = new byte[32];
      flag = true;
      byte[] abyte3 = (byte[])ashort8;
      spr_u2585__u2243_/* $VF was: spr▅≃ */(ashort, abyte3, abyte2);
      short[] ashort13 = new short[1024];
      boolean flag1 = true;
      short[] ashort1 = ashort13;
      spr_u25A0__u224B_/* $VF was: spr■≋ */(ashort1, abyte3);
      byte[] abyte5 = new byte[32];
      boolean flag2 = true;
      byte[] abyte4 = abyte5;
      securerandom.nextBytes(abyte4);
      short[] ashort9 = new short[1024];
      flag2 = true;
      short[] ashort2 = ashort9;
      sprcbg.spr_u215A__u2243_/* $VF was: spr⅚≃ */(ashort2, abyte4, (byte)0);
      sprcbg.spr_u215F__u2243_/* $VF was: spr⅟≃ */(ashort2);
      short[] ashort10 = new short[1024];
      boolean flag3 = true;
      short[] ashort3 = ashort10;
      sprcbg.spr_u215A__u2243_/* $VF was: spr⅚≃ */(ashort3, abyte4, (byte)1);
      sprcbg.spr_u215F__u2243_/* $VF was: spr⅟≃ */(ashort3);
      short[] ashort11 = new short[1024];
      flag3 = true;
      short[] ashort4 = ashort11;
      sprcbg.spr_u252E__u224B_/* $VF was: spr┮≋ */(ashort1, ashort2, ashort11);
      sprcbg.spr_u2528__u224B_/* $VF was: spr┨≋ */(ashort4, ashort3, ashort4);
      ashort13 = new short[1024];
      flag1 = true;
      short[] ashort5 = ashort13;
      sprcbg.spr_u252E__u224B_/* $VF was: spr┮≋ */(ashort, ashort2, ashort5);
      sprcbg.spr_u253D__u224B_/* $VF was: spr┽≋ */(ashort5);
      short[] ashort8__short_array_737_48 = new short[1024];
      flag = true;
      short[] ashort6 = ashort8__short_array_737_48;
      sprcbg.spr_u215A__u2243_/* $VF was: spr⅚≃ */(ashort6, abyte4, (byte)2);
      sprcbg.spr_u2528__u224B_/* $VF was: spr┨≋ */(ashort5, ashort8__short_array_737_48, ashort5);
      ashort8__short_array_737_48 = new short[1024];
      flag = true;
      short[] ashort7 = ashort8__short_array_737_48;
      spricg.spr_u257A__u2243_/* $VF was: spr╺≃ */(ashort7, ashort5, abyte4, (byte)3);
      spr_u2590__u2243_/* $VF was: spr▐≃ */(abyte1, ashort4, ashort7);
      spricg.spr_u2021__u224B_/* $VF was: spr‡≋ */(abyte, ashort5, ashort7);
      spr_u2154__u2243_/* $VF was: spr⅔≃ */(abyte);
   }

   public static void spr_u2158__u224B_/* $VF was: spr⅘≋ */(byte[] abyte, short[] ashort, byte[] abyte1) {
      sprcbg.spr_u222C__u224B_/* $VF was: spr∬≋ */(abyte, ashort);
      System.arraycopy(abyte1, 0, abyte, 1792, 32);
   }

   public static void spr_u25A2__u224B_/* $VF was: spr▢≋ */(byte[] abyte, short[] ashort, byte[] abyte1) {
      short[] ashort4 = new short[1024];
      boolean flag = true;
      short[] ashort1 = ashort4;
      ashort4 = new short[1024];
      flag = true;
      short[] ashort2 = ashort4;
      spr_u251B__u224B_/* $VF was: spr┛≋ */(ashort1, ashort2, abyte1);
      ashort4 = new short[1024];
      flag = true;
      short[] ashort3 = ashort4;
      sprcbg.spr_u252E__u224B_/* $VF was: spr┮≋ */(ashort, ashort1, ashort3);
      sprcbg.spr_u253D__u224B_/* $VF was: spr┽≋ */(ashort3);
      spricg.spr_u2021__u224B_/* $VF was: spr‡≋ */(abyte, ashort3, ashort2);
      spr_u2154__u2243_/* $VF was: spr⅔≃ */(abyte);
   }

   public static void spr_u2590__u2243_/* $VF was: spr▐≃ */(byte[] abyte, short[] ashort, short[] ashort1) {
      int k = 0;
      sprcbg.spr_u222C__u224B_/* $VF was: spr∬≋ */(abyte, ashort);

      for (int i = 0; k < 256; k = i) {
         int j = 4 * i;
         int l = 1792 + i;
         byte b0 = (byte)(ashort1[j] | ashort1[j + 1] << 2 | ashort1[j + 2] << 4 | ashort1[j + 3] << 6);
         i++;
         abyte[l] = b0;
      }
   }

   public static void spr_u250B__u224B_/* $VF was: spr┋≋ */(SecureRandom securerandom, byte[] abyte, short[] ashort) {
      byte[] ashort5 = new byte[32];
      boolean flag = true;
      byte[] abyte1 = (byte[])ashort5;
      securerandom.nextBytes(abyte1);
      spr_u2154__u2243_/* $VF was: spr⅔≃ */(abyte1);
      short[] ashort6 = new short[1024];
      boolean flag1 = true;
      short[] ashort1 = ashort6;
      spr_u25A0__u224B_/* $VF was: spr■≋ */(ashort1, abyte1);
      byte[] abyte3 = new byte[32];
      flag1 = true;
      byte[] abyte2 = abyte3;
      securerandom.nextBytes(abyte3);
      sprcbg.spr_u215A__u2243_/* $VF was: spr⅚≃ */(ashort, abyte2, (byte)0);
      sprcbg.spr_u215F__u2243_/* $VF was: spr⅟≃ */(ashort);
      short[] ashort5__short_array_737_130 = new short[1024];
      flag = true;
      short[] ashort2 = ashort5__short_array_737_130;
      sprcbg.spr_u215A__u2243_/* $VF was: spr⅚≃ */(ashort2, abyte2, (byte)1);
      sprcbg.spr_u215F__u2243_/* $VF was: spr⅟≃ */(ashort2);
      ashort5__short_array_737_130 = new short[1024];
      flag = true;
      short[] ashort3 = ashort5__short_array_737_130;
      sprcbg.spr_u252E__u224B_/* $VF was: spr┮≋ */(ashort1, ashort, ashort3);
      ashort5__short_array_737_130 = new short[1024];
      flag = true;
      short[] ashort4 = ashort5__short_array_737_130;
      sprcbg.spr_u2528__u224B_/* $VF was: spr┨≋ */(ashort3, ashort2, ashort4);
      spr_u2158__u224B_/* $VF was: spr⅘≋ */(abyte, ashort4, abyte1);
   }
}
