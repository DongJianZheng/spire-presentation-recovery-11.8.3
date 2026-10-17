package com.spire.presentation.packages;

public class sprrke extends sprkra {
   public sprmee spr_u2018_;
   public sprooe spr_u2020_;
   public sprbne spr_u2026_;
   public sprszd spr_u203C_;
   private static final sprooe spr_u201D_ = new sprooe(0L);
   public boolean spr_u2031_;

   public sprszd spr_u2540__uFE3B_/* $VF was: spr╀︻ */() {
      return this.spr_u203C_;
   }

   /** @deprecated */
   

   public sprooe spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2020_;
   }

   public sprmee spr_uFEFF__u2014__u21AE_/* $VF was: spr﻿—↮ */() {
      return this.spr_u2018_;
   }

   

   public sprbne spr_u254B__u21AE_/* $VF was: spr╋↮ */() {
      return this.spr_u2026_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (!this.spr_u2020_.equals(spr_u201D_) || this.spr_u2031_) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 0, this.spr_u2020_));
      }

      if (this.spr_u2018_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 1, this.spr_u2018_));
      }

      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2026_);
      if (this.spr_u203C_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 2, this.spr_u203C_));
      }

      return new sprpse(sprlre);
   }

   public static com.spire.presentation.packages.sprrke spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprrke);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprrke)(null);
         } else {
            com.spire.presentation.packages.sprrke recoveredValue3 = new com.spire.presentation.packages.sprrke((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprrke)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprrke recoveredValue4 = (com.spire.presentation.packages.sprrke)(arg0);
         return (com.spire.presentation.packages.sprrke)(recoveredValue4);
      }
   }

   public static sprrke spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }


   public sprrke(com.spire.presentation.packages.sprmee arg0, com.spire.presentation.packages.sprbne arg1, com.spire.presentation.packages.sprude arg2) {
      super();
      com.spire.presentation.packages.sprooe recoveredValue0 = com.spire.presentation.packages.sprrke.spr_u201D_;
      this.spr_u2020_ = recoveredValue0;
      this.spr_u2018_ = arg0;
      this.spr_u2026_ = arg1;
      com.spire.presentation.packages.sprszd recoveredValue1 = com.spire.presentation.packages.sprszd.spr_u2531__u201C_((java.lang.Object)(arg2));
      this.spr_u203C_ = recoveredValue1;
      return;
   }

   private sprrke(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = 0;
      com.spire.presentation.packages.spra recoveredValue1 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      boolean recoveredValue2 = ((java.lang.Object)(recoveredValue1) instanceof com.spire.presentation.packages.spryte);
      if ((recoveredValue2 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprooe recoveredValue3 = com.spire.presentation.packages.sprrke.spr_u201D_;
         this.spr_u2020_ = recoveredValue3;
         com.spire.presentation.packages.spra recoveredValue4 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue0));
         boolean recoveredValue5 = ((java.lang.Object)(recoveredValue4) instanceof com.spire.presentation.packages.spryte);
         if ((recoveredValue5 ? 1 : 0) == 0) {
            com.spire.presentation.packages.spra recoveredValue6 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue0));
            com.spire.presentation.packages.sprbne recoveredValue7 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue6));
            this.spr_u2026_ = recoveredValue7;
            int recoveredValue8 = recoveredValue0 + (1);
            int recoveredValue9 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
            int recoveredValue10 = (recoveredValue8 + 1);
            if (recoveredValue9 != recoveredValue10) {
               return;
            } else {
               com.spire.presentation.packages.spra recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue8));
               com.spire.presentation.packages.spryte recoveredValue12 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue11));
               com.spire.presentation.packages.sprszd recoveredValue13 = com.spire.presentation.packages.sprszd.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue12), (boolean)(((1 & 1) != 0)));
               this.spr_u203C_ = recoveredValue13;
               return;
            }
         } else {
            com.spire.presentation.packages.spra recoveredValue14 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue0));
            com.spire.presentation.packages.spryte recoveredValue15 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue14));
            int recoveredValue16 = recoveredValue0 + (1);
            com.spire.presentation.packages.sprmee recoveredValue17 = com.spire.presentation.packages.sprmee.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue15), (boolean)(((1 & 1) != 0)));
            this.spr_u2018_ = recoveredValue17;
            com.spire.presentation.packages.spra recoveredValue18 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue16));
            com.spire.presentation.packages.sprbne recoveredValue19 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue18));
            this.spr_u2026_ = recoveredValue19;
            int recoveredValue20 = recoveredValue16 + (1);
            int recoveredValue21 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
            int recoveredValue22 = (recoveredValue20 + 1);
            if (recoveredValue21 != recoveredValue22) {
               return;
            } else {
               com.spire.presentation.packages.spra recoveredValue23 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue20));
               com.spire.presentation.packages.spryte recoveredValue24 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue23));
               com.spire.presentation.packages.sprszd recoveredValue25 = com.spire.presentation.packages.sprszd.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue24), (boolean)(((1 & 1) != 0)));
               this.spr_u203C_ = recoveredValue25;
               return;
            }
         }
      } else {
         com.spire.presentation.packages.spra recoveredValue26 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.spryte recoveredValue27 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue26));
         int recoveredValue28 = ((com.spire.presentation.packages.spryte)(recoveredValue27)).spr_u2502__uFEFF__u2014_();
         if (recoveredValue28 != 0) {
            com.spire.presentation.packages.sprooe recoveredValue29 = com.spire.presentation.packages.sprrke.spr_u201D_;
            this.spr_u2020_ = recoveredValue29;
            com.spire.presentation.packages.spra recoveredValue30 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue0));
            boolean recoveredValue31 = ((java.lang.Object)(recoveredValue30) instanceof com.spire.presentation.packages.spryte);
            if ((recoveredValue31 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spra recoveredValue32 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue0));
               com.spire.presentation.packages.sprbne recoveredValue33 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue32));
               this.spr_u2026_ = recoveredValue33;
               int recoveredValue34 = recoveredValue0 + (1);
               int recoveredValue35 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
               int recoveredValue36 = (recoveredValue34 + 1);
               if (recoveredValue35 != recoveredValue36) {
                  return;
               } else {
                  com.spire.presentation.packages.spra recoveredValue37 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue34));
                  com.spire.presentation.packages.spryte recoveredValue38 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue37));
                  com.spire.presentation.packages.sprszd recoveredValue39 = com.spire.presentation.packages.sprszd.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue38), (boolean)(((1 & 1) != 0)));
                  this.spr_u203C_ = recoveredValue39;
                  return;
               }
            } else {
               com.spire.presentation.packages.spra recoveredValue40 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue0));
               com.spire.presentation.packages.spryte recoveredValue41 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue40));
               int recoveredValue42 = recoveredValue0 + (1);
               com.spire.presentation.packages.sprmee recoveredValue43 = com.spire.presentation.packages.sprmee.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue41), (boolean)(((1 & 1) != 0)));
               this.spr_u2018_ = recoveredValue43;
               com.spire.presentation.packages.spra recoveredValue44 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue42));
               com.spire.presentation.packages.sprbne recoveredValue45 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue44));
               this.spr_u2026_ = recoveredValue45;
               int recoveredValue46 = recoveredValue42 + (1);
               int recoveredValue47 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
               int recoveredValue48 = (recoveredValue46 + 1);
               if (recoveredValue47 != recoveredValue48) {
                  return;
               } else {
                  com.spire.presentation.packages.spra recoveredValue49 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue46));
                  com.spire.presentation.packages.spryte recoveredValue50 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue49));
                  com.spire.presentation.packages.sprszd recoveredValue51 = com.spire.presentation.packages.sprszd.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue50), (boolean)(((1 & 1) != 0)));
                  this.spr_u203C_ = recoveredValue51;
                  return;
               }
            }
         } else {
            this.spr_u2031_ = ((1 & 1) != 0);
            com.spire.presentation.packages.spra recoveredValue52 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.spryte recoveredValue53 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue52));
            int recoveredValue54 = recoveredValue0 + (1);
            com.spire.presentation.packages.sprooe recoveredValue55 = com.spire.presentation.packages.sprooe.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue53), (boolean)(((1 & 1) != 0)));
            this.spr_u2020_ = recoveredValue55;
            com.spire.presentation.packages.spra recoveredValue56 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue54));
            boolean recoveredValue57 = ((java.lang.Object)(recoveredValue56) instanceof com.spire.presentation.packages.spryte);
            if ((recoveredValue57 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spra recoveredValue58 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue54));
               com.spire.presentation.packages.sprbne recoveredValue59 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue58));
               this.spr_u2026_ = recoveredValue59;
               int recoveredValue60 = recoveredValue54 + (1);
               int recoveredValue61 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
               int recoveredValue62 = (recoveredValue60 + 1);
               if (recoveredValue61 != recoveredValue62) {
                  return;
               } else {
                  com.spire.presentation.packages.spra recoveredValue63 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue60));
                  com.spire.presentation.packages.spryte recoveredValue64 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue63));
                  com.spire.presentation.packages.sprszd recoveredValue65 = com.spire.presentation.packages.sprszd.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue64), (boolean)(((1 & 1) != 0)));
                  this.spr_u203C_ = recoveredValue65;
                  return;
               }
            } else {
               com.spire.presentation.packages.spra recoveredValue66 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue54));
               com.spire.presentation.packages.spryte recoveredValue67 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue66));
               int recoveredValue68 = recoveredValue54 + (1);
               com.spire.presentation.packages.sprmee recoveredValue69 = com.spire.presentation.packages.sprmee.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue67), (boolean)(((1 & 1) != 0)));
               this.spr_u2018_ = recoveredValue69;
               com.spire.presentation.packages.spra recoveredValue70 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue68));
               com.spire.presentation.packages.sprbne recoveredValue71 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue70));
               this.spr_u2026_ = recoveredValue71;
               int recoveredValue72 = recoveredValue68 + (1);
               int recoveredValue73 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
               int recoveredValue74 = (recoveredValue72 + 1);
               if (recoveredValue73 != recoveredValue74) {
                  return;
               } else {
                  com.spire.presentation.packages.spra recoveredValue75 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue72));
                  com.spire.presentation.packages.spryte recoveredValue76 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue75));
                  com.spire.presentation.packages.sprszd recoveredValue77 = com.spire.presentation.packages.sprszd.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue76), (boolean)(((1 & 1) != 0)));
                  this.spr_u203C_ = recoveredValue77;
                  return;
               }
            }
         }
      }
   }

   public sprrke(com.spire.presentation.packages.sprmee arg0, com.spire.presentation.packages.sprbne arg1, com.spire.presentation.packages.sprszd arg2) {
      super();
      com.spire.presentation.packages.sprooe recoveredValue0 = com.spire.presentation.packages.sprrke.spr_u201D_;
      this.spr_u2020_ = recoveredValue0;
      this.spr_u2018_ = arg0;
      this.spr_u2026_ = arg1;
      this.spr_u203C_ = arg2;
      return;
   }
}
