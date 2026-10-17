package com.spire.presentation.packages;

import java.awt.Paint;
import java.awt.PaintContext;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.ColorModel;

public abstract class spricja implements sprkq, sprxt, Paint, Cloneable {
   public boolean spr_u201D_;
   private sprfqja spr_u2031_ = new sprfqja();

   public void spr_u2476__u232D__uFEFF__u2014_/* $VF was: spr⑶⌭﻿— */(float f, float f1) {
      this.spr_u2594__u232D__uFEFF__u2014_/* $VF was: spr▔⌭﻿— */(f, f1, 0);
   }

   public void spr_u2583__u232D__uFEFF__u2014_/* $VF was: spr▃⌭﻿— */(float f, int i) {
      this.spr_u2031_.spr_u2327__u2520_/* $VF was: spr⌧┠ */(f, i);
   }

   public void spr_u2541__u232D__uFEFF__u2014_/* $VF was: spr╁⌭﻿— */(float f, float f1, int i) {
      this.spr_u2031_.spr_u2444__u2520_/* $VF was: spr⑄┠ */(f, f1, i);
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   @Override
   public PaintContext createContext(
      ColorModel colormodel, Rectangle rectangle, Rectangle2D rectangle2d, AffineTransform affinetransform, RenderingHints renderinghints
   ) {
      return this.spr_u2013__u232D__uFEFF__u2014_/* $VF was: spr–⌭﻿— */(colormodel, rectangle, rectangle2d, affinetransform, renderinghints);
   }

   public abstract Paint spr_u21A0__u00AC_/* $VF was: spr↠¬ */();

   @Override
   public int getTransparency() {
      return this.spr_u2580__u222E__uFEFF__u2014_/* $VF was: spr▀∮﻿— */() ? 1 : this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().getTransparency();
   }

   public spricja() {
      this.spr_u201D_ = false;
   }

   public void spr_u253F__u232D__uFEFF__u2014_/* $VF was: spr┿⌭﻿— */(sprfqja sprfqja) {
      if (sprfqja == null) {
         throw new sprkyja(sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("@YzMs\u0018uYxVyL6Zs\u0018xMzT"));
      }

      if (!sprfqja.spr_uFE3B__u25A4_/* $VF was: spr︻▤ */()) {
         throw new sprquha(sprcno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003_9K0\u001e<MuP:JuH4R<Z"));
      }

      sprfqja.spr_u2583__u233B__uFEFF__u2014_/* $VF was: spr▃⌻﻿— */(this.spr_u2031_);
   }

   public void spr_u2120__u232C__uFEFF__u2014_/* $VF was: spr℠⌬﻿— */(sprfqja sprfqja) {
      this.spr_u232E__u232D__uFEFF__u2014_/* $VF was: spr⌮⌭﻿— */(sprfqja, 1);
   }

   public boolean spr_u2580__u222E__uFEFF__u2014_/* $VF was: spr▀∮﻿— */() {
      return this.spr_u201D_;
   }

   public void spr_u232E__u232D__uFEFF__u2014_/* $VF was: spr⌮⌭﻿— */(sprfqja sprfqja, int i) {
      if (sprfqja == null) {
         throw new sprkyja(sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("@YzMs\u0018y^6\u001f{YbJ\u007f@1\u0018uYxVyL6Zs\u0018xMzT"));
      }

      if (!sprfqja.spr_uFE3B__u25A4_/* $VF was: spr︻▤ */()) {
         throw new sprquha(sprcno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003_9K0\u001e:Xu\u00198_!L<Fr\u001e<MuW;H4R<Z"));
      }

      sprfqja sprfqjax = sprfqja.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      if (i == 1) {
         sprfqjax.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().concatenate(this.spr_u2031_.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
         this.spr_u2031_.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().setTransform(sprfqjax.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
      } else {
         this.spr_u2031_.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().concatenate(sprfqjax.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
      }
   }

   @Override
   public void dispose() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   @Override
   public abstract Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();

   public void spr_u2580__u232D__uFEFF__u2014_/* $VF was: spr▀⌭﻿— */(float f) {
      this.spr_u2583__u232D__uFEFF__u2014_/* $VF was: spr▃⌭﻿— */(f, 0);
   }

   public void spr_u251F__u232D__uFEFF__u2014_/* $VF was: spr┟⌭﻿— */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
   }

   public spricja spr_u322D__u20DF__u232D__uFEFF__u2014_/* $VF was: spr㈭⃟⌭﻿— */() {
      spricja spricja = (spricja)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
      spricja.spr_u2031_ = this.spr_u2031_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      return spricja;
   }

   public void spr_u2539__u232D__uFEFF__u2014_/* $VF was: spr┹⌭﻿— */(float f, float f1) {
      this.spr_u2541__u232D__uFEFF__u2014_/* $VF was: spr╁⌭﻿— */(f, f1, 0);
   }

   public void spr_u2594__u232D__uFEFF__u2014_/* $VF was: spr▔⌭﻿— */(float f, float f1, int i) {
      this.spr_u2031_.spr_u2545__u2527_/* $VF was: spr╅┧ */(f, f1, i);
   }

   public PaintContext spr_u2013__u232D__uFEFF__u2014_/* $VF was: spr–⌭﻿— */(
      ColorModel colormodel, Rectangle rectangle, Rectangle2D rectangle2d, AffineTransform affinetransform, RenderingHints renderinghints
   ) {
      if (this.spr_u25A4__u2518_/* $VF was: spr▤┘ */().spr_uFE3B__u25A4_/* $VF was: spr︻▤ */()) {
         sprfqja.spr_u3028__u233B__uFEFF__u2014_/* $VF was: spr〨⌻﻿— */(affinetransform, this.spr_u2031_.spr_u21A0__u00AC_/* $VF was: spr↠¬ */(), 1);
      }

      if (this instanceof sprmrja) {
         sprgmja sprgmja = ((sprmrja)this).spr_u2523__u00A7_/* $VF was: spr┣§ */();
         boolean flag = false;
         return new sprvdja(sprgmja, 0, new sprpeja(0, 0, sprgmja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgmja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()))
            .spr_u21A0__u00AC_/* $VF was: spr↠¬ */()
            .createContext(colormodel, rectangle, rectangle2d, affinetransform, renderinghints);
      } else {
         return this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().createContext(colormodel, rectangle, rectangle2d, affinetransform, renderinghints);
      }
   }

   public void spr_u322C__u20DD__u232D__uFEFF__u2014_/* $VF was: spr㈬⃝⌭﻿— */() {
      this.spr_u201D_ = true;
   }

   public sprfqja spr_u25A4__u2518_/* $VF was: spr▤┘ */() {
      return this.spr_u2031_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
   }
}
