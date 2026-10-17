package com.spire.presentation.packages;

public class sprrada implements sprqca {
   private spridda spr_u203C_;
   private spridda spr_u201D_;
   private sprkyca spr_u2031_;

   public void spr_u251C__u2159_/* $VF was: spr├⅙ */(sprkyca sprkyca) {
      this.spr_u2031_ = sprkyca;
   }

   @Override
   public java.lang.Object spr_u322E__u20DE__u2013_() {
      com.spire.presentation.packages.sprrada recoveredValue1 = new com.spire.presentation.packages.sprrada((com.spire.presentation.packages.sprrada)(this));
      return (java.lang.Object)(recoveredValue1);
   }

   public void spr_u3181__u2159_/* $VF was: sprㆁ⅙ */(spridda spridda) {
      this.spr_u201D_ = spr_u2500__u2159_/* $VF was: spr─⅙ */(spridda);
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      if (object == null) {
         throw new sprkyja("obj");
      } else {
         sprkyca sprkyca;
         if ((sprkyca = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprkyca.class)) == null) {
            return false;
         } else if (this.spr_u2031_ != null && !this.spr_u2031_.equals(sprkyca)) {
            return false;
         } else {
            return this.spr_u201D_ != null && !this.spr_u201D_.spr_u2021_/* $VF was: spr‡ */(sprkyca.spr_u2594__u00A7_/* $VF was: spr▔§ */())
               ? false
               : this.spr_u203C_ == null || this.spr_u203C_.spr_u2021_/* $VF was: spr‡ */(sprkyca.spr_u322C__u20DD__u2019_/* $VF was: spr㈬⃝’ */());
         }
      }
   }

   

   public spridda spr_uFEFF__u2014__u201D_/* $VF was: spr﻿—” */() {
      return spr_u2500__u2159_/* $VF was: spr─⅙ */(this.spr_u201D_);
   }

   public sprkyca spr_u2527__u201C_/* $VF was: spr┧“ */() {
      return this.spr_u2031_;
   }

   public void spr_u250C__u2159_/* $VF was: spr┌⅙ */(spridda spridda) {
      this.spr_u203C_ = spr_u2500__u2159_/* $VF was: spr─⅙ */(spridda);
   }

   public spridda spr_u215D__u201C_/* $VF was: spr⅝“ */() {
      return spr_u2500__u2159_/* $VF was: spr─⅙ */(this.spr_u203C_);
   }

   private static spridda spr_u2500__u2159_(spridda arg0) {
      return arg0 == null ? null : (spridda)arg0.spr_u322E__u20DE__u2013_();
   }


   public sprrada() {
      super();
      return;
   }

   private sprrada(com.spire.presentation.packages.sprrada arg0) {
      super();
      com.spire.presentation.packages.sprkyca recoveredValue0 = ((com.spire.presentation.packages.sprrada)(arg0)).spr_u2527__u201C_();
      this.spr_u2031_ = recoveredValue0;
      com.spire.presentation.packages.spridda recoveredValue1 = ((com.spire.presentation.packages.sprrada)(arg0)).spr_uFEFF__u2014__u201D_();
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.spridda recoveredValue2 = ((com.spire.presentation.packages.sprrada)(arg0)).spr_u215D__u201C_();
      this.spr_u203C_ = recoveredValue2;
      return;
   }
}
