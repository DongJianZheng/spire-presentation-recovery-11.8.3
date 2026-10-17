package com.spire.presentation.packages;


import com.spire.presentation.drawing.SchemeColor;
import com.spire.presentation.packages.sprbjv;
import com.spire.presentation.packages.sprdtr;
import com.spire.presentation.packages.spregv;
import com.spire.presentation.packages.sprhpw;
import com.spire.presentation.packages.sprlqy;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprqmt;
import com.spire.presentation.packages.sprqtx;
import com.spire.presentation.packages.sprrxs;
import com.spire.presentation.packages.sprviy;
import com.spire.presentation.packages.sprvps;
import com.spire.presentation.packages.sprwiy;
import com.spire.presentation.packages.sprybt;
import com.spire.presentation.packages.sprzjy;
public class spravr {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 3 << 1;
      int k1 = 4 << 4 ^ 3 << 1;
      int l1 = (2 ^ 5) << 3 ^ 1;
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

   public static void spr_u2020__u2544_/* $VF was: spr†╄ */(sprqmt sprqmt, sprlqy sprlqy, sprqtx sprqtx) throws Exception {
      if (sprlqy.spr_u251C__u2586_/* $VF was: spr├▆ */() == null) {
         throw new IllegalStateException();
      }

      sprviy a;
      sprviy sprviyx = a = sprlqy.spr_u251C__u2586_/* $VF was: spr├▆ */();
      sprdtr.spr_u2503__u2543_/* $VF was: spr┃╃ */(sprqmt.spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */(), sprlqy, a.spr_u2525__u2585_/* $VF was: spr┥▅ */(), sprqtx);
      spr_u2514__u2543_/* $VF was: spr└╃ */(sprqmt, sprviyx, sprqtx);
   }

   public static void spr_u2501__u2544_/* $VF was: spr━╄ */(sprqmt sprqmt, sprwiy sprwiy, sprqtx sprqtx) throws Exception {
      if (sprwiy.spr_u251C__u2586_/* $VF was: spr├▆ */() == null) {
         throw new IllegalStateException();
      }

      sprviy a;
      sprviy sprviyx = a = sprwiy.spr_u251C__u2586_/* $VF was: spr├▆ */();
      sprdtr.spr_u250A__u2543_/* $VF was: spr┊╃ */(sprqmt.spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */(), sprwiy, a.spr_u2525__u2585_/* $VF was: spr┥▅ */(), sprqtx);
      spr_u2514__u2543_/* $VF was: spr└╃ */(sprqmt, sprviyx, sprqtx);
   }

   private static /* synthetic */ void spr_u2514__u2543_(sprqmt timeNodeAnimateColorBehavior, sprviy timeColorBehavior, sprqtx deserializationContext) throws Exception {
        sprhpw a;
        if (timeColorBehavior == null) {
            throw new IllegalStateException();
        }
        if (timeColorBehavior.spr_u2530__u2584_().spr_u2541__u2556_()) {
            a = timeNodeAnimateColorBehavior.spr_u252C__u2553_().spr_u322F__u20E0__u00AE_();
            spravr.spr_u2531__u2543_(a.spr_u2159__u257A_(), timeColorBehavior.spr_u2530__u2584_().spr_u2535__u2557_(), deserializationContext);
        }
        if (timeColorBehavior.spr_u2530__u2584_().spr_u215C__u2557_()) {
            a = timeNodeAnimateColorBehavior.spr_u21AE__u2555_().spr_u322F__u20E0__u00AE_();
            spravr.spr_u2531__u2543_(a.spr_u2159__u257A_(), timeColorBehavior.spr_u2530__u2584_().spr_u258A__u2547_(), deserializationContext);
        }
    }

   private static /* synthetic */ void spr_u2531__u2543_(sprrxs addColorDelegate, sprvps color, sprqtx deserializationContext) throws Exception {
        switch ((int)color.spr_u2446__u2556_()) {
            case 0: {
                ((sprbjv)addColorDelegate.spr_u25A7__u2506_("srgbClr").spr_u2514__u2022_()).spr_u201D__u257E_(spravr.spr_u222D__u2543_(color));
                return;
            }
            case 2: {
                ((spregv)addColorDelegate.spr_u25A7__u2506_("schemeClr").spr_u2514__u2022_()).spr_u322D__u20DF__u257C_(SchemeColor.BACKGROUND_1);
                return;
            }
        }
        throw new UnsupportedOperationException();
    }


    private static  long spr_u222D__u2543_(sprvps color) {
        int n;
        int a = 0;
        try {
            n = a = sprmqja.spr_u2581__u2528_(color.spr_u21C6__u2556_(), color.spr_u2583__u2556_(), color.spr_u2551__u2557_()).spr_u2447__u2528_();
        }
        catch (Exception a2) {
            n = a;
            a2.printStackTrace();
        }
        a = n & 0xFFFFFF;
        return a;
    }
}
