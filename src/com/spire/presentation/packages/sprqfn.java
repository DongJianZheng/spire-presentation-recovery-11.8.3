package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Map;

public class sprqfn extends sprqqe {
   private sprqfn(sprktm value) {
      this.spr_u2026_ = value;
   }

   public static final sprqfn spr_u2019_ = new sprqfn(new sprktm(7L));
   public static final sprqfn spr_u00B6_ = new sprqfn(new sprktm(0L));
   public static final sprqfn spr_u201C_ = new sprqfn(new sprktm(2L));
   public static final sprqfn spr_u2018_ = new sprqfn(new sprktm(3L));
   public static final sprqfn spr_u2020_ = new sprqfn(new sprktm(6L));
   private final sprktm spr_u2026_;
   private static Map spr_u203C_ = new HashMap();
   public static final sprqfn spr_u201D_ = new sprqfn(new sprktm(5L));
   public static final sprqfn spr_u2031_ = new sprqfn(new sprktm(4L));

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2026_;
   }

   public static sprqfn spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprqfn) {
         return (sprqfn)object;
      }

      if (object != null) {
         sprqfn sprqfn;
         if ((sprqfn = (sprqfn)spr_u203C_.get(sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(object))) != null) {
            return sprqfn;
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("gKyK}R|\u0005}Gx@qQ2L|\u0005u@fl|VfD|Fw\r;\u001f2"))
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      } else {
         return null;
      }
   }

   static {
      spr_u203C_.put(spr_u00B6_.spr_u2026_, spr_u00B6_);
      spr_u203C_.put(spr_u201C_.spr_u2026_, spr_u201C_);
      spr_u203C_.put(spr_u2018_.spr_u2026_, spr_u2018_);
      spr_u203C_.put(spr_u2031_.spr_u2026_, spr_u2031_);
      spr_u203C_.put(spr_u201D_.spr_u2026_, spr_u201D_);
      spr_u203C_.put(spr_u2020_.spr_u2026_, spr_u2020_);
      spr_u203C_.put(spr_u2019_.spr_u2026_, spr_u2019_);
   }
}
