package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprbno extends sprrzn {
   @sprtea
   public sprbno() {
      super(sprdhba.spr_u2156__u201C_/* $VF was: spr⅖“ */("'_\u0012U\tR\u0015"));
   }

   @sprtea
   public sprbno spr_u2590__u2513_/* $VF was: spr▐┓ */(sprnno sprnno) {
      this.spr_u224B__u250E_/* $VF was: spr≋┎ */(sprnno);
      return this;
   }

   @sprtea
   public sprdz spr_u2153__u2512_/* $VF was: spr⅓┒ */() {
      sprdz sprdz = this.spr_u2543__u2031_/* $VF was: spr╃‱ */();
      sprvrx sprvrx = new sprvrx(sprdz.size());
      Iterator iterator;
      Iterator iterator1 = iterator = sprdz.iterator();

      while (iterator1.hasNext()) {
         sprnco sprnco = (sprnco)iterator.next();
         iterator1 = iterator;
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(new sprnno(sprnco));
      }

      return sprvrx;
   }

   @sprtea
   public sprbno(sprnco sprnco) {
      super(sprnco);
   }
}
