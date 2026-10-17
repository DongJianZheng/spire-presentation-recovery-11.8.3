package com.spire.presentation.packages;

import java.io.IOException;

public enum sprdaq {
   spr_u2018_(sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("bN~J%\u000b$\n")),
   spr_u2031_(sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("bN~J%\u000b$\u000b")),
   spr_u2026_(sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("yJnC%\t$\u000b")),
   spr_u203C_(sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\b"));

   private final String spr_u201D_;

   @Override
   public String toString() {
      return this.spr_u201D_;
   }

   public static sprdaq spr_u251A_/* $VF was: spr┚ */(String s) throws IOException {
      if (s.equals(spr_u2018_.spr_u201D_)) {
         return spr_u2018_;
      } else if (s.equals(spr_u2031_.spr_u201D_)) {
         return spr_u2031_;
      } else if (s.equals(spr_u203C_.spr_u201D_)) {
         return spr_u203C_;
      } else if (s.equals(spr_u2026_.spr_u201D_)) {
         return spr_u2026_;
      } else {
         throw new IOException(new StringBuilder().insert(0, sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("od_rJoY~_n\u001azHeNeYeV0\u001a")).append(s).toString());
      }
   }

   static {
      sprdaq[] asprdaq = new sprdaq[4];
      boolean flag = true;
      asprdaq[0] = spr_u2018_;
      asprdaq[1] = spr_u2031_;
      asprdaq[2] = spr_u2026_;
      asprdaq[3] = spr_u203C_;
   }

   private sprdaq(String arg2) {
      this.spr_u201D_ = arg2;
   }
}
