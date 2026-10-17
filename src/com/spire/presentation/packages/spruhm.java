package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Random;

public abstract class spruhm {
   public static byte[] spr_u2542__u2501_/* $VF was: spr╂━ */(spreuh spreuh) {
      spreuh spreuhx = spreuh.spr_u253D__u203C_/* $VF was: spr┽‼ */();
      sprlsh sprlshx = spreuhx.spr_u25A8__u203B_/* $VF was: spr▨※ */();
      byte[] abyte = sprlshx.spr_u2018_/* $VF was: spr‘ */();
      if (!sprlshx.spr_u21AE_/* $VF was: spr↮ */()) {
         if (spr_u2519__u2501_/* $VF was: spr┙━ */(spreuhx.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2542__u233B_/* $VF was: spr╂⌻ */(sprlshx)).spr_u224C_/* $VF was: spr≌ */()) {
            abyte[abyte.length - 1] = (byte)(abyte[abyte.length - 1] | 1);
            return abyte;
         }

         abyte[abyte.length - 1] = (byte)(abyte[abyte.length - 1] & 254);
      }

      return abyte;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 3;
      int k1 = 4 << 3;
      int l1 = 4 << 4 ^ 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static spreuh spr_u2586__u2501_/* $VF was: spr▆━ */(sprgxh sprgxh, byte[] abyte) {
      sprlsh sprlshxxxxx = sprgxh.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger.valueOf(abyte[abyte.length - 1] & 1));
      sprlsh sprlshx;
      if (!spr_u2519__u2501_/* $VF was: spr┙━ */(sprlshx = sprgxh.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(new BigInteger(1, abyte))).equals(sprgxh.spr_u2026__u00A9_/* $VF was: spr…© */())) {
         sprlshx = sprlshx.spr_u2592__u203C_/* $VF was: spr▒‼ */();
      }

      sprlsh sprlshxx = null;
      sprlsh sprlshxxx;
      if (sprlshx.spr_u21AE_/* $VF was: spr↮ */()) {
         sprlshxxx = sprlshxx = sprgxh.spr_u2512__u00AC_/* $VF was: spr┒¬ */().spr_u2505__u203C_/* $VF was: spr┅‼ */();
      } else {
         sprlsh sprlshxxxx = sprlshx.spr_u2584__u2021_/* $VF was: spr▄‡ */()
            .spr_u233A_/* $VF was: spr⌺ */()
            .spr_u244A__u233C_/* $VF was: spr⑊⌼ */(sprgxh.spr_u2512__u00AC_/* $VF was: spr┒¬ */())
            .spr_u2020__u233C_/* $VF was: spr†⌼ */(sprgxh.spr_u2026__u00A9_/* $VF was: spr…© */())
            .spr_u2020__u233C_/* $VF was: spr†⌼ */(sprlshx);
         sprlsh candidate = spr_u2530__u2501_/* $VF was: spr┰━ */(sprgxh, sprlshxxxx);
         if (candidate != null) {
            if (!spr_u2519__u2501_/* $VF was: spr┙━ */(candidate).equals(candidate)) {
               candidate = candidate.spr_u2592__u203C_/* $VF was: spr▒‼ */();
            }

            sprlshxx = sprlshx.spr_u244A__u233C_/* $VF was: spr⑊⌼ */(candidate);
         }

         sprlshxxx = sprlshxx;
      }

      if (sprlshxxx == null) {
         throw new IllegalArgumentException(sprudda.spr_u2156__u201C_/* $VF was: spr⅖“ */("f3Y<C4K}_2F3[}L2B-]8\\.F2A"));
      } else {
         return sprgxh.spr_u2103__u203B_/* $VF was: spr℃※ */(sprlshx.spr_u2158__u203C_/* $VF was: spr⅘‼ */(), sprlshxx.spr_u2158__u203C_/* $VF was: spr⅘‼ */());
      }
   }

   private static sprlsh spr_u2530__u2501_(sprgxh group, sprlsh value) {
      if (value.spr_u21AE_()) return value;
      sprlsh generator = group.spr_u2158__u2042_(sprck.spr_u2020_);
      sprlsh power = null;
      sprlsh check;
      Random random = new Random();
      int bitLength = value.spr_u2588_();
      do {
         sprlsh factor = group.spr_u2158__u2042_(new BigInteger(bitLength, random));
         power = generator;
         sprlsh current = value;
         for (int i = 1; i <= bitLength - 1; i++) {
            sprlsh next = current.spr_u2584__u2021_();
            power = power.spr_u2584__u2021_().spr_u2020__u233C_(next.spr_u244A__u233C_(factor));
            current = next.spr_u2020__u233C_(value);
         }
         if (current.spr_u21AE_()) continue;
      } while ((check = power.spr_u2584__u2021_().spr_u2020__u233C_(power)).spr_u21AE_());
      return power;
   }

   private static sprlsh spr_u2519__u2501_(sprlsh value) {
      sprlsh result = value;
      for (int i = 1; i < value.spr_u2588_(); i++) {
         result = result.spr_u2584__u2021_().spr_u2020__u233C_(value);
      }
      return result;
   }
}
