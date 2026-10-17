package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprxyn extends sprrzn {
   @sprtea
   public sprdz spr_u232D__u250F_/* $VF was: spr⌭┏ */() {
      sprdz sprdz = this.spr_u21A1__u250E_/* $VF was: spr↡┎ */(sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */(".V\u0004J"));
      sprvrx sprvrx = new sprvrx(sprdz.size());
      Object object = null;
      Iterator iterator;
      Iterator iterator1 = iterator = sprdz.iterator();

      while (iterator1.hasNext()) {
         sprnco sprnco = (sprnco)iterator.next();
         object = new sprmyn(sprnco);
         iterator1 = iterator;
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);
      }

      return sprvrx;
   }

   @sprtea
   public sprxyn(sprmyn sprmyn) {
      this();
      this.spr_u233B__u2512_/* $VF was: spr⌻┒ */(sprmyn);
   }

   @sprtea
   public sprxyn spr_u233B__u2512_/* $VF was: spr⌻┒ */(sprmyn sprmyn) {
      if (sprmyn == null) {
         return this;
      }

      this.spr_u224B__u250E_/* $VF was: spr≋┎ */(sprmyn);
      return this;
   }

   @sprtea
   public sprxyn(sprnco sprnco) {
      super(sprnco);
   }

   @sprtea
   public sprxyn() {
      super(sprhyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("F(l4v"));
   }

   @sprtea
   public sprxyn spr_u2556__u2512_/* $VF was: spr╖┒ */(Boolean obool) {
      if (obool == null) {
         this.spr_u2544__u250E_/* $VF was: spr╄┎ */(sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u001f[\u0003I+V\f]"));
         return this;
      } else {
         this.spr_u258E__u2511_/* $VF was: spr▎┑ */(sprhyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q6d*v\u0002i%b"), obool.toString().toLowerCase());
         return this;
      }
   }

   @sprtea
   public Boolean spr_u250E__u2512_/* $VF was: spr┎┒ */() {
      String s;
      return !sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s = this.spr_u215F__u2511_/* $VF was: spr⅟┑ */(sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u001f[\u0003I+V\f]")), null)
            && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0
         ? Boolean.parseBoolean(s)
         : true;
   }
}
