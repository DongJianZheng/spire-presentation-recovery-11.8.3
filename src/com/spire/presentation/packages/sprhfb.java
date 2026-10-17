package com.spire.presentation.packages;

public class sprhfb extends sprafb {
   private short[][] spr_u203C_;
   private short[][] spr_u201D_;
   private short[] spr_u2031_;

   public sprhfb(int i, short[][] ashort, short[][] ashort1, short[] ashort2) {
      super(false, i);
      this.spr_u201D_ = ashort;
      this.spr_u203C_ = ashort1;
      this.spr_u2031_ = ashort2;
   }

   public short[] spr_u233E__u2042_/* $VF was: spr⌾⁂ */() {
      return this.spr_u2031_;
   }

   public short[][] spr_u258E__u2046_/* $VF was: spr▎⁆ */() {
      return this.spr_u203C_;
   }

   public short[][] spr_u257E__u2046_/* $VF was: spr╾⁆ */() {
      return this.spr_u201D_;
   }
}
