package com.spire.presentation.packages;

import java.util.Iterator;

public class sprdgz extends sprzmz {
   public static String spr_u2020_ = "urn:oasis:names:tc:opendocument:xmlns:style:1.0";
   public sprokz spr_u2026_;
   public static String spr_u203C_ = "http://www.w3.org/1999/xhtml";
   private String spr_u201D_;
   public static String spr_u2031_ = "span";

   public void spr_u25D1__u2591_/* $VF was: spr◑░ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("class-names", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s);
   }

   @Override
   public void spr_u254B__u253A_/* $VF was: spr╋┺ */() {
      String s = null;
      s = sprlqha.spr_u2534__u21C6__uFEFF__u2014_/* $VF was: spr┴⇆﻿— */(this.spr_u201D__u253B_/* $VF was: spr”┻ */());
      int i = 0;
      int j = 0;

      for (String s2 = s; s2.length() > 0 && s.charAt(0) == ' '; s2 = s = sprraia.spr_u00A7__u222B__uFEFF__u2014_/* $VF was: spr§∫﻿— */(s, 0, 1)) {
         i++;
      }

      String s1 = s;

      while (s1.length() > 0 && s.charAt(s.length() - 1) == ' ') {
         int k = s.length();
         j++;
         s1 = s = sprraia.spr_u00A7__u222B__uFEFF__u2014_/* $VF was: spr§∫﻿— */(s, k - 1, 1);
      }

      if (i > 0) {
         s1 = spryxha.spr_u2156__u201C_/* $VF was: spr⅖“ */("vH/D>\u00069\u001c>Y2Hp_w\u001e1\f7\u001ej\u0013tG{A");
         Object[] aobject = new Object[2];
         boolean flag1 = true;
         aobject[0] = i;
         aobject[1] = s;
         s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
      }

      if (j > 0) {
         s1 = sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b,\r!\u0004x\biJnPi\u0015e\u0004'\u0013 Rf@`R=_#");
         Object[] aobject1 = new Object[2];
         boolean flag = true;
         aobject1[0] = j;
         aobject1[1] = s;
         s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject1);
      }

      s = s.replace(spryxha.spr_u2156__u201C_/* $VF was: spr⅖“ */("7"), "");
      this.spr_u252A__u253B_/* $VF was: spr┪┻ */(s.replace(sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014"), spryxha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000>Y2HpH+^e\u0002")));
   }

   public void spr_u2511__u00A7_/* $VF was: spr┑§ */(String s) {
      this.spr_u201D_ = s;
   }

   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      sprdgz sprdgz;
      label51: {
         super.spr_u2515__u253B_/* $VF was: spr┕┻ */();
         if (!"".equals(this.spr_u2508__u2591_/* $VF was: spr┈░ */())) {
            Iterator iterator = this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2030__u253B_/* $VF was: spr‰┻ */("style", spr_u2020_).iterator();

            while (iterator.hasNext()) {
               sprokz a;
               if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((a = (sprokz)iterator.next()).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), this.spr_u2508__u2591_/* $VF was: spr┈░ */())) {
                  sprdgz = this;
                  this.spr_u2026_ = a;
                  break label51;
               }
            }
         }

         sprdgz = this;
      }

      Iterator iterator1 = sprdgz.spr_u25CF__u253A_/* $VF was: spr●┺ */().iterator();

      while (iterator1.hasNext()) {
         sprkgr sprkgr;
         if ((sprkgr = (sprkgr)iterator1.next()).spr_u2586__u2122_/* $VF was: spr▆™ */() != 3 && sprkgr.spr_u2586__u2122_/* $VF was: spr▆™ */() != 13) {
            if (sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004x\biJn").equals(sprkgr.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               sprnnz a;
               if ((a = (sprnnz)sprkgr) != null) {
                  this.spr_u201D_ = new StringBuilder()
                     .insert(0, this.spr_u201D_)
                     .append(sprraia.spr_u203C__u222B__uFEFF__u2014_/* $VF was: spr‼∫﻿— */(' ', a.spr_u222D__u2592_/* $VF was: spr∭▒ */()))
                     .toString();
               }
            } else if (spryxha.spr_u2156__u201C_/* $VF was: spr⅖“ */(">Y2HpH+^").equals(sprkgr.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               this.spr_u201D_ = new StringBuilder().insert(0, this.spr_u201D_).append(sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014")).toString();
            } else if ("text:line-break".equals(sprkgr.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               this.spr_u201D_ = this.spr_u201D_ + spryxha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000(Ne\u0002");
            } else if (sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004x\biJm\u0011z\u00150\u001eh\u001d\u007f\u0015o").equals(sprkgr.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               this.spr_u201D_ = "<#>";
            }
         } else if (this.spr_u201D_ != null) {
            this.spr_u201D_ = this.spr_u201D_ + sprkgr.spr_u201D__u253B_/* $VF was: spr”┻ */();
         } else {
            this.spr_u201D_ = sprkgr.spr_u201D__u253B_/* $VF was: spr”┻ */();
         }
      }
   }

   public sprdgz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   public String spr_u2508__u2591_/* $VF was: spr┈░ */() {
      return this.spr_u258A__u253B_/* $VF was: spr▊┻ */("style-name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), "");
   }

   public void spr_u2154__u2591_/* $VF was: spr⅔░ */(sprokz sprokz) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("style-name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), sprokz.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   public sprokz spr_u2155__u2516_/* $VF was: spr⅕┖ */() {
      return this.spr_u2026_;
   }

   public String spr_u215A__u2591_/* $VF was: spr⅚░ */() {
      return this.spr_u258A__u253B_/* $VF was: spr▊┻ */("class-names", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), "");
   }
}
