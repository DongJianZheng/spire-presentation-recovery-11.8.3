package com.spire.presentation.packages;

import java.util.Date;

public class sprfff implements sprhd<sprycf> {
   private final Date spr_u201D_;
   private final spren spr_u2031_;

   @Override
   public Object clone() {
      return this;
   }

   public spren spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u2031_;
   }

   public boolean spr_u2595__u222C_/* $VF was: spr▕∬ */(sprycf sprycf) {
      try {
         if (sprycf.spr_u322D__u20DF__u222C_/* $VF was: spr㈭⃟∬ */(this.spr_u2031_, this.spr_u201D_)) {
            try {
               sprycf.spr_u2504__u222D_/* $VF was: spr┄∭ */(this.spr_u2031_, this.spr_u201D_);
               return true;
            } catch (Exception exception) {
               return false;
            }
         } else {
            return false;
         }
      } catch (Exception exception1) {
         return false;
      }
   }

   public sprfff(spren spren) {
      this(spren, new Date());
   }

   public sprfff(spren spren, Date date) {
      this.spr_u2031_ = spren;
      this.spr_u201D_ = new Date(date.getTime());
   }

   public boolean spr_u2021_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprycf recoveredValue0 = (com.spire.presentation.packages.sprycf)((java.lang.Object)(arg0));
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprfff)(this)).spr_u2595__u222C_((com.spire.presentation.packages.sprycf)(recoveredValue0));
      return recoveredValue1;
   }

}
