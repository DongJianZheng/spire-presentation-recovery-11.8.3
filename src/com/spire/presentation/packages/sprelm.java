package com.spire.presentation.packages;


import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprfdn;
import com.spire.presentation.packages.sprqcn;
import com.spire.presentation.packages.sprqqe;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.spruom;
import com.spire.presentation.packages.sprxgf;
public class sprelm extends sprqqe {
   private boolean spr_u201D_ ;
   private spruom[] spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_ ? new sprqcn(this.spr_u2031_) : new sprfdn(this.spr_u2031_);
   }

   

   public static com.spire.presentation.packages.sprelm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprelm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprelm)(null);
         } else {
            com.spire.presentation.packages.sprelm recoveredValue3 = new com.spire.presentation.packages.sprelm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprelm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprelm recoveredValue4 = (com.spire.presentation.packages.sprelm)(arg0);
         return (com.spire.presentation.packages.sprelm)(recoveredValue4);
      }
   }

   public spruom[] spr_u2583__u21A0_/* $VF was: spr▃↠ */() {
      return this.spr_u2533__u2500_/* $VF was: spr┳─ */(this.spr_u2031_);
   }

   private /* synthetic */ spruom[] spr_u2533__u2500_(spruom[] arg0) {
        spruom[] spruomArray = new spruom[arg0.length];
        System.arraycopy(arg0, 0, spruomArray, 0, spruomArray.length);
        return spruomArray;
    }


   private sprelm(com.spire.presentation.packages.sprszm arg0) {
      super();
      this.spr_u201D_ = ((1 & 1) != 0);
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      com.spire.presentation.packages.spruom[] recoveredValue1 = new com.spire.presentation.packages.spruom[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         com.spire.presentation.packages.spruom[] recoveredValue6 = ((com.spire.presentation.packages.sprelm)(this)).spr_u2031_;
         int recoveredValue7 = recoveredValue6.length;
         if (recoveredValue4 == recoveredValue7) {
            boolean recoveredValue8 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprqcn);
            this.spr_u201D_ = recoveredValue8;
            return;
         } else {
            com.spire.presentation.packages.spruom[] recoveredValue9 = ((com.spire.presentation.packages.sprelm)(this)).spr_u2031_;
            com.spire.presentation.packages.sprco recoveredValue10 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue3));
            com.spire.presentation.packages.spruom recoveredValue11 = com.spire.presentation.packages.spruom.spr_u2531__u201C_((java.lang.Object)(recoveredValue10));
            int recoveredValue12 = recoveredValue3 + (1);
            ((java.lang.Object[])(recoveredValue9))[recoveredValue3] = recoveredValue11;
            int recoveredValue13 = (int)(recoveredValue12);
            int recoveredValue14 = (int)(recoveredValue12);
            recoveredValue3 = recoveredValue13;
            recoveredValue4 = recoveredValue14;
            continue looprecoveredValue5;
         }
      }
   }

   public sprelm(com.spire.presentation.packages.spruom[] arg0) {
      super();
      this.spr_u201D_ = ((1 & 1) != 0);
      com.spire.presentation.packages.spruom[] recoveredValue0 = this.spr_u2533__u2500_((com.spire.presentation.packages.spruom[])(arg0));
      this.spr_u2031_ = recoveredValue0;
      return;
   }
}
