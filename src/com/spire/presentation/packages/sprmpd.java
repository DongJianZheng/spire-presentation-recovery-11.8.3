package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprmpd {
   private sprere spr_u201C_;
   private sprije spr_u2018_;
   private byte[] spr_u2020_;
   private sprere spr_u2026_;
   public spryxd spr_u203C_;
   public sprnte spr_u201D_;
   private sprzsd spr_u2031_;

   public sprmpd(byte[] abyte) throws sprlqd {
      this(sprerd.spr_u2327__u21A0_/* $VF was: spr⌧↠ */(abyte));
   }

   public sprije spr_u2500__u21A0_/* $VF was: spr─↠ */() {
      return this.spr_u2018_;
   }

   public sprmpd(byte[] abyte, spraa spraa) throws sprlqd {
      this(sprerd.spr_u2327__u21A0_/* $VF was: spr⌧↠ */(abyte), spraa);
   }

   public sprvte spr_u253D__u21A0_/* $VF was: spr┽↠ */() {
      return this.spr_u2026_ == null ? null : new sprvte(this.spr_u2026_);
   }

   public spryxd spr_u06E9__u21A0_/* $VF was: spr۩↠ */() {
      return this.spr_u203C_;
   }

   public sprmpd(sprnte sprnte, spraa spraa) throws sprlqd {
      this.spr_u201D_ = sprnte;
      sprlle sprlle;
      if ((sprlle = com.spire.presentation.packages.sprlle.spr_u2531__u201C_/* $VF was: spr┱“ */(sprnte.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */())).spr_u2595__u21A0_/* $VF was: spr▕↠ */() != null) {
         this.spr_u2031_ = new sprzsd(sprlle.spr_u2595__u21A0_/* $VF was: spr▕↠ */());
      }

      sprere sprere = sprlle.spr_u06E9__u21A0_/* $VF was: spr۩↠ */();
      this.spr_u2018_ = sprlle.spr_u2500__u21A0_/* $VF was: spr─↠ */();
      this.spr_u2026_ = sprlle.spr_u253D__u21A0_/* $VF was: spr┽↠ */();
      this.spr_u2020_ = sprlle.spr_u2444_/* $VF was: spr⑄ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
      this.spr_u201C_ = sprlle.spr_u2023__u21A0_/* $VF was: spr‣↠ */();
      sprnte sprntex = sprlle.spr_u257E__u21C6_/* $VF was: spr╾⇆ */();
      sprard sprard = new sprard(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprntex.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
      if (this.spr_u2026_ != null) {
         if (spraa == null) {
            throw new sprlqd(
               spryky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u001cr\u0019;\u001a7\u000e&]1\u001c>\u001e'\u00113\t=\u000fr\r \u0012$\u00146\u0018 ];\u000er\u000f7\f'\u0014 \u00186];\u001br\u001c'\t:\u0018<\t;\u001e3\t7\u0019r\u001c&\t \u00140\b&\u0018!]3\u000f7]\"\u000f7\u000e7\u0013&"
               )
            );
         }

         try {
            sprrqd sprrqd = new sprrqd(spraa.spr_u2446_/* $VF was: spr⑆ */(sprlle.spr_u2555__u2013_/* $VF was: spr╕– */()), sprard);
            this.spr_u203C_ = sprhqd.spr_u2550__u21A0_/* $VF was: spr═↠ */(sprere, this.spr_u2018_, sprrqd, new sprjvd(this));
         } catch (sprfya sprfya) {
            throw new sprlqd(
               new StringBuilder()
                  .insert(0, sprkkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y-M!@&\f7CcO1I\"X&\f'E$I0XcO\"@ Y/M7C1\u0016c"))
                  .append(sprfya.getMessage())
                  .toString(),
               sprfya
            );
         }
      } else {
         sprcqd sprcqd = new sprcqd(this.spr_u2018_, sprard);
         this.spr_u203C_ = sprhqd.spr_u2514__u21A0_/* $VF was: spr└↠ */(sprere, this.spr_u2018_, sprcqd);
      }
   }

   public sprmpd(InputStream inputstream) throws sprlqd {
      this(sprerd.spr_u2532__u21A0_/* $VF was: spr┲↠ */(inputstream));
   }

   public sprmpd(sprnte sprnte) throws sprlqd {
      this(sprnte, null);
   }

   public byte[] spr_u2543__u21A1_/* $VF was: spr╃↡ */() {
      try {
         return this.spr_u2545__u21A0_/* $VF was: spr╅↠ */(this.spr_u2018_.spr_u25D1_/* $VF was: spr◑ */());
      } catch (Exception exception) {
         throw new RuntimeException(
            new StringBuilder()
               .insert(
                  0,
                  spryky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0018*\u001e7\r&\u0014=\u0013r\u001a7\t&\u0014<\u001ar\u0018<\u001e \u0004\"\t;\u0012<]\"\u001c \u001c?\u0018&\u0018 \u000er"
                  )
               )
               .append(exception)
               .toString()
         );
      }
   }

   public sprvte spr_u2023__u21A0_/* $VF was: spr‣↠ */() {
      return this.spr_u201C_ == null ? null : new sprvte(this.spr_u201C_);
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */();
   }

   public sprmpd(InputStream inputstream, spraa spraa) throws sprlqd {
      this(sprerd.spr_u2532__u21A0_/* $VF was: spr┲↠ */(inputstream), spraa);
   }

   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2020_);
   }

   public String spr_u2020__u21A0_/* $VF was: spr†↠ */() {
      return this.spr_u2018_.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   public byte[] spr_u250D__u21A0_/* $VF was: spr┍↠ */() {
      return this.spr_u2026_ != null
         ? sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(
               this.spr_u253D__u21A0_/* $VF was: spr┽↠ */().spr_u257A__u222B_/* $VF was: spr╺∫ */(sproi.spr_u201D_).spr_u251B__u21C6_/* $VF was: spr┛⇆ */().spr_u2026__u222B_/* $VF was: spr…∫ */(0)
            )
            .spr_u222D__u21C6_/* $VF was: spr∭⇆ */()
         : null;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 3 << 1;
      int k1 = 5 << 3 ^ 2 ^ 5;
      int l1 = 4 << 3 ^ 4;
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

   public sprzsd spr_u2595__u21A0_/* $VF was: spr▕↠ */() {
      return this.spr_u2031_;
   }

   public sprnte spr_u2583__u21A0_/* $VF was: spr▃↠ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprere spr_u2506__u21A0_(com.spire.presentation.packages.sprmpd arg0) {
      com.spire.presentation.packages.sprere recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }

   private byte[] spr_u2545__u21A0_(com.spire.presentation.packages.spra arg0) throws java.io.IOException {
      if (arg0 == null) {
         return (byte[])(null);
      } else {
         com.spire.presentation.packages.sprvva recoveredValue0 = ((com.spire.presentation.packages.spra)(arg0)).spr_u201C_();
         byte[] recoveredValue1 = ((com.spire.presentation.packages.sprvva)(recoveredValue0)).spr_u2018_();
         return (byte[])(recoveredValue1);
      }
   }
}
