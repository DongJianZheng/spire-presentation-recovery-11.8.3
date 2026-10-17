package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.Presentation;
import com.spire.presentation.RectangleAlignment;
import com.spire.presentation.TriState;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;

public class sprhfr extends sprqwq {
   private sprtmz spr_u203C_;
   public static final sprusca spr_u201D_;
   private static String[] spr_u2031_;

   public void spr_u253B__u253B_/* $VF was: spr┻┻ */(String s, String s1, RectangleAlignment rectanglealignment) {
      if (rectanglealignment.getValue() >= 0) {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spr_u2031_[rectanglealignment.getValue()]);
      } else {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      }
   }

   public sprsyy spr_u2154__u253A_/* $VF was: spr⅔┺ */(Presentation presentation, sprpcz sprpcz, String s) {
      Iterator iterator = sprpcz.iterator();

      while (iterator.hasNext()) {
         spredz a;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((a = (spredz)((sprnyja)iterator.next()).getValue()).spr_u2539__u2018_/* $VF was: spr┹‘ */(), s)) {
            spryfz ax;
            if (presentation.spr_u2547__u2154_/* $VF was: spr╇⅔ */() != null
               && (ax = presentation.spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2509_.get(a.spr_u2504__u21C7_/* $VF was: spr┄⇇ */())) != null
               && ax.spr_u00B6_ instanceof sprwvq) {
               return (sprsyy)((sprwvq)ax.spr_u00B6_).spr_u2532__u253B_/* $VF was: spr┲┻ */("spTree", "http://schemas.microsoft.com/office/drawing/2008/diagram");
            }
            break;
         }
      }

      return null;
   }

   public void spr_u215B__u253A_/* $VF was: spr⅛┺ */() {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprhfr a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null) {
            a.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
         }
      }
   }

   public byte spr_u2046__u253B_/* $VF was: spr⁆┻ */(String s, String s1, byte i) {
      return (byte)(this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? sprlyja.spr_u215F__u2159_/* $VF was: spr⅟⅙ */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1), 515) : i);
   }

   public void spr_u254B__u253A_/* $VF was: spr╋┺ */() throws IllegalAccessException, InstantiationException, InvocationTargetException {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprhfr a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null) {
            a.spr_u254B__u253A_/* $VF was: spr╋┺ */();
         }
      }
   }

   public void spr_u222F__u253B_/* $VF was: spr∯┻ */(sprtmz sprtmz) throws IllegalAccessException {
      this.spr_u203C_ = sprtmz;
   }

   public void spr_u25A2__u253A_/* $VF was: spr▢┺ */(String s) {
      this.spr_u2546__u253B_/* $VF was: spr╆┻ */("id", s);
   }

   public void spr_u257C__u253A_/* $VF was: spr╼┺ */(String s, String s1, long i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2583__u2515_/* $VF was: spr▃┕ */(i));
   }

   public void spr_u2546__u253B_/* $VF was: spr╆┻ */(String s, String s1) {
      sprkyq a = this.spr_u2326__u253B_/* $VF was: spr⌦┻ */();
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, "http://schemas.openxmlformats.org/officeDocument/2006/relationships", s1);
   }

   public void spr_u2103__u253B_/* $VF was: spr℃┻ */(String s, String s1, RectangleAlignment rectanglealignment, RectangleAlignment rectanglealignment1) {
      if (rectanglealignment != rectanglealignment1 && rectanglealignment.getValue() >= 0) {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spr_u2031_[rectanglealignment.getValue()]);
      } else {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      }
   }

   public RectangleAlignment spr_u253E__u253B_/* $VF was: spr┾┻ */(String s, String s1, RectangleAlignment rectanglealignment) {
      if (!this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)) {
         return rectanglealignment;
      }

      String s2 = this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1);
      switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s2)) {
         case 0:
         default:
            return RectangleAlignment.TOP_LEFT;
         case 1:

            return RectangleAlignment.TOP;
         case 2:
            return RectangleAlignment.TOP_RIGHT;
         case 3:
            return RectangleAlignment.LEFT;
         case 4:
            return RectangleAlignment.CENTER;
         case 5:
            return RectangleAlignment.RIGHT;
         case 6:
            return RectangleAlignment.BOTTOM_LEFT;
         case 7:
            return RectangleAlignment.BOTTOM;
         case 8:
            return RectangleAlignment.BOTTOM_RIGHT;
      }
   }

   public static sprmy spr_uFE3B__u253B_/* $VF was: spr︻┻ */(Object[] aobject) {
      sprmy sprmy = new spralq(aobject.length);
      int i = 0;
      int j = aobject.length + i;

      int a;
      for (int l = a = i; l < j; l = a) {
         sprmy.spr_u2545__u00AC_/* $VF was: spr╅¬ */(aobject[a], a++);
      }

      return sprmy;
   }

   public TriState spr_u251D__u253B_/* $VF was: spr┝┻ */(String s, String s1) {
      if (this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)) {
         String s2 = this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1);
         return !"false".equals(s2) && !"0".equals(s2) && !"f".equals(s2) ? TriState.TRUE : TriState.FALSE;
      } else {
         return TriState.NULL;
      }
   }

   public void spr_u2019__u253B_/* $VF was: spr’┻ */(String s, String s1, float f, float f1) {
      int a;
      if ((a = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 100.0F)) == (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f1 * 100.0F)) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2243_/* $VF was: spr≃ */(a));
      }
   }

   public void spr_u2550__u253B_/* $VF was: spr═┻ */(String s, String s1, double d0, double d1) {
      long i;
      double d2;
      if (Double.isNaN(d0)) {
         i = Long.MIN_VALUE;
         d2 = d1;
      } else {
         i = (long)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d0 * 12700.0);
         d2 = d1;
      }

      long j;
      long k;
      if (Double.isNaN(d2)) {
         j = Long.MIN_VALUE;
         k = i;
      } else {
         j = (long)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d1 * 12700.0);
         k = i;
      }

      if (k == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2583__u2515_/* $VF was: spr▃┕ */(i));
      }
   }

   public float spr_u21A1__u253B_/* $VF was: spr↡┻ */(String s, String s1, float f) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1)) / 60000.0F : f;
   }

   public long spr_u2155__u253A_/* $VF was: spr⅕┺ */(String s, String s1, long i) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? sprhjha.spr_u215F__u2159_/* $VF was: spr⅟⅙ */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1), 515) : i;
   }

   public sprhfr spr_u2120__u253A_/* $VF was: spr℠┺ */(String s, String s1) {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprhfr a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s1)) {
            return a;
         }
      }

      return null;
   }

   public sprhfr spr_u2536__u253B_/* $VF was: spr┶┻ */(String[] astring, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      return this.spr_u2031__u253B_/* $VF was: spr‱┻ */(this.spr_u2501__u253B_/* $VF was: spr━┻ */(astring, s1), s, s1);
   }

   public void spr_u3027__u253B_/* $VF was: spr〧┻ */(String s, String s1, int i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2243_/* $VF was: spr≃ */(i));
   }

   public void spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */(String s, String s1, double d0) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2583__u2515_/* $VF was: spr▃┕ */((long)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d0 * 12700.0)));
   }

   public void spr_u3004__u253B_/* $VF was: spr〄┻ */(String s, String s1, TriState tristate) {
      if (tristate == TriState.NULL) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, tristate == TriState.TRUE ? "1" : "0");
      }
   }

   public String spr_u258A__u253B_/* $VF was: spr▊┻ */(String s, String s1, String s2) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1) : s2;
   }

   public static float spr_u3027__u253A_/* $VF was: spr〧┺ */(float f, float f1, float f2) {
      if (f < f1) {
         return f1;
      }

      if (f > f2) {
         f = f2;
      }

      return f;
   }

   public int spr_u251F__u253B_/* $VF was: spr┟┻ */(String s, String s1, int i) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1)) : i;
   }

   public void spr_u2512__u253B_/* $VF was: spr┒┻ */(String s, String s1, long i, long j) {
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2583__u2515_/* $VF was: spr▃┕ */(i));
      }
   }

   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprhfr a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null) {
            a.spr_u2515__u253B_/* $VF was: spr┕┻ */();
         }
      }
   }

   public float spr_u2588__u253B_/* $VF was: spr█┻ */(String s, String s1, float f) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1)) / 100.0F : f;
   }

   public int spr_u2102__u253B_/* $VF was: sprℂ┻ */(sprvqz sprvqz, String s, String s1, String s2) {
      String s3 = s2;
      if (this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)) {
         s3 = this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1);
      }

      return sprvqz.spr_u251A_/* $VF was: spr┚ */(s3);
   }

   public int spr_u2022__u253B_/* $VF was: spr•┻ */(String s, String s1, int i) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? Integer.parseInt(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1), 515) : i;
   }

   public sprhfr(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   public void spr_u2159__u253A_/* $VF was: spr⅙┺ */(String s, String s1, float f) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2243_/* $VF was: spr≃ */((int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 100.0F)));
   }

   public sprkyq spr_u2326__u253B_/* $VF was: spr⌦┻ */() {
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(super.spr_u25D0__u253A_/* $VF was: spr◐┺ */(), sprkyq.class);
   }

   public void spr_u2551__u253B_/* $VF was: spr║┻ */(String s, String s1, long i, long j) {
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprhjha.spr_u215B__u2528_/* $VF was: spr⅛┨ */(i & 4294967295L & 16777215L, sprzvm.spr_u2156__u201C_/* $VF was: spr⅖“ */("x5")));
      }
   }

   public int spr_u2534__u253B_/* $VF was: spr┴┻ */(sprvqz sprvqz, String s, String s1, int i) {
      if (!this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)) {
         return i;
      } else {
         return sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("j]a\\rstU\u007f").equals(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1))
            ? sprvqz.spr_u251A_/* $VF was: spr┚ */("ltGray")
            : sprvqz.spr_u251A_/* $VF was: spr┚ */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1));
      }
   }

   public sprtmz spr_u25A5__u253A_/* $VF was: spr▥┺ */() throws DocumentEditException {
      return this.spr_u203C_;
   }

   public void spr_u2013__u253C_/* $VF was: spr–┼ */(String s, String s1, float f, float f1) {
      int i = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 1000.0F);
      int j = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f1 * 1000.0F);
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2243_/* $VF was: spr≃ */(i));
      }
   }

   public void spr_u00AC__u253B_/* $VF was: spr¬┻ */(String s, String s1) {
      sprhfr[] a;
      int i = (a = this.spr_u2122__u253C_/* $VF was: spr™┼ */(s, s1)).length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         sprhfr axx = a[ax];
         ax++;
         this.spr_u2538__u253B_/* $VF was: spr┸┻ */(axx);
      }
   }

   public void spr_u2555__u253B_/* $VF was: spr╕┻ */(String s, String s1, boolean i, boolean j) {
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, i ? "true" : "false");
      }
   }

   public double spr_u2023__u253B_/* $VF was: spr‣┻ */(String s, String s1, double d0) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? spruwga.spr_u25A9__u06E9__uFEFF__u2014_/* $VF was: spr▩۩﻿— */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1)) / 12700.0 : d0;
   }

   public String spr_u215A__u253A_/* $VF was: spr⅚┺ */(String s) {
      sprkyq a = this.spr_u2326__u253B_/* $VF was: spr⌦┻ */();
      return this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, "http://schemas.openxmlformats.org/officeDocument/2006/relationships");
   }

   public void spr_u2593__u253A_/* $VF was: spr▓┺ */(String s, String s1, int i, int j) {
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2243_/* $VF was: spr≃ */(i));
      }
   }

   public long spr_u252D__u253B_/* $VF was: spr┭┻ */(String s, String s1, long i) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? spruwga.spr_u25A9__u06E9__uFEFF__u2014_/* $VF was: spr▩۩﻿— */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1)) : i;
   }

   public sprhfr[] spr_u2504__u253B_/* $VF was: spr┄┻ */(String[] astring, String s) {
      sprwvn sprwvn = new sprwvn();
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprhfr a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s)) {
            String[] ax = astring;
            int i = astring.length;

            int axx;
            for (int i1 = axx = 0; i1 < i; i1 = ++axx) {
               if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(ax[axx], a.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, a);
                  break;
               }
            }
         }
      }

      List list;
      sprhfr[] asprhfr1 = new sprhfr[(list = sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(sprwvn)).size()];
      boolean flag = true;
      sprhfr[] asprhfr = asprhfr1;

      int k;
      for (int l = k = 0; l < list.size(); l = k) {
         int j1 = k;
         sprhfr sprhfr = (sprhfr)list.get(k);
         k++;
         asprhfr[j1] = sprhfr;
      }

      return asprhfr;
   }

   public long spr_u2579__u253B_/* $VF was: spr╹┻ */(String s, String s1, long i) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? sprhjha.spr_u215F__u2159_/* $VF was: spr⅟⅙ */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1), 515) : i;
   }

   public sprlzia spr_u322E__u20DE__u253A_/* $VF was: spr㈮⃞┺ */(String s, String s1, sprlzia sprlzia) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? spruwga.spr_u2476__u06E9__uFEFF__u2014_/* $VF was: spr⑶۩﻿— */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1)) : sprlzia;
   }

   public void spr_u2585__u253A_/* $VF was: spr▅┺ */(String s, String s1, long i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprhjha.spr_u215B__u2528_/* $VF was: spr⅛┨ */(i & 4294967295L & 16777215L, sprzvm.spr_u2156__u201C_/* $VF was: spr⅖“ */("x5")));
   }

   public void spr_u233C__u253B_/* $VF was: spr⌼┻ */(String s, String s1, TriState tristate) {
      if (tristate == TriState.NULL) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, tristate == TriState.TRUE ? "true" : "false");
      }
   }

   public static int spr_u2582__u253A_/* $VF was: spr▂┺ */(int i, int j, int k) {
      if (i < j) {
         return j;
      }

      if (i > k) {
         i = k;
      }

      return i;
   }

   public void spr_u250C__u253B_/* $VF was: spr┌┻ */(String s, String s1, long i, long j) {
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprhjha.spr_u215B__u2528_/* $VF was: spr⅛┨ */(i, sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("l>")));
      }
   }

      public void spr_u257B__u253A_(java.lang.String arg0, java.lang.String arg1, com.spire.presentation.packages.sprlzia arg2, com.spire.presentation.packages.sprlzia arg3) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprlzia.spr_u215C__u2327__uFEFF__u2014_((com.spire.presentation.packages.sprlzia)(arg2), (com.spire.presentation.packages.sprlzia)(arg3));
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         ((com.spire.presentation.packages.sprhfr)(this)).spr_u2510__u253B_((java.lang.String)(arg0), (java.lang.String)(arg1));
         return;
      }
      java.lang.StringBuilder recoveredValue2 = new java.lang.StringBuilder();
      java.lang.String recoveredValue3 = "{";
      java.lang.StringBuilder recoveredValue4 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(recoveredValue3));
      java.lang.String recoveredValue5 = com.spire.presentation.packages.spruwga.spr_u322D__u20DF__uFE3C__uFEFF__u2014_((com.spire.presentation.packages.sprlzia)(arg2));
      java.lang.String recoveredValue6 = ((java.lang.String)(recoveredValue5)).toUpperCase();
      java.lang.StringBuilder recoveredValue7 = ((java.lang.StringBuilder)(recoveredValue4)).append((java.lang.String)(recoveredValue6));
      java.lang.String recoveredValue8 = "}";
      java.lang.StringBuilder recoveredValue9 = ((java.lang.StringBuilder)(recoveredValue7)).append((java.lang.String)(recoveredValue8));
      java.lang.String recoveredValue10 = ((java.lang.StringBuilder)(recoveredValue9)).toString();
      java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprhfr)(this)).spr_u252E__u253B_((java.lang.String)(arg0), (java.lang.String)(arg1), (java.lang.String)(recoveredValue10));
      return;
   }


   public sprhfr spr_u232D__u253B_/* $VF was: spr⌭┻ */(String s, String s1) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sprhfr a;
      if ((a = this.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1)) == null) {
         a = (sprhfr)this.spr_u2326__u253B_/* $VF was: spr⌦┻ */().createElement(this.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s1), s, s1);
         this.spr_u2554__u253B_/* $VF was: spr╔┻ */(a);
      }

      return a;
   }

   static {
      String[] astring1 = new String[9];
      boolean flag = true;
      astring1[0] = "tl";
      astring1[1] = "t";
      astring1[2] = "tr";
      astring1[3] = "l";
      astring1[4] = "ctr";
      astring1[5] = "r";
      astring1[6] = "bl";
      astring1[7] = "b";
      astring1[8] = "br";
      spr_u2031_ = astring1;
      String[] astring = new String[9];
      boolean flag1 = true;
      astring[0] = "tl";
      astring[1] = "t";
      astring[2] = "tr";
      astring[3] = "l";
      astring[4] = "ctr";
      astring[5] = "r";
      astring[6] = "bl";
      astring[7] = "b";
      astring[8] = "br";
      spr_u201D_ = new sprusca(astring);
   }

   public static sprmy spr_u2531__u253A_/* $VF was: spr┱┺ */(String[] astring) {
      sprmy sprmy = new spralq(astring.length);

      int a;
      for (int j = a = 0; j < astring.length; j = a) {
         sprmy.spr_u2545__u00AC_/* $VF was: spr╅¬ */(astring[a], a++);
      }

      return sprmy;
   }

   public void spr_u3180__u253B_/* $VF was: sprㆀ┻ */(String s, String s1, boolean i, boolean j) {
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, i ? "t" : "f");
      }
   }

   public String spr_u257F__u253B_/* $VF was: spr╿┻ */() {
      return this.spr_u215A__u253A_/* $VF was: spr⅚┺ */("id");
   }

   public void spr_u25D1__u253A_/* $VF was: spr◑┺ */(String s, String s1, String s2, String s3) {
      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s2, s3) && s2 != null) {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, s2);
      } else {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      }
   }

   public sprhfr spr_u21AE__u253B_/* $VF was: spr↮┻ */(String s, String s1, String s2) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      return this.spr_u2031__u253B_/* $VF was: spr‱┻ */(this.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s2), s1, s2);
   }

   public void spr_u00A9__u253C_/* $VF was: spr©┼ */(String s, String s1, int i, int j) {
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprhjha.spr_u215B__u2528_/* $VF was: spr⅛┨ */(i, sprzvm.spr_u2156__u201C_/* $VF was: spr⅖“ */("x7")));
      }
   }

   public void spr_u2592__u253A_/* $VF was: spr▒┺ */(String s, String s1, long i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprhjha.spr_u215B__u2528_/* $VF was: spr⅛┨ */(i, sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("l>")));
   }

   public void spr_u2158__u253A_/* $VF was: spr⅘┺ */(String s, String s1, byte i, byte j) {
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprlyja.spr_u232E__u222D__uFEFF__u2014_/* $VF was: spr⌮∭﻿— */((byte)i, sprzvm.spr_u2156__u201C_/* $VF was: spr⅖“ */("x1")));
      }
   }

   public void spr_u2539__u253B_/* $VF was: spr┹┻ */() {
      sprwvn sprwvn = new sprwvn();
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprkgr a;
         if ((a = (sprkgr)iterator.next()) instanceof sprqwq) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, a);
         }
      }

      Iterator iterator1 = iterator = sprwvn.iterator();

      while (iterator1.hasNext()) {
         sprqwq sprqwq = (sprqwq)iterator.next();
         iterator1 = iterator;
         this.spr_u2538__u253B_/* $VF was: spr┸┻ */(sprqwq);
      }
   }

   public void spr_u2156__u253A_/* $VF was: spr⅖┺ */(String s, String s1, float f, float f1) {
      if (f == f1) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(f));
      }
   }

   public float spr_u25A4__u253A_/* $VF was: spr▤┺ */(String s, String s1, float f) {
      if (this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)) {
         float a;
         float f2;
         return (a = spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1)) / 60000.0F) == -1000.0F ? a : (f2 = a % 360.0F);
      } else {
         return f;
      }
   }

   public void spr_u258D__u253A_/* $VF was: spr▍┺ */(String s, String s1, float f) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2243_/* $VF was: spr≃ */((int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 1000.0F)));
   }

   public static double spr_u2327__u253B_/* $VF was: spr⌧┻ */(double d0, double d1, double d2) {
      if (d0 < d1) {
         return d1;
      }

      if (d0 > d2) {
         d0 = d2;
      }

      return d0;
   }

   public void spr_u215B__u253B_/* $VF was: spr⅛┻ */(String s, String s1, boolean i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, i ? "1" : "0");
   }

   public void spr_u250A__u253B_/* $VF was: spr┊┻ */(String s, String s1, float f) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2243_/* $VF was: spr≃ */((int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 60000.0F)));
   }

   public void spr_u2588__u253A_/* $VF was: spr█┺ */(String s, String s1, boolean i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, i ? "true" : "false");
   }

   public sprhfr spr_u25A1__u253B_/* $VF was: spr□┻ */(String s, String s1) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      String a;
      if (((a = this.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s1)) == null || "".equals(a)) && "http://purl.org/dc/terms/".equals(s1)) {
         a = sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("bWrQtYu");
      }

      sprhfr sprhfr;
      label63: {
         if (a == null || "".equals(a)) {
            String s3 = (String)sprkyq.spr_u2122_.get(s1);
            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s1, sprlbba.spr_u201D_)
               || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s1, "http://schemas.openxmlformats.org/officeDocument/2006/custom-properties")) {
               s3 = "";
            }

            if ("".equals(s3)) {
               a = s3;
               sprhfr = this;
               break label63;
            }

            if (s3 == null) {
               s3 = sprzvm.spr_u2156__u201C_/* $VF was: spr⅖“ */("{Np");
            }

            int i = 0;

            do {
               int j = i;
               String s4 = "";

               for (int k = j; k > 0; k = j /= 10) {
                  s4 = j % 10 + s4;
               }

               StringBuilder stringbuilder = new StringBuilder().insert(0, s3);
               i++;
               a = stringbuilder.append(s4).toString();
            } while (!"".equals(this.spr_u232E__u253B_/* $VF was: spr⌮┻ */(a)));
         }

         sprhfr = this;
      }

      sprhfr sprhfrx = (sprhfr)sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */().createElement(a, s, s1);
      this.spr_u2554__u253B_/* $VF was: spr╔┻ */(sprhfrx);
      sprhfrx.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
      return sprhfrx;
   }

   public sprhfr spr_u2524__u253B_/* $VF was: spr┤┻ */(String s, String s1) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sprhfr sprhfr = (sprhfr)this.spr_u2326__u253B_/* $VF was: spr⌦┻ */().createElement(this.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s1), s, s1);
      this.spr_u2551__u253A_/* $VF was: spr║┺ */(sprhfr);
      sprhfr.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
      return sprhfr;
   }

   public void spr_u2579__u253A_/* $VF was: spr╹┺ */(String s, String s1, boolean i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, i ? "t" : "f");
   }

   public double spr_u222D__u253B_/* $VF was: spr∭┻ */(String s, String s1, double d0) {
      if (this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)) {
         String a;
         int ax;
         return (ax = (a = this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1).toLowerCase()).indexOf(102)) != -1
            ? Integer.parseInt(a.substring(0, 0 + (ax - 1))) / 65536.0F
            : spruwga.spr_u2120__u2530_/* $VF was: spr℠┰ */(a);
      } else {
         return d0;
      }
   }

   public void spr_u250B__u253B_/* $VF was: spr┋┻ */(String s, String s1, double d0, double d1) {
      if (d0 == d1) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u250F__u06E9__uFEFF__u2014_/* $VF was: spr┏۩﻿— */(d0));
      }
   }

   public sprhfr[] spr_u2122__u253C_/* $VF was: spr™┼ */(String s, String s1) {
      sprwvn sprwvn = new sprwvn();
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprhfr a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s1)) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, a);
         }
      }

      List list;
      sprhfr[] asprhfr1 = new sprhfr[(list = sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(sprwvn)).size()];
      boolean flag = true;
      sprhfr[] asprhfr = asprhfr1;

      int i;
      for (int j = i = 0; j < list.size(); j = i) {
         int k = i;
         sprhfr sprhfr = (sprhfr)list.get(i);
         i++;
         asprhfr[k] = sprhfr;
      }

      return asprhfr;
   }

   public void spr_u25CD__u253B_/* $VF was: spr◍┻ */(sprvqz sprvqz, String s, String s1, int i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprvqz.spr_u2534_/* $VF was: spr┴ */(i));
   }

   public void spr_u2583__u253B_/* $VF was: spr▃┻ */(String s, String s1, int i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprhjha.spr_u215B__u2528_/* $VF was: spr⅛┨ */(i, sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("l2")));
   }

   public void spr_u2508__u253B_/* $VF was: spr┈┻ */(String s, String s1, byte i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprlyja.spr_u232E__u222D__uFEFF__u2014_/* $VF was: spr⌮∭﻿— */((byte)i, sprzvm.spr_u2156__u201C_/* $VF was: spr⅖“ */("x1")));
   }

   public void spr_u257A__u253B_/* $VF was: spr╺┻ */(String s, String s1, float f, float f1) {
      int i = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 60000.0F);
      int j = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f1 * 60000.0F);
      if (i == j && Float.isNaN(f1) == Float.isNaN(f)) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2243_/* $VF was: spr≃ */(i));
      }
   }

   public boolean spr_u253F__u2516_/* $VF was: spr┿┖ */() {
      return this.spr_u00AE__u253C_/* $VF was: spr®┼ */("hidden", "", false);
   }

   public boolean spr_u00AE__u253C_/* $VF was: spr®┼ */(String s, String s1, boolean i) {
      if (this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)) {
         String s2 = this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1);
         return !"false".equals(s2) && !"0".equals(s2) && !"f".equals(s2) && !sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("@").equals(s2);
      } else {
         return (boolean)i;
      }
   }

   public void spr_u2026__u253C_/* $VF was: spr…┼ */(String s, String s1, sprlzia sprlzia) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, "{" + spruwga.spr_u322D__u20DF__uFE3C__uFEFF__u2014_/* $VF was: spr㈭⃟︼﻿— */(sprlzia).toUpperCase() + "}");
   }

   public void spr_u251E__u253B_/* $VF was: spr┞┻ */(sprvqz sprvqz, String s, String s1, int i, int j) {
      if (i != j && i >= sprvqz.spr_u224B__u2339_/* $VF was: spr≋⌹ */() && i <= sprvqz.spr_u2503__u2339_/* $VF was: spr┃⌹ */()) {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprvqz.spr_u2534_/* $VF was: spr┴ */(i));
      } else {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      }
   }

   public sprhfr spr_u2031__u253B_/* $VF was: spr‱┻ */(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sprhfr sprhfrx = (sprhfr)this.spr_u2326__u253B_/* $VF was: spr⌦┻ */()
         .createElement(this.spr_u2326__u253B_/* $VF was: spr⌦┻ */().spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s1), s, s1);
      if (sprhfr != null) {
         sprhfrx = sprhfrx;
         this.spr_u2542__u253B_/* $VF was: spr╂┻ */(sprhfrx, sprhfr);
      } else {
         this.spr_u2554__u253B_/* $VF was: spr╔┻ */(sprhfrx);
         sprhfrx = sprhfrx;
      }

      sprhfrx.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
      return sprhfrx;
   }

   public void spr_u2157__u253B_/* $VF was: spr⅗┻ */() throws IllegalAccessException, InstantiationException, InvocationTargetException {
   }

   public float spr_u2511__u253B_/* $VF was: spr┑┻ */(String s, String s1, float f) {
      if (this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)) {
         String a;
         return (a = this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1)) != null && a.endsWith("%")
            ? (float)spruwga.spr_u2120__u2530_/* $VF was: spr℠┰ */(a.substring(0, 0 + (a.length() - 1)))
            : spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(a) / 1000.0F;
      } else {
         return f;
      }
   }

   public void spr_u250F__u253B_/* $VF was: spr┏┻ */(String s, String s1, String s2) {
      if (s2 != null) {
         super.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, s2);
      } else {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      }
   }

   public float spr_u258E__u253A_/* $VF was: spr▎┺ */(String s, String s1, float f) {
      if (this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)) {
         String a;
         int ax;
         return (ax = (a = this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1).toLowerCase()).indexOf(102)) != -1
            ? Integer.parseInt(a.substring(0, 0 + (ax - 1))) / 65536.0F
            : (float)spruwga.spr_u2120__u2530_/* $VF was: spr℠┰ */(a);
      } else {
         return f;
      }
   }

   public void spr_u258B__u253A_/* $VF was: spr▋┺ */(String s, String s1, boolean i, boolean j) {
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, i ? "1" : "0");
      }
   }

   public sprhfr spr_u2501__u253B_/* $VF was: spr━┻ */(String[] astring, String s) {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprhfr a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null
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

   public void spr_u322C__u20DD__u253B_/* $VF was: spr㈬⃝┻ */(String[] astring, String s) {
      String[] a = astring;
      int i = astring.length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         String s1 = a[ax];
         ax++;
         this.spr_u00AC__u253B_/* $VF was: spr¬┻ */(s1, s);
      }
   }
}
