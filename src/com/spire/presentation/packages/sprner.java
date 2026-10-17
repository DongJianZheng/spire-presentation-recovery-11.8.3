package com.spire.presentation.packages;

import java.util.Iterator;

public class sprner implements sproq {
   private sprjar spr_u2018_;
   public sprfxq spr_u2020_;
   public sprwcr spr_u2026_;
   private sprwvn spr_u203C_ = new sprwvn();
   public sprgxq spr_u201D_;
   public sprlyq<sprjar> spr_u2031_ = new sprtzq(this);

   public sprver spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprver)this.spr_u203C_.get(i);
   }

   public void spr_u21A0__u2539_(com.spire.presentation.packages.sprver arg0) {
      com.spire.presentation.packages.sprwvn recoveredValue0 = this.spr_u203C_;
      int recoveredValue1 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue0), (java.lang.Object)(arg0));
      this.spr_u2527__u2538_((com.spire.presentation.packages.sprver)(arg0));
      return;
   }

   public boolean spr_u322C__u20DD__u252C_/* $VF was: spr㈬⃝┬ */(sprver sprver) {
      Iterator iterator = this.spr_u203C_.iterator();

      while (iterator.hasNext()) {
         if (((sprver)iterator.next()).equals(sprver)) {
            return true;
         }
      }

      return false;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u203C_.size();
   }

   @Override
   public sprtca iterator() {
      return this.spr_u203C_.iterator();
   }

   public sprner() {
      this.spr_u2020_ = new sprfxq();
      this.spr_u201D_ = new sprgxq();
      this.spr_u2026_ = new sprwcr();
   }

   public void spr_u222D_() {
      com.spire.presentation.packages.sprwvn recoveredValue0 = this.spr_u203C_;
      ((com.spire.presentation.packages.sprwvn)(recoveredValue0)).clear();
      this.spr_u2159__u2538_();
      return;
   }

   public void spr_u21A1__u2539_(com.spire.presentation.packages.sprver arg0) {
      com.spire.presentation.packages.sprwvn recoveredValue0 = this.spr_u203C_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprwvn)(recoveredValue0)).remove((java.lang.Object)(arg0));
      this.spr_u322E__u20DE__u252C_((com.spire.presentation.packages.sprver)(arg0));
      return;
   }

   public static com.spire.presentation.packages.sprjar spr_u25A7__u2538_(com.spire.presentation.packages.sprner arg0, com.spire.presentation.packages.sprjar arg1) {
      arg0.spr_u2018_ = arg1;
      return arg1;
   }

   private void spr_u322E__u20DE__u252C_(com.spire.presentation.packages.sprver arg0) {
      com.spire.presentation.packages.sprgxq recoveredValue0 = ((com.spire.presentation.packages.sprner)(this)).spr_u201D_;
      if (recoveredValue0 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprgxq recoveredValue1 = ((com.spire.presentation.packages.sprner)(this)).spr_u201D_;
         int recoveredValue2 = ((com.spire.presentation.packages.sprgxq)(recoveredValue1)).size();
         if (recoveredValue2 == 0) {
            return;
         } else {
            com.spire.presentation.packages.sprgxq recoveredValue3 = ((com.spire.presentation.packages.sprner)(this)).spr_u201D_;
            java.util.Iterator recoveredValue4 = ((java.lang.Iterable)(recoveredValue3)).iterator();
            java.util.Iterator recoveredValue5 = recoveredValue4;
            java.util.Iterator recoveredValue6 = (java.util.Iterator)(recoveredValue4);
            looprecoveredValue7: while (true) {
               boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
               if ((recoveredValue8 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue5)).next();
                  com.spire.presentation.packages.sprkia recoveredValue10 = (com.spire.presentation.packages.sprkia)(recoveredValue9);
                  com.spire.presentation.packages.sprubr recoveredValue12 = new com.spire.presentation.packages.sprubr((com.spire.presentation.packages.sprver)(arg0));
                  ((com.spire.presentation.packages.sprkia)(recoveredValue10)).spr_u215A__u00AE_((java.lang.Object)(this), (com.spire.presentation.packages.sprubr)(recoveredValue12));
                  java.util.Iterator recoveredValue13 = (java.util.Iterator)(recoveredValue5);
                  recoveredValue6 = recoveredValue13;
                  continue looprecoveredValue7;
               }
            }
         }
      }
   }

   private void spr_u2159__u2538_() {
      com.spire.presentation.packages.sprwcr recoveredValue0 = ((com.spire.presentation.packages.sprner)(this)).spr_u2026_;
      if (recoveredValue0 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprwcr recoveredValue1 = ((com.spire.presentation.packages.sprner)(this)).spr_u2026_;
         int recoveredValue2 = ((com.spire.presentation.packages.sprwcr)(recoveredValue1)).size();
         if (recoveredValue2 == 0) {
            return;
         } else {
            com.spire.presentation.packages.sprwcr recoveredValue3 = ((com.spire.presentation.packages.sprner)(this)).spr_u2026_;
            java.util.Iterator recoveredValue4 = ((java.lang.Iterable)(recoveredValue3)).iterator();
            java.util.Iterator recoveredValue5 = recoveredValue4;
            java.util.Iterator recoveredValue6 = (java.util.Iterator)(recoveredValue4);
            looprecoveredValue7: while (true) {
               boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
               if ((recoveredValue8 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue5)).next();
                  com.spire.presentation.packages.spruaa recoveredValue10 = (com.spire.presentation.packages.spruaa)(recoveredValue9);
                  ((com.spire.presentation.packages.spruaa)(recoveredValue10)).spr_u25A5__u00A9_((java.lang.Object)(this));
                  java.util.Iterator recoveredValue11 = (java.util.Iterator)(recoveredValue5);
                  recoveredValue6 = recoveredValue11;
                  continue looprecoveredValue7;
               }
            }
         }
      }
   }

   private void spr_u2527__u2538_(com.spire.presentation.packages.sprver arg0) {
      com.spire.presentation.packages.sprfxq recoveredValue0 = ((com.spire.presentation.packages.sprner)(this)).spr_u2020_;
      if (recoveredValue0 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprfxq recoveredValue1 = ((com.spire.presentation.packages.sprner)(this)).spr_u2020_;
         int recoveredValue2 = ((com.spire.presentation.packages.sprfxq)(recoveredValue1)).size();
         if (recoveredValue2 == 0) {
            return;
         } else {
            com.spire.presentation.packages.sprfxq recoveredValue3 = ((com.spire.presentation.packages.sprner)(this)).spr_u2020_;
            java.util.Iterator recoveredValue4 = ((java.lang.Iterable)(recoveredValue3)).iterator();
            java.util.Iterator recoveredValue5 = recoveredValue4;
            java.util.Iterator recoveredValue6 = (java.util.Iterator)(recoveredValue4);
            looprecoveredValue7: while (true) {
               boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
               if ((recoveredValue8 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue5)).next();
                  com.spire.presentation.packages.sprtda recoveredValue10 = (com.spire.presentation.packages.sprtda)(recoveredValue9);
                  com.spire.presentation.packages.sprubr recoveredValue12 = new com.spire.presentation.packages.sprubr((com.spire.presentation.packages.sprver)(arg0));
                  ((com.spire.presentation.packages.sprtda)(recoveredValue10)).spr_u25A6__u00AE_((java.lang.Object)(this), (com.spire.presentation.packages.sprubr)(recoveredValue12));
                  java.util.Iterator recoveredValue13 = (java.util.Iterator)(recoveredValue5);
                  recoveredValue6 = recoveredValue13;
                  continue looprecoveredValue7;
               }
            }
         }
      }
   }
}
