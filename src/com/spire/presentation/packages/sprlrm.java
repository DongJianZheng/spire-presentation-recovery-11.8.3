package com.spire.presentation.packages;

public class sprlrm extends sprqqe implements sprlm {
   public static final int spr_u201C_ = 1;
   public static final int spr_u2018_ = 2;
   private sprco spr_u2020_;
   public static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = 3;
   private int spr_u201D_;
   public static final int spr_u2031_ = 0;

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u201D_;
   }

   public sprco spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   public static sprlrm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, true));
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(false, this.spr_u201D_, this.spr_u2020_);
   }

   

   public static com.spire.presentation.packages.sprlrm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprlrm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprlrm)(null);
         } else {
            com.spire.presentation.packages.sprlrm recoveredValue3 = new com.spire.presentation.packages.sprlrm((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprlrm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprlrm recoveredValue4 = (com.spire.presentation.packages.sprlrm)(arg0);
         return (com.spire.presentation.packages.sprlrm)(recoveredValue4);
      }
   }

   


   public sprlrm(com.spire.presentation.packages.sprvmm arg0) {
      super();
      this.spr_u201D_ = 1;
      this.spr_u2020_ = arg0;
      return;
   }

   private sprlrm(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u201D_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprlrm)(this)).spr_u201D_;
      switch (recoveredValue1) {
         case 0: {
         com.spire.presentation.packages.sprlrm recoveredValue2 = (com.spire.presentation.packages.sprlrm)(this);
         looprecoveredValue3: while (true) {
            if (!(0 != 0)) {
               com.spire.presentation.packages.sprgbf recoveredValue4 = com.spire.presentation.packages.sprgbf.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)));
               ((com.spire.presentation.packages.sprlrm)(recoveredValue2)).spr_u2020_ = recoveredValue4;
               return;
            }
            com.spire.presentation.packages.sprlrm recoveredValue5 = (com.spire.presentation.packages.sprlrm)(recoveredValue2);
            recoveredValue2 = recoveredValue5;
            continue looprecoveredValue3;
         }
         }
         case 1: {
         com.spire.presentation.packages.sprktm recoveredValue6 = com.spire.presentation.packages.sprktm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)));
         int recoveredValue7 = ((com.spire.presentation.packages.sprktm)(recoveredValue6)).spr_u2122__u232E_();
         com.spire.presentation.packages.sprvmm recoveredValue8 = com.spire.presentation.packages.sprvmm.spr_u2449__u201D_((int)(recoveredValue7));
         this.spr_u2020_ = recoveredValue8;
         return;
         }
         case 2: {
         com.spire.presentation.packages.sprgbf recoveredValue9 = com.spire.presentation.packages.sprgbf.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u2020_ = recoveredValue9;
         return;
         }
         case 3: {
         com.spire.presentation.packages.sprqtm recoveredValue10 = com.spire.presentation.packages.sprqtm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u2020_ = recoveredValue10;
         return;
         }
         case 4: {
         com.spire.presentation.packages.sprjtm recoveredValue11 = com.spire.presentation.packages.sprjtm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u2020_ = recoveredValue11;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue15 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdrc.spr_u2156__u201C_((java.lang.String)(("'\u000b9\u000b=\u0012<E&\u00045E;\u000br5\u001d5\u001d5 \f$.7\u001c"))))));
         throw recoveredValue15;
         }
      }
   }

   public sprlrm(com.spire.presentation.packages.sprqtm arg0) {
      super();
      this.spr_u201D_ = 3;
      this.spr_u2020_ = arg0;
      return;
   }
}
