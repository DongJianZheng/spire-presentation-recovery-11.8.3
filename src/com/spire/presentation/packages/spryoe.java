package com.spire.presentation.packages;

public class spryoe {
   public String spr_u2026_;
   public String spr_u203C_;
   public String spr_u201D_;
   public String spr_u2031_;

   public String spr_u250F__u201D_/* $VF was: spr┏” */() {
      if (this.spr_u2026_ == null && this.spr_u201D_ != null) {
         this.spr_u2013__u2021_/* $VF was: spr–‡ */();
      }

      return this.spr_u203C_;
   }

   @Override
   public String toString() {
      return this.spr_u215C__u201D_/* $VF was: spr⅜” */();
   }

   public void spr_u2013__u2021_/* $VF was: spr–‡ */() {
      int i = this.spr_u201D_.length();
      int j;
      if ((j = this.spr_u201D_.indexOf(sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("sy3G9\u0016"))) >= 0) {
         this.spr_u2026_ = this.spr_u201D_.substring(0, j);
         int k;
         String s = (k = this.spr_u201D_.indexOf(sprrpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("`r.A.S&]&E6\f"), j + 6)) < 0
            ? this.spr_u201D_.substring(j + 6)
            : this.spr_u201D_.substring(j + 6, k);
         this.spr_u2031_ = s.length() == 0 ? null : s;
         s = k < 0 ? null : this.spr_u201D_.substring(k + 12);
         this.spr_u203C_ = s != null && s.length() != 0 ? s : null;
      }
   }

   public spryoe(String s, String s1, String s2) {
      this.spr_u2026_ = s;
      this.spr_u2031_ = s1;
      this.spr_u203C_ = s2;
   }

   public spryoe(String s) {
      this.spr_u201D_ = s;
   }

   public String spr_u2547__u201D_/* $VF was: spr╇” */() {
      if (this.spr_u2026_ == null && this.spr_u201D_ != null) {
         this.spr_u2013__u2021_/* $VF was: spr–‡ */();
      }

      return this.spr_u2031_;
   }

   public String spr_u2555__u201C_/* $VF was: spr╕“ */() {
      if (this.spr_u2026_ == null && this.spr_u201D_ != null) {
         this.spr_u2013__u2021_/* $VF was: spr–‡ */();
      }

      return this.spr_u2026_;
   }

   public String spr_u215C__u201D_/* $VF was: spr⅜” */() {
      if (this.spr_u201D_ != null) {
         return this.spr_u201D_;
      }

      this.spr_u201D_ = new StringBuilder()
         .insert(0, this.spr_u2026_)
         .append(sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("sy3G9\u0016"))
         .append(this.spr_u2031_ != null ? this.spr_u2031_ : "")
         .append(this.spr_u203C_ != null ? new StringBuilder().insert(0, sprrpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("`r.A.S&]&E6\f")).append(this.spr_u203C_).toString() : "")
         .toString();
      return this.spr_u201D_;
   }
}
