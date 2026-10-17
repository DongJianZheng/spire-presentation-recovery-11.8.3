package com.spire.presentation.packages;

import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;

public final class sprazia {
   @Deprecated
   public static char[] spr_u2019_ = spr_u06E9__u232B__uFEFF__u2014_/* $VF was: spr۩⌫﻿— */();
   private static String spr_u00B6_;
   public static char spr_u201C_ = (char)(sprbcja.spr_u201D_ ? 92 : 47);
   public static char spr_u2018_ = (char)(sprbcja.spr_u201D_ ? 47 : 92);
   private static boolean spr_u2020_ = spr_u201C_ == sprazia.spr_u2026_;
   public static char spr_u2026_ = (char)(sprbcja.spr_u201D_ ? 58 : 47);
   public static char[] spr_u203C_;
   public static String spr_u201D_ = sprmbka.spr_u00A9__u2447__uFEFF__u2014_/* $VF was: spr©⑇﻿— */(spr_u201C_);
   public static char spr_u2031_ = (char)(sprbcja.spr_u201D_ ? 59 : 59);

   private static int spr_u25A9__u2326__uFEFF__u2014_(String s) {
      if (s != null) {
         int dot = sprraia.spr_u2533__u21C6__uFEFF__u2014_(s, '.');
         int separator = sprraia.spr_u3020__u21C6__uFEFF__u2014_(s, spr_u203C_);
         if (dot > separator) {
            return dot;
         }
      }
      return -1;
   }

   public static String spr_u232D__u2326__uFEFF__u2014_/* $VF was: spr⌭⌦﻿— */(String s, String s1) {
      if (s == null) {
         return null;
      }

      if (sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, spr_u2019_) != -1) {
         throw new sprquha(
            sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               " \u001d\u0005\u0014\u000e\u0010\u0005Q\n\u0019\b\u0003\b\u0012\u001d\u0014\u001b\u0002I\u0018\u0007Q\u0019\u0010\u001d\u0019G"
            )
         );
      }

      int i = spr_u25A9__u2326__uFEFF__u2014_/* $VF was: spr▩⌦﻿— */(s);
      if (s1 == null) {
         return i < 0 ? s : sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, i);
      }

      if (s1.length() == 0) {
         if (i < 0) {
            Object[] aobject = new Object[2];
            boolean flag2 = true;
            aobject[0] = s;
            aobject[1] = '.';
            return sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject);
         } else {
            return sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, i + 1);
         }
      } else {
         int j;
         label43: {
            if (s.length() != 0) {
               if (s1.length() > 0 && s1.charAt(0) != '.') {
                  String[] astring2 = new String[2];
                  boolean flag3 = true;
                  astring2[0] = ".";
                  astring2[1] = s1;
                  s1 = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring2);
                  j = i;
                  break label43;
               }
            } else {
               s1 = sprraia.spr_u201D_;
            }

            j = i;
         }

         if (j < 0) {
            String[] astring1 = new String[2];
            boolean flag1 = true;
            astring1[0] = s;
            astring1[1] = s1;
            return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring1);
         } else if (i > 0) {
            String s2 = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, i);
            String[] astring = new String[2];
            boolean flag = true;
            astring[0] = s2;
            astring[1] = s1;
            return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
         } else {
            return s1;
         }
      }
   }

   public static String spr_u232B__u232B__uFEFF__u2014_/* $VF was: spr⌫⌫﻿— */(String s) {
      if (s == null) {
         return s;
      }

      if (sprbcja.spr_u201D_) {
         s = sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      }

      if (s.length() == 0) {
         return s;
      }

      String s1 = spr_uFEFF__u2014__u2326__uFEFF__u2014_/* $VF was: spr﻿—⌦﻿— */(s);
      char[] achar1 = new char[2];
      boolean flag6 = true;
      achar1[0] = spr_u201C_;
      achar1[1] = spr_u2018_;
      String[] astring = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s, achar1);
      int i = 0;
      boolean flag = sprbcja.spr_u201D_ && s1.length() > 2 && spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s1.charAt(0)) && spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s1.charAt(1));
      int j = flag ? 3 : 0;

      int k;
      for (int l = k = 0; l < astring.length; l = ++k) {
         if (sprbcja.spr_u201D_) {
            String s4 = astring[k];
            char[] achar = new char[0];
            boolean flag7 = true;
            astring[k] = sprraia.spr_u232E__u222B__uFEFF__u2014_/* $VF was: spr⌮∫﻿— */(s4, achar);
         }

         if (!".".equals(astring[k]) && (k == 0 || astring[k].length() != 0)) {
            if (sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("x'").equals(astring[k])) {
               if (i > j) {
                  i--;
               }
            } else {
               astring[i++] = astring[k];
            }
         }
      }

      if (i != 0 && (i != 1 || !"".equals(astring[0]))) {
         String s3 = sprraia.spr_u232B__u222B__uFEFF__u2014_/* $VF was: spr⌫∫﻿— */(spr_u201D_, astring, 0, i);
         if (!sprbcja.spr_u201D_) {
            return s3;
         }

         if (flag) {
            String[] astring1 = new String[2];
            boolean flag1 = true;
            astring1[0] = spr_u201D_;
            astring1[1] = s3;
            s3 = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring1);
         }

         if (!spr_u3004__u2326__uFEFF__u2014_/* $VF was: spr〄⌦﻿— */(s1, s3)) {
            String[] astring2 = new String[2];
            boolean flag2 = true;
            astring2[0] = s1;
            astring2[1] = s3;
            s3 = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring2);
         }

         if (flag) {
            return s3;
         }

         if (!spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s.charAt(0)) && spr_u3004__u2326__uFEFF__u2014_/* $VF was: spr〄⌦﻿— */(s1, s)) {
            if (s3.length() <= 2 && !sprraia.spr_u2586__u21C6__uFEFF__u2014_/* $VF was: spr▆⇆﻿— */(s3, spr_u201D_)) {
               s3 = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s3, spr_u201C_);
            }

            return s3;
         } else {
            String s2;
            if ((s2 = sprsyia.spr_u251C__u2326__uFEFF__u2014_/* $VF was: spr├⌦﻿— */()).length() > 1 && s2.charAt(1) == spr_u2026_) {
               if (s3.length() == 0 || spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s3.charAt(0))) {
                  s3 = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s3, '\\');
               }

               String[] astring5 = new String[2];
               boolean flag5 = true;
               astring5[0] = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s2, 0, 2);
               astring5[1] = s3;
               return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring5);
            } else if (spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s2.charAt(s2.length() - 1)) && spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s3.charAt(0))) {
               String[] astring4 = new String[2];
               boolean flag4 = true;
               astring4[0] = s2;
               astring4[1] = sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s3, 1);
               return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring4);
            } else {
               String[] astring3 = new String[2];
               boolean flag3 = true;
               astring3[0] = s2;
               astring3[1] = s3;
               return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring3);
            }
         }
      } else {
         return s1;
      }
   }

   public static String spr_u2026__u2326__uFEFF__u2014_/* $VF was: spr…⌦﻿— */(String s) {
      if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, sprraia.spr_u201D_)) {
         throw new sprquha(sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u0007\u0007\b\u001d\u0000\u0015I\u0001\b\u0005\u0001"));
      }

      if (s == null || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(spr_uFEFF__u2014__u2326__uFEFF__u2014_/* $VF was: spr﻿—⌦﻿— */(s), s)) {
         return null;
      }

      if (sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() == 0) {
         throw new sprquha(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("H$n#d3g\")%}$`8nvj9g%`%}%)9ov~>`\"l%y7j3)5a7{7j\"l$zvf8e/'"));
      }

      if (sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, spr_u2019_) > -1) {
         throw new sprquha(
            sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "!\b\u0005\u0001Q\n\u001e\u0007\u0005\b\u0018\u0007\u0002I\u0018\u0007\u0007\b\u001d\u0000\u0015I\u0012\u0001\u0010\u001b\u0010\n\u0005\f\u0003\u001a"
            )
         );
      }

      int i;
      if ((i = sprraia.spr_u3020__u21C6__uFEFF__u2014_/* $VF was: spr〠⇆﻿— */(s, spr_u203C_)) == 0) {
         i++;
      }

      if (i <= 0) {
         return sprraia.spr_u201D_;
      } else {
         String s1;
         int j;
         if ((j = (s1 = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, i)).length()) >= 2 && spr_u201C_ == '\\' && s1.charAt(j - 1) == spr_u2026_) {
            Object[] aobject = new Object[2];
            boolean flag = true;
            aobject[0] = s1;
            aobject[1] = spr_u201C_;
            return sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject);
         } else {
            return spr_u222B__u232B__uFEFF__u2014_/* $VF was: spr∫⌫﻿— */(s1);
         }
      }
   }

   public static String spr_uFEFF__u2014__u2326__uFEFF__u2014_/* $VF was: spr﻿—⌦﻿— */(String s) {
      if (s == null) {
         return null;
      }

      if (sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() == 0) {
         throw new sprquha(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002a3)%y3j?o?l2)&h\"av`%)8f\")9ovhve3n7evo9{;'"));
      }

      if (!spr_u2547__u2326__uFEFF__u2014_/* $VF was: spr╇⌦﻿— */(s)) {
         return sprraia.spr_u201D_;
      }

      if (spr_u201C_ == '/') {
         return spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s.charAt(0)) ? spr_u201D_ : sprraia.spr_u201D_;
      }

      int i = 2;
      if (s.length() == 1 && spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s.charAt(0))) {
         return spr_u201D_;
      }

      if (s.length() < 2) {
         return sprraia.spr_u201D_;
      }

      if (spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s.charAt(0)) && spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s.charAt(1))) {
         int j = i;

         while (j < s.length() && !spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s.charAt(i))) {
            j = ++i;
         }

         if (i < s.length()) {
            j = ++i;

            while (j < s.length() && !spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s.charAt(i))) {
               j = ++i;
            }
         }

         String[] astring = new String[3];
         boolean flag = true;
         astring[0] = spr_u201D_;
         astring[1] = spr_u201D_;
         astring[2] = sprraia.spr_u2551__u21C6__uFEFF__u2014_/* $VF was: spr║⇆﻿— */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 2, i - 2), spr_u2018_, spr_u201C_);
         return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
      } else {
         if (spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s.charAt(0))) {
            return spr_u201D_;
         }

         if (s.charAt(1) != spr_u2026_) {
            return sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(sprsyia.spr_u251C__u2326__uFEFF__u2014_/* $VF was: spr├⌦﻿— */(), 0, 2);
         }

         String s1;
         if (s.length() >= 3 && spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s.charAt(2))) {
            s1 = s;
            i++;
         } else {
            s1 = s;
         }

         return sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s1, 0, i);
      }
   }

   public static boolean spr_u3004__u2326__uFEFF__u2014_/* $VF was: spr〄⌦﻿— */(String s, String s1) {
      if (s.length() < 2 || s1.length() < 2) {
         return false;
      }

      if (spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s.charAt(0)) && spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s.charAt(1))) {
         if (spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s1.charAt(0)) && spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s1.charAt(1))) {
            String s2 = spr_u322E__u20DE__u2326__uFEFF__u2014_/* $VF was: spr㈮⃞⌦﻿— */(s);
            String s3 = spr_u322E__u20DE__u2326__uFEFF__u2014_/* $VF was: spr㈮⃞⌦﻿— */(s1);
            return sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(s2, s3, true, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) == 0;
         } else {
            return false;
         }
      } else if (!sprmbka.spr_u252D__u2447__uFEFF__u2014_/* $VF was: spr┭⑇﻿— */(s.charAt(0), s1.charAt(0))) {
         return false;
      } else if (s1.charAt(1) != spr_u2026_) {
         return false;
      } else {
         return s.length() <= 2 || s1.length() <= 2 ? true : spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s.charAt(2)) && spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s1.charAt(2));
      }
   }

   public static String spr_u2525__u2326__uFEFF__u2014_/* $VF was: spr┥⌦﻿— */() {
      try {
         File file1 = File.createTempFile(
            sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\f\u001c\u0019"), sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("x};y"), new File(spr_u2102__u2326__uFEFF__u2014_/* $VF was: sprℂ⌦﻿— */())
         );
         file1.deleteOnExit();
         return file1.getPath();
      } catch (IOException ioexception) {
         throw new sprwdda(sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\t\n\u0014\u0019\u0005\u0000\u001e\u0007"), ioexception);
      }
   }

   public static boolean spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(char i) {
      return i == spr_u201C_ || i == spr_u2018_;
   }

   public static String spr_u246B__u2326__uFEFF__u2014_/* $VF was: spr⑫⌦﻿— */(String s) {
      return spr_u232D__u2326__uFEFF__u2014_/* $VF was: spr⌭⌦﻿— */(spr_u2579__u2326__uFEFF__u2014_/* $VF was: spr╹⌦﻿— */(s), null);
   }

   public static String spr_u2159__u2326__uFEFF__u2014_/* $VF was: spr⅙⌦﻿— */(String s) {
      if (s.length() < 2) {
         return s;
      }

      if (s.charAt(1) == ':' && sprmbka.spr_u25A6__u252A_/* $VF was: spr▦┪ */(s.charAt(0))) {
         String s1 = sprsyia.spr_u251C__u2326__uFEFF__u2014_/* $VF was: spr├⌦﻿— */();
         if (s.length() == 2) {
            return s1.charAt(0) == s.charAt(0) ? s1 : sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, '\\');
         }

         if (s.charAt(2) != spr_u201C_ && s.charAt(2) != spr_u2018_) {
            if (s1.charAt(0) == s.charAt(0)) {
               return spr_u2023__u2326__uFEFF__u2014_/* $VF was: spr‣⌦﻿— */(s1, sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 2, s.length() - 2));
            }

            String[] astring = new String[3];
            boolean flag = true;
            astring[0] = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, 2);
            astring[1] = spr_u201D_;
            astring[2] = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 2, s.length() - 2);
            s = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
         }

         return s;
      } else {
         return s;
      }
   }

   public static String spr_u2521__u2326__uFEFF__u2014_/* $VF was: spr┡⌦﻿— */() {
      sprghha sprghha = new sprghha(12);
      SecureRandom securerandom = new SecureRandom();
      byte[] abyte1 = new byte[11];
      boolean flag = true;
      byte[] abyte = abyte1;
      int k = 0;
      securerandom.nextBytes(abyte);

      for (int i = 0; k < abyte.length; k = i) {
         if (sprghha.spr_u2031__u2013_/* $VF was: spr‱– */() == 8) {
            sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */('.');
         }

         int j;
         char c0 = (char)((j = (abyte[i] & 255) % 36) < 26 ? j + 97 : j - 26 + 48);
         i++;
         sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(c0);
      }

      return sprghha.toString();
   }

   public static String spr_u2023__u2326__uFEFF__u2014_/* $VF was: spr‣⌦﻿— */(String s, String s1) {
      if (s == null) {
         throw new sprkyja(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("y7}>8"));
      } else if (s1 == null) {
         throw new sprkyja(sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0010\u001d\u0019["));
      } else if (s.length() == 0) {
         return s1;
      } else if (s1.length() == 0) {
         return s;
      } else if (sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, spr_u2019_) != -1) {
         throw new sprquha(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("@:e3n7evj>h$h5}3{%)?gvy7}>'"));
      } else if (sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s1, spr_u2019_) != -1) {
         throw new sprquha(
            sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               " \u001d\u0005\u0014\u000e\u0010\u0005Q\n\u0019\b\u0003\b\u0012\u001d\u0014\u001b\u0002I\u0018\u0007Q\u0019\u0010\u001d\u0019G"
            )
         );
      } else if (spr_u2547__u2326__uFEFF__u2014_/* $VF was: spr╇⌦﻿— */(s1)) {
         return s1;
      } else {
         char c0;
         if ((c0 = s.charAt(s.length() - 1)) != spr_u201C_ && c0 != spr_u2018_ && c0 != spr_u2026_) {
            String[] astring = new String[3];
            boolean flag = true;
            astring[0] = s;
            astring[1] = spr_u201D_;
            astring[2] = s1;
            return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
         } else {
            String[] astring1 = new String[2];
            boolean flag1 = true;
            astring1[0] = s;
            astring1[1] = s1;
            return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring1);
         }
      }
   }

   public static String spr_u2541__u2326__uFEFF__u2014_/* $VF was: spr╁⌦﻿— */(String s) {
      if (s == null) {
         return null;
      }

      if (sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, spr_u2019_) != -1) {
         throw new sprquha(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("@:e3n7evj>h$h5}3{%)?gvy7}>'"));
      }

      int i;
      return (i = spr_u25A9__u2326__uFEFF__u2014_/* $VF was: spr▩⌦﻿— */(s)) > -1 && i < s.length() - 1 ? sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, i) : sprraia.spr_u201D_;
   }

   public static boolean spr_u2515__u2326__uFEFF__u2014_/* $VF was: spr┕⌦﻿— */(String s) {
      if (s != null && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0) {
         if (sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, spr_u2019_) != -1) {
            throw new sprquha(
               sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  " \u001d\u0005\u0014\u000e\u0010\u0005Q\n\u0019\b\u0003\b\u0012\u001d\u0014\u001b\u0002I\u0018\u0007Q\u0019\u0010\u001d\u0019G"
               )
            );
         }

         int i = spr_u25A9__u2326__uFEFF__u2014_/* $VF was: spr▩⌦﻿— */(s);
         return 0 <= i && i < s.length() - 1;
      } else {
         return false;
      }
   }

   public static char[] spr_u06E9__u232B__uFEFF__u2014_/* $VF was: spr۩⌫﻿— */() {
      if (sprbcja.spr_u201D_) {
         char[] achar = new char[36];
         boolean flag = true;
         achar[0] = '"';
         achar[1] = '<';
         achar[2] = '>';
         achar[3] = '|';
         achar[4] = 0;
         achar[5] = 1;
         achar[6] = 2;
         achar[7] = 3;
         achar[8] = 4;
         achar[9] = 5;
         achar[10] = 6;
         achar[11] = 7;
         achar[12] = '\b';
         achar[13] = '\t';
         achar[14] = '\n';
         achar[15] = 11;
         achar[16] = '\f';
         achar[17] = '\r';
         achar[18] = 14;
         achar[19] = 15;
         achar[20] = 16;
         achar[21] = 17;
         achar[22] = 18;
         achar[23] = 19;
         achar[24] = 20;
         achar[25] = 21;
         achar[26] = 22;
         achar[27] = 23;
         achar[28] = 24;
         achar[29] = 25;
         achar[30] = 26;
         achar[31] = 27;
         achar[32] = 28;
         achar[33] = 29;
         achar[34] = 30;
         achar[35] = 31;
         return achar;
      } else {
         char[] achar1 = new char[1];
         boolean flag1 = true;
         achar1[0] = 0;
         return achar1;
      }
   }

   public static String spr_u233B__u232B__uFEFF__u2014_/* $VF was: spr⌻⌫﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("path");
      }

      if (sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() == 0) {
         String s2 = sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("]>lvz&l5`0`3mvy7}>)?zvl;y\"p");
         throw new sprquha(s2);
      }

      if (sprbcja.spr_u201D_) {
         s = spr_u2159__u2326__uFEFF__u2014_/* $VF was: spr⅙⌦﻿— */(s);
      }

      char c0;
      int j;
      label110: {
         c0 = s.charAt(s.length() - 1);
         int flag = 1;
         if (s.length() >= 2 && spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s.charAt(0)) && spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s.charAt(1))) {
            if (s.length() == 2 || sprraia.spr_u2538__u21C6__uFEFF__u2014_/* $VF was: spr┸⇆﻿— */(s, s.charAt(0), 2) < 0) {
               throw new sprquha(
                  sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "<?*Q\u0019\u0010\u001d\u0019\u001aQ\u001a\u0019\u0006\u0004\u0005\u0015I\u0013\fQ\u0006\u0017I\u0005\u0001\u0014I\u0017\u0006\u0003\u0004Q5-\u001a\u0014\u001b\u0007\f\u00035\u0002\u0001\u0010\u001b\u0014G"
                  )
               );
            }

            if (s.charAt(0) != spr_u201C_) {
               s = sprraia.spr_u2551__u21C6__uFEFF__u2014_/* $VF was: spr║⇆﻿— */(s, spr_u2018_, spr_u201C_);
               j = flag;
               break label110;
            }
         } else {
            if (!spr_u2547__u2326__uFEFF__u2014_/* $VF was: spr╇⌦﻿— */(s)) {
               if (!sprbcja.spr_u201D_) {
                  int i = 0;

                  while (true) {
                     if ((i = sprraia.spr_u2538__u21C6__uFEFF__u2014_/* $VF was: spr┸⇆﻿— */(s, '.', i)) != -1) {
                        i++;
                        if (i != s.length() && s.charAt(i) != spr_u201C_) {
                           if (s.charAt(i) != spr_u2018_) {
                              continue;
                           }

                           j = i;
                           break;
                        }
                     }

                     j = i;
                     break;
                  }

                  flag = j > 0 ? 1 : 0;
               }

               String[] astring = new String[3];
               boolean flag1 = true;
               astring[0] = sprsyia.spr_u251C__u2326__uFEFF__u2014_/* $VF was: spr├⌦﻿— */();
               astring[1] = spr_u201D_;
               astring[2] = s;
               s = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
               j = flag;
               break label110;
            }

            if (spr_u201C_ == '\\' && s.length() >= 2 && spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s.charAt(0)) && !spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s.charAt(1))) {
               String s1;
               if ((s1 = sprsyia.spr_u251C__u2326__uFEFF__u2014_/* $VF was: spr├⌦﻿— */()).charAt(1) == spr_u2026_) {
                  String[] astring1 = new String[2];
                  boolean flag2 = true;
                  astring1[0] = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s1, 0, 2);
                  astring1[1] = s;
                  s = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring1);
                  j = flag;
                  break label110;
               }

               s = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(
                  s1,
                  0,
                  sprraia.spr_u2538__u21C6__uFEFF__u2014_/* $VF was: spr┸⇆﻿— */(s1, '\\', sprraia.spr_u222E__u2022__uFEFF__u2014_/* $VF was: spr∮•﻿— */(s1, sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nU")) + 1)
               );
            }
         }

         j = flag;
      }

      if (j != 0) {
         s = spr_u232B__u232B__uFEFF__u2014_/* $VF was: spr⌫⌫﻿— */(s);
      }

      if (spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(c0) && s.charAt(s.length() - 1) != spr_u201C_) {
         s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, spr_u201C_);
      }

      return s;
   }

   public static void spr_u2013__u2326__uFEFF__u2014_/* $VF was: spr–⌦﻿— */(String s) {
      spr_u00B6_ = s;
      File file1;
      if (!(file1 = new File(spr_u00B6_)).exists()) {
         file1.mkdirs();
      }
   }

   public static String spr_u2579__u2326__uFEFF__u2014_/* $VF was: spr╹⌦﻿— */(String s) {
      if (s != null && s.length() != 0) {
         if (sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, spr_u2019_) != -1) {
            throw new sprquha(
               sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  " \u001d\u0005\u0014\u000e\u0010\u0005Q\n\u0019\b\u0003\b\u0012\u001d\u0014\u001b\u0002I\u0018\u0007Q\u0019\u0010\u001d\u0019G"
               )
            );
         }

         int i;
         return (i = sprraia.spr_u3020__u21C6__uFEFF__u2014_/* $VF was: spr〠⇆﻿— */(s, spr_u203C_)) >= 0 ? sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, i + 1) : s;
      } else {
         return s;
      }
   }

   public static String spr_u322E__u20DE__u2326__uFEFF__u2014_/* $VF was: spr㈮⃞⌦﻿— */(String s) {
      int i;
      int j = i = 2;

      while (j < s.length() && !spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s.charAt(i))) {
         j = ++i;
      }

      if (i < s.length()) {
         j = ++i;

         while (j < s.length() && !spr_u2018__u232B__uFEFF__u2014_/* $VF was: spr‘⌫﻿— */(s.charAt(i))) {
            j = ++i;
         }
      }

      return sprraia.spr_u2551__u21C6__uFEFF__u2014_/* $VF was: spr║⇆﻿— */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 2, i - 2), spr_u2018_, spr_u201C_);
   }

   public static char[] spr_u2440__u232B__uFEFF__u2014_/* $VF was: spr⑀⌫﻿— */() {
      if (sprbcja.spr_u201D_) {
         char[] achar = new char[41];
         boolean flag = true;
         achar[0] = 0;
         achar[1] = 1;
         achar[2] = 2;
         achar[3] = 3;
         achar[4] = 4;
         achar[5] = 5;
         achar[6] = 6;
         achar[7] = 7;
         achar[8] = '\b';
         achar[9] = '\t';
         achar[10] = '\n';
         achar[11] = 11;
         achar[12] = '\f';
         achar[13] = '\r';
         achar[14] = 14;
         achar[15] = 15;
         achar[16] = 16;
         achar[17] = 17;
         achar[18] = 18;
         achar[19] = 19;
         achar[20] = 20;
         achar[21] = 21;
         achar[22] = 22;
         achar[23] = 23;
         achar[24] = 24;
         achar[25] = 25;
         achar[26] = 26;
         achar[27] = 27;
         achar[28] = 28;
         achar[29] = 29;
         achar[30] = 30;
         achar[31] = 31;
         achar[32] = '"';
         achar[33] = '<';
         achar[34] = '>';
         achar[35] = '|';
         achar[36] = ':';
         achar[37] = '*';
         achar[38] = '?';
         achar[39] = '\\';
         achar[40] = '/';
         return achar;
      } else {
         char[] achar1 = new char[2];
         boolean flag1 = true;
         achar1[0] = 0;
         achar1[1] = '/';
         return achar1;
      }
   }

   public static boolean spr_u2547__u2326__uFEFF__u2014_/* $VF was: spr╇⌦﻿— */(String s) {
      if (s != null && s.length() != 0) {
         if (sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, spr_u2019_) != -1) {
            throw new sprquha(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("@:e3n7evj>h$h5}3{%)?gvy7}>'"));
         }

         char c0;
         return (c0 = s.charAt(0)) == spr_u201C_ || c0 == spr_u2018_ || !spr_u2020_ && s.length() > 1 && s.charAt(1) == spr_u2026_;
      } else {
         return false;
      }
   }

   static {
      char[] achar = new char[3];
      boolean flag = true;
      achar[0] = spr_u201C_;
      achar[1] = spr_u2018_;
      achar[2] = spr_u2026_;
      spr_u203C_ = achar;
   }

   public static String spr_u2102__u2326__uFEFF__u2014_/* $VF was: sprℂ⌦﻿— */() {
      String s;
      if (spr_u00B6_ == null && (s = spruwca.spr_u2446__u215B_/* $VF was: spr⑆⅛ */().getAbsolutePath()).length() > 0 && s.charAt(s.length() - 1) != spr_u201C_) {
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = s;
         aobject[1] = spr_u201C_;
         spr_u00B6_ = sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject);
      }

      return spr_u00B6_;
   }

   public static String spr_u222B__u232B__uFEFF__u2014_/* $VF was: spr∫⌫﻿— */(String s) {
      int i = s.length();
      int j = 0;
      byte b0 = 0;
      char c0 = s.charAt(0);
      if (i > 2 && c0 == '\\' && s.charAt(1) == '\\') {
         b0 = 2;
      }

      if (i != 1 || c0 != spr_u201C_ && c0 != spr_u2018_) {
         int k;
         for (int l1 = k = b0; l1 < i; l1 = ++k) {
            char c1;
            if ((c1 = s.charAt(k)) == spr_u201C_ || c1 == spr_u2018_) {
               if (k + 1 == i) {
                  j++;
               } else if ((c1 = s.charAt(k + 1)) == spr_u201C_ || c1 == spr_u2018_) {
                  j++;
               }
            }
         }

         if (j == 0) {
            return s;
         }

         char[] achar1 = new char[i - j];
         boolean flag = true;
         char[] achar = achar1;
         if (b0 != 0) {
            achar[0] = '\\';
            achar[1] = '\\';
         }

         int i1 = b0;
         int l = b0;

         for (int j1 = i1; j1 < i && l < achar.length; j1 = ++i1) {
            char c2;
            if ((c2 = s.charAt(i1)) != spr_u201C_ && c2 != spr_u2018_) {
               achar[l++] = c2;
            } else if (l + 1 != achar.length) {
               achar[l++] = spr_u201C_;
               int k1 = i1;

               while (k1 < i - 1 && ((c2 = s.charAt(i1 + 1)) == spr_u201C_ || c2 == spr_u2018_)) {
                  k1 = ++i1;
               }
            }
         }

         return sprraia.spr_u2159__u21C6__uFEFF__u2014_/* $VF was: spr⅙⇆﻿— */(achar);
      } else {
         return s;
      }
   }
}
