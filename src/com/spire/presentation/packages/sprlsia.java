package com.spire.presentation.packages;

public class sprlsia extends spryhea {
   public static final boolean spr_u2031_ = !sprsuia.class.desiredAssertionStatus();

   public int spr_u2026_;
   public String spr_u203C_;
   private static final sprusca spr_u201D_;

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = sprjrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("KY@_I");
      astring[1] = sprqok.spr_u2156__u201C_/* $VF was: spr⅖“ */("3<\"9-");
      spr_u201D_ = new sprusca(astring);
   }

   public static sprlsia spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      sprlsia sprlsia = new sprlsia();
      if (s.length() < 4) {
         String[] astring = new String[3];
         boolean flag = true;
         astring[0] = sprjrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ustfhxts'\u007ft6sy'eoyub'");
         astring[1] = sprmija.spr_u2243_/* $VF was: spr≃ */(s.length());
         astring[2] = ".";
         throw new sprpuia(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      } else if (s.charAt(3) != ' ' && s.charAt(3) != '-') {
         String[] astring1 = new String[3];
         boolean flag1 = true;
         astring1[0] = sprqok.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\"\u0006\u0003\u0013\u001f\r\u0003\u0006P\u0005\u001f\u0011\u001d\u0002\u0004C\u0019\u0010P\u0014\u0002\f\u001e\u0004^K"
         );
         astring1[1] = s;
         astring1[2] = ")";
         throw new sprpuia(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring1));
      } else {
         sprlsia.spr_u2026_ = sprmija.spr_u251E__u2512_/* $VF was: spr┞┒ */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, 3));
         sprlsia.spr_u203C_ = s;
         return sprlsia;
      }
   }

   @Override
   public boolean equals(Object object) {
      if (!spr_u2031_ && object == null) {
         throw new AssertionError();
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return !(object instanceof sprlsia) ? false : this.spr_u2447__u2328__uFEFF__u2014_/* $VF was: spr⑇⌨﻿— */((sprlsia)object);
      }
   }

   public sprlsia spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprlsia sprlsia = new sprlsia();
      this.spr_u2529__u2247__uFEFF__u2014_/* $VF was: spr┩≇﻿— */(sprlsia);
      return sprlsia;
   }

   public void spr_u2529__u2247__uFEFF__u2014_/* $VF was: spr┩≇﻿— */(sprlsia sprlsia) {
      sprlsia.spr_u2026_ = this.spr_u2026_;
      sprlsia.spr_u203C_ = this.spr_u203C_;
   }

      public static boolean spr_u2242__u2328__uFEFF__u2014_(com.spire.presentation.packages.sprlsia arg0, com.spire.presentation.packages.sprlsia arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprlsia)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   private boolean spr_u2447__u2328__uFEFF__u2014_(com.spire.presentation.packages.sprlsia arg0) {
      int recoveredValue0 = arg0.spr_u2026_;
      int recoveredValue1 = this.spr_u2026_;
      if (recoveredValue0 != recoveredValue1) {
         return ((0 & 1) != 0);
      } else {
         java.lang.String recoveredValue2 = arg0.spr_u203C_;
         java.lang.String recoveredValue3 = this.spr_u203C_;
         boolean recoveredValue4 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue2), (java.lang.Object)(recoveredValue3));
         if ((recoveredValue4 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprlsia recoveredValue0 = (com.spire.presentation.packages.sprlsia)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprlsia)(this)).spr_u2529__u2247__uFEFF__u2014_((com.spire.presentation.packages.sprlsia)(recoveredValue0));
      return;
   }

}
