package com.spire.presentation.packages;

public class sprtzf {
   private final int spr_u2031_;

   public sprtzf(int i) {
      this.spr_u2031_ = i;
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      return object instanceof sprtzf ? ((sprtzf)object).spr_u2031_ == this.spr_u2031_ : false;
   }

   public static int spr_u3020__u224B_(com.spire.presentation.packages.sprtzf arg0) {
      int recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }
}
