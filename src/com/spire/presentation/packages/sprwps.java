package com.spire.presentation.packages;

import com.spire.presentation.RectangleAlignment;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprwps extends sprqwq {
   private static String[] spr_u201D_;
   private static final sprusca spr_u2031_;

   public void spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */(String s, String s1, double d0) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2583__u2515_/* $VF was: spr▃┕ */((long)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d0 * 12700.0)));
   }

   public void spr_u250A__u253B_/* $VF was: spr┊┻ */(String s, String s1, float f) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2243_/* $VF was: spr≃ */((int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 60000.0F)));
   }

   public sprtwx spr_u251D__u253B_/* $VF was: spr┝┻ */(String s, String s1) {
      if (this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)) {
         String s2 = this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1);
         return !"false".equals(s2) && !"0".equals(s2) && !"f".equals(s2) ? sprtwx.spr_u2026_ : sprtwx.spr_u2020_;
      } else {
         return sprtwx.spr_u2018_;
      }
   }

   public void spr_u257A__u253B_/* $VF was: spr╺┻ */(String s, String s1, float f, float f1) {
      int i = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 60000.0F);
      int j = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f1 * 60000.0F);
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2243_/* $VF was: spr≃ */(i));
      }
   }

   public void spr_u258D__u253A_/* $VF was: spr▍┺ */(String s, String s1, float f) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2243_/* $VF was: spr≃ */((int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 1000.0F)));
   }

   public void spr_u3027__u253B_/* $VF was: spr〧┻ */(String s, String s1, int i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2243_/* $VF was: spr≃ */(i));
   }

   public float spr_u2588__u253B_/* $VF was: spr█┻ */(String s, String s1, float f) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1)) / 100.0F : f;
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

   public void spr_u2158__u253A_/* $VF was: spr⅘┺ */(String s, String s1, byte i, byte j) {
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprlyja.spr_u232E__u222D__uFEFF__u2014_/* $VF was: spr⌮∭﻿— */((byte)i, sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0015")));
      }
   }

   public sprwps[] spr_u2504__u253B_/* $VF was: spr┄┻ */(String[] astring, String s) {
      sprvrx sprvrx = new sprvrx();
      Iterator iterator = this.spr_u25CF__u253A_/* $VF was: spr●┺ */().iterator();

      while (iterator.hasNext()) {
         sprwps a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprwps.class)) != null
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s)) {
            String[] ax = astring;
            int i = astring.length;

            int axx;
            for (int k = axx = 0; k < i; k = ++axx) {
               if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(ax[axx], a.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  sprvrx.add(a);
                  break;
               }
            }
         }
      }

      sprwps[] asprwps = new sprwps[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprwps[])sprvrx.toArray(asprwps);
   }

   public int spr_u251F__u253B_/* $VF was: spr┟┻ */(String s, String s1, int i) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1)) : i;
   }

   public void spr_u00A9__u2556_/* $VF was: spr©╖ */(String s, String s1, byte i) {
      if (i >= 0) {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spr_u201D_[i]);
      } else {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      }
   }

   public void spr_u215B__u253B_/* $VF was: spr⅛┻ */(String s, String s1, boolean i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, i ? "1" : "0");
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
      spr_u201D_ = astring1;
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
      spr_u2031_ = new sprusca(astring);
   }

   public sprwps(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   public void spr_u258B__u253A_/* $VF was: spr▋┺ */(String s, String s1, boolean i, boolean j) {
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, i ? "1" : "0");
      }
   }

   public void spr_u2555__u253B_/* $VF was: spr╕┻ */(String s, String s1, boolean i, boolean j) {
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, i ? "true" : "false");
      }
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

   public void spr_u203B__u2556_/* $VF was: spr※╖ */(String s, String s1, byte i, byte j) {
      if (i != j && i >= 0) {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spr_u201D_[i]);
      } else {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      }
   }

   public void spr_u3028__u2557_/* $VF was: spr〨╗ */(String s, String s1, sprtwx sprtwx) {
      if (sprtwx == sprtwx.spr_u2018_) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprtwx == sprtwx.spr_u2026_ ? "true" : "false");
      }
   }

   public void spr_u251E__u253B_/* $VF was: spr┞┻ */(sprvqz sprvqz, String s, String s1, int i, int j) {
      if (i != j && i >= sprvqz.spr_u224B__u2339_/* $VF was: spr≋⌹ */() && i <= sprvqz.spr_u2503__u2339_/* $VF was: spr┃⌹ */()) {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprvqz.spr_u2534_/* $VF was: spr┴ */(i));
      } else {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      }
   }

   public sprwps[] spr_u2122__u253C_/* $VF was: spr™┼ */(String s, String s1) {
      sprvrx sprvrx = new sprvrx();
      Iterator iterator = this.spr_u25CF__u253A_/* $VF was: spr●┺ */().iterator();

      while (iterator.hasNext()) {
         sprwps a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprwps.class)) != null
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s1)) {
            sprvrx.add(a);
         }
      }

      sprwps[] asprwps = new sprwps[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprwps[])sprvrx.toArray(asprwps);
   }

   public sprlzia spr_u322E__u20DE__u253A_/* $VF was: spr㈮⃞┺ */(String s, String s1, sprlzia sprlzia) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? spruwga.spr_u2476__u06E9__uFEFF__u2014_/* $VF was: spr⑶۩﻿— */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1)) : sprlzia;
   }

   public void spr_u2585__u253A_/* $VF was: spr▅┺ */(String s, String s1, long i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprhjha.spr_u215B__u2528_/* $VF was: spr⅛┨ */(i & 4294967295L & 16777215L, sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("u5")));
   }

   public sprwps spr_u232D__u253B_/* $VF was: spr⌭┻ */(String s, String s1) {
      sprwps a;
      if ((a = this.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1)) == null) {
         a = (sprwps)this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().createElement(this.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s1), s, s1);
         this.spr_u2554__u253B_/* $VF was: spr╔┻ */(a);
      }

      return a;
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

   public void spr_u3180__u253B_/* $VF was: sprㆀ┻ */(String s, String s1, boolean i, boolean j) {
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, i ? "t" : "f");
      }
   }

   public void spr_u25CD__u253B_/* $VF was: spr◍┻ */(sprvqz sprvqz, String s, String s1, int i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprvqz.spr_u2534_/* $VF was: spr┴ */(i));
   }

   public void spr_u2157__u253B_/* $VF was: spr⅗┻ */() {
   }

   public long spr_u2579__u253B_/* $VF was: spr╹┻ */(String s, String s1, long i) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? sprhjha.spr_u215F__u2159_/* $VF was: spr⅟⅙ */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1), 515) : i;
   }

   public void spr_u257C__u253A_/* $VF was: spr╼┺ */(String s, String s1, long i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2583__u2515_/* $VF was: spr▃┕ */(i));
   }

   public void spr_u2512__u253B_/* $VF was: spr┒┻ */(String s, String s1, long i, long j) {
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2583__u2515_/* $VF was: spr▃┕ */(i));
      }
   }

   public void spr_u250C__u253B_/* $VF was: spr┌┻ */(String s, String s1, long i, long j) {
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprhjha.spr_u215B__u2528_/* $VF was: spr⅛┨ */(i, sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u001f")));
      }
   }

   public double spr_u2023__u253B_/* $VF was: spr‣┻ */(String s, String s1, double d0) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? spruwga.spr_u25A9__u06E9__uFEFF__u2014_/* $VF was: spr▩۩﻿— */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1)) / 12700.0 : d0;
   }

   public void spr_u2551__u253B_/* $VF was: spr║┻ */(String s, String s1, long i, long j) {
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprhjha.spr_u215B__u2528_/* $VF was: spr⅛┨ */(i & 4294967295L & 16777215L, sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("u5")));
      }
   }

   public void spr_u2156__u253A_/* $VF was: spr⅖┺ */(String s, String s1, float f, float f1) {
      if (f == f1) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(f));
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

   public String spr_u258A__u253B_/* $VF was: spr▊┻ */(String s, String s1, String s2) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1) : s2;
   }

   public sprwps spr_u25A1__u253B_/* $VF was: spr□┻ */(String s, String s1) {
      String a;
      sprwps sprwps;
      label43: {
         if ((a = this.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s1)) == null || "".equals(a)) {
            String s3 = null;
            String[] astring1 = new String[1];
            boolean flag = true;
            astring1[0] = s3;
            String[] astring = astring1;
            spreys.spr_u203C_.spr_u257B__u00AC_/* $VF was: spr╻¬ */(s1, astring);
            s3 = astring[0];
            if ("".equals(s3)) {
               a = s3;
               sprwps = this;
               break label43;
            }

            if (s3 == null) {
               s3 = sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("_eT");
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

         sprwps = this;
      }

      sprwps sprwpsx = (sprwps)sprwps.spr_u25D0__u253A_/* $VF was: spr◐┺ */().createElement(a, s, s1);
      this.spr_u2554__u253B_/* $VF was: spr╔┻ */(sprwpsx);
      sprwpsx.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
      return sprwpsx;
   }

   public void spr_u2508__u253B_/* $VF was: spr┈┻ */(String s, String s1, byte i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprlyja.spr_u232E__u222D__uFEFF__u2014_/* $VF was: spr⌮∭﻿— */((byte)i, sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("u1")));
   }

   public long spr_u252D__u253B_/* $VF was: spr┭┻ */(String s, String s1, long i) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? spruwga.spr_u25A9__u06E9__uFEFF__u2014_/* $VF was: spr▩۩﻿— */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1)) : i;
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

   public void spr_u2592__u253A_/* $VF was: spr▒┺ */(String s, String s1, long i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprhjha.spr_u215B__u2528_/* $VF was: spr⅛┨ */(i, sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u001f")));
   }

   public void spr_u2539__u253B_/* $VF was: spr┹┻ */() {
      sprwvn sprwvn = new sprwvn();
      Iterator iterator = this.spr_u25CF__u253A_/* $VF was: spr●┺ */().iterator();

      while (iterator.hasNext()) {
         sprkgr a;
         if ((a = (sprkgr)iterator.next()) instanceof sprqwq) {
            sprwvn.add(a);
         }
      }

      Iterator iterator1 = iterator = sprwvn.iterator();

      while (iterator1.hasNext()) {
         sprkgr sprkgr = (sprkgr)iterator.next();
         iterator1 = iterator;
         this.spr_u2538__u253B_/* $VF was: spr┸┻ */(sprkgr);
      }
   }

   public sprwps spr_u21AE__u253B_/* $VF was: spr↮┻ */(String s, String s1, String s2) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      return this.spr_u2031__u2556_/* $VF was: spr‱╖ */(this.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s2), s1, s2);
   }

      public void spr_u257B__u253A_(java.lang.String arg0, java.lang.String arg1, com.spire.presentation.packages.sprlzia arg2, com.spire.presentation.packages.sprlzia arg3) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprlzia.spr_u215C__u2327__uFEFF__u2014_((com.spire.presentation.packages.sprlzia)(arg2), (com.spire.presentation.packages.sprlzia)(arg3));
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         ((com.spire.presentation.packages.sprwps)(this)).spr_u2510__u253B_((java.lang.String)(arg0), (java.lang.String)(arg1));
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
      java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprwps)(this)).spr_u252E__u253B_((java.lang.String)(arg0), (java.lang.String)(arg1), (java.lang.String)(recoveredValue10));
      return;
   }


   public float spr_u25A4__u253A_/* $VF was: spr▤┺ */(String s, String s1, float f) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1)) / 60000.0F : f;
   }

   public RectangleAlignment spr_u253E__u253B_/* $VF was: spr┾┻ */(String s, String s1, RectangleAlignment rectanglealignment) {
      if (!this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)) {
         return rectanglealignment;
      }

      String s2 = this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1);
      switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s2)) {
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

   public void spr_u2593__u253A_/* $VF was: spr▓┺ */(String s, String s1, int i, int j) {
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2243_/* $VF was: spr≃ */(i));
      }
   }

   public int spr_u2534__u253B_/* $VF was: spr┴┻ */(sprvqz sprvqz, String s, String s1, int i) {
      return !this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? i : sprvqz.spr_u251A_/* $VF was: spr┚ */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1));
   }

   public void spr_u2159__u253A_/* $VF was: spr⅙┺ */(String s, String s1, float f) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2243_/* $VF was: spr≃ */((int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 100.0F)));
   }

   public sprwps spr_u2524__u253B_/* $VF was: spr┤┻ */(String s, String s1) {
      sprwps sprwps = (sprwps)this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().createElement(this.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s1), s, s1);
      this.spr_u2551__u253A_/* $VF was: spr║┺ */(sprwps);
      sprwps.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
      return sprwps;
   }

   public float spr_u2511__u253B_/* $VF was: spr┑┻ */(String s, String s1, float f) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1)) / 1000.0F : f;
   }

   public void spr_u2583__u253B_/* $VF was: spr▃┻ */(String s, String s1, int i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprmija.spr_u2506__u21C7__uFEFF__u2014_/* $VF was: spr┆⇇﻿— */(i, sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("u7")));
   }

   public int spr_u2022__u253B_/* $VF was: spr•┻ */(String s, String s1, int i) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? Integer.parseInt(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1), 515) : i;
   }

   public spreys spr_u25D0__u253A_/* $VF was: spr◐┺ */() {
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(super.spr_u25D0__u253A_/* $VF was: spr◐┺ */(), spreys.class);
   }

   public void spr_u2550__u253B_/* $VF was: spr═┻ */(String s, String s1, double d0, double d1) {
      long a;
      if ((a = (long)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d0 * 12700.0)) == (long)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d1 * 12700.0)) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2583__u2515_/* $VF was: spr▃┕ */(a));
      }
   }

   public void spr_u2588__u253A_/* $VF was: spr█┺ */(String s, String s1, boolean i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, i ? "true" : "false");
   }

   public void spr_u2019__u253B_/* $VF was: spr’┻ */(String s, String s1, float f, float f1) {
      int a;
      if ((a = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 100.0F)) == (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f1 * 100.0F)) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, spruwga.spr_u2243_/* $VF was: spr≃ */(a));
      }
   }

   public sprwps spr_u2501__u253B_/* $VF was: spr━┻ */(String[] astring, String s) {
      Iterator iterator = this.spr_u25CF__u253A_/* $VF was: spr●┺ */().iterator();

      while (iterator.hasNext()) {
         sprwps a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprwps.class)) != null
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

   public void spr_u25D1__u253A_/* $VF was: spr◑┺ */(String s, String s1, String s2, String s3) {
      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s2, s3) && s2 != null) {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, s2);
      } else {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      }
   }

   public boolean spr_u00AE__u253C_/* $VF was: spr®┼ */(String s, String s1, boolean i) {
      if (this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)) {
         String s2 = this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1);
         return !"false".equals(s2) && !"0".equals(s2) && !"f".equals(s2) && !sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("a").equals(s2);
      } else {
         return (boolean)i;
      }
   }

   public sprwps spr_u2536__u253B_/* $VF was: spr┶┻ */(String[] astring, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      return this.spr_u2031__u2556_/* $VF was: spr‱╖ */(this.spr_u2501__u253B_/* $VF was: spr━┻ */(astring, s1), s, s1);
   }

   public void spr_u257A__u2556_/* $VF was: spr╺╖ */(String s, String s1, sprtwx sprtwx) {
      if (sprtwx == sprtwx.spr_u2018_) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprtwx == sprtwx.spr_u2026_ ? "1" : "0");
      }
   }

   public int spr_u2102__u253B_/* $VF was: sprℂ┻ */(sprvqz sprvqz, String s, String s1, String s2) {
      String s3 = s2;
      if (this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1)) {
         s3 = this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1);
      }

      return sprvqz.spr_u251A_/* $VF was: spr┚ */(s3);
   }

   public sprwps spr_u2031__u2556_/* $VF was: spr‱╖ */(sprwps sprwps, String s, String s1) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sprwps sprwpsx = (sprwps)this.spr_u25D0__u253A_/* $VF was: spr◐┺ */()
         .createElement(this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s1), s, s1);
      sprwps sprwpsx__local589_14 = sprwpsx;
      if (sprwps != null) {
         this.spr_u2542__u253B_/* $VF was: spr╂┻ */(sprwpsx__local589_14, sprwps);
      } else {
         this.spr_u2554__u253B_/* $VF was: spr╔┻ */(sprwpsx__local589_14);
      }

      sprwpsx__local589_14.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
      return sprwpsx__local589_14;
   }

   public void spr_u00AC__u253B_/* $VF was: spr¬┻ */(String s, String s1) {
      sprwps[] a;
      int i = (a = this.spr_u2122__u253C_/* $VF was: spr™┼ */(s, s1)).length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         sprwps axx = a[ax];
         ax++;
         this.spr_u2538__u253B_/* $VF was: spr┸┻ */(axx);
      }
   }

   public long spr_u2155__u253A_/* $VF was: spr⅕┺ */(String s, String s1, long i) {
      return this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? sprhjha.spr_u215F__u2159_/* $VF was: spr⅟⅙ */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1), 515) : i;
   }

   public sprwps spr_u2120__u253A_/* $VF was: spr℠┺ */(String s, String s1) {
      Iterator iterator = this.spr_u25CF__u253A_/* $VF was: spr●┺ */().iterator();

      while (iterator.hasNext()) {
         sprwps a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprwps.class)) != null
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s1)) {
            return a;
         }
      }

      return null;
   }

   public byte spr_u2046__u253B_/* $VF was: spr⁆┻ */(String s, String s1, byte i) {
      return (byte)(this.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */(s, s1) ? sprlyja.spr_u215F__u2159_/* $VF was: spr⅟⅙ */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1), 515) : i);
   }

   public void spr_u2579__u253A_/* $VF was: spr╹┺ */(String s, String s1, boolean i) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, i ? "t" : "f");
   }

   public void spr_u250F__u253B_/* $VF was: spr┏┻ */(String s, String s1, String s2) {
      if (s2 != null) {
         super.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, s2);
      } else {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      }
   }

   public void spr_u2026__u253C_/* $VF was: spr…┼ */(String s, String s1, sprlzia sprlzia) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, "{" + spruwga.spr_u322D__u20DF__uFE3C__uFEFF__u2014_/* $VF was: spr㈭⃟︼﻿— */(sprlzia).toUpperCase() + "}");
   }

   public void spr_u00A9__u253C_/* $VF was: spr©┼ */(String s, String s1, int i, int j) {
      if (i == j) {
         this.spr_u2510__u253B_/* $VF was: spr┐┻ */(s, s1);
      } else {
         this.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, sprmija.spr_u2506__u21C7__uFEFF__u2014_/* $VF was: spr┆⇇﻿— */(i, sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("u7")));
      }
   }
}
