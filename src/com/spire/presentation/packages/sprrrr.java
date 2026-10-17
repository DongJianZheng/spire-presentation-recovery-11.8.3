package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PortionEx;
import com.spire.presentation.ShapeType;
import com.spire.presentation.TextAlignmentType;
import com.spire.presentation.TextAnchorType;
import com.spire.presentation.TextAutofitType;
import com.spire.presentation.TextBulletType;
import com.spire.presentation.TextParagraphProperties;
import com.spire.presentation.TriState;
import com.spire.presentation.VerticalTextType;
import com.spire.presentation.collections.ParagraphCollection;
import java.util.Iterator;

public class sprrrr extends sprwnr {
   private static final char spr_u201C_ = '•';
   private static final double spr_u2018_ = 0.78;
   private static final double spr_u2020_ = 0.286;
   private static final double spr_u2026_ = 0.45;
   private static final double spr_u203C_ = 0.56;
   private static final int spr_u2031_ = 38;

   public boolean spr_u25A8__u253C_/* $VF was: spr_u25A8__u253C_*/(sprhor point, double primaryFontMin, double secondaryFontMin) throws Exception {
      double a = point.spr_u2545__u253E_(sprrjr.spr_u222F_);
      sprmnr ax;
      return (ax = this.spr_u2326__u253D_(point, primaryFontMin, secondaryFontMin, true, !Double.isNaN(a))).spr_u244A__u253C_() ? !spr_u2508__u253C_(point, -1, ax.spr_u201D_, ax.spr_u203C_) : true;
   }

   public static sprvrx spr_u250A__u253C_/* $VF was: spr_u250A__u253C_*/(sprvrx texts, String text) {
      int a = text.indexOf(sprbcja.spr_u2026_);
      int ax = text.indexOf("\r");
      int axx = text.indexOf("\n");
      if (a != -1 && a < ax && a < axx) {
         texts.add(text.substring(0, 0 + a));
         text = text.substring(a + 2);
         spr_u250A__u253C_(texts, text);
         return texts;
      } else if (ax == -1 || ax >= axx && axx != -1) {
         if (axx != -1) {
            texts.add(text.substring(0, 0 + axx));
            text = text.substring(axx + 1);
            spr_u250A__u253C_(texts, text);
            return texts;
         } else {
            texts.add(text);
            return texts;
         }
      } else {
         texts.add(text.substring(0, 0 + ax));
         text = text.substring(ax + 1);
         spr_u250A__u253C_(texts, text);
         return texts;
      }
   }

   @Override
   public void spr_u3180__u253C_/* $VF was: spr_u3180__u253C_*/(sprhor point) throws Exception {
      sprglr a;
      if ((a = point.spr_u2593__u253E_()).spr_u2503__u253F_()) {
         sprhor var10000;
         label81: {
            ShapeType ax;
            int axx = (ax = a.spr_u2582__u2520_().getShapeType()) != ShapeType.RECTANGLE && ax != ShapeType.ROUND_CORNER_RECTANGLE && ax != ShapeType.ELLIPSE ? 1 : 0;
            int axxx = !spr_u222E__u253D_(a.spr_u2046__u253F_() * 1.1 / a.spr_u2122__u253E_()) && !spr_u222E__u253D_(a.spr_u2584__u253E_() * 1.1 / a.spr_u2449__u253F_()) ? 0 : 1;
            if (axx != 0 && axxx != 0 && !a.spr_u322F__u20E0__u253F_() && !a.spr_u2529__u253F_()) {
               double axxxx = point.spr_u2545__u253E_(sprrjr.spr_u2026_);
               double axxxxx = point.spr_u2545__u253E_(sprrjr.spr_u2505_);
               sprmnr axxxxxx = this.spr_u2326__u253D_(point, axxxx, axxxxx, true, true);
               sprzlr axxxxxxx = sprzlr.spr_u224C__u253E_(a.spr_uFE3C__u253F_().spr_u2030__u2540_().spr_u2339__u3180_());

               while (!axxxxxx.spr_u244A__u253C_()) {
                  if (!spr_u2504__u253D_(point, 1, true, true, true)) {
                     var10000 = point;
                     break label81;
                  }

                  axxxxxx = this.spr_u2326__u253D_(point, axxxx, axxxxx, true, true);
                  sprzlr axxxxxxxx;
                  if (!((axxxxxxxx = sprzlr.spr_u224C__u253E_(a.spr_uFE3C__u253F_().spr_u2030__u2540_().spr_u2339__u3180_())).spr_u222B__u00AC_() > axxxxxxx.spr_u222B__u00AC_()) && !(axxxxxxxx.spr_u2525__uFEFF__u2014_() > axxxxxxx.spr_u2525__uFEFF__u2014_())) {
                     break;
                  }

                  axxxxxxx = axxxxxxxx;
                  if (axxxxxx.spr_u244A__u253C_()) {
                     spr_u2508__u253C_(point, -1, true, true);
                     this.spr_u2326__u253D_(point, axxxx, axxxxx, true, true);
                  }
               }
            }

            var10000 = point;
         }

         if (!Double.isNaN(var10000.spr_u2545__u253E_(sprrjr.spr_u222F_)) && !Double.isNaN(point.spr_u2545__u253E_(sprrjr.spr_u2026_)) && this.spr_uFE34__u253C_(point).spr_u215C__u253C_()) {
            spremr var34 = a.spr_uFE3C__u253F_();
            sprxbca var25 = var34.spr_u2030__u2540_();
            sprphja var35 = var34.spr_u2030__u2540_().spr_u2339__u3180_();
            double var26 = var35.spr_u2525__uFEFF__u2014_();
            double ax = var35.spr_u222B__u00AC_();
            if (var26 != 0.0 && ax != 0.0) {
               var26 += var25.getMarginTop() + var25.getMarginBottom();
               double axx = Math.min(point.spr_u2531__u2042_().spr_u2551__u253D_(sprrjr.spr_u222F_), point.spr_u251E__u253E_(sprrjr.spr_u222F_));
               var26 = Math.min(var26, axx);
               double axxx = a.spr_u2449__u253F_() / a.spr_u2159__u253F_();
               if ((var26 = var26 / axxx / point.spr_u2592__u253D_().spr_u3180__u253D_()) < point.spr_u2545__u253E_(sprrjr.spr_u222F_)) {
                  int axxxx = 1;
                  Iterator axxxxx = this.spr_u2593__u00A7_().iterator();

                  int var36;
                  while (true) {
                     if (!axxxxx.hasNext()) {
                        var36 = axxxx;
                        break;
                     }

                     sprhor axxxxxx = (sprhor)axxxxx.next();
                     if (var26 < a.spr_u06E9__u253E_()) {
                        byte var31;
                        var36 = var31 = 0;
                        break;
                     }
                  }

                  if (var36 != 0) {
                     Iterator var37 = axxxxx = this.spr_u2593__u00A7_().iterator();

                     while (var37.hasNext()) {
                        sprhor var33 = (sprhor)axxxxx.next();
                        var37 = axxxxx;
                        double axxxxxx = (var33.spr_u2593__u253E_().spr_u2159__u253F_() - var26 * var33.spr_u2592__u253D_().spr_u3180__u253D_()) / 2.0;
                        var33.spr_u2593__u253E_().spr_u2580__u253F_(var26);
                        var33.spr_u2593__u253E_().spr_u00A7__u253E_(0.0, axxxxxx);
                     }
                  }
               }
            }
         }
      }
   }

   public double spr_u2021__u253D_/* $VF was: spr_u2021__u253D_*/(sprhor point) throws Exception {
      double a = point.spr_u2545__u253E_(sprrjr.spr_u2026_);
      double ax = point.spr_u2545__u253E_(sprrjr.spr_u2505_);
      double axx;
      if (!Double.isNaN(axx = point.spr_u2545__u253E_(sprrjr.spr_u222F_))
         && Double.isNaN(a)
         && Double.isNaN(ax)
         && point.spr_u2593__u253E_().spr_u2503__u253F_()
         && point.spr_u2593__u253E_().spr_u2545__u253D_() != 0.0
         && point.spr_u2593__u253E_().spr_u06E9__u253E_() != 0.0) {
         this.spr_u21C6__u253C_(point);
         spremr axxx = point.spr_u2593__u253E_().spr_uFE3C__u253F_();
         sprnqr axxxx = this.spr_uFE34__u253C_(point);
         sprxbca axxxxx = axxx.spr_u2030__u2540_();
         sprphja var10000 = axxx.spr_u2030__u2540_().spr_u2339__u3180_();
         double axxxxxx = var10000.spr_u2525__uFEFF__u2014_();
         double axxxxxxx = var10000.spr_u222B__u00AC_();
         if (axxxxxx != 0.0 && axxxxxxx != 0.0) {
            axxxxxx += axxxxx.getMarginTop() + axxxxx.getMarginBottom();
            axxxxxxx += axxxxx.getMarginLeft() + axxxxx.getMarginRight();
            double axxxxxxxx;
            double axxxxxxxxx = (axxxxxxxx = point.spr_u2593__u253E_().spr_u2449__u253F_()) / point.spr_u2593__u253E_().spr_u2159__u253F_();
            double axxxxxxxxxx = point.spr_u251E__u253E_(sprrjr.spr_u222F_);
            sprhor var24;
            if (!axxxx.spr_u215C__u253C_()) {
               axxxxxx = Math.min(axxxxxx, axxxxxxxxxx);
               var24 = point;
            } else {
               if (axxxxxx > axxxxxxxxxx) {
                  point.spr_u215A__u253D_(sprrjr.spr_u222F_, axxxxxx, true);
               }

               var24 = point;
            }

            var24.spr_u2593__u253E_().spr_u2511__u253F_(true);
            if (axx >= axxxxxxxx) {
               return axxxxxx / axxxxxxxxx;
            }
         }
      }

      point.spr_u2593__u253E_().spr_u2511__u253F_(false);
      return 0.0;
   }

   @Override
   public boolean spr_u252F__u253C_/* $VF was: spr_u252F__u253C_*/() {
      return true;
   }

   public static sprnqr spr_u2578__u253C_/* $VF was: spr_u2578__u253C_*/(sprhor point) {
      double a;
      if ((a = spr_u222B__u253D_(sprrjr.spr_u2026_, point)) == 0.0 && !point.spr_u2476__u253E_(sprrjr.spr_u2026_)) {
         a = sprdqr.spr_u253F__u253D_(38.0);
         point.spr_u232E__u253E_(sprrjr.spr_u2026_, a);
      }

      double ax = point.spr_u2476__u253E_(sprrjr.spr_u2505_) ? spr_u222B__u253D_(sprrjr.spr_u2505_, point) : sprrgga.spr_u2328__u203B__uFEFF__u2014_(a * 0.78);
      return new sprnqr(a, ax);
   }

   @Override
   public void spr_u2155__u253C_/* $VF was: spr_u2155__u253C_*/() throws DocumentEditException {
      Iterator a = this.spr_u2593__u00A7_().iterator();

      while (a.hasNext()) {
         sprhor ax;
         sprhor var10000 = ax = (sprhor)a.next();
         var10000.spr_u2593__u253E_().spr_u252D__u253D_(this.spr_u233E__u253C_().spr_u322D__u20DF__u253C_());
         spremr axx;
         if ((axx = var10000.spr_u2593__u253E_().spr_uFE3C__u253F_()) != null && ax.spr_u2103__u253D_().size() > 0) {
            axx.spr_u2023__u253F_(new sprxbca(axx));
            int axxx = spr_u2339__u253C_(ax.spr_u2103__u253D_());
            sprxbca axxxx = axx.spr_u2030__u2540_();
            int axxxxx = 0;

            for (Object __recoveredObject217 : ax.spr_u2103__u253D_()) { sprmpr axxxxxx = (sprmpr)__recoveredObject217;
               int axxxxxxx = this.spr_u233E__u253C_().spr_uFE3B__u253D_() <= axxxxxx.spr_u203C__u2508_() - axxx + 1 ? 1 : 0;
               if (axxxxxxx != 0) {
                  axxxxx = 1;
               }

               for (Object __recoveredObject223 : axxxxxx.spr_u25D0__u253C_().spr_u00A9__u253F_().getParagraphs()) { ParagraphEx axxxxxxxx = (ParagraphEx)__recoveredObject223;
                  ParagraphEx axxxxxxxxx = null;

                  label112: {
                     try {
                        axxxxxxxxx = new ParagraphEx(axxxxxxxx);
                     } catch (Exception var14) {
                        var14.printStackTrace();
                        break label112;
                     }

                  }

                  axx.spr_u2030__u2540_().getParagraphs().append(axxxxxxxxx);
                  TextParagraphProperties axxxxxxxxxx = axxxxxxxxx.getParagraphProperties();
                  if (Float.isNaN(axxxxxxxxxx.getSpaceAfter())) {
                     axxxxxxxxxx.setSpaceAfter((float)(axxxxxxx == 0 ? this.spr_u233E__u253C_().spr_u232E__u253C_() : this.spr_u233E__u253C_().spr_u2505__u253C_()));
                  }

                  if (Float.isNaN(axxxxxxxxxx.getSpaceBefore())) {
                     axxxxxxxxxx.setSpaceBefore(0.0F);
                  }

                  if (Float.isNaN(axxxxxxxxxx.spr_u2546__u3027_())) {
                     axxxxxxxxxx.spr_u222B__u3028_((float)(axxxxxxx == 0 ? this.spr_u233E__u253C_().spr_u2500__u253D_() : this.spr_u233E__u253C_().spr_u203B__u253C_()));
                  }

                  if (axxxxxxx != 0) {
                     axxxxxxxxxx.setTextTextBulletType(TextBulletType.SYMBOL);
                     axxxxxxxxxx.setBulletChar('•');
                  }

                  if (axxxxxxxxxx.spr_u203C_ == TextAlignmentType.NONE) {
                     axxxxxxxxxx.setAlignment(spr_u2103__u253C_(ax.spr_u2103__u253D_().size() == 1 && axxxxxxx == 0 ? this.spr_u233E__u253C_().spr_u2158__u253C_() : this.spr_u233E__u253C_().spr_u2519__u253D_()));
                  }
               }
            }

            axxxx.spr_u2595__u3028_(TriState.FALSE);
            if (axxxxx != 0) {
               axxxx.setAnchoringType(spr_u258D__u253C_(this.spr_u233E__u253C_().spr_u222D__u253D_()));
               axxxx.spr_u322E__u20DE__u3028_(this.spr_u233E__u253C_().spr_u2525__u253C_() ? TriState.TRUE : TriState.FALSE);
               var10000 = ax;
            } else {
               axxxx.setAnchoringType(spr_u258D__u253C_(this.spr_u233E__u253C_().spr_u322B__u20E1__u253C_()));
               axxxx.spr_u322E__u20DE__u3028_(this.spr_u233E__u253C_().spr_u2021__u253C_() ? TriState.TRUE : TriState.FALSE);
               var10000 = ax;
            }

            sprxbca var15;
            if ((var15 = ((sprmpr)var10000.spr_u2103__u253D_().get(0)).spr_u25D0__u253C_().spr_u00A9__u253F_()).getAnchoringType() != TextAnchorType.NONE) {
               axxxx.setAnchoringType(var15.getAnchoringType());
            }

            if (var15.spr_u2515__u3028_() != TriState.NULL) {
               axxxx.spr_u322E__u20DE__u3028_(var15.spr_u2515__u3028_());
            }

            axxxx.spr_u2447__u25D1_(0.1F);
            axxxx.setWordWrap(true);
            axxxx.setAutofitType(TextAutofitType.NONE);
            if (var15.spr_u00AC_ != VerticalTextType.NONE) {
               axxxx.spr_u00AC_ = var15.spr_u00AC_;
            } else {
               axxxx.spr_u00AC_ = this.spr_u233E__u253C_().spr_u2243__u253C_() ? VerticalTextType.VERTICAL : VerticalTextType.HORIZONTAL;
            }
         }
      }
   }

   @Override
   public boolean spr_u2501__u253C_/* $VF was: spr_u2501__u253C_*/(sprrjr type) {
      return type == sprrjr.spr_u2026_ || type == sprrjr.spr_u2505_ || type == sprrjr.spr_u2018_ || type == sprrjr.spr_u201C_ || type == sprrjr.spr_u232D_ || type == sprrjr.spr_u2023_;
   }

   @Override
   public boolean spr_u2554__u253C_/* $VF was: spr_u2554__u253C_*/(sprhor point) throws Exception {
      point.spr_u2593__u253E_().spr_uFE3C__u2540_(point.spr_u2551__u253D_(sprrjr.spr_u2031_));
      if (point.spr_u2476__u253E_(sprrjr.spr_u2031_)) {
         point.spr_u2593__u253E_().spr_uFE3C__u2540_(point.spr_u2593__u253E_().spr_u2545__u253D_() + point.spr_u2551__u253D_(sprrjr.spr_u2326_));
      }

      point.spr_u2593__u253E_().spr_u2580__u253F_(point.spr_u2551__u253D_(sprrjr.spr_u222F_));
      if (point.spr_u2476__u253E_(sprrjr.spr_u222F_)) {
         point.spr_u2593__u253E_().spr_u2580__u253F_(point.spr_u2593__u253E_().spr_u06E9__u253E_() + point.spr_u2551__u253D_(sprrjr.spr_u2020_));
      }

      if (!point.spr_u2593__u253E_().spr_u2529__u253F_()) {
         double a = this.spr_u2021__u253D_(point);
         if (point.spr_u2593__u253E_().spr_u2529__u253F_() && a > point.spr_u2551__u253D_(sprrjr.spr_u222F_)) {
            point.spr_u232E__u253E_(sprrjr.spr_u222F_, a);
            point.spr_u2593__u253E_().spr_u2580__u253F_(point.spr_u2551__u253D_(sprrjr.spr_u222F_));
         }
      }

      sprphr var7;
      if (point.spr_u222F__u2026_() != null && point.spr_u222F__u2026_().spr_u222F__u2026_() != null && (var7 = spresca.spr_u2527__u2158_(point.spr_u222F__u2026_().spr_u222F__u2026_().spr_u250F_(), sprphr.class)) != null && !var7.spr_u250A__u253D_()
         )
       {
         return true;
      } else {
         double var8 = point.spr_u2545__u253E_(sprrjr.spr_u2026_);
         double a = point.spr_u2545__u253E_(sprrjr.spr_u2505_);
         sprmnr ax;
         sprmnr var10000 = ax = this.spr_u2326__u253D_(point, var8, a, true, true);

         while (var10000.spr_u244A__u253C_() && spr_u2508__u253C_(point, -1, ax.spr_u201D_, ax.spr_u203C_)) {
            var10000 = ax = this.spr_u2326__u253D_(point, var8, a, true, true);
         }

         return true;
      }
   }

   @Override
   public boolean spr_u2556__u253C_/* $VF was: spr_u2556__u253C_*/() {
      return true;
   }

   private /* synthetic */ sprhqr spr_u233E__u253C_() {
      return (sprhqr)this.spr_u322D__u20DF__u224B_();
   }
   private static TextAlignmentType spr_u2103__u253C_/* $VF was: spr℃┼ */(sprwir alignment) {
      switch (sprvqr.spr_u201D_[alignment.ordinal()]) {
         case 1:

            return TextAlignmentType.LEFT;
         case 2:
            return TextAlignmentType.CENTER;
         case 3:
            return TextAlignmentType.RIGHT;
         default:
            return TextAlignmentType.NONE;
      }
   }

   private int spr_u2120__u253C_/* $VF was: spr℠┼ */(sproor collection, int primaryMinLevel) {
      int a = Integer.MAX_VALUE;

      for (Object __recoveredObject366 : collection) { sprmpr ax = (sprmpr)__recoveredObject366;
         int axx = this.spr_u233E__u253C_/* $VF was: spr⌾┼ */().spr_uFE3B__u253D_/* $VF was: spr︻┽ */() <= ax.spr_u203C__u2508_/* $VF was: spr‼┈ */() - primaryMinLevel + 1 ? 1 : 0;
         if (axx != 0 && a > ax.spr_u203C__u2508_/* $VF was: spr‼┈ */()) {
            a = ax.spr_u203C__u2508_/* $VF was: spr‼┈ */();
         }
      }

      return a == Integer.MAX_VALUE ? 0 : a;
   }

   private static int spr_u2339__u253C_/* $VF was: spr⌹┼ */(sproor collection) {
      if (collection.size() == 0) {
         return 0;
      }

      int a = Integer.MAX_VALUE;

      for (Object __recoveredObject383 : collection) { sprmpr ax = (sprmpr)__recoveredObject383;
         if (a > ax.spr_u203C__u2508_/* $VF was: spr‼┈ */()) {
            a = ax.spr_u203C__u2508_/* $VF was: spr‼┈ */();
         }
      }

      return a;
   }

   private static double spr_u222B__u253D_/* $VF was: spr∫┽ */(sprrjr type, sprhor point) {
      return sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(sprdqr.spr_u21A0__u253E_/* $VF was: spr↠┾ */(point.spr_u2551__u253D_/* $VF was: spr║┽ */(type)));
   }

   private static boolean spr_u2508__u253C_/* $VF was: spr┈┼ */(sprhor point, int inc, boolean primary, boolean secondary) {
      return spr_u2504__u253D_/* $VF was: spr┄┽ */(point, inc, (boolean)primary, (boolean)secondary, false);
   }

   private static TextAnchorType spr_u258D__u253C_/* $VF was: spr▍┼ */(sprior alignment) {
      switch (sprvqr.spr_u2031_[alignment.ordinal()]) {
         case 1:

            return TextAnchorType.TOP;
         case 2:
            return TextAnchorType.CENTER;
         case 3:
            return TextAnchorType.BOTTOM;
         default:
            return TextAnchorType.NONE;
      }
   }

   private static double spr_u25D1__u253C_/* $VF was: spr◑┼ */(int fontSize) {
      double a = 4.5;
      double ax = 4.5;
      int[] var10000 = new int[4];
      boolean var10002 = true;
      var10000[0] = 11;
      var10000[1] = 15;
      var10000[2] = 19;
      var10000[3] = 27;
      int[] axx = var10000;
      int axxx = var10000.length;

      int axxxx;
      for (int var10 = axxxx = 0; var10 < axxx; var10 = axxxx) {
         int axxxxx = axx[axxxx];
         if (fontSize <= axxxxx) {
            break;
         }

         axxxx++;
         ax += a;
      }

      return ax;
   }

   private sprnqr spr_uFE34__u253C_/* $VF was: spr︴┼ */(sprhor point) throws Exception {
      sprnqr a = spr_u2578__u253C_/* $VF was: spr╸┼ */(point);
      int ax = spr_u2339__u253C_/* $VF was: spr⌹┼ */(point.spr_u2103__u253D_/* $VF was: spr℃┽ */());
      sprnqr axx = new sprnqr(a.spr_u203C__u253C_/* $VF was: spr‼┼ */(), a.spr_u2122__u253C_/* $VF was: spr™┼ */());
      spremr axxx;
      if ((axxx = point.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_uFE3C__u253F_/* $VF was: spr︼┿ */()) != null && point.spr_u2103__u253D_/* $VF was: spr℃┽ */().size() > 0) {
         ParagraphCollection axxxx = axxx.spr_u2030__u2540_/* $VF was: spr‰╀ */().getParagraphs();
         int axxxxx = 0;
         double axxxxxx = Double.NaN;
         int axxxxxxx = 0;

         for (Object __recoveredObject453 : point.spr_u2103__u253D_/* $VF was: spr℃┽ */()) { sprmpr axxxxxxxx = (sprmpr)__recoveredObject453;
            int axxxxxxxxx = this.spr_u233E__u253C_/* $VF was: spr⌾┼ */().spr_uFE3B__u253D_/* $VF was: spr︻┽ */() <= axxxxxxxx.spr_u203C__u2508_/* $VF was: spr‼┈ */() - ax + 1 ? 1 : 0;
            int axxxxxxxxxx = this.spr_u2120__u253C_/* $VF was: spr℠┼ */(point.spr_u2103__u253D_/* $VF was: spr℃┽ */(), ax);

            int axxxxxxxxxxx;
            for (int var10000 = axxxxxxxxxxx = 0;
               var10000 < axxxxxxxx.spr_u25D0__u253C_/* $VF was: spr◐┼ */().spr_u00A9__u253F_/* $VF was: spr©┿ */().getParagraphs().getCount() && axxxxx < axxxx.getCount();
               var10000 = ++axxxxxxxxxxx
            ) {
               ParagraphEx axxxxxxxxxxxx = axxxxxxxx.spr_u25D0__u253C_/* $VF was: spr◐┼ */().spr_u00A9__u253F_/* $VF was: spr©┿ */().getParagraphs().get(axxxxxxxxxxx);
               ParagraphEx axxxxxxxxxxxxx = axxxx.get(axxxxx);
               double axxxxxxxxxxxxxx = a.spr_u203C__u253C_/* $VF was: spr‼┼ */();

               int axxxxxxxxxxxxxxx;
               for (var10000 = axxxxxxxxxxxxxxx = 0; var10000 < axxxxxxxxxxxxx.getTextRanges().getCount(); var10000 = axxxxxxxxxxxxxxx) {
                  PortionEx axxxxxxxxxxxxxxxx = axxxxxxxxxxxx.getTextRanges().get(axxxxxxxxxxxxxxx);
                  PortionEx axxxxxxxxxxxxxxxxx = axxxxxxxxxxxxx.getTextRanges().get(axxxxxxxxxxxxxxx);
                  if (Double.isNaN(axxxxxxxxxxxxxx = axxxxxxxxxxxxxxxx.getFormat().getFontHeight())) {
                     axxxxxxxxxxxxxx = axxxxxxxxx != 0 ? a.spr_u2122__u253C_/* $VF was: spr™┼ */() : a.spr_u203C__u253C_/* $VF was: spr‼┼ */();
                     if (axxxxxxxxxxxxxx == 0.0) {
                        axxxxxxxxxxxxxx = 65.0;
                     }

                     if (axxxxxxxxxxxxxx > 0.0) {
                        sprgeja axxxxxxxxxxxxxxxxxx;
                        spremr var54;
                        if (axxx.getShapeType() == ShapeType.TWO_SAMESIDE_ROUND_CORNER_RECTANGLE && axxx.getRotation() == 90.0F) {
                           axxxxxxxxxxxxxxxxxx = new sprgeja(axxx.getTop(), axxx.getLeft(), axxx.getFrame().getHeight(), axxx.getFrame().getWidth());
                           var54 = axxx;
                        } else {
                           axxxxxxxxxxxxxxxxxx = new sprgeja(axxx.getLeft(), axxx.getTop(), axxx.getFrame().getWidth(), axxx.getFrame().getHeight());
                           var54 = axxx;
                        }

                        String axxxxxxxxxxxxxxxxxxx = var54.getSlide()
                           .getTheme()
                           .getFontScheme()
                           .getMinorFont()
                           .spr_u2013__u2157_/* $VF was: spr–⅗ */(axxx.spr_u2030__u2540_/* $VF was: spr‰╀ */().spr_u257D__u3028_/* $VF was: spr╽〨 */().getFirstTextRange().getLanguage());
                        sprfrja axxxxxxxxxxxxxxxxxxxx = sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(new sprvkja(1, 1));
                        String axxxxxxxxxxxxxxxxxxxxx = axxx.spr_u2030__u2540_/* $VF was: spr‰╀ */().getText();
                        sprvrx axxxxxxxxxxxxxxxxxxxxxx = new sprvrx();
                        if (axxx.getShapeType() == ShapeType.ELLIPSE) {
                           int axxxxxxxxxxxxxxxxxxxxxxx;
                           for (int var55 = axxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxx.indexOf(" "); var55 != -1; var55 = axxxxxxxxxxxxxxxxxxxxxxx) {
                              axxxxxxxxxxxxxxxxxxxxxx.add(axxxxxxxxxxxxxxxxxxxxx.substring(0, 0 + axxxxxxxxxxxxxxxxxxxxxxx));
                              axxxxxxxxxxxxxxxxxxxxxxx = (axxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxx.substring(axxxxxxxxxxxxxxxxxxxxxxx + 1)).indexOf(" ");
                           }

                           axxxxxxxxxxxxxxxxxxxxxx.add(axxxxxxxxxxxxxxxxxxxxx);
                           sprphja axxxxxxxxxxxxxxxxxxxxxxxx = sprmkba.spr_u2511__u322B__u20E1_/* $VF was: spr┑㈫⃡ */(
                              sprhhp.spr_u2554__u2520_/* $VF was: spr╔┠ */(axxxxxxxxxxxxxxxxxxx, (float)axxxxxxxxxxxxxx * 4.0F / 3.0F),
                              axxxxxxxxxxxxxxxxxxxxxx.get(0).toString()
                           );
                           axxxxxxxxxxxxxxxxxxxxx = String.valueOf(axxxxxxxxxxxxxxxxxxxxxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(0));
                           if (axxxxxxxxxxxxxxxxxxxxxx.size() > 4) {
                              axxxxxxxxxxxxxxxxxx.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(1.414F * axxxxxxxxxxxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F);
                              axxxxxxxxxxxxxxxxxx.spr_u2581__u2539_/* $VF was: spr▁┹ */(1.414F * axxxxxxxxxxxxxxxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0F);
                           }

                           axxxxxxxxxxxxxxxxxx.spr_u2581__u2539_/* $VF was: spr▁┹ */(axxxxxxxxxxxxxxxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / axxxxxxxxxxxxxxxxxxxxxx.size());

                           int axxxxxxxxxxxxxxxxxxxxxxxxx;
                           for (int var56 = axxxxxxxxxxxxxxxxxxxxxxxxx = 0; var56 < axxxxxxxxxxxxxxxxxxxxxx.size(); var56 = ++axxxxxxxxxxxxxxxxxxxxxxxxx) {
                              if (axxxxxxxxxxxxxxxxxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                 < sprmkba.spr_u2511__u322B__u20E1_/* $VF was: spr┑㈫⃡ */(
                                       sprhhp.spr_u2554__u2520_/* $VF was: spr╔┠ */(axxxxxxxxxxxxxxxxxxx, (float)axxxxxxxxxxxxxx * 4.0F / 3.0F),
                                       axxxxxxxxxxxxxxxxxxxxxx.get(axxxxxxxxxxxxxxxxxxxxxxxxx).toString()
                                    )
                                    .spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
                                 axxxxxxxxxxxxxxxxxxxxx = String.valueOf(axxxxxxxxxxxxxxxxxxxxxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(axxxxxxxxxxxxxxxxxxxxxxxxx));
                              }
                           }
                        } else if (axxxxxxxxxxxxxxxxxxxxx.indexOf(sprbcja.spr_u2026_) != -1
                           || axxxxxxxxxxxxxxxxxxxxx.indexOf("\r") != -1
                           || axxxxxxxxxxxxxxxxxxxxx.indexOf("\n") != -1) {
                           axxxxxxxxxxxxxxxxxxxxxx = spr_u250A__u253C_/* $VF was: spr┊┼ */(axxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxx);
                           sprphja axxxxxxxxxxxxxxxxxxxxxxx = sprmkba.spr_u2511__u322B__u20E1_/* $VF was: spr┑㈫⃡ */(
                              sprhhp.spr_u2554__u2520_/* $VF was: spr╔┠ */(axxxxxxxxxxxxxxxxxxx, (float)axxxxxxxxxxxxxx * 4.0F / 3.0F),
                              axxxxxxxxxxxxxxxxxxxxxx.get(0).toString()
                           );
                           axxxxxxxxxxxxxxxxxxxxx = String.valueOf(axxxxxxxxxxxxxxxxxxxxxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(0));
                           var10000 = 0;
                           axxxxxxxxxxxxxxxxxx.spr_u2581__u2539_/* $VF was: spr▁┹ */(axxxxxxxxxxxxxxxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / axxxxxxxxxxxxxxxxxxxxxx.size());

                           for (int var50 = 0; var10000 < axxxxxxxxxxxxxxxxxxxxxx.size(); var10000 = ++var50) {
                              if (axxxxxxxxxxxxxxxxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                 < sprmkba.spr_u2511__u322B__u20E1_/* $VF was: spr┑㈫⃡ */(
                                       sprhhp.spr_u2554__u2520_/* $VF was: spr╔┠ */(axxxxxxxxxxxxxxxxxxx, (float)axxxxxxxxxxxxxx * 4.0F / 3.0F),
                                       axxxxxxxxxxxxxxxxxxxxxx.get(var50).toString()
                                    )
                                    .spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
                                 axxxxxxxxxxxxxxxxxxxxx = String.valueOf(axxxxxxxxxxxxxxxxxxxxxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(var50));
                              }
                           }

                           if (axxxxxxxxx == 0) {
                              axxxxxxxxxxxxxxxxxxxxx = String.valueOf(axxxxxxxxxxxxxxxxxxxxxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(0));
                           }
                        }

                        sprphja axxxxxxxxxxxxxxxxxxxxxxx = sprmkba.spr_u2511__u322B__u20E1_/* $VF was: spr┑㈫⃡ */(
                           sprhhp.spr_u2554__u2520_/* $VF was: spr╔┠ */(axxxxxxxxxxxxxxxxxxx, (float)axxxxxxxxxxxxxx * 4.0F / 3.0F), axxxxxxxxxxxxxxxxxxxxx
                        );
                        double axxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxx;
                        int axxxxxxxxxxxxxxxxxxxxxxxxx = 0;
                        if (axxx.spr_u2122_ != null && axxx.spr_u2122_.spr_u2042_ != null && sprkqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("z4e%o5y").equals(axxx.spr_u2122_.spr_u2042_.spr_u2031_)) {
                           axxxxxxxxxxxxxxxxxxxxxxxxx = 1;
                        }

                        label302: {
                           if (axxxxxxxxxxxxxxxxxxxxx.indexOf(" ") == -1 && axxxxxxxxxxxxxxxxxxxxxxxxx != 0) {
                              sprphja var60 = axxxxxxxxxxxxxxxxxxxxxxx;

                              while (
                                 var60.spr_u222B__u00AC_/* $VF was: spr∫¬ */() > axxxxxxxxxxxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                    && axxxxxxxxxxxxxxxxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * axxxxxxxxxxxxxxxxxxxxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                                       > axxxxxxxxxxxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * axxxxxxxxxxxxxxxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                              ) {
                                 axxxxxxx = 1;
                                 axxxxxxxxxxxxxx--;
                                 sprhhp var49;
                                 var60 = axxxxxxxxxxxxxxxxxxxxxxx = sprmkba.spr_u2511__u322B__u20E1_/* $VF was: spr┑㈫⃡ */(
                                    var49 = sprhhp.spr_u2554__u2520_/* $VF was: spr╔┠ */(axxxxxxxxxxxxxxxxxxx, (float)axxxxxxxxxxxxxx * 4.0F / 3.0F),
                                    axxxxxxxxxxxxxxxxxxxxx
                                 );
                                 var60.spr_u2581__u2539_/* $VF was: spr▁┹ */(var49.spr_u252F__u2013_/* $VF was: spr┯– */() * 1.2F);
                              }

                              if (axxxxxxxxxxxxxxxxxxxxxxxx > axxxxxxxxxxxxxx) {
                                 axxxxxxxxxxxxxx++;
                                 var10000 = axxxxxxxxx;
                                 break label302;
                              }
                           } else {
                              sprphja var58 = axxxxxxxxxxxxxxxxxxxxxxx;

                              while (
                                 var58.spr_u222B__u00AC_/* $VF was: spr∫¬ */() > axxxxxxxxxxxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                    || axxxxxxxxxxxxxxxxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() < axxxxxxxxxxxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                       && axxxxxxxxxxxxxxxxxxxxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > axxxxxxxxxxxxxxxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                                       && axxxxxxxxxxxxxxxxxxxxx.indexOf(" ") != -1
                              ) {
                                 axxxxxxx = 1;
                                 axxxxxxxxxxxxxx--;
                                 if (axxxxxxxxxxxxxxxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > axxxxxxxxxxxxxxxxxxxxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 2.0F
                                    && axxxxxxxxxxxxxxxxxxxxx.indexOf(" ") != -1) {
                                    axxxxxxxxxxxxxxxxxx.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(axxxxxxxxxxxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 2.0F);
                                 }

                                 if (0.0 <= axxxxxxxxxxxxxx && axxxxxxxxxxxxxx <= 1.0) {
                                    var10000 = axxxxxxxxx;
                                    break label302;
                                 }

                                 if (axxxxxxxxxxxxxx <= 0.0) {
                                    axxxxxxxxxxxxxx = 0.5;
                                    var10000 = axxxxxxxxx;
                                    break label302;
                                 }

                                 sprhhp var48;
                                 var58 = axxxxxxxxxxxxxxxxxxxxxxx = sprmkba.spr_u2511__u322B__u20E1_/* $VF was: spr┑㈫⃡ */(
                                    var48 = sprhhp.spr_u2554__u2520_/* $VF was: spr╔┠ */(axxxxxxxxxxxxxxxxxxx, (float)axxxxxxxxxxxxxx * 4.0F / 3.0F),
                                    axxxxxxxxxxxxxxxxxxxxx
                                 );
                                 var58.spr_u2581__u2539_/* $VF was: spr▁┹ */(var48.spr_u252F__u2013_/* $VF was: spr┯– */() * 1.2F);
                              }
                           }

                           var10000 = axxxxxxxxx;
                        }

                        if (var10000 != 0) {
                           a = new sprnqr(axxxxxxxxxxxxxx, a.spr_u2122__u253C_/* $VF was: spr™┼ */());
                        } else {
                           a = new sprnqr(a.spr_u203C__u253C_/* $VF was: spr‼┼ */(), axxxxxxxxxxxxxx);
                        }
                     }
                  } else {
                     if (axxxxxxxxxxxxxxx == 0) {
                        axxxxxx = axxxxxxxxxxxxxx;
                     }

                     a.spr_u215A__u253C_/* $VF was: spr⅚┼ */(true);
                  }

                  axxxxxxxxxxxxxxx++;
                  axxxxxxxxxxxxxxxxx.getFormat().setFontHeight((float)axxxxxxxxxxxxxx);
               }

               if (Double.isNaN(axxxxxxxxxxxx.getParagraphProperties().getDefaultTabSize())) {
                  axxxxxxxxxxxxx.getParagraphProperties().setDefaultTabSize((float)(axxxxxxxxxxxxxx / 0.286));
                  var10000 = axxxxxxxxx;
               } else {
                  axxxxxxxxxxxxx.getParagraphProperties().setDefaultTabSize(axxxxxxxxxxxx.getParagraphProperties().getDefaultTabSize());
                  var10000 = axxxxxxxxx;
               }

               if (var10000 != 0) {
                  axxxxxxxxxxxxxxx = (short)Math.max(0, axxxxxxxx.spr_u203C__u2508_/* $VF was: spr‼┈ */() - axxxxxxxxxx);
                  double axxxxxxxxxxxxxxxx = spr_u25D1__u253C_/* $VF was: spr◑┼ */((int)axxxxxxxxxxxxxx);
                  axxxxxxxxxxxxx.getParagraphProperties().spr_u233B_ = (short)axxxxxxxxxxxxxxx;
                  axxxxxxxxxxxxx.getParagraphProperties().spr_u2018_ = (float)((axxxxxxxxxxxxxxx + 1) * axxxxxxxxxxxxxxxx);
                  axxxxxxxxxxxxx.getParagraphProperties().spr_u2021_ = (float)(-axxxxxxxxxxxxxxxx);
               } else {
                  axxxxxxxxxxxxx.getParagraphProperties().spr_u233B_ = 0;
               }

               axxxxx++;
            }
         }

         if (a.spr_u215C__u253C_/* $VF was: spr⅜┼ */() && point.spr_u2541__u253E_/* $VF was: spr╁┾ */() != null && !Double.isNaN(axxxxxx)) {
            spryjr[] var33;
            int axxxxxxxx = (var33 = point.spr_u2541__u253E_/* $VF was: spr╁┾ */().spr_u258B__u253E_/* $VF was: spr▋┾ */()).length;

            int var37;
            for (int var62 = var37 = 0; var62 < axxxxxxxx; var62 = ++var37) {
               spryjr var39;
               if ((var39 = var33[var37]).spr_u250B__u253E_/* $VF was: spr┋┾ */() == sprrjr.spr_u2026_) {
                  double axxxxxxxxx = point.spr_u2579__u253E_/* $VF was: spr╹┾ */(var39);
                  double var43 = sprdqr.spr_u253F__u253D_/* $VF was: spr┿┽ */(axxxxxx) * axxxxxxxxx;
                  double axxxxxxxxxx = point.spr_u2242__u253E_/* $VF was: spr≂┾ */(var39.spr_u250B__u253E_/* $VF was: spr┋┾ */()) * axxxxxxxxx;
                  if (spr_u222F__u253C_/* $VF was: spr∯┼ */(var43, axxxxxxxxxx)) {
                     point.spr_u232E__u253E_/* $VF was: spr⌮┾ */(var39.spr_u2583_/* $VF was: spr▃ */(), var43);
                  }
               }
            }
         }

         double axxxxxxxx = a.spr_u203C__u253C_/* $VF was: spr‼┼ */();
         sprhor var63;
         if (axxx.spr_u2030__u2540_/* $VF was: spr‰╀ */().getTextRange() != null && !Double.isNaN(axxx.spr_u2030__u2540_/* $VF was: spr‰╀ */().getTextRange().getFormat().getFontHeight())) {
            axxxxxxxx = a.spr_u215C__u253C_/* $VF was: spr⅜┼ */() ? axxxxxx : axxx.spr_u2030__u2540_/* $VF was: spr‰╀ */().getTextRange().getFormat().getFontHeight();
            var63 = point;
         } else {
            axxxxxxxx = a.spr_u215C__u253C_/* $VF was: spr⅜┼ */() ? axxxxxx : a.spr_u203C__u253C_/* $VF was: spr‼┼ */();
            var63 = point;
         }

         sprxbca axxxxxxxxx = ((sprmpr)var63.spr_u2103__u253D_/* $VF was: spr℃┽ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(0)).spr_u25D0__u253C_/* $VF was: spr◐┼ */().spr_u00A9__u253F_/* $VF was: spr©┿ */();
         sprxbca axxxxxxxxxx = axxx.spr_u2030__u2540_/* $VF was: spr‰╀ */();
         spremr var64;
         if (axxxxxxx != 0 && axx.spr_u203C__u253C_/* $VF was: spr‼┼ */() > 0.0) {
            double axxxxxxxxxxx = axxxxxxxx;
            if (point.spr_u2103__u253D_/* $VF was: spr℃┽ */().size() > 1) {
               axxxxxxxxxxx = a.spr_u203C__u253C_/* $VF was: spr‼┼ */();
            }

            axxxxxxxxxx.setMarginTop(
               spr_u250C__u253D_/* $VF was: spr┌┽ */(point, sprrjr.spr_u2018_, axxxxxxxx, axxxxxxxxx.getMarginTop()) * axxxxxxxxxxx / axx.spr_u203C__u253C_/* $VF was: spr‼┼ */()
            );
            axxxxxxxxxx.setMarginBottom(
               spr_u250C__u253D_/* $VF was: spr┌┽ */(point, sprrjr.spr_u201C_, axxxxxxxx, axxxxxxxxx.getMarginBottom()) * axxxxxxxxxxx / axx.spr_u203C__u253C_/* $VF was: spr‼┼ */()
            );
            axxxxxxxxxx.setMarginLeft(
               spr_u250C__u253D_/* $VF was: spr┌┽ */(point, sprrjr.spr_u232D_, axxxxxxxx, axxxxxxxxx.getMarginLeft()) * axxxxxxxxxxx / axx.spr_u203C__u253C_/* $VF was: spr‼┼ */()
            );
            axxxxxxxxxx.setMarginRight(
               spr_u250C__u253D_/* $VF was: spr┌┽ */(point, sprrjr.spr_u2023_, axxxxxxxx, axxxxxxxxx.getMarginRight()) * axxxxxxxxxxx / axx.spr_u203C__u253C_/* $VF was: spr‼┼ */()
            );
            var64 = axxx;
         } else {
            axxxxxxxxxx.setMarginTop(spr_u250C__u253D_/* $VF was: spr┌┽ */(point, sprrjr.spr_u2018_, axxxxxxxx, axxxxxxxxx.getMarginTop()));
            axxxxxxxxxx.setMarginBottom(spr_u250C__u253D_/* $VF was: spr┌┽ */(point, sprrjr.spr_u201C_, axxxxxxxx, axxxxxxxxx.getMarginBottom()));
            axxxxxxxxxx.setMarginLeft(spr_u250C__u253D_/* $VF was: spr┌┽ */(point, sprrjr.spr_u232D_, axxxxxxxx, axxxxxxxxx.getMarginLeft()));
            axxxxxxxxxx.setMarginRight(spr_u250C__u253D_/* $VF was: spr┌┽ */(point, sprrjr.spr_u2023_, axxxxxxxx, axxxxxxxxx.getMarginRight()));
            var64 = axxx;
         }

         var64.spr_u2030__u2540_/* $VF was: spr‰╀ */().spr_u251D__u3028_/* $VF was: spr┝〨 */(axxx);
      }

      return a;
   }

   private static boolean spr_u2504__u253D_/* $VF was: spr┄┽ */(sprhor point, int inc, boolean primary, boolean secondary, boolean force) {
      sprnqr a = spr_u2578__u253C_/* $VF was: spr╸┼ */(point);
      int ax = 0;
      if (primary && a.spr_u203C__u253C_/* $VF was: spr‼┼ */() > 1.0 && a.spr_u203C__u253C_/* $VF was: spr‼┼ */() < 1000.0) {
         double var11;
         double var12 = sprdqr.spr_u253F__u253D_/* $VF was: spr┿┽ */(var11 = a.spr_u203C__u253C_/* $VF was: spr‼┼ */() + inc);
         point.spr_u215A__u253D_/* $VF was: spr⅚┽ */(sprrjr.spr_u2026_, var12, (boolean)force);
         double var13 = var11 / a.spr_u203C__u253C_/* $VF was: spr‼┼ */();
         sprrjr[] var14 = new sprrjr[2];
         boolean var15 = true;
         var14[0] = sprrjr.spr_u2018_;
         var14[1] = sprrjr.spr_u201C_;
         point.spr_u2158__u253D_/* $VF was: spr⅘┽ */(var13, var14);
         point.spr_u253A__u253D_/* $VF was: spr┺┽ */();
         return !spr_u222F__u253C_/* $VF was: spr∯┼ */(point.spr_u2551__u253D_/* $VF was: spr║┽ */(sprrjr.spr_u2026_), var12);
      }

      if (secondary && a.spr_u2122__u253C_/* $VF was: spr™┼ */() > 1.0 && a.spr_u2122__u253C_/* $VF was: spr™┼ */() < 1000.0) {
         double axx;
         double axxx = sprdqr.spr_u253F__u253D_/* $VF was: spr┿┽ */(axx = a.spr_u2122__u253C_/* $VF was: spr™┼ */() + inc);
         point.spr_u215A__u253D_/* $VF was: spr⅚┽ */(sprrjr.spr_u2505_, axxx, (boolean)force);
         double var10001 = axx / a.spr_u2122__u253C_/* $VF was: spr™┼ */();
         sprrjr[] var10002 = new sprrjr[2];
         boolean var10004 = true;
         var10002[0] = sprrjr.spr_u2018_;
         var10002[1] = sprrjr.spr_u201C_;
         point.spr_u2158__u253D_/* $VF was: spr⅘┽ */(var10001, var10002);
         point.spr_u253A__u253D_/* $VF was: spr┺┽ */();
         ax |= !spr_u222F__u253C_/* $VF was: spr∯┼ */(point.spr_u2551__u253D_/* $VF was: spr║┽ */(sprrjr.spr_u2505_), axxx) ? 1 : 0;
      }

      return 0 != ax;
   }

   private sprmnr spr_u2326__u253D_/* $VF was: spr⌦┽ */(sprhor point, double primaryFontMin, double secondaryFontMin, boolean checkWidth, boolean checkHeight) throws Exception {
      this.spr_u21C6__u253C_/* $VF was: spr⇆┼ */(point);
      sprmnr a = new sprmnr(this);
      spremr ax;
      if (point.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2545__u253D_/* $VF was: spr╅┽ */() != 0.0
         && point.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u06E9__u253E_/* $VF was: spr۩┾ */() != 0.0
         && (ax = point.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_uFE3C__u253F_/* $VF was: spr︼┿ */()) != null
         && point.spr_u2103__u253D_/* $VF was: spr℃┽ */().size() > 0) {
         sprnqr axx = this.spr_uFE34__u253C_/* $VF was: spr︴┼ */(point);
         if (point.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2503__u253F_/* $VF was: spr┃┿ */()) {
            sprxbca axxx = ax.spr_u2030__u2540_/* $VF was: spr‰╀ */();
            sprzlr axxxx;
            if ((axxxx = sprzlr.spr_u224C__u253E_/* $VF was: spr≌┾ */(ax.spr_u2030__u2540_/* $VF was: spr‰╀ */().spr_u2339__u3180_/* $VF was: spr⌹ㆀ */())).spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() != 0.0
               && axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() != 0.0) {
               sprnhca var10000 = ax.spr_u2030__u2540_/* $VF was: spr‰╀ */().spr_u2326_;
               boolean axxxxx = var10000.spr_u232E__u3028_/* $VF was: spr⌮〨 */();
               boolean axxxxxx = var10000.spr_u2328__u3028_/* $VF was: spr⌨〨 */();
               axxxx.spr_u2516__u00AC_/* $VF was: spr┖¬ */(axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + axxx.getMarginLeft() + axxx.getMarginRight());
               axxxx.spr_u203C__u00A9_/* $VF was: spr‼© */(axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + axxx.getMarginTop() + axxx.getMarginBottom());
               boolean axxxxxxx = checkWidth
                  && spr_u222E__u253D_/* $VF was: spr∮┽ */(point.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2122__u253E_/* $VF was: spr™┾ */() / axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
               boolean axxxxxxxx = checkHeight
                  ? spr_u222E__u253D_/* $VF was: spr∮┽ */(point.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2449__u253F_/* $VF was: spr⑉┿ */() / axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())
                  : axxxxx;
               if (!axx.spr_u215C__u253C_/* $VF was: spr⅜┼ */() && (axxxxxxxx || axxxxxxx || axxxxxx)) {
                  if (!Double.isNaN(primaryFontMin) && sprdqr.spr_u21A0__u253E_/* $VF was: spr↠┾ */(primaryFontMin) < axx.spr_u203C__u253C_/* $VF was: spr‼┼ */()) {
                     a.spr_u201D_ = true;
                     return a;
                  }

                  if (!Double.isNaN(secondaryFontMin) && sprdqr.spr_u21A0__u253E_/* $VF was: spr↠┾ */(secondaryFontMin) < axx.spr_u2122__u253C_/* $VF was: spr™┼ */()) {
                     a.spr_u203C_ = true;
                  }
               }
            }
         }
      }

      return a;
   }

   private static double spr_u250C__u253D_/* $VF was: spr┌┽ */(sprhor point, sprrjr type, double defaultFontHeight, double overridenValue) {
      if (!Double.isNaN(overridenValue)) {
         return overridenValue;
      }

      double a = defaultFontHeight * 0.56;
      return point.spr_u2476__u253E_/* $VF was: spr⑶┾ */(type) ? spr_u222B__u253D_/* $VF was: spr∫┽ */(type, point) : a;
   }
}
