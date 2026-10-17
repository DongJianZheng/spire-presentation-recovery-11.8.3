package com.spire.presentation.packages;

public class sprlsca implements sproja {
   private static char[] spr_u2026_;
   private static char[] spr_u203C_;
   public static sprlsca spr_u201D_ = new sprlsca();
   private static char[] spr_u2031_;

   @Override
   public String spr_u232B__u2026_/* $VF was: spr⌫… */(String s, int i) {
      StringBuilder stringbuilder = new StringBuilder();
      if (i > 1000000000) {
         this.spr_u252A__u2156_/* $VF was: spr┪⅖ */(stringbuilder, i / 1000000000);
         stringbuilder.append('׳');
      }

      if ((i = i % 1000000000) > 1000000) {
         this.spr_u252A__u2156_/* $VF was: spr┪⅖ */(stringbuilder, i / 1000000);
         stringbuilder.append('׳');
      }

      if ((i = i % 1000000) > 1000) {
         this.spr_u252A__u2156_/* $VF was: spr┪⅖ */(stringbuilder, i / 1000);
         stringbuilder.append('׳');
      }

      if ((i = i % 1000) > 0) {
         this.spr_u252A__u2156_/* $VF was: spr┪⅖ */(stringbuilder, i);
      }

      StringBuilder stringbuilder1;
      if (stringbuilder.length() < 2) {
         stringbuilder1 = stringbuilder;
         stringbuilder.append('\'');
      } else {
         stringbuilder1 = stringbuilder;
         stringbuilder.insert(stringbuilder.length() - 1, '"');
      }

      return stringbuilder1.toString();
   }

   static {
      char[] achar = new char[4];
      boolean flag = true;
      achar[0] = 1511;
      achar[1] = 1512;
      achar[2] = 1513;
      achar[3] = 1514;
      spr_u2026_ = achar;
      achar = new char[9];
      flag = true;
      achar[0] = 1497;
      achar[1] = 1499;
      achar[2] = 1500;
      achar[3] = 1502;
      achar[4] = 1504;
      achar[5] = 1505;
      achar[6] = 1506;
      achar[7] = 1508;
      achar[8] = 1510;
      spr_u2031_ = achar;
      achar = new char[9];
      flag = true;
      achar[0] = 1488;
      achar[1] = 1489;
      achar[2] = 1490;
      achar[3] = 1491;
      achar[4] = 1492;
      achar[5] = 1493;
      achar[6] = 1494;
      achar[7] = 1495;
      achar[8] = 1496;
      spr_u203C_ = achar;
   }

   private void spr_u252A__u2156_(StringBuilder sb, int value) {
      int a;
      for(int var10000 = a = value / 100; var10000 > 4; var10000 = a) {
         a -= 4;
         sb.append(spr_u2026_[3]);
      }

      if (a > 0) {
         sb.append(spr_u2026_[a - 1]);
      }

      if ((value = value % 100) != 15 && value != 16) {
         if ((a = value / 10) > 0) {
            sb.append(spr_u2031_[a - 1]);
         }

         if ((a = value % 10) > 0) {
            sb.append(spr_u203C_[a - 1]);
         }

      } else {
         sprghha.spr_u2018__u21C6__uFEFF__u2014_(sb, value == 15 ? sprlfk.spr_u2156__u201C_("\u05fb։") : sprbfc.spr_u2156__u201C_("ׅׅ"));
      }
   }
}
