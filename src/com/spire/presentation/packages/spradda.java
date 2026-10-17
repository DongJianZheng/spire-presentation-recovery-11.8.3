package com.spire.presentation.packages;

import java.io.IOException;

public class spradda {
   public static sprww spr_u2591__u2158_/* $VF was: spr░⅘ */(sprfxca sprfxca) {
      return spr_u2030__u2159_/* $VF was: spr‰⅙ */(sprfxca.spr_u2530__u2018_/* $VF was: spr┰‘ */(sprude.spr_u232C_));
   }

   public static sprvva spr_u252E__u2159_/* $VF was: spr┮⅙ */(sprxue sprxue) {
      try {
         return sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(sprxue.spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
      } catch (IOException ioexception) {
         throw new sprlcia(ioexception.getMessage());
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 3 << 1;
      int l1 = 1 << 3 ^ 3;
      int i2 = 1 << 3 ^ 4;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static sprww spr_u2524__u2159_/* $VF was: spr┤⅙ */(sprfxca sprfxca) {
      return spr_u2030__u2159_/* $VF was: spr‰⅙ */(sprfxca.spr_u2530__u2018_/* $VF was: spr┰‘ */(sprude.spr_u232C_));
   }

   private static sprww spr_u2030__u2159_(sprxue arg0) {
      sprvz var1 = sprkeda.spr_u2587__u2158_();
      if (arg0 != null) {
         try {
            for (Object __recoveredObject57 : (Iterable)sprpse.spr_u2531__u201C_(spr_u252E__u2159_(arg0))) { sprmee var4 = (sprmee)__recoveredObject57;
               sprvz var5;
               (var5 = sprkeda.spr_u2587__u2158_()).spr_u3028__u00AC_(spresca.spr_u2243__u2158_(var4.spr_u2502__uFEFF__u2014_()));
               sprvz var10000;
               switch (var4.spr_u2502__uFEFF__u2014_()) {
                  case 0:
                  case 3:
                  case 5:

                     var5.spr_u3028__u00AC_(var4.spr_u232D__uFEFF__u2014_().spr_u201C_());
                     var10000 = var1;
                     break;
                  case 1:
                  case 2:
                  case 6:
                     var5.spr_u3028__u00AC_(((sprx)var4.spr_u232D__uFEFF__u2014_()).spr_u2327_());
                     var10000 = var1;
                     break;
                  case 4:
                     var5.spr_u3028__u00AC_(spruib.spr_u2531__u201C_(var4.spr_u232D__uFEFF__u2014_()).toString());
                     var10000 = var1;
                     break;
                  case 7:
                     var5.spr_u3028__u00AC_(sprlqe.spr_u2531__u201C_(var4.spr_u232D__uFEFF__u2014_()).spr_u222D__u21C6_());
                     var10000 = var1;
                     break;
                  case 8:
                     var5.spr_u3028__u00AC_(sprtzd.spr_u2531__u201C_(var4.spr_u232D__uFEFF__u2014_()).spr_u2539__u2018_());
                     var10000 = var1;
                     break;
                  default:
                     String[] var10002 = new String[2];
                     boolean var10004 = true;
                     var10002[0] = sprrhn.spr_u2156__u201C_("CBe\u0003uBf\u0003oVlAdQ;\u0003");
                     var10002[1] = sprmija.spr_u2243_(var4.spr_u2502__uFEFF__u2014_());
                     throw new sprwdda(sprraia.spr_u2553__u222B__uFEFF__u2014_(var10002));
               }

               var10000.spr_u3028__u00AC_(var5);
            }
         } catch (RuntimeException var6) {
            throw new sprsuca(var6.getMessage());
         }
      }

      return var1;
   }
}
