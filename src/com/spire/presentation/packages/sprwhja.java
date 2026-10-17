package com.spire.presentation.packages;

import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.font.FontRenderContext;
import java.awt.font.TextLayout;
import java.awt.geom.AffineTransform;

public final class sprwhja {
   public float spr_u2026_;
   public sprteja spr_u203C_;
   public TextLayout spr_u201D_;
   public TextLayout spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 3 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int i2 = 5 << 3 ^ 2;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public float spr_u2590__u232C__uFEFF__u2014_/* $VF was: spr▐⌬﻿— */() {
      return this.spr_u203C_.spr_u2018__u232E__uFEFF__u2014_/* $VF was: spr‘⌮﻿— */(this.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) - this.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
   }

   public float spr_u00A9__u232D__uFEFF__u2014_/* $VF was: spr©⌭﻿— */() {
      if (!this.spr_u203C_.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2533__u00A7_/* $VF was: spr┳§ */()) {
         return this.spr_u201D__u232E__uFEFF__u2014_/* $VF was: spr”⌮﻿— */() + this.spr_u252F__u00AC_/* $VF was: spr┯¬ */();
      }

      float f;
      if (sprpaia.spr_u2517__u222B__uFEFF__u2014_/* $VF was: spr┗∫﻿— */(f = this.spr_u203C_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())) {
         f = 0.0F;
      }

      switch (this.spr_u203C_.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2526__u00AC_/* $VF was: spr┦¬ */()) {
         case 1:

            return (f - this.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) / 2.0F;
         case 2:
            return f - this.spr_u2031_.getVisibleAdvance() - this.spr_u2556__u232D__uFEFF__u2014_/* $VF was: spr╖⌭﻿— */();
         default:
            return this.spr_u215E__u232C__uFEFF__u2014_/* $VF was: spr⅞⌬﻿— */();
      }
   }

   public float spr_u3020__u232D__uFEFF__u2014_/* $VF was: spr〠⌭﻿— */() {
      return this.spr_u215E__u232C__uFEFF__u2014_/* $VF was: spr⅞⌬﻿— */() + this.spr_u2556__u232D__uFEFF__u2014_/* $VF was: spr╖⌭﻿— */();
   }

   public float spr_u258F__u00AC_/* $VF was: spr▏¬ */() {
      return this.spr_u2031_.getDescent();
   }

   public float spr_u215E__u232C__uFEFF__u2014_/* $VF was: spr⅞⌬﻿— */() {
      return this.spr_u203C_.spr_u2578__u232D__uFEFF__u2014_/* $VF was: spr╸⌭﻿— */(this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
   }

   public TextLayout spr_u21A0__u00AC_/* $VF was: spr↠¬ */() {
      return this.spr_u2031_;
   }

   public sprwhja(TextLayout textlayout, TextLayout textlayout1, sprteja sprteja, float f) {
      this.spr_u2031_ = textlayout;
      this.spr_u201D_ = textlayout1;
      this.spr_u203C_ = sprteja;
      this.spr_u2026_ = f;
   }

   public float spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      if (this.spr_u203C_.spr_u2523__u232D__uFEFF__u2014_/* $VF was: spr┣⌭﻿— */()) {
         return this.spr_u00A7__u232E__uFEFF__u2014_/* $VF was: spr§⌮﻿— */();
      } else {
         return this.spr_u203C_.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2507__u2514_/* $VF was: spr┇└ */()
               && !(
                  this.spr_u203C_.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2529__u232B__uFEFF__u2014_/* $VF was: spr┩⌫﻿— */()
                     ^ this.spr_u203C_.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2526__u00AC_/* $VF was: spr┦¬ */() == 2
               )
            ? this.spr_u2031_.getAdvance()
            : this.spr_u2031_.getVisibleAdvance();
      }
   }

   public float spr_u252F__u00AC_/* $VF was: spr┯¬ */() {
      return this.spr_u203C_.spr_u2523__u232D__uFEFF__u2014_/* $VF was: spr┣⌭﻿— */() ? this.spr_u201D_.getAscent() : this.spr_u2031_.getAscent();
   }

   public float spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u252F__u00AC_/* $VF was: spr┯¬ */() + this.spr_u258F__u00AC_/* $VF was: spr▏¬ */() + this.spr_u257E__u252C_/* $VF was: spr╾┬ */();
   }

   public Shape spr_u21C7__u232E__uFEFF__u2014_/* $VF was: spr⇇⌮﻿— */(float f, float f1, sprklja sprklja) {
      AffineTransform affinetransform = (AffineTransform)this.spr_u203C_.spr_u203B__u2122_/* $VF was: spr※™ */().clone();
      AffineTransform affinetransform1;
      if (this.spr_u203C_.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2533__u00A7_/* $VF was: spr┳§ */()) {
         affinetransform1 = affinetransform;
         affinetransform.translate(f1 + this.spr_u00A9__u232D__uFEFF__u2014_/* $VF was: spr©⌭﻿— */(), -(f + this.spr_u2508__u232D__uFEFF__u2014_/* $VF was: spr┈⌭﻿— */()));
      } else {
         affinetransform1 = affinetransform;
         affinetransform.translate(f + this.spr_u2508__u232D__uFEFF__u2014_/* $VF was: spr┈⌭﻿— */(), f1 + this.spr_u00A9__u232D__uFEFF__u2014_/* $VF was: spr©⌭﻿— */());
      }

      affinetransform1.shear(-0.17, 0.0);
      FontRenderContext fontrendercontext = new FontRenderContext(null, true, true);
      sprklja = new sprklja(
         sprklja.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(),
         sprklja.spr_u252F__u2013_/* $VF was: spr┯– */(),
         sprklja.spr_u2156__u00AE_/* $VF was: spr⅖® */(),
         sprklja.spr_u252B__u00A7__uFEFF__u2014_/* $VF was: spr┫§﻿— */()
      );
      return new TextLayout(this.spr_u2026__u232D__uFEFF__u2014_/* $VF was: spr…⌭﻿— */(), sprklja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */(), fontrendercontext).getOutline(affinetransform);
   }

   public String spr_u21A0__u232E__uFEFF__u2014_/* $VF was: spr↠⌮﻿— */() {
      return new StringBuilder()
         .insert(0, sprmwd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011j3f\u0011b$l(w`x}m<w4u8>u"))
         .append(Math.round(this.spr_u2508__u232D__uFEFF__u2014_/* $VF was: spr┈⌭﻿— */() * 100.0F) / 100.0)
         .append(",")
         .append(Math.round(this.spr_u00A9__u232D__uFEFF__u2014_/* $VF was: spr©⌭﻿— */() * 100.0F) / 100.0)
         .append(sprghb.spr_u2156__u201C_/* $VF was: spr⅖“ */("*_#"))
         .append(sprmwd.spr_u2156__u201C_/* $VF was: spr⅖“ */("trk`"))
         .append(Math.round(this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 100.0F) / 100.0)
         .append("/")
         .append(Math.round(this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 100.0F) / 100.0)
         .append(sprghb.spr_u2156__u201C_/* $VF was: spr⅖“ */("_#"))
         .append(sprmwd.spr_u2156__u201C_/* $VF was: spr⅖“ */("o8b9j3d`"))
         .append(Math.round(this.spr_u257E__u252C_/* $VF was: spr╾┬ */() * 100.0F) / 100.0)
         .append(sprghb.spr_u2156__u201C_/* $VF was: spr⅖“ */("/Sb\u0000`\u0016m\u0007,\u0017f\u0000`\u0016m\u0007>"))
         .append(Math.round(this.spr_u252F__u00AC_/* $VF was: spr┯¬ */() * 100.0F) / 100.0)
         .append("/")
         .append(Math.round(this.spr_u258F__u00AC_/* $VF was: spr▏¬ */() * 100.0F) / 100.0)
         .append(sprmwd.spr_u2156__u201C_/* $VF was: spr⅖“ */("/}"))
         .append(sprghb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004s\u0012g\\k\u0003b\u0017>"))
         .append(Math.round(this.spr_u3020__u232D__uFEFF__u2014_/* $VF was: spr〠⌭﻿— */() * 100.0F) / 100.0)
         .append("/")
         .append(Math.round(this.spr_u2502__u232D__uFEFF__u2014_/* $VF was: spr│⌭﻿— */() * 100.0F) / 100.0)
         .append(sprmwd.spr_u2156__u201C_/* $VF was: spr⅖“ */("/}"))
         .append(sprghb.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0016b\u0000v\u0001f$j\u0017w\u001b>"))
         .append(Math.round(this.spr_uFE34__u232D__uFEFF__u2014_/* $VF was: spr︴⌭﻿— */() * 100.0F) / 100.0)
         .append(sprmwd.spr_u2156__u201C_/* $VF was: spr⅖“ */("/}b>`(n\u0015f4d5w`"))
         .append(Math.round(this.spr_u201D__u232E__uFEFF__u2014_/* $VF was: spr”⌮﻿— */() * 100.0F) / 100.0)
         .append("}")
         .toString();
   }

   public float spr_u201D__u232E__uFEFF__u2014_/* $VF was: spr”⌮﻿— */() {
      return this.spr_u2026_;
   }

   public void spr_u253D__u232D__uFEFF__u2014_/* $VF was: spr┽⌭﻿— */(Graphics2D graphics2d, float f, float f1) {
      if (this.spr_u203C_.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2533__u00A7_/* $VF was: spr┳§ */()) {
         this.spr_u2031_
            .draw(
               graphics2d,
               f1
                  + (
                     this.spr_u203C_.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2155__u232C__uFEFF__u2014_/* $VF was: spr⅕⌬﻿— */()
                        ? -this.spr_u00A9__u232D__uFEFF__u2014_/* $VF was: spr©⌭﻿— */()
                        : this.spr_u00A9__u232D__uFEFF__u2014_/* $VF was: spr©⌭﻿— */()
                  ),
               -(f + this.spr_u2508__u232D__uFEFF__u2014_/* $VF was: spr┈⌭﻿— */())
            );
      } else {
         this.spr_u2031_.draw(graphics2d, f + this.spr_u2508__u232D__uFEFF__u2014_/* $VF was: spr┈⌭﻿— */(), f1 + this.spr_u00A9__u232D__uFEFF__u2014_/* $VF was: spr©⌭﻿— */());
      }
   }

   public float spr_u2556__u232D__uFEFF__u2014_/* $VF was: spr╖⌭﻿— */() {
      return this.spr_u203C_.spr_u2503__u232D__uFEFF__u2014_/* $VF was: spr┃⌭﻿— */(this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
   }

   public String spr_u2026__u232D__uFEFF__u2014_/* $VF was: spr…⌭﻿— */() {
      return this.spr_u203C_.spr_u2122_;
   }

   public float spr_u257E__u252C_/* $VF was: spr╾┬ */() {
      return this.spr_u2031_.getLeading();
   }

   public float spr_u2508__u232D__uFEFF__u2014_/* $VF was: spr┈⌭﻿— */() {
      float f;
      if (sprpaia.spr_u2517__u222B__uFEFF__u2014_/* $VF was: spr┗∫﻿— */(f = this.spr_u203C_.spr_u222B__u00AC_/* $VF was: spr∫¬ */())) {
         f = 0.0F;
      }

      if (this.spr_u203C_.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2533__u00A7_/* $VF was: spr┳§ */()) {
         return this.spr_u203C_.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2529__u232B__uFEFF__u2014_/* $VF was: spr┩⌫﻿— */()
            ? f - this.spr_u201D__u232E__uFEFF__u2014_/* $VF was: spr”⌮﻿— */() - this.spr_u252F__u00AC_/* $VF was: spr┯¬ */()
            : this.spr_u201D__u232E__uFEFF__u2014_/* $VF was: spr”⌮﻿— */() + this.spr_u257E__u252C_/* $VF was: spr╾┬ */() + this.spr_u258F__u00AC_/* $VF was: spr▏¬ */();
      }

      switch (this.spr_u203C_.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2526__u00AC_/* $VF was: spr┦¬ */()) {
         case 1:

            return (f - this.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) / 2.0F;
         case 2:
            if (this.spr_u203C_.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2529__u232B__uFEFF__u2014_/* $VF was: spr┩⌫﻿— */()) {
               return this.spr_u2556__u232D__uFEFF__u2014_/* $VF was: spr╖⌭﻿— */();
            }

            return f - this.spr_u2031_.getVisibleAdvance() - this.spr_u215E__u232C__uFEFF__u2014_/* $VF was: spr⅞⌬﻿— */();
         default:
            if (this.spr_u203C_.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2529__u232B__uFEFF__u2014_/* $VF was: spr┩⌫﻿— */()) {
               return f - this.spr_u2031_.getVisibleAdvance() - this.spr_u215E__u232C__uFEFF__u2014_/* $VF was: spr⅞⌬﻿— */();
            } else {
               return this.spr_u203C_.spr_u25A1__u232C__uFEFF__u2014_/* $VF was: spr□⌬﻿— */() ? 0.0F : this.spr_u215E__u232C__uFEFF__u2014_/* $VF was: spr⅞⌬﻿— */();
            }
      }
   }

   public int spr_u25A4__u232C__uFEFF__u2014_/* $VF was: spr▤⌬﻿— */() {
      return this.spr_u2031_.getCharacterCount();
   }

   public float spr_uFE34__u232D__uFEFF__u2014_/* $VF was: spr︴⌭﻿— */() {
      return this.spr_u203C_.spr_u2018__u232E__uFEFF__u2014_/* $VF was: spr‘⌮﻿— */(this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
   }

   public float spr_u2502__u232D__uFEFF__u2014_/* $VF was: spr│⌭﻿— */() {
      return this.spr_u203C_.spr_uFE3C__u232E__uFEFF__u2014_/* $VF was: spr︼⌮﻿— */(this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) - this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   public Shape spr_u258B__u232D__uFEFF__u2014_/* $VF was: spr▋⌭﻿— */(float f, float f1) {
      AffineTransform affinetransform = (AffineTransform)this.spr_u203C_.spr_u203B__u2122_/* $VF was: spr※™ */().clone();
      sprwhja sprwhja;
      if (this.spr_u203C_.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2533__u00A7_/* $VF was: spr┳§ */()) {
         sprwhja = this;
         affinetransform.translate(f1 + this.spr_u00A9__u232D__uFEFF__u2014_/* $VF was: spr©⌭﻿— */(), -(f + this.spr_u2508__u232D__uFEFF__u2014_/* $VF was: spr┈⌭﻿— */()));
      } else {
         affinetransform.translate(f + this.spr_u2508__u232D__uFEFF__u2014_/* $VF was: spr┈⌭﻿— */(), f1 + this.spr_u00A9__u232D__uFEFF__u2014_/* $VF was: spr©⌭﻿— */());
         sprwhja = this;
      }

      return sprwhja.spr_u2031_.getOutline(affinetransform);
   }

   private float spr_u00A7__u232E__uFEFF__u2014_() {
      com.spire.presentation.packages.sprteja recoveredValue0 = this.spr_u203C_;
      com.spire.presentation.packages.sprvjja recoveredValue1 = ((com.spire.presentation.packages.sprteja)(recoveredValue0)).spr_u2440__u00AC_();
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprvjja)(recoveredValue1)).spr_u2507__u2514_();
      if ((recoveredValue2 ? 1 : 0) == 0) {
         java.awt.font.TextLayout recoveredValue3 = this.spr_u201D_;
         float recoveredValue4 = ((java.awt.font.TextLayout)(recoveredValue3)).getVisibleAdvance();
         return (float)(recoveredValue4);
      } else {
         com.spire.presentation.packages.sprteja recoveredValue5 = this.spr_u203C_;
         com.spire.presentation.packages.sprvjja recoveredValue6 = ((com.spire.presentation.packages.sprteja)(recoveredValue5)).spr_u2440__u00AC_();
         boolean recoveredValue7 = ((com.spire.presentation.packages.sprvjja)(recoveredValue6)).spr_u2529__u232B__uFEFF__u2014_();
         com.spire.presentation.packages.sprteja recoveredValue8 = this.spr_u203C_;
         com.spire.presentation.packages.sprvjja recoveredValue9 = ((com.spire.presentation.packages.sprteja)(recoveredValue8)).spr_u2440__u00AC_();
         int recoveredValue10 = ((com.spire.presentation.packages.sprvjja)(recoveredValue9)).spr_u2526__u00AC_();
         if (recoveredValue10 != 2) {
            int recoveredValue11 = ((recoveredValue7 ? 1 : 0) ^ 0);
            if (recoveredValue11 != 0) {
               java.awt.font.TextLayout recoveredValue12 = this.spr_u201D_;
               float recoveredValue13 = ((java.awt.font.TextLayout)(recoveredValue12)).getVisibleAdvance();
               return (float)(recoveredValue13);
            } else {
               java.awt.font.TextLayout recoveredValue14 = this.spr_u201D_;
               float recoveredValue15 = ((java.awt.font.TextLayout)(recoveredValue14)).getAdvance();
               return (float)(recoveredValue15);
            }
         } else {
            int recoveredValue16 = ((recoveredValue7 ? 1 : 0) ^ 1);
            if (recoveredValue16 != 0) {
               java.awt.font.TextLayout recoveredValue17 = this.spr_u201D_;
               float recoveredValue18 = ((java.awt.font.TextLayout)(recoveredValue17)).getVisibleAdvance();
               return (float)(recoveredValue18);
            } else {
               java.awt.font.TextLayout recoveredValue19 = this.spr_u201D_;
               float recoveredValue20 = ((java.awt.font.TextLayout)(recoveredValue19)).getAdvance();
               return (float)(recoveredValue20);
            }
         }
      }
   }
}
