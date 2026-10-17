package com.spire.presentation.packages;

public class sprdyga extends sprbtga {
   public sprbtga spr_u201D_;
   public sprbtga spr_u2031_;

      public sprdyga(com.spire.presentation.packages.sprbtga arg0, com.spire.presentation.packages.sprbtga arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }


   @Override
   public boolean spr_u00B6__u21A0__uFEFF__u2014_/* $VF was: spr¶↠﻿— */(sprzzga sprzzga, sprwrga sprwrga) {
      return this.spr_u2031_.spr_u00B6__u21A0__uFEFF__u2014_/* $VF was: spr¶↠﻿— */(sprzzga, sprwrga) || this.spr_u201D_.spr_u00B6__u21A0__uFEFF__u2014_/* $VF was: spr¶↠﻿— */(sprzzga, sprwrga);
   }

   @Override
   public String toString() {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = this.spr_u2031_.toString();
      astring[1] = sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fD\u007f");
      astring[2] = this.spr_u201D_.toString();
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   @Override
   public int spr_u2547__u203C__uFEFF__u2014_/* $VF was: spr╇‼﻿— */() {
      return this.spr_u2031_.spr_u2547__u203C__uFEFF__u2014_/* $VF was: spr╇‼﻿— */() == this.spr_u201D_.spr_u2547__u203C__uFEFF__u2014_/* $VF was: spr╇‼﻿— */() ? this.spr_u2031_.spr_u2547__u203C__uFEFF__u2014_/* $VF was: spr╇‼﻿— */() : 9;
   }
}
