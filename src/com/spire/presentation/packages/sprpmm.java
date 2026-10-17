package com.spire.presentation.packages;

public class sprpmm extends sprqqe {
   private sprqhm spr_u203C_;
   private sprqhm spr_u201D_;
   private sprszm spr_u2031_;

   

   /** @deprecated */
   public spraen spr_u2584__u21C7_/* $VF was: spr▄⇇ */() {
      return this.spr_u201D_ == null ? null : new spraen(this.spr_u2589__u21C7_/* $VF was: spr▉⇇ */().spr_u2327_/* $VF was: spr⌧ */());
   }

   public sprqhm[] spr_u2554__u2501_/* $VF was: spr╔━ */() {
      if (this.spr_u2031_ == null) {
         return null;
      }

      sprqhm[] asprqhm1 = new sprqhm[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprqhm[] asprqhm = asprqhm1;

      int i;
      for (int j = i = 0; j != asprqhm.length; j = i) {
         int k = i;
         sprqhm sprqhm = com.spire.presentation.packages.sprqhm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprqhm[k] = sprqhm;
      }

      return asprqhm;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 0, this.spr_u201D_));
      }

      if (this.spr_u203C_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 1, this.spr_u203C_));
      }

      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 2, this.spr_u2031_));
      }

      return new sprcen(sprrvm);
   }

   /** @deprecated */
   public spraen spr_u2327__u21C6_/* $VF was: spr⌧⇆ */() {
      return this.spr_u203C_ == null ? null : new spraen(this.spr_u2102__u2500_/* $VF was: sprℂ─ */().spr_u2327_/* $VF was: spr⌧ */());
   }

   public sprqhm spr_u2589__u21C7_/* $VF was: spr▉⇇ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprpmm spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprpmm recoveredValue0 = (com.spire.presentation.packages.sprpmm)(arg0);
         return (com.spire.presentation.packages.sprpmm)(recoveredValue0);
      } else {
         boolean recoveredValue1 = (arg0 instanceof com.spire.presentation.packages.sprpmm);
         if ((recoveredValue1 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprpmm recoveredValue4 = new com.spire.presentation.packages.sprpmm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprpmm)(recoveredValue4);
         } else {
            com.spire.presentation.packages.sprpmm recoveredValue5 = (com.spire.presentation.packages.sprpmm)(arg0);
            return (com.spire.presentation.packages.sprpmm)(recoveredValue5);
         }
      }
   }

   public sprqhm spr_u2102__u2500_/* $VF was: sprℂ─ */() {
      return this.spr_u203C_;
   }

   public sprszm spr_u258D__u21AE_/* $VF was: spr▍↮ */() {
      return this.spr_u2031_;
   }

   


   public sprpmm(com.spire.presentation.packages.sprqhm arg0, com.spire.presentation.packages.sprqhm arg1, com.spire.presentation.packages.sprqhm[] arg2) {
      com.spire.presentation.packages.sprcen recoveredValue1 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco[])(arg2));
      this((com.spire.presentation.packages.sprqhm)(arg0), (com.spire.presentation.packages.sprqhm)(arg1), (com.spire.presentation.packages.sprszm)(recoveredValue1));
      return;
   }

   private sprpmm(com.spire.presentation.packages.sprqhm arg0, com.spire.presentation.packages.sprqhm arg1, com.spire.presentation.packages.sprszm arg2) {
      super();
      if (arg2 == null) {
         this.spr_u201D_ = arg0;
         this.spr_u203C_ = arg1;
         this.spr_u2031_ = arg2;
         return;
      } else {
         int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg2)).spr_u2339_();
         if (!(recoveredValue0 <= 6)) {
            java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxlh.spr_u2156__u201C_((java.lang.String)(("\u0017\u0003\u0014\u0018\u0006\u0000G\r\u0003\b\u0015\t\u0014\u001fG\u0001\u0012\u001f\u0013L\u0004\u0003\t\u0018\u0006\u0005\tL\u000b\t\u0014\u001fG\u0018\u000f\r\tLQL\u0014\u0018\u0015\u0005\t\u000b\u0014"))))));
            throw recoveredValue4;
         }
         this.spr_u201D_ = arg0;
         this.spr_u203C_ = arg1;
         this.spr_u2031_ = arg2;
         return;
      }
   }

   public sprpmm(com.spire.presentation.packages.sprkgn arg0, com.spire.presentation.packages.sprkgn arg1, com.spire.presentation.packages.sprszm arg2) {
      com.spire.presentation.packages.sprqhm recoveredValue0 = com.spire.presentation.packages.sprqhm.spr_u2531__u201C_((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprqhm recoveredValue1 = com.spire.presentation.packages.sprqhm.spr_u2531__u201C_((java.lang.Object)(arg1));
      this((com.spire.presentation.packages.sprqhm)(recoveredValue0), (com.spire.presentation.packages.sprqhm)(recoveredValue1), (com.spire.presentation.packages.sprszm)(arg2));
      return;
   }

   private sprpmm(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      looprecoveredValue2: while (true) {
         boolean recoveredValue3 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.sprnvm recoveredValue5 = com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(recoveredValue4), (int)(128));
            com.spire.presentation.packages.sprnvm recoveredValue6 = recoveredValue5;
            int recoveredValue7 = ((com.spire.presentation.packages.sprnvm)(recoveredValue5)).spr_u2502__uFEFF__u2014_();
            switch (recoveredValue7) {
               case 0: {
               com.spire.presentation.packages.sprpmm recoveredValue8 = (com.spire.presentation.packages.sprpmm)(this);
               looprecoveredValue9: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprpmm recoveredValue10 = (com.spire.presentation.packages.sprpmm)(recoveredValue8);
                     recoveredValue8 = recoveredValue10;
                     continue looprecoveredValue9;
                  } else {
                     com.spire.presentation.packages.sprqhm recoveredValue11 = com.spire.presentation.packages.sprqhm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue6), (boolean)(((1 & 1) != 0)));
                     ((com.spire.presentation.packages.sprpmm)(recoveredValue8)).spr_u201D_ = recoveredValue11;
                     continue looprecoveredValue2;
                  }
               }
               }
               case 1: {
               com.spire.presentation.packages.sprqhm recoveredValue12 = com.spire.presentation.packages.sprqhm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue6), (boolean)(((1 & 1) != 0)));
               this.spr_u203C_ = recoveredValue12;
               continue looprecoveredValue2;
               }
               case 2: {
               boolean recoveredValue13 = ((com.spire.presentation.packages.sprnvm)(recoveredValue6)).spr_u2546__u222B_();
               if ((recoveredValue13 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprszm recoveredValue14 = com.spire.presentation.packages.sprszm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue6), (boolean)(((0 & 1) != 0)));
                  this.spr_u2031_ = recoveredValue14;
                  com.spire.presentation.packages.sprszm recoveredValue15 = ((com.spire.presentation.packages.sprpmm)(this)).spr_u2031_;
                  if (recoveredValue15 == null) {
                     continue looprecoveredValue2;
                  } else {
                     com.spire.presentation.packages.sprszm recoveredValue16 = ((com.spire.presentation.packages.sprpmm)(this)).spr_u2031_;
                     int recoveredValue17 = ((com.spire.presentation.packages.sprszm)(recoveredValue16)).spr_u2339_();
                     if (recoveredValue17 <= 6) {
                        continue looprecoveredValue2;
                     } else {
                        java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprnkea.spr_u2156__u201C_((java.lang.String)(("\u0002k\u0001p\u0013hRe\u0016`\u0000a\u0001wRi\u0007w\u0006$\u0011k\u001cp\u0013m\u001c$\u001ea\u0001wRp\u001ae\u001c$D$\u0001p\u0000m\u001cc\u0001"))))));
                        throw recoveredValue21;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprszm recoveredValue22 = com.spire.presentation.packages.sprszm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue6), (boolean)(((1 & 1) != 0)));
                  this.spr_u2031_ = recoveredValue22;
                  com.spire.presentation.packages.sprszm recoveredValue23 = ((com.spire.presentation.packages.sprpmm)(this)).spr_u2031_;
                  if (recoveredValue23 == null) {
                     continue looprecoveredValue2;
                  } else {
                     com.spire.presentation.packages.sprszm recoveredValue24 = ((com.spire.presentation.packages.sprpmm)(this)).spr_u2031_;
                     int recoveredValue25 = ((com.spire.presentation.packages.sprszm)(recoveredValue24)).spr_u2339_();
                     if (recoveredValue25 <= 6) {
                        continue looprecoveredValue2;
                     } else {
                        java.lang.IllegalArgumentException recoveredValue29 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprnkea.spr_u2156__u201C_((java.lang.String)(("\u0002k\u0001p\u0013hRe\u0016`\u0000a\u0001wRi\u0007w\u0006$\u0011k\u001cp\u0013m\u001c$\u001ea\u0001wRp\u001ae\u001c$D$\u0001p\u0000m\u001cc\u0001"))))));
                        throw recoveredValue29;
                     }
                  }
               }
               }
               default: {
               java.lang.IllegalArgumentException recoveredValue33 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxlh.spr_u2156__u201C_((java.lang.String)(("\u000e\u0000\u000b\t\u0000\r\u000bL\u0013\r\u0000"))))));
               throw recoveredValue33;
               }
            }
         }
      }
   }
}
