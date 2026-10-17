package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.LineEndType;
import com.spire.presentation.ShapeNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class sprglr {
   private double spr_u2327_;
   private double spr_u232B_;
   private double spr_u2339_;
   private double spr_u21A0_;
   private sprtyo<sprqrr, Double> spr_u233B_;
   private LineEndType spr_u224C_;
   private double spr_u232D_;
   private double spr_u222E_;
   private boolean spr_u232C_;
   private double spr_u224B_;
   private double spr_uFE34_;
   private double spr_u2042_ = Double.NaN;
   private double spr_u2030_;
   private double spr_uFE3C_;
   private boolean spr_u2023_;
   private ShapeNode spr_u2013_;
   private double spr_uFEFF__u2014_ = Double.NaN;
   private double spr_u00AC_ = Double.NaN;
   private sprwvn spr_uFE3B_;
   private boolean spr_u203B_;
   private int spr_u00A7_;
   private double spr_u2046_;
   private sprglr spr_u2122_;
   private boolean spr_u2021_;
   private double spr_u2022_ = Double.NaN;
   private double spr_u00AE_;
   private sprhor spr_u00A9_;
   private boolean spr_u2019_ = false;
   private sprbhr spr_u00B6_;
   private double spr_u201C_;
   private double spr_u2018_;
   private boolean spr_u2020_;
   private LineEndType spr_u2026_;
   private double spr_u203C_;
   private boolean spr_u201D_;
   private int spr_u2031_;

   public sprgpr spr_u2103__u253E_/* $VF was: spr℃┾ */() {
      sprhor a;
      return (a = this.spr_u2504__u21C7_/* $VF was: spr┄⇇ */().spr_u222F__u2026_/* $VF was: spr∯… */()) != null
         ? new sprgpr(this.spr_u2327_ - a.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2327_, this.spr_u21A0_ - a.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u21A0_)
         : new sprgpr(this.spr_u2327_, this.spr_u21A0_);
   }

   public sprglr(sprhor sprhor) {
      this.spr_u222E_ = Double.NaN;
      this.spr_uFE34_ = Double.NaN;
      this.spr_u2020_ = false;
      this.spr_u203B_ = false;
      this.spr_u00A9_ = sprhor;
      this.spr_u00B6_ = sprbhr.spr_u203C_;
      this.spr_u2026_ = LineEndType.NONE;
      this.spr_u224C_ = LineEndType.NONE;
      this.spr_uFE3B_ = new sprwvn();
      this.spr_u233B_ = new sprtyo<>();
   }

   public double spr_u2544__u253F_/* $VF was: spr╄┿ */() {
      if (this.spr_u00A9_.spr_u222F__u2026_/* $VF was: spr∯… */() == null) {
         return this.spr_u00A9_.spr_u2121__u253C_/* $VF was: spr℡┼ */().spr_u2594__u253C_/* $VF was: spr▔┼ */().spr_u2504__u21C7_/* $VF was: spr┄⇇ */().getWidth();
      } else {
         return Double.isNaN(this.spr_u2042_) ? this.spr_u2545__u253D_/* $VF was: spr╅┽ */() : Math.max(this.spr_u2545__u253D_/* $VF was: spr╅┽ */(), this.spr_u2042_);
      }
   }

   public double spr_u2046__u253F_/* $VF was: spr⁆┿ */() {
      return Double.isNaN(this.spr_u222E_) ? this.spr_u2122__u253E_/* $VF was: spr™┾ */() : this.spr_u222E_;
   }

   public sprglr spr_u25D1__u253F_/* $VF was: spr◑┿ */() {
      return this.spr_u2122_;
   }

   public double spr_u25A9__u253F_/* $VF was: spr▩┿ */() {
      if (this.spr_u00A9_.spr_u222F__u2026_/* $VF was: spr∯… */() == null) {
         return this.spr_u00A9_.spr_u2121__u253C_/* $VF was: spr℡┼ */().spr_u2594__u253C_/* $VF was: spr▔┼ */().spr_u2504__u21C7_/* $VF was: spr┄⇇ */().getHeight();
      } else {
         return Double.isNaN(this.spr_uFEFF__u2014_) ? this.spr_u06E9__u253E_/* $VF was: spr۩┾ */() : Math.max(this.spr_u06E9__u253E_/* $VF was: spr۩┾ */(), this.spr_uFEFF__u2014_);
      }
   }

   public boolean spr_u253F__u2516_/* $VF was: spr┿┖ */() {
      return this.spr_u232C_;
   }

   public void spr_u2542__u253F_/* $VF was: spr╂┿ */(sprglr sprglr) {
      this.spr_uFE3B_.add(sprglr);
      sprglr.spr_u2122_ = this;
   }

   public void spr_u201D__u253D_/* $VF was: spr”┽ */() {
      if (this.spr_uFE3C__u253F_/* $VF was: spr︼┿ */() != null) {
         this.spr_uFE3C__u253F_/* $VF was: spr︼┿ */().spr_u2023__u253F_/* $VF was: spr‣┿ */(null);
      }

      this.spr_uFE3C_ = this.spr_u00AE_ = 0.0;
      this.spr_u2042_ = this.spr_uFEFF__u2014_ = Double.NaN;
      this.spr_u00AC_ = this.spr_u2022_ = Double.NaN;
      this.spr_u222E_ = this.spr_uFE34_ = Double.NaN;
      this.spr_u2019_ = this.spr_u2020_ = this.spr_u203B_ = false;
      this.spr_u2243__u253F_/* $VF was: spr≃┿ */();
      this.spr_uFE3B_.clear();
      this.spr_u233B_.clear();
   }

   public double spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u2327_;
   }

   public boolean spr_u322F__u20E0__u253F_/* $VF was: spr㈯⃠┿ */() {
      return this.spr_u2020_;
   }

   public void spr_u00A9__u2540_/* $VF was: spr©╀ */(ShapeNode shapenode) {
      this.spr_u2013_ = shapenode;
   }

   public void spr_u2103__u253F_/* $VF was: spr℃┿ */(sprgpr sprgpr) {
      sprgpr sprgprx = this.spr_u2103__u253E_/* $VF was: spr℃┾ */();
      this.spr_u00A7__u253E_/* $VF was: spr§┾ */(
         sprgpr.spr_u2595__u253E_/* $VF was: spr▕┾ */() - sprgprx.spr_u2595__u253E_/* $VF was: spr▕┾ */(), sprgpr.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() - sprgprx.spr_u3180__u253D_/* $VF was: sprㆀ┽ */()
      );
   }

   public void spr_u2550__u00A7_/* $VF was: spr═§ */(double d0) {
      this.spr_u2030_ = d0;
   }

   public double spr_u232B__u253F_/* $VF was: spr⌫┿ */() {
      double d0 = 0.0;

      for (Object __recoveredObject143 : this.spr_u00A9_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */()) { sprhor sprhor = (sprhor)__recoveredObject143;
         if (d0 < sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
            d0 = sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         }
      }

      return d0;
   }

   public double spr_u224C__u2540_/* $VF was: spr≌╀ */() {
      double d0 = 0.0;

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u00A9_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator(); iterator1.hasNext(); iterator1 = a) {
         sprhor sprhor = (sprhor)a.next();
         d0 += sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      }

      return d0;
   }

   public boolean spr_u2516__u253F_/* $VF was: spr┖┿ */() {
      return this.spr_u2023_;
   }

   public void spr_u06E9__u00B6_/* $VF was: spr۩¶ */(double d0) {
      this.spr_u2018_ = d0;
   }

   public double spr_u2449__u253F_/* $VF was: spr⑉┿ */() {
      return this.spr_u201C_ == 0.0 ? this.spr_u2159__u253F_/* $VF was: spr⅙┿ */() : this.spr_u201C_;
   }

   public void spr_u2580__u253F_/* $VF was: spr▀┿ */(double d0) {
      this.spr_u00AE_ = d0;
      this.spr_u2583__u253E_/* $VF was: spr▃┾ */();
   }

   public double spr_u322E__u20DE__u253E_/* $VF was: spr㈮⃞┾ */(sprqrr sprqrr) {
      return this.spr_u233B_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprqrr) ? this.spr_u233B_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprqrr) : 0.0;
   }

   public void spr_u233A__u00A9_/* $VF was: spr⌺© */(double d0) {
      this.spr_u2327_ = d0;

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u00A9_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprhor)a.next()).spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u233A__u00A9_/* $VF was: spr⌺© */(d0);
      }

      this.spr_u2583__u253E_/* $VF was: spr▃┾ */();
   }

   public double spr_u25A7__u00A7_/* $VF was: spr▧§ */() {
      return this.spr_u2030_;
   }

   public void spr_u2243__u253F_/* $VF was: spr≃┿ */() {
      this.spr_u2327_ = this.spr_u21A0_ = 0.0;
      this.spr_u2583__u253E_/* $VF was: spr▃┾ */();
   }

   public void spr_u203C__u00A9_/* $VF was: spr‼© */(double d0) {
      this.spr_u203C_ = d0;
   }

   public void spr_u2242__u2540_/* $VF was: spr≂╀ */() {
      sprrnr a;
      this.spr_uFE3C_ = (a = this.spr_u257B__u253F_/* $VF was: spr╻┿ */()).spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      this.spr_u00AE_ = a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      this.spr_u2327_ = a.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u21A0_ = a.spr_u3181_();
      this.spr_u2583__u253E_/* $VF was: spr▃┾ */();
   }

   public void spr_u21AE__u2540_/* $VF was: spr↮╀ */() {
      this.spr_u2019_ = true;

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2504__u21C7_/* $VF was: spr┄⇇ */().spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprhor)a.next()).spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u21AE__u2540_/* $VF was: spr↮╀ */();
      }
   }

   public void spr_uFE3C__u2540_/* $VF was: spr︼╀ */(double d0) {
      this.spr_uFE3C_ = d0;
      double a = this.spr_u2122__u253E_/* $VF was: spr™┾ */();
      double ax = this.spr_u2449__u253F_/* $VF was: spr⑉┿ */();
      this.spr_u2583__u253E_/* $VF was: spr▃┾ */();
   }

   public double spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u21C7__u253F_/* $VF was: spr⇇┿ */(double d0) {
      this.spr_u232B_ = d0;
   }

   public spremr spr_uFE3C__u253F_/* $VF was: spr︼┿ */() {
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2013_, spremr.class);
   }

   public void spr_u222D__u253F_/* $VF was: spr∭┿ */(double d0) {
      this.spr_uFEFF__u2014_ = d0;
   }

   public void spr_u2158__u253F_/* $VF was: spr⅘┿ */(ActiveSlide activeslide, sprwgr sprwgr, sprvpr sprvpr) throws DocumentEditException {
      this.spr_u00A7_ = sprvpr.spr_u2502__u253C_/* $VF was: spr│┼ */();
      this.spr_u224B_ = sprvpr.spr_u250C__u00B6_/* $VF was: spr┌¶ */() % 360.0F;
      if (this.spr_u224B_ < 0.0) {
         this.spr_u224B_ += 360.0;
      }

      this.spr_u201D_ = sprvpr.spr_u253F__u2516_/* $VF was: spr┿┖ */();
      this.spr_u2021_ = sprvpr.spr_u2589__u253C_/* $VF was: spr▉┼ */();
      this.spr_u232B_ = sprvpr.spr_u250C__u00B6_/* $VF was: spr┌¶ */();
      this.spr_u232C_ = sprvpr.spr_u253F__u2516_/* $VF was: spr┿┖ */();
      if (this.spr_u2013_ == null) {
         this.spr_u2013_ = new spremr(sprwgr, this);
         if (!sprvpr.spr_u2589__u253C_/* $VF was: spr▉┼ */()) {
            this.spr_u2013_.setShapeType(sprvpr.spr_u201D__u253C_/* $VF was: spr”┼ */());

            for (Object __recoveredObject266 : sprvpr.spr_u2555__u253C_/* $VF was: spr╕┼ */()) { sprmcr sprmcr = (sprmcr)__recoveredObject266;
               if (this.spr_u2013_.getAdjustments().getCount() > sprmcr.spr_u2031_) {
                  this.spr_u2013_.getAdjustments().get(sprmcr.spr_u2031_).setValue(sprmcr.spr_u201D_);
               }
            }
         }
      }
   }

   public sprrnr spr_uFE34__u2540_/* $VF was: spr︴╀ */() {
      sprgpr sprgpr = this.spr_u2504__u21C7_/* $VF was: spr┄⇇ */().spr_u2592__u253D_/* $VF was: spr▒┽ */();
      sprrnr sprrnr = new sprrnr(
         this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
         this.spr_u3181_(),
         this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + this.spr_u2545__u253D_/* $VF was: spr╅┽ */(),
         this.spr_u3181_() + this.spr_u06E9__u253E_/* $VF was: spr۩┾ */()
      );
      if (sprgpr.spr_u2595__u253E_/* $VF was: spr▕┾ */() == 1.0 && sprgpr.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() == 1.0) {
         return sprrnr;
      }

      double a = this.spr_uFE34__u00A9_/* $VF was: spr︴© */();
      double d1 = this.spr_u2159__u253F_/* $VF was: spr⅙┿ */();
      return new sprrnr(sprrnr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprrnr.spr_u3181_(), sprrnr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + a, sprrnr.spr_u3181_() + d1);
   }

   public void spr_u2516__u00AC_/* $VF was: spr┖¬ */(double d0) {
      this.spr_u232D_ = d0;
   }

   public void spr_u2122__u253F_/* $VF was: spr™┿ */(boolean i) {
      this.spr_u2023_ = (boolean)i;
   }

   public spronr spr_u2528__u253F_/* $VF was: spr┨┿ */(spronr spronr) {
      double a;
      double ax = (a = this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) + this.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      double axx;
      double axxx = (axx = this.spr_u3181_()) + this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      double axxxx = a + (ax - a) / 2.0;
      double axxxxx = axx + (axxx - axx) / 2.0;
      double axxxxxx = spronr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double axxxxxxx = spronr.spr_u3181_();
      sprqjr axxxxxxxx = this.spr_u250D__u253F_/* $VF was: spr┍┿ */(axxxx, axxxxx);
      sprqjr sprqjrx = this.spr_u250D__u253F_/* $VF was: spr┍┿ */(axxxxxx, axxxxxxx);

      while (
         (sprqjr.spr_u00A9__u253E_/* $VF was: spr©┾ */(axxxxxxxx) | sprqjr.spr_u00A9__u253E_/* $VF was: spr©┾ */(sprqjrx)) != 0
            && (sprqjr.spr_u00A9__u253E_/* $VF was: spr©┾ */(axxxxxxxx) & sprqjr.spr_u00A9__u253E_/* $VF was: spr©┾ */(sprqjrx)) == 0
      ) {
         sprqjr sprqjrx__local316_17 = axxxxxxxx != sprqjr.spr_u201C_ ? axxxxxxxx : sprqjrx;
         double d8;
         double d9;
         sprqjr sprqjrxxx;
         if ((sprqjr.spr_u00A9__u253E_/* $VF was: spr©┾ */(sprqjrx__local316_17) & sprqjr.spr_u00A9__u253E_/* $VF was: spr©┾ */(sprqjr.spr_u2020_)) == sprqjr.spr_u00A9__u253E_/* $VF was: spr©┾ */(sprqjr.spr_u2020_)) {
            d8 = axxxx + (axxxxxx - axxxx) * (axxx - axxxxx) / (axxxxxxx - axxxxx);
            d9 = axxx;
            sprqjrxxx = sprqjrx__local316_17;
         } else if ((sprqjrx__local316_17.spr_u2540_/* $VF was: spr╀ */() & sprqjr.spr_u201D_.spr_u2540_/* $VF was: spr╀ */()) == sprqjr.spr_u201D_.spr_u2540_/* $VF was: spr╀ */()) {
            d8 = axxxx + (axxxxxx - axxxx) * (axx - axxxxx) / (axxxxxxx - axxxxx);
            d9 = axx;
            sprqjrxxx = sprqjrx__local316_17;
         } else if ((sprqjrx__local316_17.spr_u2540_/* $VF was: spr╀ */() & sprqjr.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()) == sprqjr.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()) {
            d9 = axxxxx + (axxxxxxx - axxxxx) * (ax - axxxx) / (axxxxxx - axxxx);
            d8 = ax;
            sprqjrxxx = sprqjrx__local316_17;
         } else if ((sprqjrx__local316_17.spr_u2540_/* $VF was: spr╀ */() & sprqjr.spr_u2026_.spr_u2540_/* $VF was: spr╀ */()) == sprqjr.spr_u2026_.spr_u2540_/* $VF was: spr╀ */()) {
            d9 = axxxxx + (axxxxxxx - axxxxx) * (a - axxxx) / (axxxxxx - axxxx);
            d8 = a;
            sprqjrxxx = sprqjrx__local316_17;
         } else {
            d8 = 0.0;
            d9 = 0.0;
            sprqjrxxx = sprqjrx__local316_17;
         }

         if (sprqjrxxx == axxxxxxxx) {
            axxxx = d8;
            axxxxx = d9;
            axxxxxxxx = this.spr_u250D__u253F_/* $VF was: spr┍┿ */(axxxx, axxxxx);
         } else {
            axxxxxx = d8;
            axxxxxxx = d9;
            sprqjrx__local316_17 = this.spr_u250D__u253F_/* $VF was: spr┍┿ */(axxxxxx, axxxxxxx);
         }
      }

      return new spronr(axxxxxx, axxxxxxx);
   }

   public void spr_u2502__u00A9_/* $VF was: spr│© */(double d0) {
      this.spr_u21A0_ = d0;

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u00A9_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprhor)a.next()).spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2502__u00A9_/* $VF was: spr│© */(d0);
      }

      this.spr_u2583__u253E_/* $VF was: spr▃┾ */();
   }

   public double spr_u3181__u253F_/* $VF was: sprㆁ┿ */() {
      return this.spr_u224B_;
   }

   public double spr_u2159__u253F_/* $VF was: spr⅙┿ */() {
      return this.spr_u06E9__u253E_/* $VF was: spr۩┾ */() * this.spr_u2504__u21C7_/* $VF was: spr┄⇇ */().spr_u2592__u253D_/* $VF was: spr▒┽ */().spr_u3180__u253D_/* $VF was: sprㆀ┽ */();
   }

   public void spr_u25CF__u253F_/* $VF was: spr●┿ */(double d0) {
      this.spr_u2539__u253F_/* $VF was: spr┹┿ */(d0);
      this.spr_u2583__u253E_/* $VF was: spr▃┾ */();
   }

   public void spr_u2592__u253F_/* $VF was: spr▒┿ */(sprwgr sprwgr, sprvpr sprvpr) {
      this.spr_u00A7_ = sprvpr.spr_u2502__u253C_/* $VF was: spr│┼ */();
      this.spr_u224B_ = sprvpr.spr_u250C__u00B6_/* $VF was: spr┌¶ */() % 360.0F;
      if (this.spr_u224B_ < 0.0) {
         this.spr_u224B_ += 360.0;
      }

      this.spr_u201D_ = sprvpr.spr_u253F__u2516_/* $VF was: spr┿┖ */();
      this.spr_u2021_ = sprvpr.spr_u2589__u253C_/* $VF was: spr▉┼ */();
   }

   public sprrnr[] spr_u21AE__u253F_/* $VF was: spr↮┿ */() {
      List list = new ArrayList();
      spr_u2247__u2540_/* $VF was: spr≇╀ */(null, this.spr_u00A9_, list);
      sprrnr[] asprrnr = new sprrnr[0];
      boolean flag = true;
      return (sprrnr[])list.toArray(asprrnr);
   }

   public void spr_u00A7__u253E_/* $VF was: spr§┾ */(double d0, double d1) {
      if (d0 != 0.0 || d1 != 0.0) {
         this.spr_u2327_ += d0;
         this.spr_u21A0_ += d1;

         Iterator a;
         for (Iterator iterator1 = a = this.spr_u00A9_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator(); iterator1.hasNext(); iterator1 = a) {
            ((sprhor)a.next()).spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u00A7__u253E_/* $VF was: spr§┾ */(d0, d1);
         }

         this.spr_u2583__u253E_/* $VF was: spr▃┾ */();
      }
   }

   public void spr_u2511__u253F_/* $VF was: spr┑┿ */(boolean i) {
      this.spr_u203B_ = (boolean)i;
   }

   public boolean spr_u2529__u253F_/* $VF was: spr┩┿ */() {
      return this.spr_u203B_;
   }

   public sprzlr spr_u257A__u253F_/* $VF was: spr╺┿ */(boolean i) {
      double d0 = 0.0;
      double d1 = 0.0;

      for (Object __recoveredObject425 : this.spr_u00A9_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */()) { sprhor sprhor = (sprhor)__recoveredObject425;
         double d2 = i ? sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_uFE34__u00A9_/* $VF was: spr︴© */() : sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u232C__u253E_/* $VF was: spr⌬┾ */();
         double d3 = i ? sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2159__u253F_/* $VF was: spr⅙┿ */() : sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u258F__u253F_/* $VF was: spr▏┿ */();
         if (d1 < d2) {
            d1 = d2;
         }

         if (d0 < d3) {
            d0 = d3;
         }
      }

      return new sprzlr(d1, d0);
   }

   public void spr_u2157__u253E_/* $VF was: spr⅗┾ */(double d0) {
      this.spr_u2022_ = d0;
   }

   public int spr_u2502__u253C_/* $VF was: spr│┼ */() {
      return this.spr_u00A7_;
   }

   public double spr_u2326__u253F_/* $VF was: spr⌦┿ */() {
      double d0 = 0.0;

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u00A9_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator(); iterator1.hasNext(); iterator1 = a) {
         sprhor sprhor = (sprhor)a.next();
         d0 += sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      }

      return d0;
   }

   public double spr_u258F__u253F_/* $VF was: spr▏┿ */() {
      return Double.isNaN(this.spr_u2022_) ? this.spr_u06E9__u253E_/* $VF was: spr۩┾ */() : this.spr_u2022_;
   }

   public double spr_u203C__u2540_/* $VF was: spr‼╀ */() {
      double d0 = 0.0;

      for (Object __recoveredObject467 : this.spr_u00A9_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */()) { sprhor sprhor = (sprhor)__recoveredObject467;
         if (d0 < sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
            d0 = sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         }
      }

      return d0;
   }

   public double spr_u257A__u00B6_/* $VF was: spr╺¶ */() {
      return this.spr_u2018_;
   }

   public void spr_u2525__u253F_/* $VF was: spr┥┿ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public double spr_u2122__u253E_/* $VF was: spr™┾ */() {
      return this.spr_u2339_ == 0.0 ? this.spr_uFE34__u00A9_/* $VF was: spr︴© */() : this.spr_u2339_;
   }

   public double spr_u3181_() {
      return this.spr_u21A0_;
   }

   public double spr_u250C__u00B6_/* $VF was: spr┌¶ */() {
      return this.spr_u232B_;
   }

   public sprrnr spr_u257B__u253F_/* $VF was: spr╻┿ */() {
      sprwvn a;
      if ((a = sprwvn.spr_u2503__u2510_/* $VF was: spr┃┐ */(this.spr_u00A9_.spr_u2511__u253E_/* $VF was: spr┑┾ */())).size() > 0) {
         double d0 = -Double.MAX_VALUE;
         double d1 = -Double.MAX_VALUE;
         double d2 = Double.MAX_VALUE;
         double d3 = Double.MAX_VALUE;
         int i = 0;
         Iterator iterator = a.iterator();

         while (iterator.hasNext()) {
            sprrnr ax;
            if ((ax = ((sprhor)iterator.next()).spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_uFE34__u2540_/* $VF was: spr︴╀ */()).spr_u222B__u00AC_/* $VF was: spr∫¬ */() != 0.0
               && ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() != 0.0) {
               d2 = Math.min(d2, ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
               d3 = Math.min(d3, ax.spr_u3181_());
               d0 = Math.max(d0, ax.spr_u2109__u2513_/* $VF was: spr℉┓ */());
               d1 = Math.max(d1, ax.spr_u2518__u250A_/* $VF was: spr┘┊ */());
               i = 1;
            }
         }

         if (i != 0) {
            return new sprrnr(d2, d3, d0, d1);
         }
      }

      return new sprrnr();
   }

   public void spr_u2339__u2540_/* $VF was: spr⌹╀ */(double d0) {
      this.spr_u00AC_ = d0;
   }

   public ShapeNode spr_u2582__u2520_/* $VF was: spr▂┠ */() {
      return this.spr_u2013_;
   }

   public double spr_uFE34__u00A9_/* $VF was: spr︴© */() {
      return this.spr_u2545__u253D_/* $VF was: spr╅┽ */() * this.spr_u2504__u21C7_/* $VF was: spr┄⇇ */().spr_u2592__u253D_/* $VF was: spr▒┽ */().spr_u2595__u253E_/* $VF was: spr▕┾ */();
   }

   public boolean spr_u2503__u253F_/* $VF was: spr┃┿ */() {
      return this.spr_u00A9_.spr_u2103__u253D_/* $VF was: spr℃┽ */().size() > 0
         && this.spr_uFE3C__u253F_/* $VF was: spr︼┿ */() != null
         && this.spr_uFE3C__u253F_/* $VF was: spr︼┿ */().spr_u2030__u2540_/* $VF was: spr‰╀ */() != null
         && (
            !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_uFE3C__u253F_/* $VF was: spr︼┿ */().spr_u2030__u2540_/* $VF was: spr‰╀ */().getText(), "")
               || this.spr_uFE3C__u253F_/* $VF was: spr︼┿ */().spr_u2030__u2540_/* $VF was: spr‰╀ */().getParagraphs().getCount() > 1
         );
   }

   public boolean spr_u2505__u253F_/* $VF was: spr┅┿ */(sprglr sprglr) {
      return this.spr_uFE3B_.contains(sprglr);
   }

   public double spr_u06E9__u253E_/* $VF was: spr۩┾ */() {
      return this.spr_u00AE_;
   }

   public double spr_u232C__u253E_/* $VF was: spr⌬┾ */() {
      return Double.isNaN(this.spr_u00AC_) ? this.spr_u2545__u253D_/* $VF was: spr╅┽ */() : this.spr_u00AC_;
   }

   public void spr_u25A9__u253D_/* $VF was: spr▩┽ */(sprqrr sprqrr, double d0) {
      if (this.spr_u233B_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprqrr)) {
         this.spr_u233B_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprqrr, d0);
      } else {
         this.spr_u233B_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprqrr, d0);
      }
   }

   public void spr_u253B__u253D_/* $VF was: spr┻┽ */() {
      this.spr_uFE34_ = this.spr_u2449__u253F_/* $VF was: spr⑉┿ */();
      this.spr_u222E_ = this.spr_u2122__u253E_/* $VF was: spr™┾ */();
   }

   public void spr_u2501__u253E_/* $VF was: spr━┾ */(double d0, double d1) {
      Iterator a;
      if (d0 != 0.0 || d1 != 0.0) {
         for (Iterator iterator1 = a = this.spr_uFE3B_.iterator(); iterator1.hasNext(); iterator1 = a) {
            ((sprglr)a.next()).spr_u00A7__u253E_/* $VF was: spr§┾ */(d0, d1);
         }
      }
   }

   public double spr_u2545__u253D_/* $VF was: spr╅┽ */() {
      return this.spr_uFE3C_;
   }

   public sprbhr spr_u322D__u20DF__u253C_/* $VF was: spr㈭⃟┼ */() {
      return this.spr_u00B6_;
   }

   public LineEndType spr_u2524__u2539_/* $VF was: spr┤┹ */() {
      return this.spr_u2026_;
   }

   public double spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u232D_;
   }

   public sprrnr[] spr_u251B__u253E_/* $VF was: spr┛┾ */() {
      ArrayList a;
      ArrayList arraylist1 = a = new ArrayList();
      spr_u2031__u253F_/* $VF was: spr‱┿ */(this.spr_u00A9_.spr_u2519__u253E_/* $VF was: spr┙┾ */(), this.spr_u00A9_, a);
      sprrnr[] asprrnr = new sprrnr[0];
      boolean flag = true;
      return (sprrnr[])arraylist1.toArray(asprrnr);
   }

   public void spr_u25A9__u253E_/* $VF was: spr▩┾ */(int i) {
      this.spr_u2031_ = i;
   }

   public void spr_u222E__u2516_/* $VF was: spr∮┖ */(boolean i) {
      this.spr_u232C_ = (boolean)i;
   }

   public double spr_u2584__u253E_/* $VF was: spr▄┾ */() {
      return Double.isNaN(this.spr_uFE34_) ? this.spr_u2449__u253F_/* $VF was: spr⑉┿ */() : this.spr_uFE34_;
   }

   public sprhor spr_u2504__u21C7_/* $VF was: spr┄⇇ */() {
      return this.spr_u00A9_;
   }

   public void spr_u2515__u253E_/* $VF was: spr┕┾ */(LineEndType lineendtype) {
      this.spr_u2026_ = lineendtype;
   }

   public LineEndType spr_u2510__u2539_/* $VF was: spr┐┹ */() {
      return this.spr_u224C_;
   }

   public void spr_u252D__u253D_/* $VF was: spr┭┽ */(sprbhr sprbhr) {
      this.spr_u00B6_ = sprbhr;
   }

   public void spr_u21AE__u253E_/* $VF was: spr↮┾ */(double d0) {
      this.spr_u2042_ = d0;
   }

   public int spr_u2046__u253E_/* $VF was: spr⁆┾ */() {
      return this.spr_u2031_;
   }

   public void spr_uFEFF__u2014__u253E_/* $VF was: spr﻿—┾ */(LineEndType lineendtype) {
      this.spr_u224C_ = lineendtype;
   }

   public void spr_u257C__u253E_/* $VF was: spr╼┾ */(int i) {
      this.spr_u00A7_ = i;
   }

   private void spr_u2583__u253E_() {
      if (this.spr_u2013_ != null) {
         sprnpz target = this.spr_u2013_.spr_u222F__u2540_();
         sprrnr bounds = this.spr_u2547__u253E_(this.spr_uFE34__u2540_());
         target.spr_u00B6__u2591_(bounds.spr_u2546__uFEFF__u2014_(), bounds.spr_u3181_(), bounds.spr_u222B__u00AC_(), bounds.spr_u2525__uFEFF__u2014_());
         target.spr_u250A__u2578_(this.spr_u00A9_.spr_u25D0__u253C_().spr_u201C__u2540_().spr_u2021_);
         target.spr_u2159__u254B_(this.spr_u00A9_.spr_u25D0__u253C_().spr_u201C__u2540_().spr_u2020_);
         if (this.spr_uFE3C__u253F_().spr_u2030__u2540_() != null && this.spr_u322D__u20DF__u253C_() != sprbhr.spr_u203C_) {
            double rotation;
            if (Double.isNaN((double)target.spr_u250C__u00B6_())) {
               rotation = this.spr_u250C__u00B6_();
               target.spr_u257B__u2540_((float)this.spr_u250C__u00B6_());
            } else {
               rotation = (double)(target.spr_u250C__u00B6_() % 360.0F);
            }
            if (rotation < 0.0) {
               rotation += 360.0;
            }
            float textRotation = 0.0F;
            sprrnr result;
            if (this.spr_u2019_) {
               double shapeWidth = Math.min(this.spr_u2545__u253D_(), this.spr_uFE34__u00A9_());
               double shapeHeight = Math.min(this.spr_u06E9__u253E_(), this.spr_u2159__u253F_());
               sprxbca textProperties = this.spr_uFE3C__u253F_().spr_u2030__u2540_();
               double topOffset;
               switch (sprelr.spr_u2031_[textProperties.getAnchoringType().ordinal()]) {
                  case 1:
                     topOffset = 0.0;
                     break;
                  case 2:
                     topOffset = this.spr_u2159__u253F_() - shapeHeight;
                     break;
                  default:
                     topOffset = (this.spr_u2159__u253F_() - shapeHeight) / 2.0;
               }
               float[] rotationRef = new float[]{textRotation};
               result = this.spr_u2020__u2540_(this.spr_u2547__u253E_(new sprrnr(this.spr_u2546__uFEFF__u2014_(), this.spr_u3181_() + topOffset, this.spr_u2546__uFEFF__u2014_() + shapeWidth, this.spr_u3181_() + topOffset + shapeHeight)), rotation, target.spr_u2534__u2578_(), rotationRef);
               textRotation = rotationRef[0];
            } else {
               float[] rotationRef = new float[]{textRotation};
               result = this.spr_u2020__u2540_(bounds, rotation, target.spr_u2534__u2578_(), rotationRef);
               textRotation = rotationRef[0];
            }
            this.spr_u2339_ = result.spr_u222B__u00AC_();
            this.spr_u201C_ = result.spr_u2525__uFEFF__u2014_();
         }
      }
   }

   private sprqjr spr_u250D__u253F_(double x, double y) {
      double right = this.spr_u2546__uFEFF__u2014_() + this.spr_u222B__u00AC_();
      double bottom = this.spr_u3181_() + this.spr_u2525__uFEFF__u2014_();
      sprqjr edges = sprqjr.spr_u201C_;
      if (x < this.spr_u2546__uFEFF__u2014_()) {
         edges = sprqjr.spr_u2531__u253E_((long)(edges.spr_u2540_() | sprqjr.spr_u2026_.spr_u2540_()));
      } else if (x > right) {
         edges = sprqjr.spr_u2531__u253E_((long)(edges.spr_u2540_() | sprqjr.spr_u00B6_.spr_u2540_()));
      }
      if (y < this.spr_u3181_()) {
         edges = sprqjr.spr_u2531__u253E_((long)(edges.spr_u2540_() | sprqjr.spr_u201D_.spr_u2540_()));
         return edges;
      }
      if (y > bottom) {
         edges = sprqjr.spr_u2531__u253E_((long)(edges.spr_u2540_() | sprqjr.spr_u2020_.spr_u2540_()));
      }
      return edges;
   }

   private sprrnr spr_u2547__u253E_(sprrnr container) {
      if (this.spr_u224B_ != 0.0) {
         sprrnr[] rotatedBoundsRef = new sprrnr[1];
         sprzlr dimensions = sprdqr.spr_u222F__u253E_(
            new sprzlr(container.spr_u222B__u00AC_(), container.spr_u2525__uFEFF__u2014_()),
            this.spr_u224B_,
            rotatedBoundsRef
         );
         sprrnr rotatedBounds = rotatedBoundsRef[0];
         double xOffset = (this.spr_uFE34__u00A9_() - rotatedBounds.spr_u222B__u00AC_()) / 2.0 - rotatedBounds.spr_u2546__uFEFF__u2014_();
         double yOffset = (this.spr_u2159__u253F_() - rotatedBounds.spr_u2525__uFEFF__u2014_()) / 2.0 - rotatedBounds.spr_u3181_();
         double x = container.spr_u2546__uFEFF__u2014_() + xOffset;
         double y = container.spr_u3181_() + yOffset;
         return new sprrnr(x, y, x + dimensions.spr_u222B__u00AC_(), y + dimensions.spr_u2525__uFEFF__u2014_());
      }
      return container;
   }
   private void spr_u2539__u253F_/* $VF was: spr┹┿ */(double angle) {
      if (this.spr_uFE3C__u253F_/* $VF was: spr︼┿ */() != null) {
         this.spr_u2046_ = angle;
         if (this.spr_u00A9_.spr_u25D0__u253C_/* $VF was: spr◐┼ */().spr_u201C__u2540_/* $VF was: spr“╀ */().spr_u00A7_ != 0) {
            angle = (this.spr_u00A9_.spr_u25D0__u253C_/* $VF was: spr◐┼ */().spr_u201C__u2540_/* $VF was: spr“╀ */().spr_u00A7_ / 60000.0 + angle) % 360.0;
         }

         boolean a = this.spr_u00A9_.spr_u25D0__u253C_/* $VF was: spr◐┼ */().spr_u201C__u2540_/* $VF was: spr“╀ */().spr_u2021_;
         boolean ax = this.spr_u00A9_.spr_u25D0__u253C_/* $VF was: spr◐┼ */().spr_u201C__u2540_/* $VF was: spr“╀ */().spr_u2020_;
         if (a ^ ax) {
            angle = (360.0 - angle) % 360.0;
         }

         this.spr_uFE3C__u253F_/* $VF was: spr︼┿ */().spr_u25CF__u253F_/* $VF was: spr●┿ */(angle);
      }
   }

   private static void spr_u2247__u2540_/* $VF was: spr≇╀ */(sprmpr dataRoot, sprhor point, List<sprrnr> output) {
      if (point.spr_u203B__u253E_/* $VF was: spr※┾ */() && (dataRoot == null || point.spr_u2519__u253E_/* $VF was: spr┙┾ */() == dataRoot)) {
         output.add(point.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_uFE34__u2540_/* $VF was: spr︴╀ */());
      }

      Iterator a;
      Iterator var10000 = a = point.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator();

      while (var10000.hasNext()) {
         sprhor ax = (sprhor)a.next();
         var10000 = a;
         spr_u2247__u2540_/* $VF was: spr≇╀ */(dataRoot, ax, output);
      }
   }

   private sprrnr spr_u2020__u2540_/* $VF was: spr†╀ */(sprrnr shapeRect, double rotation, boolean flipV, float[] textRotation) {
      sprgeja a = this.spr_u2013_
         .spr_u257C__u2026_/* $VF was: spr╼… */()
         .spr_u251F__u253D_/* $VF was: spr┟┽ */(this.spr_u2013_, 0.0F, 0.0F, (float)shapeRect.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), (float)shapeRect.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      sprqgp ax = new sprqgp();
      sprsuja axx = shapeRect.spr_u2022__u253E_/* $VF was: spr•┾ */();
      ax.spr_u203C__u2520_/* $VF was: spr‼┠ */((float)rotation, axx);
      double axxx = flipV ? shapeRect.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() : 0.0;
      sprsuja axxxx = ax.spr_u2513__u2518_/* $VF was: spr┓┘ */(
         new sprsuja(
            (float)(shapeRect.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + a.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + a.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F),
            (float)(shapeRect.spr_u3181_() + a.spr_u3181_() + a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0F + (float)axxx)
         )
      );
      double axxxxx = a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0F;
      double axxxxxx = a.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F;
      rotation = this.spr_u2046_ % 360.0;
      textRotation[0] = 0.0F;
      if (this.spr_u322D__u20DF__u253C_/* $VF was: spr㈭⃟┼ */() == sprbhr.spr_u2031_) {
         textRotation[0] = rotation > 90.0 && rotation < 270.0 ? 180.0F : 0.0F;
      } else {
         boolean var10000;
         if (rotation > 45.0 && rotation < 135.0) {
            axxxxx = axxxxxx;
            axxxxxx = a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0F;
            textRotation[0] = 270.0F;
            var10000 = (boolean)flipV;
         } else if (rotation >= 135.0 && rotation <= 225.0) {
            var10000 = (boolean)flipV;
            textRotation[0] = 180.0F;
         } else {
            if (rotation > 225.0 && rotation < 315.0) {
               axxxxx = axxxxxx;
               axxxxxx = a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0F;
               textRotation[0] = 90.0F;
            }

            var10000 = (boolean)flipV;
         }

         if (var10000 && (rotation >= 0.0 && rotation <= 45.0 || rotation >= 315.0)) {
            textRotation[0] += 180.0F;
         }
      }

      return new sprrnr(
         axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axxxxxx, axxxx.spr_u3181_() - axxxxx, axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxxxxx, axxxx.spr_u3181_() + axxxxx
      );
   }

   private static void spr_u2031__u253F_/* $VF was: spr‱┿ */(sprmpr dataRoot, sprhor point, ArrayList output) {
      if (dataRoot == point.spr_u2519__u253E_/* $VF was: spr┙┾ */() || dataRoot.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().contains(point.spr_u2519__u253E_/* $VF was: spr┙┾ */())) {
         if (point.spr_u203B__u253E_/* $VF was: spr※┾ */()) {
            output.add(point.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_uFE34__u2540_/* $VF was: spr︴╀ */());
         }

         Iterator a;
         Iterator var10000 = a = point.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator();

         while (var10000.hasNext()) {
            sprhor ax = (sprhor)a.next();
            var10000 = a;
            spr_u2031__u253F_/* $VF was: spr‱┿ */(dataRoot, ax, output);
         }
      }
   }
}
