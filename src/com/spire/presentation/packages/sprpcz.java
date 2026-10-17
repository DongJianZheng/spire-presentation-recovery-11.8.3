package com.spire.presentation.packages;

import com.spire.presentation.TriState;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

public class sprpcz implements sproq {
   private spralq spr_u00B6_;
   public static spralq spr_u201C_ = new spralq(0);
   public spragp spr_u2018_ = new spragp();
   private static final sprusca spr_u2020_;
   private int spr_u2026_ = 1;
   private int spr_u203C_ = 0;
   private static char[] spr_u201D_;
   private spredz spr_u2031_;

   public void spr_u253A__u2590_/* $VF was: spr┺▐ */(boolean i) {
      Iterator iterator = this.spr_u2018_.iterator();

      while (iterator.hasNext()) {
         spredz spredz = (spredz)((sprnyja)iterator.next()).getValue();
         if (this.spr_u00B6_.containsKey(spredz.spr_u2583_/* $VF was: spr▃ */())) {
            spredz.spr_u2588__u2590_/* $VF was: spr█▐ */((boolean)i);
         } else {
            spredz.spr_u2588__u2590_/* $VF was: spr█▐ */(true);
         }
      }
   }

   public void spr_u2533__u2444_/* $VF was: spr┳⑄ */(String s, String s1) {
      this.spr_u2476__u2590_/* $VF was: spr⑶▐ */(s, s1, TriState.getTriStateFromValue(TriState.NULL.getValue()));
   }

   public spralq spr_u258A__u2590_/* $VF was: spr▊▐ */() {
      return this.spr_u00B6_;
   }

   public sprpcz(sprpcz sprpcz) {
      this.spr_u2018_ = new spragp(sprpcz.spr_u2018_.spr_u232D__u2507_/* $VF was: spr⌭┇ */());

      Iterator a;
      for (Iterator iterator1 = a = sprpcz.spr_u2018_.iterator(); iterator1.hasNext(); iterator1 = a) {
         sprnyja sprnyja = (sprnyja)a.next();
         this.spr_u2018_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprnyja.getKey(), new spredz((spredz)sprnyja.getValue()));
      }

      this.spr_u00B6_ = sprpcz.spr_u00B6_;
   }

   public spredz spr_u2109__u258F_/* $VF was: spr℉▏ */(String s, String s1, TriState tristate) {
      synchronized (this.spr_u2018_.getSyncRoot()) {
         if (this.spr_u2031_ != null
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2031_.spr_u2504__u21C7_/* $VF was: spr┄⇇ */(), s1)
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2031_.spr_u2583_/* $VF was: spr▃ */(), s)
            && this.spr_u2031_.spr_u2586__u258F_/* $VF was: spr▆▏ */().getValue() == tristate.getValue()) {
            return this.spr_u2031_;
         }

         Iterator iterator = this.spr_u2018_.iterator();

         while (iterator.hasNext()) {
            spredz a;
            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((a = (spredz)((sprnyja)iterator.next()).getValue()).spr_u2504__u21C7_/* $VF was: spr┄⇇ */(), s1)
               && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u2583_/* $VF was: spr▃ */(), s)
               && a.spr_u2586__u258F_/* $VF was: spr▆▏ */().getValue() == tristate.getValue()) {
               return this.spr_u2031_ = a;
            }
         }

         if (this.spr_u203C_ > this.spr_u2018_.size() / 5) {
            this.spr_u203C_ = 0;
            this.spr_u2026_ = 1;
         }

         String s2 = this.spr_u2545__u258F_/* $VF was: spr╅▏ */();
         spredz spredz;
         this.spr_u2018_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(s2, spredz = this.spr_u2031_ = new spredz(s2, s, s1, tristate));
         return spredz;
      }
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2018_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   public spredz spr_u250A__u2590_/* $VF was: spr┊▐ */(String s, String s1, TriState tristate) {
      synchronized (this.spr_u2018_.getSyncRoot()) {
         spredz spredzx;
         spredz spredz;
         label45: {
            spredzx = null;
            if (s.indexOf(47) < 0) {
               Iterator iterator = this.spr_u2018_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();

               while (iterator.hasNext()) {
                  spredz spredzxx;
                  if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((spredzxx = (spredz)iterator.next()).spr_u2503__u2590_/* $VF was: spr┃▐ */(), s)) {
                     spredzx = spredzxx;
                     break;
                  }
               }
            } else {
               Iterator iterator1 = this.spr_u2018_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();

               while (iterator1.hasNext()) {
                  spredz spredzxx;
                  if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((spredzxx = (spredz)iterator1.next()).spr_u2583_/* $VF was: spr▃ */(), s)) {
                     spredz = spredzx = spredzxx;
                     break label45;
                  }
               }
            }

            spredz = spredzx;
         }

         if (spredz == null) {
            return this.spr_u2109__u258F_/* $VF was: spr℉▏ */(s, s1, tristate);
         }

         spredzx.spr_u2326__u2542_/* $VF was: spr⌦╂ */(s1);
         spredzx.spr_u2512__u258F_/* $VF was: spr┒▏ */(tristate);
         return spredzx;
      }
   }

   public void spr_u2535__u2590_/* $VF was: spr┵▐ */(String s) {
      synchronized (this.spr_u2018_.getSyncRoot()) {
         this.spr_u2018_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(s);
         this.spr_u203C_++;
      }

      this.spr_u2031_ = null;
   }

   public sprtca spr_u2154__u258F_/* $VF was: spr⅔▏ */() {
      return new sprwwy(this);
   }

   public void spr_u258E__u258F_/* $VF was: spr▎▏ */(spralq spralq) {
      this.spr_u00B6_ = spralq;
   }

   public spredz spr_u2533__u2590_/* $VF was: spr┳▐ */(String s, String s1) {
      return this.spr_u2109__u258F_/* $VF was: spr℉▏ */(s, s1, TriState.NULL);
   }

   public spredz spr_u251A_/* $VF was: spr┚ */(String s) {
      synchronized (this.spr_u2018_.getSyncRoot()) {
         return (spredz)this.spr_u2018_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s);
      }
   }

   public void spr_u2476__u2590_/* $VF was: spr⑶▐ */(String s, String s1, TriState tristate) {
      String s2 = this.spr_u2545__u258F_/* $VF was: spr╅▏ */();
      spredz a = new spredz(s2, s, s1, tristate);
      this.spr_u2018_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(a.spr_u2539__u2018_/* $VF was: spr┹‘ */(), a);
   }

   public sprpcz() {
      this(spr_u201C_);
   }

   public boolean spr_u2514__u2590_/* $VF was: spr└▐ */() {
      Iterator iterator = this.spr_u2018_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();

      while (iterator.hasNext()) {
         if (((spredz)iterator.next()).spr_u203B__u2590_/* $VF was: spr※▐ */()) {
            return true;
         }
      }

      return false;
   }

   public sprpcz(spralq spralq) {
      this.spr_u00B6_ = spralq;
      if (this.spr_u00B6_ == null) {
         this.spr_u00B6_ = spr_u201C_;
      }
   }

   public spredz[] spr_u253B__u2590_/* $VF was: spr┻▐ */(String s) {
      synchronized (this.spr_u2018_.getSyncRoot()) {
         List a;
         spredz[] aspredz1 = new spredz[(a = sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u2523__u2590_/* $VF was: spr┣▐ */(s))).size()];
         boolean flag = true;
         spredz[] aspredz = aspredz1;

         int ax;
         for (int j = ax = 0; j < a.size(); j = ax) {
            int k = ax;
            spredz spredz = (spredz)a.get(ax);
            ax++;
            aspredz[k] = spredz;
         }

         return aspredz;
      }
   }

   public void spr_u2580__u258F_/* $VF was: spr▀▏ */(sprdpz sprdpz, spreen spreen, String s) {
      sprgmga a = new sprgmga(spreen, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */());
      a.spr_u2022__u2030__uFEFF__u2014_/* $VF was: spr•‰﻿— */(true);
      a.spr_u2242__u2022__uFEFF__u2014_/* $VF was: spr≂•﻿— */(sprdpz.spr_u203C_ ? 1 : 0);
      a.spr_u233E__u25A7_/* $VF was: spr⌾▧ */(true);
      a.spr_u251D__u25A7_/* $VF was: spr┝▧ */("Relationships");
      a.spr_u253B__u00A9_/* $VF was: spr┻© */("xmlns", "http://schemas.openxmlformats.org/package/2006/relationships");
      Iterator ax;
      Iterator iterator1 = ax = this.spr_u2018_.iterator();

      while (iterator1.hasNext()) {
         spredz axx;
         if (!(axx = (spredz)((sprnyja)ax.next()).getValue()).spr_u203B__u2590_/* $VF was: spr※▐ */() && this.spr_u00B6_.containsKey(axx.spr_u2583_/* $VF was: spr▃ */())) {
            iterator1 = ax;
         } else {
            String axxx = axx.spr_u2504__u21C7_/* $VF was: spr┄⇇ */();
            sprgmga sprgmgax;
            if (axx.spr_u2586__u258F_/* $VF was: spr▆▏ */() != TriState.TRUE && axx.spr_u2504__u21C7_/* $VF was: spr┄⇇ */().indexOf("://") < 0) {
               if ((axxx = sprdpz.spr_u06E9__u2592_/* $VF was: spr۩▒ */(axxx)) == null) {
                  iterator1 = ax;
                  continue;
               }

               int j = 0;
               int k = Math.min(s.length(), axxx.length());
               int i = 0;

               for (int l = j; l < k && s.charAt(j) == axxx.charAt(j); l = ++j) {
                  if (s.charAt(j) == '/') {
                     i = j;
                  }
               }

               j = s.length() - 2;
               StringBuilder stringbuilder = new StringBuilder();

               label82:
               while (true) {
                  int i1 = j;

                  while (i1 > i) {
                     char c0 = s.charAt(j);
                     j--;
                     if (c0 != '/') {
                        continue label82;
                     }

                     i1 = j;
                     sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, "../");
                  }

                  stringbuilder.append(axxx, i + 1, i + 1 + (axxx.length() - i - 1));
                  axxx = stringbuilder.toString();
                  sprgmgax = a;
                  break;
               }
            } else {
               Stack stack = new Stack();

               for (String s3 = axxx; s3.startsWith(sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ae")) && axxx.length() > 1; s3 = axxx) {
                  stack.push("../");
                  axxx = axxx.substring(2);
               }

               for (Stack stack1 = stack; stack1.size() > 0; stack1 = stack) {
                  String s2 = (String)stack.pop();
                  axxx = new StringBuilder().insert(0, s2).append(axxx).toString();
               }

               sprgmgax = a;
            }

            sprgmgax.spr_u251D__u25A7_/* $VF was: spr┝▧ */("Relationship");
            a.spr_u253B__u00A9_/* $VF was: spr┻© */("Id", axx.spr_u2539__u2018_/* $VF was: spr┹‘ */());
            a.spr_u253B__u00A9_/* $VF was: spr┻© */("Type", axx.spr_u2583_/* $VF was: spr▃ */());
            a.spr_u253B__u00A9_/* $VF was: spr┻© */("Target", axxx);
            if (axx.spr_u2586__u258F_/* $VF was: spr▆▏ */() != TriState.NULL) {
               a.spr_u253B__u00A9_/* $VF was: spr┻© */("TargetMode", axx.spr_u2586__u258F_/* $VF was: spr▆▏ */() == TriState.TRUE ? "External" : "Internal");
            }

            a.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
            iterator1 = ax;
         }
      }

      a.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      a.spr_u2120__u25A8_/* $VF was: spr℠▨ */();
      a.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   public static spralq spr_u2326__u2590_/* $VF was: spr⌦▐ */(String[] astring) {
      spralq spralq = new spralq(astring.length);
      String[] a = astring;
      int i = astring.length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         String axx = a[ax];
         StringBuilder stringbuilder = new StringBuilder()
            .append(
               sprevy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "U\u0014I\u0010\u0007O\u0012\u0013^\bX\r\\\u0013\u0013\u000fM\u0005S\u0018P\f[\u000fO\r\\\u0014NNR\u0012ZOR\u0006[\t^\u0005y\u000f^\u0015P\u0005S\u0014\u0012R\rP\u000bOO\u0005Q\u0001I\tR\u000eN\bT\u0010NO"
               )
            )
            .append(axx);
         ax++;
         spralq.put(stringbuilder.toString(), axx);
      }

      return spralq;
   }

   public void spr_u222D__u2590_/* $VF was: spr∭▐ */() {
      this.spr_u253A__u2590_/* $VF was: spr┺▐ */(false);
   }

   public void spr_u2444__u2590_/* $VF was: spr⑄▐ */(String s) {
      synchronized (this.spr_u2018_.getSyncRoot()) {
         sprwvn a;
         Iterator ax;
         Iterator iterator1 = ax = (a = this.spr_u2523__u2590_/* $VF was: spr┣▐ */(s)).iterator();

         while (iterator1.hasNext()) {
            spredz axx = (spredz)ax.next();
            iterator1 = ax;
            this.spr_u2018_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(axx.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         }

         this.spr_u203C_ = this.spr_u203C_ + a.size();
      }

      this.spr_u2031_ = null;
   }

   public void spr_u2579__u2590_/* $VF was: spr╹▐ */(sprlnga sprlnga, String s) {
      synchronized (this.spr_u2018_.getSyncRoot()) {
         sprlnga sprlngax = sprlnga;
         sprlnga.spr_u250D__u2030__uFEFF__u2014_/* $VF was: spr┍‰﻿— */();

         while (sprlngax.spr_u2505__u203C__uFEFF__u2014_/* $VF was: spr┅‼﻿— */() != 3) {
            if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1
               && "http://schemas.openxmlformats.org/package/2006/relationships".equals(sprlnga.spr_u25A0__u250E_/* $VF was: spr■┎ */())
               && "Relationship".equals(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
               String s1 = null;
               String s2 = null;
               String s3 = null;
               TriState tristate = TriState.NULL;
               if (sprlnga.spr_u257B__u203B__uFEFF__u2014_/* $VF was: spr╻※﻿— */()) {
                  do {
                     switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                        case 0:

                           if ("External".equals(sprlnga.spr_u2540_/* $VF was: spr╀ */())) {
                              tristate = TriState.TRUE;
                              sprlngax = sprlnga;
                              continue;
                           }

                           if ("Internal".equals(sprlnga.spr_u2540_/* $VF was: spr╀ */())) {
                              tristate = TriState.FALSE;
                              sprlngax = sprlnga;
                              continue;
                           }
                           break;
                        case 1:
                           sprlngax = sprlnga;
                           s3 = sprlnga.spr_u2540_/* $VF was: spr╀ */();
                           continue;
                        case 2:
                           sprlngax = sprlnga;
                           s2 = sprlnga.spr_u2540_/* $VF was: spr╀ */();
                           continue;
                        case 3:
                           s1 = sprlnga.spr_u2540_/* $VF was: spr╀ */();
                     }

                     sprlngax = sprlnga;
                  } while (sprlngax.spr_u252D__u2542_/* $VF was: spr┭╂ */());

                  if (s1 != null && s2 != null && s3 != null) {
                     if (tristate != TriState.TRUE && s3.length() > 0 && s3.charAt(0) != '/' && s3.indexOf("://") < 0) {
                        String[] astring = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(new StringBuilder().insert(0, s).append('/').append(s3).toString(), spr_u201D_);

                        int a;
                        for (int i1 = a = 0; i1 < astring.length; i1 = ++a) {
                           if (sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ad").equals(astring[a])) {
                              astring[a] = null;
                              int ax;
                              int j1 = ax = a - 1;

                              while (j1 > 0 && astring[ax] == null) {
                                 j1 = --ax;
                              }

                              astring[ax] = null;
                           }
                        }

                        s3 = "";
                        String[] astring1 = astring;
                        int l = astring.length;

                        int ax;
                        for (int k1 = ax = 0; k1 < l; k1 = ++ax) {
                           String axx;
                           if ((axx = astring1[ax]) != null && axx.length() > 0) {
                              s3 = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s3, "/" + axx);
                           }
                        }
                     }

                     s2 = s2.replace(
                        sprevy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "\bI\u0014MZ\u0012OM\u0015O\f\u0013\u000f^\f^NR\u0012ZOR\u000fE\rQOR\u0006[\t^\u0005y\u000f^\u0015P\u0005S\u0014"
                        ),
                        sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "\"\u001b>\u001fp@e\u001c)\u0007/\u0002+\u001cd\u0000:\n$\u0017'\u0003,\u00008\u0002+\u001b9A%\u001d-@%\t,\u0006)\n\u000e\u0000)\u001a'\n$\u001be]z_|"
                        )
                     );
                     this.spr_u2018_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s1, new spredz(s1, s2, s3, tristate));
                  }

                  sprlnga.spr_u2042__u2542_/* $VF was: spr⁂╂ */();
               }
            }

            sprlngax = sprlnga;
            sprlnga.spr_u00A7_/* $VF was: spr§ */();
         }
      }
   }

   static {
      char[] achar = new char[1];
      boolean flag = true;
      achar[0] = '/';
      spr_u201D_ = achar;
      String[] astring = new String[4];
      boolean flag1 = true;
      astring[0] = "TargetMode";
      astring[1] = "Target";
      astring[2] = "Type";
      astring[3] = "Id";
      spr_u2020_ = new sprusca(astring);
   }


   private sprwvn spr_u2523__u2590_/* $VF was: spr┣▐ */(String type) {
      synchronized (this.spr_u2018_.getSyncRoot()) {
         sprwvn a = new sprwvn();
         if (type.indexOf(47) < 0) {
            Iterator ax = this.spr_u2018_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();

            while (ax.hasNext()) {
               spredz axx;
               if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((axx = (spredz)ax.next()).spr_u2503__u2590_/* $VF was: spr┃▐ */(), type)) {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(a, axx);
               }
            }
         } else {
            Iterator ax = this.spr_u2018_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();

            while (ax.hasNext()) {
               spredz var9;
               if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((var9 = (spredz)ax.next()).spr_u2583_/* $VF was: spr▃ */(), type)) {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(a, var9);
               }
            }
         }

         return a;
      }
   }

   private String spr_u2545__u258F_/* $VF was: spr╅▏ */() {
      String a;
      do {
         a = new StringBuilder().insert(0, "rId").append(this.spr_u2026_++).toString();
      } while (this.spr_u2018_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(a));

      return a;
   }
}
