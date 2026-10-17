package com.spire.presentation.packages;

public class sprtrz implements Comparable {
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public int compareTo(Object object) {
      return object != null && object instanceof sprtrz ? this.spr_u2339__u25A1_/* $VF was: spr⌹□ */((sprtrz)object) : 1;
   }

   public sprtrz(boolean i, int j, int k, int l, int i1) {
      this.spr_u2031_ = (boolean)i;
      this.spr_u2020_ = j;
      this.spr_u203C_ = k;
      this.spr_u2026_ = i1;
      this.spr_u201D_ = l;
   }

   public int spr_u2339__u25A1_/* $VF was: spr⌹□ */(sprtrz sprtrz) {
      if (this.spr_u2031_ != sprtrz.spr_u2031_) {
         return this.spr_u2031_ ? 1 : -1;
      } else if (this.spr_u201D_ > sprtrz.spr_u201D_) {
         return 1;
      } else if (this.spr_u201D_ < sprtrz.spr_u201D_) {
         return -1;
      } else if (this.spr_u2026_ > sprtrz.spr_u2026_) {
         return 1;
      } else if (this.spr_u2026_ < sprtrz.spr_u2026_) {
         return -1;
      } else if (this.spr_u203C_ > sprtrz.spr_u203C_) {
         return 1;
      } else if (this.spr_u203C_ < sprtrz.spr_u203C_) {
         return -1;
      } else if (this.spr_u2020_ > sprtrz.spr_u2020_) {
         return 1;
      } else {
         return this.spr_u2020_ < sprtrz.spr_u2020_ ? -1 : 0;
      }
   }
}
