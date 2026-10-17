package com.spire.presentation.packages;

public class sprbna {
   private sprlee spr_u203C_;
   private sprbie spr_u201D_;
   public final com.spire.presentation.packages.sprbva spr_u2031_;

   public sprbna(sprbva sprbva, sprbie sprbie) {
      this.spr_u2031_ = sprbva;
      this.spr_u201D_ = sprbie;
      this.spr_u203C_ = null;
   }

   public sprije spr_u2541__u2013_/* $VF was: spr╁– */() {
      return this.spr_u203C_ != null ? new sprije(sprdh.spr_u00A9_) : this.spr_u201D_.spr_u2541__u2013_/* $VF was: spr╁– */();
   }

   public sprnhe spr_u2511__u2021_/* $VF was: spr┑‡ */() {
      return this.spr_u203C_ != null ? this.spr_u203C_.spr_u2511__u2021_/* $VF was: spr┑‡ */() : this.spr_u201D_.spr_u2511__u2021_/* $VF was: spr┑‡ */();
   }

   public byte[] spr_u2122__u2021_/* $VF was: spr™‡ */() {
      return this.spr_u203C_ != null ? this.spr_u203C_.spr_u2122__u2021_/* $VF was: spr™‡ */() : this.spr_u201D_.spr_u2122__u2021_/* $VF was: spr™‡ */();
   }

   public sprbna(sprbva sprbva, sprlee sprlee) {
      this.spr_u2031_ = sprbva;
      this.spr_u203C_ = sprlee;
      this.spr_u201D_ = null;
   }

   public String spr_u2506__u201D_/* $VF was: spr┆” */() {
      if (this.spr_u203C_ != null) {
         return "SHA-1";
      } else {
         return sprdg.spr_u201C_.equals(this.spr_u201D_.spr_u2541__u2013_/* $VF was: spr╁– */().spr_u250F_/* $VF was: spr┏ */())
            ? "SHA-256"
            : this.spr_u201D_.spr_u2541__u2013_/* $VF was: spr╁– */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
      }
   }
}
