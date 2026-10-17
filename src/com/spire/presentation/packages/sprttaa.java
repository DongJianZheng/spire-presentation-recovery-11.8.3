package com.spire.presentation.packages;

public class sprttaa extends sprvyaa {
   private spripaa spr_u203C_;
   private boolean spr_u201D_;
   private sprusaa spr_u2031_ = new sprusaa();

   public boolean spr_u06E9__u25A2_/* $VF was: spr۩▢ */() {
      return this.spr_u201D_;
   }

   public void spr_u232C__u258A_/* $VF was: spr⌬▊ */(sprujo sprujo) throws Exception {
      long a = sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(this.spr_u2031_.spr_u2018_, 0);
      this.spr_u203C_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprlzaa.spr_u2554__u25A4_/* $VF was: spr╔▤ */(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031_, sprujo), spripaa.class);
      sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(a, 0);
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      int i = 8 + this.spr_u2031_.spr_u222B__u2518_/* $VF was: spr∫┘ */();
      if (this.spr_u201D_) {
         i += this.spr_u203C_.spr_u222B__u2518_/* $VF was: spr∫┘ */();
      }

      return i;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      int a = sprpkja.spr_u215F__u233E__uFEFF__u2014_/* $VF was: spr⅟⌾﻿— */(sprfgja.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */());
      this.spr_u2031_.spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
      if (this.spr_u201D_) {
         this.spr_u2031_.spr_u00A9_ = this.spr_u203C_.spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
         int ax = sprpkja.spr_u215F__u233E__uFEFF__u2014_/* $VF was: spr⅟⌾﻿— */(sprfgja.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */());
         sprfgja.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(a, 0);
         this.spr_u2031_.spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
         sprfgja.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(ax, 0);
      }
   }

   public void spr_u25A6__u25A4_/* $VF was: spr▦▤ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   @Override
   public void spr_u2530__u2019_/* $VF was: spr┰’ */(Object object) {
      sprmaa a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprmaa.class)) != null) {
         a.spr_u21A0__u2122_/* $VF was: spr↠™ */(this);
      }
   }

   public void spr_u257D__u258A_/* $VF was: spr╽▊ */(sprfgja sprfgja) throws Exception {
      this.spr_u2031_.spr_u2018_ = (int)sprfgja.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      this.spr_u2031_.spr_u00A9_ = this.spr_u203C_.spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
   }

   public sprusaa spr_u2507__u25A2_/* $VF was: spr┇▢ */() {
      return this.spr_u2031_;
   }

   public void spr_u2553__u2590_/* $VF was: spr╓▐ */(spripaa spripaa) {
      this.spr_u203C_ = spripaa;
   }

   public spripaa spr_u2529__u2545_/* $VF was: spr┩╅ */() {
      return this.spr_u203C_;
   }

   public sprttaa() {
      super(sprcyaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */(), 2);
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u2031_.spr_u322B__u20E1__u2515_/* $VF was: spr㈫⃡┕ */(sprujo);
      if (this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */() > 36) {
         this.spr_u201D_ = true;
         this.spr_u203C_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprlzaa.spr_u2554__u25A4_/* $VF was: spr╔▤ */(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031_, sprujo), spripaa.class);
      }
   }
}
