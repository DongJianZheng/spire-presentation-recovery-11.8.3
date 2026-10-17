package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public final class sprhiz extends sprywq {
   public static String spr_u201D_ = "urn:oasis:names:tc:opendocument:xmlns:manifest:1.0";
   public static sprsiz spr_u2031_ = new sprsiz(spr_u201D_);

   static {
      try {
         spr_u2031_.spr_u2529__u2590_/* $VF was: spr┩▐ */(spr_u201D_, sprziz.spr_u2031_, sprziz.class);
         spr_u2031_.spr_u2529__u2590_/* $VF was: spr┩▐ */(spr_u201D_, sprlkz.spr_u2031_, sprlkz.class);
      } catch (NoSuchMethodException nosuchmethodexception) {
         nosuchmethodexception.printStackTrace();
      } catch (sprpjz sprpjz) {
         sprpjz.printStackTrace();
      }
   }

   public sprziz spr_u00B6__u2594_/* $VF was: spr¶▔ */() {
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u252F__u253B_/* $VF was: spr┯┻ */(), sprziz.class);
   }

   public void spr_u253D__u2594_/* $VF was: spr┽▔ */(String s, String s1) {
      sprlkz sprlkz = null;

      sprlkz sprlkzx;
      label19: {
         try {
            sprlkz = (sprlkz)this.spr_u00B6__u2594_/* $VF was: spr¶▔ */().spr_u25A1__u253B_/* $VF was: spr□┻ */("file-entry", spr_u201D_);
         } catch (IllegalAccessException illegalaccessexception) {
            sprlkzx = sprlkz;
            illegalaccessexception.printStackTrace();
            break label19;
         } catch (InvocationTargetException invocationtargetexception) {
            sprlkzx = sprlkz;
            invocationtargetexception.printStackTrace();
            break label19;
         } catch (InstantiationException instantiationexception) {
            sprlkzx = sprlkz;
            instantiationexception.printStackTrace();
            break label19;
         }

         sprlkzx = sprlkz;
      }

      sprlkzx.spr_u2584__u2593_/* $VF was: spr▄▓ */(s);
      sprlkz.spr_u00A9__u2594_/* $VF was: spr©▔ */(s1.replace("\\", "/"));
   }

   @Override
   public sprqwq createElement(String s, String s1, String s2) {
      sprqwq sprqwq = null;

      try {
         sprqwq = spr_u2031_.spr_u25D0__u258F_/* $VF was: spr◐▏ */(s, s1, s2, this);
      } catch (IllegalAccessException illegalaccessexception) {
         illegalaccessexception.printStackTrace();
         return sprqwq != null ? sprqwq : super.createElement(s, s1, s2);
      } catch (InvocationTargetException invocationtargetexception) {
         invocationtargetexception.printStackTrace();
         return sprqwq != null ? sprqwq : super.createElement(s, s1, s2);
      } catch (InstantiationException instantiationexception) {
         instantiationexception.printStackTrace();
         return sprqwq != null ? sprqwq : super.createElement(s, s1, s2);
      }

      return sprqwq != null ? sprqwq : super.createElement(s, s1, s2);
   }
}
