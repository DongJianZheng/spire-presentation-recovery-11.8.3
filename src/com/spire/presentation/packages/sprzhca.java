package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprzhca {
   public float spr_u203C_ = Float.NaN;
   public sprtwba spr_u201D_;
   public String spr_u2031_;

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) {
      sprhfr sprhfrx;
      label18: {
         try {
            sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(this.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         } catch (IllegalAccessException illegalaccessexception) {
            sprhfrx = sprhfr;
            illegalaccessexception.printStackTrace();
            break label18;
         } catch (InvocationTargetException invocationtargetexception) {
            sprhfrx = sprhfr;
            invocationtargetexception.printStackTrace();
            break label18;
         } catch (InstantiationException instantiationexception) {
            sprhfrx = sprhfr;
            instantiationexception.printStackTrace();
            break label18;
         }

         sprhfrx = sprhfr;
      }

      sprhfrx.spr_u2156__u253A_/* $VF was: spr⅖┺ */("val", "", this.spr_u203C_, Float.NaN);
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(this.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u203C_ = sprhfr.spr_u258E__u253A_/* $VF was: spr▎┺ */("val", "", Float.NaN);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprzhca(sprtwba sprtwba) {
      this.spr_u201D_ = sprtwba;
      switch (sprkeca.spr_u2031_[this.spr_u201D_.ordinal()]) {
         case 1:

            this.spr_u2031_ = "w";
            return;
         case 2:
            this.spr_u2031_ = "h";
            return;
         case 3:
            this.spr_u2031_ = "x";
            return;
         case 4:
            this.spr_u2031_ = "y";
      }
   }
}
