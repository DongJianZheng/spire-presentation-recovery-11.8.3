package com.spire.presentation.packages;

public class sprjpe extends sprkra implements sprkj {
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 0;
   private spra spr_u201D_;
   public static final int spr_u2031_ = 2;

   

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      if (this.spr_u201D_ instanceof sprjwe) {
         return new sprhse(true, 0, this.spr_u201D_);
      } else {
         return this.spr_u201D_ instanceof sprxue ? new sprhse(false, 1, this.spr_u201D_) : new sprhse(false, 2, this.spr_u201D_);
      }
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      if (this.spr_u201D_ instanceof sprjwe) {
         return 0;
      } else {
         return this.spr_u201D_ instanceof sprxue ? 1 : 2;
      }
   }

   

   public spra spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprjpe spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprjpe recoveredValue0 = (com.spire.presentation.packages.sprjpe)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.sprjpe)(recoveredValue0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprjpe);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprjpe recoveredValue2 = (com.spire.presentation.packages.sprjpe)((java.lang.Object)(arg0));
            return (com.spire.presentation.packages.sprjpe)(recoveredValue2);
         }
         boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.spryte);
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprjpe recoveredValue6 = new com.spire.presentation.packages.sprjpe((com.spire.presentation.packages.spryte)(((com.spire.presentation.packages.spryte)((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprjpe)(recoveredValue6);
         }
         java.lang.IllegalArgumentException recoveredValue15 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprzvo.spr_u2156__u201C_((java.lang.String)(("2[,[(B)\u0015(W-P$A}\u0015"))))))))).append((java.lang.Object)(arg0))))).toString())));
         throw recoveredValue15;
      }
   }


   public sprjpe(boolean arg0) {
      super();
      com.spire.presentation.packages.sprnpe recoveredValue0 = com.spire.presentation.packages.sprnpe.spr_u25A0__u21C6_((boolean)(arg0));
      this.spr_u201D_ = recoveredValue0;
      return;
   }

   private sprjpe(com.spire.presentation.packages.spryte arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.spryte)(arg0)).spr_u2502__uFEFF__u2014_();
      switch (recoveredValue0) {
         case 0: {
         com.spire.presentation.packages.sprjpe recoveredValue1 = (com.spire.presentation.packages.sprjpe)(this);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprjpe recoveredValue3 = (com.spire.presentation.packages.sprjpe)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprvva recoveredValue4 = ((com.spire.presentation.packages.spryte)(arg0)).spr_u2514__u2022_();
               com.spire.presentation.packages.sprjwe recoveredValue5 = com.spire.presentation.packages.sprjwe.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
               ((com.spire.presentation.packages.sprjpe)(recoveredValue1)).spr_u201D_ = recoveredValue5;
               return;
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sprxue recoveredValue6 = com.spire.presentation.packages.sprxue.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u201D_ = recoveredValue6;
         return;
         }
         case 2: {
         com.spire.presentation.packages.sprnpe recoveredValue7 = com.spire.presentation.packages.sprnpe.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u201D_ = recoveredValue7;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spropca.spr_u2156__u201C_((java.lang.String)((".\u001f0\u001f4\u00065Q/\u0010<Q5\u00046\u0013>\u0003aQ"))))))))).append((int)((((com.spire.presentation.packages.spryte)(arg0)).spr_u2502__uFEFF__u2014_())))))).toString())));
         throw recoveredValue17;
         }
      }
   }

   public sprjpe(com.spire.presentation.packages.sprjwe arg0) {
      super();
      this.spr_u201D_ = arg0;
      return;
   }

   public sprjpe(com.spire.presentation.packages.sprxue arg0) {
      super();
      this.spr_u201D_ = arg0;
      return;
   }
}
