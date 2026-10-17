package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Vector;

public class sprlre {
   public Vector spr_u2031_ = new Vector();

   public void spr_u2592__u21C6_/* $VF was: spr▒⇆ */(sprlre sprlre) {
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = sprlre.spr_u2031_.elements();

      while (enumeration1.hasMoreElements()) {
         enumeration1 = enumeration;
         this.spr_u2031_.addElement(enumeration.nextElement());
      }
   }

   public spra spr_u2534_/* $VF was: spr┴ */(int i) {
      return (spra)this.spr_u2031_.elementAt(i);
   }

   public void spr_u2557__u222B_/* $VF was: spr╗∫ */(spra spra) {
      this.spr_u2031_.addElement(spra);
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.size();
   }
}
