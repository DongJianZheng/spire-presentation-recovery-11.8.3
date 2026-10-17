package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprnko extends sprrzn {
   @sprtea
   public sprnko spr_u2589__u2513_/* $VF was: spr▉┓ */(sprcmo sprcmo) {
      if (sprcmo == null) {
         return this;
      }

      this.spr_u224B__u250E_/* $VF was: spr≋┎ */(sprcmo);
      return this;
   }

   @sprtea
   public sprdz spr_u258D__u250D_/* $VF was: spr▍┍ */() {
      sprdz sprdz = this.spr_u21A1__u250E_/* $VF was: spr↡┎ */(sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */(",I\u001bM"));
      sprvrx sprvrx = new sprvrx(sprdz.size());
      Object object = null;
      Iterator iterator;
      Iterator iterator1 = iterator = sprdz.iterator();

      while (iterator1.hasNext()) {
         sprnco sprnco = (sprnco)iterator.next();
         object = new sprcmo(sprnco);
         iterator1 = iterator;
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);
      }

      return sprvrx;
   }

   @sprtea
   public sprnko(sprnco sprnco) {
      super(sprnco);
   }

   @sprtea
   public sprcmo spr_u322D__u20DF__u2513_/* $VF was: spr㈭⃟┓ */(String s) {
      Iterator iterator = this.spr_u258D__u250D_/* $VF was: spr▍┍ */().iterator();

      while (iterator.hasNext()) {
         sprcmo sprcmo;
         if ((sprcmo = (sprcmo)iterator.next()).spr_u250F__u2513_/* $VF was: spr┏┓ */().toString().equals(s)) {
            return sprcmo;
         }
      }

      return null;
   }

   @sprtea
   public sprnko() {
      super(sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u0007+\u00061\b1\u0000*\u00076"));
   }
}
