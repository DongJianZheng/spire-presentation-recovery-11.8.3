package com.spire.presentation.packages;


import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.sprkida;
import com.spire.presentation.packages.sprmqda;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprtzja;
import java.util.Iterator;

public class sprrkda {
   public static Object spr_u201D_ = new Object();
   public static spralq spr_u2031_ = new spralq();

   public static boolean spr_u233A__u215D_/* $VF was: spr⌺⅝ */(sprmqda sprmqda) {
      synchronized (spr_u201D_) {
         sprkida sprkida;
         if ((sprkida = spr_u201C__u215E_/* $VF was: spr“⅞ */(sprmqda, false)) == null) {
            return false;
         }

         sprkida.spr_u2019__u215E_/* $VF was: spr’⅞ */(sprmqda);
         sprkida.spr_u25CD__u215D_/* $VF was: spr◍⅝ */();
         return true;
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u2585__u2557_/* $VF was: spr▅╗ */(String s, byte[] abyte) {
      Object object = spr_u201D_;
      synchronized (spr_u201D_) {
         String s1 = sprtzja.spr_u257A__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╺﻿—﻿— */(abyte);
         sprkida sprkida;
         Object object1;
         if ((sprkida = (sprkida)spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s1)) == null) {
            spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s1, new sprkida(s, abyte));
            object1 = object;
         } else if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprkida.spr_u2122__uFE3B_/* $VF was: spr™︻ */(), s)) {
            object1 = object;
            sprkida.spr_u25CD__u215D_/* $VF was: spr◍⅝ */();
         } else {
            sprkida.dispose();
            spr_u2031_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(s1);
            spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s1, new sprkida(s, abyte));
            object1 = object;
         }

         // $VF: monitorexit
      }
   }

   public static byte[] spr_u2550__u215D_/* $VF was: spr═⅝ */(String s) {
      synchronized (spr_u201D_) {
         Iterator iterator = spr_u2031_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();

         while (iterator.hasNext()) {
            sprkida sprkida;
            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprkida = (sprkida)iterator.next()).spr_u2122__uFE3B_/* $VF was: spr™︻ */(), s)
               && sprkida.spr_u2586__u215D_/* $VF was: spr▆⅝ */()) {
               sprkida.spr_u25CD__u215D_/* $VF was: spr◍⅝ */();
               return sprkida.spr_u2539__u2018_/* $VF was: spr┹‘ */();
            }
         }

         return null;
      }
   }

   public static boolean spr_u2103__u215D_/* $VF was: spr℃⅝ */(sprmqda sprmqda) {
      synchronized (spr_u201D_) {
         sprkida sprkida;
         if ((sprkida = spr_u201C__u215E_/* $VF was: spr“⅞ */(sprmqda, true)) == null) {
            return false;
         }

         sprkida.spr_u21AE__u215C_/* $VF was: spr↮⅜ */(sprmqda);
         sprkida.spr_u25CD__u215D_/* $VF was: spr◍⅝ */();
         return true;
      }
   }

   private static /* synthetic */ sprkida spr_u201C__u215E_(sprmqda arg0, boolean arg1) {
        if (arg0 == null) {
            return null;
        }
        byte[] byArray = arg0.spr_u257D__u215C_();
        if (byArray == null || byArray.length == 0) {
            return null;
        }
        String string = sprtzja.spr_u257A__uFEFF__u2014__uFEFF__u2014_((byte[])byArray);
        sprkida sprkida2 = (sprkida)spr_u2031_.spr_u2447__u00A9_(string);
        if (sprkida2 == null) {
            return null;
        }
        if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_((String)arg0.spr_u2545__u215D_().spr_u2587__u215B_(), (String)sprkida2.spr_u2122__uFE3B_())) {
            return null;
        }
        if (arg1 && !sprkida2.spr_u2586__u215D_()) {
            sprkida2.dispose();
            spr_u2031_.spr_u2527__u00AC_(string);
            return null;
        }
        return sprkida2;
    }
}
