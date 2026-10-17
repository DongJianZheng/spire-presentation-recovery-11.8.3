package com.spire.presentation.packages;

import com.spire.presentation.TriState;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;

public class sprzmz extends sprqwq {
   public TriState spr_u25A4__u2591_/* $VF was: spr▤░ */(String s, String s1, TriState tristate) {
      if (this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)) {
         String s2 = this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1);
         return !"false".equals(s2) && !"0".equals(s2) && !"f".equals(s2) ? TriState.TRUE : TriState.FALSE;
      } else {
         return tristate;
      }
   }

   public void spr_u3004__u253B_/* $VF was: spr〄┻ */(String s, String s1, TriState tristate) {
      if (tristate != TriState.NULL) {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, tristate == TriState.TRUE ? "true" : "false");
      }
   }

   public String spr_u2156__u2590_/* $VF was: spr⅖▐ */(sprmqja sprmqja) {
      int a = sprmqja.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */();
      int ax = sprmqja.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */();
      int k = sprmqja.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */();
      String s = sprpkja.spr_u2579__u21C7__uFEFF__u2014_/* $VF was: spr╹⇇﻿— */(a, 16);
      String s1 = sprpkja.spr_u2579__u21C7__uFEFF__u2014_/* $VF was: spr╹⇇﻿— */(ax, 16);
      String s2 = sprpkja.spr_u2579__u21C7__uFEFF__u2014_/* $VF was: spr╹⇇﻿— */(k, 16);
      if (s.length() == 1) {
         s = new StringBuilder().insert(0, "0").append(s).toString();
      }

      if (s1.length() == 1) {
         s1 = new StringBuilder().insert(0, "0").append(s1).toString();
      }

      if (s2.length() == 1) {
         s2 = new StringBuilder().insert(0, "0").append(s2).toString();
      }

      return new StringBuilder().insert(0, "#").append(s).append(s1).append(s2).toString();
   }

   public void spr_u215B__u253B_/* $VF was: spr⅛┻ */(String s, String s1, boolean i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, i ? "true" : "false");
   }

   public void spr_u3027__u2591_/* $VF was: spr〧░ */(String s, String s1, sprmqja sprmqja) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, this.spr_u2156__u2590_/* $VF was: spr⅖▐ */(sprmqja));
   }

   public String spr_u2103__u2590_/* $VF was: spr℃▐ */(double d0) {
      String s1 = "" + sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) + d0 + "";
      Object[] aobject = new Object[0];
      boolean flag = true;
      String s = String.format(s1, aobject);
      return new StringBuilder().insert(0, s).append("pt").toString();
   }

   public void spr_u2159__u2591_/* $VF was: spr⅙░ */(String s, String s1, double d0) {
      String s3 = "" + sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) + d0 + "";
      Object[] aobject = new Object[0];
      boolean flag = true;
      String s2 = String.format(s3, aobject);
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, s2);
   }

   public sprzmz[] spr_u2122__u253C_/* $VF was: spr™┼ */(String s, String s1) {
      ArrayList arraylist = new ArrayList();
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprzmz a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprzmz.class)) != null
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s1)) {
            sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, a);
         }
      }

      sprzmz[] asprzmz = new sprzmz[0];
      boolean flag = true;
      return (sprzmz[])arraylist.toArray(asprzmz);
   }

   public int spr_u252C__u2591_/* $VF was: spr┬░ */(sprgnz sprgnz, String s, String s1, int i) {
      return !this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? i : sprgnz.spr_u251A_/* $VF was: spr┚ */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1));
   }

   public void spr_u258F__u2591_/* $VF was: spr▏░ */(String s, String s1, char i) {
      super.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprpkja.spr_u2339__u2444__uFEFF__u2014_/* $VF was: spr⌹⑄﻿— */(Character.valueOf((char)i)));
   }

   public int spr_u2109__u2591_/* $VF was: spr℉░ */(String s, String s1, int i) {
      if (this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)) {
         String a;
         if ((a = this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1).replace("%", "")).indexOf(".") > 0) {
            a = a.substring(0, 0 + a.indexOf("."));
         }

         return sprpkja.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(a);
      } else {
         return i;
      }
   }

   public double spr_u2523__u2591_/* $VF was: spr┣░ */(String s) {
      double d0 = 1.0;
      if (s.indexOf("in") > 0) {
         d0 = 72.0;
      }

      return sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s.replace("pt", "").replace("in", "").replace("%", ""), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) * d0;
   }

   public sprzmz[] spr_u2504__u253B_/* $VF was: spr┄┻ */(String[] astring, String s) {
      ArrayList arraylist = new ArrayList();
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprzmz a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprzmz.class)) != null
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s)) {
            String[] ax = astring;
            int i = astring.length;

            int axx;
            for (int k = axx = 0; k < i; k = ++axx) {
               if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(ax[axx], a.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, a);
                  break;
               }
            }
         }
      }

      sprzmz[] asprzmz = new sprzmz[0];
      boolean flag = true;
      return (sprzmz[])arraylist.toArray(asprzmz);
   }

   public void spr_u215A__u2590_/* $VF was: spr⅚▐ */(String s, String s1, Object[][] aobject) {
      String s2 = "";

      int a;
      for (int l = a = 0; l < aobject.length; l = ++a) {
         s2 = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s2, sprpkja.spr_u2444__u2019_/* $VF was: spr⑄’ */(aobject[a][0]) + " ");
         String[] astring = (String[])aobject[a][1];

         int ax;
         for (int k = ax = 0; k < astring.length; k = ax) {
            StringBuilder stringbuilder = new StringBuilder().insert(0, sprpkja.spr_u21C6__u2030_/* $VF was: spr⇆‰ */(astring[ax])).append(" ");
            ax++;
            s2 = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s2, stringbuilder.toString());
         }
      }

      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s2));
   }

   public void spr_u3180__u2591_/* $VF was: sprㆀ░ */(String s, String s1, double d0) {
      StringBuilder stringbuilder = new StringBuilder();
      String s2 = "" + sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */() + d0 + "";
      Object[] aobject = new Object[0];
      boolean flag = true;
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, stringbuilder.append(String.format(s2, aobject)).append("deg").toString());
   }

   public void spr_u254B__u253A_/* $VF was: spr╋┺ */() {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprzmz a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprzmz.class)) != null) {
            a.spr_u254B__u253A_/* $VF was: spr╋┺ */();
         }
      }
   }

   public sprzmz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   public Object[][] spr_u2515__u2591_/* $VF was: spr┕░ */(String s, String s1, String s2) {
      sprawha sprawha = sprruha.spr_u2540__u21C6__uFEFF__u2014_/* $VF was: spr╀⇆﻿— */(
         this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1) : s2,
         sprwvj.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\r\u000e\u000e,/)\u0000\u0003\u0001\u0002\u0002>=<?;8:\u001a\u0019\u001b7\u001556'$2\u0017O|BuP*B\u0011E")
      );
      String s4 = "";
      Object[][] aobject = new Object[sprawha.spr_u2593__u00AC_/* $VF was: spr▓¬ */()][2];

      int a;
      for (int j = a = 0; j < sprawha.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = a) {
         String ax = sprawha.spr_u2534_/* $VF was: spr┴ */(a).spr_u2540_/* $VF was: spr╀ */().substring(0, 1);
         String[] axx = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(
            sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(
               sprraia.spr_u00A7__u222B__uFEFF__u2014_/* $VF was: spr§∫﻿— */(sprawha.spr_u2534_/* $VF was: spr┴ */(a).spr_u2540_/* $VF was: spr╀ */(), 0, 1)
                  .replace("-", sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f,"))
            ),
            ' '
         );
         aobject[a][0] = ax;
         Object[] aobject1 = aobject[a];
         a++;
         aobject1[1] = axx;
      }

      return aobject;
   }

   public int spr_u251F__u253B_/* $VF was: spr┟┻ */(String s, String s1, int i) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1)) : i;
   }

   public void spr_u2593__u253A_/* $VF was: spr▓┺ */(String s, String s1, int i, int j) {
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2243_/* $VF was: spr≃ */(i));
      }
   }

   public String spr_u2516__u2591_/* $VF was: spr┖░ */(double d0) {
      double d1 = Double.isNaN(d0) ? 100.0 : d0;
      String s1 = "" + sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) + d1 + "";
      Object[] aobject = new Object[0];
      boolean flag = true;
      String s = String.format(s1, aobject);
      return new StringBuilder().insert(0, s).append("%").toString();
   }

   public double spr_u3027__u2590_/* $VF was: spr〧▐ */(String s, String s1, double d0) {
      if (this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)) {
         String a;
         if ((a = this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1)).indexOf("deg") > 0) {
            return sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(a.replace("deg", ""), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         } else if (a.indexOf("grad") > 0) {
            return 1.111 * sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(a.replace("grad", ""), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         } else if (a.indexOf("rad") > 0) {
            a.replace("rad", "");
            return (180.0 / Math.PI) * sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(a.replace("rad", ""), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         } else {
            return sprpkja.spr_u2476__u2446__uFEFF__u2014_/* $VF was: spr⑶⑆﻿— */(
               sprruha.spr_u224C__u222B__uFEFF__u2014_/* $VF was: spr≌∫﻿— */(a, sprwvj.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u0012_aVb2"), ""), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()
            );
         }
      } else {
         return d0;
      }
   }

   public char spr_u2590__u2590_/* $VF was: spr▐▐ */(String s, String s1, char i) {
      return (char)(this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? sprpkja.spr_u2103__u2022__uFEFF__u2014_/* $VF was: spr℃•﻿— */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1)) : i);
   }

   public sprzmz spr_u2501__u253B_/* $VF was: spr━┻ */(String[] astring, String s) {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprzmz a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprzmz.class)) != null
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s)) {
            String[] ax = astring;
            int i = astring.length;

            int axx;
            for (int k = axx = 0; k < i; k = ++axx) {
               if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(ax[axx], a.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  return a;
               }
            }
         }
      }

      return null;
   }

   public sprzmz spr_u25A1__u253B_/* $VF was: spr□┻ */(String s, String s1) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sprzmz sprzmz = (sprzmz)this.spr_u25D0__u253A_/* $VF was: spr◐┺ */()
         .createElement(this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s1), s, s1);
      this.spr_u2554__u253B_/* $VF was: spr╔┻ */(sprzmz);
      return sprzmz;
   }

   public double spr_u222D__u253B_/* $VF was: spr∭┻ */(String s, String s1, double d0) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)
         ? sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */())
         : d0;
   }

   public void spr_u3027__u253B_/* $VF was: spr〧┻ */(String s, String s1, int i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2243_/* $VF was: spr≃ */(i));
   }

   public String spr_u258A__u253B_/* $VF was: spr▊┻ */(String s, String s1, String s2) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1) : s2;
   }

   public void spr_u2505__u2591_/* $VF was: spr┅░ */(sprgnz sprgnz, String s, String s1, int i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprgnz.spr_u2534_/* $VF was: spr┴ */(i));
   }

   public sprmqja spr_u2339__u2591_/* $VF was: spr⌹░ */(String s, String s1, sprmqja sprmqja) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? this.spr_u2555__u2591_/* $VF was: spr╕░ */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1)) : sprmqja;
   }

   public boolean spr_u00AE__u253C_/* $VF was: spr®┼ */(String s, String s1, boolean i) {
      if (this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)) {
         String s2 = this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1);
         return !"false".equals(s2) && !"0".equals(s2) && !"f".equals(s2);
      } else {
         return (boolean)i;
      }
   }

   public sprwvn spr_u25A2__u2591_/* $VF was: spr▢░ */(String s, String s1) {
      sprwvn sprwvn = new sprwvn();
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprkgr a;
         if ((a = (sprkgr)iterator.next()) != null
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s1)) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, a);
         }
      }

      return sprwvn;
   }

   public double spr_u2158__u2590_/* $VF was: spr⅘▐ */(String s) {
      double d0 = 1.0;
      if (s.indexOf("cm") > 0) {
         d0 = 28.348214285714285;
      }

      if (s.indexOf("mm") > 0) {
         d0 = 28.348214285714285;
      }

      if (s.indexOf("in") > 0) {
         d0 = 72.02813067150636;
      }

      if (s.indexOf("pt") > 0) {
         d0 = 803.3883971827371;
      }

      double d1 = sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(
         sprruha.spr_u224C__u222B__uFEFF__u2014_/* $VF was: spr≌∫﻿— */(s, sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Zq1\u00028\u0001\\"), ""), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()
      );
      return d0 * d1;
   }

   public sprmqja spr_u2555__u2591_/* $VF was: spr╕░ */(String s) {
      if (s.indexOf(35) != -1) {
         s = s.replace("#", "");
      }

      int i = 0;
      int j = 0;
      int k = 0;
      int l;
      if (s.length() == 6) {
         i = Integer.parseInt(s.substring(0, 2), 16);
         j = Integer.parseInt(s.substring(2, 4), 16);
         k = Integer.parseInt(s.substring(4, 6), 16);
         l = i;
      } else {
         if (s.length() == 3) {
            i = Integer.parseInt(new StringBuilder().insert(0, Character.toString(s.charAt(0))).append(Character.toString(s.charAt(0))).toString(), 512);
            j = Integer.parseInt(new StringBuilder().insert(0, Character.toString(s.charAt(1))).append(Character.toString(s.charAt(1))).toString(), 512);
            k = Integer.parseInt(new StringBuilder().insert(0, Character.toString(s.charAt(2))).append(Character.toString(s.charAt(2))).toString(), 512);
         }

         l = i;
      }

      return sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(l, j, k);
   }

   public void spr_u25CD__u2590_/* $VF was: spr◍▐ */(String s, String s1, int i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2243_/* $VF was: spr≃ */(i) + "%");
   }

   public void spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */(String s, String s1, double d0) {
      String s3 = "" + sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) + 0.0352755905511811 * d0 + "";
      Object[] aobject = new Object[0];
      boolean flag = true;
      String s2 = String.format(s3, aobject);
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, s2 + "cm");
   }

   public sprzmz spr_u2120__u253A_/* $VF was: spr℠┺ */(String s, String s1) {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprzmz a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprzmz.class)) != null
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s1)) {
            return a;
         }
      }

      return null;
   }

   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprzmz a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprzmz.class)) != null) {
            a.spr_u2515__u253B_/* $VF was: spr┕┻ */();
         }
      }
   }

   public double spr_u2023__u253B_/* $VF was: spr‣┻ */(String s, String s1, double d0) {
      if (this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)) {
         String s2 = this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1);
         int i = 0;
         if (s2.indexOf("cm") > 0) {
            s2 = s2.replace("cm", "");
         }

         if (s2.indexOf("in") > 0) {
            s2 = s2.replace("in", "");
            i = 1;
         }

         double d1 = sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s2, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         return i != 0 ? 72.02813067150636 * d1 : 28.348214285714285 * d1;
      } else {
         return d0;
      }
   }
}
