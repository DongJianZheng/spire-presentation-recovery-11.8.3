package com.spire.presentation.packages;

import java.nio.ByteBuffer;

public final class sprhbga {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 4 << 1;
      int l1 = 5 << 4 ^ 1 << 1;
      int i2 = (2 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static int[] spr_u3020__u2042__uFEFF__u2014_/* $VF was: spr〠⁂﻿— */(float[] afloat, int[] aint) {
      if (afloat == null) {
         return null;
      }

      if (afloat.length == 0) {
         int[] aint2 = new int[0];
         boolean flag = true;
         return aint2;
      }

      int[] aint3;
      if (aint == null) {
         aint3 = new int[afloat.length];
         boolean flag1 = true;
      } else {
         aint3 = aint;
      }

      int[] aint1 = aint3;

      int i;
      for (int j = i = 0; j < afloat.length; j = i) {
         int l = i;
         int k = (int)afloat[i];
         i++;
         aint1[l] = k;
      }

      return aint1;
   }

   public static float[] spr_u253A__u2042__uFEFF__u2014_/* $VF was: spr┺⁂﻿— */(Float[] afloat, float[] afloat1) {
      if (afloat == null) {
         return null;
      }

      if (afloat.length == 0) {
         float[] afloat3 = new float[0];
         boolean flag = true;
         return afloat3;
      }

      float[] afloat4;
      if (afloat1 == null) {
         afloat4 = new float[afloat.length];
         boolean flag1 = true;
      } else {
         afloat4 = afloat1;
      }

      float[] afloat2 = afloat4;

      int i;
      for (int j = i = 0; j < afloat.length; j = i) {
         int k = i;
         float f = afloat[i];
         i++;
         afloat2[k] = f;
      }

      return afloat2;
   }

   public static Float[] spr_u257D__u2042__uFEFF__u2014_/* $VF was: spr╽⁂﻿— */(float[] afloat, Float[] afloat1) {
      if (afloat == null) {
         return null;
      }

      if (afloat.length == 0) {
         Float[] afloat3 = new Float[0];
         boolean flag = true;
         return afloat3;
      }

      Float[] afloat4;
      if (afloat1 == null) {
         afloat4 = new Float[afloat.length];
         boolean flag1 = true;
      } else {
         afloat4 = afloat1;
      }

      Float[] afloat2 = afloat4;

      int i;
      for (int j = i = 0; j < afloat.length; j = i) {
         int k = i;
         Float f = afloat[i];
         i++;
         afloat2[k] = f;
      }

      return afloat2;
   }

   public static Byte[] spr_u2531__u2042__uFEFF__u2014_/* $VF was: spr┱⁂﻿— */(byte[] abyte, Byte[] abyte1) {
      if (abyte == null) {
         return null;
      }

      if (abyte.length == 0) {
         Byte[] abyte3 = new Byte[0];
         boolean flag = true;
         return abyte3;
      }

      Byte[] abyte4;
      if (abyte1 == null) {
         abyte4 = new Byte[abyte.length];
         boolean flag1 = true;
      } else {
         abyte4 = abyte1;
      }

      Byte[] abyte2 = abyte4;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = i;
         Byte obyte = abyte[i];
         i++;
         abyte2[k] = obyte;
      }

      return abyte2;
   }

   public static String[] spr_u21AE__u203B__uFEFF__u2014_/* $VF was: spr↮※﻿— */(Object[] aobject, String[] astring) {
      if (aobject == null) {
         return null;
      }

      if (aobject.length == 0) {
         String[] astring2 = new String[0];
         boolean flag = true;
         return astring2;
      }

      String[] astring3;
      if (astring == null) {
         astring3 = new String[aobject.length];
         boolean flag1 = true;
      } else {
         astring3 = astring;
      }

      String[] astring1 = astring3;

      int i;
      for (int j = i = 0; j < aobject.length; j = i) {
         int k = i;
         String s = (String)aobject[i];
         i++;
         astring1[k] = s;
      }

      return astring1;
   }

   public static Double[] spr_u2538__u2042__uFEFF__u2014_/* $VF was: spr┸⁂﻿— */(double[] adouble, Double[] adouble1) {
      if (adouble == null) {
         return null;
      }

      if (adouble.length == 0) {
         Double[] adouble3 = new Double[0];
         boolean flag = true;
         return adouble3;
      }

      Double[] adouble4;
      if (adouble1 == null) {
         adouble4 = new Double[adouble.length];
         boolean flag1 = true;
      } else {
         adouble4 = adouble1;
      }

      Double[] adouble2 = adouble4;

      int i;
      for (int j = i = 0; j < adouble.length; j = i) {
         int k = i;
         Double d0 = adouble[i];
         i++;
         adouble2[k] = d0;
      }

      return adouble2;
   }

   public static int[] spr_u2247__u203B__uFEFF__u2014_/* $VF was: spr≇※﻿— */(double[] adouble, int[] aint) {
      if (adouble == null) {
         return null;
      }

      if (adouble.length == 0) {
         int[] aint2 = new int[0];
         boolean flag = true;
         return aint2;
      }

      int[] aint3;
      if (aint == null) {
         aint3 = new int[adouble.length];
         boolean flag1 = true;
      } else {
         aint3 = aint;
      }

      int[] aint1 = aint3;

      int i;
      for (int j = i = 0; j < adouble.length; j = i) {
         int l = i;
         int k = (int)adouble[i];
         i++;
         aint1[l] = k;
      }

      return aint1;
   }

   public static Character[] spr_u3027__u2042__uFEFF__u2014_/* $VF was: spr〧⁂﻿— */(char[] achar, Character[] acharacter) {
      if (achar == null) {
         return null;
      }

      if (achar.length == 0) {
         Character[] acharacter2 = new Character[0];
         boolean flag = true;
         return acharacter2;
      }

      Character[] acharacter3;
      if (acharacter == null) {
         acharacter3 = new Character[achar.length];
         boolean flag1 = true;
      } else {
         acharacter3 = acharacter;
      }

      Character[] acharacter1 = acharacter3;

      int i;
      for (int j = i = 0; j < achar.length; j = i) {
         int k = i;
         Character character = achar[i];
         i++;
         acharacter1[k] = character;
      }

      return acharacter1;
   }

   public static byte[] spr_u2103__u2042__uFEFF__u2014_/* $VF was: spr℃⁂﻿— */(Object[] aobject, byte[] abyte) {
      if (aobject == null) {
         return null;
      }

      if (aobject.length == 0) {
         byte[] abyte2 = new byte[0];
         boolean flag = true;
         return abyte2;
      }

      byte[] abyte3;
      if (abyte == null) {
         abyte3 = new byte[aobject.length];
         boolean flag1 = true;
      } else {
         abyte3 = abyte;
      }

      byte[] abyte1 = abyte3;

      int i;
      for (int j = i = 0; j < aobject.length; j = i) {
         int k = i;
         byte b0 = (Byte)aobject[i];
         i++;
         abyte1[k] = b0;
      }

      return abyte1;
   }

   public static double[] spr_u2510__u203B__uFEFF__u2014_/* $VF was: spr┐※﻿— */(Double[] adouble, double[] adouble1) {
      if (adouble == null) {
         return null;
      }

      if (adouble.length == 0) {
         double[] adouble3 = new double[0];
         boolean flag = true;
         return adouble3;
      }

      double[] adouble4;
      if (adouble1 == null) {
         adouble4 = new double[adouble.length];
         boolean flag1 = true;
      } else {
         adouble4 = adouble1;
      }

      double[] adouble2 = adouble4;

      int i;
      for (int j = i = 0; j < adouble.length; j = i) {
         int k = i;
         double d0 = adouble[i];
         i++;
         adouble2[k] = d0;
      }

      return adouble2;
   }

   public static int[] spr_u2440__u203B__uFEFF__u2014_/* $VF was: spr⑀※﻿— */(Integer[] ainteger, int[] aint) {
      if (ainteger == null) {
         return null;
      }

      if (ainteger.length == 0) {
         int[] aint2 = new int[0];
         boolean flag = true;
         return aint2;
      }

      int[] aint3;
      if (aint == null) {
         aint3 = new int[ainteger.length];
         boolean flag1 = true;
      } else {
         aint3 = aint;
      }

      int[] aint1 = aint3;

      int i;
      for (int j = i = 0; j < ainteger.length; j = i) {
         int l = i;
         int k = ainteger[i];
         i++;
         aint1[l] = k;
      }

      return aint1;
   }

   public static float[] spr_u2579__u2042__uFEFF__u2014_/* $VF was: spr╹⁂﻿— */(double[] adouble, float[] afloat) {
      if (adouble == null) {
         return null;
      }

      if (adouble.length == 0) {
         float[] afloat2 = new float[0];
         boolean flag = true;
         return afloat2;
      }

      float[] afloat3;
      if (afloat == null) {
         afloat3 = new float[adouble.length];
         boolean flag1 = true;
      } else {
         afloat3 = afloat;
      }

      float[] afloat1 = afloat3;

      int i;
      for (int j = i = 0; j < adouble.length; j = i) {
         int k = i;
         float f = (float)adouble[i];
         i++;
         afloat1[k] = f;
      }

      return afloat1;
   }

   public static byte[][] spr_u2242__u2042__uFEFF__u2014_/* $VF was: spr≂⁂﻿— */(Byte[][] abyte) {
      byte[][] abyte5 = new byte[abyte.length][];
      byte b0 = 1;
      byte[][] abyte1 = abyte5;

      int i;
      for (int k = i = 0; k < abyte.length; k = ++i) {
         byte[] abyte3 = new byte[abyte[i].length];
         boolean flag = true;
         abyte1[i] = abyte3;

         int j;
         for (int l = j = 0; l < abyte[i].length; l = j) {
            byte[] abyte2 = abyte1[i];
            Byte[] abyte4 = abyte[i];
            int i1 = j;
            b0 = abyte4[j];
            j++;
            abyte2[i1] = b0;
         }
      }

      return abyte1;
   }

   public static byte[] spr_u222B__u203B__uFEFF__u2014_/* $VF was: spr∫※﻿— */(sprvrx<Byte> sprvrx, byte[] abyte) {
      if (sprvrx == null) {
         return null;
      }

      if (sprvrx.size() == 0) {
         byte[] abyte2 = new byte[0];
         boolean flag = true;
         return abyte2;
      }

      byte[] abyte3;
      if (abyte == null) {
         abyte3 = new byte[sprvrx.size()];
         boolean flag1 = true;
      } else {
         abyte3 = abyte;
      }

      byte[] abyte1 = abyte3;

      int i;
      for (int j = i = 0; j < sprvrx.size(); j = i) {
         int k = i;
         byte b0 = (Byte)sprvrx.get(i);
         i++;
         abyte1[k] = b0;
      }

      return abyte1;
   }

   public static double[] spr_u21A0__u2042__uFEFF__u2014_/* $VF was: spr↠⁂﻿— */(float[] afloat, double[] adouble) {
      if (afloat == null) {
         return null;
      }

      if (afloat.length == 0) {
         double[] adouble2 = new double[0];
         boolean flag = true;
         return adouble2;
      }

      double[] adouble3;
      if (adouble == null) {
         adouble3 = new double[afloat.length];
         boolean flag1 = true;
      } else {
         adouble3 = adouble;
      }

      double[] adouble1 = adouble3;

      int i;
      for (int j = i = 0; j < afloat.length; j = i) {
         int k = i;
         double d0 = afloat[i];
         i++;
         adouble1[k] = d0;
      }

      return adouble1;
   }

   public static Float[] spr_u251B__u203B__uFEFF__u2014_/* $VF was: spr┛※﻿— */(Object[] aobject, Float[] afloat) {
      if (aobject == null) {
         return null;
      }

      if (aobject.length == 0) {
         Float[] afloat2 = new Float[0];
         boolean flag = true;
         return afloat2;
      }

      Float[] afloat3;
      if (afloat == null) {
         afloat3 = new Float[aobject.length];
         boolean flag1 = true;
      } else {
         afloat3 = afloat;
      }

      Float[] afloat1 = afloat3;

      int i;
      for (int j = i = 0; j < aobject.length; j = i) {
         int k = i;
         Float f = (Float)aobject[i];
         i++;
         afloat1[k] = f;
      }

      return afloat1;
   }

   public static char[] spr_u2031__u2042__uFEFF__u2014_/* $VF was: spr‱⁂﻿— */(Object[] aobject, char[] achar) {
      if (aobject == null) {
         return null;
      }

      if (aobject.length == 0) {
         char[] achar2 = new char[0];
         boolean flag = true;
         return achar2;
      }

      char[] achar3;
      if (achar == null) {
         achar3 = new char[aobject.length];
         boolean flag1 = true;
      } else {
         achar3 = achar;
      }

      char[] achar1 = achar3;

      int i;
      for (int j = i = 0; j < aobject.length; j = i) {
         int k = i;
         char c0 = (Character)aobject[i];
         i++;
         achar1[k] = c0;
      }

      return achar1;
   }

   public static byte[] spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(int[] aint, byte[] abyte) {
      if (aint == null) {
         return null;
      }

      if (aint.length == 0) {
         byte[] abyte2 = new byte[0];
         boolean flag = true;
         return abyte2;
      }

      byte[] abyte3;
      if (abyte == null) {
         abyte3 = new byte[aint.length];
         boolean flag1 = true;
      } else {
         abyte3 = abyte;
      }

      byte[] abyte1 = abyte3;

      int i;
      for (int j = i = 0; j < aint.length; j = i) {
         int k = i;
         byte b0 = (byte)aint[i];
         i++;
         abyte1[k] = b0;
      }

      return abyte1;
   }

   public static double[] spr_u233E__u2042__uFEFF__u2014_/* $VF was: spr⌾⁂﻿— */(int[] aint, double[] adouble) {
      if (aint == null) {
         return null;
      }

      if (aint.length == 0) {
         double[] adouble2 = new double[0];
         boolean flag = true;
         return adouble2;
      }

      double[] adouble3;
      if (adouble == null) {
         adouble3 = new double[aint.length];
         boolean flag1 = true;
      } else {
         adouble3 = adouble;
      }

      double[] adouble1 = adouble3;

      int i;
      for (int j = i = 0; j < aint.length; j = i) {
         int k = i;
         double d0 = aint[i];
         i++;
         adouble1[k] = d0;
      }

      return adouble1;
   }

   public static int[] spr_u322C__u20DD__u2042__uFEFF__u2014_/* $VF was: spr㈬⃝⁂﻿— */(Object[] aobject, int[] aint) {
      if (aobject == null) {
         return null;
      }

      if (aobject.length == 0) {
         int[] aint2 = new int[0];
         boolean flag = true;
         return aint2;
      }

      int[] aint3;
      if (aint == null) {
         aint3 = new int[aobject.length];
         boolean flag1 = true;
      } else {
         aint3 = aint;
      }

      int[] aint1 = aint3;

      int i;
      for (int j = i = 0; j < aobject.length; j = i) {
         int l = i;
         int k = (Integer)aobject[i];
         i++;
         aint1[l] = k;
      }

      return aint1;
   }

   public static float[] spr_u2517__u2042__uFEFF__u2014_/* $VF was: spr┗⁂﻿— */(int[] aint, float[] afloat) {
      if (aint == null) {
         return null;
      }

      if (aint.length == 0) {
         float[] afloat2 = new float[0];
         boolean flag = true;
         return afloat2;
      }

      float[] afloat3;
      if (afloat == null) {
         afloat3 = new float[aint.length];
         boolean flag1 = true;
      } else {
         afloat3 = afloat;
      }

      float[] afloat1 = afloat3;

      int i;
      for (int j = i = 0; j < aint.length; j = i) {
         int k = i;
         float f = aint[i];
         i++;
         afloat1[k] = f;
      }

      return afloat1;
   }

   public static Integer[] spr_u233A__u203B__uFEFF__u2014_/* $VF was: spr⌺※﻿— */(int[] aint, Integer[] ainteger) {
      if (aint == null) {
         return null;
      }

      if (aint.length == 0) {
         Integer[] ainteger2 = new Integer[0];
         boolean flag = true;
         return ainteger2;
      }

      Integer[] ainteger3;
      if (ainteger == null) {
         ainteger3 = new Integer[aint.length];
         boolean flag1 = true;
      } else {
         ainteger3 = ainteger;
      }

      Integer[] ainteger1 = ainteger3;

      int i;
      for (int j = i = 0; j < aint.length; j = i) {
         int k = i;
         Integer integer = aint[i];
         i++;
         ainteger1[k] = integer;
      }

      return ainteger1;
   }

   public static byte[] spr_u2018__u2042__uFEFF__u2014_/* $VF was: spr‘⁂﻿— */(Byte[] abyte, byte[] abyte1) {
      if (abyte == null) {
         return null;
      }

      if (abyte.length == 0) {
         byte[] abyte3 = new byte[0];
         boolean flag = true;
         return abyte3;
      }

      byte[] abyte4;
      if (abyte1 == null) {
         abyte4 = new byte[abyte.length];
         boolean flag1 = true;
      } else {
         abyte4 = abyte1;
      }

      byte[] abyte2 = abyte4;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = i;
         byte b0 = abyte[i];
         i++;
         abyte2[k] = b0;
      }

      return abyte2;
   }

   public static byte[] spr_u2580__u2042__uFEFF__u2014_/* $VF was: spr▀⁂﻿— */(int[] aint) {
      ByteBuffer bytebuffer = ByteBuffer.allocate(aint.length * 4);
      int[] aint1 = aint;
      int i = aint.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         bytebuffer.putInt(aint1[j++]);
      }

      return bytebuffer.array();
   }
}
