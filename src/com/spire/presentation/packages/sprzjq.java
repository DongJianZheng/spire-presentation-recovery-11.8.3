package com.spire.presentation.packages;

import java.util.ArrayList;

public class sprzjq extends sprcsq {
   private sprstq spr_u201D_;
   private ArrayList spr_u2031_;

   @Override
   public void spr_u2122__u2530_/* $VF was: spr™┰ */() {
      this.spr_u201D_ = new sprstq();
      this.spr_u2031_ = new ArrayList();
      super.spr_u2122__u2530_/* $VF was: spr™┰ */();
   }

   public void spr_u222D__u252F_/* $VF was: spr∭┯ */(sprstq sprstq) {
      this.spr_u201D_ = sprstq;
   }

   @Override
   public void spr_u00AC__u252E_/* $VF was: spr¬┮ */() {
      Byte[] a;
      byte[] abyte2 = new byte[(a = (Byte[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */(this.spr_u2031_, Byte.class)).length];
      byte b0 = 1;
      byte[] abyte1 = abyte2;

      int ax;
      for (int j = ax = 0; j < a.length; j = ax) {
         int k = ax;
         b0 = a[ax];
         ax++;
         abyte1[k] = b0;
      }

      this.spr_u201D_.spr_u25CF__u252F_/* $VF was: spr●┯ */(abyte1);
      this.spr_u201D_.spr_u2534__u252F_/* $VF was: spr┴┯ */(sprfuq.spr_u203C_);
      this.spr_u2511__u252F_/* $VF was: spr┑┯ */(false);
      super.spr_u00AC__u252E_/* $VF was: spr¬┮ */();
   }

   @Override
   public boolean spr_u2243__u252F_/* $VF was: spr≃┯ */(int i, byte[][] abyte, int[] aint) {
      aint[0] = -1;
      abyte[0] = null;
      if (sprzmq.spr_u2022__u252F_/* $VF was: spr•┯ */(this.spr_u00B6_, i)) {
         aint[0] = i;
         byte[] abyte1 = new byte[0];
         boolean flag = true;
         abyte[0] = abyte1;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void spr_u25A6__u252F_/* $VF was: spr▦┯ */(int i) {
      sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(this.spr_u2031_, this.spr_u00B6_[i]);
      super.spr_u25A6__u252F_/* $VF was: spr▦┯ */(i);
   }

   public sprzjq(sprwoq sprwoq, sprcsq sprcsq) {
      super(sprwoq, sprcsq);
      byte[][] abyte = new byte[0][];
      boolean flag = true;
      super.spr_u2018_ = abyte;
      abyte = new byte[1][];
      flag = true;
      abyte[0] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */("for");
      super.spr_u2026_ = abyte;
   }

   public sprstq spr_u2159__u252F_/* $VF was: spr⅙┯ */() {
      return this.spr_u201D_;
   }
}
