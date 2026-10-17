package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprrzn extends sprnco {
   @sprtea
   @Override
   public sprdz spr_u222C__u250E_/* $VF was: spr∬┎ */(String s) {
      return this.spr_u222C__u250E_/* $VF was: spr∬┎ */(s);
   }

   @sprtea
   public sprrzn spr_u2506__u250E_/* $VF was: spr┆┎ */(long i) {
      return this.spr_u203C__u2512_/* $VF was: spr‼┒ */(new sprkjo(i));
   }

   @sprtea
   public sprrzn spr_u203C__u2512_/* $VF was: spr‼┒ */(sprkjo sprkjo) {
      this.spr_u258E__u2511_/* $VF was: spr▎┑ */("ID", sprkjo.toString());
      return this;
   }

   @sprtea
   public sprkjo spr_u25A4__u250E_/* $VF was: spr▤┎ */() {
      return sprkjo.spr_u2544__u201C_/* $VF was: spr╄“ */(this.spr_u215F__u2511_/* $VF was: spr⅟┑ */("ID"));
   }

   @sprtea
   public sprrzn spr_u25A9__u250E_/* $VF was: spr▩┎ */() {
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2543__u2031_/* $VF was: spr╃‱ */().iterator();

      while (iterator1.hasNext()) {
         sprnco sprnco = (sprnco)iterator.next();
         iterator1 = iterator;
         this.spr_u3180__u250E_/* $VF was: sprㆀ┎ */(sprnco);
      }

      return this;
   }

   @sprtea
   public sprrzn spr_u2525__u250E_/* $VF was: spr┥┎ */(sprnco sprnco) {
      if (sprnco == null) {
         return this;
      }

      sprdz sprdz;
      if ((sprdz = this.spr_u2444__u250E_/* $VF was: spr⑄┎ */(sprnco.spr_uFE3C__u2512_/* $VF was: spr︼┒ */())) != null && sprdz.size() > 0) {
         Iterator iterator;
         Iterator iterator1 = iterator = sprdz.iterator();

         while (iterator1.hasNext()) {
            sprnco sprncox = (sprnco)iterator.next();
            iterator1 = iterator;
            this.spr_u3180__u250E_/* $VF was: sprㆀ┎ */(sprncox);
         }
      }

      this.spr_u224B__u250E_/* $VF was: spr≋┎ */(sprnco);
      return this;
   }

   @sprtea
   public static sprrzn spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      return new sprrzn(s);
   }

   @sprtea
   public sprrzn(String s) {
      super(s, sprxmo.spr_u2020_);
   }

   @sprtea
   @Override
   public String spr_u2476__u250E_/* $VF was: spr⑶┎ */() {
      return this.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
   }

   @sprtea
   @Override
   public sprdz spr_u21A1__u250E_/* $VF was: spr↡┎ */(String s) {
      return super.spr_u21A1__u250E_/* $VF was: spr↡┎ */(s);
   }

   @sprtea
   @Override
   public boolean spr_u2544__u250E_/* $VF was: spr╄┎ */(String s) {
      return super.spr_u2544__u250E_/* $VF was: spr╄┎ */(s);
   }

   @sprtea
   @Override
   public sprnco spr_u2022__u250E_/* $VF was: spr•┎ */(String s) {
      return super.spr_u2022__u250E_/* $VF was: spr•┎ */(s);
   }

   @sprtea
   public sprrzn(sprnco sprnco) {
      super(sprnco);
   }

   @sprtea
   public String spr_u215E__u2511_/* $VF was: spr⅞┑ */(String s) {
      sprnco sprnco;
      return (sprnco = this.spr_u2022__u250E_/* $VF was: spr•┎ */(s)) == null ? null : sprnco.spr_u2523__u00AC_/* $VF was: spr┣¬ */();
   }

   @sprtea
   public sprdz spr_u257E__u250E_/* $VF was: spr╾┎ */(String... astring) {
      sprvrx sprvrx = new sprvrx();
      if (astring == null) {
         return null;
      }

      String[] astring1 = astring;
      int i = astring.length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         String s;
         if (!sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s = astring1[j], null) && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0) {
            Iterator iterator;
            Iterator iterator1 = iterator = this.spr_u21A1__u250E_/* $VF was: spr↡┎ */(s).iterator();

            while (iterator1.hasNext()) {
               sprnco sprnco;
               if ((sprnco = (sprnco)iterator.next()) == null) {
                  iterator1 = iterator;
               } else {
                  this.spr_u2508__u250E_/* $VF was: spr┈┎ */(sprnco.spr_u201D_);
                  sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprnco);
                  iterator1 = iterator;
               }
            }
         }
      }

      return sprvrx;
   }

   @sprtea
   public sprrzn spr_u232D__u250E_/* $VF was: spr⌭┎ */(String s) {
      this.spr_u25A2__u2511_/* $VF was: spr▢┑ */(new sprsjo(s, sprxmo.spr_u2020_));
      return this;
   }

   @sprtea
   public sprrzn spr_u258C__u250E_/* $VF was: spr▌┎ */(String s, Object object) {
      if (object == null) {
         String[] astring = new String[1];
         boolean flag = true;
         astring[0] = s;
         this.spr_u257E__u250E_/* $VF was: spr╾┎ */(astring);
         return this;
      }

      sprnco sprnco;
      if ((sprnco = this.spr_u2022__u250E_/* $VF was: spr•┎ */(s)) == null) {
         return this.spr_u2122__u250E_/* $VF was: spr™┎ */(s, object);
      }

      sprnco.spr_u2511__u00A7_/* $VF was: spr┑§ */(object.toString());
      return this;
   }

   @sprtea
   public sprrzn spr_u2122__u250E_/* $VF was: spr™┎ */(String s, Object object) {
      spreio spreio = new spreio(s, object);
      this.spr_u215F__u250E_/* $VF was: spr⅟┎ */(this.spr_u201D_.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2026__u253B_/* $VF was: spr…┻ */(spreio.spr_u201D_, true));
      return this;
   }
}
