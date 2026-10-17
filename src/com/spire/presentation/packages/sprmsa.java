package com.spire.presentation.packages;

public class sprmsa {
   public String spr_u2020_;
   public String spr_u203C_;
   public String spr_u201D_;
   public String spr_u2031_;
   public final com.spire.presentation.packages.sprysa spr_u2026_;

   public void spr_u2013__u2021_/* $VF was: spr–‡ */() {
      int i = this.spr_u203C_.length();
      int j;
      if ((j = this.spr_u203C_.indexOf(sprttc.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0018\u0007&\rw"))) >= 0) {
         this.spr_u2031_ = this.spr_u203C_.substring(0, j);
         int k;
         String s = (k = this.spr_u203C_.indexOf(sprzzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u001c\u000f/\u000f=\u00073\u0007+\u0017b"), j + 6)) < 0
            ? this.spr_u203C_.substring(j + 6)
            : this.spr_u203C_.substring(j + 6, k);
         this.spr_u201D_ = s.length() == 0 ? null : s;
         s = k < 0 ? null : this.spr_u203C_.substring(k + 12);
         this.spr_u2020_ = s != null && s.length() != 0 ? s : null;
      }
   }

   public String spr_u215C__u201D_/* $VF was: spr⅜” */() {
      if (this.spr_u203C_ != null) {
         return this.spr_u203C_;
      }

      this.spr_u203C_ = new StringBuilder()
         .insert(0, this.spr_u2031_)
         .append(sprttc.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0018\u0007&\rw"))
         .append(this.spr_u201D_ != null ? this.spr_u201D_ : "")
         .append(
            this.spr_u2020_ != null
               ? new StringBuilder().insert(0, sprzzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u001c\u000f/\u000f=\u00073\u0007+\u0017b")).append(this.spr_u2020_).toString()
               : ""
         )
         .toString();
      return this.spr_u203C_;
   }

   public String spr_u2555__u201C_/* $VF was: spr╕“ */() {
      if (this.spr_u2031_ == null && this.spr_u203C_ != null) {
         this.spr_u2013__u2021_/* $VF was: spr–‡ */();
      }

      return this.spr_u2031_;
   }

   public sprmsa(sprysa sprysa, String s, String s1, String s2) {
      this.spr_u2026_ = sprysa;
      this.spr_u2031_ = s;
      this.spr_u201D_ = s1;
      this.spr_u2020_ = s2;
   }

   public String spr_u250F__u201D_/* $VF was: spr┏” */() {
      if (this.spr_u2031_ == null && this.spr_u203C_ != null) {
         this.spr_u2013__u2021_/* $VF was: spr–‡ */();
      }

      return this.spr_u2020_;
   }

   public String spr_u2547__u201D_/* $VF was: spr╇” */() {
      if (this.spr_u2031_ == null && this.spr_u203C_ != null) {
         this.spr_u2013__u2021_/* $VF was: spr–‡ */();
      }

      return this.spr_u201D_;
   }

   public sprmsa(sprysa sprysa, String s) {
      this.spr_u2026_ = sprysa;
      this.spr_u203C_ = s;
   }

   @Override
   public String toString() {
      return this.spr_u215C__u201D_/* $VF was: spr⅜” */();
   }
}
