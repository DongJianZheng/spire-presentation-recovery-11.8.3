package com.spire.presentation.packages;

import com.spire.presentation.AppException;
import java.lang.reflect.InvocationTargetException;

public class spreuy extends sprywq {
   public static sprpyy spr_u203C_ = new sprpyy(spreuy.spr_u201D_);
   public static String spr_u201D_ = "http://schemas.openxmlformats.org/package/2006/relationships";
   public String spr_u2031_ = null;

   @Override
   public sprqwq createElement(String s, String s1, String s2) {
      sprqwq sprqwq = null;

      try {
         try {
            try {
               sprqwq = spr_u203C_.spr_u25D0__u258F_/* $VF was: spr◐▏ */(s, s1, s2, this);
            } catch (InvocationTargetException invocationtargetexception) {
               invocationtargetexception.printStackTrace();
            }
         } catch (InstantiationException instantiationexception) {
            instantiationexception.printStackTrace();
         }
      } catch (IllegalAccessException illegalaccessexception) {
         illegalaccessexception.printStackTrace();
      }

      return sprqwq != null ? sprqwq : super.createElement(s, s1, s2);
   }

   public sprbxy spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */() {
      sprnxga a;
      return (a = this.spr_u2545__u253B_/* $VF was: spr╅┻ */(sprbxy.spr_u2031_)).spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0 ? (sprbxy)a.spr_uFE3B__uFE3C__uFEFF__u2014_/* $VF was: spr︻︼﻿— */(0) : null;
   }

   static {
      spr_u203C_.spr_u2031_ = "RelationshipsDocument";

      try {
         spr_u203C_.spr_u2018__u2590_/* $VF was: spr‘▐ */(sprbxy.spr_u2031_, sprbxy.class);
      } catch (NoSuchMethodException nosuchmethodexception1) {
         nosuchmethodexception1.printStackTrace();
      } catch (AppException appexception1) {
         appexception1.printStackTrace();
      }

      try {
         spr_u203C_.spr_u2018__u2590_/* $VF was: spr‘▐ */(sprwzy.spr_u201D_, sprwzy.class);
      } catch (NoSuchMethodException nosuchmethodexception) {
         nosuchmethodexception.printStackTrace();
      } catch (AppException appexception) {
         appexception.printStackTrace();
      }
   }
}
