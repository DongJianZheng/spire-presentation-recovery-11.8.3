package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprqeca {
   public sprhfr spr_u203C_;
   public sprptba spr_u201D_;
   public static String spr_u2031_ = "layout";

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u203C_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprptba.spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u201D_ = new sprptba();
         this.spr_u201D_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) {
      sprqeca sprqeca;
      label39: {
         try {
            sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         } catch (IllegalAccessException illegalaccessexception1) {
            sprqeca = this;
            illegalaccessexception1.printStackTrace();
            break label39;
         } catch (InvocationTargetException invocationtargetexception1) {
            sprqeca = this;
            invocationtargetexception1.printStackTrace();
            break label39;
         } catch (InstantiationException instantiationexception1) {
            sprqeca = this;
            instantiationexception1.printStackTrace();
            break label39;
         }

         sprqeca = this;
      }

      label35: {
         label34:
         if (sprqeca.spr_u201D_ != null) {
            try {
               this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
            } catch (IllegalAccessException illegalaccessexception) {
               sprqeca = this;
               illegalaccessexception.printStackTrace();
               break label35;
            } catch (InstantiationException instantiationexception) {
               sprqeca = this;
               instantiationexception.printStackTrace();
               break label35;
            } catch (InvocationTargetException invocationtargetexception) {
               invocationtargetexception.printStackTrace();
               break label34;
            }

            sprqeca = this;
            break label35;
         }

         sprqeca = this;
      }

      if (sprqeca.spr_u203C_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u203C_);
      }
   }
}
