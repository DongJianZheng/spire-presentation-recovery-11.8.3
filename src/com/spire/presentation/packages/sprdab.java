package com.spire.presentation.packages;

public final class sprdab {
      public static com.spire.presentation.packages.sprsma spr_u2156__u2020_(com.spire.presentation.packages.sprzcb arg0, com.spire.presentation.packages.sprsma arg1, com.spire.presentation.packages.sprsma arg2) {
      com.spire.presentation.packages.sprjta recoveredValue0 = ((com.spire.presentation.packages.sprzcb)(arg0)).spr_uFE3C__u2042_();
      com.spire.presentation.packages.sprula recoveredValue1 = ((com.spire.presentation.packages.sprjta)(recoveredValue0)).spr_u2031__u2046_((com.spire.presentation.packages.sprula)(arg1));
      com.spire.presentation.packages.sprula recoveredValue2 = ((com.spire.presentation.packages.sprula)(recoveredValue1)).spr_u2122__u2046_((com.spire.presentation.packages.sprula)(arg2));
      com.spire.presentation.packages.sprsma recoveredValue3 = (com.spire.presentation.packages.sprsma)((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprsma)(recoveredValue3);
   }


   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 3 << 1;
      int k1 = 2 << 3 ^ 2;
      int l1 = 4 << 4 ^ 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static sprsma[] spr_u2102__u2046_/* $VF was: sprℂ⁆ */(sprlhb sprlhb, sprsma sprsma) {
      int i = sprlhb.spr_u2522__u2046_/* $VF was: spr┢⁆ */();
      sprkqa sprkqax = sprlhb.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
      sprmpa sprmpa = sprlhb.spr_u2580__u2020_/* $VF was: spr▀† */();
      sprxta sprxta = sprlhb.spr_u2242__u2042_/* $VF was: spr≂⁂ */();
      sprjta sprjta = sprlhb.spr_u2507__u2046_/* $VF was: spr┇⁆ */();
      sprxta[] asprxta = sprlhb.spr_u2542__u2046_/* $VF was: spr╂⁆ */();
      sprkqa sprkqax__local46_14 = sprkqax.spr_u2586__u2021_/* $VF was: spr▆‡ */();
      sprsma sprsmax = (sprsma)sprsma.spr_u2153__u2046_/* $VF was: spr⅓⁆ */(sprkqax__local46_14);
      sprsma sprsmaxx = sprqra.spr_u2583__u2021_/* $VF was: spr▃‡ */((sprsma)sprjta.spr_u2553__u2046_/* $VF was: spr╓⁆ */(sprsmax), sprmpa, sprxta, asprxta);
      sprsma sprsmaxxx = (sprsma)((sprsma)sprsmax.spr_u2122__u2046_/* $VF was: spr™⁆ */(sprsmaxx)).spr_u2153__u2046_/* $VF was: spr⅓⁆ */(sprkqax__local46_14);
      sprsmaxx = (sprsma)sprsmaxx.spr_u2153__u2046_/* $VF was: spr⅓⁆ */(sprkqax__local46_14);
      sprsma sprsmaxxxx = sprsmaxxx.spr_u2587__u2046_/* $VF was: spr▇⁆ */(i);
      sprsma[] asprsma = new sprsma[2];
      boolean flag = true;
      asprsma[0] = sprsmaxxxx;
      asprsma[1] = sprsmaxx;
      return asprsma;
   }
}
