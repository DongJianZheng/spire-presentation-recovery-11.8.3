package com.spire.presentation.packages;

public class sprbzaa implements sprkla {
   private spresaa spr_u201D_;
   private byte[] spr_u2031_;

   public byte[] spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u2031_;
   }

   public sprbzaa(double d0) {
      this.spr_u201D_ = spresaa.spr_u2339_;
      this.spr_u2031_ = sprtzja.spr_u251A__u2447__uFEFF__u2014_/* $VF was: spr┚⑇﻿— */(d0);
   }

   public void spr_u233A__u00AE_/* $VF was: spr⌺® */(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   public sprbzaa(short i) {
      this.spr_u201D_ = spresaa.spr_u233A_;
      byte[] abyte = new byte[4];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      sprtxaa.spr_u233A__u25A4_/* $VF was: spr⌺▤ */(this.spr_u2031_, (short)i);
   }

   public void spr_u2446__u25A5_/* $VF was: spr⑆▥ */(spresaa spresaa) {
      this.spr_u201D_ = spresaa;
   }

   public sprbzaa(String s) throws Exception {
      this.spr_u201D_ = spresaa.spr_u2046_;
      int i = s.length() + 1;
      sprpdja sprpdja = new sprpdja();
      sprfgja a;
      (a = new sprfgja(sprpdja)).spr_u2121__u251A_/* $VF was: spr℡┚ */(i);
      if (i % 2 == 1) {
         i++;
      }

      byte[] abyte2 = new byte[i * 2];
      boolean flag = true;
      byte[] abyte = abyte2;
      byte[] ax;
      System.arraycopy(ax = sprszca.spr_u2545__u215C_/* $VF was: spr╅⅜ */(1200).spr_u2557__u2513_/* $VF was: spr╗┓ */(s), 0, abyte, 0, ax.length);
      a.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte);
      a.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      this.spr_u2031_ = sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Object spr_u25A0__u25A5_/* $VF was: spr■▥ */(sprbzaa sprbzaa, int i) {
      switch (sprnsaa.spr_u2031_[sprbzaa.spr_u2583_/* $VF was: spr▃ */().ordinal()]) {
         case 1:
         case 2:

            Object object = null;
            return null;
         case 3:
            return sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(sprbzaa.spr_u2534__u00AE_/* $VF was: spr┴® */(), 0);
         case 4:
            return sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(sprbzaa.spr_u2534__u00AE_/* $VF was: spr┴® */(), 0);
         case 5:
            long a = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(sprbzaa.spr_u2534__u00AE_/* $VF was: spr┴® */(), 0);
            long k = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(sprbzaa.spr_u2534__u00AE_/* $VF was: spr┴® */(), 4);

            try {
               return sprgtja.spr_u2339__u2440__uFEFF__u2014_/* $VF was: spr⌹⑀﻿— */(k << 32 | a & 4294967295L);
            } catch (Exception exception1) {
               spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception1);
               return sprgtja.spr_u2339__u2440__uFEFF__u2014_/* $VF was: spr⌹⑀﻿— */(0L);
            }
         case 6:
         case 7:
            if (sprbzaa.spr_u2583_/* $VF was: spr▃ */() == spresaa.spr_u2046_) {
               i = 1200;
            }

            int l = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(sprbzaa.spr_u2534__u00AE_/* $VF was: spr┴® */(), 0);

            try {
               String s1;
               String s2 = s1 = sprszca.spr_u2545__u215C_/* $VF was: spr╅⅜ */(i)
                  .spr_u252C__u215B_/* $VF was: spr┬⅛ */(sprbzaa.spr_u2534__u00AE_/* $VF was: spr┴® */(), 4, sprbzaa.spr_u2534__u00AE_/* $VF was: spr┴® */().length - 4);
               int a__local87_20 = s2.length();
               int ax;
               return (ax = s2.indexOf(0)) < 0 ? s1 : sprraia.spr_u00A7__u222B__uFEFF__u2014_/* $VF was: spr§∫﻿— */(s1, ax, a__local87_20 - ax);
            } catch (Exception exception) {
               spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
               Object a__local92_23 = "";
               return "";
            }
         case 8:
            return sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(sprbzaa.spr_u2534__u00AE_/* $VF was: spr┴® */(), 0) != 0L;
         case 9:
         default:
            byte[] abyte1 = new byte[sprbzaa.spr_u2534__u00AE_/* $VF was: spr┴® */().length];
            boolean flag = true;
            byte[] abyte = abyte1;
            System.arraycopy(sprbzaa.spr_u2534__u00AE_/* $VF was: spr┴® */(), 0, abyte, 0, abyte.length);
            return abyte;
      }
   }

   public spresaa spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u201D_;
   }

   public sprbzaa(int i) {
      this.spr_u201D_ = spresaa.spr_u21A0_;
      byte[] abyte = new byte[4];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      sprtxaa.spr_u21C7__u25A4_/* $VF was: spr⇇▤ */(this.spr_u2031_, i);
   }

   @Override
   public byte[] spr_u244A__u2122_/* $VF was: spr⑊™ */() throws Exception {
      sprpdja sprpdja = new sprpdja();
      sprfgja a = new sprfgja(sprpdja);
      a.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */());
      a.spr_u251B__u2517_/* $VF was: spr┛┗ */(0);
      a.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u2031_);
      int ax;
      if ((ax = (int)sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */() % 4) > 0) {
         byte[] abyte = new byte[ax];
         boolean flag = true;
         a.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte);
      }

      a.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }

   public sprbzaa(boolean i) {
      this.spr_u201D_ = spresaa.spr_uFEFF__u2014_;
      byte[] abyte = new byte[4];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      sprtxaa.spr_u21C7__u25A4_/* $VF was: spr⇇▤ */(this.spr_u2031_, i ? 65535 : 0);
   }

   public sprbzaa(String s, boolean i) throws Exception {
      int j = s.length() + 1;
      sprpdja sprpdja = new sprpdja();
      sprfgja a;
      (a = new sprfgja(sprpdja)).spr_u2121__u251A_/* $VF was: spr℡┚ */(j);
      if (j % 2 == 1) {
         j++;
      }

      byte[] abyte;
      sprfgja sprfgjax;
      if (i) {
         this.spr_u201D_ = spresaa.spr_u2046_;
         byte[] abyte4 = new byte[j * 2];
         boolean flag1 = true;
         abyte = abyte4;
         byte[] ax;
         System.arraycopy(ax = sprszca.spr_u2545__u215C_/* $VF was: spr╅⅜ */(1200).spr_u2557__u2513_/* $VF was: spr╗┓ */(s), 0, abyte, 0, ax.length);
         sprfgjax = a;
      } else {
         this.spr_u201D_ = spresaa.spr_u06E9_;
         byte[] abyte3 = new byte[j];
         boolean flag = true;
         abyte = abyte3;
         byte[] abyte2;
         System.arraycopy(abyte2 = sprszca.spr_u2545__u215C_/* $VF was: spr╅⅜ */(1251).spr_u2557__u2513_/* $VF was: spr╗┓ */(s), 0, abyte, 0, abyte2.length);
         sprfgjax = a;
      }

      sprfgjax.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte);
      a.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      this.spr_u2031_ = sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }

   public sprbzaa(sprczaa sprczaa) {
      this.spr_u201D_ = spresaa.spr_u00B6_;
      byte[] a = sprczaa.spr_u2556__u00A9_/* $VF was: spr╖© */();
      this.spr_u2031_ = sprtxaa.spr_u322C__u20DD__u25A5_/* $VF was: spr㈬⃝▥ */(a, 0, a.length);
   }

   public sprbzaa(byte[] abyte) {
      this.spr_u201D_ = spresaa.spr_u2553__u25A5_/* $VF was: spr╓▥ */(sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(abyte, 0));
      this.spr_u2031_ = sprtxaa.spr_u322C__u20DD__u25A5_/* $VF was: spr㈬⃝▥ */(abyte, 4, abyte.length - 4);
   }

   public sprbzaa(sprgtja sprgtja) {
      this.spr_u201D_ = spresaa.spr_u2326_;
      byte[] abyte = new byte[8];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      sprgtja sprgtjax = sprgtja;
      if (sprgtja.spr_u2533__u2440__uFEFF__u2014_/* $VF was: spr┳⑀﻿— */(sprgtja, sprgtja.spr_u2339__u2440__uFEFF__u2014_/* $VF was: spr⌹⑀﻿— */(0L))) {
         sprgtjax = sprgtja.spr_u2339__u2440__uFEFF__u2014_/* $VF was: spr⌹⑀﻿— */(0L);
      }

      sprtxaa.spr_u25CD__u25A5_/* $VF was: spr◍▥ */(this.spr_u2031_, sprgtjax.spr_u201C__u2444__uFEFF__u2014_/* $VF was: spr“⑄﻿— */());
   }

   public sprbzaa(float f) {
      this.spr_u201D_ = spresaa.spr_u201D_;
      this.spr_u2031_ = sprtzja.spr_u2159__u2446__uFEFF__u2014_/* $VF was: spr⅙⑆﻿— */(f);
   }
}
