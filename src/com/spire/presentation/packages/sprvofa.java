package com.spire.presentation.packages;

public final class sprvofa {
   private sprvofa(int value) {
      this.spr_u2018_ = value;
   }

   private static final sprvofa spr_u201C_ = new sprvofa(4);
   private int spr_u2018_;
   private static final sprvofa spr_u2020_ = new sprvofa(1);
   private static final sprvofa spr_u2026_ = new sprvofa(5);
   private static final sprvofa spr_u203C_ = new sprvofa(2);
   private static final sprvofa spr_u201D_ = new sprvofa(3);
   private static final sprvofa spr_u2031_ = new sprvofa(0);

   @Override
   public int hashCode() {
      return this.spr_u2018_;
   }

   public int spr_u25A1__u201C_/* $VF was: spr□“ */() {
      return this.spr_u2018_;
   }

   @Override
   public boolean equals(Object object) {
      return !(object instanceof sprvofa) ? false : this.spr_u2018_ == ((sprvofa)object).spr_u2018_;
   }
}
