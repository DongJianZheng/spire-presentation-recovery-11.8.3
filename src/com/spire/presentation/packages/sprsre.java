package com.spire.presentation.packages;

public class sprsre extends sprkra implements sprkj {
   public static final int spr_u201C_ = 3;
   public static final int spr_u2018_ = 1;
   private int spr_u2020_;
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 2;
   private spra spr_u2031_;

   public static sprsre spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(spryte.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2020_;
   }

   public spra spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   

   public static com.spire.presentation.packages.sprsre spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprsre);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprsre)(null);
         } else {
            com.spire.presentation.packages.sprsre recoveredValue3 = new com.spire.presentation.packages.sprsre((com.spire.presentation.packages.spryte)((com.spire.presentation.packages.spryte.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprsre)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprsre recoveredValue4 = (com.spire.presentation.packages.sprsre)(arg0);
         return (com.spire.presentation.packages.sprsre)(recoveredValue4);
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return new sprhse(false, this.spr_u2020_, this.spr_u2031_);
   }


   private sprsre(com.spire.presentation.packages.spryte arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.spryte)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u2020_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprsre)(this)).spr_u2020_;
      switch (recoveredValue1) {
         case 0: {
         com.spire.presentation.packages.sprsre recoveredValue2 = (com.spire.presentation.packages.sprsre)(this);
         looprecoveredValue3: while (true) {
            if (!(0 != 0)) {
               com.spire.presentation.packages.sprmra recoveredValue4 = com.spire.presentation.packages.sprmra.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(arg0), (boolean)(((0 & 1) != 0)));
               ((com.spire.presentation.packages.sprsre)(recoveredValue2)).spr_u2031_ = recoveredValue4;
               return;
            }
            com.spire.presentation.packages.sprsre recoveredValue5 = (com.spire.presentation.packages.sprsre)(recoveredValue2);
            recoveredValue2 = recoveredValue5;
            continue looprecoveredValue3;
         }
         }
         case 1: {
         com.spire.presentation.packages.sprooe recoveredValue6 = com.spire.presentation.packages.sprooe.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(arg0), (boolean)(((0 & 1) != 0)));
         java.math.BigInteger recoveredValue7 = ((com.spire.presentation.packages.sprooe)(recoveredValue6)).spr_u2540_();
         int recoveredValue8 = ((java.math.BigInteger)(recoveredValue7)).intValue();
         com.spire.presentation.packages.sprble recoveredValue9 = com.spire.presentation.packages.sprble.spr_u2449__u201D_((int)(recoveredValue8));
         this.spr_u2031_ = recoveredValue9;
         return;
         }
         case 2: {
         com.spire.presentation.packages.sprmra recoveredValue10 = com.spire.presentation.packages.sprmra.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u2031_ = recoveredValue10;
         return;
         }
         case 3: {
         com.spire.presentation.packages.sprmoe recoveredValue11 = com.spire.presentation.packages.sprmoe.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u2031_ = recoveredValue11;
         return;
         }
         case 4: {
         com.spire.presentation.packages.sprase recoveredValue12 = com.spire.presentation.packages.sprase.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u2031_ = recoveredValue12;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue16 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprspo.spr_u2156__u201C_((java.lang.String)(("lBrBv[w\fmM~\fpB9|V|V|kEog|U"))))));
         throw recoveredValue16;
         }
      }
   }

   public sprsre(com.spire.presentation.packages.sprble arg0) {
      super();
      this.spr_u2020_ = 1;
      this.spr_u2031_ = arg0;
      return;
   }
}
