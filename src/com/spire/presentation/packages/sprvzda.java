package com.spire.presentation.packages;

import java.nio.ByteBuffer;

public class sprvzda extends spruwda {
   private int spr_u203C_;
   private sprdz<sprrxja<Byte>> spr_u201D_;
   private ByteBuffer spr_u2031_;

   public int spr_u233A__u2122_/* $VF was: spr⌺™ */() {
      return this.spr_u203C_;
   }

   public void spr_u2593__u215F_/* $VF was: spr▓⅟ */(int i) {
      this.spr_u203C_ = i;
      if (this.spr_u201D_ != null) {
         sprasda.spr_u2556__u215F_/* $VF was: spr╖⅟ */(this.spr_u2031_.array(), i, this.spr_u201D_);
      }
   }

   private sprvzda(java.lang.Object arg0) {
      super((java.lang.Object)(arg0), (com.spire.presentation.packages.spriwda)(null));
   }

   public sprvzda(java.lang.Object arg0, com.spire.presentation.packages.spriwda arg1) {
      this((java.lang.Object)(arg0));
   }

   private sprvzda(java.lang.Object arg0, com.spire.presentation.packages.sprdz arg1, java.nio.ByteBuffer arg2) {
      super((java.lang.Object)(arg0), (com.spire.presentation.packages.spriwda)(null));
      this.spr_u201D_ = arg1;
      this.spr_u2031_ = arg2;
   }

   public sprvzda(java.lang.Object arg0, com.spire.presentation.packages.sprdz arg1, java.nio.ByteBuffer arg2, com.spire.presentation.packages.spriwda arg3) {
      this((java.lang.Object)(arg0), (com.spire.presentation.packages.sprdz)(arg1), (java.nio.ByteBuffer)(arg2));
   }
}
