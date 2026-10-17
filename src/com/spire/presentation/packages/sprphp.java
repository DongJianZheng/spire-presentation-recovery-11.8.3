package com.spire.presentation.packages;

@sprtea
public class sprphp {
   private static String spr_u00AE_;
   private static String spr_u00A9_;
   private static sprrpp spr_u2019_ = new sprrpp();
   private static final float spr_u00B6_ = 1.0F;
   private static final float spr_u201C_ = 0.95F;
   private static String spr_u2018_;
   private static final float spr_u2020_ = 0.95F;
   private static final float spr_u2026_ = 0.85F;
   private static sprrpp spr_u203C_ = new sprrpp();
   private static String spr_u201D_;
   private static final float spr_u2031_ = 1.0F;

   static {
      spr_u2521__u251F_/* $VF was: spr┡┟ */();
      spr_u2440__u251F_/* $VF was: spr⑀┟ */();
      spr_u2440__u2527_/* $VF was: spr⑀┧ */();
   }

   public static sprcip spr_u2589__u251F_/* $VF was: spr▉┟ */() {
      sprcip sprcip = new sprcip();
      int[] aint;
      int i = (aint = sprmip.spr_u2551__u00AC_/* $VF was: spr║¬ */()).length;

      int j;
      for (int k1 = j = 0; k1 < i; k1 = ++j) {
         int k = aint[j];
         String[] astring;
         int l = (astring = (String[])spr_u2019_.spr_u2534_/* $VF was: spr┴ */(k)).length;

         int i1;
         for (int j1 = i1 = 0; j1 < l; j1 = i1) {
            String s = astring[i1];
            i1++;
            sprcip.spr_u2533__u2444_/* $VF was: spr┳⑄ */(s, spr_u2020__u251F_/* $VF was: spr†┟ */(k));
         }
      }

      return sprcip;
   }

   public static float spr_u2592__u251F_/* $VF was: spr▒┟ */(String s) {
      int[] aint;
      int i = (aint = sprmip.spr_u2551__u00AC_/* $VF was: spr║¬ */()).length;

      int j;
      for (int l = j = 0; l < i; l = ++j) {
         int k = aint[j];
         if (sprkpp.spr_u2514__u252B_/* $VF was: spr└┫ */((String[])spr_u2019_.spr_u2534_/* $VF was: spr┴ */(k), s)) {
            return 1.0F;
         }
      }

      if (!sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(s)) {
         return 1.0F;
      } else if (s.equals(spr_u201D_)) {
         return spr_u2154__u2526_/* $VF was: spr⅔┦ */(0);
      } else if (s.equals(spr_u00AE_)) {
         return spr_u2154__u2526_/* $VF was: spr⅔┦ */(1);
      } else if (s.equals(spr_u2018_)) {
         return spr_u2154__u2526_/* $VF was: spr⅔┦ */(2);
      } else if (s.equals(spr_u00A9_)) {
         return spr_u2154__u2526_/* $VF was: spr⅔┦ */(3);
      } else {
         String s1;
         if ((s1 = s.toLowerCase()).contains(sprcwr.spr_u2156__u201C_/* $VF was: spr⅖“ */("OiNeZ")) && s1.contains(sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u00152\u0007"))) {
            return spr_u2154__u2526_/* $VF was: spr⅔┦ */(0);
         } else if (s1.contains(sprcwr.spr_u2156__u201C_/* $VF was: spr⅖“ */("OiNeZ"))) {
            return spr_u2154__u2526_/* $VF was: spr⅔┦ */(1);
         } else if (s1.contains(sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u00152\u0007"))) {
            return spr_u2154__u2526_/* $VF was: spr⅔┦ */(0);
         } else if (s1.contains("mono")) {
            return spr_u2154__u2526_/* $VF was: spr⅔┦ */(2);
         } else {
            return s1.contains("math") ? spr_u2154__u2526_/* $VF was: spr⅔┦ */(3) : 1.0F;
         }
      }
   }

   private static float spr_u2154__u2526_(int arg0) {
      switch (arg0) {
         case 0:

            return 1.0F;
         case 1:
            return 0.85F;
         case 2:
            return 0.95F;
         case 3:
            return 0.95F;
         default:
            return 1.0F;
      }
   }

   private static void spr_u2440__u251F_() {
      com.spire.presentation.packages.sprrpp recoveredValue0 = com.spire.presentation.packages.sprphp.spr_u203C_;
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprphp.spr_u201D_;
      ((com.spire.presentation.packages.sprrpp)(recoveredValue0)).spr_u222B__u2514_((int)(0), (java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprrpp recoveredValue3 = com.spire.presentation.packages.sprphp.spr_u203C_;
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprphp.spr_u00AE_;
      ((com.spire.presentation.packages.sprrpp)(recoveredValue3)).spr_u222B__u2514_((int)(1), (java.lang.Object)(recoveredValue4));
      com.spire.presentation.packages.sprrpp recoveredValue6 = com.spire.presentation.packages.sprphp.spr_u203C_;
      java.lang.String recoveredValue7 = com.spire.presentation.packages.sprphp.spr_u2018_;
      ((com.spire.presentation.packages.sprrpp)(recoveredValue6)).spr_u222B__u2514_((int)(2), (java.lang.Object)(recoveredValue7));
      com.spire.presentation.packages.sprrpp recoveredValue9 = com.spire.presentation.packages.sprphp.spr_u203C_;
      java.lang.String recoveredValue10 = com.spire.presentation.packages.sprphp.spr_u00A9_;
      ((com.spire.presentation.packages.sprrpp)(recoveredValue9)).spr_u222B__u2514_((int)(3), (java.lang.Object)(recoveredValue10));
      return;
   }

   private static void spr_u2521__u251F_() {
      java.lang.String recoveredValue0 = "Roboto Regular";
      com.spire.presentation.packages.sprphp.spr_u201D_ = recoveredValue0;
      java.lang.String recoveredValue1 = "Noto Serif";
      com.spire.presentation.packages.sprphp.spr_u00AE_ = recoveredValue1;
      java.lang.String recoveredValue2 = "Droid Sans Mono";
      com.spire.presentation.packages.sprphp.spr_u2018_ = recoveredValue2;
      java.lang.String recoveredValue3 = "Roboto Light";
      com.spire.presentation.packages.sprphp.spr_u00A9_ = recoveredValue3;
      return;
   }

   private static java.lang.String spr_u2020__u251F_(int arg0) {
      com.spire.presentation.packages.sprrpp recoveredValue0 = com.spire.presentation.packages.sprphp.spr_u203C_;
      java.lang.Object recoveredValue1 = ((com.spire.presentation.packages.sprrpp)(recoveredValue0)).spr_u2534_((int)(arg0));
      java.lang.String recoveredValue2 = (java.lang.String)(recoveredValue1);
      return (java.lang.String)(recoveredValue2);
   }

   private static void spr_u2440__u2527_() {
      com.spire.presentation.packages.sprrpp recoveredValue0 = com.spire.presentation.packages.sprphp.spr_u2019_;
      java.lang.String[] recoveredValue1 = new java.lang.String[14];
      java.lang.String recoveredValue2 = "Arial";
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue2;
      java.lang.String recoveredValue3 = "\u001d\u00065\u00150T\u001e\u00150\u00005\u0017";
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprebb.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue4;
      java.lang.String recoveredValue5 = "MNe]`\u001cOy";
      java.lang.String recoveredValue6 = com.spire.presentation.packages.sprcwr.spr_u2156__u201C_((java.lang.String)(recoveredValue5));
      ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue6;
      java.lang.String recoveredValue7 = "5.\u001d=\u0018|7%\u0006";
      java.lang.String recoveredValue8 = com.spire.presentation.packages.sprebb.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
      ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue8;
      java.lang.String recoveredValue9 = "}~UmP,{~YiW";
      java.lang.String recoveredValue10 = com.spire.presentation.packages.sprcwr.spr_u2156__u201C_((java.lang.String)(recoveredValue9));
      ((java.lang.Object[])(recoveredValue1))[4] = recoveredValue10;
      java.lang.String recoveredValue11 = "5.\u001d=\u0018| \t&";
      java.lang.String recoveredValue12 = com.spire.presentation.packages.sprebb.spr_u2156__u201C_((java.lang.String)(recoveredValue11));
      ((java.lang.Object[])(recoveredValue1))[5] = recoveredValue12;
      java.lang.String recoveredValue13 = "Arial Unicode MS";
      ((java.lang.Object[])(recoveredValue1))[6] = recoveredValue13;
      java.lang.String recoveredValue14 = "tiPzYxUo]";
      java.lang.String recoveredValue15 = com.spire.presentation.packages.sprcwr.spr_u2156__u201C_((java.lang.String)(recoveredValue14));
      ((java.lang.Object[])(recoveredValue1))[7] = recoveredValue15;
      java.lang.String recoveredValue16 = "\b\u00154\u001b1\u0015";
      java.lang.String recoveredValue17 = com.spire.presentation.packages.sprebb.spr_u2156__u201C_((java.lang.String)(recoveredValue16));
      ((java.lang.Object[])(recoveredValue1))[8] = recoveredValue17;
      java.lang.String recoveredValue18 = "jiNh]b]";
      java.lang.String recoveredValue19 = com.spire.presentation.packages.sprcwr.spr_u2156__u201C_((java.lang.String)(recoveredValue18));
      ((java.lang.Object[])(recoveredValue1))[9] = recoveredValue19;
      java.lang.String recoveredValue20 = "MS PGothic";
      ((java.lang.Object[])(recoveredValue1))[10] = recoveredValue20;
      java.lang.String recoveredValue21 = "\u0011'|!\u0015T\u001b\u001b(\u001c5\u0017";
      java.lang.String recoveredValue22 = com.spire.presentation.packages.sprebb.spr_u2156__u201C_((java.lang.String)(recoveredValue21));
      ((java.lang.Object[])(recoveredValue1))[11] = recoveredValue22;
      java.lang.String recoveredValue23 = "lAUb[@UY\u0011IDx~";
      java.lang.String recoveredValue24 = com.spire.presentation.packages.sprcwr.spr_u2156__u201C_((java.lang.String)(recoveredValue23));
      ((java.lang.Object[])(recoveredValue1))[12] = recoveredValue24;
      java.lang.String recoveredValue25 = "7=\u00185\u0016.\u001d";
      java.lang.String recoveredValue26 = com.spire.presentation.packages.sprebb.spr_u2156__u201C_((java.lang.String)(recoveredValue25));
      ((java.lang.Object[])(recoveredValue1))[13] = recoveredValue26;
      ((com.spire.presentation.packages.sprrpp)(recoveredValue0)).spr_u222B__u2514_((int)(0), (java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprrpp recoveredValue27 = com.spire.presentation.packages.sprphp.spr_u2019_;
      java.lang.String[] recoveredValue28 = new java.lang.String[13];
      java.lang.String recoveredValue29 = "heQiO";
      java.lang.String recoveredValue30 = com.spire.presentation.packages.sprcwr.spr_u2156__u201C_((java.lang.String)(recoveredValue29));
      ((java.lang.Object[])(recoveredValue28))[0] = recoveredValue30;
      java.lang.String recoveredValue31 = "Times New Roman";
      ((java.lang.Object[])(recoveredValue28))[1] = recoveredValue31;
      java.lang.String recoveredValue32 = "\b\u001d1\u0011/T\u0012\u0011+T\u000e\u001b1\u00152T\u001e\u00150\u00005\u0017";
      java.lang.String recoveredValue33 = com.spire.presentation.packages.sprebb.spr_u2156__u201C_((java.lang.String)(recoveredValue32));
      ((java.lang.Object[])(recoveredValue28))[2] = recoveredValue33;
      java.lang.String recoveredValue34 = "XUaY\u007f\u001cBY{\u001c^Sa]b\u001cOy";
      java.lang.String recoveredValue35 = com.spire.presentation.packages.sprcwr.spr_u2156__u201C_((java.lang.String)(recoveredValue34));
      ((java.lang.Object[])(recoveredValue28))[3] = recoveredValue35;
      java.lang.String recoveredValue36 = " 5\u00199\u0007|:9\u0003|&3\u0019=\u001a|7%\u0006";
      java.lang.String recoveredValue37 = com.spire.presentation.packages.sprebb.spr_u2156__u201C_((java.lang.String)(recoveredValue36));
      ((java.lang.Object[])(recoveredValue28))[4] = recoveredValue37;
      java.lang.String recoveredValue38 = "heQiO,riK,ncQmR,{~YiW";
      java.lang.String recoveredValue39 = com.spire.presentation.packages.sprcwr.spr_u2156__u201C_((java.lang.String)(recoveredValue38));
      ((java.lang.Object[])(recoveredValue28))[5] = recoveredValue39;
      java.lang.String recoveredValue40 = " 5\u00199\u0007|:9\u0003|&3\u0019=\u001a| \t&";
      java.lang.String recoveredValue41 = com.spire.presentation.packages.sprebb.spr_u2156__u201C_((java.lang.String)(recoveredValue40));
      ((java.lang.Object[])(recoveredValue28))[6] = recoveredValue41;
      java.lang.String recoveredValue42 = "\\]`]xUbS";
      java.lang.String recoveredValue43 = com.spire.presentation.packages.sprcwr.spr_u2156__u201C_((java.lang.String)(recoveredValue42));
      ((java.lang.Object[])(recoveredValue28))[7] = recoveredValue43;
      java.lang.String recoveredValue44 = "39\u001b.\u00135\u0015";
      java.lang.String recoveredValue45 = com.spire.presentation.packages.sprebb.spr_u2156__u201C_((java.lang.String)(recoveredValue44));
      ((java.lang.Object[])(recoveredValue28))[8] = recoveredValue45;
      java.lang.String recoveredValue46 = "~mOgY~JeP`Y";
      java.lang.String recoveredValue47 = com.spire.presentation.packages.sprcwr.spr_u2156__u201C_((java.lang.String)(recoveredValue46));
      ((java.lang.Object[])(recoveredValue28))[9] = recoveredValue47;
      java.lang.String recoveredValue48 = "33\u00018\r";
      java.lang.String recoveredValue49 = com.spire.presentation.packages.sprebb.spr_u2156__u201C_((java.lang.String)(recoveredValue48));
      ((java.lang.Object[])(recoveredValue28))[10] = recoveredValue49;
      java.lang.String recoveredValue50 = "zmRx]\u007fE";
      java.lang.String recoveredValue51 = com.spire.presentation.packages.sprcwr.spr_u2156__u201C_((java.lang.String)(recoveredValue50));
      ((java.lang.Object[])(recoveredValue28))[11] = recoveredValue51;
      java.lang.String recoveredValue52 = "=\b7|'(\u001b2\u0011|'9\u00065\u0012";
      java.lang.String recoveredValue53 = com.spire.presentation.packages.sprebb.spr_u2156__u201C_((java.lang.String)(recoveredValue52));
      ((java.lang.Object[])(recoveredValue28))[12] = recoveredValue53;
      ((com.spire.presentation.packages.sprrpp)(recoveredValue27)).spr_u222B__u2514_((int)(1), (java.lang.Object)(recoveredValue28));
      com.spire.presentation.packages.sprrpp recoveredValue54 = com.spire.presentation.packages.sprphp.spr_u2019_;
      java.lang.String[] recoveredValue55 = new java.lang.String[7];
      java.lang.String recoveredValue56 = "Courier";
      ((java.lang.Object[])(recoveredValue55))[0] = recoveredValue56;
      java.lang.String recoveredValue57 = "\u007fcI~UiN,riK";
      java.lang.String recoveredValue58 = com.spire.presentation.packages.sprcwr.spr_u2156__u201C_((java.lang.String)(recoveredValue57));
      ((java.lang.Object[])(recoveredValue55))[1] = recoveredValue58;
      java.lang.String recoveredValue59 = "\u001f\u001b)\u00065\u0011.T\u0012\u0011+T\u001e\u00150\u00005\u0017";
      java.lang.String recoveredValue60 = com.spire.presentation.packages.sprebb.spr_u2156__u201C_((java.lang.String)(recoveredValue59));
      ((java.lang.Object[])(recoveredValue55))[2] = recoveredValue60;
      java.lang.String recoveredValue61 = "OSyNeY~\u001cBY{\u001cOy";
      java.lang.String recoveredValue62 = com.spire.presentation.packages.sprcwr.spr_u2156__u201C_((java.lang.String)(recoveredValue61));
      ((java.lang.Object[])(recoveredValue55))[3] = recoveredValue62;
      java.lang.String recoveredValue63 = "73\u0001.\u001d9\u0006|:9\u0003|7%\u0006";
      java.lang.String recoveredValue64 = com.spire.presentation.packages.sprebb.spr_u2156__u201C_((java.lang.String)(recoveredValue63));
      ((java.lang.Object[])(recoveredValue55))[4] = recoveredValue64;
      java.lang.String recoveredValue65 = "\u007fcI~UiN,riK,{~YiW";
      java.lang.String recoveredValue66 = com.spire.presentation.packages.sprcwr.spr_u2156__u201C_((java.lang.String)(recoveredValue65));
      ((java.lang.Object[])(recoveredValue55))[5] = recoveredValue66;
      java.lang.String recoveredValue67 = "73\u0001.\u001d9\u0006|:9\u0003| \t&";
      java.lang.String recoveredValue68 = com.spire.presentation.packages.sprebb.spr_u2156__u201C_((java.lang.String)(recoveredValue67));
      ((java.lang.Object[])(recoveredValue55))[6] = recoveredValue68;
      ((com.spire.presentation.packages.sprrpp)(recoveredValue54)).spr_u222B__u2514_((int)(2), (java.lang.Object)(recoveredValue55));
      com.spire.presentation.packages.sprrpp recoveredValue69 = com.spire.presentation.packages.sprphp.spr_u2019_;
      java.lang.String[] recoveredValue70 = new java.lang.String[1];
      java.lang.String recoveredValue71 = "Cambria Math";
      ((java.lang.Object[])(recoveredValue70))[0] = recoveredValue71;
      ((com.spire.presentation.packages.sprrpp)(recoveredValue69)).spr_u222B__u2514_((int)(3), (java.lang.Object)(recoveredValue70));
      return;
   }
}
