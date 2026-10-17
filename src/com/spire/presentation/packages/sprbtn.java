package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprbtn extends sprrzn {
   @sprtea
   public sprbtn(sprnco sprnco) {
      super(sprnco);
   }

   @sprtea
   public sprbtn spr_u203B__u250E_/* $VF was: spr※┎ */(String s, sprlgo sprlgo) {
      return this.spr_u3020__u2511_/* $VF was: spr〠┑ */(new sprjzn(s, sprlgo));
   }

   @sprtea
   public sprdz spr_u224B__u222C_/* $VF was: spr≋∬ */() {
      sprdz sprdz = this.spr_u21A1__u250E_/* $VF was: spr↡┎ */(sprdso.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0005z\t"));
      sprvrx sprvrx = new sprvrx(sprdz.size());
      Object object = null;
      Iterator iterator;
      Iterator iterator1 = iterator = sprdz.iterator();

      while (iterator1.hasNext()) {
         sprnco sprnco = (sprnco)iterator.next();
         object = new sprjzn(sprnco);
         iterator1 = iterator;
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);
      }

      return sprvrx;
   }

   @sprtea
   public sprbtn spr_u3020__u2511_/* $VF was: spr〠┑ */(sprjzn sprjzn) {
      if (sprjzn == null) {
         return this;
      }

      this.spr_u224B__u250E_/* $VF was: spr≋┎ */(sprjzn);
      return this;
   }

   @sprtea
   public sprbtn() {
      super(sprtrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b3\"?\u00023=."));
   }
}
