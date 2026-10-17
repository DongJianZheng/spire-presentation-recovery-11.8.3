package com.spire.presentation.packages;

import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.PathIterator;

public final class sprhbja extends sprcgja {
   public static sprhbja spr_u201D_ = new sprhbja(new sprpeja(-4194304, -4194304, 8388608, 8388608));
   private sprlmja spr_u2031_ = null;

   private sprhbja(Area area) {
      super(area);
      this.spr_u2031_ = null;
   }

   public void spr_u2510__u2339__uFEFF__u2014_/* $VF was: spr┐⌹﻿— */(sprpeja sprpeja) {
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().exclusiveOr(new Area(sprpeja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()));
   }

   public void spr_u00AE__u2154_/* $VF was: spr®⅔ */(sprfqja sprfqja) {
      if (sprfqja == null) {
         throw new sprkyja(sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Xtb`k5as.2ctzggm)5mt`{aa.wk5``by"));
      }

      if (!this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().equals(spr_u201D_.spr_u21A0__u00AC_/* $VF was: spr↠¬ */())) {
         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().transform(sprfqja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
      }
   }

   public void spr_u3181__u251C_/* $VF was: sprㆁ├ */(int i, int j) {
      this.spr_u252F__u00A9_/* $VF was: spr┯© */(i, j);
   }

   public sprgeja spr_u2516__u232E__uFEFF__u2014_/* $VF was: spr┖⌮﻿— */(sprfrja sprfrja) {
      if (sprfrja == null) {
         throw new sprkyja(sprmfka.spr_u2156__u201C_/* $VF was: spr⅖“ */("]G[ER\\YF"));
      } else {
         return new sprgeja(this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().getBounds2D());
      }
   }

   public Area spr_u21A0__u00AC_/* $VF was: spr↠¬ */() {
      return (Area)this.spr_u2582__u2520_/* $VF was: spr▂┠ */();
   }

   public void spr_u322D__u20DF__u232E__uFEFF__u2014_/* $VF was: spr㈭⃟⌮﻿— */(sprhbja sprhbja) {
      if (sprhbja == null) {
         throw new sprkyja(sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("|pi|a{"));
      }

      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().add(sprhbja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
   }

   public int spr_u2523__u232E__uFEFF__u2014_/* $VF was: spr┣⌮﻿— */() {
      int i = 0;
      PathIterator pathiterator;
      if ((pathiterator = this.getPathIterator(null)) != null) {
         PathIterator pathiterator1 = pathiterator;

         while (!pathiterator1.isDone()) {
            i++;
            pathiterator1 = pathiterator;
            pathiterator.next();
         }
      }

      return i;
   }

   public boolean spr_u2516__u2339__uFEFF__u2014_/* $VF was: spr┖⌹﻿— */(sprsuja sprsuja, sprfrja sprfrja) {
      return this.spr_u2511__u232D__uFEFF__u2014_/* $VF was: spr┑⌭﻿— */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_(), sprfrja);
   }

   public void spr_u233E__u2339__uFEFF__u2014_/* $VF was: spr⌾⌹﻿— */(sprpeja sprpeja) {
      Area area = new Area(sprpeja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
      area.subtract(this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
      this.spr_u2042__u232D__uFEFF__u2014_/* $VF was: spr⁂⌭﻿— */(area);
   }

   public boolean spr_u00AE__u00B6_/* $VF was: spr®¶ */(sprsuja sprsuja) {
      return this.spr_u3020__u2013_/* $VF was: spr〠– */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_());
   }

   public static sprgeja spr_u2013__u2339__uFEFF__u2014_/* $VF was: spr–⌹﻿— */(sprhbja sprhbja) {
      sprgeja sprgejax = new sprgeja();
      if (sprhbja.spr_u2583_/* $VF was: spr▃ */() == sprrjja.spr_u2031_) {
         sprgeja sprgejax__local82_18 = new sprgeja();
         spr_u215E__u232D__uFEFF__u2014_/* $VF was: spr⅞⌭﻿— */(spradja.spr_u2526__u232D__uFEFF__u2014_/* $VF was: spr┦⌭﻿— */(new spricga(sprhbja.spr_u2582__u2520_/* $VF was: spr▂┠ */())), sprgejax__local82_18);
         return new sprgeja(
            sprgejax__local82_18.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgejax__local82_18.spr_u3181_(), sprgejax__local82_18.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgejax__local82_18.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
         );
      } else {
         sprfqja sprfqja = new sprfqja();
         spr_u252B__u232D__uFEFF__u2014_/* $VF was: spr┫⌭﻿— */(sprhbja.spr_u2547__u232D__uFEFF__u2014_/* $VF was: spr╇⌭﻿— */(sprfqja), sprgejax);
         return sprgejax;
      }
   }

   public void spr_u232D__u2339__uFEFF__u2014_/* $VF was: spr⌭⌹﻿— */(sprgeja sprgeja) {
      Area area = new Area(sprgeja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
      area.subtract(this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
      this.spr_u2042__u232D__uFEFF__u2014_/* $VF was: spr⁂⌭﻿— */(area);
   }

   public void spr_u2538__u232E__uFEFF__u2014_/* $VF was: spr┸⌮﻿— */(sprgeja sprgeja) {
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().subtract(new Area(sprgeja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()));
   }

   public void spr_u25CD__u232E__uFEFF__u2014_/* $VF was: spr◍⌮﻿— */(sprhbja sprhbja) {
      if (sprhbja == null) {
         throw new sprkyja(sprmfka.spr_u2156__u201C_/* $VF was: spr⅖“ */("HP]\\U["));
      }

      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().subtract(sprhbja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
   }

   public void spr_u2587__u232E__uFEFF__u2014_/* $VF was: spr▇⌮﻿— */(sprpeja sprpeja) {
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().add(new Area(sprpeja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()));
   }

   public boolean spr_u2531__u2339__uFEFF__u2014_/* $VF was: spr┱⌹﻿— */(sprgeja sprgeja, sprfrja sprfrja) {
      return this.spr_u2020__u232E__uFEFF__u2014_/* $VF was: spr†⌮﻿— */(
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), sprfrja
      );
   }

   public boolean spr_u2525__u232E__uFEFF__u2014_/* $VF was: spr┥⌮﻿— */(int i, int j, int k, int l, sprfrja sprfrja) {
      return this.spr_u2020__u232E__uFEFF__u2014_/* $VF was: spr†⌮﻿— */(i, j, k, l, sprfrja);
   }

   public sprhbja() {
      this((Area)spr_u201D_.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().clone());
   }

   public void spr_u2159__u232E__uFEFF__u2014_/* $VF was: spr⅙⌮﻿— */(sprpeja sprpeja) {
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().subtract(new Area(sprpeja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()));
   }

   public sprlmja spr_u2154__u232E__uFEFF__u2014_/* $VF was: spr⅔⌮﻿— */() {
      sprhbja sprhbja = this.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      this.spr_u2031_ = new sprlmja(sprhbja, sprhbja.spr_u2582__u2520_/* $VF was: spr▂┠ */());
      return this.spr_u2031_;
   }

   public sprhbja(sprpeja sprpeja) {
      this(spr_u2121__u232C__uFEFF__u2014_/* $VF was: spr℡⌬﻿— */(sprpeja));
   }

   public boolean spr_u250D__u232E__uFEFF__u2014_/* $VF was: spr┍⌮﻿— */(int i, int j, sprfrja sprfrja) {
      return this.spr_u2511__u232D__uFEFF__u2014_/* $VF was: spr┑⌭﻿— */(i, j, sprfrja);
   }

   public void spr_u222D__u2339__uFEFF__u2014_/* $VF was: spr∭⌹﻿— */() {
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().reset();
   }

   public boolean spr_u2502__u00B6_/* $VF was: spr│¶ */(float f, float f1, float f2, float f3) {
      return this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().intersects(f, f1, f2, f3);
   }

   public void spr_u25A6__u232C__uFEFF__u2014_/* $VF was: spr▦⌬﻿— */(sprgeja sprgeja) {
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().exclusiveOr(new Area(sprgeja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()));
   }

   public void spr_u2505__u232D__uFEFF__u2014_/* $VF was: spr┅⌭﻿— */(sprdrja sprdrja) {
      if (sprdrja == null) {
         throw new sprkyja("path");
      }

      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().intersect(new Area(sprdrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()));
   }

   public boolean spr_u233C__u232D__uFEFF__u2014_/* $VF was: spr⌼⌭﻿— */(sprfrja sprfrja) {
      if (sprfrja == null) {
         throw new sprkyja(sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Coy{p.zh5)r)5mt`{aa.wk5``by"));
      } else {
         return this.spr_u257B__u232D__uFEFF__u2014_/* $VF was: spr╻⌭﻿— */();
      }
   }

   public boolean spr_u2511__u232D__uFEFF__u2014_/* $VF was: spr┑⌭﻿— */(float f, float f1, sprfrja sprfrja) {
      return this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().contains(f, f1);
   }

   public boolean spr_u2020__u232E__uFEFF__u2014_/* $VF was: spr†⌮﻿— */(float f, float f1, float f2, float f3, sprfrja sprfrja) {
      return f2 != 0.0F && f3 != 0.0F ? this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().intersects(f, f1, f2, f3) : false;
   }

   public boolean spr_u232B__u232D__uFEFF__u2014_/* $VF was: spr⌫⌭﻿— */(sprgvja sprgvja, sprfrja sprfrja) {
      return this.spr_u250D__u232E__uFEFF__u2014_/* $VF was: spr┍⌮﻿— */(sprgvja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgvja.spr_u3181_(), sprfrja);
   }

   public void spr_u2020__u232D__uFEFF__u2014_/* $VF was: spr†⌭﻿— */() {
      this.spr_u2042__u232D__uFEFF__u2014_/* $VF was: spr⁂⌭﻿— */((Area)spr_u201D_.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().clone());
   }

   public void spr_u2530__u232D__uFEFF__u2014_/* $VF was: spr┰⌭﻿— */(sprdrja sprdrja) {
      if (sprdrja == null) {
         throw new sprkyja("path");
      }

      Area area = new Area(sprdrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
      area.subtract(this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
      this.spr_u2042__u232D__uFEFF__u2014_/* $VF was: spr⁂⌭﻿— */(area);
   }

   public sprgeja[] spr_u2547__u232D__uFEFF__u2014_/* $VF was: spr╇⌭﻿— */(sprfqja sprfqja) {
      if (sprfqja == null) {
         throw new sprkyja("matrix");
      } else if (this.spr_u257B__u232D__uFEFF__u2014_/* $VF was: spr╻⌭﻿— */()) {
         sprgeja[] asprgeja1 = new sprgeja[1];
         boolean flag = true;
         boolean flag2 = false;
         asprgeja1[0] = new sprgeja(this.getBounds());
         return asprgeja1;
      } else if (this.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         sprgeja[] asprgeja = new sprgeja[0];
         boolean flag1 = true;
         return asprgeja;
      } else {
         sprhbja sprhbja = this.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
         sprhbja.spr_u00AE__u2154_/* $VF was: spr®⅔ */(sprfqja);
         return sprtcja.spr_u2156__u232C__uFEFF__u2014_/* $VF was: spr⅖⌬﻿— */(sprhbja);
      }
   }

   public void spr_u2513__u232D__uFEFF__u2014_/* $VF was: spr┓⌭﻿— */(sprgeja sprgeja) {
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().add(new Area(sprgeja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()));
   }

   public boolean spr_u2527__u232D__uFEFF__u2014_/* $VF was: spr┧⌭﻿— */(sprpeja sprpeja, sprfrja sprfrja) {
      return this.spr_u2525__u232E__uFEFF__u2014_/* $VF was: spr┥⌮﻿— */(
         sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), sprfrja
      );
   }

   public void spr_u2592__u232D__uFEFF__u2014_/* $VF was: spr▒⌭﻿— */(sprdrja sprdrja) {
      if (sprdrja == null) {
         throw new sprkyja("path");
      }

      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().add(new Area(sprdrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()));
   }

   public void spr_u253B__u232D__uFEFF__u2014_/* $VF was: spr┻⌭﻿— */(sprpeja sprpeja) {
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()
         .intersect(new Area(spr_u2247__u232D__uFEFF__u2014_/* $VF was: spr≇⌭﻿— */(sprgeja.spr_u2122__u2339__uFEFF__u2014_/* $VF was: spr™⌹﻿— */(sprpeja)).spr_u21A0__u00AC_/* $VF was: spr↠¬ */()));
   }

   public void spr_u2595__u232C__uFEFF__u2014_/* $VF was: spr▕⌬﻿— */(sprhbja sprhbja) {
      if (sprhbja == null) {
         throw new sprkyja(sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("|pi|a{"));
      }

      Area area = (Area)sprhbja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().clone();
      area.subtract(this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
      this.spr_u2042__u232D__uFEFF__u2014_/* $VF was: spr⁂⌭﻿— */(area);
   }

   public void spr_u2546__u232D__uFEFF__u2014_/* $VF was: spr╆⌭﻿— */(sprdrja sprdrja) {
      if (sprdrja == null) {
         throw new sprkyja("path");
      }

      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().exclusiveOr(new Area(sprdrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()));
   }

   public sprhbja spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprhbja((Area)this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().clone());
   }

   public sprrjja spr_u2583_/* $VF was: spr▃ */() {
      return !this.spr_u250A__u2013_/* $VF was: spr┊– */() && !this.spr_u257B__u232D__uFEFF__u2014_/* $VF was: spr╻⌭﻿— */() ? this.spr_u21A0__u2339__uFEFF__u2014_/* $VF was: spr↠⌹﻿— */() : sprrjja.spr_u201D_;
   }

   public boolean spr_u2554__u2122_/* $VF was: spr╔™ */(sprpeja sprpeja) {
      return this.spr_u322C__u20DD__u00A7_/* $VF was: spr㈬⃝§ */(
         sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      );
   }

   public boolean spr_u257E__u232D__uFEFF__u2014_/* $VF was: spr╾⌭﻿— */(sprhbja sprhbja, sprfrja sprfrja) {
      if (sprfrja == null) {
         throw new sprkyja("g");
      } else if (sprhbja == null) {
         throw new sprkyja(sprmfka.spr_u2156__u201C_/* $VF was: spr⅖“ */("HP]\\U["));
      } else {
         return this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().equals(sprhbja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
      }
   }

   public void spr_u252F__u00A9_/* $VF was: spr┯© */(float f, float f1) {
      if (!this.spr_u257B__u232D__uFEFF__u2014_/* $VF was: spr╻⌭﻿— */()) {
         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().transform(AffineTransform.getTranslateInstance(f, f1));
      }
   }

   public void spr_u215D__u232C__uFEFF__u2014_/* $VF was: spr⅝⌬﻿— */(sprhbja sprhbja) {
      if (sprhbja == null) {
         throw new sprkyja(sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("|pi|a{"));
      }

      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().intersect(sprhbja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
   }

   public sprhbja(sprlmja sprlmja) {
      super(spr_u25A8__u232C__uFEFF__u2014_/* $VF was: spr▨⌬﻿— */(sprlmja));
      this.spr_u2031_ = sprlmja;
   }

   public boolean spr_u2122__u232D__uFEFF__u2014_/* $VF was: spr™⌭﻿— */(sprfrja sprfrja) {
      if (sprfrja == null) {
         throw new sprkyja(sprmfka.spr_u2156__u201C_/* $VF was: spr⅖“ */("]G[ER\\YF"));
      } else {
         return this.spr_u250A__u2013_/* $VF was: spr┊– */();
      }
   }

   public void spr_u25A9__u232C__uFEFF__u2014_/* $VF was: spr▩⌬﻿— */(sprhbja sprhbja) {
      if (sprhbja == null) {
         throw new sprkyja(sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("|pi|a{"));
      }

      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().exclusiveOr(sprhbja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
   }

   public boolean spr_u00AC__u00B6_/* $VF was: spr¬¶ */(sprgvja sprgvja) {
      return this.spr_u3020__u2013_/* $VF was: spr〠– */(sprgvja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgvja.spr_u3181_());
   }

   public sprhbja(sprdrja sprdrja) {
      this(spr_u2121__u232C__uFEFF__u2014_/* $VF was: spr℡⌬﻿— */(sprdrja));
   }

   public boolean spr_u3020__u2013_/* $VF was: spr〠– */(float f, float f1) {
      return this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().contains(f, f1);
   }

   public sprrgja spr_u00B6__u232E__uFEFF__u2014_/* $VF was: spr¶⌮﻿— */(sprfrja sprfrja) {
      if (sprfrja == null) {
         throw new sprkyja("g");
      } else {
         throw new sprrdia();
      }
   }

   public void spr_u222C__u232E__uFEFF__u2014_/* $VF was: spr∬⌮﻿— */(sprdrja sprdrja) {
      if (sprdrja == null) {
         throw new sprkyja("path");
      }

      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().subtract(new Area(sprdrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()));
   }

   public boolean spr_u2476__u00B6_/* $VF was: spr⑶¶ */(sprgeja sprgeja) {
      return this.spr_u2502__u00B6_/* $VF was: spr│¶ */(
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      );
   }

   public void spr_u250C__u232D__uFEFF__u2014_/* $VF was: spr┌⌭﻿— */(sprgeja sprgeja) {
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().intersect(new Area(spr_u2247__u232D__uFEFF__u2014_/* $VF was: spr≇⌭﻿— */(sprgeja).spr_u21A0__u00AC_/* $VF was: spr↠¬ */()));
   }

   public sprhbja(sprgeja sprgeja) {
      this(spr_u2121__u232C__uFEFF__u2014_/* $VF was: spr℡⌬﻿— */(sprgeja));
   }

   public boolean spr_u322C__u20DD__u00A7_/* $VF was: spr㈬⃝§ */(int i, int j, int k, int l) {
      return this.spr_u2502__u00B6_/* $VF was: spr│¶ */(i, j, k, l);
   }

   private static Area spr_u2121__u232C__uFEFF__u2014_(Object arg0) {
      if (arg0 == null) {
         throw new sprkyja(sprmfka.spr_u2156__u201C_("tHROX_[N\u0015\u001dG\u001d\u0015YTT[UA\u001aW_\u0015T@VY"));
      } else if (arg0 instanceof sprpeja) {
         return new Area(((sprpeja)arg0).spr_u21A0__u00AC_());
      } else if (arg0 instanceof sprgeja) {
         return new Area(((sprgeja)arg0).spr_u21A0__u00AC_());
      } else {
         return arg0 instanceof sprdrja ? new Area(((sprdrja)arg0).spr_u21A0__u00AC_()) : null;
      }
   }

   private static sprgeja spr_u2247__u232D__uFEFF__u2014_(sprgeja arg0) {
      sprgeja var1 = arg0.spr_u215C__u2530_();
      sprgeja var10000;
      if (arg0.spr_u222B__u00AC_() < 0.0F) {
         var10000 = arg0;
         var1.spr_u25A0__u253F_(arg0.spr_u2546__uFEFF__u2014_() + arg0.spr_u222B__u00AC_());
         var1.spr_u2339__u00AC_(Math.abs(arg0.spr_u222B__u00AC_()));
      } else {
         var1.spr_u25A0__u253F_(arg0.spr_u2546__uFEFF__u2014_());
         var1.spr_u2339__u00AC_(arg0.spr_u222B__u00AC_());
         var10000 = arg0;
      }

      if (var10000.spr_u2525__uFEFF__u2014_() < 0.0F) {
         var1.spr_u2514__u253F_(arg0.spr_u3181_() + arg0.spr_u2525__uFEFF__u2014_());
         var1.spr_u2581__u2539_(Math.abs(arg0.spr_u2525__uFEFF__u2014_()));
         return var1;
      } else {
         var1.spr_u2514__u253F_(arg0.spr_u3181_());
         var1.spr_u2581__u2539_(arg0.spr_u2525__uFEFF__u2014_());
         return var1;
      }
   }

   private boolean spr_u257B__u232D__uFEFF__u2014_() {
      sprrjja var1 = this.spr_u21A0__u2339__uFEFF__u2014_();
      switch (sprejja.spr_u2031_[var1.ordinal()]) {
         case 1:

            return this.spr_u2523__u232E__uFEFF__u2014_() != 5 ? false : spr_u232E__u232E__uFEFF__u2014_(new sprgeja(this.getBounds2D()));
         case 2:
            if (this.spr_u2523__u232E__uFEFF__u2014_() == 5) {
               return spr_u232E__u232E__uFEFF__u2014_(new sprgeja(this.getBounds2D()));
            }
         default:
            return false;
         case 3:
            return spr_u232E__u232E__uFEFF__u2014_(new sprgeja(this.getBounds2D()));
      }
   }

   private boolean spr_u250A__u2013_() {
      return this.spr_u21A0__u00AC_().isEmpty();
   }

   private sprrjja spr_u21A0__u2339__uFEFF__u2014_() {
      Area var1;
      if ((var1 = this.spr_u21A0__u00AC_()).isEmpty()) {
         return sprrjja.spr_u201D_;
      } else {
         return var1.isRectangular() ? sprrjja.spr_u2026_ : sprrjja.spr_u2031_;
      }
   }

   private static boolean spr_u232E__u232E__uFEFF__u2014_(com.spire.presentation.packages.sprgeja arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprhbja.spr_u254B__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprgeja)(arg0));
      return recoveredValue0;
   }

   private static java.awt.geom.Area spr_u25A8__u232C__uFEFF__u2014_(com.spire.presentation.packages.sprlmja arg0) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(("Coy{p.zh5)gkrgz`Jjtzt)5mt`{aa.wk5``by"))))));
         throw recoveredValue3;
      }
      byte[] recoveredValue4 = ((com.spire.presentation.packages.sprlmja)(arg0)).spr_u2534__u00AE_();
      if (!(recoveredValue4 != null)) {
         com.spire.presentation.packages.sprdmia recoveredValue8 = new com.spire.presentation.packages.sprdmia((java.lang.String)((com.spire.presentation.packages.sprmfka.spr_u2156__u201C_((java.lang.String)(("lTV@_\u0015US\u001a\u0012HP]\\U[eQ[A[\u001b^TNT\u001d\u0015YTT[UA\u001aW_\u0015T@VY"))))));
         throw recoveredValue8;
      }
      java.awt.geom.Area recoveredValue11 = new java.awt.geom.Area((java.awt.Shape)((((com.spire.presentation.packages.sprlmja)(arg0)).spr_u258E__u233B__uFEFF__u2014_())));
      return (java.awt.geom.Area)(recoveredValue11);
   }

   private static boolean spr_u254B__u232D__uFEFF__u2014_(com.spire.presentation.packages.sprgeja arg0) {
      com.spire.presentation.packages.sprhbja recoveredValue0 = com.spire.presentation.packages.sprhbja.spr_u201D_;
      java.awt.geom.Area recoveredValue1 = ((com.spire.presentation.packages.sprhbja)(recoveredValue0)).spr_u21A0__u00AC_();
      java.awt.Rectangle recoveredValue2 = ((java.awt.geom.Area)(recoveredValue1)).getBounds();
      java.awt.Rectangle recoveredValue3 = recoveredValue2;
      float recoveredValue4 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u222B__u00AC_();
      int recoveredValue5 = ((java.awt.Rectangle)(recoveredValue3)).width;
      float recoveredValue6 = (float)(recoveredValue5);
      int recoveredValue7 = (recoveredValue4 > recoveredValue6 ? 1 : recoveredValue4 == recoveredValue6 ? 0 : -1);
      if (recoveredValue7 >= 0) {
         return ((1 & 1) != 0);
      } else {
         float recoveredValue8 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u2525__uFEFF__u2014_();
         int recoveredValue9 = ((java.awt.Rectangle)(recoveredValue3)).height;
         float recoveredValue10 = (float)(recoveredValue9);
         int recoveredValue11 = (recoveredValue8 > recoveredValue10 ? 1 : recoveredValue8 == recoveredValue10 ? 0 : -1);
         if (recoveredValue11 < 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   private static void spr_u252B__u232D__uFEFF__u2014_(com.spire.presentation.packages.sprgeja[] arg0, com.spire.presentation.packages.sprgeja arg1) {
      if (arg0 == null) {
         ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u25A0__u253F_((float)(0.0F));
         ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2514__u253F_((float)(0.0F));
         ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2339__u00AC_((float)(0.0F));
         ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2581__u2539_((float)(0.0F));
         return;
      } else {
         int recoveredValue0 = arg0.length;
         if (recoveredValue0 != 0) {
            com.spire.presentation.packages.sprgeja recoveredValue1 = arg0[0];
            float recoveredValue2 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1)).spr_u2546__uFEFF__u2014_();
            float recoveredValue3 = recoveredValue2;
            com.spire.presentation.packages.sprgeja recoveredValue4 = arg0[0];
            float recoveredValue5 = ((com.spire.presentation.packages.sprgeja)(recoveredValue4)).spr_u3181_();
            float recoveredValue6 = recoveredValue5;
            com.spire.presentation.packages.sprgeja recoveredValue7 = arg0[0];
            float recoveredValue8 = ((com.spire.presentation.packages.sprgeja)(recoveredValue7)).spr_u2546__uFEFF__u2014_();
            com.spire.presentation.packages.sprgeja recoveredValue9 = arg0[0];
            float recoveredValue10 = ((com.spire.presentation.packages.sprgeja)(recoveredValue9)).spr_u222B__u00AC_();
            float recoveredValue11 = (recoveredValue8 + recoveredValue10);
            float recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprgeja recoveredValue13 = arg0[0];
            float recoveredValue14 = ((com.spire.presentation.packages.sprgeja)(recoveredValue13)).spr_u3181_();
            com.spire.presentation.packages.sprgeja recoveredValue15 = arg0[0];
            float recoveredValue16 = ((com.spire.presentation.packages.sprgeja)(recoveredValue15)).spr_u2525__uFEFF__u2014_();
            float recoveredValue17 = (recoveredValue14 + recoveredValue16);
            float recoveredValue18 = recoveredValue17;
            com.spire.presentation.packages.sprgeja[] recoveredValue19 = arg0;
            int recoveredValue20 = arg0.length;
            int recoveredValue21 = recoveredValue20;
            int recoveredValue22 = 0;
            float recoveredValue23 = (float)(recoveredValue3);
            float recoveredValue24 = (float)(recoveredValue6);
            float recoveredValue25 = (float)(recoveredValue12);
            float recoveredValue26 = (float)(recoveredValue18);
            int recoveredValue27 = (int)(recoveredValue22);
            int recoveredValue28 = (int)(0);
            looprecoveredValue29: while (true) {
               if (recoveredValue28 >= recoveredValue21) {
                  ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u25A0__u253F_((float)(recoveredValue23));
                  ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2514__u253F_((float)(recoveredValue24));
                  float recoveredValue30 = (recoveredValue25 - recoveredValue23);
                  ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2339__u00AC_((float)(recoveredValue30));
                  float recoveredValue31 = (recoveredValue26 - recoveredValue24);
                  ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2581__u2539_((float)(recoveredValue31));
                  return;
               } else {
                  com.spire.presentation.packages.sprgeja recoveredValue32 = recoveredValue19[recoveredValue27];
                  com.spire.presentation.packages.sprgeja recoveredValue33 = recoveredValue32;
                  float recoveredValue34 = ((com.spire.presentation.packages.sprgeja)(recoveredValue32)).spr_u2546__uFEFF__u2014_();
                  int recoveredValue35 = (recoveredValue34 < recoveredValue23 ? -1 : recoveredValue34 == recoveredValue23 ? 0 : 1);
                  if (recoveredValue35 >= 0) {
                     float recoveredValue36 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                     int recoveredValue37 = (recoveredValue36 < recoveredValue24 ? -1 : recoveredValue36 == recoveredValue24 ? 0 : 1);
                     if (recoveredValue37 >= 0) {
                        float recoveredValue38 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2546__uFEFF__u2014_();
                        float recoveredValue39 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u222B__u00AC_();
                        float recoveredValue40 = (recoveredValue38 + recoveredValue39);
                        int recoveredValue41 = (recoveredValue40 > recoveredValue25 ? 1 : recoveredValue40 == recoveredValue25 ? 0 : -1);
                        if (recoveredValue41 <= 0) {
                           float recoveredValue42 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                           float recoveredValue43 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2525__uFEFF__u2014_();
                           float recoveredValue44 = (recoveredValue42 + recoveredValue43);
                           int recoveredValue45 = (recoveredValue44 > recoveredValue26 ? 1 : recoveredValue44 == recoveredValue26 ? 0 : -1);
                           if (recoveredValue45 <= 0) {
                              int recoveredValue46 = recoveredValue27 + (1);
                              float recoveredValue47 = (float)(recoveredValue23);
                              float recoveredValue48 = (float)(recoveredValue24);
                              float recoveredValue49 = (float)(recoveredValue25);
                              float recoveredValue50 = (float)(recoveredValue26);
                              int recoveredValue51 = (int)(recoveredValue46);
                              int recoveredValue52 = (int)(recoveredValue46);
                              recoveredValue23 = recoveredValue47;
                              recoveredValue24 = recoveredValue48;
                              recoveredValue25 = recoveredValue49;
                              recoveredValue26 = recoveredValue50;
                              recoveredValue27 = recoveredValue51;
                              recoveredValue28 = recoveredValue52;
                              continue looprecoveredValue29;
                           } else {
                              float recoveredValue53 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                              float recoveredValue54 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2525__uFEFF__u2014_();
                              float recoveredValue55 = (recoveredValue53 + recoveredValue54);
                              float recoveredValue56 = recoveredValue55;
                              int recoveredValue57 = recoveredValue27 + (1);
                              float recoveredValue58 = (float)(recoveredValue23);
                              float recoveredValue59 = (float)(recoveredValue24);
                              float recoveredValue60 = (float)(recoveredValue25);
                              float recoveredValue61 = (float)(recoveredValue56);
                              int recoveredValue62 = (int)(recoveredValue57);
                              int recoveredValue63 = (int)(recoveredValue57);
                              recoveredValue23 = recoveredValue58;
                              recoveredValue24 = recoveredValue59;
                              recoveredValue25 = recoveredValue60;
                              recoveredValue26 = recoveredValue61;
                              recoveredValue27 = recoveredValue62;
                              recoveredValue28 = recoveredValue63;
                              continue looprecoveredValue29;
                           }
                        } else {
                           float recoveredValue64 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue65 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u222B__u00AC_();
                           float recoveredValue66 = (recoveredValue64 + recoveredValue65);
                           float recoveredValue67 = recoveredValue66;
                           float recoveredValue68 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                           float recoveredValue69 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2525__uFEFF__u2014_();
                           float recoveredValue70 = (recoveredValue68 + recoveredValue69);
                           int recoveredValue71 = (recoveredValue70 > recoveredValue26 ? 1 : recoveredValue70 == recoveredValue26 ? 0 : -1);
                           if (recoveredValue71 <= 0) {
                              int recoveredValue72 = recoveredValue27 + (1);
                              float recoveredValue73 = (float)(recoveredValue23);
                              float recoveredValue74 = (float)(recoveredValue24);
                              float recoveredValue75 = (float)(recoveredValue67);
                              float recoveredValue76 = (float)(recoveredValue26);
                              int recoveredValue77 = (int)(recoveredValue72);
                              int recoveredValue78 = (int)(recoveredValue72);
                              recoveredValue23 = recoveredValue73;
                              recoveredValue24 = recoveredValue74;
                              recoveredValue25 = recoveredValue75;
                              recoveredValue26 = recoveredValue76;
                              recoveredValue27 = recoveredValue77;
                              recoveredValue28 = recoveredValue78;
                              continue looprecoveredValue29;
                           } else {
                              float recoveredValue79 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                              float recoveredValue80 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2525__uFEFF__u2014_();
                              float recoveredValue81 = (recoveredValue79 + recoveredValue80);
                              float recoveredValue82 = recoveredValue81;
                              int recoveredValue83 = recoveredValue27 + (1);
                              float recoveredValue84 = (float)(recoveredValue23);
                              float recoveredValue85 = (float)(recoveredValue24);
                              float recoveredValue86 = (float)(recoveredValue67);
                              float recoveredValue87 = (float)(recoveredValue82);
                              int recoveredValue88 = (int)(recoveredValue83);
                              int recoveredValue89 = (int)(recoveredValue83);
                              recoveredValue23 = recoveredValue84;
                              recoveredValue24 = recoveredValue85;
                              recoveredValue25 = recoveredValue86;
                              recoveredValue26 = recoveredValue87;
                              recoveredValue27 = recoveredValue88;
                              recoveredValue28 = recoveredValue89;
                              continue looprecoveredValue29;
                           }
                        }
                     } else {
                        float recoveredValue90 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                        float recoveredValue91 = recoveredValue90;
                        float recoveredValue92 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2546__uFEFF__u2014_();
                        float recoveredValue93 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u222B__u00AC_();
                        float recoveredValue94 = (recoveredValue92 + recoveredValue93);
                        int recoveredValue95 = (recoveredValue94 > recoveredValue25 ? 1 : recoveredValue94 == recoveredValue25 ? 0 : -1);
                        if (recoveredValue95 <= 0) {
                           float recoveredValue96 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                           float recoveredValue97 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2525__uFEFF__u2014_();
                           float recoveredValue98 = (recoveredValue96 + recoveredValue97);
                           int recoveredValue99 = (recoveredValue98 > recoveredValue26 ? 1 : recoveredValue98 == recoveredValue26 ? 0 : -1);
                           if (recoveredValue99 <= 0) {
                              int recoveredValue100 = recoveredValue27 + (1);
                              float recoveredValue101 = (float)(recoveredValue23);
                              float recoveredValue102 = (float)(recoveredValue91);
                              float recoveredValue103 = (float)(recoveredValue25);
                              float recoveredValue104 = (float)(recoveredValue26);
                              int recoveredValue105 = (int)(recoveredValue100);
                              int recoveredValue106 = (int)(recoveredValue100);
                              recoveredValue23 = recoveredValue101;
                              recoveredValue24 = recoveredValue102;
                              recoveredValue25 = recoveredValue103;
                              recoveredValue26 = recoveredValue104;
                              recoveredValue27 = recoveredValue105;
                              recoveredValue28 = recoveredValue106;
                              continue looprecoveredValue29;
                           } else {
                              float recoveredValue107 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                              float recoveredValue108 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2525__uFEFF__u2014_();
                              float recoveredValue109 = (recoveredValue107 + recoveredValue108);
                              float recoveredValue110 = recoveredValue109;
                              int recoveredValue111 = recoveredValue27 + (1);
                              float recoveredValue112 = (float)(recoveredValue23);
                              float recoveredValue113 = (float)(recoveredValue91);
                              float recoveredValue114 = (float)(recoveredValue25);
                              float recoveredValue115 = (float)(recoveredValue110);
                              int recoveredValue116 = (int)(recoveredValue111);
                              int recoveredValue117 = (int)(recoveredValue111);
                              recoveredValue23 = recoveredValue112;
                              recoveredValue24 = recoveredValue113;
                              recoveredValue25 = recoveredValue114;
                              recoveredValue26 = recoveredValue115;
                              recoveredValue27 = recoveredValue116;
                              recoveredValue28 = recoveredValue117;
                              continue looprecoveredValue29;
                           }
                        } else {
                           float recoveredValue118 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue119 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u222B__u00AC_();
                           float recoveredValue120 = (recoveredValue118 + recoveredValue119);
                           float recoveredValue121 = recoveredValue120;
                           float recoveredValue122 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                           float recoveredValue123 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2525__uFEFF__u2014_();
                           float recoveredValue124 = (recoveredValue122 + recoveredValue123);
                           int recoveredValue125 = (recoveredValue124 > recoveredValue26 ? 1 : recoveredValue124 == recoveredValue26 ? 0 : -1);
                           if (recoveredValue125 <= 0) {
                              int recoveredValue126 = recoveredValue27 + (1);
                              float recoveredValue127 = (float)(recoveredValue23);
                              float recoveredValue128 = (float)(recoveredValue91);
                              float recoveredValue129 = (float)(recoveredValue121);
                              float recoveredValue130 = (float)(recoveredValue26);
                              int recoveredValue131 = (int)(recoveredValue126);
                              int recoveredValue132 = (int)(recoveredValue126);
                              recoveredValue23 = recoveredValue127;
                              recoveredValue24 = recoveredValue128;
                              recoveredValue25 = recoveredValue129;
                              recoveredValue26 = recoveredValue130;
                              recoveredValue27 = recoveredValue131;
                              recoveredValue28 = recoveredValue132;
                              continue looprecoveredValue29;
                           } else {
                              float recoveredValue133 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                              float recoveredValue134 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2525__uFEFF__u2014_();
                              float recoveredValue135 = (recoveredValue133 + recoveredValue134);
                              float recoveredValue136 = recoveredValue135;
                              int recoveredValue137 = recoveredValue27 + (1);
                              float recoveredValue138 = (float)(recoveredValue23);
                              float recoveredValue139 = (float)(recoveredValue91);
                              float recoveredValue140 = (float)(recoveredValue121);
                              float recoveredValue141 = (float)(recoveredValue136);
                              int recoveredValue142 = (int)(recoveredValue137);
                              int recoveredValue143 = (int)(recoveredValue137);
                              recoveredValue23 = recoveredValue138;
                              recoveredValue24 = recoveredValue139;
                              recoveredValue25 = recoveredValue140;
                              recoveredValue26 = recoveredValue141;
                              recoveredValue27 = recoveredValue142;
                              recoveredValue28 = recoveredValue143;
                              continue looprecoveredValue29;
                           }
                        }
                     }
                  } else {
                     float recoveredValue144 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2546__uFEFF__u2014_();
                     float recoveredValue145 = recoveredValue144;
                     float recoveredValue146 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                     int recoveredValue147 = (recoveredValue146 < recoveredValue24 ? -1 : recoveredValue146 == recoveredValue24 ? 0 : 1);
                     if (recoveredValue147 >= 0) {
                        float recoveredValue148 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2546__uFEFF__u2014_();
                        float recoveredValue149 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u222B__u00AC_();
                        float recoveredValue150 = (recoveredValue148 + recoveredValue149);
                        int recoveredValue151 = (recoveredValue150 > recoveredValue25 ? 1 : recoveredValue150 == recoveredValue25 ? 0 : -1);
                        if (recoveredValue151 <= 0) {
                           float recoveredValue152 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                           float recoveredValue153 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2525__uFEFF__u2014_();
                           float recoveredValue154 = (recoveredValue152 + recoveredValue153);
                           int recoveredValue155 = (recoveredValue154 > recoveredValue26 ? 1 : recoveredValue154 == recoveredValue26 ? 0 : -1);
                           if (recoveredValue155 <= 0) {
                              int recoveredValue156 = recoveredValue27 + (1);
                              float recoveredValue157 = (float)(recoveredValue145);
                              float recoveredValue158 = (float)(recoveredValue24);
                              float recoveredValue159 = (float)(recoveredValue25);
                              float recoveredValue160 = (float)(recoveredValue26);
                              int recoveredValue161 = (int)(recoveredValue156);
                              int recoveredValue162 = (int)(recoveredValue156);
                              recoveredValue23 = recoveredValue157;
                              recoveredValue24 = recoveredValue158;
                              recoveredValue25 = recoveredValue159;
                              recoveredValue26 = recoveredValue160;
                              recoveredValue27 = recoveredValue161;
                              recoveredValue28 = recoveredValue162;
                              continue looprecoveredValue29;
                           } else {
                              float recoveredValue163 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                              float recoveredValue164 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2525__uFEFF__u2014_();
                              float recoveredValue165 = (recoveredValue163 + recoveredValue164);
                              float recoveredValue166 = recoveredValue165;
                              int recoveredValue167 = recoveredValue27 + (1);
                              float recoveredValue168 = (float)(recoveredValue145);
                              float recoveredValue169 = (float)(recoveredValue24);
                              float recoveredValue170 = (float)(recoveredValue25);
                              float recoveredValue171 = (float)(recoveredValue166);
                              int recoveredValue172 = (int)(recoveredValue167);
                              int recoveredValue173 = (int)(recoveredValue167);
                              recoveredValue23 = recoveredValue168;
                              recoveredValue24 = recoveredValue169;
                              recoveredValue25 = recoveredValue170;
                              recoveredValue26 = recoveredValue171;
                              recoveredValue27 = recoveredValue172;
                              recoveredValue28 = recoveredValue173;
                              continue looprecoveredValue29;
                           }
                        } else {
                           float recoveredValue174 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue175 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u222B__u00AC_();
                           float recoveredValue176 = (recoveredValue174 + recoveredValue175);
                           float recoveredValue177 = recoveredValue176;
                           float recoveredValue178 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                           float recoveredValue179 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2525__uFEFF__u2014_();
                           float recoveredValue180 = (recoveredValue178 + recoveredValue179);
                           int recoveredValue181 = (recoveredValue180 > recoveredValue26 ? 1 : recoveredValue180 == recoveredValue26 ? 0 : -1);
                           if (recoveredValue181 <= 0) {
                              int recoveredValue182 = recoveredValue27 + (1);
                              float recoveredValue183 = (float)(recoveredValue145);
                              float recoveredValue184 = (float)(recoveredValue24);
                              float recoveredValue185 = (float)(recoveredValue177);
                              float recoveredValue186 = (float)(recoveredValue26);
                              int recoveredValue187 = (int)(recoveredValue182);
                              int recoveredValue188 = (int)(recoveredValue182);
                              recoveredValue23 = recoveredValue183;
                              recoveredValue24 = recoveredValue184;
                              recoveredValue25 = recoveredValue185;
                              recoveredValue26 = recoveredValue186;
                              recoveredValue27 = recoveredValue187;
                              recoveredValue28 = recoveredValue188;
                              continue looprecoveredValue29;
                           } else {
                              float recoveredValue189 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                              float recoveredValue190 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2525__uFEFF__u2014_();
                              float recoveredValue191 = (recoveredValue189 + recoveredValue190);
                              float recoveredValue192 = recoveredValue191;
                              int recoveredValue193 = recoveredValue27 + (1);
                              float recoveredValue194 = (float)(recoveredValue145);
                              float recoveredValue195 = (float)(recoveredValue24);
                              float recoveredValue196 = (float)(recoveredValue177);
                              float recoveredValue197 = (float)(recoveredValue192);
                              int recoveredValue198 = (int)(recoveredValue193);
                              int recoveredValue199 = (int)(recoveredValue193);
                              recoveredValue23 = recoveredValue194;
                              recoveredValue24 = recoveredValue195;
                              recoveredValue25 = recoveredValue196;
                              recoveredValue26 = recoveredValue197;
                              recoveredValue27 = recoveredValue198;
                              recoveredValue28 = recoveredValue199;
                              continue looprecoveredValue29;
                           }
                        }
                     } else {
                        float recoveredValue200 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                        float recoveredValue201 = recoveredValue200;
                        float recoveredValue202 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2546__uFEFF__u2014_();
                        float recoveredValue203 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u222B__u00AC_();
                        float recoveredValue204 = (recoveredValue202 + recoveredValue203);
                        int recoveredValue205 = (recoveredValue204 > recoveredValue25 ? 1 : recoveredValue204 == recoveredValue25 ? 0 : -1);
                        if (recoveredValue205 <= 0) {
                           float recoveredValue206 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                           float recoveredValue207 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2525__uFEFF__u2014_();
                           float recoveredValue208 = (recoveredValue206 + recoveredValue207);
                           int recoveredValue209 = (recoveredValue208 > recoveredValue26 ? 1 : recoveredValue208 == recoveredValue26 ? 0 : -1);
                           if (recoveredValue209 <= 0) {
                              int recoveredValue210 = recoveredValue27 + (1);
                              float recoveredValue211 = (float)(recoveredValue145);
                              float recoveredValue212 = (float)(recoveredValue201);
                              float recoveredValue213 = (float)(recoveredValue25);
                              float recoveredValue214 = (float)(recoveredValue26);
                              int recoveredValue215 = (int)(recoveredValue210);
                              int recoveredValue216 = (int)(recoveredValue210);
                              recoveredValue23 = recoveredValue211;
                              recoveredValue24 = recoveredValue212;
                              recoveredValue25 = recoveredValue213;
                              recoveredValue26 = recoveredValue214;
                              recoveredValue27 = recoveredValue215;
                              recoveredValue28 = recoveredValue216;
                              continue looprecoveredValue29;
                           } else {
                              float recoveredValue217 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                              float recoveredValue218 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2525__uFEFF__u2014_();
                              float recoveredValue219 = (recoveredValue217 + recoveredValue218);
                              float recoveredValue220 = recoveredValue219;
                              int recoveredValue221 = recoveredValue27 + (1);
                              float recoveredValue222 = (float)(recoveredValue145);
                              float recoveredValue223 = (float)(recoveredValue201);
                              float recoveredValue224 = (float)(recoveredValue25);
                              float recoveredValue225 = (float)(recoveredValue220);
                              int recoveredValue226 = (int)(recoveredValue221);
                              int recoveredValue227 = (int)(recoveredValue221);
                              recoveredValue23 = recoveredValue222;
                              recoveredValue24 = recoveredValue223;
                              recoveredValue25 = recoveredValue224;
                              recoveredValue26 = recoveredValue225;
                              recoveredValue27 = recoveredValue226;
                              recoveredValue28 = recoveredValue227;
                              continue looprecoveredValue29;
                           }
                        } else {
                           float recoveredValue228 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue229 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u222B__u00AC_();
                           float recoveredValue230 = (recoveredValue228 + recoveredValue229);
                           float recoveredValue231 = recoveredValue230;
                           float recoveredValue232 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                           float recoveredValue233 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2525__uFEFF__u2014_();
                           float recoveredValue234 = (recoveredValue232 + recoveredValue233);
                           int recoveredValue235 = (recoveredValue234 > recoveredValue26 ? 1 : recoveredValue234 == recoveredValue26 ? 0 : -1);
                           if (recoveredValue235 <= 0) {
                              int recoveredValue236 = recoveredValue27 + (1);
                              float recoveredValue237 = (float)(recoveredValue145);
                              float recoveredValue238 = (float)(recoveredValue201);
                              float recoveredValue239 = (float)(recoveredValue231);
                              float recoveredValue240 = (float)(recoveredValue26);
                              int recoveredValue241 = (int)(recoveredValue236);
                              int recoveredValue242 = (int)(recoveredValue236);
                              recoveredValue23 = recoveredValue237;
                              recoveredValue24 = recoveredValue238;
                              recoveredValue25 = recoveredValue239;
                              recoveredValue26 = recoveredValue240;
                              recoveredValue27 = recoveredValue241;
                              recoveredValue28 = recoveredValue242;
                              continue looprecoveredValue29;
                           } else {
                              float recoveredValue243 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u3181_();
                              float recoveredValue244 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2525__uFEFF__u2014_();
                              float recoveredValue245 = (recoveredValue243 + recoveredValue244);
                              float recoveredValue246 = recoveredValue245;
                              int recoveredValue247 = recoveredValue27 + (1);
                              float recoveredValue248 = (float)(recoveredValue145);
                              float recoveredValue249 = (float)(recoveredValue201);
                              float recoveredValue250 = (float)(recoveredValue231);
                              float recoveredValue251 = (float)(recoveredValue246);
                              int recoveredValue252 = (int)(recoveredValue247);
                              int recoveredValue253 = (int)(recoveredValue247);
                              recoveredValue23 = recoveredValue248;
                              recoveredValue24 = recoveredValue249;
                              recoveredValue25 = recoveredValue250;
                              recoveredValue26 = recoveredValue251;
                              recoveredValue27 = recoveredValue252;
                              recoveredValue28 = recoveredValue253;
                              continue looprecoveredValue29;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u25A0__u253F_((float)(0.0F));
            ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2514__u253F_((float)(0.0F));
            ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2339__u00AC_((float)(0.0F));
            ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2581__u2539_((float)(0.0F));
            return;
         }
      }
   }

   private static void spr_u215E__u232D__uFEFF__u2014_(com.spire.presentation.packages.spradja arg0, com.spire.presentation.packages.sprgeja arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.spradja)(arg0)).spr_u2525__uFEFF__u2014_();
      int recoveredValue1 = (recoveredValue0 + 1);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = -1;
      int recoveredValue4 = ((com.spire.presentation.packages.spradja)(arg0)).spr_u222B__u00AC_();
      int recoveredValue5 = (recoveredValue4 + 1);
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = -1;
      int recoveredValue8 = 0;
      int recoveredValue9 = ((com.spire.presentation.packages.spradja)(arg0)).spr_u222B__u00AC_();
      int recoveredValue10 = ((com.spire.presentation.packages.spradja)(arg0)).spr_u2525__uFEFF__u2014_();
      int recoveredValue11 = (recoveredValue9 * recoveredValue10);
      int recoveredValue12 = (recoveredValue11 >> 3);
      int recoveredValue13 = recoveredValue12;
      int recoveredValue14 = ((com.spire.presentation.packages.spradja)(arg0)).spr_u222B__u00AC_();
      int recoveredValue15 = (recoveredValue14 >> 3);
      int recoveredValue16 = recoveredValue15;
      int recoveredValue17 = 0;
      int recoveredValue18 = 0;
      int recoveredValue19 = (int)(recoveredValue2);
      int recoveredValue20 = (int)(recoveredValue3);
      int recoveredValue21 = (int)(recoveredValue6);
      int recoveredValue22 = (int)(recoveredValue7);
      int recoveredValue23 = (int)(recoveredValue8);
      int recoveredValue24 = (int)(recoveredValue17);
      looprecoveredValue25: while (true) {
         int recoveredValue26 = (int)(recoveredValue19);
         int recoveredValue27 = (int)(recoveredValue20);
         int recoveredValue28 = (int)(recoveredValue21);
         int recoveredValue29 = (int)(recoveredValue22);
         int recoveredValue30 = (int)(recoveredValue23);
         int recoveredValue31 = (int)(recoveredValue24);
         int recoveredValue32 = (int)(recoveredValue18);
         int recoveredValue33 = (int)(recoveredValue23);
         looprecoveredValue34: while (true) {
            if (recoveredValue33 >= recoveredValue13) {
               if (recoveredValue29 != -1) {
                  int recoveredValue35 = ((com.spire.presentation.packages.spradja)(arg0)).spr_u2546__uFEFF__u2014_();
                  int recoveredValue36 = (recoveredValue28 << 3);
                  int recoveredValue37 = (recoveredValue35 + recoveredValue36);
                  float recoveredValue38 = (float)(recoveredValue37);
                  ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u25A0__u253F_((float)(recoveredValue38));
                  int recoveredValue39 = ((com.spire.presentation.packages.spradja)(arg0)).spr_u3181_();
                  int recoveredValue40 = (recoveredValue39 + recoveredValue26);
                  float recoveredValue41 = (float)(recoveredValue40);
                  ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2514__u253F_((float)(recoveredValue41));
                  int recoveredValue42 = (recoveredValue29 + 1);
                  int recoveredValue43 = (recoveredValue42 << 3);
                  int recoveredValue44 = (recoveredValue43 - recoveredValue28);
                  int recoveredValue45 = java.lang.Math.abs((int)(recoveredValue44));
                  float recoveredValue46 = (float)(recoveredValue45);
                  ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2339__u00AC_((float)(recoveredValue46));
                  int recoveredValue47 = (recoveredValue27 - recoveredValue26);
                  int recoveredValue48 = (recoveredValue47 + 1);
                  float recoveredValue49 = (float)(recoveredValue48);
                  ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2581__u2539_((float)(recoveredValue49));
                  return;
               } else {
                  if (recoveredValue27 != -1) {
                     int recoveredValue50 = ((com.spire.presentation.packages.spradja)(arg0)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue51 = (recoveredValue28 << 3);
                     int recoveredValue52 = (recoveredValue50 + recoveredValue51);
                     float recoveredValue53 = (float)(recoveredValue52);
                     ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u25A0__u253F_((float)(recoveredValue53));
                     int recoveredValue54 = ((com.spire.presentation.packages.spradja)(arg0)).spr_u3181_();
                     int recoveredValue55 = (recoveredValue54 + recoveredValue26);
                     float recoveredValue56 = (float)(recoveredValue55);
                     ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2514__u253F_((float)(recoveredValue56));
                     int recoveredValue57 = (recoveredValue29 + 1);
                     int recoveredValue58 = (recoveredValue57 << 3);
                     int recoveredValue59 = (recoveredValue58 - recoveredValue28);
                     int recoveredValue60 = java.lang.Math.abs((int)(recoveredValue59));
                     float recoveredValue61 = (float)(recoveredValue60);
                     ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2339__u00AC_((float)(recoveredValue61));
                     int recoveredValue62 = (recoveredValue27 - recoveredValue26);
                     int recoveredValue63 = (recoveredValue62 + 1);
                     float recoveredValue64 = (float)(recoveredValue63);
                     ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2581__u2539_((float)(recoveredValue64));
                     return;
                  } else {
                     int recoveredValue65 = ((com.spire.presentation.packages.spradja)(arg0)).spr_u222B__u00AC_();
                     int recoveredValue66 = (recoveredValue65 + 1);
                     if (recoveredValue28 != recoveredValue66) {
                        int recoveredValue67 = ((com.spire.presentation.packages.spradja)(arg0)).spr_u2546__uFEFF__u2014_();
                        int recoveredValue68 = (recoveredValue28 << 3);
                        int recoveredValue69 = (recoveredValue67 + recoveredValue68);
                        float recoveredValue70 = (float)(recoveredValue69);
                        ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u25A0__u253F_((float)(recoveredValue70));
                        int recoveredValue71 = ((com.spire.presentation.packages.spradja)(arg0)).spr_u3181_();
                        int recoveredValue72 = (recoveredValue71 + recoveredValue26);
                        float recoveredValue73 = (float)(recoveredValue72);
                        ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2514__u253F_((float)(recoveredValue73));
                        int recoveredValue74 = (recoveredValue29 + 1);
                        int recoveredValue75 = (recoveredValue74 << 3);
                        int recoveredValue76 = (recoveredValue75 - recoveredValue28);
                        int recoveredValue77 = java.lang.Math.abs((int)(recoveredValue76));
                        float recoveredValue78 = (float)(recoveredValue77);
                        ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2339__u00AC_((float)(recoveredValue78));
                        int recoveredValue79 = (recoveredValue27 - recoveredValue26);
                        int recoveredValue80 = (recoveredValue79 + 1);
                        float recoveredValue81 = (float)(recoveredValue80);
                        ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2581__u2539_((float)(recoveredValue81));
                        return;
                     } else {
                        int recoveredValue82 = ((com.spire.presentation.packages.spradja)(arg0)).spr_u2525__uFEFF__u2014_();
                        int recoveredValue83 = (recoveredValue82 + 1);
                        if (recoveredValue26 != recoveredValue83) {
                           int recoveredValue84 = ((com.spire.presentation.packages.spradja)(arg0)).spr_u2546__uFEFF__u2014_();
                           int recoveredValue85 = (recoveredValue28 << 3);
                           int recoveredValue86 = (recoveredValue84 + recoveredValue85);
                           float recoveredValue87 = (float)(recoveredValue86);
                           ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u25A0__u253F_((float)(recoveredValue87));
                           int recoveredValue88 = ((com.spire.presentation.packages.spradja)(arg0)).spr_u3181_();
                           int recoveredValue89 = (recoveredValue88 + recoveredValue26);
                           float recoveredValue90 = (float)(recoveredValue89);
                           ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2514__u253F_((float)(recoveredValue90));
                           int recoveredValue91 = (recoveredValue29 + 1);
                           int recoveredValue92 = (recoveredValue91 << 3);
                           int recoveredValue93 = (recoveredValue92 - recoveredValue28);
                           int recoveredValue94 = java.lang.Math.abs((int)(recoveredValue93));
                           float recoveredValue95 = (float)(recoveredValue94);
                           ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2339__u00AC_((float)(recoveredValue95));
                           int recoveredValue96 = (recoveredValue27 - recoveredValue26);
                           int recoveredValue97 = (recoveredValue96 + 1);
                           float recoveredValue98 = (float)(recoveredValue97);
                           ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2581__u2539_((float)(recoveredValue98));
                           return;
                        } else {
                           ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2581__u2539_((float)(0.0F));
                           ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2339__u00AC_((float)(0.0F));
                           ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2514__u253F_((float)(0.0F));
                           ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u25A0__u253F_((float)(0.0F));
                           return;
                        }
                     }
                  }
               }
            } else {
               byte[] recoveredValue99 = ((com.spire.presentation.packages.spradja)(arg0)).spr_u258E__u232D__uFEFF__u2014_();
               byte recoveredValue100 = recoveredValue99[recoveredValue30];
               int recoveredValue101 = recoveredValue30 + (1);
               if (recoveredValue100 == 0) {
                  int recoveredValue102 = recoveredValue31 + (1);
                  if (recoveredValue102 != recoveredValue16) {
                     int recoveredValue103 = (int)(recoveredValue26);
                     int recoveredValue104 = (int)(recoveredValue27);
                     int recoveredValue105 = (int)(recoveredValue28);
                     int recoveredValue106 = (int)(recoveredValue29);
                     int recoveredValue107 = (int)(recoveredValue101);
                     int recoveredValue108 = (int)(recoveredValue102);
                     recoveredValue19 = recoveredValue103;
                     recoveredValue20 = recoveredValue104;
                     recoveredValue21 = recoveredValue105;
                     recoveredValue22 = recoveredValue106;
                     recoveredValue23 = recoveredValue107;
                     recoveredValue24 = recoveredValue108;
                     continue looprecoveredValue25;
                  } else {
                     int recoveredValue109 = recoveredValue32 + (1);
                     int recoveredValue110 = 0;
                     int recoveredValue111 = (int)(recoveredValue26);
                     int recoveredValue112 = (int)(recoveredValue27);
                     int recoveredValue113 = (int)(recoveredValue28);
                     int recoveredValue114 = (int)(recoveredValue29);
                     int recoveredValue115 = (int)(recoveredValue101);
                     int recoveredValue116 = (int)(recoveredValue110);
                     int recoveredValue117 = (int)(recoveredValue109);
                     int recoveredValue118 = (int)(recoveredValue101);
                     recoveredValue26 = recoveredValue111;
                     recoveredValue27 = recoveredValue112;
                     recoveredValue28 = recoveredValue113;
                     recoveredValue29 = recoveredValue114;
                     recoveredValue30 = recoveredValue115;
                     recoveredValue31 = recoveredValue116;
                     recoveredValue32 = recoveredValue117;
                     recoveredValue33 = recoveredValue118;
                     continue looprecoveredValue34;
                  }
               } else {
                  if (recoveredValue31 >= recoveredValue28) {
                     if (recoveredValue31 <= recoveredValue29) {
                        if (recoveredValue32 >= recoveredValue26) {
                           if (recoveredValue32 <= recoveredValue27) {
                              int recoveredValue119 = recoveredValue31 + (1);
                              if (recoveredValue119 != recoveredValue16) {
                                 int recoveredValue120 = (int)(recoveredValue26);
                                 int recoveredValue121 = (int)(recoveredValue27);
                                 int recoveredValue122 = (int)(recoveredValue28);
                                 int recoveredValue123 = (int)(recoveredValue29);
                                 int recoveredValue124 = (int)(recoveredValue101);
                                 int recoveredValue125 = (int)(recoveredValue119);
                                 recoveredValue19 = recoveredValue120;
                                 recoveredValue20 = recoveredValue121;
                                 recoveredValue21 = recoveredValue122;
                                 recoveredValue22 = recoveredValue123;
                                 recoveredValue23 = recoveredValue124;
                                 recoveredValue24 = recoveredValue125;
                                 continue looprecoveredValue25;
                              } else {
                                 int recoveredValue126 = recoveredValue32 + (1);
                                 int recoveredValue127 = 0;
                                 int recoveredValue128 = (int)(recoveredValue26);
                                 int recoveredValue129 = (int)(recoveredValue27);
                                 int recoveredValue130 = (int)(recoveredValue28);
                                 int recoveredValue131 = (int)(recoveredValue29);
                                 int recoveredValue132 = (int)(recoveredValue101);
                                 int recoveredValue133 = (int)(recoveredValue127);
                                 int recoveredValue134 = (int)(recoveredValue126);
                                 int recoveredValue135 = (int)(recoveredValue101);
                                 recoveredValue26 = recoveredValue128;
                                 recoveredValue27 = recoveredValue129;
                                 recoveredValue28 = recoveredValue130;
                                 recoveredValue29 = recoveredValue131;
                                 recoveredValue30 = recoveredValue132;
                                 recoveredValue31 = recoveredValue133;
                                 recoveredValue32 = recoveredValue134;
                                 recoveredValue33 = recoveredValue135;
                                 continue looprecoveredValue34;
                              }
                           } else {
                              int recoveredValue136 = recoveredValue32;
                              int recoveredValue137 = recoveredValue31 + (1);
                              if (recoveredValue137 != recoveredValue16) {
                                 int recoveredValue138 = (int)(recoveredValue26);
                                 int recoveredValue139 = (int)(recoveredValue136);
                                 int recoveredValue140 = (int)(recoveredValue28);
                                 int recoveredValue141 = (int)(recoveredValue29);
                                 int recoveredValue142 = (int)(recoveredValue101);
                                 int recoveredValue143 = (int)(recoveredValue137);
                                 recoveredValue19 = recoveredValue138;
                                 recoveredValue20 = recoveredValue139;
                                 recoveredValue21 = recoveredValue140;
                                 recoveredValue22 = recoveredValue141;
                                 recoveredValue23 = recoveredValue142;
                                 recoveredValue24 = recoveredValue143;
                                 continue looprecoveredValue25;
                              } else {
                                 int recoveredValue144 = recoveredValue32 + (1);
                                 int recoveredValue145 = 0;
                                 int recoveredValue146 = (int)(recoveredValue26);
                                 int recoveredValue147 = (int)(recoveredValue136);
                                 int recoveredValue148 = (int)(recoveredValue28);
                                 int recoveredValue149 = (int)(recoveredValue29);
                                 int recoveredValue150 = (int)(recoveredValue101);
                                 int recoveredValue151 = (int)(recoveredValue145);
                                 int recoveredValue152 = (int)(recoveredValue144);
                                 int recoveredValue153 = (int)(recoveredValue101);
                                 recoveredValue26 = recoveredValue146;
                                 recoveredValue27 = recoveredValue147;
                                 recoveredValue28 = recoveredValue148;
                                 recoveredValue29 = recoveredValue149;
                                 recoveredValue30 = recoveredValue150;
                                 recoveredValue31 = recoveredValue151;
                                 recoveredValue32 = recoveredValue152;
                                 recoveredValue33 = recoveredValue153;
                                 continue looprecoveredValue34;
                              }
                           }
                        } else {
                           int recoveredValue154 = recoveredValue32;
                           if (recoveredValue32 <= recoveredValue27) {
                              int recoveredValue155 = recoveredValue31 + (1);
                              if (recoveredValue155 != recoveredValue16) {
                                 int recoveredValue156 = (int)(recoveredValue154);
                                 int recoveredValue157 = (int)(recoveredValue27);
                                 int recoveredValue158 = (int)(recoveredValue28);
                                 int recoveredValue159 = (int)(recoveredValue29);
                                 int recoveredValue160 = (int)(recoveredValue101);
                                 int recoveredValue161 = (int)(recoveredValue155);
                                 recoveredValue19 = recoveredValue156;
                                 recoveredValue20 = recoveredValue157;
                                 recoveredValue21 = recoveredValue158;
                                 recoveredValue22 = recoveredValue159;
                                 recoveredValue23 = recoveredValue160;
                                 recoveredValue24 = recoveredValue161;
                                 continue looprecoveredValue25;
                              } else {
                                 int recoveredValue162 = recoveredValue32 + (1);
                                 int recoveredValue163 = 0;
                                 int recoveredValue164 = (int)(recoveredValue154);
                                 int recoveredValue165 = (int)(recoveredValue27);
                                 int recoveredValue166 = (int)(recoveredValue28);
                                 int recoveredValue167 = (int)(recoveredValue29);
                                 int recoveredValue168 = (int)(recoveredValue101);
                                 int recoveredValue169 = (int)(recoveredValue163);
                                 int recoveredValue170 = (int)(recoveredValue162);
                                 int recoveredValue171 = (int)(recoveredValue101);
                                 recoveredValue26 = recoveredValue164;
                                 recoveredValue27 = recoveredValue165;
                                 recoveredValue28 = recoveredValue166;
                                 recoveredValue29 = recoveredValue167;
                                 recoveredValue30 = recoveredValue168;
                                 recoveredValue31 = recoveredValue169;
                                 recoveredValue32 = recoveredValue170;
                                 recoveredValue33 = recoveredValue171;
                                 continue looprecoveredValue34;
                              }
                           } else {
                              int recoveredValue172 = recoveredValue32;
                              int recoveredValue173 = recoveredValue31 + (1);
                              if (recoveredValue173 != recoveredValue16) {
                                 int recoveredValue174 = (int)(recoveredValue154);
                                 int recoveredValue175 = (int)(recoveredValue172);
                                 int recoveredValue176 = (int)(recoveredValue28);
                                 int recoveredValue177 = (int)(recoveredValue29);
                                 int recoveredValue178 = (int)(recoveredValue101);
                                 int recoveredValue179 = (int)(recoveredValue173);
                                 recoveredValue19 = recoveredValue174;
                                 recoveredValue20 = recoveredValue175;
                                 recoveredValue21 = recoveredValue176;
                                 recoveredValue22 = recoveredValue177;
                                 recoveredValue23 = recoveredValue178;
                                 recoveredValue24 = recoveredValue179;
                                 continue looprecoveredValue25;
                              } else {
                                 int recoveredValue180 = recoveredValue32 + (1);
                                 int recoveredValue181 = 0;
                                 int recoveredValue182 = (int)(recoveredValue154);
                                 int recoveredValue183 = (int)(recoveredValue172);
                                 int recoveredValue184 = (int)(recoveredValue28);
                                 int recoveredValue185 = (int)(recoveredValue29);
                                 int recoveredValue186 = (int)(recoveredValue101);
                                 int recoveredValue187 = (int)(recoveredValue181);
                                 int recoveredValue188 = (int)(recoveredValue180);
                                 int recoveredValue189 = (int)(recoveredValue101);
                                 recoveredValue26 = recoveredValue182;
                                 recoveredValue27 = recoveredValue183;
                                 recoveredValue28 = recoveredValue184;
                                 recoveredValue29 = recoveredValue185;
                                 recoveredValue30 = recoveredValue186;
                                 recoveredValue31 = recoveredValue187;
                                 recoveredValue32 = recoveredValue188;
                                 recoveredValue33 = recoveredValue189;
                                 continue looprecoveredValue34;
                              }
                           }
                        }
                     } else {
                        int recoveredValue190 = recoveredValue31;
                        if (recoveredValue32 >= recoveredValue26) {
                           if (recoveredValue32 <= recoveredValue27) {
                              int recoveredValue191 = recoveredValue31 + (1);
                              if (recoveredValue191 != recoveredValue16) {
                                 int recoveredValue192 = (int)(recoveredValue26);
                                 int recoveredValue193 = (int)(recoveredValue27);
                                 int recoveredValue194 = (int)(recoveredValue28);
                                 int recoveredValue195 = (int)(recoveredValue190);
                                 int recoveredValue196 = (int)(recoveredValue101);
                                 int recoveredValue197 = (int)(recoveredValue191);
                                 recoveredValue19 = recoveredValue192;
                                 recoveredValue20 = recoveredValue193;
                                 recoveredValue21 = recoveredValue194;
                                 recoveredValue22 = recoveredValue195;
                                 recoveredValue23 = recoveredValue196;
                                 recoveredValue24 = recoveredValue197;
                                 continue looprecoveredValue25;
                              } else {
                                 int recoveredValue198 = recoveredValue32 + (1);
                                 int recoveredValue199 = 0;
                                 int recoveredValue200 = (int)(recoveredValue26);
                                 int recoveredValue201 = (int)(recoveredValue27);
                                 int recoveredValue202 = (int)(recoveredValue28);
                                 int recoveredValue203 = (int)(recoveredValue190);
                                 int recoveredValue204 = (int)(recoveredValue101);
                                 int recoveredValue205 = (int)(recoveredValue199);
                                 int recoveredValue206 = (int)(recoveredValue198);
                                 int recoveredValue207 = (int)(recoveredValue101);
                                 recoveredValue26 = recoveredValue200;
                                 recoveredValue27 = recoveredValue201;
                                 recoveredValue28 = recoveredValue202;
                                 recoveredValue29 = recoveredValue203;
                                 recoveredValue30 = recoveredValue204;
                                 recoveredValue31 = recoveredValue205;
                                 recoveredValue32 = recoveredValue206;
                                 recoveredValue33 = recoveredValue207;
                                 continue looprecoveredValue34;
                              }
                           } else {
                              int recoveredValue208 = recoveredValue32;
                              int recoveredValue209 = recoveredValue31 + (1);
                              if (recoveredValue209 != recoveredValue16) {
                                 int recoveredValue210 = (int)(recoveredValue26);
                                 int recoveredValue211 = (int)(recoveredValue208);
                                 int recoveredValue212 = (int)(recoveredValue28);
                                 int recoveredValue213 = (int)(recoveredValue190);
                                 int recoveredValue214 = (int)(recoveredValue101);
                                 int recoveredValue215 = (int)(recoveredValue209);
                                 recoveredValue19 = recoveredValue210;
                                 recoveredValue20 = recoveredValue211;
                                 recoveredValue21 = recoveredValue212;
                                 recoveredValue22 = recoveredValue213;
                                 recoveredValue23 = recoveredValue214;
                                 recoveredValue24 = recoveredValue215;
                                 continue looprecoveredValue25;
                              } else {
                                 int recoveredValue216 = recoveredValue32 + (1);
                                 int recoveredValue217 = 0;
                                 int recoveredValue218 = (int)(recoveredValue26);
                                 int recoveredValue219 = (int)(recoveredValue208);
                                 int recoveredValue220 = (int)(recoveredValue28);
                                 int recoveredValue221 = (int)(recoveredValue190);
                                 int recoveredValue222 = (int)(recoveredValue101);
                                 int recoveredValue223 = (int)(recoveredValue217);
                                 int recoveredValue224 = (int)(recoveredValue216);
                                 int recoveredValue225 = (int)(recoveredValue101);
                                 recoveredValue26 = recoveredValue218;
                                 recoveredValue27 = recoveredValue219;
                                 recoveredValue28 = recoveredValue220;
                                 recoveredValue29 = recoveredValue221;
                                 recoveredValue30 = recoveredValue222;
                                 recoveredValue31 = recoveredValue223;
                                 recoveredValue32 = recoveredValue224;
                                 recoveredValue33 = recoveredValue225;
                                 continue looprecoveredValue34;
                              }
                           }
                        } else {
                           int recoveredValue226 = recoveredValue32;
                           if (recoveredValue32 <= recoveredValue27) {
                              int recoveredValue227 = recoveredValue31 + (1);
                              if (recoveredValue227 != recoveredValue16) {
                                 int recoveredValue228 = (int)(recoveredValue226);
                                 int recoveredValue229 = (int)(recoveredValue27);
                                 int recoveredValue230 = (int)(recoveredValue28);
                                 int recoveredValue231 = (int)(recoveredValue190);
                                 int recoveredValue232 = (int)(recoveredValue101);
                                 int recoveredValue233 = (int)(recoveredValue227);
                                 recoveredValue19 = recoveredValue228;
                                 recoveredValue20 = recoveredValue229;
                                 recoveredValue21 = recoveredValue230;
                                 recoveredValue22 = recoveredValue231;
                                 recoveredValue23 = recoveredValue232;
                                 recoveredValue24 = recoveredValue233;
                                 continue looprecoveredValue25;
                              } else {
                                 int recoveredValue234 = recoveredValue32 + (1);
                                 int recoveredValue235 = 0;
                                 int recoveredValue236 = (int)(recoveredValue226);
                                 int recoveredValue237 = (int)(recoveredValue27);
                                 int recoveredValue238 = (int)(recoveredValue28);
                                 int recoveredValue239 = (int)(recoveredValue190);
                                 int recoveredValue240 = (int)(recoveredValue101);
                                 int recoveredValue241 = (int)(recoveredValue235);
                                 int recoveredValue242 = (int)(recoveredValue234);
                                 int recoveredValue243 = (int)(recoveredValue101);
                                 recoveredValue26 = recoveredValue236;
                                 recoveredValue27 = recoveredValue237;
                                 recoveredValue28 = recoveredValue238;
                                 recoveredValue29 = recoveredValue239;
                                 recoveredValue30 = recoveredValue240;
                                 recoveredValue31 = recoveredValue241;
                                 recoveredValue32 = recoveredValue242;
                                 recoveredValue33 = recoveredValue243;
                                 continue looprecoveredValue34;
                              }
                           } else {
                              int recoveredValue244 = recoveredValue32;
                              int recoveredValue245 = recoveredValue31 + (1);
                              if (recoveredValue245 != recoveredValue16) {
                                 int recoveredValue246 = (int)(recoveredValue226);
                                 int recoveredValue247 = (int)(recoveredValue244);
                                 int recoveredValue248 = (int)(recoveredValue28);
                                 int recoveredValue249 = (int)(recoveredValue190);
                                 int recoveredValue250 = (int)(recoveredValue101);
                                 int recoveredValue251 = (int)(recoveredValue245);
                                 recoveredValue19 = recoveredValue246;
                                 recoveredValue20 = recoveredValue247;
                                 recoveredValue21 = recoveredValue248;
                                 recoveredValue22 = recoveredValue249;
                                 recoveredValue23 = recoveredValue250;
                                 recoveredValue24 = recoveredValue251;
                                 continue looprecoveredValue25;
                              } else {
                                 int recoveredValue252 = recoveredValue32 + (1);
                                 int recoveredValue253 = 0;
                                 int recoveredValue254 = (int)(recoveredValue226);
                                 int recoveredValue255 = (int)(recoveredValue244);
                                 int recoveredValue256 = (int)(recoveredValue28);
                                 int recoveredValue257 = (int)(recoveredValue190);
                                 int recoveredValue258 = (int)(recoveredValue101);
                                 int recoveredValue259 = (int)(recoveredValue253);
                                 int recoveredValue260 = (int)(recoveredValue252);
                                 int recoveredValue261 = (int)(recoveredValue101);
                                 recoveredValue26 = recoveredValue254;
                                 recoveredValue27 = recoveredValue255;
                                 recoveredValue28 = recoveredValue256;
                                 recoveredValue29 = recoveredValue257;
                                 recoveredValue30 = recoveredValue258;
                                 recoveredValue31 = recoveredValue259;
                                 recoveredValue32 = recoveredValue260;
                                 recoveredValue33 = recoveredValue261;
                                 continue looprecoveredValue34;
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue262 = recoveredValue31;
                     if (recoveredValue31 <= recoveredValue29) {
                        if (recoveredValue32 >= recoveredValue26) {
                           if (recoveredValue32 <= recoveredValue27) {
                              int recoveredValue263 = recoveredValue31 + (1);
                              if (recoveredValue263 != recoveredValue16) {
                                 int recoveredValue264 = (int)(recoveredValue26);
                                 int recoveredValue265 = (int)(recoveredValue27);
                                 int recoveredValue266 = (int)(recoveredValue262);
                                 int recoveredValue267 = (int)(recoveredValue29);
                                 int recoveredValue268 = (int)(recoveredValue101);
                                 int recoveredValue269 = (int)(recoveredValue263);
                                 recoveredValue19 = recoveredValue264;
                                 recoveredValue20 = recoveredValue265;
                                 recoveredValue21 = recoveredValue266;
                                 recoveredValue22 = recoveredValue267;
                                 recoveredValue23 = recoveredValue268;
                                 recoveredValue24 = recoveredValue269;
                                 continue looprecoveredValue25;
                              } else {
                                 int recoveredValue270 = recoveredValue32 + (1);
                                 int recoveredValue271 = 0;
                                 int recoveredValue272 = (int)(recoveredValue26);
                                 int recoveredValue273 = (int)(recoveredValue27);
                                 int recoveredValue274 = (int)(recoveredValue262);
                                 int recoveredValue275 = (int)(recoveredValue29);
                                 int recoveredValue276 = (int)(recoveredValue101);
                                 int recoveredValue277 = (int)(recoveredValue271);
                                 int recoveredValue278 = (int)(recoveredValue270);
                                 int recoveredValue279 = (int)(recoveredValue101);
                                 recoveredValue26 = recoveredValue272;
                                 recoveredValue27 = recoveredValue273;
                                 recoveredValue28 = recoveredValue274;
                                 recoveredValue29 = recoveredValue275;
                                 recoveredValue30 = recoveredValue276;
                                 recoveredValue31 = recoveredValue277;
                                 recoveredValue32 = recoveredValue278;
                                 recoveredValue33 = recoveredValue279;
                                 continue looprecoveredValue34;
                              }
                           } else {
                              int recoveredValue280 = recoveredValue32;
                              int recoveredValue281 = recoveredValue31 + (1);
                              if (recoveredValue281 != recoveredValue16) {
                                 int recoveredValue282 = (int)(recoveredValue26);
                                 int recoveredValue283 = (int)(recoveredValue280);
                                 int recoveredValue284 = (int)(recoveredValue262);
                                 int recoveredValue285 = (int)(recoveredValue29);
                                 int recoveredValue286 = (int)(recoveredValue101);
                                 int recoveredValue287 = (int)(recoveredValue281);
                                 recoveredValue19 = recoveredValue282;
                                 recoveredValue20 = recoveredValue283;
                                 recoveredValue21 = recoveredValue284;
                                 recoveredValue22 = recoveredValue285;
                                 recoveredValue23 = recoveredValue286;
                                 recoveredValue24 = recoveredValue287;
                                 continue looprecoveredValue25;
                              } else {
                                 int recoveredValue288 = recoveredValue32 + (1);
                                 int recoveredValue289 = 0;
                                 int recoveredValue290 = (int)(recoveredValue26);
                                 int recoveredValue291 = (int)(recoveredValue280);
                                 int recoveredValue292 = (int)(recoveredValue262);
                                 int recoveredValue293 = (int)(recoveredValue29);
                                 int recoveredValue294 = (int)(recoveredValue101);
                                 int recoveredValue295 = (int)(recoveredValue289);
                                 int recoveredValue296 = (int)(recoveredValue288);
                                 int recoveredValue297 = (int)(recoveredValue101);
                                 recoveredValue26 = recoveredValue290;
                                 recoveredValue27 = recoveredValue291;
                                 recoveredValue28 = recoveredValue292;
                                 recoveredValue29 = recoveredValue293;
                                 recoveredValue30 = recoveredValue294;
                                 recoveredValue31 = recoveredValue295;
                                 recoveredValue32 = recoveredValue296;
                                 recoveredValue33 = recoveredValue297;
                                 continue looprecoveredValue34;
                              }
                           }
                        } else {
                           int recoveredValue298 = recoveredValue32;
                           if (recoveredValue32 <= recoveredValue27) {
                              int recoveredValue299 = recoveredValue31 + (1);
                              if (recoveredValue299 != recoveredValue16) {
                                 int recoveredValue300 = (int)(recoveredValue298);
                                 int recoveredValue301 = (int)(recoveredValue27);
                                 int recoveredValue302 = (int)(recoveredValue262);
                                 int recoveredValue303 = (int)(recoveredValue29);
                                 int recoveredValue304 = (int)(recoveredValue101);
                                 int recoveredValue305 = (int)(recoveredValue299);
                                 recoveredValue19 = recoveredValue300;
                                 recoveredValue20 = recoveredValue301;
                                 recoveredValue21 = recoveredValue302;
                                 recoveredValue22 = recoveredValue303;
                                 recoveredValue23 = recoveredValue304;
                                 recoveredValue24 = recoveredValue305;
                                 continue looprecoveredValue25;
                              } else {
                                 int recoveredValue306 = recoveredValue32 + (1);
                                 int recoveredValue307 = 0;
                                 int recoveredValue308 = (int)(recoveredValue298);
                                 int recoveredValue309 = (int)(recoveredValue27);
                                 int recoveredValue310 = (int)(recoveredValue262);
                                 int recoveredValue311 = (int)(recoveredValue29);
                                 int recoveredValue312 = (int)(recoveredValue101);
                                 int recoveredValue313 = (int)(recoveredValue307);
                                 int recoveredValue314 = (int)(recoveredValue306);
                                 int recoveredValue315 = (int)(recoveredValue101);
                                 recoveredValue26 = recoveredValue308;
                                 recoveredValue27 = recoveredValue309;
                                 recoveredValue28 = recoveredValue310;
                                 recoveredValue29 = recoveredValue311;
                                 recoveredValue30 = recoveredValue312;
                                 recoveredValue31 = recoveredValue313;
                                 recoveredValue32 = recoveredValue314;
                                 recoveredValue33 = recoveredValue315;
                                 continue looprecoveredValue34;
                              }
                           } else {
                              int recoveredValue316 = recoveredValue32;
                              int recoveredValue317 = recoveredValue31 + (1);
                              if (recoveredValue317 != recoveredValue16) {
                                 int recoveredValue318 = (int)(recoveredValue298);
                                 int recoveredValue319 = (int)(recoveredValue316);
                                 int recoveredValue320 = (int)(recoveredValue262);
                                 int recoveredValue321 = (int)(recoveredValue29);
                                 int recoveredValue322 = (int)(recoveredValue101);
                                 int recoveredValue323 = (int)(recoveredValue317);
                                 recoveredValue19 = recoveredValue318;
                                 recoveredValue20 = recoveredValue319;
                                 recoveredValue21 = recoveredValue320;
                                 recoveredValue22 = recoveredValue321;
                                 recoveredValue23 = recoveredValue322;
                                 recoveredValue24 = recoveredValue323;
                                 continue looprecoveredValue25;
                              } else {
                                 int recoveredValue324 = recoveredValue32 + (1);
                                 int recoveredValue325 = 0;
                                 int recoveredValue326 = (int)(recoveredValue298);
                                 int recoveredValue327 = (int)(recoveredValue316);
                                 int recoveredValue328 = (int)(recoveredValue262);
                                 int recoveredValue329 = (int)(recoveredValue29);
                                 int recoveredValue330 = (int)(recoveredValue101);
                                 int recoveredValue331 = (int)(recoveredValue325);
                                 int recoveredValue332 = (int)(recoveredValue324);
                                 int recoveredValue333 = (int)(recoveredValue101);
                                 recoveredValue26 = recoveredValue326;
                                 recoveredValue27 = recoveredValue327;
                                 recoveredValue28 = recoveredValue328;
                                 recoveredValue29 = recoveredValue329;
                                 recoveredValue30 = recoveredValue330;
                                 recoveredValue31 = recoveredValue331;
                                 recoveredValue32 = recoveredValue332;
                                 recoveredValue33 = recoveredValue333;
                                 continue looprecoveredValue34;
                              }
                           }
                        }
                     } else {
                        int recoveredValue334 = recoveredValue31;
                        if (recoveredValue32 >= recoveredValue26) {
                           if (recoveredValue32 <= recoveredValue27) {
                              int recoveredValue335 = recoveredValue31 + (1);
                              if (recoveredValue335 != recoveredValue16) {
                                 int recoveredValue336 = (int)(recoveredValue26);
                                 int recoveredValue337 = (int)(recoveredValue27);
                                 int recoveredValue338 = (int)(recoveredValue262);
                                 int recoveredValue339 = (int)(recoveredValue334);
                                 int recoveredValue340 = (int)(recoveredValue101);
                                 int recoveredValue341 = (int)(recoveredValue335);
                                 recoveredValue19 = recoveredValue336;
                                 recoveredValue20 = recoveredValue337;
                                 recoveredValue21 = recoveredValue338;
                                 recoveredValue22 = recoveredValue339;
                                 recoveredValue23 = recoveredValue340;
                                 recoveredValue24 = recoveredValue341;
                                 continue looprecoveredValue25;
                              } else {
                                 int recoveredValue342 = recoveredValue32 + (1);
                                 int recoveredValue343 = 0;
                                 int recoveredValue344 = (int)(recoveredValue26);
                                 int recoveredValue345 = (int)(recoveredValue27);
                                 int recoveredValue346 = (int)(recoveredValue262);
                                 int recoveredValue347 = (int)(recoveredValue334);
                                 int recoveredValue348 = (int)(recoveredValue101);
                                 int recoveredValue349 = (int)(recoveredValue343);
                                 int recoveredValue350 = (int)(recoveredValue342);
                                 int recoveredValue351 = (int)(recoveredValue101);
                                 recoveredValue26 = recoveredValue344;
                                 recoveredValue27 = recoveredValue345;
                                 recoveredValue28 = recoveredValue346;
                                 recoveredValue29 = recoveredValue347;
                                 recoveredValue30 = recoveredValue348;
                                 recoveredValue31 = recoveredValue349;
                                 recoveredValue32 = recoveredValue350;
                                 recoveredValue33 = recoveredValue351;
                                 continue looprecoveredValue34;
                              }
                           } else {
                              int recoveredValue352 = recoveredValue32;
                              int recoveredValue353 = recoveredValue31 + (1);
                              if (recoveredValue353 != recoveredValue16) {
                                 int recoveredValue354 = (int)(recoveredValue26);
                                 int recoveredValue355 = (int)(recoveredValue352);
                                 int recoveredValue356 = (int)(recoveredValue262);
                                 int recoveredValue357 = (int)(recoveredValue334);
                                 int recoveredValue358 = (int)(recoveredValue101);
                                 int recoveredValue359 = (int)(recoveredValue353);
                                 recoveredValue19 = recoveredValue354;
                                 recoveredValue20 = recoveredValue355;
                                 recoveredValue21 = recoveredValue356;
                                 recoveredValue22 = recoveredValue357;
                                 recoveredValue23 = recoveredValue358;
                                 recoveredValue24 = recoveredValue359;
                                 continue looprecoveredValue25;
                              } else {
                                 int recoveredValue360 = recoveredValue32 + (1);
                                 int recoveredValue361 = 0;
                                 int recoveredValue362 = (int)(recoveredValue26);
                                 int recoveredValue363 = (int)(recoveredValue352);
                                 int recoveredValue364 = (int)(recoveredValue262);
                                 int recoveredValue365 = (int)(recoveredValue334);
                                 int recoveredValue366 = (int)(recoveredValue101);
                                 int recoveredValue367 = (int)(recoveredValue361);
                                 int recoveredValue368 = (int)(recoveredValue360);
                                 int recoveredValue369 = (int)(recoveredValue101);
                                 recoveredValue26 = recoveredValue362;
                                 recoveredValue27 = recoveredValue363;
                                 recoveredValue28 = recoveredValue364;
                                 recoveredValue29 = recoveredValue365;
                                 recoveredValue30 = recoveredValue366;
                                 recoveredValue31 = recoveredValue367;
                                 recoveredValue32 = recoveredValue368;
                                 recoveredValue33 = recoveredValue369;
                                 continue looprecoveredValue34;
                              }
                           }
                        } else {
                           int recoveredValue370 = recoveredValue32;
                           if (recoveredValue32 <= recoveredValue27) {
                              int recoveredValue371 = recoveredValue31 + (1);
                              if (recoveredValue371 != recoveredValue16) {
                                 int recoveredValue372 = (int)(recoveredValue370);
                                 int recoveredValue373 = (int)(recoveredValue27);
                                 int recoveredValue374 = (int)(recoveredValue262);
                                 int recoveredValue375 = (int)(recoveredValue334);
                                 int recoveredValue376 = (int)(recoveredValue101);
                                 int recoveredValue377 = (int)(recoveredValue371);
                                 recoveredValue19 = recoveredValue372;
                                 recoveredValue20 = recoveredValue373;
                                 recoveredValue21 = recoveredValue374;
                                 recoveredValue22 = recoveredValue375;
                                 recoveredValue23 = recoveredValue376;
                                 recoveredValue24 = recoveredValue377;
                                 continue looprecoveredValue25;
                              } else {
                                 int recoveredValue378 = recoveredValue32 + (1);
                                 int recoveredValue379 = 0;
                                 int recoveredValue380 = (int)(recoveredValue370);
                                 int recoveredValue381 = (int)(recoveredValue27);
                                 int recoveredValue382 = (int)(recoveredValue262);
                                 int recoveredValue383 = (int)(recoveredValue334);
                                 int recoveredValue384 = (int)(recoveredValue101);
                                 int recoveredValue385 = (int)(recoveredValue379);
                                 int recoveredValue386 = (int)(recoveredValue378);
                                 int recoveredValue387 = (int)(recoveredValue101);
                                 recoveredValue26 = recoveredValue380;
                                 recoveredValue27 = recoveredValue381;
                                 recoveredValue28 = recoveredValue382;
                                 recoveredValue29 = recoveredValue383;
                                 recoveredValue30 = recoveredValue384;
                                 recoveredValue31 = recoveredValue385;
                                 recoveredValue32 = recoveredValue386;
                                 recoveredValue33 = recoveredValue387;
                                 continue looprecoveredValue34;
                              }
                           } else {
                              int recoveredValue388 = recoveredValue32;
                              int recoveredValue389 = recoveredValue31 + (1);
                              if (recoveredValue389 != recoveredValue16) {
                                 int recoveredValue390 = (int)(recoveredValue370);
                                 int recoveredValue391 = (int)(recoveredValue388);
                                 int recoveredValue392 = (int)(recoveredValue262);
                                 int recoveredValue393 = (int)(recoveredValue334);
                                 int recoveredValue394 = (int)(recoveredValue101);
                                 int recoveredValue395 = (int)(recoveredValue389);
                                 recoveredValue19 = recoveredValue390;
                                 recoveredValue20 = recoveredValue391;
                                 recoveredValue21 = recoveredValue392;
                                 recoveredValue22 = recoveredValue393;
                                 recoveredValue23 = recoveredValue394;
                                 recoveredValue24 = recoveredValue395;
                                 continue looprecoveredValue25;
                              } else {
                                 int recoveredValue396 = recoveredValue32 + (1);
                                 int recoveredValue397 = 0;
                                 int recoveredValue398 = (int)(recoveredValue370);
                                 int recoveredValue399 = (int)(recoveredValue388);
                                 int recoveredValue400 = (int)(recoveredValue262);
                                 int recoveredValue401 = (int)(recoveredValue334);
                                 int recoveredValue402 = (int)(recoveredValue101);
                                 int recoveredValue403 = (int)(recoveredValue397);
                                 int recoveredValue404 = (int)(recoveredValue396);
                                 int recoveredValue405 = (int)(recoveredValue101);
                                 recoveredValue26 = recoveredValue398;
                                 recoveredValue27 = recoveredValue399;
                                 recoveredValue28 = recoveredValue400;
                                 recoveredValue29 = recoveredValue401;
                                 recoveredValue30 = recoveredValue402;
                                 recoveredValue31 = recoveredValue403;
                                 recoveredValue32 = recoveredValue404;
                                 recoveredValue33 = recoveredValue405;
                                 continue looprecoveredValue34;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
