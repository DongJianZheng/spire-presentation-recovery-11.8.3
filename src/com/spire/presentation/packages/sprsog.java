package com.spire.presentation.packages;

import java.util.Locale;

public class sprsog extends Exception {
   public sprxlg spr_u201D_;
   private Throwable spr_u2031_;

   public sprsog(sprxlg sprxlg) {
      super(sprxlg.spr_u251E__u2022_/* $VF was: spr┞• */(Locale.getDefault()));
      this.spr_u201D_ = sprxlg;
   }

   public sprxlg spr_u2525__u2021_/* $VF was: spr┥‡ */() {
      return this.spr_u201D_;
   }

   public sprsog(sprxlg sprxlg, Throwable throwable) {
      super(sprxlg.spr_u251E__u2022_/* $VF was: spr┞• */(Locale.getDefault()));
      this.spr_u201D_ = sprxlg;
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
