package com.spire.presentation.packages;

public abstract class sprkuh {
   public byte[] spr_u203C_;
   public byte[] spr_u201D_;
   public int spr_u2031_;

   public abstract sprbj spr_u222F__u2030_/* $VF was: spr∯‰ */(int i, int j);

   public abstract sprbj spr_u2122__u2031_/* $VF was: spr™‱ */(int i);

   public void spr_u2508__u2031_/* $VF was: spr┈‱ */(byte[] abyte, byte[] abyte1, int i) {
      this.spr_u201D_ = abyte;
      this.spr_u203C_ = abyte1;
      this.spr_u2031_ = i;
   }

   public abstract sprbj spr_u257D__u2030_/* $VF was: spr╽‰ */(int i);

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 1;
      int l1 = 1 << 3 ^ 1;
      int i2 = 4 << 3;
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

   public static byte[] spr_u2042__u2030_/* $VF was: spr⁂‰ */(char[] achar) {
      if (achar != null && achar.length > 0) {
         byte[] abyte1 = new byte[(achar.length + 1) * 2];
         byte b0 = 1;
         byte[] abyte = abyte1;

         int i;
         for (int j = i = 0; j != achar.length; j = i) {
            abyte[i * 2] = (byte)(achar[i] >>> '\b');
            int k = i * 2 + 1;
            b0 = (byte)achar[i];
            i++;
            abyte[k] = b0;
         }

         return abyte;
      } else {
         byte[] abyte2 = new byte[0];
         boolean flag = true;
         return abyte2;
      }
   }

   public static byte[] spr_u2444__u2031_/* $VF was: spr⑄‱ */(char[] achar) {
      if (achar == null) {
         byte[] abyte1 = new byte[0];
         boolean flag = true;
         return abyte1;
      }

      byte[] abyte2 = new byte[achar.length];
      byte b0 = 1;
      byte[] abyte = abyte2;

      int i;
      for (int j = i = 0; j != abyte.length; j = i) {
         int k = i;
         b0 = (byte)achar[i];
         i++;
         abyte[k] = b0;
      }

      return abyte;
   }

   public static byte[] spr_uFEFF__u2014__u2031_/* $VF was: spr﻿—‱ */(char[] achar) {
      if (achar != null) {
         return sprkoe.spr_u25A8__u201D_/* $VF was: spr▨” */(achar);
      }

      byte[] abyte = new byte[0];
      boolean flag = true;
      return abyte;
   }

   public byte[] spr_u2501__u2031_/* $VF was: spr━‱ */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u2522_/* $VF was: spr┢ */() {
      return this.spr_u201D_;
   }

   public int spr_u25A7__u2030_/* $VF was: spr▧‰ */() {
      return this.spr_u2031_;
   }
}
