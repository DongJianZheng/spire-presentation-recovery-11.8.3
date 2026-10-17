package com.spire.presentation.packages;

public class sprywea {
   private sprujo spr_u2031_;

   public float[] spr_u2553__u00AE__uFEFF__u2014_/* $VF was: spr╓®﻿— */(int i) {
      float[] afloat1 = new float[i];
      boolean flag = true;
      float[] afloat = afloat1;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         float f = (this.spr_u3180__u00A9__uFEFF__u2014_/* $VF was: sprㆀ©﻿— */() & 65535) / 65535.0F;
         j++;
         afloat[l] = f;
      }

      return afloat;
   }

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u2031_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   public int spr_u3180__u00A9__uFEFF__u2014_/* $VF was: sprㆀ©﻿— */() {
      return spr_u2542__u00A9__uFEFF__u2014_/* $VF was: spr╂©﻿— */(this.spr_u2031_.spr_u201C__u2514_/* $VF was: spr“└ */());
   }

   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      this.spr_u2031_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(i);
   }

   public long spr_u2540__u00AE__uFEFF__u2014_/* $VF was: spr╀®﻿— */() {
      return spr_u252F__u00A9__uFEFF__u2014_/* $VF was: spr┯©﻿— */(this.spr_u2031_.spr_u2514__u2514_/* $VF was: spr└└ */());
   }

   public float[] spr_u2030__u00AE__uFEFF__u2014_/* $VF was: spr‰®﻿— */(int i) {
      float[] afloat1 = new float[i];
      boolean flag = true;
      float[] afloat = afloat1;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         float f = (this.spr_u2541__u00A9__uFEFF__u2014_/* $VF was: spr╁©﻿— */() & 0xFF) / 255.0F;
         j++;
         afloat[l] = f;
      }

      return afloat;
   }

   public byte[] spr_u2046__u2514_/* $VF was: spr⁆└ */(int i) {
      return this.spr_u2031_.spr_u2046__u2514_/* $VF was: spr⁆└ */(i);
   }

   public long spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u2031_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
   }

   public long spr_u2519__u00AE__uFEFF__u2014_/* $VF was: spr┙®﻿— */() {
      return spr_u2521__u00A9__uFEFF__u2014_/* $VF was: spr┡©﻿— */(this.spr_u2031_.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
   }

   public byte spr_u2541__u00A9__uFEFF__u2014_/* $VF was: spr╁©﻿— */() {
      return (byte)(this.spr_u2031_.spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int k1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int l1 = 4 << 4 ^ 2 << 2 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprywea(spreen spreen) {
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      this.spr_u2031_ = new sprujo(spreen);
   }

   public float[] spr_u253E__u00AE__uFEFF__u2014_/* $VF was: spr┾®﻿— */(int i) {
      float[] afloat1 = new float[i];
      boolean flag = true;
      float[] afloat = afloat1;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         float f = (int)(this.spr_u2519__u00AE__uFEFF__u2014_/* $VF was: spr┙®﻿— */() & 4294967295L) / 65536.0F;
         j++;
         afloat[l] = f;
      }

      return afloat;
   }

   public long[] spr_u2109__u00A9__uFEFF__u2014_/* $VF was: spr℉©﻿— */(int i) {
      long[] along1 = new long[i];
      boolean flag = true;
      long[] along = along1;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int i1 = j;
         long l = this.spr_u2519__u00AE__uFEFF__u2014_/* $VF was: spr┙®﻿— */();
         j++;
         along[i1] = l;
      }

      return along;
   }

   private static long spr_u2521__u00A9__uFEFF__u2014_(long arg0) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprtzja.spr_u2243__u2447__uFEFF__u2014_((long)(arg0));
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprvvja recoveredValue2 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprvvja.spr_u2556__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue2));
      long recoveredValue4 = com.spire.presentation.packages.sprtzja.spr_u2589__u2447__uFEFF__u2014_((byte[])(recoveredValue1), (int)(0));
      return recoveredValue4;
   }

   private static long spr_u252F__u00A9__uFEFF__u2014_(long arg0) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprtzja.spr_u3181__u2447__uFEFF__u2014_((long)(arg0));
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprvvja recoveredValue2 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprvvja.spr_u2556__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue2));
      long recoveredValue4 = com.spire.presentation.packages.sprtzja.spr_u25A1__u2447__uFEFF__u2014_((byte[])(recoveredValue1), (int)(0));
      return recoveredValue4;
   }

   private static int spr_u2542__u00A9__uFEFF__u2014_(int arg0) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprtzja.spr_u2542__u2446__uFEFF__u2014_((int)(arg0));
      byte[] recoveredValue1 = recoveredValue0;
      byte recoveredValue2 = recoveredValue0[0];
      int recoveredValue3 = (recoveredValue2 & 255);
      int recoveredValue4 = (recoveredValue3 << 8);
      byte recoveredValue5 = recoveredValue1[1];
      int recoveredValue6 = (recoveredValue5 & 255);
      int recoveredValue7 = (recoveredValue4 | recoveredValue6);
      return (int)(recoveredValue7);
   }
}
