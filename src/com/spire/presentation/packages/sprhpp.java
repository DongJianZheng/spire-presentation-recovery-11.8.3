package com.spire.presentation.packages;

import java.io.IOException;

public class sprhpp extends sprqrp {
   private boolean spr_u2031_;

   @Override
   public long spr_u251F__u00A9_(com.spire.presentation.packages.sprhrp arg0, long arg1) throws java.io.IOException {
      int recoveredValue0 = (arg1 > 0L ? 1 : arg1 == 0L ? 0 : -1);
      if (!(recoveredValue0 >= 0)) {
         java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprzcs.spr_u2156__u201C_((java.lang.String)(("]oKs|yJxK6\u00036\u000f,\u001f"))))))))).append((long)(arg1))))).toString())));
         throw recoveredValue9;
      }
      boolean recoveredValue10 = ((com.spire.presentation.packages.sprqrp)(this)).spr_u201D_;
      if (!((recoveredValue10 ? 1 : 0) == 0)) {
         java.lang.IllegalStateException recoveredValue14 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprcqm.spr_u2156__u201C_((java.lang.String)(("d{hdbs"))))));
         throw recoveredValue14;
      }
      boolean recoveredValue15 = ((com.spire.presentation.packages.sprhpp)(this)).spr_u2031_;
      if (!((recoveredValue15 ? 1 : 0) == 0)) {
         return (long)(-1L);
      }
      com.spire.presentation.packages.sprtop recoveredValue16 = ((com.spire.presentation.packages.sprhpp)(this)).spr_u2031__field_28c88f2d5a;
      com.spire.presentation.packages.sprsia recoveredValue17 = com.spire.presentation.packages.sprtop.spr_u2122__u2535_((com.spire.presentation.packages.sprtop)(recoveredValue16));
      long recoveredValue18 = ((com.spire.presentation.packages.sprsia)(recoveredValue17)).spr_u251F__u00A9_((com.spire.presentation.packages.sprhrp)(arg0), (long)(arg1));
      long recoveredValue19 = recoveredValue18;
      int recoveredValue20 = (recoveredValue18 > -1L ? 1 : recoveredValue18 == -1L ? 0 : -1);
      if (!(recoveredValue20 != 0)) {
         ((com.spire.presentation.packages.sprhpp)(this)).spr_u2031_ = ((1 & 1) != 0);
         ((com.spire.presentation.packages.sprhpp)(this)).spr_u2103__u252B_();
         return (long)(-1L);
      }
      return (long)(recoveredValue19);
   }

   @Override
   public void close() throws IOException {
      if (!this.spr_u201D_) {
         if (!this.spr_u2031_) {
            this.spr_u25A8__u252B_/* $VF was: spr▨┫ */();
         }

         this.spr_u201D_ = true;
      }
   }

   public final com.spire.presentation.packages.sprtop spr_u2031__field_28c88f2d5a;

   private sprhpp(com.spire.presentation.packages.sprtop arg0) {
      this.spr_u2031__field_28c88f2d5a = arg0;
      super((com.spire.presentation.packages.sprtop)(arg0), (com.spire.presentation.packages.sprtqp)(null));
      return;
   }

   public sprhpp(com.spire.presentation.packages.sprtop arg0, com.spire.presentation.packages.sprtqp arg1) {
      this((com.spire.presentation.packages.sprtop)(arg0));
      return;
   }
}
