package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprmlo extends sprrzn {
   public sprmlo() {
      super("Res");
   }

   public sprdz spr_u2512__u250C_/* $VF was: spr┒┌ */() {
      sprdz sprdz = this.spr_u2543__u2031_/* $VF was: spr╃‱ */();
      sprvrx sprvrx = new sprvrx(sprdz.size());
      Iterator iterator;
      Iterator iterator1 = iterator = sprdz.iterator();

      while (iterator1.hasNext()) {
         sprhq sprhq = sprilo.spr_u2555__u2513_/* $VF was: spr╕┓ */((sprnco)iterator.next());
         iterator1 = iterator;
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprhq);
      }

      return sprvrx;
   }

   public sprmlo(sprnco sprnco) {
      super(sprnco);
   }

   public sprlgo spr_u25D0__u250E_/* $VF was: spr◐┎ */() {
      String s;
      if ((s = this.spr_u215F__u2511_/* $VF was: spr⅟┑ */("BaseLoc")) == null) {
         s = "Res";
      }

      return sprlgo.spr_u2544__u201C_/* $VF was: spr╄“ */(s);
   }

   public sprmlo spr_u2243__u250E_/* $VF was: spr≃┎ */(sprlgo sprlgo) {
      this.spr_u258E__u2511_/* $VF was: spr▎┑ */("BaseLoc", sprlgo.toString());
      return this;
   }

   public sprmlo spr_u21A0__u250F_/* $VF was: spr↠┏ */(sprhq sprhq) {
      this.spr_u224B__u250E_/* $VF was: spr≋┎ */((sprnco)sprhq);
      return this;
   }

   public sprdz spr_u251C__u250D_/* $VF was: spr├┍ */() {
      sprvrx sprvrx = new sprvrx();
      Iterator iterator = this.spr_u2512__u250C_/* $VF was: spr┒┌ */().iterator();

      while (iterator.hasNext()) {
         sprhq sprhq;
         if ((sprhq = (sprhq)iterator.next()) instanceof sprelo) {
            sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */((sprelo)sprhq);
         }
      }

      return sprvrx;
   }
}
