package com.spire.presentation.packages;

public class sprrab {
   private boolean spr_u203C_;
   private final sprc spr_u201D_;
   private final sprlc spr_u2031_;

   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public byte[] spr_u2019__u2046_/* $VF was: spr’⁆ */() {
      if (!this.spr_u203C_) {
         throw new IllegalStateException(
            sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("k.c!O(E(v\u0006e\u001eb$A(U9e$V%C?\u0006#I9\u0006$H$R$G!O>C)\u0006+I?\u0006(H.T4V9O#Ac")
         );
      }

      byte[] abyte1 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      Object object = null;

      try {
         return this.spr_u201D_.spr_u250B_/* $VF was: spr┋ */(abyte);
      } catch (Exception exception) {
         exception.printStackTrace();
         return (byte[])object;
      }
   }

   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u203C_ = (boolean)i;
      sprhgb sprhgb;
      boolean flag;
      if (sprt instanceof spraed) {
         sprhgb = (sprhgb)((spraed)sprt).spr_u25D1_/* $VF was: spr◑ */();
         flag = (boolean)i;
      } else {
         sprhgb = (sprhgb)sprt;
         flag = (boolean)i;
      }

      if (flag && sprhgb.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(
            sprjcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("1a\u0017}\r\u007f\u0000f\u001ahT]\u0011~\u0001f\u0006j\u0007/$z\u0016c\u001dlTD\u0011vZ")
         );
      }

      if (!i && !sprhgb.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("b(E?_=R$H*\u0006\u001fC<S$T(Umv?O;G9Cmm(_c"));
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public byte[] spr_u2509_/* $VF was: spr┉ */(byte[] abyte) {
      Object object = null;
      if (this.spr_u203C_) {
         throw new IllegalStateException(
            sprjcs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "B\u0017J\u0018f\u0011l\u0011_?L'K\u001dh\u0011|\u0000L\u001d\u007f\u001cj\u0006/\u001a`\u0000/\u001da\u001d{\u001dn\u0018f\u0007j\u0010/\u0012`\u0006/\u0010j\u0017}\r\u007f\u0000f\u001ahZ"
            )
         );
      }

      try {
         return this.spr_u201D_.spr_u2509_/* $VF was: spr┉ */(abyte);
      } catch (Exception exception) {
         exception.printStackTrace();
         return (byte[])object;
      }
   }

   public sprrab(sprc sprc, sprlc sprlc) {
      this.spr_u201D_ = sprc;
      this.spr_u2031_ = sprlc;
   }
}
