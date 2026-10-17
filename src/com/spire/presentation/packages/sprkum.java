package com.spire.presentation.packages;

public class sprkum extends sprqqe implements sprlm {
   private sprco spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
   }

   public sprco spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u2031_;
   }

   public static sprkum spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      if (!i) {
         throw new IllegalArgumentException(
            sprusc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "N\u000ecHyOd\u0002}\u0003d\fd\u001ba\u0016-\u001bl\b- \u007f\u0006j\u0006c\u000ey\u0000\u007f&i\nc\u001bd\td\n\u007f \u007f$h\u0016"
            )
         );
      } else {
         return spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm.spr_u2525__u2502_/* $VF was: spr┥│ */());
      }
   }

   public sprkum(spriom spriom) {
      this.spr_u2031_ = new sprycn(false, 1, spriom);
   }

   public sprdsm spr_u2020__u21C6_/* $VF was: spr†⇆ */() {
      return this.spr_u2031_ instanceof sprdsm ? (sprdsm)this.spr_u2031_ : null;
   }

   public sprkum(sprvim sprvim) {
      this.spr_u2031_ = new sprycn(false, 0, sprvim);
   }

   /** @deprecated */
   public sprkum(sproug sproug) {
      this(new sprvim(sproug.spr_u222D__u21C6_/* $VF was: spr∭⇆ */()));
   }

   public sprkum(sprdsm sprdsm) {
      this.spr_u2031_ = sprdsm;
   }

   /** @deprecated */
   public sprkum(sprxgf sprxgf) {
      this.spr_u2031_ = sprxgf;
   }

   public static sprkum spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprkum) {
         return (sprkum)object;
      }

      if (!(object instanceof sprdsm) && !(object instanceof sprszm)) {
         if (object instanceof sprnvm) {
            sprnvm sprnvm;
            if ((sprnvm = com.spire.presentation.packages.sprnvm.spr_u233E__u224B_/* $VF was: spr⌾≋ */(object, 128)).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 0) {
               return new sprkum(sprvim.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false));
            }

            if (sprnvm.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 1) {
               return new sprkum(spriom.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false));
            }
         }

         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006h9g#o+&\u0000t&a&h.r t\u0006b*h;o)o*t\u0000t\u0004c6<o"))
               .append(object.getClass().getName())
               .toString()
         );
      } else {
         return new sprkum(sprdsm.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
      }
   }

   public sprvim spr_u2509__u21A0_/* $VF was: spr┉↠ */() {
      return this.spr_u2031_ instanceof sprnvm && ((sprnvm)this.spr_u2031_).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 0
         ? sprvim.spr_u250B__u222D_/* $VF was: spr┋∭ */((sprnvm)this.spr_u2031_, false)
         : null;
   }

   public spriom spr_u3181__u222B_/* $VF was: sprㆁ∫ */() {
      return this.spr_u2031_ instanceof sprnvm && ((sprnvm)this.spr_u2031_).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 1
         ? spriom.spr_u250B__u222D_/* $VF was: spr┋∭ */((sprnvm)this.spr_u2031_, false)
         : null;
   }
}
