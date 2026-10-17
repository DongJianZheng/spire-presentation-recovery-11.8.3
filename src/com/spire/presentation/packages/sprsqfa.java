package com.spire.presentation.packages;

public class sprsqfa {
   public static final sprsqfa spr_u2020_ = new sprsqfa(4);
   public static final sprsqfa spr_u2026_ = new sprsqfa(2);
   private int spr_u203C_;
   public static final sprsqfa spr_u201D_ = new sprsqfa(1);
   public static final sprsqfa spr_u2031_ = new sprsqfa(3);

   @Override
   public boolean equals(Object object) {
      return !(object instanceof sprsqfa) ? false : this.spr_u203C_ == ((sprsqfa)object).spr_u203C_;
   }

   public int spr_u25A1__u201C_/* $VF was: spr□“ */() {
      return this.spr_u203C_;
   }

   @Override
   public int hashCode() {
      return this.spr_u203C_;
   }

   private sprsqfa(int value) {
      this.spr_u203C_ = value;
   }
}
