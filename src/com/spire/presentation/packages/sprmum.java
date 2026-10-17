package com.spire.presentation.packages;

public class sprmum extends sprqqe implements sprlm {
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 2;
   private sprco spr_u201D_;
   public static final int spr_u2031_ = 1;

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      if (this.spr_u201D_ instanceof sprdtm) {
         return new sprycn(true, 0, this.spr_u201D_);
      } else {
         return this.spr_u201D_ instanceof sproug ? new sprycn(false, 1, this.spr_u201D_) : new sprycn(false, 2, this.spr_u201D_);
      }
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      if (this.spr_u201D_ instanceof sprdtm) {
         return 0;
      } else {
         return this.spr_u201D_ instanceof sproug ? 1 : 2;
      }
   }

   public static com.spire.presentation.packages.sprmum spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprmum recoveredValue0 = (com.spire.presentation.packages.sprmum)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.sprmum)(recoveredValue0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprmum);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprmum recoveredValue2 = (com.spire.presentation.packages.sprmum)((java.lang.Object)(arg0));
            return (com.spire.presentation.packages.sprmum)(recoveredValue2);
         }
         boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprnvm);
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprmum recoveredValue6 = new com.spire.presentation.packages.sprmum((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprmum)(recoveredValue6);
         }
         java.lang.IllegalArgumentException recoveredValue15 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwyy.spr_u2156__u201C_((java.lang.String)(("{MeMaT`\u0003aAdFmW4\u0003"))))))))).append((java.lang.Object)(arg0))))).toString())));
         throw recoveredValue15;
      }
   }

   

   public sprco spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   


   public sprmum(com.spire.presentation.packages.sprdtm arg0) {
      super();
      this.spr_u201D_ = arg0;
      return;
   }

   public sprmum(boolean arg0) {
      super();
      com.spire.presentation.packages.sprbxm recoveredValue0 = com.spire.presentation.packages.sprbxm.spr_u25A0__u21C6_((boolean)(arg0));
      this.spr_u201D_ = recoveredValue0;
      return;
   }

   private sprmum(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      switch (recoveredValue0) {
         case 0: {
         com.spire.presentation.packages.sprmum recoveredValue1 = (com.spire.presentation.packages.sprmum)(this);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprmum recoveredValue3 = (com.spire.presentation.packages.sprmum)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprqqe recoveredValue4 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
               com.spire.presentation.packages.sprdtm recoveredValue5 = com.spire.presentation.packages.sprdtm.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
               ((com.spire.presentation.packages.sprmum)(recoveredValue1)).spr_u201D_ = recoveredValue5;
               return;
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sproug recoveredValue6 = com.spire.presentation.packages.sproug.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u201D_ = recoveredValue6;
         return;
         }
         case 2: {
         com.spire.presentation.packages.sprbxm recoveredValue7 = com.spire.presentation.packages.sprbxm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u201D_ = recoveredValue7;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprkaz.spr_u2156__u201C_((java.lang.String)(("&:8:<#=t'54t=!>66&it"))))))))).append((int)((((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_())))))).toString())));
         throw recoveredValue17;
         }
      }
   }

   public sprmum(com.spire.presentation.packages.sproug arg0) {
      super();
      this.spr_u201D_ = arg0;
      return;
   }
}
