package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprhdo extends sprrzn {
   @sprtea
   public sprhdo() {
      super(sprhml.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u0017\u000e\u0017\u001a\u0017\u0006\u0011\r\u0001"));
   }

   @sprtea
   public sprdz spr_u2545__u2506_/* $VF was: spr╅┆ */() {
      sprdz sprdz = this.spr_u21A1__u250E_/* $VF was: spr↡┎ */(sprfmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\\I\\]\\AZJ"));
      sprvrx sprvrx = new sprvrx(sprdz.size());
      Object object = null;
      Iterator iterator;
      Iterator iterator1 = iterator = sprdz.iterator();

      while (iterator1.hasNext()) {
         sprnco sprnco = (sprnco)iterator.next();
         object = new sprcdo(sprnco);
         iterator1 = iterator;
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);
      }

      return sprvrx;
   }

   @sprtea
   public String spr_u2447__u250F_/* $VF was: spr⑇┏ */() {
      return this.spr_u215F__u2511_/* $VF was: spr⅟┑ */(sprhml.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0000\u0017\u000b\u0019%\u0017\u001c\u001a\u0007\u0016"));
   }

   @sprtea
   public boolean spr_u2247__u250F_/* $VF was: spr≇┏ */(String s) {
      if (!sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0) {
         for (Object __recoveredObject38 : this.spr_u2545__u2506_/* $VF was: spr╅┆ */()) { sprcdo sprcdo = (sprcdo)__recoveredObject38;
            if (s.equals(sprcdo.spr_u2530__u2512_/* $VF was: spr┰┒ */().spr_u2587__u2512_/* $VF was: spr▇┒ */())) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @sprtea
   public sprhdo spr_u25D0__u2512_/* $VF was: spr◐┒ */(String s) {
      if (!sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0) {
         this.spr_u258E__u2511_/* $VF was: spr▎┑ */(sprhml.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0000\u0017\u000b\u0019%\u0017\u001c\u001a\u0007\u0016"), s);
         return this;
      } else {
         this.spr_u2544__u250E_/* $VF was: spr╄┎ */(sprfmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("lQJZDtJMGVK"));
         return this;
      }
   }

   @sprtea
   public sprhdo spr_u2581__u2512_/* $VF was: spr▁┒ */(sprcdo sprcdo) {
      if (sprcdo == null) {
         return this;
      }

      this.spr_u224B__u250E_/* $VF was: spr≋┎ */(sprcdo);
      return this;
   }

   @sprtea
   public sprhdo(sprnco sprnco) {
      super(sprnco);
   }
}
