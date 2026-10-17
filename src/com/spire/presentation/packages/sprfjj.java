package com.spire.presentation.packages;

public class sprfjj {
   private final String spr_u201D_;
   private final String spr_u2031_;

   public sprfjj(String label, sprqsj ignored) {
      this(label);
   }

   private sprfjj(String label) {
      this.spr_u201D_ = "-----BEGIN" + label + "-----";
      this.spr_u2031_ = "-----END" + label + "-----";
   }

   public boolean spr_u252A__u233E_/* $VF was: spr┪⌾ */(String s) {
      return s.startsWith(this.spr_u201D_);
   }

   public boolean spr_u2502__u233E_/* $VF was: spr│⌾ */(String s) {
      return s.startsWith(this.spr_u2031_);
   }
}
