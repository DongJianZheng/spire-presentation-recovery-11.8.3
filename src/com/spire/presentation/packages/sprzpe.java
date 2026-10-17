package com.spire.presentation.packages;

public class sprzpe extends sprkra implements sprkj {
   public static final int spr_u2018_ = 2;
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 1;
   private spra spr_u203C_;
   private int spr_u201D_;
   public static final int spr_u2031_ = 3;

   

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return new sprhse(false, this.spr_u201D_, this.spr_u203C_);
   }

   public static com.spire.presentation.packages.sprzpe spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprzpe recoveredValue0 = (com.spire.presentation.packages.sprzpe)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.sprzpe)(recoveredValue0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprzpe);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprzpe recoveredValue2 = (com.spire.presentation.packages.sprzpe)((java.lang.Object)(arg0));
            return (com.spire.presentation.packages.sprzpe)(recoveredValue2);
         }
         boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.spryte);
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprzpe recoveredValue6 = new com.spire.presentation.packages.sprzpe((com.spire.presentation.packages.spryte)(((com.spire.presentation.packages.spryte)((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprzpe)(recoveredValue6);
         }
         java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrgo.spr_u2156__u201C_((java.lang.String)(("oYPVJ^B\u0017IULREC\u001c\u0017"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).toString())));
         throw recoveredValue17;
      }
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u201D_;
   }

   

   public spra spr_u2514__u2022_/* $VF was: spr└• */() {
      return this.spr_u203C_;
   }


   public sprzpe(int arg0, com.spire.presentation.packages.sprsre arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      return;
   }

   public sprzpe() {
      super();
      this.spr_u201D_ = 0;
      com.spire.presentation.packages.sprume recoveredValue0 = com.spire.presentation.packages.sprume.spr_u201D_;
      this.spr_u203C_ = recoveredValue0;
      return;
   }

   private sprzpe(com.spire.presentation.packages.spryte arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.spryte)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u201D_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprzpe)(this)).spr_u201D_;
      switch (recoveredValue1) {
         case 0: {
         com.spire.presentation.packages.sprzpe recoveredValue2 = (com.spire.presentation.packages.sprzpe)(this);
         looprecoveredValue3: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprzpe recoveredValue4 = (com.spire.presentation.packages.sprzpe)(recoveredValue2);
               recoveredValue2 = recoveredValue4;
               continue looprecoveredValue3;
            } else {
               com.spire.presentation.packages.sprume recoveredValue5 = com.spire.presentation.packages.sprume.spr_u201D_;
               ((com.spire.presentation.packages.sprzpe)(recoveredValue2)).spr_u203C_ = recoveredValue5;
               return;
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sprsqe recoveredValue6 = com.spire.presentation.packages.sprsqe.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u203C_ = recoveredValue6;
         return;
         }
         case 2: case 3: {
         com.spire.presentation.packages.sprsre recoveredValue7 = com.spire.presentation.packages.sprsre.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(arg0), (boolean)(((1 & 1) != 0)));
         this.spr_u203C_ = recoveredValue7;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjsr.spr_u2156__u201C_((java.lang.String)((".\u001f0\u001f4\u00065Q/\u0010<K{"))))))))).append((int)((((com.spire.presentation.packages.sprzpe)(this)).spr_u201D_)))))).toString())));
         throw recoveredValue17;
         }
      }
   }

   public sprzpe(com.spire.presentation.packages.sprsqe arg0) {
      super();
      this.spr_u201D_ = 1;
      this.spr_u203C_ = arg0;
      return;
   }
}
