package com.spire.presentation.packages;

public class sprmir {
   private static int spr_u2019_ = 1;
   private static final sprmvha spr_u00B6_ = sprmvha.spr_u3180__u21C6__uFEFF__u2014_/* $VF was: sprㆀ⇆﻿— */(
      sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e4\u007f 3u'r~1\u007f5\u001coj@n4\u007f $y#u-},o~@$7i"), 0
   );
   private static sprruha spr_u201C_ = new sprruha(
      sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "\u0001Y\u0016(M_\u0001(\u0007(M_\u0000K\u0000\\L\u0019U\u0011Q\bY\fU\u001dG\bJ\u0019U\u0019D\bY\u0000U\u0004J\b\f]\u0016"
      ),
      0
   );
   private static int spr_u2018_ = 1;
   private static int spr_u2020_ = 3;
   private static final sprmvha spr_u2026_ = sprmvha.spr_u3180__u21C6__uFEFF__u2014_/* $VF was: sprㆀ⇆﻿— */(
      sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u0016HG\u0001D\u0016L\u0006\u0017Y\u0016(Z^uZu\u0010\u0002\b\u0004Ku\u0010\u0002(\u0007(M_UY\u0016(M_\u0000"), 0
   );
   private static sprruha spr_u203C_ = new sprruha(
      sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "\u0001\u0019H\u0000[\u001dQ\b]\u0006H\u001aZ\u0018H\u0000L\bZ\u0017H\u0018L\b[\u001b]\u0015]\u0011U\u0007B\u0011^,U\u0007B\u0011^-\u0000(\u0001\\r*u\\u]t_\u0000(\u0000"
      ),
      0
   );
   private static sprruha spr_u201D_ = new sprruha(
      sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("m#\u001cxk4\u001c2\u001cxk5\u007f4\u001by\u0005A\u001b1kA\u007fGp1yAk5\u007f"), 0
   );
   private static int spr_u2031_ = 2;

   public static String spr_u250E__u2541_/* $VF was: spr┎╁ */(String s, char i) {
      if (s != null && !s.isEmpty()) {
         int a;
         int k = a = 0;

         while (k < s.length() && s.charAt(a) == i) {
            k = ++a;
         }

         return a == 0 ? s : s.substring(a);
      } else {
         return s;
      }
   }

   public static float spr_u2157__u2540_/* $VF was: spr⅗╀ */(String s, sprxkr sprxkr, boolean[] aboolean) {
      aboolean[0] = false;
      if (s == null) {
         return 0.0F;
      }

      sprxwha a;
      if (!(a = spr_u201C_.spr_u215A__u21C6__uFEFF__u2014_/* $VF was: spr⅚⇆﻿— */(s)).spr_u2587__u2019__uFEFF__u2014_/* $VF was: spr▇’﻿— */()) {
         return 0.0F;
      }

      double ax = sprebp.spr_u3020__u2521_/* $VF was: spr〠┡ */(a.spr_u2120__uFE34__uFEFF__u2014_/* $VF was: spr℠︴﻿— */().spr_u232C__u00A9_/* $VF was: spr⌬© */(spr_u2018_).spr_u2540_/* $VF was: spr╀ */());
      String s1 = a.spr_u2120__uFE34__uFEFF__u2014_/* $VF was: spr℠︴﻿— */().spr_u232C__u00A9_/* $VF was: spr⌬© */(spr_u2020_).spr_u2540_/* $VF was: spr╀ */();
      if (Double.isNaN(ax)) {
         ax = 0.0;
      }

      double d2;
      if (s1.equals("%")) {
         double d1;
         d2 = d1 = ax / 100.0;
         aboolean[0] = true;
      } else {
         if (s1.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004Q"))) {
            if (sprxkr != null) {
               sprxkr.spr_u215D__u2542_/* $VF was: spr⅝╂ */(
                  sprfpaa.spr_u2019_, sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015r%d0y#h%x`i.u4o`o0y#u&u%xl<g9g</n`r/<5r)h3<!n%<%d0y#h%xn")
               );
               return (float)ax;
            }
         } else if (s1.equals("in")) {
            if (sprxkr != null) {
               sprxkr.spr_u215D__u2542_/* $VF was: spr⅝╂ */(
                  sprfpaa.spr_u2019_,
                  sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "|\u001aL\fY\u0011J\u0000L\u0010\t\u0001G\u001d]\u0007\t\u0007Y\u0011J\u001dO\u001dL\u0010\u0005T\u000eQ\u000eTF\u0006\t\u001aFT\\\u001a@\u0000ZTH\u0006LTL\fY\u0011J\u0000L\u0010\u0007"
                  )
               );
               return (float)ax;
            }
         } else if (s1.equals("cm")) {
            if (sprxkr != null) {
               sprxkr.spr_u215D__u2542_/* $VF was: spr⅝╂ */(
                  sprfpaa.spr_u2019_, sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015r%d0y#h%x`i.u4o`o0y#u&u%xl<g9g</n`r/<5r)h3<!n%<%d0y#h%xn")
               );
               return (float)ax;
            }
         } else if (s1.equals("mm")) {
            if (sprxkr != null) {
               sprxkr.spr_u215D__u2542_/* $VF was: spr⅝╂ */(
                  sprfpaa.spr_u2019_,
                  sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "|\u001aL\fY\u0011J\u0000L\u0010\t\u0001G\u001d]\u0007\t\u0007Y\u0011J\u001dO\u001dL\u0010\u0005T\u000eQ\u000eTF\u0006\t\u001aFT\\\u001a@\u0000ZTH\u0006LTL\fY\u0011J\u0000L\u0010\u0007"
                  )
               );
               return (float)ax;
            }
         } else if (s1.equals("pt")) {
            if (sprxkr != null) {
               sprxkr.spr_u215D__u2542_/* $VF was: spr⅝╂ */(
                  sprfpaa.spr_u2019_, sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015r%d0y#h%x`i.u4o`o0y#u&u%xl<g9g</n`r/<5r)h3<!n%<%d0y#h%xn")
               );
               return (float)ax;
            }
         } else if (s1.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004J"))) {
            if (sprxkr != null) {
               sprxkr.spr_u215D__u2542_/* $VF was: spr⅝╂ */(
                  sprfpaa.spr_u2019_, sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015r%d0y#h%x`i.u4o`o0y#u&u%xl<g9g</n`r/<5r)h3<!n%<%d0y#h%xn")
               );
               return (float)ax;
            }
         } else if (s1.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011D")) && sprxkr != null) {
            sprxkr.spr_u215D__u2542_/* $VF was: spr⅝╂ */(sprfpaa.spr_u2019_, sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015r%d0y#h%x`i.u4o`o0y#u&u%xl<g9g</n`r/<5r)h3<!n%<%d0y#h%xn"));
         }

         d2 = ax;
      }

      return (float)d2;
   }

   public static sprqgp spr_u21A1__u2541_/* $VF was: spr↡╁ */(String s, sprxkr sprxkr) {
      sprqgp sprqgp = new sprqgp();

      for (sprxwha sprxwha : spr_u203C_.spr_uFE3C__u06E9__uFEFF__u2014_/* $VF was: spr︼۩﻿— */(s)) {
         String a = sprxwha.spr_u2120__uFE34__uFEFF__u2014_/* $VF was: spr℠︴﻿— */().spr_u232C__u00A9_/* $VF was: spr⌬© */(spr_u2019_).spr_u2540_/* $VF was: spr╀ */();
         float[] afloat = spr_u203C__u2541_/* $VF was: spr‼╁ */(sprxwha.spr_u2120__uFE34__uFEFF__u2014_/* $VF was: spr℠︴﻿— */().spr_u232C__u00A9_/* $VF was: spr⌬© */(spr_u2031_).spr_u2540_/* $VF was: spr╀ */());
         if (a.equals("matrix")) {
            sprqgp.spr_u2551__u2527_/* $VF was: spr║┧ */(new sprqgp(afloat[0], afloat[1], afloat[2], afloat[3], afloat[4], afloat[5]));
         } else if (a.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0006H\u001aZ\u0018H\u0000L"))) {
            sprqgp.spr_u252F__u00A9_/* $VF was: spr┯© */(afloat[0], afloat.length > 1 ? afloat[1] : 0.0F);
         } else if (a.equals("scale")) {
            sprqgp.spr_u2539__u2520_/* $VF was: spr┹┠ */(afloat[0], afloat.length > 1 ? afloat[1] : afloat[0]);
         } else if (a.equals("rotate")) {
            if (afloat.length == 1) {
               sprqgp.spr_uFE34__u2520_/* $VF was: spr︴┠ */(afloat[0]);
            } else if (afloat.length == 3) {
               sprqgp.spr_u252F__u00A9_/* $VF was: spr┯© */(afloat[1], afloat[2]);
               sprqgp.spr_uFE34__u2520_/* $VF was: spr︴┠ */(afloat[0]);
               sprqgp.spr_u252F__u00A9_/* $VF was: spr┯© */(-afloat[1], -afloat[2]);
            }
         } else if (a.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("3w%k\u0018"))) {
            sprqgp.spr_u2551__u2527_/* $VF was: spr║┧ */(new sprqgp(1.0F, 0.0F, (float)Math.tan(spryxp.spr_u2594__u2523_/* $VF was: spr▔┣ */(afloat[0])), 1.0F, 0.0F, 0.0F));
         } else if (a.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u001fL\u0003p"))) {
            sprqgp.spr_u2551__u2527_/* $VF was: spr║┧ */(new sprqgp(1.0F, (float)Math.tan(spryxp.spr_u2594__u2523_/* $VF was: spr▔┣ */(afloat[0])), 0.0F, 1.0F, 0.0F, 0.0F));
         } else {
            sprfpaa sprfpaa = com.spire.presentation.packages.sprfpaa.spr_u2019_;
            String s2 = sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */(";;,=;`u3<5r%d0y#h%x`q!h2u8<#s-q!r$<!r$<7u,p`~%<){.s2y$");
            Object[] aobject = new Object[1];
            boolean flag = true;
            aobject[0] = a;
            sprxkr.spr_u215D__u2542_/* $VF was: spr⅝╂ */(sprfpaa, String.format(s2, aobject));
         }
      }

      return sprqgp;
   }

   public static float[] spr_u203C__u2541_/* $VF was: spr‼╁ */(String s) {
      if (!sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(s)) {
         float[] afloat1 = new float[0];
         boolean flag = true;
         return afloat1;
      }

      s = spr_u2511__u2540_/* $VF was: spr┑╀ */(s);
      sprawha a;
      float[] afloat2 = new float[(a = spr_u201D_.spr_uFE3C__u06E9__uFEFF__u2014_/* $VF was: spr︼۩﻿— */(s)).spr_u2593__u00AC_/* $VF was: spr▓¬ */()];
      boolean flag1 = true;
      float[] afloat = afloat2;

      int ax;
      for (int j = ax = 0; j < afloat.length; j = ax) {
         int k = ax;
         float f = (float)sprebp.spr_u251B__u2521_/* $VF was: spr┛┡ */(a.spr_u2534_/* $VF was: spr┴ */(ax).spr_u2540_/* $VF was: spr╀ */());
         ax++;
         afloat[k] = f;
      }

      return afloat;
   }

   public static float spr_u253D__u2540_/* $VF was: spr┽╀ */(String s, sprxkr sprxkr) {
      if (s == null) {
         return 0.0F;
      }

      sprxwha a;
      if (!(a = spr_u201C_.spr_u215A__u21C6__uFEFF__u2014_/* $VF was: spr⅚⇆﻿— */(s)).spr_u2587__u2019__uFEFF__u2014_/* $VF was: spr▇’﻿— */()) {
         return 0.0F;
      }

      double ax = sprebp.spr_u3020__u2521_/* $VF was: spr〠┡ */(a.spr_u2120__uFE34__uFEFF__u2014_/* $VF was: spr℠︴﻿— */().spr_u232C__u00A9_/* $VF was: spr⌬© */(spr_u2018_).spr_u2540_/* $VF was: spr╀ */());
      String s1 = a.spr_u2120__uFE34__uFEFF__u2014_/* $VF was: spr℠︴﻿— */().spr_u232C__u00A9_/* $VF was: spr⌬© */(spr_u2020_).spr_u2540_/* $VF was: spr╀ */();
      if (Double.isNaN(ax)) {
         ax = 0.0;
      }

      double d3;
      if (s1.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("l8"))) {
         d3 = ax;
      } else if (s1.equals("in")) {
         d3 = sprnmp.spr_u2122__u2523_/* $VF was: spr™┣ */(ax);
      } else if (s1.equals("cm")) {
         d3 = sprnmp.spr_u25D0__u2523_/* $VF was: spr◐┣ */(ax * 10.0);
      } else if (s1.equals("mm")) {
         d3 = sprnmp.spr_u25D0__u2523_/* $VF was: spr◐┣ */(ax);
      } else if (s1.equals("pt")) {
         d3 = sprnmp.spr_u25A4__u2523_/* $VF was: spr▤┣ */(ax);
      } else if (s1.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004J"))) {
         d3 = sprnmp.spr_u25A4__u2523_/* $VF was: spr▤┣ */(ax * 12.0);
      } else {
         if (s1.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("y-"))) {
            if (sprxkr != null) {
               double d1 = sprxkr.spr_u21AE__u2542_/* $VF was: spr↮╂ */().spr_u2013__u2543_/* $VF was: spr–╃ */(sprujr.spr_u232B_);
               double d2;
               return (float)(d2 = ax * d1);
            }
         } else if (s1.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011Q"))) {
            if (sprxkr != null) {
               sprxkr.spr_u215D__u2542_/* $VF was: spr⅝╂ */(
                  sprfpaa.spr_u00B6_, sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012y,}4u6y`p%r'h(<5r)h3<!n%<.s4<3i0l/n4y$<5l/r`n%}$u.{`O\u0016[n")
               );
               return (float)ax;
            }
         } else if (s1.equals("%") && sprxkr != null) {
            sprxkr.spr_u215D__u2542_/* $VF was: spr⅝╂ */(
               sprfpaa.spr_u00B6_,
               sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "$L\u0006J\u0011G\u0000H\u0013LTE\u0011G\u0013]\u001c\t\u001dZTG\u001b]TZ\u0001Y\u0004F\u0006]\u0011MT\\\u0004F\u001a\t\u0006L\u0015M\u001dG\u0013\t'\u007f3\u0007"
               )
            );
         }

         d3 = ax;
      }

      return (float)d3;
   }

   public static sprujr spr_u2449__u2541_/* $VF was: spr⑉╁ */(String s) {
      if (s.equals("font")) {
         return sprujr.spr_u232E_;
      } else if (s.equals("font-family")) {
         return sprujr.spr_u222D_;
      } else if (s.equals("font-size")) {
         return sprujr.spr_u232B_;
      } else if (s.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("z/r413u:ym}$v5o4"))) {
         return sprujr.spr_u232E_;
      } else if (s.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012F\u001a]YZ\u0000[\u0011]\u0017A"))) {
         return sprujr.spr_u222F_;
      } else if (s.equals("font-style")) {
         return sprujr.spr_u00A9_;
      } else if (s.equals("font-variant")) {
         return sprujr.spr_u21A0_;
      } else if (s.equals("font-weight")) {
         return sprujr.spr_u2046_;
      } else if (s.equals("direction")) {
         return sprujr.spr_u2019_;
      } else if (s.equals("letter-spacing")) {
         return sprujr.spr_u00AE_;
      } else if (s.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("4y8hmx%\u007f/n!h)s."))) {
         return sprujr.spr_u2020_;
      } else if (s.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001G\u001dJ\u001bM\u0011\u0004\u0016@\u0010@"))) {
         return sprujr.spr_u2030_;
      } else if (s.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("k/n$13l!\u007f)r'"))) {
         return sprujr.spr_u21C6_;
      } else if (s.equals("clip")) {
         return sprujr.spr_u201D_;
      } else if (s.equals("color")) {
         return sprujr.spr_u06E9_;
      } else if (s.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\\\u0006Z\u001b["))) {
         return sprujr.spr_u2018_;
      } else if (s.equals("display")) {
         return sprujr.spr_u201C_;
      } else if (s.equals("overflow")) {
         return sprujr.spr_u2042_;
      } else if (s.equals("visibility")) {
         return sprujr.spr_u2511_;
      } else if (s.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("#p)lml!h("))) {
         return sprujr.spr_u2026_;
      } else if (s.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u0018@\u0004\u0004\u0006\\\u0018L"))) {
         return sprujr.spr_u2243_;
      } else if (s.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("q!o+"))) {
         return sprujr.spr_u2031_;
      } else if (s.equals("opacity")) {
         return sprujr.spr_u232C_;
      } else if (s.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u001aH\u0016E\u0011\u0004\u0016H\u0017B\u0013[\u001b\\\u001aM"))) {
         return sprujr.spr_uFE3B_;
      } else if (s.equals("filter")) {
         return sprujr.spr_u2505_;
      } else if (s.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("&p/s$1#s,s2"))) {
         return sprujr.spr_u21A1_;
      } else if (s.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u0018F\u001bMYF\u0004H\u0017@\u0000P"))) {
         return sprujr.spr_u222C_;
      } else if (s.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("p){(h)r'1#s,s2"))) {
         return sprujr.spr_u250D_;
      } else if (s.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007]\u001bYYJ\u001bE\u001b["))) {
         return sprujr.spr_u2440_;
      } else if (s.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("o4s01/l!\u007f)h9"))) {
         return sprujr.spr_u244A_;
      } else if (s.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004F\u001dG\u0000L\u0006\u0004\u0011_\u0011G\u0000Z"))) {
         return sprujr.spr_u222B_;
      } else if (s.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("#s,s21)r4y2l/p!h)s."))) {
         return sprujr.spr_u2506_;
      } else if (s.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u001bE\u001b[Y@\u001a]\u0011[\u0004F\u0018H\u0000@\u001bGYO\u001dE\u0000L\u0006Z"))) {
         return sprujr.spr_u21C7_;
      } else if (s.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("#s,s210n/z)p%"))) {
         return sprujr.spr_uFEFF__u2014_;
      } else if (s.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u001bE\u001b[Y[\u0011G\u0010L\u0006@\u001aN"))) {
         return sprujr.spr_u2327_;
      } else if (s.equals("fill")) {
         return sprujr.spr_u2504_;
      } else if (s.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("z)p,1/l!\u007f)h9"))) {
         return sprujr.spr_u232D_;
      } else if (s.equals("fill-rule")) {
         return sprujr.spr_u2242_;
      } else if (s.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0019H\u0013LY[\u0011G\u0010L\u0006@\u001aN"))) {
         return sprujr.spr_u21AE_;
      } else if (s.equals("marker")) {
         return sprujr.spr_u2013_;
      } else if (s.equals("marker-end")) {
         return sprujr.spr_u250C_;
      } else if (s.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("q!n+y21-u$"))) {
         return sprujr.spr_u2326_;
      } else if (s.equals("marker-start")) {
         return sprujr.spr_u233B_;
      } else if (s.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u001cH\u0004LY[\u0011G\u0010L\u0006@\u001aN"))) {
         return sprujr.spr_uFE34_;
      } else if (s.equals("stroke")) {
         return sprujr.spr_u2247_;
      } else if (s.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("o4n/w%1$}3t!n2}9"))) {
         return sprujr.spr_u2023_;
      } else if (s.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0000[\u001bB\u0011\u0004\u0010H\u0007A\u001bO\u0012Z\u0011]"))) {
         return sprujr.spr_u2328_;
      } else if (s.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("o4n/w%1,u.y#}0"))) {
         return sprujr.spr_u00AC_;
      } else if (s.equals("stroke-linejoin")) {
         return sprujr.spr_u203B_;
      } else if (s.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0000[\u001bB\u0011\u0004\u0019@\u0000L\u0006E\u001dD\u001d]"))) {
         return sprujr.spr_u222E_;
      } else if (s.equals("stroke-opacity")) {
         return sprujr.spr_u224C_;
      } else if (s.equals("stroke-width")) {
         return sprujr.spr_u2339_;
      } else if (s.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("h%d412y.x%n)r'"))) {
         return sprujr.spr_uFE3C_;
      } else if (s.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015E\u001dN\u001aD\u0011G\u0000\u0004\u0016H\u0007L\u0018@\u001aL"))) {
         return sprujr.spr_u2021_;
      } else if (s.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("~!o%p)r%13t)z4"))) {
         return sprujr.spr_u00B6_;
      } else if (s.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u001bD\u001dG\u0015G\u0000\u0004\u0016H\u0007L\u0018@\u001aL"))) {
         return sprujr.spr_u224B_;
      } else if (s.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("{,e0tms2u%r4}4u/rmt/n)f/r4},"))) {
         return sprujr.spr_u203C_;
      } else if (s.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013E\rY\u001c\u0004\u001b[\u001dL\u001a]\u0015]\u001dF\u001a\u0004\u0002L\u0006]\u001dJ\u0015E"))
         )
       {
         return sprujr.spr_u2510_;
      } else if (s.equals(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("+y2r)r'"))) {
         return sprujr.spr_u00A7_;
      } else if (s.equals(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0011Q\u0000\u0004\u0015G\u0017A\u001b["))) {
         return sprujr.spr_u250A_;
      } else {
         return s.equals("writing-mode") ? sprujr.spr_u2122_ : sprujr.spr_u233A_;
      }
   }

   private static java.lang.String spr_u2511__u2540_(java.lang.String arg0) {
      com.spire.presentation.packages.sprmvha recoveredValue0 = com.spire.presentation.packages.sprmir.spr_u2026_;
      com.spire.presentation.packages.sprmuha recoveredValue1 = ((com.spire.presentation.packages.sprmvha)(recoveredValue0)).spr_u2512__u222B__uFEFF__u2014_((java.lang.CharSequence)(arg0));
      com.spire.presentation.packages.sprmuha recoveredValue2 = recoveredValue1;
      java.lang.StringBuffer recoveredValue4 = new java.lang.StringBuffer();
      java.lang.StringBuffer recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprmuha recoveredValue6 = (com.spire.presentation.packages.sprmuha)(recoveredValue2);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((com.spire.presentation.packages.sprmuha)(recoveredValue6)).spr_u2523__u21C6__uFEFF__u2014_();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            java.lang.StringBuffer recoveredValue9 = ((com.spire.presentation.packages.sprmuha)(recoveredValue2)).spr_u2242__u222B__uFEFF__u2014_((java.lang.StringBuffer)(recoveredValue5));
            java.lang.String recoveredValue10 = ((java.lang.StringBuffer)(recoveredValue5)).toString();
            return (java.lang.String)(recoveredValue10);
         } else {
            java.lang.String recoveredValue11 = "number";
            java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprmuha)(recoveredValue2)).spr_u25D0__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue11));
            java.lang.String recoveredValue13 = com.spire.presentation.packages.sprmir.spr_u252C__u2541_((java.lang.String)(recoveredValue12));
            java.lang.String recoveredValue14 = recoveredValue13;
            java.lang.String recoveredValue15 = com.spire.presentation.packages.sprmuha.spr_u2026__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue14));
            com.spire.presentation.packages.sprmuha recoveredValue16 = ((com.spire.presentation.packages.sprmuha)(recoveredValue2)).spr_u2444__u222B__uFEFF__u2014_((java.lang.StringBuffer)(recoveredValue5), (java.lang.String)(recoveredValue15));
            com.spire.presentation.packages.sprmuha recoveredValue17 = (com.spire.presentation.packages.sprmuha)(recoveredValue2);
            recoveredValue6 = recoveredValue17;
            continue looprecoveredValue7;
         }
      }
   }

   private static java.lang.String spr_u252C__u2541_(java.lang.String arg0) {
      com.spire.presentation.packages.sprmvha recoveredValue0 = com.spire.presentation.packages.sprmir.spr_u00B6_;
      com.spire.presentation.packages.sprmuha recoveredValue1 = ((com.spire.presentation.packages.sprmvha)(recoveredValue0)).spr_u2512__u222B__uFEFF__u2014_((java.lang.CharSequence)(arg0));
      com.spire.presentation.packages.sprmuha recoveredValue2 = recoveredValue1;
      boolean recoveredValue3 = ((com.spire.presentation.packages.sprmuha)(recoveredValue1)).spr_u2523__u21C6__uFEFF__u2014_();
      if (!((recoveredValue3 ? 1 : 0) == 0)) {
         java.lang.String recoveredValue4 = "\u0007@\u0013G";
         java.lang.String recoveredValue5 = com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
         java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprmuha)(recoveredValue2)).spr_u25D0__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue5));
         java.lang.String recoveredValue7 = recoveredValue6;
         java.lang.String recoveredValue8 = "x%\u007f)q!p3";
         java.lang.String recoveredValue9 = com.spire.presentation.packages.sprkwe.spr_u2156__u201C_((java.lang.String)(recoveredValue8));
         java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprmuha)(recoveredValue2)).spr_u25D0__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue9));
         java.lang.String recoveredValue11 = recoveredValue10;
         java.lang.String recoveredValue12 = " ";
         java.lang.String recoveredValue13 = "";
         java.lang.String recoveredValue14 = ((java.lang.String)(recoveredValue7)).replace((java.lang.CharSequence)(recoveredValue12), (java.lang.CharSequence)(recoveredValue13));
         java.lang.String recoveredValue15 = recoveredValue14;
         java.lang.String recoveredValue16 = "";
         boolean recoveredValue17 = ((java.lang.String)(recoveredValue14)).equals((java.lang.Object)(recoveredValue16));
         if (!((recoveredValue17 ? 1 : 0) == 0)) {
            java.lang.StringBuilder recoveredValue19 = new java.lang.StringBuilder();
            java.lang.StringBuilder recoveredValue20 = ((java.lang.StringBuilder)(recoveredValue19)).insert((int)(0), (java.lang.String)(recoveredValue15));
            java.lang.String recoveredValue21 = "\tD\u0007";
            java.lang.String recoveredValue22 = com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(recoveredValue21));
            java.lang.StringBuilder recoveredValue23 = ((java.lang.StringBuilder)(recoveredValue20)).append((java.lang.String)(recoveredValue22));
            java.lang.StringBuilder recoveredValue24 = ((java.lang.StringBuilder)(recoveredValue23)).append((java.lang.String)(recoveredValue11));
            java.lang.String recoveredValue25 = ((java.lang.StringBuilder)(recoveredValue24)).toString();
            return (java.lang.String)(recoveredValue25);
         }
         java.lang.StringBuilder recoveredValue27 = new java.lang.StringBuilder();
         java.lang.StringBuilder recoveredValue28 = ((java.lang.StringBuilder)(recoveredValue27)).insert((int)(0), (java.lang.String)(recoveredValue15));
         java.lang.String recoveredValue29 = ",n";
         java.lang.String recoveredValue30 = com.spire.presentation.packages.sprkwe.spr_u2156__u201C_((java.lang.String)(recoveredValue29));
         java.lang.StringBuilder recoveredValue31 = ((java.lang.StringBuilder)(recoveredValue28)).append((java.lang.String)(recoveredValue30));
         java.lang.StringBuilder recoveredValue32 = ((java.lang.StringBuilder)(recoveredValue31)).append((java.lang.String)(recoveredValue11));
         java.lang.String recoveredValue33 = ((java.lang.StringBuilder)(recoveredValue32)).toString();
         return (java.lang.String)(recoveredValue33);
      }
      java.lang.String recoveredValue34 = "wY\u0016(M_uZ\u0016(M^\r";
      java.lang.String recoveredValue35 = com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(recoveredValue34));
      boolean recoveredValue36 = com.spire.presentation.packages.sprruha.spr_u257B__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (java.lang.String)(recoveredValue35));
      if (!((recoveredValue36 ? 1 : 0) == 0)) {
         return (java.lang.String)(arg0);
      }
      java.lang.String recoveredValue37 = ".";
      boolean recoveredValue38 = ((java.lang.String)(arg0)).contains((java.lang.CharSequence)(recoveredValue37));
      if ((recoveredValue38 ? 1 : 0) == 0) {
         return (java.lang.String)(arg0);
      } else {
         char recoveredValue39 = ((java.lang.String)(arg0)).charAt((int)(0));
         boolean recoveredValue40 = java.lang.Character.isDigit((char)(recoveredValue39));
         if ((recoveredValue40 ? 1 : 0) != 0) {
            return (java.lang.String)(arg0);
         } else {
            java.lang.String recoveredValue41 = "@n";
            java.lang.String recoveredValue42 = com.spire.presentation.packages.sprkwe.spr_u2156__u201C_((java.lang.String)(recoveredValue41));
            java.lang.String[] recoveredValue43 = ((java.lang.String)(arg0)).split((java.lang.String)(recoveredValue42));
            int recoveredValue44 = recoveredValue43.length;
            if (!(recoveredValue44 <= 2)) {
               java.lang.String recoveredValue45 = com.spire.presentation.packages.sprmir.spr_u2546__u2541_((java.lang.String)(arg0));
               return (java.lang.String)(recoveredValue45);
            }
            return (java.lang.String)(arg0);
         }
      }
   }

   private static java.lang.String spr_u2546__u2541_(java.lang.String arg0) {
      java.lang.String recoveredValue0 = "\u0001K\u0015IuZ\u0000";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      java.lang.String[] recoveredValue2 = com.spire.presentation.packages.sprruha.spr_u25A0__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (java.lang.String)(recoveredValue1));
      java.lang.String[] recoveredValue3 = recoveredValue2;
      java.lang.StringBuilder recoveredValue5 = new java.lang.StringBuilder();
      java.lang.StringBuilder recoveredValue6 = recoveredValue5;
      java.lang.String recoveredValue7 = "-";
      boolean recoveredValue8 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue7));
      boolean recoveredValue9 = recoveredValue8;
      int recoveredValue10 = 1;
      if ((recoveredValue9 ? 1 : 0) == 0) {
         java.lang.String[] recoveredValue11 = recoveredValue3;
         int recoveredValue12 = recoveredValue3.length;
         int recoveredValue13 = recoveredValue12;
         int recoveredValue14 = 0;
         int recoveredValue15 = (int)(recoveredValue10);
         int recoveredValue16 = (int)(recoveredValue14);
         int recoveredValue17 = (int)(0);
         looprecoveredValue18: while (true) {
            if (recoveredValue17 >= recoveredValue13) {
               java.lang.String recoveredValue19 = ((java.lang.StringBuilder)(recoveredValue6)).toString();
               return (java.lang.String)(recoveredValue19);
            } else {
               java.lang.String recoveredValue20 = recoveredValue11[recoveredValue16];
               java.lang.String recoveredValue21 = recoveredValue20;
               if (recoveredValue20 == null) {
                  if (recoveredValue15 != 0) {
                     java.lang.String recoveredValue22 = ".";
                     boolean recoveredValue23 = ((java.lang.String)(recoveredValue21)).startsWith((java.lang.String)(recoveredValue22));
                     if ((recoveredValue23 ? 1 : 0) == 0) {
                        java.lang.StringBuilder recoveredValue24 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue21));
                        int recoveredValue25 = 0;
                        int recoveredValue26 = recoveredValue16 + (1);
                        int recoveredValue27 = (int)(recoveredValue25);
                        int recoveredValue28 = (int)(recoveredValue26);
                        int recoveredValue29 = (int)(recoveredValue26);
                        recoveredValue15 = recoveredValue27;
                        recoveredValue16 = recoveredValue28;
                        recoveredValue17 = recoveredValue29;
                        continue looprecoveredValue18;
                     } else {
                        java.lang.String recoveredValue30 = com.spire.presentation.packages.sprmir.spr_u250E__u2541_((java.lang.String)(recoveredValue21), (char)((char)(46)));
                        java.lang.String recoveredValue31 = recoveredValue30;
                        java.lang.StringBuilder recoveredValue33 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue34 = ",n";
                        java.lang.String recoveredValue35 = com.spire.presentation.packages.sprkwe.spr_u2156__u201C_((java.lang.String)(recoveredValue34));
                        java.lang.StringBuilder recoveredValue36 = ((java.lang.StringBuilder)(recoveredValue33)).append((java.lang.String)(recoveredValue35));
                        java.lang.StringBuilder recoveredValue37 = ((java.lang.StringBuilder)(recoveredValue36)).append((java.lang.String)(recoveredValue31));
                        java.lang.String recoveredValue38 = ((java.lang.StringBuilder)(recoveredValue37)).toString();
                        java.lang.StringBuilder recoveredValue39 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue38));
                        int recoveredValue40 = 0;
                        int recoveredValue41 = recoveredValue16 + (1);
                        int recoveredValue42 = (int)(recoveredValue40);
                        int recoveredValue43 = (int)(recoveredValue41);
                        int recoveredValue44 = (int)(recoveredValue41);
                        recoveredValue15 = recoveredValue42;
                        recoveredValue16 = recoveredValue43;
                        recoveredValue17 = recoveredValue44;
                        continue looprecoveredValue18;
                     }
                  } else {
                     java.lang.String recoveredValue45 = " ";
                     java.lang.StringBuilder recoveredValue46 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue45));
                     java.lang.String recoveredValue47 = ".";
                     boolean recoveredValue48 = ((java.lang.String)(recoveredValue21)).startsWith((java.lang.String)(recoveredValue47));
                     if ((recoveredValue48 ? 1 : 0) == 0) {
                        java.lang.StringBuilder recoveredValue49 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue21));
                        int recoveredValue50 = 0;
                        int recoveredValue51 = recoveredValue16 + (1);
                        int recoveredValue52 = (int)(recoveredValue50);
                        int recoveredValue53 = (int)(recoveredValue51);
                        int recoveredValue54 = (int)(recoveredValue51);
                        recoveredValue15 = recoveredValue52;
                        recoveredValue16 = recoveredValue53;
                        recoveredValue17 = recoveredValue54;
                        continue looprecoveredValue18;
                     } else {
                        java.lang.String recoveredValue55 = com.spire.presentation.packages.sprmir.spr_u250E__u2541_((java.lang.String)(recoveredValue21), (char)((char)(46)));
                        java.lang.String recoveredValue56 = recoveredValue55;
                        java.lang.StringBuilder recoveredValue58 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue59 = ",n";
                        java.lang.String recoveredValue60 = com.spire.presentation.packages.sprkwe.spr_u2156__u201C_((java.lang.String)(recoveredValue59));
                        java.lang.StringBuilder recoveredValue61 = ((java.lang.StringBuilder)(recoveredValue58)).append((java.lang.String)(recoveredValue60));
                        java.lang.StringBuilder recoveredValue62 = ((java.lang.StringBuilder)(recoveredValue61)).append((java.lang.String)(recoveredValue56));
                        java.lang.String recoveredValue63 = ((java.lang.StringBuilder)(recoveredValue62)).toString();
                        java.lang.StringBuilder recoveredValue64 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue63));
                        int recoveredValue65 = 0;
                        int recoveredValue66 = recoveredValue16 + (1);
                        int recoveredValue67 = (int)(recoveredValue65);
                        int recoveredValue68 = (int)(recoveredValue66);
                        int recoveredValue69 = (int)(recoveredValue66);
                        recoveredValue15 = recoveredValue67;
                        recoveredValue16 = recoveredValue68;
                        recoveredValue17 = recoveredValue69;
                        continue looprecoveredValue18;
                     }
                  }
               } else {
                  boolean recoveredValue70 = ((java.lang.String)(recoveredValue21)).isEmpty();
                  if ((recoveredValue70 ? 1 : 0) == 0) {
                     if (recoveredValue15 != 0) {
                        java.lang.String recoveredValue71 = ".";
                        boolean recoveredValue72 = ((java.lang.String)(recoveredValue21)).startsWith((java.lang.String)(recoveredValue71));
                        if ((recoveredValue72 ? 1 : 0) == 0) {
                           java.lang.StringBuilder recoveredValue73 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue21));
                           int recoveredValue74 = 0;
                           int recoveredValue75 = recoveredValue16 + (1);
                           int recoveredValue76 = (int)(recoveredValue74);
                           int recoveredValue77 = (int)(recoveredValue75);
                           int recoveredValue78 = (int)(recoveredValue75);
                           recoveredValue15 = recoveredValue76;
                           recoveredValue16 = recoveredValue77;
                           recoveredValue17 = recoveredValue78;
                           continue looprecoveredValue18;
                        } else {
                           java.lang.String recoveredValue79 = com.spire.presentation.packages.sprmir.spr_u250E__u2541_((java.lang.String)(recoveredValue21), (char)((char)(46)));
                           java.lang.String recoveredValue80 = recoveredValue79;
                           java.lang.StringBuilder recoveredValue82 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue83 = ",n";
                           java.lang.String recoveredValue84 = com.spire.presentation.packages.sprkwe.spr_u2156__u201C_((java.lang.String)(recoveredValue83));
                           java.lang.StringBuilder recoveredValue85 = ((java.lang.StringBuilder)(recoveredValue82)).append((java.lang.String)(recoveredValue84));
                           java.lang.StringBuilder recoveredValue86 = ((java.lang.StringBuilder)(recoveredValue85)).append((java.lang.String)(recoveredValue80));
                           java.lang.String recoveredValue87 = ((java.lang.StringBuilder)(recoveredValue86)).toString();
                           java.lang.StringBuilder recoveredValue88 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue87));
                           int recoveredValue89 = 0;
                           int recoveredValue90 = recoveredValue16 + (1);
                           int recoveredValue91 = (int)(recoveredValue89);
                           int recoveredValue92 = (int)(recoveredValue90);
                           int recoveredValue93 = (int)(recoveredValue90);
                           recoveredValue15 = recoveredValue91;
                           recoveredValue16 = recoveredValue92;
                           recoveredValue17 = recoveredValue93;
                           continue looprecoveredValue18;
                        }
                     } else {
                        java.lang.String recoveredValue94 = " ";
                        java.lang.StringBuilder recoveredValue95 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue94));
                        java.lang.String recoveredValue96 = ".";
                        boolean recoveredValue97 = ((java.lang.String)(recoveredValue21)).startsWith((java.lang.String)(recoveredValue96));
                        if ((recoveredValue97 ? 1 : 0) == 0) {
                           java.lang.StringBuilder recoveredValue98 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue21));
                           int recoveredValue99 = 0;
                           int recoveredValue100 = recoveredValue16 + (1);
                           int recoveredValue101 = (int)(recoveredValue99);
                           int recoveredValue102 = (int)(recoveredValue100);
                           int recoveredValue103 = (int)(recoveredValue100);
                           recoveredValue15 = recoveredValue101;
                           recoveredValue16 = recoveredValue102;
                           recoveredValue17 = recoveredValue103;
                           continue looprecoveredValue18;
                        } else {
                           java.lang.String recoveredValue104 = com.spire.presentation.packages.sprmir.spr_u250E__u2541_((java.lang.String)(recoveredValue21), (char)((char)(46)));
                           java.lang.String recoveredValue105 = recoveredValue104;
                           java.lang.StringBuilder recoveredValue107 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue108 = ",n";
                           java.lang.String recoveredValue109 = com.spire.presentation.packages.sprkwe.spr_u2156__u201C_((java.lang.String)(recoveredValue108));
                           java.lang.StringBuilder recoveredValue110 = ((java.lang.StringBuilder)(recoveredValue107)).append((java.lang.String)(recoveredValue109));
                           java.lang.StringBuilder recoveredValue111 = ((java.lang.StringBuilder)(recoveredValue110)).append((java.lang.String)(recoveredValue105));
                           java.lang.String recoveredValue112 = ((java.lang.StringBuilder)(recoveredValue111)).toString();
                           java.lang.StringBuilder recoveredValue113 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue112));
                           int recoveredValue114 = 0;
                           int recoveredValue115 = recoveredValue16 + (1);
                           int recoveredValue116 = (int)(recoveredValue114);
                           int recoveredValue117 = (int)(recoveredValue115);
                           int recoveredValue118 = (int)(recoveredValue115);
                           recoveredValue15 = recoveredValue116;
                           recoveredValue16 = recoveredValue117;
                           recoveredValue17 = recoveredValue118;
                           continue looprecoveredValue18;
                        }
                     }
                  } else {
                     int recoveredValue119 = recoveredValue16 + (1);
                     int recoveredValue120 = (int)(recoveredValue15);
                     int recoveredValue121 = (int)(recoveredValue119);
                     int recoveredValue122 = (int)(recoveredValue119);
                     recoveredValue15 = recoveredValue120;
                     recoveredValue16 = recoveredValue121;
                     recoveredValue17 = recoveredValue122;
                     continue looprecoveredValue18;
                  }
               }
            }
         }
      } else {
         java.lang.String recoveredValue123 = "-";
         java.lang.StringBuilder recoveredValue124 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue123));
         int recoveredValue125 = 0;
         java.lang.String[] recoveredValue126 = recoveredValue3;
         int recoveredValue127 = recoveredValue3.length;
         int recoveredValue128 = recoveredValue127;
         int recoveredValue129 = 0;
         int recoveredValue130 = (int)(recoveredValue125);
         int recoveredValue131 = (int)(recoveredValue129);
         int recoveredValue132 = (int)(0);
         looprecoveredValue133: while (true) {
            if (recoveredValue132 >= recoveredValue128) {
               java.lang.String recoveredValue134 = ((java.lang.StringBuilder)(recoveredValue6)).toString();
               return (java.lang.String)(recoveredValue134);
            } else {
               java.lang.String recoveredValue135 = recoveredValue126[recoveredValue131];
               java.lang.String recoveredValue136 = recoveredValue135;
               if (recoveredValue135 == null) {
                  if (recoveredValue130 != 0) {
                     java.lang.String recoveredValue137 = ".";
                     boolean recoveredValue138 = ((java.lang.String)(recoveredValue136)).startsWith((java.lang.String)(recoveredValue137));
                     if ((recoveredValue138 ? 1 : 0) == 0) {
                        java.lang.StringBuilder recoveredValue139 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue136));
                        int recoveredValue140 = 0;
                        int recoveredValue141 = recoveredValue131 + (1);
                        int recoveredValue142 = (int)(recoveredValue140);
                        int recoveredValue143 = (int)(recoveredValue141);
                        int recoveredValue144 = (int)(recoveredValue141);
                        recoveredValue130 = recoveredValue142;
                        recoveredValue131 = recoveredValue143;
                        recoveredValue132 = recoveredValue144;
                        continue looprecoveredValue133;
                     } else {
                        java.lang.String recoveredValue145 = com.spire.presentation.packages.sprmir.spr_u250E__u2541_((java.lang.String)(recoveredValue136), (char)((char)(46)));
                        java.lang.String recoveredValue146 = recoveredValue145;
                        java.lang.StringBuilder recoveredValue148 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue149 = ",n";
                        java.lang.String recoveredValue150 = com.spire.presentation.packages.sprkwe.spr_u2156__u201C_((java.lang.String)(recoveredValue149));
                        java.lang.StringBuilder recoveredValue151 = ((java.lang.StringBuilder)(recoveredValue148)).append((java.lang.String)(recoveredValue150));
                        java.lang.StringBuilder recoveredValue152 = ((java.lang.StringBuilder)(recoveredValue151)).append((java.lang.String)(recoveredValue146));
                        java.lang.String recoveredValue153 = ((java.lang.StringBuilder)(recoveredValue152)).toString();
                        java.lang.StringBuilder recoveredValue154 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue153));
                        int recoveredValue155 = 0;
                        int recoveredValue156 = recoveredValue131 + (1);
                        int recoveredValue157 = (int)(recoveredValue155);
                        int recoveredValue158 = (int)(recoveredValue156);
                        int recoveredValue159 = (int)(recoveredValue156);
                        recoveredValue130 = recoveredValue157;
                        recoveredValue131 = recoveredValue158;
                        recoveredValue132 = recoveredValue159;
                        continue looprecoveredValue133;
                     }
                  } else {
                     java.lang.String recoveredValue160 = " ";
                     java.lang.StringBuilder recoveredValue161 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue160));
                     java.lang.String recoveredValue162 = ".";
                     boolean recoveredValue163 = ((java.lang.String)(recoveredValue136)).startsWith((java.lang.String)(recoveredValue162));
                     if ((recoveredValue163 ? 1 : 0) == 0) {
                        java.lang.StringBuilder recoveredValue164 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue136));
                        int recoveredValue165 = 0;
                        int recoveredValue166 = recoveredValue131 + (1);
                        int recoveredValue167 = (int)(recoveredValue165);
                        int recoveredValue168 = (int)(recoveredValue166);
                        int recoveredValue169 = (int)(recoveredValue166);
                        recoveredValue130 = recoveredValue167;
                        recoveredValue131 = recoveredValue168;
                        recoveredValue132 = recoveredValue169;
                        continue looprecoveredValue133;
                     } else {
                        java.lang.String recoveredValue170 = com.spire.presentation.packages.sprmir.spr_u250E__u2541_((java.lang.String)(recoveredValue136), (char)((char)(46)));
                        java.lang.String recoveredValue171 = recoveredValue170;
                        java.lang.StringBuilder recoveredValue173 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue174 = ",n";
                        java.lang.String recoveredValue175 = com.spire.presentation.packages.sprkwe.spr_u2156__u201C_((java.lang.String)(recoveredValue174));
                        java.lang.StringBuilder recoveredValue176 = ((java.lang.StringBuilder)(recoveredValue173)).append((java.lang.String)(recoveredValue175));
                        java.lang.StringBuilder recoveredValue177 = ((java.lang.StringBuilder)(recoveredValue176)).append((java.lang.String)(recoveredValue171));
                        java.lang.String recoveredValue178 = ((java.lang.StringBuilder)(recoveredValue177)).toString();
                        java.lang.StringBuilder recoveredValue179 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue178));
                        int recoveredValue180 = 0;
                        int recoveredValue181 = recoveredValue131 + (1);
                        int recoveredValue182 = (int)(recoveredValue180);
                        int recoveredValue183 = (int)(recoveredValue181);
                        int recoveredValue184 = (int)(recoveredValue181);
                        recoveredValue130 = recoveredValue182;
                        recoveredValue131 = recoveredValue183;
                        recoveredValue132 = recoveredValue184;
                        continue looprecoveredValue133;
                     }
                  }
               } else {
                  boolean recoveredValue185 = ((java.lang.String)(recoveredValue136)).isEmpty();
                  if ((recoveredValue185 ? 1 : 0) == 0) {
                     if (recoveredValue130 != 0) {
                        java.lang.String recoveredValue186 = ".";
                        boolean recoveredValue187 = ((java.lang.String)(recoveredValue136)).startsWith((java.lang.String)(recoveredValue186));
                        if ((recoveredValue187 ? 1 : 0) == 0) {
                           java.lang.StringBuilder recoveredValue188 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue136));
                           int recoveredValue189 = 0;
                           int recoveredValue190 = recoveredValue131 + (1);
                           int recoveredValue191 = (int)(recoveredValue189);
                           int recoveredValue192 = (int)(recoveredValue190);
                           int recoveredValue193 = (int)(recoveredValue190);
                           recoveredValue130 = recoveredValue191;
                           recoveredValue131 = recoveredValue192;
                           recoveredValue132 = recoveredValue193;
                           continue looprecoveredValue133;
                        } else {
                           java.lang.String recoveredValue194 = com.spire.presentation.packages.sprmir.spr_u250E__u2541_((java.lang.String)(recoveredValue136), (char)((char)(46)));
                           java.lang.String recoveredValue195 = recoveredValue194;
                           java.lang.StringBuilder recoveredValue197 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue198 = ",n";
                           java.lang.String recoveredValue199 = com.spire.presentation.packages.sprkwe.spr_u2156__u201C_((java.lang.String)(recoveredValue198));
                           java.lang.StringBuilder recoveredValue200 = ((java.lang.StringBuilder)(recoveredValue197)).append((java.lang.String)(recoveredValue199));
                           java.lang.StringBuilder recoveredValue201 = ((java.lang.StringBuilder)(recoveredValue200)).append((java.lang.String)(recoveredValue195));
                           java.lang.String recoveredValue202 = ((java.lang.StringBuilder)(recoveredValue201)).toString();
                           java.lang.StringBuilder recoveredValue203 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue202));
                           int recoveredValue204 = 0;
                           int recoveredValue205 = recoveredValue131 + (1);
                           int recoveredValue206 = (int)(recoveredValue204);
                           int recoveredValue207 = (int)(recoveredValue205);
                           int recoveredValue208 = (int)(recoveredValue205);
                           recoveredValue130 = recoveredValue206;
                           recoveredValue131 = recoveredValue207;
                           recoveredValue132 = recoveredValue208;
                           continue looprecoveredValue133;
                        }
                     } else {
                        java.lang.String recoveredValue209 = " ";
                        java.lang.StringBuilder recoveredValue210 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue209));
                        java.lang.String recoveredValue211 = ".";
                        boolean recoveredValue212 = ((java.lang.String)(recoveredValue136)).startsWith((java.lang.String)(recoveredValue211));
                        if ((recoveredValue212 ? 1 : 0) == 0) {
                           java.lang.StringBuilder recoveredValue213 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue136));
                           int recoveredValue214 = 0;
                           int recoveredValue215 = recoveredValue131 + (1);
                           int recoveredValue216 = (int)(recoveredValue214);
                           int recoveredValue217 = (int)(recoveredValue215);
                           int recoveredValue218 = (int)(recoveredValue215);
                           recoveredValue130 = recoveredValue216;
                           recoveredValue131 = recoveredValue217;
                           recoveredValue132 = recoveredValue218;
                           continue looprecoveredValue133;
                        } else {
                           java.lang.String recoveredValue219 = com.spire.presentation.packages.sprmir.spr_u250E__u2541_((java.lang.String)(recoveredValue136), (char)((char)(46)));
                           java.lang.String recoveredValue220 = recoveredValue219;
                           java.lang.StringBuilder recoveredValue222 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue223 = ",n";
                           java.lang.String recoveredValue224 = com.spire.presentation.packages.sprkwe.spr_u2156__u201C_((java.lang.String)(recoveredValue223));
                           java.lang.StringBuilder recoveredValue225 = ((java.lang.StringBuilder)(recoveredValue222)).append((java.lang.String)(recoveredValue224));
                           java.lang.StringBuilder recoveredValue226 = ((java.lang.StringBuilder)(recoveredValue225)).append((java.lang.String)(recoveredValue220));
                           java.lang.String recoveredValue227 = ((java.lang.StringBuilder)(recoveredValue226)).toString();
                           java.lang.StringBuilder recoveredValue228 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue227));
                           int recoveredValue229 = 0;
                           int recoveredValue230 = recoveredValue131 + (1);
                           int recoveredValue231 = (int)(recoveredValue229);
                           int recoveredValue232 = (int)(recoveredValue230);
                           int recoveredValue233 = (int)(recoveredValue230);
                           recoveredValue130 = recoveredValue231;
                           recoveredValue131 = recoveredValue232;
                           recoveredValue132 = recoveredValue233;
                           continue looprecoveredValue133;
                        }
                     }
                  } else {
                     int recoveredValue234 = recoveredValue131 + (1);
                     int recoveredValue235 = (int)(recoveredValue130);
                     int recoveredValue236 = (int)(recoveredValue234);
                     int recoveredValue237 = (int)(recoveredValue234);
                     recoveredValue130 = recoveredValue235;
                     recoveredValue131 = recoveredValue236;
                     recoveredValue132 = recoveredValue237;
                     continue looprecoveredValue133;
                  }
               }
            }
         }
      }
   }
}
