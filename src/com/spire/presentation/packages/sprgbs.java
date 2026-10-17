package com.spire.presentation.packages;

public final class sprgbs {
   private sprwls[] spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public sprwls spr_u224C__u2546_/* $VF was: spr≌╆ */() {
      sprwls sprwls = new sprwls();
      if (this.spr_u2031_ > 0) {
         sprwls = this.spr_u203C_[this.spr_u201D_];
         this.spr_u203C_[this.spr_u201D_] = new sprwls();
         this.spr_u201D_++;
         this.spr_u2031_--;
      }

      return sprwls;
   }

   public sprgbs(int i) {
      sprwls[] asprwls = new sprwls[i];
      boolean flag = true;
      this.spr_u203C_ = asprwls;
      this.spr_u201D_ = 0;
      this.spr_u2031_ = 0;
   }

   public sprwls spr_u2530__u21C7_/* $VF was: spr┰⇇ */() {
      return this.spr_u203C_[this.spr_u201D_];
   }

   public void spr_u203C__u2547_/* $VF was: spr‼╇ */(sprwls[] asprwls) {
      if (this.spr_u2031_ + this.spr_u201D_ == this.spr_u203C_.length) {
         sprwls[] asprwls2 = new sprwls[2 * this.spr_u203C_.length];
         boolean flag = true;
         sprwls[] a = asprwls2;
         System.arraycopy(this.spr_u203C_, this.spr_u201D_, a, 0, this.spr_u2031_);
         this.spr_u203C_ = a;
         this.spr_u201D_ = 0;
      }

      this.spr_u203C_[this.spr_u201D_ + this.spr_u2031_++] = asprwls[0];
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_;
   }
}
