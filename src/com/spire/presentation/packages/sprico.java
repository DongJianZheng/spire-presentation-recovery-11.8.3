package com.spire.presentation.packages;


import com.spire.presentation.packages.sprfqn;
import com.spire.presentation.packages.sprkzn;
import com.spire.presentation.packages.sprlsn;
import com.spire.presentation.packages.sprsmn;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprxnn;
import com.spire.presentation.packages.sprzyn;
@sprtea
public class sprico extends sprsmn {
   private boolean spr_u203C_;
   private sprsuja spr_u201D_ = sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */();
   private sprkzn spr_u2031_;

   @sprtea
   public sprico(sprkzn sprkzn) {
      this.spr_u2031_ = sprkzn;
   }

   @Override
   public void spr_u232B__u2508_/* $VF was: spr⌫┈ */(sprlsn sprlsn) {
      if (!this.spr_u203C_ && sprlsn.spr_u21C6__u2509_/* $VF was: spr⇆┉ */()) {
         this.spr_u258E__u2507_/* $VF was: spr▎┇ */().spr_u2588__u250D_/* $VF was: spr█┍ */((byte)-124);
      }
   }

   @Override
   public void spr_u253E__u2507_/* $VF was: spr┾┇ */(sprlsn sprlsn) {
      this.spr_u203C_ = true;
      this.spr_u201D_ = sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */();
   }

   @Override
   public void spr_u251C__u2508_/* $VF was: spr├┈ */(sprfqn sprfqn) {
      if (sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
         int i;
         for (int j = i = 0; j < sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ++i) {
            if (this.spr_u203C_) {
               this.spr_u2545__u2508_/* $VF was: spr╅┈ */(sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2534_/* $VF was: spr┴ */(0));
               this.spr_u203C_ = false;
            } else {
               this.spr_u2524__u2507_/* $VF was: spr┤┇ */(sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2534_/* $VF was: spr┴ */(i));
            }
         }

         this.spr_u201D_ = sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2534_/* $VF was: spr┴ */(sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1);
      }
   }

   @Override
   public void spr_u2510__u2508_/* $VF was: spr┐┈ */(sprxnn sprxnn) {
      if (this.spr_u203C_) {
         this.spr_u2545__u2508_/* $VF was: spr╅┈ */(sprxnn.spr_u3004__u2509_/* $VF was: spr〄┉ */());
         this.spr_u203C_ = false;
      } else if (sprsuja.spr_u2339__u232E__uFEFF__u2014_/* $VF was: spr⌹⌮﻿— */(this.spr_u201D_, sprxnn.spr_u3004__u2509_/* $VF was: spr〄┉ */())) {
         this.spr_u2524__u2507_/* $VF was: spr┤┇ */(sprxnn.spr_u3004__u2509_/* $VF was: spr〄┉ */());
      }

      sprsuja[] asprsuja1 = new sprsuja[3];
      boolean flag = true;
      sprsuja[] asprsuja = asprsuja1;
      asprsuja[0] = sprxnn.spr_u215C__u250A_/* $VF was: spr⅜┊ */();
      asprsuja[1] = sprxnn.spr_u00B6__u250B_/* $VF was: spr¶┋ */();
      asprsuja[2] = sprxnn.spr_u2525__u250A_/* $VF was: spr┥┊ */();
      this.spr_u232C__u2508_/* $VF was: spr⌬┈ */(asprsuja);
      this.spr_u201D_ = sprxnn.spr_u2525__u250A_/* $VF was: spr┥┊ */();
   }
   private sprzyn spr_u258E__u2507_/* $VF was: spr▎┇ */() { return this.spr_u2031_.spr_u258E__u2507_/* $VF was: spr▎┇ */(); }

   private /* synthetic */ void spr_u2545__u2508_(sprsuja arg0) {
        sprico sprico2 = this;
        sprico2.spr_u258E__u2507_().spr_u2154__u250B_(arg0);
        sprico2.spr_u258E__u2507_().spr_u25A5__u250D_((byte)76);
        sprico2.spr_u258E__u2507_().spr_u2588__u250D_((byte)107);
    }

   private /* synthetic */ void spr_u2524__u2507_(sprsuja arg0) {
        sprico sprico2 = this;
        sprico2.spr_u258E__u2507_().spr_u2154__u250B_(arg0);
        sprico2.spr_u258E__u2507_().spr_u25A5__u250D_((byte)69);
        sprico2.spr_u258E__u2507_().spr_u2588__u250D_((byte)-101);
    }

   private void spr_u232C__u2508_(com.spire.presentation.packages.sprsuja[] arg0) {
      com.spire.presentation.packages.sprzyn recoveredValue0 = this.spr_u258E__u2507_();
      com.spire.presentation.packages.sprsuja recoveredValue1 = arg0[0];
      ((com.spire.presentation.packages.sprzyn)(recoveredValue0)).spr_u2154__u250B_((com.spire.presentation.packages.sprsuja)(recoveredValue1));
      com.spire.presentation.packages.sprzyn recoveredValue3 = this.spr_u258E__u2507_();
      ((com.spire.presentation.packages.sprzyn)(recoveredValue3)).spr_u25A5__u250D_((byte)((byte)81));
      com.spire.presentation.packages.sprzyn recoveredValue5 = this.spr_u258E__u2507_();
      com.spire.presentation.packages.sprsuja recoveredValue6 = arg0[1];
      ((com.spire.presentation.packages.sprzyn)(recoveredValue5)).spr_u2154__u250B_((com.spire.presentation.packages.sprsuja)(recoveredValue6));
      com.spire.presentation.packages.sprzyn recoveredValue8 = this.spr_u258E__u2507_();
      ((com.spire.presentation.packages.sprzyn)(recoveredValue8)).spr_u25A5__u250D_((byte)((byte)82));
      com.spire.presentation.packages.sprzyn recoveredValue10 = this.spr_u258E__u2507_();
      com.spire.presentation.packages.sprsuja recoveredValue11 = arg0[2];
      ((com.spire.presentation.packages.sprzyn)(recoveredValue10)).spr_u2154__u250B_((com.spire.presentation.packages.sprsuja)(recoveredValue11));
      com.spire.presentation.packages.sprzyn recoveredValue13 = this.spr_u258E__u2507_();
      ((com.spire.presentation.packages.sprzyn)(recoveredValue13)).spr_u25A5__u250D_((byte)((byte)69));
      com.spire.presentation.packages.sprzyn recoveredValue15 = this.spr_u258E__u2507_();
      ((com.spire.presentation.packages.sprzyn)(recoveredValue15)).spr_u2588__u250D_((byte)((byte)-109));
      return;
   }
}
