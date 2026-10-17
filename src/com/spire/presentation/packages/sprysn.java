package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprysn extends sprrzn implements sprbw {
   public sprysn(sprnco sprnco) {
      super(sprnco);
   }

   public sprysn() {
      this(sprvub.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\n6\u000e\u0013\u0007>\b:"));
   }

   public sprysn spr_u250F__u250D_/* $VF was: spr┏┍ */(sprbw sprbw) {
      this.spr_u224B__u250E_/* $VF was: spr≋┎ */((sprrzn)sprbw);
      return this;
   }

   public sprdz spr_u2525__u250F_/* $VF was: spr┥┏ */() {
      sprvrx sprvrx = new sprvrx(this.spr_u2543__u2031_/* $VF was: spr╃‱ */().size());
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2543__u2031_/* $VF was: spr╃‱ */().iterator();

      while (iterator1.hasNext()) {
         sprnco sprnco = (sprnco)iterator.next();
         iterator1 = iterator;
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprilo.spr_u2595__u250F_/* $VF was: spr▕┏ */(sprnco));
      }

      return sprvrx;
   }

   @sprtea
   public sprysn(String s) {
      super(s);
   }
}
