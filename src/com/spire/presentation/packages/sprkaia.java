package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcqha;
import com.spire.presentation.packages.sprcta;
import com.spire.presentation.packages.sprdjy;
import com.spire.presentation.packages.sprdyha;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfqha;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprhjha;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprlyja;
import com.spire.presentation.packages.sprmbka;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrdia;
import com.spire.presentation.packages.sprskea;
import com.spire.presentation.packages.sprtlia;
import com.spire.presentation.packages.sprtuha;
import com.spire.presentation.packages.sprvfia;
import com.spire.presentation.packages.sprvfja;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprvwha;
import com.spire.presentation.packages.spryjha;
public final class sprkaia extends sprvwha implements Comparable<sprkaia> {
   private byte[] spr_u203C_;
   public static final int spr_u201D_ = 68;
   public static final int spr_u2031_ = 8;

   @Override
   public boolean spr_u2509__u222C__uFEFF__u2014_/* $VF was: spr┉∬﻿— */(sprvfia sprvfia) {
      return sprvfia == spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprkaia.class) ? true : sprvfia == spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprcqha.class);
   }

   @Override
   public String spr_u2540_/* $VF was: spr╀ */() {
      sprghha sprghhax;
      sprghha sprghhax__local16_15 = sprghhax = new sprghha();
      long i = this.spr_u2507__u222C__uFEFF__u2014_/* $VF was: spr┇∬﻿— */();
      sprvfja sprvfja = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */();
      String s = sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\t*\t`\u0014f");
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(i);
      sprghhax__local16_15.spr_u250F__u21C7__uFEFF__u2014_/* $VF was: spr┏⇇﻿— */(sprvfja, s, aobject);
      byte b0 = 0;

      for (byte b1 = b0; spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b1, 6) < spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2511__u222C__uFEFF__u2014_/* $VF was: spr┑∬﻿— */(), 6); b1 = ++b0) {
         sprvfja = sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */();
         s = sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("pWmQ");
         aobject = new Object[1];
         flag = true;
         aobject[0] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2594__u222B__uFEFF__u2014_/* $VF was: spr▔∫﻿— */(b0));
         sprghhax__local16_15.spr_u250F__u21C7__uFEFF__u2014_/* $VF was: spr┏⇇﻿— */(sprvfja, s, aobject);
      }

      return sprghhax__local16_15.toString();
   }

   @Override
   public boolean equals(Object object) {
      return this.spr_u2530__u222C__uFEFF__u2014_/* $VF was: spr┰∬﻿— */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprkaia.class));
   }

   @Override
   public int hashCode() {
      return this.spr_u2540_/* $VF was: spr╀ */().hashCode();
   }

   public sprkaia(String s) {
      if (s == null) {
         throw new sprkyja(sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u007f@wbtVv"));
      }

      this.spr_u203C_ = spr_u25A6__u222B__uFEFF__u2014_/* $VF was: spr▦∫﻿— */(s);
   }

   public sprkaia spr_u2584__u222C__uFEFF__u2014_/* $VF was: spr▄∬﻿— */() {
      if (sprraia.spr_u2521__u21C6__uFEFF__u2014_/* $VF was: spr┡⇆﻿— */(this.spr_u2540_/* $VF was: spr╀ */(), sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\u0001l\u0001h\u0001o\u001d"))
         && spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u203C_[1], 6) >= 4) {
         byte[] abyte1 = new byte[24];
         boolean flag = true;
         byte[] abyte = abyte1;
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, abyte.length);
         abyte[1] = 4;
         return new sprkaia(abyte, 0);
      } else {
         return null;
      }
   }

   public boolean spr_u322E__u20DE__u222B__uFEFF__u2014_/* $VF was: spr㈮⃞∫﻿— */(sprkaia sprkaia) {
      sprkaia sprkaiax;
      return (sprkaiax = this.spr_u2584__u222C__uFEFF__u2014_/* $VF was: spr▄∬﻿— */()) == null
         ? false
         : sprkaiax.spr_u2530__u222C__uFEFF__u2014_/* $VF was: spr┰∬﻿— */(sprkaia.spr_u2584__u222C__uFEFF__u2014_/* $VF was: spr▄∬﻿— */());
   }

   public boolean spr_u2530__u222C__uFEFF__u2014_/* $VF was: spr┰∬﻿— */(sprkaia sprkaia) {
      return sprkaia == null ? false : sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprkaia.spr_u2540_/* $VF was: spr╀ */(), this.spr_u2540_/* $VF was: spr╀ */());
   }

   @Override
   public String toString() {
      return this.spr_u2540_/* $VF was: spr╀ */();
   }

   public void spr_u00B6__u222C__uFEFF__u2014_/* $VF was: spr¶∬﻿— */(byte[] abyte, int i) {
      if (abyte == null) {
         throw new sprkyja(sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("FrJzVbbtVv"));
      }

      if (i >= 0 && i <= abyte.length - this.spr_u203C_.length) {
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, this.spr_u203C_.length);
      } else {
         throw new sprquha("offset");
      }
   }

   @Override
   public sprvwha spr_u222F__u222D__uFEFF__u2014_/* $VF was: spr∯∭﻿— */(sprvfia sprvfia) {
      if (sprvfia == spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprkaia.class)) {
         return this;
      }

      if (sprvfia == spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprcqha.class)) {
         sprtuha sprtuha;
         if ((sprtuha = com.spire.presentation.packages.sprtuha.spr_u3020__u222B__uFEFF__u2014_/* $VF was: spr〠∫﻿— */(this.spr_u2540_/* $VF was: spr╀ */())) != null && sprtuha.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() != null) {
            return new sprcqha(sprtuha.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
         } else {
            throw new sprdyha(
               new StringBuilder()
                  .insert(0, sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("NJzFwA;Pt\u0004vEk\u0004Hm_\u001e;"))
                  .append(this.spr_u2540_/* $VF was: spr╀ */())
                  .toString()
            );
         }
      } else {
         throw new sprquha(sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("y3G3C*B}X$\\8\u0002"), sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("PzV|AopbT~"));
      }
   }

   public String spr_u2557__u222C__uFEFF__u2014_/* $VF was: spr╗∬﻿— */() {
      String s;
      sprtuha sprtuha;
      return (sprtuha = com.spire.presentation.packages.sprtuha.spr_u3020__u222B__uFEFF__u2014_/* $VF was: spr〠∫﻿— */(s = this.spr_u2540_/* $VF was: spr╀ */())) != null && sprtuha.spr_u2557__u222C__uFEFF__u2014_/* $VF was: spr╗∬﻿— */() != null
         ? sprtuha.spr_u2557__u222C__uFEFF__u2014_/* $VF was: spr╗∬﻿— */()
         : s;
   }

   public int spr_u2546__u222C__uFEFF__u2014_/* $VF was: spr╆∬﻿— */() {
      return this.spr_u203C_.length;
   }

   public boolean spr_u250F__u222C__uFEFF__u2014_/* $VF was: spr┏∬﻿— */() {
      return this.spr_u2584__u222C__uFEFF__u2014_/* $VF was: spr▄∬﻿— */() != null;
   }

   public static sprkaia spr_u232B__u222C__uFEFF__u2014_/* $VF was: spr⌫∬﻿— */(String s, int[] aint) {
      if (s.length() - aint[0] < 2) {
         throw new sprquha(sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("muRzHr@;w_`W\u0004hPiMuC5"), sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */(".H9@\u001bC/A"));
      }

      String s2 = sprraia.spr_u251E__u222B__uFEFF__u2014_/* $VF was: spr┞∫﻿— */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, aint[0], 2));
      String s1;
      int i;
      if (sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("w6").equals(s2)) {
         int j;
         char c0;
         char c1 = c0 = sprmbka.spr_u2584__u252A_/* $VF was: spr▄┪ */(s.charAt(j = aint[0]));

         while (c1 == 'S' || c0 == '-' || c0 == 'X' || c0 >= '0' && c0 <= '9' || c0 >= 'A' && c0 <= 'F') {
            c1 = c0 = sprmbka.spr_u2584__u252A_/* $VF was: spr▄┪ */(s.charAt(++j));
         }

         s1 = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, aint[0], j - aint[0]);
         i = j - aint[0];
      } else {
         s1 = s2;
         i = 2;
      }

      sprkaia sprkaia = new sprkaia(s1);
      aint[0] += i;
      return sprkaia;
   }

   public boolean spr_u2046__u222D__uFEFF__u2014_/* $VF was: spr⁆∭﻿— */(sprfqha sprfqha) {
      sprtuha sprtuha;
      if ((sprtuha = com.spire.presentation.packages.sprtuha.spr_u2588__u222C__uFEFF__u2014_/* $VF was: spr█∬﻿— */(sprfqha)) == null) {
         return false;
      }

      String s = this.spr_u2540_/* $VF was: spr╀ */();
      return sprtuha.spr_u2586__u222C__uFEFF__u2014_/* $VF was: spr▆∬﻿— */()
         ? sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, sprtuha.spr_u2339__u2543_/* $VF was: spr⌹╃ */())
         : sprraia.spr_u2476__u222B__uFEFF__u2014_/* $VF was: spr⑶∫﻿— */(s, sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\u0001l\u0001h\u0001o\u001d"), (short)5)
            && sprraia.spr_u25A8__u21C6__uFEFF__u2014_/* $VF was: spr▨⇆﻿— */(s, "-" + sprtuha.spr_u21A0__u222D__uFEFF__u2014_/* $VF was: spr↠∭﻿— */(), (short)5);
   }

   public sprkaia(sprfqha sprfqha, sprkaia sprkaia) {
      sprtuha sprtuha;
      if ((sprtuha = com.spire.presentation.packages.sprtuha.spr_u2588__u222C__uFEFF__u2014_/* $VF was: spr█∬﻿— */(sprfqha)) == null) {
         throw new sprquha(
            new StringBuilder().insert(0, sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("quEyH~\u0004oK;GtJmAiP;wR`;PbT~\u001e;")).append(sprfqha).toString()
         );
      }

      if (sprtuha.spr_u2586__u222C__uFEFF__u2014_/* $VF was: spr▆∬﻿— */()) {
         this.spr_u203C_ = spr_u25A6__u222B__uFEFF__u2014_/* $VF was: spr▦∫﻿— */(sprtuha.spr_u2339__u2543_/* $VF was: spr⌹╃ */());
      } else {
         if (sprkaia == null) {
            throw new sprkyja(sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("H2A<E3\u007f4H"));
         }

         this.spr_u203C_ = spr_u25A6__u222B__uFEFF__u2014_/* $VF was: spr▦∫﻿— */(
            new StringBuilder().insert(0, sprkaia.spr_u2540_/* $VF was: spr╀ */()).append("-").append(sprtuha.spr_u21A0__u222D__uFEFF__u2014_/* $VF was: spr↠∭﻿— */()).toString()
         );
      }
   }

   public sprkaia(byte[] abyte, int i) {
      if (abyte == null) {
         throw new sprkyja(sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("?E3M/U\u001bC/A"));
      }

      if (i >= 0 && i <= abyte.length - 2) {
         this.spr_u2595__u222C__uFEFF__u2014_/* $VF was: spr▕∬﻿— */(abyte, abyte.length - i);
      } else {
         throw new sprquha("offset");
      }
   }

      public static boolean spr_u201D__u222C__uFEFF__u2014_(com.spire.presentation.packages.sprkaia arg0, com.spire.presentation.packages.sprkaia arg1) {
      if (!(arg0 != null)) {
         if (!(arg1 != null)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
      if (!(arg1 != null)) {
         return ((0 & 1) != 0);
      }
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprkaia)(arg0)).spr_u2540_();
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprkaia)(arg1)).spr_u2540_();
      boolean recoveredValue2 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      return recoveredValue2;
   }


   public int spr_u251D__u222C__uFEFF__u2014_/* $VF was: spr┝∬﻿— */(sprkaia sprkaia) {
      if (sprkaia == null) {
         throw new sprkyja(sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("hM\u007f"));
      }

      int i;
      if (0 != (i = spryjha.spr_u232E__u21AE__uFEFF__u2014_/* $VF was: spr⌮↮﻿— */(this.spr_u2507__u222C__uFEFF__u2014_/* $VF was: spr┇∬﻿— */(), sprkaia.spr_u2507__u222C__uFEFF__u2014_/* $VF was: spr┇∬﻿— */()))) {
         return i;
      }

      if (0 != (i = sprlyja.spr_u322B__u20E1__u222D__uFEFF__u2014_/* $VF was: spr㈫⃡∭﻿— */(this.spr_u2511__u222C__uFEFF__u2014_/* $VF was: spr┑∬﻿— */(), sprkaia.spr_u2511__u222C__uFEFF__u2014_/* $VF was: spr┑∬﻿— */()))) {
         return i;
      }

      byte b0;
      for (byte b1 = b0 = 0; spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b1, 6) < spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2511__u222C__uFEFF__u2014_/* $VF was: spr┑∬﻿— */(), 6); b1 = ++b0) {
         if (0 != (i = sprhjha.spr_u232E__u21AE__uFEFF__u2014_/* $VF was: spr⌮↮﻿— */(this.spr_u2594__u222B__uFEFF__u2014_/* $VF was: spr▔∫﻿— */(b0), sprkaia.spr_u2594__u222B__uFEFF__u2014_/* $VF was: spr▔∫﻿— */(b0)))) {
            return i;
         }
      }

      return 0;
   }

      public static boolean spr_u215A__u222B__uFEFF__u2014_(com.spire.presentation.packages.sprkaia arg0, com.spire.presentation.packages.sprkaia arg1) {
      if (!(arg0 != null)) {
         if (!(arg1 == null)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
      if (!(arg1 != null)) {
         return ((1 & 1) != 0);
      }
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprkaia)(arg0)).spr_u2540_();
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprkaia)(arg1)).spr_u2540_();
      boolean recoveredValue2 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      if (!((recoveredValue2 ? 1 : 0) != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   private static byte[] spr_u25A6__u222B__uFEFF__u2014_(String arg0) {
      String var1 = arg0;
      if (arg0.length() == 2) {
         sprtuha var2;
         if ((var2 = sprtuha.spr_u25A4__u222B__uFEFF__u2014_(arg0)) == null) {
            String[] var25 = new String[2];
            boolean var10004 = true;
            var25[0] = sprskea.spr_u2156__u201C_("muRzHr@;w_`W\u0004hPiMuC;\t;QuV~GtCuMaA\u007f\u0004zGxKnJo\u001e;");
            var25[1] = arg0;
            throw new sprquha(sprraia.spr_u2553__u222B__uFEFF__u2014_(var25), sprdjy.spr_u2156__u201C_(".H9@\u001bC/A"));
         }

         if (!var2.spr_u2586__u222C__uFEFF__u2014_()) {
            throw new sprrdia((new StringBuilder()).insert(0, sprskea.spr_u2156__u201C_("VKuK;QuEyH~\u0004oK;GtJmAiP;ExGtQuP;Pt\u0004Hm_\u001e;")).append(var2.spr_u232D__uFEFF__u2014_() != null ? var2.spr_u232D__uFEFF__u2014_() : arg0).toString());
         }

         var1 = var2.spr_u2339__u2543_();
      }

      String[] var15;
      int var3 = (var15 = sprraia.spr_u224C__u201D_(sprraia.spr_u251E__u222B__uFEFF__u2014_(var1), '-')).length - 3;
      if (var15.length >= 3 && sprdjy.spr_u2156__u201C_("\u007f").equals(var15[0]) && var3 <= 15) {
         if (!"1".equals(var15[1])) {
            throw new sprquha(sprdjy.spr_u2156__u201C_("c3@$\f\u000ee\u0019_}[4X5\f/I+E.E2B}\u001d}M/I}_(\\-C/X8H"));
         } else {
            byte[] var10000 = new byte[8 + var3 * 4];
            byte var10002 = 1;
            byte[] var4 = var10000;
            var4[0] = 1;
            var4[1] = spresca.spr_u2507__u2158_(var3, 9);
            long var5 = 0L;
            long[] var18 = new long[1];
            var10002 = 1;
            var18[0] = var5;
            long[] var7 = var18;
            boolean var8 = !spr_u2536__u222C__uFEFF__u2014_(var15[2], var7);
            var5 = var7[0];
            if (var8) {
               throw new sprquha(sprskea.spr_u2156__u201C_("rzHnA;SzW;MuRzHr@5"));
            } else {
               var4[2] = spresca.spr_u2507__u2158_(var5 >> 40 & 255L, 12);
               var4[3] = spresca.spr_u2507__u2158_(var5 >> 32 & 255L, 12);
               var4[4] = spresca.spr_u2507__u2158_(var5 >> 24 & 255L, 12);
               var4[5] = spresca.spr_u2507__u2158_(var5 >> 16 & 255L, 12);
               var4[6] = spresca.spr_u2507__u2158_(var5 >> 8 & 255L, 12);
               var4[7] = spresca.spr_u2507__u2158_(var5 >> 0 & 255L, 12);

               int var9;
               for(int var19 = var9 = 0; var19 < var3; var19 = var9) {
                  long var10 = 0L;
                  var18 = new long[1];
                  var10002 = 1;
                  var18[0] = var10;
                  long[] var12 = var18;
                  boolean var13 = !spr_u2158__u222C__uFEFF__u2014_(var15[var9 + 3], var12);
                  var10 = var12[0];
                  if (var13) {
                     throw new sprquha(sprdjy.spr_u2156__u201C_("\u000bM1Y8\f*M.\f4B+M1E9\u0002"));
                  }

                  int var14;
                  int var10001 = var14 = 8 + var9 * 4;
                  var4[var14 + 0] = spresca.spr_u2507__u2158_(spresca.spr_u250C__u2158_(spresca.spr_u250C__u2158_(var10, 10) >> 0, 10), 10);
                  var4[var14 + 1] = spresca.spr_u2507__u2158_(spresca.spr_u250C__u2158_(spresca.spr_u250C__u2158_(var10, 10) >> 8, 10), 10);
                  var4[var14 + 2] = spresca.spr_u2507__u2158_(spresca.spr_u250C__u2158_(spresca.spr_u250C__u2158_(var10, 10) >> 16, 10), 10);
                  var10001 += 3;
                  var10002 = spresca.spr_u2507__u2158_(spresca.spr_u250C__u2158_(spresca.spr_u250C__u2158_(var10, 10) >> 24, 10), 10);
                  ++var9;
                  var4[var10001] = var10002;
               }

               return var4;
            }
         }
      } else {
         throw new sprquha(sprskea.spr_u2156__u201C_("rzHnA;SzW;MuRzHr@5"));
      }
   }

   private byte spr_u2511__u222C__uFEFF__u2014_() {
      return this.spr_u203C_[1];
   }

   private /* synthetic */ long spr_u2507__u222C__uFEFF__u2014_() {
        return spresca.spr_u2019__u2158_((Object)this.spr_u203C_[2], (int)6) << 40 | spresca.spr_u2019__u2158_((Object)this.spr_u203C_[3], (int)6) << 32 | spresca.spr_u2019__u2158_((Object)this.spr_u203C_[4], (int)6) << 24 | spresca.spr_u2019__u2158_((Object)this.spr_u203C_[5], (int)6) << 16 | spresca.spr_u2019__u2158_((Object)this.spr_u203C_[6], (int)6) << 8 | spresca.spr_u2019__u2158_((Object)this.spr_u203C_[7], (int)6) << 0;
    }

   private /* synthetic */ long spr_u2594__u222B__uFEFF__u2014_(byte arg0) {
        int n = 8 + spresca.spr_u232E__u2158_((Object)arg0, (int)6) * 4;
        return spresca.spr_u250C__u2158_((Object)(spresca.spr_u250C__u2158_((Object)(spresca.spr_u250C__u2158_((Object)(spresca.spr_u250C__u2158_((Object)(spresca.spr_u250C__u2158_((Object)spresca.spr_u250C__u2158_((Object)this.spr_u203C_[n + 0], (int)6), (int)10) << 0), (int)10) | spresca.spr_u250C__u2158_((Object)(spresca.spr_u250C__u2158_((Object)spresca.spr_u250C__u2158_((Object)this.spr_u203C_[n + 1], (int)6), (int)10) << 8), (int)10)), (int)10) | spresca.spr_u250C__u2158_((Object)(spresca.spr_u250C__u2158_((Object)spresca.spr_u250C__u2158_((Object)this.spr_u203C_[n + 2], (int)6), (int)10) << 16), (int)10)), (int)10) | spresca.spr_u250C__u2158_((Object)(spresca.spr_u250C__u2158_((Object)spresca.spr_u250C__u2158_((Object)this.spr_u203C_[n + 3], (int)6), (int)10) << 24), (int)10)), (int)10);
    }
   @Override
   public int compareTo(sprkaia left) { return this.spr_u251D__u222C__uFEFF__u2014_(left); }

   private static boolean spr_u2536__u222C__uFEFF__u2014_(java.lang.String arg0, long[] arg1) {
      java.lang.String recoveredValue0 = "mt";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprdjy.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      boolean recoveredValue2 = com.spire.presentation.packages.sprraia.spr_u2521__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (java.lang.String)(recoveredValue1));
      if (!((recoveredValue2 ? 1 : 0) == 0)) {
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprraia.spr_u2545__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(2));
         com.spire.presentation.packages.sprvfja recoveredValue4 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
         boolean recoveredValue5 = com.spire.presentation.packages.spryjha.spr_u222F__u215A_((java.lang.String)(recoveredValue3), (int)(515), (com.spire.presentation.packages.sprcta)(recoveredValue4), (long[])(arg1));
         return recoveredValue5;
      }
      com.spire.presentation.packages.sprvfja recoveredValue6 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
      boolean recoveredValue7 = com.spire.presentation.packages.spryjha.spr_u222F__u215A_((java.lang.String)(arg0), (int)(7), (com.spire.presentation.packages.sprcta)(recoveredValue6), (long[])(arg1));
      return recoveredValue7;
   }

   private static boolean spr_u2158__u222C__uFEFF__u2014_(java.lang.String arg0, long[] arg1) {
      java.lang.String recoveredValue0 = "\u0014C";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprskea.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      boolean recoveredValue2 = com.spire.presentation.packages.sprraia.spr_u2521__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (java.lang.String)(recoveredValue1));
      if (!((recoveredValue2 ? 1 : 0) == 0)) {
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprraia.spr_u2545__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(2));
         com.spire.presentation.packages.sprvfja recoveredValue4 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
         boolean recoveredValue5 = com.spire.presentation.packages.sprhjha.spr_u222F__u215A_((java.lang.String)(recoveredValue3), (int)(515), (com.spire.presentation.packages.sprcta)(recoveredValue4), (long[])(arg1));
         return recoveredValue5;
      }
      com.spire.presentation.packages.sprvfja recoveredValue6 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
      boolean recoveredValue7 = com.spire.presentation.packages.sprhjha.spr_u222F__u215A_((java.lang.String)(arg0), (int)(7), (com.spire.presentation.packages.sprcta)(recoveredValue6), (long[])(arg1));
      return recoveredValue7;
   }

   private void spr_u2595__u222C__uFEFF__u2014_(byte[] arg0, int arg1) {
      byte recoveredValue0 = com.spire.presentation.packages.sprtlia.spr_u25A4__u222E__uFEFF__u2014_((java.lang.Object)(arg0), (int)(0));
      byte recoveredValue1 = recoveredValue0;
      byte recoveredValue2 = com.spire.presentation.packages.sprtlia.spr_u25A4__u222E__uFEFF__u2014_((java.lang.Object)(arg0), (int)(1));
      byte recoveredValue3 = recoveredValue2;
      if (recoveredValue1 != 1) {
         com.spire.presentation.packages.sprquha recoveredValue7 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprdjy.spr_u2156__u201C_((java.lang.String)(("\u000bM1Y8\f*M.\f4B+M1E9\u0002"))))));
         throw recoveredValue7;
      } else {
         if (!(recoveredValue3 <= 15)) {
            com.spire.presentation.packages.sprquha recoveredValue11 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprdjy.spr_u2156__u201C_((java.lang.String)(("\u000bM1Y8\f*M.\f4B+M1E9\u0002"))))));
            throw recoveredValue11;
         }
         int recoveredValue12 = (recoveredValue3 * 4);
         int recoveredValue13 = (8 + recoveredValue12);
         if (!(arg1 >= recoveredValue13)) {
            com.spire.presentation.packages.sprquha recoveredValue16 = new com.spire.presentation.packages.sprquha((java.lang.String)(("offset")));
            throw recoveredValue16;
         }
         int recoveredValue17 = (recoveredValue3 * 4);
         int recoveredValue18 = (8 + recoveredValue17);
         byte[] recoveredValue19 = new byte[recoveredValue18];
         ((com.spire.presentation.packages.sprkaia)(this)).spr_u203C_ = recoveredValue19;
         byte[] recoveredValue20 = ((com.spire.presentation.packages.sprkaia)(this)).spr_u203C_;
         byte[] recoveredValue21 = ((com.spire.presentation.packages.sprkaia)(this)).spr_u203C_;
         int recoveredValue22 = recoveredValue21.length;
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue20), (int)(0), (int)(recoveredValue22));
         return;
      }
   }
}
