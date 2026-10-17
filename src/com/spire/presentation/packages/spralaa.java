package com.spire.presentation.packages;

@sprtea
public class spralaa implements Cloneable {
   private String spr_u2018_;
   private static sprtyo spr_u2020_ = new sprtyo();
   private sprbmaa spr_u2026_;
   private String spr_u203C_;
   private static sprtyo spr_u201D_ = new sprtyo();
   private String spr_u2031_;

   public sprmqja spr_u2501__u25A8_/* $VF was: spr━▨ */(String s, int i) {
      float f = (float)sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(i / 255.0F, 2);
      int j = 0;
      int k = 0;
      int l = 0;
      int[] aint3 = new int[1];
      boolean flag = true;
      aint3[0] = j;
      int[] aint = aint3;
      aint3 = new int[1];
      flag = true;
      aint3[0] = k;
      int[] aint1 = aint3;
      aint3 = new int[1];
      flag = true;
      aint3[0] = l;
      int[] a = aint3;
      this.spr_u2339__u25A8_/* $VF was: spr⌹▨ */(s, aint, aint1, a);
      j = aint[0];
      k = aint1[0];
      l = aint3[0];
      sprhfaa sprhfaa = com.spire.presentation.packages.sprhfaa.spr_u25A6__u25A9_/* $VF was: spr▦▩ */(sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(j, k, l));
      sprhfaa.spr_u2516__u25A9_/* $VF was: spr┖▩ */(sprhfaa.spr_u2535__uFE3C_/* $VF was: spr┵︼ */() * f + (1.0F - f));
      return sprhfaa.spr_u322D__u20DF__u25A9_/* $VF was: spr㈭⃟▩ */(sprhfaa);
   }

   public String spr_u2156__u25CD_/* $VF was: spr⅖◍ */() {
      return this.spr_u203C_;
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   @Override
   public boolean equals(Object object) {
      if (object == null) {
         return false;
      } else if (object == this) {
         return true;
      } else {
         return object.getClass() != spralaa.class ? false : this.spr_u00A9__u25A9_/* $VF was: spr©▩ */((spralaa)object);
      }
   }

   public String spr_u2531__u25A9_/* $VF was: spr┱▩ */() {
      return this.spr_u2018_;
   }

   @sprtea
   public boolean spr_u00A9__u25A9_/* $VF was: spr©▩ */(spralaa spralaa) {
      if (spralaa == null) {
         return false;
      } else {
         return spralaa == this
            ? true
            : sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2531__u25A9_/* $VF was: spr┱▩ */(), spralaa.spr_u2531__u25A9_/* $VF was: spr┱▩ */())
               && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2156__u25CD_/* $VF was: spr⅖◍ */(), spralaa.spr_u2156__u25CD_/* $VF was: spr⅖◍ */())
               && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u3020__u25A9_/* $VF was: spr〠▩ */(), spralaa.spr_u3020__u25A9_/* $VF was: spr〠▩ */());
      }
   }

   public sprmqja spr_u3004__u25A9_/* $VF was: spr〄▩ */(String s, int i) {
      float f = i / 255.0F;
      int j = 0;
      int k = 0;
      int l = 0;
      int[] aint3 = new int[1];
      boolean flag = true;
      aint3[0] = j;
      int[] aint = aint3;
      aint3 = new int[1];
      flag = true;
      aint3[0] = k;
      int[] aint1 = aint3;
      aint3 = new int[1];
      flag = true;
      aint3[0] = l;
      int[] a = aint3;
      this.spr_u2339__u25A8_/* $VF was: spr⌹▨ */(s, aint, aint1, a);
      j = aint[0];
      k = aint1[0];
      l = aint3[0];
      j = (int)((255 - j) * (1.0F - f) + j);
      k = (int)((255 - k) * (1.0F - f) + k);
      l = (int)((255 - l) * (1.0F - f) + l);
      return sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(j, k, l);
   }

   public void spr_u2514__u25A9_/* $VF was: spr└▩ */(String s) {
      this.spr_u2031_ = s;
   }

   public void spr_u2506__u25A8_/* $VF was: spr┆▨ */(String s) {
      this.spr_u2018_ = s;
   }

   @sprtea
   public static String spr_u21C6__u25A8_/* $VF was: spr⇆▨ */(String s) {
      String s1 = "";
      String s2 = "";
      if (spr_u2020_.spr_u2543__u2525_/* $VF was: spr╃┥ */(s)) {
         for (Object __recoveredObject118 : spr_u2020_) { sprnyja sprnyja = (sprnyja)__recoveredObject118;
            if (s.equals(sprnyja.getValue())) {
               s1 = sprnyja.getKey().toString();
            }
         }

         if (spr_u201D_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(s1)) {
            return spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s1).toString();
         }
      }

      return "";
   }

   public sprmqja spr_u2042__u25A8_/* $VF was: spr⁂▨ */(String s, int i) {
      float f = (float)sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(i / 255.0F, 2);
      int j = 0;
      int k = 0;
      int l = 0;
      int[] aint3 = new int[1];
      boolean flag = true;
      aint3[0] = j;
      int[] aint = aint3;
      aint3 = new int[1];
      flag = true;
      aint3[0] = k;
      int[] aint1 = aint3;
      aint3 = new int[1];
      flag = true;
      aint3[0] = l;
      int[] a = aint3;
      this.spr_u2339__u25A8_/* $VF was: spr⌹▨ */(s, aint, aint1, a);
      j = aint[0];
      k = aint1[0];
      l = aint3[0];
      sprhfaa sprhfaa = com.spire.presentation.packages.sprhfaa.spr_u25A6__u25A9_/* $VF was: spr▦▩ */(sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(j, k, l));
      sprhfaa.spr_u2516__u25A9_/* $VF was: spr┖▩ */(sprhfaa.spr_u2535__uFE3C_/* $VF was: spr┵︼ */() * f);
      return sprhfaa.spr_u322D__u20DF__u25A9_/* $VF was: spr㈭⃟▩ */(sprhfaa);
   }

   public spralaa(sprbmaa sprbmaa) {
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */("accent1", "accent1");
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */("accent2", "accent2");
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */("accent3", "accent3");
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */("accent4", "accent4");
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */("accent5", "accent5");
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */("accent6", "accent6");
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nr\u000bx\u000fa\u0007f\u0006wY"), "bg1");
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprqwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("5s4y0`8g9ve"), "bg2");
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fr\u001axY"), sprqwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("ff"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fr\u001axZ"), sprqwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("fe"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(
         sprdty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e|\u0004\u007f\u0007d\rw j\u0018v\u001a\u007f\u0001}\u0003"),
         sprqwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("1};~8e2v\u001fk'w%~>|<")
      );
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */("hyperlink", "hyperlink");
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0001t\u0000gY"), "bg1");
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprqwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("~>u?fe"), "bg2");
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */("none", "");
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cv\u0010gY"), sprqwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("ff"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cv\u0010gZ"), sprqwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("fe"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */("accent1", "accent1");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */("accent2", "accent2");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */("accent3", "accent3");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */("accent4", "accent4");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */("accent5", "accent5");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */("accent6", "accent6");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fr\u001axY"), "dk1");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprqwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("3s%ye"), "dk2");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e|\u0004\u007f\u0007d\rw j\u0018v\u001a\u007f\u0001}\u0003"), "folHlink");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */("hyperlink", "hlink");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprqwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("~>u?ff"), "lt1");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0001t\u0000gZ"), "lt2");
      this.spr_u2026_ = sprbmaa;
   }

   public void spr_u2446__u25A9_/* $VF was: spr⑆▩ */(String s) {
      this.spr_u203C_ = s;
   }

   public sprmqja spr_u2026__u25A8_/* $VF was: spr…▨ */() {
      String a;
      if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(a = this.spr_u257E__u25A9_/* $VF was: spr╾▩ */(this.spr_u2531__u25A9_/* $VF was: spr┱▩ */()))) {
         if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(this.spr_u2156__u25CD_/* $VF was: spr⅖◍ */())) {
            return this.spr_u2158__u25A9_/* $VF was: spr⅘▩ */(
               a, sprsvda.spr_u25A1__u215A_/* $VF was: spr□⅚ */(this.spr_u2156__u25CD_/* $VF was: spr⅖◍ */(), 515, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */())
            );
         }

         if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(this.spr_u3020__u25A9_/* $VF was: spr〠▩ */())) {
            return this.spr_u2501__u25A8_/* $VF was: spr━▨ */(
               a, sprsvda.spr_u25A1__u215A_/* $VF was: spr□⅚ */(this.spr_u3020__u25A9_/* $VF was: spr〠▩ */(), 515, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */())
            );
         }

         int i = 0;
         int j = 0;
         int k = 0;
         int[] aint3 = new int[1];
         boolean flag = true;
         aint3[0] = i;
         int[] aint = aint3;
         aint3 = new int[1];
         flag = true;
         aint3[0] = j;
         int[] aint1 = aint3;
         aint3 = new int[1];
         flag = true;
         aint3[0] = k;
         int[] ax = aint3;
         this.spr_u2339__u25A8_/* $VF was: spr⌹▨ */(a, aint, aint1, ax);
         i = aint[0];
         j = aint1[0];
         k = aint3[0];
         return sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(i, j, k);
      } else {
         return sprmqja.spr_u2031_;
      }
   }

   public sprmqja spr_u2158__u25A9_/* $VF was: spr⅘▩ */(String s, int i) {
      float f = i / 255.0F;
      int j = 0;
      int k = 0;
      int l = 0;
      int[] aint3 = new int[1];
      boolean flag = true;
      aint3[0] = j;
      int[] aint = aint3;
      aint3 = new int[1];
      flag = true;
      aint3[0] = k;
      int[] aint1 = aint3;
      aint3 = new int[1];
      flag = true;
      aint3[0] = l;
      int[] a = aint3;
      this.spr_u2339__u25A8_/* $VF was: spr⌹▨ */(s, aint, aint1, a);
      j = aint[0];
      k = aint1[0];
      l = aint3[0];
      j = (int)(j * f);
      k = (int)(k * f);
      l = (int)(l * f);
      return sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(j, k, l);
   }

   @sprtea
   public spralaa spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return (spralaa)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   public String spr_u3020__u25A9_/* $VF was: spr〠▩ */() {
      return this.spr_u2031_;
   }

   public sprmqja spr_u2013__u25A9_/* $VF was: spr–▩ */() {
      String a;
      if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(a = this.spr_u257E__u25A9_/* $VF was: spr╾▩ */(this.spr_u2531__u25A9_/* $VF was: spr┱▩ */()))) {
         if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(this.spr_u2156__u25CD_/* $VF was: spr⅖◍ */())) {
            return this.spr_u2042__u25A8_/* $VF was: spr⁂▨ */(
               a, sprsvda.spr_u25A1__u215A_/* $VF was: spr□⅚ */(this.spr_u2156__u25CD_/* $VF was: spr⅖◍ */(), 515, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */())
            );
         }

         if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(this.spr_u3020__u25A9_/* $VF was: spr〠▩ */())) {
            return this.spr_u2501__u25A8_/* $VF was: spr━▨ */(
               a, sprsvda.spr_u25A1__u215A_/* $VF was: spr□⅚ */(this.spr_u3020__u25A9_/* $VF was: spr〠▩ */(), 515, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */())
            );
         }

         int i = 0;
         int j = 0;
         int k = 0;
         int[] aint3 = new int[1];
         boolean flag = true;
         aint3[0] = i;
         int[] aint = aint3;
         aint3 = new int[1];
         flag = true;
         aint3[0] = j;
         int[] aint1 = aint3;
         aint3 = new int[1];
         flag = true;
         aint3[0] = k;
         int[] ax = aint3;
         this.spr_u2339__u25A8_/* $VF was: spr⌹▨ */(a, aint, aint1, ax);
         i = aint[0];
         j = aint1[0];
         k = aint3[0];
         return sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(i, j, k);
      } else {
         return sprmqja.spr_u2031_;
      }
   }

   private void spr_u2339__u25A8_(String colorStr, int[] r, int[] g, int[] b) {
      String a = colorStr.substring(0, 2);
      String a__local316_14 = colorStr.substring(2, 4);
      String a__local317_14 = colorStr.substring(4, 6);
      r[0] = sprsvda.spr_u25A1__u215A_(a__local317_14, 515, sprvfja.spr_u2042__u2243__uFEFF__u2014_());
      g[0] = sprsvda.spr_u25A1__u215A_(a__local317_14, 515, sprvfja.spr_u2042__u2243__uFEFF__u2014_());
      b[0] = sprsvda.spr_u25A1__u215A_(a__local317_14, 515, sprvfja.spr_u2042__u2243__uFEFF__u2014_());
   }

   private String spr_u257E__u25A9_(String themeName) {
      String a = "";
      if (this.spr_u2026_.spr_u2523__u25A9_().spr_u257D__u25A9_() != null && spr_u2020_.spr_u215F__u00AC_(themeName)) {
         String a__local326_17 = spr_u2020_.spr_u2447__u00A9_(themeName).toString();
         if (this.spr_u2026_.spr_u2523__u25A9_().spr_u257D__u25A9_().spr_u215F__u00AC_(a__local326_17)) {
            String a__local328_20 = this.spr_u2026_.spr_u2523__u25A9_().spr_u257D__u25A9_().spr_u2447__u00A9_(a__local326_17).toString();
            if (spr_u201D_.spr_u215F__u00AC_(a__local328_20)) {
               String a__local330_23 = spr_u201D_.spr_u2447__u00A9_(a__local328_20).toString();
               if (this.spr_u2026_.spr_u2326__u25A8_().spr_u215F__u00AC_(a__local330_23)) {
                  a__local330_23 = this.spr_u2026_.spr_u2326__u25A8_().spr_u2447__u00A9_(a__local330_23).toString();
               }
            }
         }
      }

      return a;
   }
}
