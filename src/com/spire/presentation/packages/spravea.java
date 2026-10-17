package com.spire.presentation.packages;

public abstract class spravea extends sprxpea {
   @Override
   public final long spr_u2557__u2514_/* $VF was: spr╗└ */() {
      long i;
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
            i = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
               spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2109__u2589_/* $VF was: spr℉▉ */(), 10)
                  * spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2593__u00AC_/* $VF was: spr▓¬ */(), 10),
               10
            ),
            10
         )
         <= 4L) {
         i = 0L;
      }

      return i;
   }

   public abstract void spr_u2157__u2122__uFEFF__u2014_/* $VF was: spr⅗™﻿— */(sprbsea sprbsea);

   public spravea(int i) {
      super(i);
   }

   public abstract sprvvja spr_u2508__u2122__uFEFF__u2014_/* $VF was: spr┈™﻿— */();

   public abstract long spr_u2109__u2589_/* $VF was: spr℉▉ */();

   @Override
   public final long spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      long i = 0L;
      if (this.spr_u2508__u2122__uFEFF__u2014_/* $VF was: spr┈™﻿— */() != null) {
         i = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2508__u2122__uFEFF__u2014_/* $VF was: spr┈™﻿— */().spr_u2031__u2013_/* $VF was: spr‱– */(), 9);
      }

      return i;
   }

   @Override
   public final void spr_u224B__u2122__uFEFF__u2014_/* $VF was: spr≋™﻿— */(sprbsea sprbsea, long i) {
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2557__u2514_/* $VF was: spr╗└ */(), 10) > 0L) {
         sprbsea.spr_u2553__u2122__uFEFF__u2014_/* $VF was: spr╓™﻿— */(i);
      } else if (this.spr_u2508__u2122__uFEFF__u2014_/* $VF was: spr┈™﻿— */() == null) {
         sprbsea.spr_u2500__u2122__uFEFF__u2014_/* $VF was: spr─™﻿— */(0);
      } else {
         this.spr_u2157__u2122__uFEFF__u2014_/* $VF was: spr⅗™﻿— */(sprbsea);
      }
   }
}
