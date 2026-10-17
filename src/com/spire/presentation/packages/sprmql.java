package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprmql extends sprvye {
   private sprnpl spr_u00A9_;
   private sprjpm spr_u2019_;
   private boolean spr_u00B6_;
   private boolean spr_u201C_ = true;
   private sprddm spr_u2018_;
   private sprjpm spr_u2020_;
   private spridn spr_u2026_;
   public sprbyl spr_u203C_;
   public sprlkm spr_u201D_ = new sprlkm((sprqp)super.spr_u2031_.spr_u2591__u222B_/* $VF was: spr░∫ */(16));
   private byte[] spr_u2031_;

   public sprmql(byte[] abyte) throws sprlyl, IOException {
      this(new ByteArrayInputStream(abyte));
   }

   public sprbyl spr_u06E9__u21A0_/* $VF was: spr۩↠ */() {
      return this.spr_u203C_;
   }

   public sprjpm spr_u2023__u21A0_/* $VF was: spr‣↠ */() throws IOException {
      if (this.spr_u2020_ == null && this.spr_u00B6_) {
         sprzy sprzyx = this.spr_u201D_.spr_u2023__u21A0_/* $VF was: spr‣↠ */();
         this.spr_u00B6_ = false;
         if (sprzyx != null) {
            sprrvm sprrvm = new sprrvm();
            sprzy sprzyx__local33_19 = sprzyx;

            sprco sprco;
            while ((sprco = sprzyx__local33_19.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) != null) {
               sprqp sprqp = (sprqp)sprco;
               sprzyx__local33_19 = sprzyx__local33_19;
               sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprqp.spr_u201C_/* $VF was: spr“ */());
            }

            this.spr_u2020_ = new sprjpm(new sprocn(sprrvm));
         }
      }

      return this.spr_u2020_;
   }

   public sprmql(InputStream inputstream) throws sprlyl, IOException {
      this(inputstream, null);
   }

   public sprnpl spr_u2595__u21A0_/* $VF was: spr▕↠ */() {
      return this.spr_u00A9_;
   }

   public sprmql(InputStream inputstream, sprlj sprlj) throws sprlyl, IOException {
      super(inputstream);
      sprpnm sprpnm;
      if ((sprpnm = this.spr_u201D_.spr_u2595__u21A0_/* $VF was: spr▕↠ */()) != null) {
         this.spr_u00A9_ = new sprnpl(sprpnm);
      }

      spridn spridn = com.spire.presentation.packages.spridn.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u06E9__u21A0_/* $VF was: spr۩↠ */().spr_u201C_/* $VF was: spr“ */());
      this.spr_u2018_ = this.spr_u201D_.spr_u2500__u21A0_/* $VF was: spr─↠ */();
      sprddm sprddm;
      if ((sprddm = this.spr_u201D_.spr_u2555__u2013_/* $VF was: spr╕– */()) != null) {
         if (sprlj == null) {
            throw new sprlyl(sprhyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\tq@rLf]5JtEv\\yHaFg\te[z_|Mp[5@f\tgLd\\|[pM5@s\tt\\aApGa@vHaLq\tt]a[|K`]pZ5HgL5YgLfL{]"));
         }

         sprjvm sprjvm = this.spr_u201D_.spr_u257E__u21C6_/* $VF was: spr╾⇆ */();
         sprytl sprytl = new sprytl(((sprme)sprjvm.spr_u2591__u222B_/* $VF was: spr░∫ */(4)).spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */());

         try {
            sprwpl sprwpl = new sprwpl(sprlj.spr_u2013__u00AC_/* $VF was: spr–¬ */(sprddm), sprjvm.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */(), sprytl);
            this.spr_u203C_ = sprvwl.spr_u2500__u246B_/* $VF was: spr─⑫ */(spridn, this.spr_u2018_, sprwpl, new sprful(this));
         } catch (sprhjg sprhjg) {
            throw new sprlyl(
               new StringBuilder().insert(0, sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("${0w=pqa>52g4t%pqq8r4f%52t=v$y0a>gk5")).append(sprhjg.getMessage()).toString(),
               sprhjg
            );
         }
      } else {
         sprjvm sprjvmx = this.spr_u201D_.spr_u257E__u21C6_/* $VF was: spr╾⇆ */();
         sprytl sprytlx = new sprytl(((sprme)sprjvmx.spr_u2591__u222B_/* $VF was: spr░∫ */(4)).spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */());
         spriwl spriwl = new spriwl(this.spr_u2018_, sprjvmx.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */(), sprytlx);
         this.spr_u203C_ = sprvwl.spr_u257B__u244A_/* $VF was: spr╻⑊ */(spridn, this.spr_u2018_, spriwl);
      }
   }

   public sprddm spr_u2500__u21A0_/* $VF was: spr─↠ */() {
      return this.spr_u2018_;
   }

   public byte[] spr_u2444_/* $VF was: spr⑄ */() throws IOException {
      if (this.spr_u2031_ == null) {
         this.spr_u253D__u21A0_/* $VF was: spr┽↠ */();
         this.spr_u2031_ = this.spr_u201D_.spr_u2444_/* $VF was: spr⑄ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
      }

      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public byte[] spr_u250D__u21A0_/* $VF was: spr┍↠ */() {
      return this.spr_u2019_ != null
         ? sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2019_.spr_u250F__u2501_/* $VF was: spr┏━ */(sprqy.spr_u2020_).spr_u251B__u21C6_/* $VF was: spr┛⇆ */().spr_u2026__u222B_/* $VF was: spr…∫ */(0))
            .spr_u222D__u21C6_/* $VF was: spr∭⇆ */()
         : null;
   }

   public byte[] spr_u2543__u21A1_/* $VF was: spr╃↡ */() {
      try {
         return this.spr_u2592__u246B_/* $VF was: spr▒⑫ */(this.spr_u2018_.spr_u25D1_/* $VF was: spr◑ */());
      } catch (Exception exception) {
         throw new RuntimeException(
            new StringBuilder().insert(0, sprhyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("pQvLe]|F{\trLa]|Gr\tpGv[lYa@zG5Yt[tDp]p[f\t")).append(exception).toString()
         );
      }
   }

   public String spr_u2020__u21A0_/* $VF was: spr†↠ */() {
      return this.spr_u2018_.spr_u250F_/* $VF was: spr┏ */().toString();
   }

   public sprjpm spr_u253D__u21A0_/* $VF was: spr┽↠ */() throws IOException {
      spridn spridn;
      if (this.spr_u2019_ == null && this.spr_u201C_ && (spridn = this.spr_u2547__u21A0_/* $VF was: spr╇↠ */()) != null) {
         this.spr_u2019_ = new sprjpm(spridn);
      }

      return this.spr_u2019_;
   }

   public sprmql(byte[] abyte, sprlj sprlj) throws sprlyl, IOException {
      this(new ByteArrayInputStream(abyte), sprlj);
   }

   public static com.spire.presentation.packages.spridn spr_u21A0__u246B_(com.spire.presentation.packages.sprmql arg0) throws java.io.IOException {
      com.spire.presentation.packages.spridn recoveredValue0 = arg0.spr_u2547__u21A0_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.spridn spr_u2547__u21A0_() throws java.io.IOException {
      com.spire.presentation.packages.sprjpm recoveredValue0 = this.spr_u2019_;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.spridn recoveredValue1 = this.spr_u2026_;
         return (com.spire.presentation.packages.spridn)(recoveredValue1);
      } else {
         boolean recoveredValue2 = this.spr_u201C_;
         if ((recoveredValue2 ? 1 : 0) == 0) {
            com.spire.presentation.packages.spridn recoveredValue3 = this.spr_u2026_;
            return (com.spire.presentation.packages.spridn)(recoveredValue3);
         } else {
            com.spire.presentation.packages.sprlkm recoveredValue4 = this.spr_u201D_;
            com.spire.presentation.packages.sprzy recoveredValue5 = ((com.spire.presentation.packages.sprlkm)(recoveredValue4)).spr_u253D__u21A0_();
            com.spire.presentation.packages.sprzy recoveredValue6 = recoveredValue5;
            if (recoveredValue5 == null) {
               this.spr_u201C_ = ((0 & 1) != 0);
               com.spire.presentation.packages.spridn recoveredValue7 = this.spr_u2026_;
               return (com.spire.presentation.packages.spridn)(recoveredValue7);
            } else {
               com.spire.presentation.packages.sprxgf recoveredValue8 = ((com.spire.presentation.packages.sprzy)(recoveredValue6)).spr_u201C_();
               com.spire.presentation.packages.spridn recoveredValue9 = (com.spire.presentation.packages.spridn)(recoveredValue8);
               this.spr_u2026_ = recoveredValue9;
               this.spr_u201C_ = ((0 & 1) != 0);
               com.spire.presentation.packages.spridn recoveredValue10 = this.spr_u2026_;
               return (com.spire.presentation.packages.spridn)(recoveredValue10);
            }
         }
      }
   }

   private byte[] spr_u2592__u246B_(com.spire.presentation.packages.sprco arg0) throws java.io.IOException {
      if (arg0 == null) {
         return (byte[])(null);
      } else {
         com.spire.presentation.packages.sprxgf recoveredValue0 = ((com.spire.presentation.packages.sprco)(arg0)).spr_u201C_();
         byte[] recoveredValue1 = ((com.spire.presentation.packages.sprxgf)(recoveredValue0)).spr_u2018_();
         return (byte[])(recoveredValue1);
      }
   }
}
