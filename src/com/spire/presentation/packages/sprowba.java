package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprowba {
   public void spr_u2587__u2539_(sprhfr sprhfr, String s, String s1) {
      sprhfr sprhfrx = sprhfr.spr_u2120__u253A_(s, s1);
      this.spr_u2527__u2539_(sprhfrx);
   }

   public void spr_u25A6__u2539_(sprhfr sprhfr, String s, String s1) {
      sprhfr sprhfrx = null;

      sprowba sprowba;
      label19: {
         try {
            sprhfrx = sprhfr.spr_u25A1__u253B_(s, s1);
         } catch (IllegalAccessException illegalaccessexception) {
            sprowba = this;
            illegalaccessexception.printStackTrace();
            break label19;
         } catch (InvocationTargetException invocationtargetexception) {
            sprowba = this;
            invocationtargetexception.printStackTrace();
            break label19;
         } catch (InstantiationException instantiationexception) {
            sprowba = this;
            instantiationexception.printStackTrace();
            break label19;
         }

         sprowba = this;
      }

      sprowba.spr_u2120__u2539_(sprhfrx);
   }


   private void spr_u2527__u2539_(sprhfr source) {
   }

   private void spr_u2120__u2539_(com.spire.presentation.packages.sprhfr arg0) {
      return;
   }
}
