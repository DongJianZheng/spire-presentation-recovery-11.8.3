package com.spire.presentation.packages;

public abstract class sprpkha extends sprjnha {
   public spryfha spr_u2031_;

   public abstract boolean spr_u2518__u21A1__uFEFF__u2014_/* $VF was: spr┘↡﻿— */(sprdsa sprdsa, sprzzga sprzzga);

   @Override
   public boolean spr_u2555__u2042__uFEFF__u2014_/* $VF was: spr╕⁂﻿— */() {
      switch (this.spr_u2031_.spr_u322B__u20E1__u253B_/* $VF was: spr㈫⃡┻ */()) {
         case 0:
         case 1:
         case 2:
         case 8:
         case 10:
         case 11:

            return true;
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 9:
         default:
            return false;
      }
   }

   @Override
   public boolean spr_u21A1__u2023_/* $VF was: spr↡‣ */() {
      switch (this.spr_u2031_.spr_u322B__u20E1__u253B_/* $VF was: spr㈫⃡┻ */()) {
         case 0:
         case 1:
         case 4:
         case 5:
         case 6:
         case 10:

            return false;
         case 2:
         case 3:
         case 7:
         case 8:
         case 9:
         default:
            return true;
      }
   }

   @Override
   public Object spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha sprnaha) {
      sprnaha sprnahax = this.spr_u2031_.spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha);
      return new sprdhha(sprnahax, this);
   }

   public sprpkha(int i) {
      this.spr_u2031_ = new spryfha(i);
   }

   public abstract void spr_u2539__u21A0__uFEFF__u2014_/* $VF was: spr┹↠﻿— */(String[] astring, String[] astring1, int[] aint, sprdsa sprdsa);

   @Override
   public boolean spr_u322B__u20E1__u21A1__uFEFF__u2014_/* $VF was: spr㈫⃡↡﻿— */() {
      switch (this.spr_u2031_.spr_u322B__u20E1__u253B_/* $VF was: spr㈫⃡┻ */()) {
         case 0:
         case 1:
         case 6:
         case 7:
         case 9:
         case 10:
         case 11:

            return false;
         case 2:
         case 3:
         case 4:
         case 5:
         case 8:
         default:
            return true;
      }
   }

   public spryfha spr_u322B__u20E1__u253B_/* $VF was: spr㈫⃡┻ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u2547__u203C__uFEFF__u2014_/* $VF was: spr╇‼﻿— */() {
      return this.spr_u2031_.spr_u2586__u2122_/* $VF was: spr▆™ */();
   }
}
