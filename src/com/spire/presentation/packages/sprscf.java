package com.spire.presentation.packages;

public class sprscf {
   private static char[] spr_u201D_;
   private final byte[] spr_u2031_;

   /** @deprecated */
   public sprscf(byte[] abyte, boolean i) {
      if (i) {
         this.spr_u2031_ = spr_u00A7__u222D_/* $VF was: spr§∭ */(abyte);
      } else {
         this.spr_u2031_ = spr_u2516__u222D_/* $VF was: spr┖∭ */(abyte);
      }
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else {
         return object instanceof sprscf ? sproze.spr_u2520__u201D_/* $VF was: spr┠” */(((sprscf)object).spr_u2031_, this.spr_u2031_) : false;
      }
   }

   static {
      char[] achar = new char[16];
      boolean flag = true;
      achar[0] = '0';
      achar[1] = '1';
      achar[2] = '2';
      achar[3] = '3';
      achar[4] = '4';
      achar[5] = '5';
      achar[6] = '6';
      achar[7] = '7';
      achar[8] = '8';
      achar[9] = '9';
      achar[10] = 'a';
      achar[11] = 'b';
      achar[12] = 'c';
      achar[13] = 'd';
      achar[14] = 'e';
      achar[15] = 'f';
      spr_u201D_ = achar;
   }

   public sprscf(byte[] abyte) {
      this(abyte, 160);
   }

   /** @deprecated */
   public static byte[] spr_u00A7__u222D_/* $VF was: spr§∭ */(byte[] abyte) {
      sprnml sprnml;
      (sprnml = new sprnml(160)).spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      byte[] abyte2 = new byte[sprnml.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      sprnml.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      return abyte1;
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   public byte[] spr_u2326__u222C_/* $VF was: spr⌦∬ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public static byte[] spr_u2516__u222D_/* $VF was: spr┖∭ */(byte[] abyte) {
      return spr_u2109__u222C_/* $VF was: spr℉∬ */(abyte, 160);
   }

   public sprscf(byte[] abyte, int i) {
      this.spr_u2031_ = spr_u2109__u222C_/* $VF was: spr℉∬ */(abyte, i);
   }

   public static byte[] spr_u2109__u222C_/* $VF was: spr℉∬ */(byte[] abyte, int i) {
      if (i % 8 != 0) {
         throw new IllegalArgumentException(sprfxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("{^m{|Y~Cq\u0017tBjC9U|\u0017x\u0017tBuCpGuR9X\u007f\u0017!"));
      }

      sprnil sprnil;
      (sprnil = new sprnil(256)).spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      byte[] abyte2 = new byte[i / 8];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      sprnil.spr_u2543__u2013_/* $VF was: spr╃– */(abyte1, 0, i / 8);
      return abyte1;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();

      int i;
      for (int j = i = 0; j != this.spr_u2031_.length; j = i) {
         if (i > 0) {
            stringbuffer.append(":");
         }

         stringbuffer.append(spr_u201D_[this.spr_u2031_[i] >>> 4 & 15]);
         int k = this.spr_u2031_[i] & 15;
         i++;
         stringbuffer.append(spr_u201D_[k]);
      }

      return stringbuffer.toString();
   }
}
