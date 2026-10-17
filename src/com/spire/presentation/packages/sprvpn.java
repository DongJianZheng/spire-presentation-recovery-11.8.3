package com.spire.presentation.packages;

@sprtea
public class sprvpn extends sprepn {
   private boolean spr_u2031_;

   @Override
   public void spr_u253E__u2507_/* $VF was: spr┾┇ */(sprlsn sprlsn) {
      if (!this.spr_u2031_) {
         super.spr_u253E__u2507_/* $VF was: spr┾┇ */(sprlsn);
      }
   }

   @Override
   public void spr_u2510__u2508_/* $VF was: spr┐┈ */(sprxnn sprxnn) {
      if (!this.spr_u2031_) {
         super.spr_u2510__u2508_/* $VF was: spr┐┈ */(sprxnn);
      }
   }

   @Override
   public void spr_u232B__u2508_/* $VF was: spr⌫┈ */(sprlsn sprlsn) {
      if (!this.spr_u2031_) {
         if (sprlsn.spr_u21C6__u2509_/* $VF was: spr⇆┉ */() && sprlsn.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
            this.spr_u251C__u2508_/* $VF was: spr├┈ */(new sprfqn(sprlsn.spr_u2156__u2509_/* $VF was: spr⅖┉ */(), sprlsn.spr_u251A__u2509_/* $VF was: spr┚┉ */()));
         }

         super.spr_u232B__u2508_/* $VF was: spr⌫┈ */(sprlsn);
      }
   }

   @Override
   public void spr_u224C__u2508_/* $VF was: spr≌┈ */(sprthn sprthn) {
      if (sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u00AC__u2519_/* $VF was: spr¬┙ */() != 0.0F
         && (sprthn.spr_u224C__u00B6_/* $VF was: spr≌¶ */().spr_u2026__u00A9_/* $VF was: spr…© */() != 0 || sprthn.spr_u2507__u00AC_/* $VF was: spr┇¬ */().spr_u2026__u00A9_/* $VF was: spr…© */() != 0)) {
         super.spr_u224C__u2508_/* $VF was: spr≌┈ */(sprthn);
      }
   }

   @Override
   public sprgeja spr_u2013__u2509_/* $VF was: spr–┉ */(sprgeja sprgeja, float f) {
      float f1;
      sprgeja sprgejax;
      if (sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() == 0.0F) {
         f1 = 0.0F;
         sprgejax = sprgeja;
      } else {
         f1 = f;
         sprgejax = sprgeja;
      }

      return sprgeja.spr_u244A__u2339__uFEFF__u2014_/* $VF was: spr⑊⌹﻿— */(sprgeja, f1, sprgejax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() == 0.0F ? 0.0F : f);
   }

   @Override
   public void spr_u2449__u2508_/* $VF was: spr⑉┈ */(sprxln sprxln) {
      this.spr_u2031_ = sprxln.spr_u250A__u2013_/* $VF was: spr┊– */();
      if (!this.spr_u2031_) {
         super.spr_u2449__u2508_/* $VF was: spr⑉┈ */(sprxln);
      }
   }

   @Override
   public void spr_u2593__u2507_/* $VF was: spr▓┇ */(sprxln sprxln) {
      if (!this.spr_u2031_) {
         super.spr_u2593__u2507_/* $VF was: spr▓┇ */(sprxln);
      }

      this.spr_u2031_ = false;
   }

   @Override
   public void spr_u251C__u2508_/* $VF was: spr├┈ */(sprfqn sprfqn) {
      if (!this.spr_u2031_) {
         super.spr_u251C__u2508_/* $VF was: spr├┈ */(sprfqn);
      }
   }
}
