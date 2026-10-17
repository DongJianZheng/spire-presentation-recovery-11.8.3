package com.spire.presentation.packages;

import java.util.Iterator;

public class sprkoaa implements sprkla {
   private spragp spr_u201D_;
   private int spr_u2031_ = 1252;

   public sprkoaa() {
      this.spr_u201D_ = sprigka.spr_u2551__u2444__uFEFF__u2014_/* $VF was: spr║⑄﻿— */();
      this.spr_u2031_ = 1200;
   }

   public spragp spr_u2510__u2013_/* $VF was: spr┐– */() {
      return this.spr_u201D_;
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u201D_.size() == 0;
   }

   @Override
   public byte[] spr_u244A__u2122_/* $VF was: spr⑊™ */() throws Exception {
      sprpdja sprpdja = new sprpdja();
      sprfgja sprfgja;
      (sprfgja = new sprfgja(sprpdja)).spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u201D_.size());
      Iterator a;
      Iterator iterator1 = a = this.spr_u201D_.iterator();

      while (iterator1.hasNext()) {
         sprnyja sprnyja = (sprnyja)a.next();
         sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */((Long)sprnyja.getValue());
         String ax = (String)sprnyja.getKey();
         int axx;
         sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(axx = ax.length() + 1);
         if ((this.spr_u2031_ & 65535) == 1200) {
            if (axx % 2 == 1) {
               axx++;
            }

            axx += axx;
         }

         byte[] abyte2 = new byte[axx];
         boolean flag = true;
         byte[] abyte = abyte2;
         byte[] axxx;
         System.arraycopy(axxx = sprszca.spr_u2545__u215C_/* $VF was: spr╅⅜ */(this.spr_u2031_ & 65535).spr_u2557__u2513_/* $VF was: spr╗┓ */(ax), 0, abyte, 0, axxx.length);
         iterator1 = a;
         sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte);
      }

      int j;
      if ((j = (int)sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */() % 4) > 0) {
         byte[] abyte3 = new byte[j];
         boolean flag1 = true;
         sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte3);
      }

      sprfgja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }

   public sprkoaa(byte[] abyte, int i) {
      this.spr_u201D_ = sprigka.spr_u2551__u2444__uFEFF__u2014_/* $VF was: spr║⑄﻿— */();
      this.spr_u2031_ = i;
      int j = (int)sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, 0);
      int k = 4;

      int a;
      for (int j2 = a = 0; j2 < j; j2 = a) {
         long ax = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, k);
         int l1 = k + 8;
         long axx = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, k + 4);
         StringBuilder stringbuilder = new StringBuilder((int)(axx & 4294967295L));

         int axxx;
         for (int i2 = axxx = 0; i2 < (axx & 4294967295L); i2 = ++axxx) {
            if ((i & 65535) == 1200) {
               stringbuilder.append((char)sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(abyte, l1 + axxx * 2));
            } else {
               sprszca sprszca = com.spire.presentation.packages.sprszca.spr_u2545__u215C_/* $VF was: spr╅⅜ */(i & 65535);
               byte[] abyte1 = new byte[1];
               boolean flag = true;
               abyte1[0] = abyte[l1 + axxx];
               stringbuilder.append(sprszca.spr_u2449__u215C_/* $VF was: spr⑉⅜ */(abyte1));
            }
         }

         StringBuilder stringbuilder1 = stringbuilder;

         while (stringbuilder1.charAt(stringbuilder.length() - 1) == 0) {
            stringbuilder1 = stringbuilder;
            stringbuilder.setLength(stringbuilder.length() - 1);
         }

         sprkoaa sprkoaa;
         if ((i & 65535) == 1200) {
            if ((axx & 4294967295L) % 2L == 1L) {
               axx++;
            }

            k = l1 + (int)((axx & 4294967295L) + (axx & 4294967295L));
            sprkoaa = this;
         } else {
            k = l1 + (int)(axx & 4294967295L);
            sprkoaa = this;
         }

         spragp spragp = sprkoaa.spr_u201D_;
         String s = stringbuilder.toString();
         a++;
         spragp.spr_u257A__u00AC_/* $VF was: spr╺¬ */(s, ax);
      }
   }
}
