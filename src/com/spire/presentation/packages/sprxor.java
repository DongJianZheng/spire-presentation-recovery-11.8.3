package com.spire.presentation.packages;

import com.spire.presentation.drawing.ColorFormat;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public abstract class sprxor extends sprbgr {
   public sprzrr spr_u2020_;
   private static final sprusca spr_u2026_;
   public sprxrr spr_u203C_;
   public sprwvn spr_u201D_;
   public sprbrr spr_u2031_;

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) {
      String s = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("hueDir", "", "cw");
      this.spr_u2020_ = "cw".equals(s) ? sprzrr.spr_u2020_ : sprzrr.spr_u2026_;
      s = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("meth", "", "span");
      sprxor sprxor;
      switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:
            sprxor = this;


            this.spr_u2031_ = sprbrr.spr_u2020_;
            break;
         case 1:
            sprxor = this;
            this.spr_u2031_ = sprbrr.spr_u203C_;
            break;
         case 2:
            this.spr_u2031_ = sprbrr.spr_u2026_;
         default:
            sprxor = this;
      }

      sprxor.spr_u2020__u250D_/* $VF was: spr†┍ */().clear();

      int a;
      for (int j = a = 0; j < sprhfr.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ++a) {
         sprhfr sprhfrx = null;
         if (sprhfr.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(a) instanceof sprhfr) {
            sprhfrx = (sprhfr)sprhfr.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(a);
            ColorFormat colorformat = null;

            label37: {
               try {
                  colorformat = new ColorFormat(null);
               } catch (Exception exception) {
                  exception.printStackTrace();
                  break label37;
               }

            }

            colorformat.spr_u251A__u2557_/* $VF was: spr┚╗ */(sprhfrx);
            this.spr_u2020__u250D_/* $VF was: spr†┍ */().add(colorformat);
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("hueDir", "", this.spr_u2020_ == sprzrr.spr_u2020_ ? "cw" : "ccw", "cw");
      sprxor sprxor;
      switch (sprrlr.spr_u2031_[this.spr_u2031_.ordinal()]) {
         case 1:

            sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("meth", "", "span", "span");
            sprxor = this;
            break;
         case 2:
            sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("meth", "", spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("e/e:c"), "span");
            sprxor = this;
            break;
         case 3:
            sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("meth", "", "repeat", "span");
         default:
            sprxor = this;
      }

      Iterator a;
      for (Iterator iterator1 = a = sprxor.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((ColorFormat)a.next()).spr_u21C7__u2557_/* $VF was: spr⇇╗ */(sprhfr, null, "http://schemas.openxmlformats.org/drawingml/2006/main", false);
      }
   }

   public sprbrr spr_u2535__u253F_/* $VF was: spr┵┿ */() {
      return this.spr_u2031_;
   }

   public abstract sprxrr spr_u2583_/* $VF was: spr▃ */();

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "span";
      astring[1] = sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\b(\u001d.");
      astring[2] = "repeat";
      spr_u2026_ = new sprusca(astring);
   }

   public sprwvn spr_u2020__u250D_/* $VF was: spr†┍ */() {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new sprwvn();
      }

      return this.spr_u201D_;
   }
}
