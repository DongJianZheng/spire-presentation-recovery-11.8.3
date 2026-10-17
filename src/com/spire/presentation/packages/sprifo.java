package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprifo extends sprrzn {
   @sprtea
   public sprifo spr_u251F__u250F_/* $VF was: spr┟┏ */(sprweo sprweo) {
      this.spr_u224B__u250E_/* $VF was: spr≋┎ */(sprweo);
      return this;
   }

   @sprtea
   public String spr_u2476__u2512_/* $VF was: spr⑶┒ */(String s) {
      sprdz sprdz = this.spr_u3181__u2512_/* $VF was: sprㆁ┒ */();
      Object object = null;

      for (Object __recoveredObject18 : sprdz) { sprweo sprweo = (sprweo)__recoveredObject18;
         if (s.equals(sprweo.spr_u21AE__u2512_/* $VF was: spr↮┒ */())) {
            return sprweo.spr_u2540_/* $VF was: spr╀ */();
         }
      }

      return (String)object;
   }

   @sprtea
   public sprifo spr_u2528__u2512_/* $VF was: spr┨┒ */(String s, String s1) {
      sprweo sprweo = new sprweo(s, s1);
      return this.spr_u251F__u250F_/* $VF was: spr┟┏ */(sprweo);
   }

   @sprtea
   @Override
   public String spr_u2476__u250E_/* $VF was: spr⑶┎ */() {
      return sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("T=_ax.H/T6\u007f:O:H");
   }

   @sprtea
   public sprifo(sprnco sprnco) {
      super(sprnco);
   }

   @sprtea
   public sprifo() {
      super(sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */(">W\u000eV\u0012O9C\tC\u000e"));
   }

   @sprtea
   public sprdz spr_u3181__u2512_/* $VF was: sprㆁ┒ */() {
      sprdz sprdz = this.spr_u21A1__u250E_/* $VF was: spr↡┎ */(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018N(O4V\u001fZ/Z"));
      sprvrx sprvrx = new sprvrx(sprdz.size());
      Object object = null;
      Iterator iterator;
      Iterator iterator1 = iterator = sprdz.iterator();

      while (iterator1.hasNext()) {
         sprnco sprnco = (sprnco)iterator.next();
         object = new sprweo(sprnco);
         iterator1 = iterator;
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);
      }

      return sprvrx;
   }
}
