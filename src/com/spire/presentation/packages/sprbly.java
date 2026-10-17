package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class sprbly {
   public static final int spr_u2021_ = 64;
   public static final int spr_u2022_ = 2;
   public static final int spr_u00AE_ = 8;
   public static final int spr_u00A9_ = 512;
   public static final int spr_u2019_ = 128;
   public static final int spr_u00B6_ = 12;
   public static final int spr_u201C_ = 2048;
   public static final int spr_u2018_ = 32;
   public static final int spr_u2020_ = 16;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 1024;
   public static final int spr_u201D_ = 256;
   public static final int spr_u2031_ = 4;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("nJFMY").equals(s)) {
         return 1;
      } else if (sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\f:\b7").equals(s)) {
         return 2;
      } else if (sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("yY]J@Y[[A").equals(s)) {
         return 4;
      } else if (sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u0001?\u0001'\u00017").equals(s)) {
         return 8;
      } else if (sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("fTLgzPHHL").equals(s)) {
         return 16;
      } else if (sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0005%\u0001\f)2\u0017'\u0001!").equals(s)) {
         return 32;
      } else if (sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("~EQYga").equals(s)) {
         return 64;
      } else if (sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"?\r#;\u0005").equals(s)) {
         return 128;
      } else if (sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("jWGVL[]W[").equals(s)) {
         return 256;
      } else if (sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0005%\u0001\f%=\u0007;\u000b!").equals(s)) {
         return 512;
      } else if (sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("zH[B_[W\\VM").equals(s)) {
         return 1024;
      } else if (sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */(",2\u00126;\u0000\u0014'").equals(s)) {
         return 2048;
      } else {
         throw new IllegalArgumentException(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("mGSGW^V\tkAYY]oTH_Z\u0018GYD]\u0007"));
      }
   }

   public static int spr_u3027__u2501_/* $VF was: spr〧━ */(Set<String> set) {
      int i = 0;

      Iterator a;
      for (Iterator iterator1 = a = set.iterator(); iterator1.hasNext(); iterator1 = a) {
         String s = (String)a.next();
         i |= spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(s);
      }

      return i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 2 << 1;
      int l1 = 5 << 3 ^ 2;
      int i2 = 5 << 4 ^ 2 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      Set set = new HashSet();
      if ((1 & i) == 1) {
         set.add(sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u0016<\u0011#"));
      }

      if ((2 & i) == 2) {
         set.add(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("jP@TM"));
      }

      if ((4 & i) == 4) {
         set.add(sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003\u0005'\u0016:\u0005!\u0007;"));
      }

      if ((8 & i) == 8) {
         set.add(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("m]E]]]M"));
      }

      if ((16 & i) == 16) {
         set.add(sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\b6;\u0000\f2\u00146"));
      }

      if ((32 & i) == 32) {
         set.add(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("aY_]vuHK]]["));
      }

      if ((64 & i) == 64) {
         set.add(sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"?\r#;\u001b"));
      }

      if ((128 & i) == 128) {
         set.add(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("~EQYg\u007f"));
      }

      if ((256 & i) == 256) {
         set.add(sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u000b=\n6\u0007'\u000b!"));
      }

      if ((512 & i) == 512) {
         set.add(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("aY_]vyG[AW["));
      }

      if ((1024 & i) == 1024) {
         set.add(sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("&2\u00078\u0003!\u000b&\n7"));
      }

      if ((2048 & i) == 2048) {
         set.add(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("pHNLgzH]"));
      }

      return set;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 1:

            return sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u0016<\u0011#");
         case 2:
            return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("jP@TM");
         case 4:
            return sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003\u0005'\u0016:\u0005!\u0007;");
         case 8:
            return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("m]E]]]M");
         case 16:
            return sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("+?\u0001\u0000\f2\u00146");
         case 32:
            return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("pHNLuHK]][");
         case 64:
            return sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\b:\u0014\u001b");
         case 128:
            return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("oT@H\u007f");
         case 256:
            return sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u000b=\n6\u0007'\u000b!");
         case 512:
            return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("pHNLyG[AW[");
         case 1024:
            return sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("&2\u00078\u0003!\u000b&\n7");
         case 2048:
            return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("aY_]zH]");
         default:
            return sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\n8\n<\u0013=D\u0000\f2\u00146\"?\u00054\u0017s\u00122\b&\u0001}");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 1:

            return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("nJFMY");
         case 2:
            return sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\f:\b7");
         case 4:
            return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("yY]J@Y[[A");
         case 8:
            return sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u0001?\u0001'\u00017");
         case 16:
            return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("fTLgzPHHL");
         case 32:
            return sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0005%\u0001\f)2\u0017'\u0001!");
         case 64:
            return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("~EQYga");
         case 128:
            return sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"?\r#;\u0005");
         case 256:
            return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("jWGVL[]W[");
         case 512:
            return sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0005%\u0001\f%=\u0007;\u000b!");
         case 1024:
            return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("zH[B_[W\\VM");
         case 2048:
            return sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */(",2\u00126;\u0000\u0014'");
         default:
            return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("|VBVFOG\u0018zPHHL~EYNK\tNHT\\]\u0007");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new int[]{1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, 2048};
   }
}
