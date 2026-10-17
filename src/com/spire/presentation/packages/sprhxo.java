package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public abstract class sprhxo {
   private sprdso spr_u2019_;
   private static String spr_u00B6_ = "../";
   private sprpto spr_u201C_;
   private static final sprusca spr_u2018_;
   private static String spr_u2020_;
   private static String spr_u2026_ = "/";
   private static String spr_u203C_ = "rels";
   private static String spr_u201D_;
   private static String spr_u2031_;

   public sprqyo spr_u251B__u2516_/* $VF was: spr┛┖ */(sprqyo sprqyo, String s) {
      return this.spr_u2507__u2516_/* $VF was: spr┇┖ */(sprqyo, s, false);
   }

   public static String spr_u2242__u2516_/* $VF was: spr≂┖ */(String s, String s1) {
      if (s1.startsWith("/")) {
         return s1;
      }

      if (sprznp.spr_u00A9__u252A_/* $VF was: spr©┪ */(s1, sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u001e=\u0007"))) {
         return "";
      }

      String s2 = spr_u2247__u251A_/* $VF was: spr≇┚ */(s);
      int i = 0;

      int j;
      while ((j = s1.indexOf(spr_u00B6_, i)) >= i) {
         if (j > i) {
            s2 = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s2, s1.substring(i, i + (j - i)));
         }

         s2 = spr_u2247__u251A_/* $VF was: spr≇┚ */(s2);
         i = j + spr_u00B6_.length();
      }

      return sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s2, s1.substring(i, i + (s1.length() - i)));
   }

   public void spr_uFE34__u00AC_/* $VF was: spr︴¬ */(spreen spreen) throws Exception {
   }

   static {
      String s = sprwsia.spr_u2156__u201C_/* $VF was: spr⅖“ */("<=\";");
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = spr_u203C_;
      spr_u2031_ = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
      aobject = new Object[2];
      flag = true;
      aobject[0] = spr_u2026_;
      aobject[1] = spr_u203C_;
      spr_u201D_ = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */("{0}_{1}", aobject);
      s = sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\n{\f0@6");
      aobject = new Object[2];
      flag = true;
      aobject[0] = spr_u203C_;
      aobject[1] = spr_u2026_;
      spr_u2020_ = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
      String[] astring = new String[5];
      boolean flag1 = true;
      astring[0] = "Relationship";
      astring[1] = "Id";
      astring[2] = "Type";
      astring[3] = "Target";
      astring[4] = "TargetMode";
      spr_u2018_ = new sprusca(astring);
   }

   public sprqyo spr_u25D1__u2516_/* $VF was: spr◑┖ */(String s) {
      sprqyo sprqyo;
      return (sprqyo = this.spr_u232E__u2516_/* $VF was: spr⌮┖ */(s)) == null ? null : sprqyo;
   }

   public sprpto spr_u257D__u2516_/* $VF was: spr╽┖ */() {
      return this.spr_u201C_;
   }

   public static String spr_u2510__u251A_/* $VF was: spr┐┚ */(String s, String s1) {
      if (!s1.startsWith("/")) {
         return s1;
      }

      int i = 0;
      int j = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(s.length(), s1.length());
      int k;
      int j1 = k = 0;

      while (true) {
         if (j1 >= j) {
            j1 = i;
            break;
         }

         if (s.charAt(k) == '/') {
            i = k;
         }

         if (s.charAt(k) != s1.charAt(k)) {
            j1 = i;
            break;
         }

         j1 = ++k;
      }

      k = j1 + 1;
      StringBuilder stringbuilder = new StringBuilder();

      int l;
      for (int i1 = l = k; i1 < s.length(); i1 = ++l) {
         if (s.charAt(l) == '/') {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, spr_u00B6_);
         }
      }

      stringbuilder.append(s1, k, k + (s1.length() - k));
      return stringbuilder.toString();
   }

   public sprqyo spr_u2507__u2516_/* $VF was: spr┇┖ */(sprqyo sprqyo, String s, boolean i) {
      sprdso sprdso;
      String s1;
      boolean flag;
      if (sprqyo == null) {
         sprdso = this.spr_u2019_;
         s1 = spr_u2026_;
         flag = (boolean)i;
      } else {
         sprdso = sprqyo.spr_u258A__u2516_/* $VF was: spr▊┖ */();
         s1 = sprqyo.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
         flag = (boolean)i;
      }

      sprwro sprwro = !flag ? sprdso.spr_u2589__u2515_/* $VF was: spr▉┕ */(s) : sprdso.spr_u232C__u251A_/* $VF was: spr⌬┚ */(s);
      if (!i && sprwro == null && s.contains("/")) {
         String s2 = s.substring(s.lastIndexOf(47));
         sprwro = sprdso.spr_u232C__u251A_/* $VF was: spr⌬┚ */(s2);
      }

      return sprwro != null ? this.spr_u232E__u2516_/* $VF was: spr⌮┖ */(spr_u2242__u2516_/* $VF was: spr≂┖ */(s1, sprwro.spr_u2504__u21C7_/* $VF was: spr┄⇇ */())) : null;
   }

   public sprqyo spr_u2592__u2516_/* $VF was: spr▒┖ */(sprqyo sprqyo, String s, String s1, String s2) {
      Object object = null;
      String[] astring1 = new String[1];
      boolean flag = true;
      astring1[0] = (String)object;
      String[] astring = astring1;
      sprqyo sprqyox = this.spr_u2247__u2516_/* $VF was: spr≇┖ */(sprqyo, s, s1, s2, astring);
      object = astring[0];
      return sprqyox;
   }

   public sprqyo spr_u232E__u2516_/* $VF was: spr⌮┖ */(String s) {
      return this.spr_u201C_.spr_u251A_/* $VF was: spr┚ */(s);
   }

   @sprtea
   public void spr_u2519__u251A_/* $VF was: spr┙┚ */() {
      Iterator iterator = this.spr_u201C_.iterator();

      while (iterator.hasNext()) {
         sprqyo sprqyox;
         sprqyo sprqyox__local171_17 = sprqyox = (sprqyo)iterator.next();
         String s = sprazia.spr_u2579__u2326__uFEFF__u2014_/* $VF was: spr╹⌦﻿— */(sprqyox__local171_17.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprqyox__local171_17.spr_u222D__u222B_/* $VF was: spr∭∫ */(), spr_u203C_)) {
            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprqyox__local171_17.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().replace(spr_u201D_, "").replace(spr_u2031_, ""), spr_u2026_)) {
               spr_uFE3B__u251A_/* $VF was: spr︻┚ */(sprqyox__local171_17, this.spr_u2019_);
            }
         } else if (sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(s)) {
            String s1 = sprqyox__local171_17.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().replace(s, spr_u2020_ + s + spr_u2031_);
            if (this.spr_u201C_.spr_u2440__u2516_/* $VF was: spr⑀┖ */(s1)) {
               spr_uFE3B__u251A_/* $VF was: spr︻┚ */(this.spr_u25D1__u2516_/* $VF was: spr◑┖ */(s1), sprqyox__local171_17.spr_u258A__u2516_/* $VF was: spr▊┖ */());
            }
         }
      }
   }

   public sprhxo() {
      this.spr_u2019_ = new sprdso(spr_u2026_);
      this.spr_u201C_ = new sprpto();
   }

   public sprqyo spr_u2247__u2516_/* $VF was: spr≇┖ */(sprqyo sprqyo, String s, String s1, String s2, String[] astring) {
      if (sprqyo != null) {
         s = spr_u2242__u2516_/* $VF was: spr≂┖ */(sprqyo.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), s);
      }

      sprqyo sprqyox = new sprqyo(s, s1);
      this.spr_u201C_.spr_u2154__u2516_/* $VF was: spr⅔┖ */(sprqyox);
      sprdso sprdso = sprqyo != null ? sprqyo.spr_u258A__u2516_/* $VF was: spr▊┖ */() : this.spr_u2019_;
      astring[0] = sprdso.spr_u224B__u2516_/* $VF was: spr≋┖ */(s2, sprqyox.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), false);
      return sprqyox;
   }

   public sprdso spr_u258A__u2516_/* $VF was: spr▊┖ */() {
      return this.spr_u2019_;
   }

   public sprqyo spr_u322F__u20E0__u2516_/* $VF was: spr㈯⃠┖ */(sprqyo sprqyo, String s) {
      sprqyo sprqyox;
      if ((sprqyox = this.spr_u251B__u2516_/* $VF was: spr┛┖ */(sprqyo, s)) == null && s.contains("/")) {
         String s1 = s.substring(s.lastIndexOf(47));
         sprqyox = this.spr_u2507__u2516_/* $VF was: spr┇┖ */(sprqyo, s1, true);
      }

      if (sprqyox == null) {
         String s2 = sprwsia.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q'|(}22 {(vff'`!w22)tf`#~'f/}(a.{62aivoa");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = s;
         throw new IllegalStateException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject));
      } else {
         return sprqyox;
      }
   }

   public boolean spr_u2547__u2516_/* $VF was: spr╇┖ */(String s) {
      return this.spr_u2019_.spr_u2589__u2515_/* $VF was: spr▉┕ */(s) != null;
   }

   private static String spr_u2247__u251A_(String arg0) {
      if (!sprznp.spr_u2589__u252A_(arg0)) {
         return arg0;
      } else if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_(arg0, spr_u2026_)) {
         return arg0;
      } else {
         int var1;
         int var2 = var1 = arg0.length() - 1;

         for(int var10000 = var2; var10000 >= 0; var10000 = var2) {
            if (arg0.charAt(var2) == '/' && var2 < var1) {
               return arg0.substring(0, 0 + var2 + 1);
            }

            --var2;
         }

         return "";
      }
   }

   private static void spr_uFE3B__u251A_(sprqyo arg0, sprdso arg1) {
      sprwmr var2 = new sprwmr(arg0.spr_u25D1__u250D_());

      label64:
      while(true) {
         sprwmr var10000 = var2;

         while(var10000.spr_u2327__u2542_("Relationships")) {
            switch (spr_u2018_.spr_u2327__u2157_(var2.spr_u25A7__u253B_())) {
               case 0:

                  String var3 = null;
                  String var4 = null;
                  String var5 = null;
                  boolean var6 = false;

                  while(var2.spr_u252D__u2542_()) {
                     switch (spr_u2018_.spr_u2327__u2157_(var2.spr_u25A7__u253B_())) {
                        case 1:

                           var3 = var2.spr_u2540_();
                           break;
                        case 2:
                           var4 = var2.spr_u2540_();
                           break;
                        case 3:
                           var5 = var2.spr_u2540_();
                           break;
                        case 4:
                           var6 = "External".equals(var2.spr_u2540_());
                     }
                  }

                  if (!sprznp.spr_u2589__u252A_(var5)) {
                     continue label64;
                  }

                  var10000 = var2;
                  arg1.spr_u2595__u2519_(var3, var4, var5, var6);
                  break;
               default:
                  var10000 = var2;
                  var2.spr_u252F__u2542_();
            }
         }

         return;
      }
   }
}
