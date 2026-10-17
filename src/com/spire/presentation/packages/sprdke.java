package com.spire.presentation.packages;

public class sprdke extends sprkra {
   private final spriae[] spr_u2031_;

   public spriae[] spr_u2159__u21AE_/* $VF was: spr⅙↮ */() {
      spriae[] aspriae1 = new spriae[this.spr_u2031_.length];
      boolean flag = true;
      spriae[] aspriae = aspriae1;
      System.arraycopy(this.spr_u2031_, 0, aspriae, 0, this.spr_u2031_.length);
      return aspriae;
   }

   

   public spriae spr_u2529__u21AE_/* $VF was: spr┩↮ */(sprtzd sprtzd) {
      int i;
      for (int j = i = 0; j != this.spr_u2031_.length; j = ++i) {
         if (sprtzd.equals(this.spr_u2031_[i].spr_u222B__u21C7_/* $VF was: spr∫⇇ */())) {
            return this.spr_u2031_[i];
         }
      }

      return null;
   }

   public static sprdke spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   

   public static com.spire.presentation.packages.sprdke spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprdke);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprdke)(null);
         } else {
            com.spire.presentation.packages.sprdke recoveredValue3 = new com.spire.presentation.packages.sprdke((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprdke)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprdke recoveredValue4 = (com.spire.presentation.packages.sprdke)(arg0);
         return (com.spire.presentation.packages.sprdke)(recoveredValue4);
      }
   }

   public static sprdke spr_u2521__u201C_/* $VF was: spr┡“ */(sprszd sprszd) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszd.spr_u2585__u21AE_/* $VF was: spr▅↮ */(sprtie.spr_u00A7_));
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return new sprpse(this.spr_u2031_);
   }

   @Override
   public String toString() {
      String s = null;

      int i;
      for (int j = i = 0; j < this.spr_u2031_.length; j = i) {
         if (s != null) {
            s = new StringBuilder().insert(0, s).append(sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002o")).toString();
         }

         StringBuilder stringbuilder = new StringBuilder().insert(0, s);
         spriae spriae = this.spr_u2031_[i];
         i++;
         s = stringbuilder.append(spriae).toString();
      }

      return new StringBuilder()
         .insert(0, sprjto.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0016`\u0007{\u0015{\u0010s\u0007w#}\u001f{\u0010{\u0016aI2"))
         .append(s)
         .toString();
   }


   private sprdke(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      com.spire.presentation.packages.spriae[] recoveredValue1 = new com.spire.presentation.packages.spriae[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (recoveredValue4 == recoveredValue6) {
            return;
         } else {
            com.spire.presentation.packages.spriae[] recoveredValue7 = ((com.spire.presentation.packages.sprdke)(this)).spr_u2031_;
            com.spire.presentation.packages.spra recoveredValue8 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue3));
            com.spire.presentation.packages.spriae recoveredValue9 = com.spire.presentation.packages.spriae.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
            int recoveredValue10 = recoveredValue3 + (1);
            ((java.lang.Object[])(recoveredValue7))[recoveredValue3] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue3 = recoveredValue11;
            recoveredValue4 = recoveredValue12;
            continue looprecoveredValue5;
         }
      }
   }

   public sprdke(com.spire.presentation.packages.spriae[] arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }

   public sprdke(com.spire.presentation.packages.spriae arg0) {
      super();
      com.spire.presentation.packages.spriae[] recoveredValue0 = new com.spire.presentation.packages.spriae[1];
      ((java.lang.Object[])(recoveredValue0))[0] = arg0;
      this.spr_u2031_ = recoveredValue0;
      return;
   }
}
