package com.spire.presentation.packages;

public class sprczaa {
   private byte[] spr_u2031_;

   public sprczaa(byte[] abyte) {
      byte[] abyte1 = new byte[abyte.length];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      System.arraycopy(abyte, 0, this.spr_u2031_, 0, abyte.length);
   }

   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(this.spr_u2031_, 0);
   }

   public sprczaa() {
      byte[] abyte = new byte[4];
      boolean flag = true;
      abyte[0] = 0;
      abyte[1] = 0;
      abyte[2] = 0;
      abyte[3] = 0;
      this.spr_u2031_ = abyte;
   }

   public void spr_u25A2__u2530_/* $VF was: spr▢┰ */(String s) {
      char[] achar = new char[1];
      boolean flag = true;
      achar[0] = 0;
      s = sprraia.spr_u232E__u222B__uFEFF__u2014_/* $VF was: spr⌮∫﻿— */(s, achar);
      int a;
      int ax;
      if ((ax = (a = 4 + s.length() * 2 + 2) % 4) != 0) {
         a = a - ax + 4;
      }

      byte[] abyte = new byte[a];
      boolean flag1 = true;
      this.spr_u2031_ = abyte;
      System.arraycopy(sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s), 0, this.spr_u2031_, 4, s.length() * 2);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(this.spr_u2031_, 0, a - 4);
   }

   public byte[] spr_u2556__u00A9_/* $VF was: spr╖© */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      String s = sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(this.spr_u2031_, 4, this.spr_u252F__u2013_/* $VF was: spr┯– */());
      char[] achar = new char[1];
      boolean flag = true;
      achar[0] = 0;
      return sprraia.spr_u232E__u222B__uFEFF__u2014_/* $VF was: spr⌮∫﻿— */(s, achar);
   }
}
