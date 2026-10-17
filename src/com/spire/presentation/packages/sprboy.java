package com.spire.presentation.packages;

@sprtea
public class sprboy {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 2;
      int k1 = 4 << 4 ^ (2 ^ 5) << 1;
      int l1 = 5 << 4 ^ 1;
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

   public static void spr_u2122__u258D_/* $VF was: spr™▍ */(spruot spruot, sprphy sprphy, spryvx spryvx) {
      if (spruot != null) {
         if (sprphy == null) {
            throw new IllegalStateException();
         }

         sprlhy sprlhy = new sprlhy();
         sprphy.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprlhy);
         spr_u2591__u258E_/* $VF was: spr░▎ */(spruot, sprlhy);
         sprtxx sprtxx = new sprtxx();
         sprlhy.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprtxx);
         spryoy.spr_u2507__u258D_/* $VF was: spr┇▍ */(spruot.spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */(), sprtxx, spryvx);
      }
   }


    private static  void spr_u2591__u258E_(spruot animateRotationBehaviorElementData, sprlhy timeRotationBehaviorContainer) {
        spruot spruot2;
        spruot spruot3;
        if (animateRotationBehaviorElementData == null) {
            throw new NullPointerException();
        }
        if (timeRotationBehaviorContainer == null) {
            throw new NullPointerException();
        }
        spryzx a = new spryzx();
        timeRotationBehaviorContainer.spr_u251F__u2556_().add(a);
        if (animateRotationBehaviorElementData.spr_u215E__u2557_() != Float.NaN) {
            spruot spruot4 = animateRotationBehaviorElementData;
            spruot3 = spruot4;
            a.spr_u2525__u2556_(true);
            a.spr_u2579__u2556_(spruot4.spr_u215E__u2557_());
        } else {
            a.spr_u2525__u2556_(false);
            spruot3 = animateRotationBehaviorElementData;
        }
        if (spruot3.spr_u2535__u2556_() != Float.NaN) {
            spruot spruot5 = animateRotationBehaviorElementData;
            spruot2 = spruot5;
            a.spr_u201D__u2556_(true);
            a.spr_u257C__u2556_(spruot5.spr_u2535__u2556_());
        } else {
            a.spr_u201D__u2556_(false);
            a.spr_u257C__u2556_(0.0f);
            spruot2 = animateRotationBehaviorElementData;
        }
        spryzx spryzx2 = a;
        if (spruot2.spr_u3004__u2556_() != Float.NaN) {
            spryzx2.spr_u06E9__u2556_(true);
            a.spr_u2586__u2556_(animateRotationBehaviorElementData.spr_u3004__u2556_());
            return;
        }
        spryzx2.spr_u06E9__u2556_(false);
        a.spr_u2586__u2556_(360.0f);
    }
}
