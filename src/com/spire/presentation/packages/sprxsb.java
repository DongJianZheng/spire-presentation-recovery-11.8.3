package com.spire.presentation.packages;

public abstract class sprxsb {
   public byte[] spr_u203C_;
   public byte[] spr_u201D_;
   public int spr_u2031_;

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

   public byte[] spr_u2501__u2031_/* $VF was: spr━‱ */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u2522_/* $VF was: spr┢ */() {
      return this.spr_u203C_;
   }

   public abstract sprt spr_u222F__u2030_/* $VF was: spr∯‰ */(int i, int j);

   public int spr_u25A7__u2030_/* $VF was: spr▧‰ */() {
      return this.spr_u2031_;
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

   public static byte[] spr_uFEFF__u2014__u2031_/* $VF was: spr﻿—‱ */(char[] achar) {
      if (achar != null) {
         return sprywa.spr_u25A8__u201D_/* $VF was: spr▨” */(achar);
      }

      byte[] abyte = new byte[0];
      boolean flag = true;
      return abyte;
   }

   public void spr_u2508__u2031_/* $VF was: spr┈‱ */(byte[] abyte, byte[] abyte1, int i) {
      this.spr_u203C_ = abyte;
      this.spr_u201D_ = abyte1;
      this.spr_u2031_ = i;
   }

   public abstract sprt spr_u257D__u2030_/* $VF was: spr╽‰ */(int i);

   public abstract sprt spr_u2122__u2031_/* $VF was: spr™‱ */(int i);
}
