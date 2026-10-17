package com.spire.presentation.packages;

@sprrsa
public class sprdtga {
   private String spr_u2026_;
   private int spr_u203C_;
   private String spr_u201D_;
   public static sprdtga spr_u2031_ = new sprdtga();

      public static boolean spr_u2589__uFE3C__uFEFF__u2014_(com.spire.presentation.packages.sprdtga arg0, com.spire.presentation.packages.sprdtga arg1) {
      if (!(((java.lang.Object)(arg0)) != ((java.lang.Object)(arg1)))) {
         return ((1 & 1) != 0);
      }
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         if (!(arg1 != null)) {
            return ((0 & 1) != 0);
         }
         int recoveredValue0 = ((com.spire.presentation.packages.sprdtga)(arg0)).spr_u203C_;
         int recoveredValue1 = ((com.spire.presentation.packages.sprdtga)(arg1)).spr_u203C_;
         if (recoveredValue0 != recoveredValue1) {
            return ((0 & 1) != 0);
         } else {
            java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprdtga)(arg0)).spr_u201D_;
            java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprdtga)(arg1)).spr_u201D_;
            boolean recoveredValue4 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue3));
            if ((recoveredValue4 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprdtga)(arg0)).spr_u2026_;
               java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprdtga)(arg1)).spr_u2026_;
               boolean recoveredValue7 = ((java.lang.String)(recoveredValue5)).equals((java.lang.Object)(recoveredValue6));
               if (!((recoveredValue7 ? 1 : 0) == 0)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            }
         }
      }
   }


   public static sprdtga spr_u215F__uFE3B__uFEFF__u2014_/* $VF was: spr⅟︻﻿— */(String s, sprlnga sprlnga) {
      return spr_u3028__uFE3B__uFEFF__u2014_/* $VF was: spr〨︻﻿— */(s, sprlnga, false);
   }

   public static sprdtga spr_u3028__uFE3B__uFEFF__u2014_/* $VF was: spr〨︻﻿— */(String s, sprlnga sprlnga, boolean i) {
      int j;
      if ((j = sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s, ':')) < 0 && !i) {
         return new sprdtga(s);
      }

      String s1;
      if ((s1 = sprlnga.spr_u2525__u2018_/* $VF was: spr┥‘ */(j < 0 ? sprraia.spr_u201D_ : sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, j))) == null && j > 0) {
         throw new sprquha(sprrgq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000U?Z%R-\u001b8N(W ] ^-\u001b'Z$^g"));
      }

      sprdtga sprdtga = new sprdtga();
      String s2 = s;
      String s3;
      if (j < 0) {
         s3 = s1;
      } else {
         s2 = sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, j + 1);
         s3 = s1;
      }

      sprdtga = new sprdtga(s2, s3);
      return sprdtga;
   }

   public sprdtga() {
      this(sprraia.spr_u201D_, sprraia.spr_u201D_);
   }

   public static String spr_u2585__uFE3B__uFEFF__u2014_/* $VF was: spr▅︻﻿— */(String s, String s1) {
      if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s1, sprraia.spr_u201D_)) {
         return s;
      }

      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = s1;
      astring[1] = ":";
      astring[2] = s;
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u201D_.length() == 0 && this.spr_u2026_.length() == 0;
   }

   public static sprdtga spr_u2103__uFE3B__uFEFF__u2014_/* $VF was: spr℃︻﻿— */(String s, sprdsa sprdsa) {
      return spr_u2556__uFE3B__uFEFF__u2014_/* $VF was: spr╖︻﻿— */(s, sprdsa, false);
   }

   @Override
   public int hashCode() {
      return this.spr_u203C_;
   }

   public sprdtga(String s, String s1) {
      this.spr_u201D_ = s == null ? sprraia.spr_u201D_ : s;
      this.spr_u2026_ = s1 == null ? sprraia.spr_u201D_ : s1;
      this.spr_u203C_ = this.spr_u201D_.hashCode() ^ this.spr_u2026_.hashCode();
   }

   @Override
   public String toString() {
      if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2026_, sprraia.spr_u201D_)) {
         return this.spr_u201D_;
      }

      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = this.spr_u2026_;
      astring[1] = ":";
      astring[2] = this.spr_u201D_;
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   public String spr_u257B__u2513_/* $VF was: spr╻┓ */() {
      return this.spr_u2026_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public sprdtga(String s) {
      this(s, sprraia.spr_u201D_);
   }

   public static sprdtga spr_u2556__uFE3B__uFEFF__u2014_/* $VF was: spr╖︻﻿— */(String s, sprdsa sprdsa, boolean i) {
      int j;
      if ((j = sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s, ':')) < 0 && !i) {
         return new sprdtga(s);
      }

      String s1 = j < 0 ? sprraia.spr_u201D_ : sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, j);
      String s2 = j < 0 ? s : sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, j + 1);
      String s3;
      if ((s3 = sprdsa.spr_u2525__u2018_/* $VF was: spr┥‘ */(s1)) == null) {
         if (s1.length() > 0) {
            throw new sprquha(sprgpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016M)B3J;\u0003.V>O6E6F;\u00031B2Fq"));
         }

         s3 = sprraia.spr_u201D_;
      }

      return new sprdtga(s2, s3);
   }

      public static boolean spr_u25A9__uFE3B__uFEFF__u2014_(com.spire.presentation.packages.sprdtga arg0, com.spire.presentation.packages.sprdtga arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprdtga.spr_u2589__uFE3C__uFEFF__u2014_((com.spire.presentation.packages.sprdtga)(arg0), (com.spire.presentation.packages.sprdtga)(arg1));
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   @Override
   public boolean equals(Object object) {
      return spr_u2589__uFE3C__uFEFF__u2014_/* $VF was: spr▉︼﻿— */(this, object instanceof sprdtga ? (sprdtga)object : null);
   }
}
