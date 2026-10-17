package com.spire.presentation.packages;

@sprtea
public class sprpqn {
   private sprmho spr_u2026_;
   private spravp spr_u203C_ = new spravp(false);
   private sprmho spr_u201D_;
   private sprrgo spr_u2031_;

   public boolean spr_u2042__u250B_/* $VF was: spr⁂┋ */(sprgqn sprgqn, Object object, boolean i) {
      if (i && sprgqn.spr_u203C__u2508_/* $VF was: spr‼┈ */() >= this.spr_u2031_.spr_u2242__u2508_/* $VF was: spr≂┈ */()) {
         return false;
      }

      sprmho sprmho = new sprmho();
      sprmho.spr_u2247__u2519_/* $VF was: spr≇┙ */(sprgqn.spr_u203C__u2508_/* $VF was: spr‼┈ */() + 1);
      sprmho.spr_u253C__u2519_/* $VF was: spr┼┙ */(object);
      this.spr_u252C__u250A_/* $VF was: spr┬┊ */(sprmho);
      return true;
   }

   public boolean spr_u2508__u250B_/* $VF was: spr┈┋ */(sprgqn sprgqn, Object object) {
      return this.spr_u2042__u250B_/* $VF was: spr⁂┋ */(sprgqn, object, false);
   }

   public boolean spr_u2247__u250B_/* $VF was: spr≇┋ */(sprwln sprwln, Object object) {
      int i = this.spr_u203C_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprwln.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
         ? (Integer)this.spr_u203C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprwln.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
         : this.spr_u2031_.spr_u258F__u2515_/* $VF was: spr▏┕ */();
      if (i != 0 && !sprwln.spr_u2591__u250A_/* $VF was: spr░┊ */()) {
         sprmho sprmho = new sprmho();
         sprmho.spr_u2247__u2519_/* $VF was: spr≇┙ */(i);
         sprmho.spr_u253C__u2519_/* $VF was: spr┼┙ */(object);
         this.spr_u252C__u250A_/* $VF was: spr┬┊ */(sprmho);
         return true;
      } else {
         return false;
      }
   }

   public sprpqn(sprrgo sprrgo) {
      this.spr_u2031_ = sprrgo;
      this.spr_u201D_ = new sprmho();
      this.spr_u201D_.spr_u2247__u2519_/* $VF was: spr≇┙ */(0);
      this.spr_u201D_.spr_u25A7__u2519_/* $VF was: spr▧┙ */(0);
      this.spr_u2026_ = this.spr_u201D_;
      this.spr_u2449__u250B_/* $VF was: spr⑉┋ */();
   }

   public sprmho spr_u2531__u2042_/* $VF was: spr┱⁂ */() {
      return this.spr_u201D_;
   }

   private void spr_u252C__u250A_(sprmho arg0) {
      if (arg0.spr_u2023__u2519_() <= this.spr_u201D_.spr_u2023__u2519_()) {
         arg0.spr_u25A8__u2515_((sprmho)null);
      } else {
         arg0.spr_u257A__u2519_(arg0.spr_u2023__u2519_() <= this.spr_u2031_.spr_u252A__u2519_());

         for(sprmho var10000 = arg0; var10000.spr_u2023__u2519_() <= this.spr_u2026_.spr_u2023__u2519_(); this.spr_u2026_ = this.spr_u2026_.spr_u222F__u2026_()) {
            var10000 = arg0;
         }

         sprmho var2;
         if (this.spr_u2031_.spr_u2510__u2519_()) {
            for(sprmho var3 = arg0; var3.spr_u2023__u2519_() > this.spr_u2026_.spr_u3004__u2519_() + 1; this.spr_u2026_ = var2) {
               var2 = new sprmho();
               this.spr_u2026_.spr_u00A7__u2519_(var2);
               var2.spr_u2247__u2519_(var2.spr_u3004__u2519_());
               var2.spr_u257A__u2519_(var2.spr_u3004__u2519_() <= this.spr_u2031_.spr_u252A__u2519_());
               var3 = arg0;
            }
         }

         this.spr_u2026_.spr_u00A7__u2519_(arg0);
         this.spr_u2026_ = arg0;
      }
   }

   private void spr_u2449__u250B_() {
      com.spire.presentation.packages.sprrgo recoveredValue0 = ((com.spire.presentation.packages.sprpqn)(this)).spr_u2031_;
      com.spire.presentation.packages.spravp recoveredValue1 = ((com.spire.presentation.packages.sprrgo)(recoveredValue0)).spr_u2587__u2519_();
      java.util.Iterator recoveredValue2 = ((java.lang.Iterable)(recoveredValue1)).iterator();
      java.util.Iterator recoveredValue3 = recoveredValue2;
      java.util.Iterator recoveredValue4 = (java.util.Iterator)(recoveredValue2);
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue4)).hasNext();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue3)).next();
            com.spire.presentation.packages.sprnyja recoveredValue8 = (com.spire.presentation.packages.sprnyja)(recoveredValue7);
            com.spire.presentation.packages.sprnyja recoveredValue9 = recoveredValue8;
            java.lang.Object recoveredValue10 = ((com.spire.presentation.packages.sprnyja)(recoveredValue8)).getKey();
            java.lang.String recoveredValue11 = (java.lang.String)(recoveredValue10);
            java.lang.String recoveredValue12 = com.spire.presentation.packages.sprwln.spr_u2531__u250B_((java.lang.String)(recoveredValue11));
            java.lang.String recoveredValue13 = recoveredValue12;
            com.spire.presentation.packages.spravp recoveredValue14 = ((com.spire.presentation.packages.sprpqn)(this)).spr_u203C_;
            java.lang.Object recoveredValue15 = ((com.spire.presentation.packages.sprnyja)(recoveredValue9)).getValue();
            ((com.spire.presentation.packages.spravp)(recoveredValue14)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue13), (java.lang.Object)(recoveredValue15));
            java.util.Iterator recoveredValue16 = (java.util.Iterator)(recoveredValue3);
            recoveredValue4 = recoveredValue16;
            continue looprecoveredValue5;
         }
      }
   }
}
