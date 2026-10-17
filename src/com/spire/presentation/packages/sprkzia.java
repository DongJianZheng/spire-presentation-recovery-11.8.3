package com.spire.presentation.packages;

public class sprkzia extends sprobja {
   public String spr_u203C_;
   public byte[] spr_u201D_;
   public String spr_u2031_;

   @Override
   public String getMessage() {
      if (this.spr_u203C_ == null) {
         return super.getMessage();
      }

      sprvfja sprvfja = com.spire.presentation.packages.sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */();
      String s = spronb.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0000N\u0007F\u0017\u0003BXU^B\u0003\u000bL\u0011\u0003\u0003L\u0010M\u0001\r");
      Object[] aobject;
      if (this.spr_u203C_ != null && this.spr_u2031_ != null) {
         aobject = new Object[1];
         boolean flag = true;
         boolean flag2 = false;
         aobject[0] = this.spr_u203C_ + "." + this.spr_u2031_;
      } else {
         aobject = new Object[0];
         boolean flag1 = true;
      }

      return sprraia.spr_u252E__u21C6__uFEFF__u2014_/* $VF was: spr┮⇆﻿— */(sprvfja, s, aobject);
   }

   public sprkzia() {
      super(sprcdh.spr_u2156__u201C_/* $VF was: spr⅖“ */("cGVVOCVVF\u0013V\\\u0002RAPG@Q\u0013C\u0013OZQ@K]E\u0013OVOQGA\f"));
   }

   public sprkzia(String s, Throwable throwable) {
      super(s, throwable);
   }

   public sprkzia(String s, String s1) {
      this.spr_u203C_ = s;
      this.spr_u2031_ = s1;
   }

   public sprkzia(String s) {
      super(s);
   }
}
