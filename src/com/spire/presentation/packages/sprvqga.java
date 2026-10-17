package com.spire.presentation.packages;

public class sprvqga extends sprwrga {
   private int spr_u2018_;
   private spralq spr_u2020_;
   private spralq spr_u2026_ = new spralq();
   private sprqjga[] spr_u203C_;
   private spralq spr_u201D_ = new spralq();
   private sprhnga spr_u2031_;

   public boolean spr_u251E__u203C__uFEFF__u2014_/* $VF was: spr┞‼﻿— */(sprzzga sprzzga, sprowa sprowa, String s, String s1) {
      sprdtga sprdtga = spramga.spr_u251C__u203C__uFEFF__u2014_/* $VF was: spr├‼﻿— */(s, sprowa);
      return this.spr_u2521__u203B__uFEFF__u2014_/* $VF was: spr┡※﻿— */(sprdtga).spr_u2476__u21A1__uFEFF__u2014_/* $VF was: spr⑶↡﻿— */(sprzzga, s1, this);
   }

   public boolean spr_u2541__u2019_/* $VF was: spr╁’ */() {
      return this.spr_u203C_[this.spr_u2018_].spr_u203C_;
   }

   @Override
   public void spr_u257E__u203C__uFEFF__u2014_/* $VF was: spr╾‼﻿— */() {
      super.spr_u257E__u203C__uFEFF__u2014_/* $VF was: spr╾‼﻿— */();
      this.spr_u2018_++;
      if (this.spr_u2018_ == this.spr_u203C_.length) {
         this.spr_u233A__u203C__uFEFF__u2014_/* $VF was: spr⌺‼﻿— */();
      }

      if (this.spr_u203C_[this.spr_u2018_] == null) {
         this.spr_u203C_[this.spr_u2018_] = new sprqjga(null);
      } else {
         this.spr_u203C_[this.spr_u2018_].spr_u222D_/* $VF was: spr∭ */();
      }
   }

   public sprvqga(sprhnga sprhnga) {
      super(new sprylha());
      this.spr_u2020_ = new spralq();
      this.spr_u2018_ = 0;
      this.spr_u2031_ = sprhnga;
      sprqjga[] asprqjga1 = new sprqjga[10];
      boolean flag = true;
      this.spr_u203C_ = asprqjga1;

      int i;
      for (int k = i = 0; k < 10; k = i) {
         sprqjga[] asprqjga = this.spr_u203C_;
         int j = i;
         sprqjga sprqjga = new sprqjga(null);
         i++;
         asprqjga[j] = sprqjga;
      }
   }

   @Override
   public String spr_u2525__u2018_/* $VF was: spr┥‘ */(String s) {
      throw new spreica(sprzvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("0PgF/Z2Y#\u0015)P1P5\u0015 P3\u0015/P5P"));
   }

   public void spr_u2247__u203C__uFEFF__u2014_/* $VF was: spr≇‼﻿— */(boolean i) {
      this.spr_u203C_[this.spr_u2018_].spr_u201D_ = (boolean)i;
   }

   @Override
   public sprupa spr_u222B__u203C__uFEFF__u2014_/* $VF was: spr∫‼﻿— */(sprdtga sprdtga, int[] aint) {
      String s;
      if ((s = sprdtga.spr_u257B__u2513_/* $VF was: spr╻┓ */()) == null) {
         return null;
      }

      Object object = null;
      if (this.spr_u2031_.spr_u2538__u2022_/* $VF was: spr┸• */() != null) {
         object = this.spr_u2031_.spr_u2538__u2022_/* $VF was: spr┸• */().spr_u246B__u203C__uFEFF__u2014_/* $VF was: spr⑫‼﻿— */(s);
      }

      boolean flag = false;
      if (object == null) {
         if ((object = this.spr_u2031_.spr_u232D__u203C__uFEFF__u2014_/* $VF was: spr⌭‼﻿— */().spr_u246B__u203C__uFEFF__u2014_/* $VF was: spr⑫‼﻿— */(s)) == null) {
            return null;
         }

         flag = true;
      }

      sprjjia sprjjia = this.spr_u2538__u203B__uFEFF__u2014_/* $VF was: spr┸※﻿— */(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(object), sprdtga.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), aint, flag);
      return null;
   }

   public String spr_u2510__u203C__uFEFF__u2014_/* $VF was: spr┐‼﻿— */() {
      return this.spr_u203C_[this.spr_u2018_].spr_u2026_;
   }

   @Override
   public sprtva spr_uFE34__u203C__uFEFF__u2014_/* $VF was: spr︴‼﻿— */(String s, String s1) {
      throw new spreica(spryym.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u001dh\u0000k\u0011iRsU`\u0010sUo\u0010u\u0010"));
   }

   public void spr_u250B__u203C__uFEFF__u2014_/* $VF was: spr┋‼﻿— */(String s) {
      this.spr_u203C_[this.spr_u2018_].spr_u2031_ = s;
   }

   public String spr_u2579__u203B__uFEFF__u2014_/* $VF was: spr╹※﻿— */() {
      return this.spr_u203C_[this.spr_u2018_].spr_u2031_;
   }

   public sprzzga spr_u258B__u203C__uFEFF__u2014_/* $VF was: spr▋‼﻿— */(sprbtga sprbtga, sprzzga sprzzga) {
      Object object;
      sprzzga sprzzgax = (object = this.spr_u2020_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprbtga)) instanceof sprzzga ? (sprzzga)object : null;
      if (sprzzgax == null || !sprzzgax.spr_u2530__u06E9__uFEFF__u2014_/* $VF was: spr┰۩﻿— */(sprzzga)) {
         sprzzgax = sprzzga.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
         this.spr_u2020_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprbtga, sprzzgax);
      }

      return sprzzgax;
   }

   @Override
   public boolean spr_u2507__u203C__uFEFF__u2014_/* $VF was: spr┇‼﻿— */() {
      super.spr_u2507__u203C__uFEFF__u2014_/* $VF was: spr┇‼﻿— */();
      if (this.spr_u2018_ == -1) {
         return false;
      }

      this.spr_u2018_--;
      return true;
   }

   public boolean spr_u2591__u203B__uFEFF__u2014_/* $VF was: spr░※﻿— */() {
      return this.spr_u203C_[this.spr_u2018_].spr_u201D_;
   }

      public java.lang.Object spr_u2547__u203B__uFEFF__u2014_(com.spire.presentation.packages.sprowa arg0, com.spire.presentation.packages.sprnaha arg1, com.spire.presentation.packages.sprfcga arg2, com.spire.presentation.packages.sprfcga arg3) {
      com.spire.presentation.packages.sprdtga recoveredValue0 = this.spr_u25D1__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprowa)(arg0), (com.spire.presentation.packages.sprnaha)(arg1), (com.spire.presentation.packages.sprfcga)(arg2));
      com.spire.presentation.packages.sprxlha recoveredValue1 = this.spr_u2521__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprdtga)(recoveredValue0));
      com.spire.presentation.packages.sprnaha recoveredValue2 = ((com.spire.presentation.packages.sprxlha)(recoveredValue1)).spr_u2592__u21A1__uFEFF__u2014_((com.spire.presentation.packages.sprnaha)(arg1), (com.spire.presentation.packages.sprfcga)(arg3));
      return (java.lang.Object)(recoveredValue2);
   }


   @Override
   public String spr_u253A__u203C__uFEFF__u2014_/* $VF was: spr┺‼﻿— */() {
      return sprraia.spr_u201D_;
   }

   public sprhnga spr_u2509__u203C__uFEFF__u2014_/* $VF was: spr┉‼﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u3027__u203B__uFEFF__u2014_/* $VF was: spr〧※﻿— */(String s) {
      this.spr_u203C_[this.spr_u2018_].spr_u2026_ = s;
   }

   public void spr_u21A1__u203C__uFEFF__u2014_/* $VF was: spr↡‼﻿— */(boolean i) {
      this.spr_u203C_[this.spr_u2018_].spr_u203C_ = (boolean)i;
   }

   @Override
   public int spr_u2519__u203C__uFEFF__u2014_/* $VF was: spr┙‼﻿— */(String s, String s1) {
      return sprmija.spr_u215D__u21C7__uFEFF__u2014_/* $VF was: spr⅝⇇﻿— */(s.hashCode(), s1.hashCode());
   }

   @Override
   public boolean spr_u254B__u25CF_/* $VF was: spr╋● */() {
      return this.spr_u2541__u2019_/* $VF was: spr╁’ */();
   }

   @Override
   public sprupa spr_u25A1__u203B__uFEFF__u2014_/* $VF was: spr□※﻿— */(String s, String s1, int[] aint) {
      throw new spreica(sprzvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fF+A\u0004Z*E.Y\"Q\u0004Z)A\"M3\u0015\"M$P7A.Z)\u000fgF/Z2Y#[`AgR\"Ag]\"G\"\u001b"));
   }

   @Override
   public boolean spr_u3020__u203B__uFEFF__u2014_/* $VF was: spr〠※﻿— */(sprzzga sprzzga) {
      return this.spr_u2031_.spr_u25A4__u203B__uFEFF__u2014_/* $VF was: spr▤※﻿— */().spr_u2156__u00AE_/* $VF was: spr⅖® */().spr_u2156__u203B__uFEFF__u2014_/* $VF was: spr⅖※﻿— */(sprzzga);
   }

   @Override
   public sprtva spr_u2586__u203B__uFEFF__u2014_/* $VF was: spr▆※﻿— */(sprdtga sprdtga) {
      return this.spr_u2031_.spr_u25A4__u203B__uFEFF__u2014_/* $VF was: spr▤※﻿— */().spr_u2586__u203B__uFEFF__u2014_/* $VF was: spr▆※﻿— */(sprdtga);
   }

   private com.spire.presentation.packages.sprjjia spr_u2538__u203B__uFEFF__u2014_(com.spire.presentation.packages.sprvfia arg0, java.lang.String arg1, int[] arg2, boolean arg3) {
      return null;
   }

   private com.spire.presentation.packages.sprdtga spr_u25D1__u203B__uFEFF__u2014_(com.spire.presentation.packages.sprowa arg0, com.spire.presentation.packages.sprnaha arg1, com.spire.presentation.packages.sprfcga arg2) {
      java.lang.Object recoveredValue0 = null;
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprfcga)(arg2)).spr_u2595__u203C__uFEFF__u2014_();
      if ((recoveredValue1 ? 1 : 0) == 0) {
         java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprfcga)(arg2)).spr_u250A__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprnaha)(arg1));
         com.spire.presentation.packages.sprdtga recoveredValue3 = com.spire.presentation.packages.spramga.spr_u2523__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue2), (com.spire.presentation.packages.sprpiga)(this));
         com.spire.presentation.packages.sprdtga recoveredValue4 = recoveredValue3;
         return (com.spire.presentation.packages.sprdtga)(recoveredValue4);
      } else {
         com.spire.presentation.packages.spralq recoveredValue5 = this.spr_u2026_;
         java.lang.Object recoveredValue6 = ((com.spire.presentation.packages.spralq)(recoveredValue5)).spr_u2447__u00A9_((java.lang.Object)(arg2));
         com.spire.presentation.packages.sprdtga recoveredValue7 = (com.spire.presentation.packages.sprdtga)(recoveredValue6);
         com.spire.presentation.packages.sprdtga recoveredValue8 = recoveredValue7;
         if (recoveredValue7 != null) {
            return (com.spire.presentation.packages.sprdtga)(recoveredValue8);
         } else {
            java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprfcga)(arg2)).spr_u250A__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprnaha)(arg1));
            com.spire.presentation.packages.sprdtga recoveredValue10 = com.spire.presentation.packages.spramga.spr_u251C__u203C__uFEFF__u2014_((java.lang.String)(recoveredValue9), (com.spire.presentation.packages.sprowa)(arg0));
            com.spire.presentation.packages.sprdtga recoveredValue11 = recoveredValue10;
            com.spire.presentation.packages.spralq recoveredValue12 = this.spr_u2026_;
            ((com.spire.presentation.packages.spralq)(recoveredValue12)).spr_u257A__u00AC_((java.lang.Object)(arg2), (java.lang.Object)(recoveredValue11));
            return (com.spire.presentation.packages.sprdtga)(recoveredValue11);
         }
      }
   }

   private void spr_u233A__u203C__uFEFF__u2014_() {
      com.spire.presentation.packages.sprqjga[] recoveredValue0 = this.spr_u203C_;
      com.spire.presentation.packages.sprqjga[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = this.spr_u2018_;
      int recoveredValue3 = (recoveredValue2 * 2);
      int recoveredValue4 = (recoveredValue3 + 1);
      com.spire.presentation.packages.sprqjga[] recoveredValue5 = new com.spire.presentation.packages.sprqjga[recoveredValue4];
      this.spr_u203C_ = recoveredValue5;
      int recoveredValue6 = this.spr_u2018_;
      if (recoveredValue6 <= 0) {
         return;
      } else {
         com.spire.presentation.packages.sprvvja recoveredValue7 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
         com.spire.presentation.packages.sprqjga[] recoveredValue8 = this.spr_u203C_;
         com.spire.presentation.packages.sprvvja recoveredValue9 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue8));
         int recoveredValue10 = this.spr_u2018_;
         com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue7), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue9), (int)(0), (int)(recoveredValue10));
         return;
      }
   }

   private com.spire.presentation.packages.sprxlha spr_u2521__u203B__uFEFF__u2014_(com.spire.presentation.packages.sprdtga arg0) {
      com.spire.presentation.packages.spralq recoveredValue0 = this.spr_u201D_;
      java.lang.Object recoveredValue1 = ((com.spire.presentation.packages.spralq)(recoveredValue0)).spr_u2447__u00A9_((java.lang.Object)(arg0));
      java.lang.Object recoveredValue2 = recoveredValue1;
      boolean recoveredValue3 = (recoveredValue1 instanceof com.spire.presentation.packages.sprxlha);
      if ((recoveredValue3 ? 1 : 0) == 0) {
         java.lang.Object recoveredValue4 = null;
         if (recoveredValue4 != null) {
            return (com.spire.presentation.packages.sprxlha)(recoveredValue4);
         } else {
            com.spire.presentation.packages.sprxlha recoveredValue9 = new com.spire.presentation.packages.sprxlha((com.spire.presentation.packages.sprvqga)(this), (com.spire.presentation.packages.sprwvn)((((com.spire.presentation.packages.sprilha)((((com.spire.presentation.packages.sprhnga)((this.spr_u2031_))).spr_u25A4__u203B__uFEFF__u2014_()))).spr_u2109__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprdtga)(arg0)))));
            com.spire.presentation.packages.sprxlha recoveredValue10 = recoveredValue9;
            com.spire.presentation.packages.spralq recoveredValue11 = this.spr_u201D_;
            ((com.spire.presentation.packages.spralq)(recoveredValue11)).spr_u257A__u00AC_((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue10));
            return (com.spire.presentation.packages.sprxlha)(recoveredValue10);
         }
      } else {
         com.spire.presentation.packages.sprxlha recoveredValue12 = (com.spire.presentation.packages.sprxlha)(recoveredValue2);
         com.spire.presentation.packages.sprxlha recoveredValue13 = recoveredValue12;
         if (recoveredValue13 != null) {
            return (com.spire.presentation.packages.sprxlha)(recoveredValue13);
         } else {
            com.spire.presentation.packages.sprxlha recoveredValue18 = new com.spire.presentation.packages.sprxlha((com.spire.presentation.packages.sprvqga)(this), (com.spire.presentation.packages.sprwvn)((((com.spire.presentation.packages.sprilha)((((com.spire.presentation.packages.sprhnga)((this.spr_u2031_))).spr_u25A4__u203B__uFEFF__u2014_()))).spr_u2109__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprdtga)(arg0)))));
            com.spire.presentation.packages.sprxlha recoveredValue19 = recoveredValue18;
            com.spire.presentation.packages.spralq recoveredValue20 = this.spr_u201D_;
            ((com.spire.presentation.packages.spralq)(recoveredValue20)).spr_u257A__u00AC_((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue19));
            return (com.spire.presentation.packages.sprxlha)(recoveredValue19);
         }
      }
   }
}
