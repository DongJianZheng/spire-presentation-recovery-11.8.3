package com.spire.presentation.packages;

import java.util.Hashtable;

public class sprymk {
   public static final Hashtable spr_u2031_ = new Hashtable();

   public static boolean spr_u2533__uFE3B_/* $VF was: spr┳︻ */(byte[] abyte, int i) {
      return abyte != null && abyte.length > i;
   }

   public static int spr_u2013__u2446_/* $VF was: spr–⑆ */(sprgf sprgf) {
      return (Integer)spr_u2031_.get(sprgf.spr_u2589_/* $VF was: spr▉ */());
   }

   public static byte[] spr_u2120__u2444_/* $VF was: spr℠⑄ */(sprgf sprgf, byte[] abyte, int i) {
      byte[] abyte3 = new byte[(i + 7) / 8];
      byte b0 = 1;
      byte[] abyte1 = abyte3;
      int j = abyte3.length / sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      int k = 1;
      abyte3 = new byte[sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      b0 = 1;
      byte[] abyte2 = abyte3;

      int l;
      for (int i2 = l = 0; i2 <= j; i2 = ++l) {
         sprgf.spr_u244A_/* $VF was: spr⑊ */((byte)k);
         sprgf.spr_u244A_/* $VF was: spr⑊ */((byte)(i >> 24));
         sprgf.spr_u244A_/* $VF was: spr⑊ */((byte)(i >> 16));
         sprgf.spr_u244A_/* $VF was: spr⑊ */((byte)(i >> 8));
         sprgf.spr_u244A_/* $VF was: spr⑊ */((byte)i);
         sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
         sprgf.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
         int i1 = abyte1.length - l * abyte2.length > abyte2.length ? abyte2.length : abyte1.length - l * abyte2.length;
         int l2 = abyte2.length;
         k++;
         System.arraycopy(abyte2, 0, abyte1, l * l2, i1);
      }

      if (i % 8 != 0) {
         l = 8 - i % 8;
         int l1 = 0;

         int j1;
         for (int j2 = j1 = 0; j2 != abyte1.length; j2 = j1) {
            int k1 = abyte1[j1] & 255;
            int k2 = j1;
            b0 = (byte)(k1 >>> l | l1 << 8 - l);
            j1++;
            abyte1[k2] = b0;
            l1 = k1;
         }
      }

      return abyte1;
   }

   static {
      spr_u2031_.put("SHA-1", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u2031_.put("SHA-224", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u2031_.put("SHA-256", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(256));
      spr_u2031_.put("SHA-384", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(256));
      spr_u2031_.put("SHA-512", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(256));
      spr_u2031_.put(sprrfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("1p#\u0015W\tP\u0017P\nV"), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u2031_.put("SHA-512/256", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(256));
   }

   public static int spr_u250C__u2446_/* $VF was: spr┌⑆ */(spraq spraq) {
      String s = spraq.spr_u2589_/* $VF was: spr▉ */();
      return (Integer)spr_u2031_.get(s.substring(0, s.indexOf("/")));
   }
}
