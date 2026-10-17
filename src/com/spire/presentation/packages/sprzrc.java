package com.spire.presentation.packages;

import java.util.Hashtable;

public class sprzrc {
   public static final Hashtable spr_u2031_ = new Hashtable();

   static {
      spr_u2031_.put("SHA-1", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u2031_.put("SHA-224", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u2031_.put("SHA-256", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(256));
      spr_u2031_.put("SHA-384", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(256));
      spr_u2031_.put("SHA-512", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(256));
      spr_u2031_.put(sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */(")J;/O3H-H0N"), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u2031_.put("SHA-512/256", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(256));
   }

   public static int spr_uFE34__uFE3B_/* $VF was: spr︴︻ */(spruc spruc) {
      String s = spruc.spr_u2589_/* $VF was: spr▉ */();
      return (Integer)spr_u2031_.get(s.substring(0, s.indexOf("/")));
   }

   public static byte[] spr_u2247__uFE3B_/* $VF was: spr≇︻ */(sprlc sprlc, byte[] abyte, int i) {
      byte[] abyte3 = new byte[(i + 7) / 8];
      byte b0 = 1;
      byte[] abyte1 = abyte3;
      int j = abyte3.length / sprlc.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      int k = 1;
      abyte3 = new byte[sprlc.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      b0 = 1;
      byte[] abyte2 = abyte3;

      int l;
      for (int i2 = l = 0; i2 <= j; i2 = ++l) {
         sprlc.spr_u244A_/* $VF was: spr⑊ */((byte)k);
         sprlc.spr_u244A_/* $VF was: spr⑊ */((byte)(i >> 24));
         sprlc.spr_u244A_/* $VF was: spr⑊ */((byte)(i >> 16));
         sprlc.spr_u244A_/* $VF was: spr⑊ */((byte)(i >> 8));
         sprlc.spr_u244A_/* $VF was: spr⑊ */((byte)i);
         sprlc.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
         sprlc.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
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

   public static boolean spr_u2533__uFE3B_/* $VF was: spr┳︻ */(byte[] abyte, int i) {
      return abyte != null && abyte.length > i;
   }

   public static int spr_u250A__uFE34_/* $VF was: spr┊︴ */(sprlc sprlc) {
      return (Integer)spr_u2031_.get(sprlc.spr_u2589_/* $VF was: spr▉ */());
   }
}
