package com.spire.presentation.packages;

import com.spire.presentation.AppException;
import java.lang.reflect.InvocationTargetException;

public class sprfpz extends sprkyq {
   public static final String spr_uFE3B_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/chart";
   public static final String spr_u00A7_ = "http://schemas.openxmlformats.org/drawingml/2006/chart";
   public sprqhca spr_u2046_ = new sprqhca();
   public static final String spr_u2122_ = "http://schemas.microsoft.com/office/2014/relationships/chartEx";
   public static final String spr_u2022_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
   public static final String spr_u00AE_ = "http://schemas.microsoft.com/office/drawing/2014/chartex";
   public static final String spr_u201C_ = "http://schemas.openxmlformats.org/presentationml/2006/main";
   public static final String spr_u2018_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/themeOverride";
   public static final String spr_u2020_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/package";
   public static final String spr_u201D_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/chartUserShapes";
   public static sprpyy spr_u2031_;

      public void spr_u2515__u253B_() throws com.spire.presentation.packages.sprpvaa {
      tryExitrecoveredValue0: {
try {
         com.spire.presentation.packages.sprqhca recoveredValue1 = ((com.spire.presentation.packages.sprfpz)(this)).spr_u2046_;
         ((com.spire.presentation.packages.sprqhca)(recoveredValue1)).spr_u2154__u2109_((com.spire.presentation.packages.sprkyq)(this));
         
         break tryExitrecoveredValue0;
      } catch (java.lang.IllegalAccessException recoveredValue3) {
         ((java.lang.IllegalAccessException)(recoveredValue3)).printStackTrace();
         
         break tryExitrecoveredValue0;
      } catch (java.lang.reflect.InvocationTargetException recoveredValue5) {
         ((java.lang.reflect.InvocationTargetException)(recoveredValue5)).printStackTrace();
         
         break tryExitrecoveredValue0;
      } catch (java.lang.InstantiationException recoveredValue7) {
         ((java.lang.InstantiationException)(recoveredValue7)).printStackTrace();
         
         break tryExitrecoveredValue0;
      }
      }
      super.spr_u2515__u253B_();
      return;
   }


   static {
      try {
         spr_u2031_ = new sprpyy("http://schemas.openxmlformats.org/drawingml/2006/chart", sprhfr.class);
         spr_u2031_.spr_u2031_ = "ChartDocument";
         spr_u2031_.spr_u2529__u2590_/* $VF was: spr┩▐ */("http://schemas.openxmlformats.org/drawingml/2006/chart", sprbpz.spr_u2031_[0], sprbpz.class);
         spr_u2031_.spr_u2529__u2590_/* $VF was: spr┩▐ */("http://schemas.openxmlformats.org/drawingml/2006/main", sprbiz.spr_u2031_, sprbiz.class);
         spr_u2031_.spr_u2529__u2590_/* $VF was: spr┩▐ */("http://schemas.openxmlformats.org/drawingml/2006/chart", sprecz.spr_u201D_, sprecz.class);
         spr_u2031_.spr_u2529__u2590_/* $VF was: spr┩▐ */("http://schemas.openxmlformats.org/drawingml/2006/main", sprzgz.spr_u2031_, sprzgz.class);
         spr_u2031_.spr_u2529__u2590_/* $VF was: spr┩▐ */("http://schemas.microsoft.com/office/drawing/2014/chartex", sprecz.spr_u201D_, sprecz.class);
      } catch (NoSuchMethodException nosuchmethodexception) {
         nosuchmethodexception.printStackTrace();
      } catch (AppException appexception) {
         appexception.printStackTrace();
      }
   }

   @Override
   public void spr_u254B__u253A_/* $VF was: spr╋┺ */() throws Exception {
      this.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
      this.spr_u2046_.spr_u2505__u253B_/* $VF was: spr┅┻ */(this);
      super.spr_u254B__u253A_/* $VF was: spr╋┺ */();
   }

   public sprfpz(sprqkz sprqkz) {
      super(sprqkz);
      super.spr_u2018_ = true;
   }

   @Override
   public sprpyy spr_u2586__u253B_/* $VF was: spr▆┻ */() {
      return spr_u2031_;
   }
}
