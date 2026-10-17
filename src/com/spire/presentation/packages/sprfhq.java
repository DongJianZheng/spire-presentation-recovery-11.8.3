package com.spire.presentation.packages;

public enum sprfhq {
   spr_u201D_(sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("5m2WP\u000fS")),
   spr_u2026_(sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("5m2WP\u000fP")),
   spr_u203C_(sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("5m2WP")),
   spr_u2031_(sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("2r-WR"));

   public final String spr_u2018_;

   static {
      sprfhq[] asprfhq = new sprfhq[4];
      boolean flag = true;
      asprfhq[0] = spr_u201D_;
      asprfhq[1] = spr_u2026_;
      asprfhq[2] = spr_u203C_;
      asprfhq[3] = spr_u2031_;
   }

   public String spr_u251A__u2535_/* $VF was: spr┚┵ */() {
      return this.spr_u2018_;
   }

   public static sprfhq spr_u21AE__u2535_/* $VF was: spr↮┵ */(String s) {
      if (sprlny.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\f<6^n]").equals(s)) {
         return spr_u201D_;
      } else if (sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("5m2WP\u000fP").equals(s)) {
         return spr_u2026_;
      } else if (sprlny.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\f<6^").equals(s)) {
         return spr_u203C_;
      } else if (sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("2r-WR").equals(s)) {
         return spr_u2031_;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprlny.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u0001%\u00170\n#\u001b%\u000b`;\f<`\u0019%\u001d3\u0006/\u0001zO"))
               .append(s)
               .toString()
         );
      }
   }

   private sprfhq(String arg2) {
      this.spr_u2018_ = arg2;
   }
}
