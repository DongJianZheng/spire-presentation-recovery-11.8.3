package com.spire.presentation.packages;

@sprtea
public class sprdkp {
   public sprdkp spr_u2018_;
   public sprdkp spr_u2020_;
   public sprdkp spr_u2026_;
   public int spr_u203C_;
   public long spr_u201D_;
   public int spr_u2031_;

   public boolean spr_u2545__u2526_/* $VF was: spr╅┦ */() {
      return this.spr_u2020_ == null || this.spr_u2026_ == null;
   }

   public void spr_u258A__u2526_/* $VF was: spr▊┦ */() {
      if (!this.spr_u2545__u2526_/* $VF was: spr╅┦ */()) {
         this.spr_u2020_.spr_u258A__u2526_/* $VF was: spr▊┦ */();
         this.spr_u2026_.spr_u258A__u2526_/* $VF was: spr▊┦ */();
         this.spr_u201D_ = this.spr_u2020_.spr_u201D_ + this.spr_u2026_.spr_u201D_;
      }
   }

   public void spr_u3181__u2526_/* $VF was: sprㆁ┦ */(sprdkp sprdkp) {
      (this.spr_u2020_ = sprdkp).spr_u2018_ = this;
   }

   public void spr_u25CD__u2526_/* $VF was: spr◍┦ */(sprdkp sprdkp) {
      (this.spr_u2026_ = sprdkp).spr_u2018_ = this;
   }
}
