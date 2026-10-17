package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;

public abstract class sprctl {
   public sprddm spr_u201C_;
   private sprlq spr_u2018_;
   private sprmtl spr_u2020_;
   public sprjz spr_u2026_;
   public sprddm spr_u203C_;
   private byte[] spr_u201D_;
   public spryil spr_u2031_;

   public sprddm spr_u2586__u21A0_/* $VF was: spr▆↠ */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      if (this.spr_u201D_ == null && this.spr_u2020_.spr_u322D__u20DF__u21A1_/* $VF was: spr㈭⃟↡ */()) {
         sprctl sprctl;
         if (this.spr_u2018_ != null) {
            try {
               sprkqe.spr_u252D__u201D_/* $VF was: spr┭” */(
                  this.spr_u2020_.spr_u2508_/* $VF was: spr┈ */(new ByteArrayInputStream(this.spr_u2018_.spr_u2554__uFEFF__u2014_/* $VF was: spr╔﻿— */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER")))
               );
            } catch (IOException ioexception) {
               throw new IllegalStateException(
                  new StringBuilder()
                     .insert(0, sprnzha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001k\u0015g\u0018`Tq\u001b%\u0010w\u0015l\u001a%\u001dk\u0004p\u0000?T"))
                     .append(ioexception.getMessage())
                     .toString()
               );
            }

            sprctl = this;
         } else {
            sprctl = this;
         }

         sprctl.spr_u201D_ = this.spr_u2020_.spr_u2444_/* $VF was: spr⑄ */();
      }

      return this.spr_u201D_;
   }

      public sprctl(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprddm arg1, com.spire.presentation.packages.sprjz arg2, com.spire.presentation.packages.sprlq arg3) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u201C_ = arg1;
      this.spr_u2026_ = arg2;
      this.spr_u2018_ = arg3;
      return;
   }


   public byte[] spr_u25A0__u21A1_/* $VF was: spr■↡ */() {
      try {
         return this.spr_u2592__u246B_/* $VF was: spr▒⑫ */(this.spr_u203C_.spr_u25D1_/* $VF was: spr◑ */());
      } catch (Exception exception) {
         throw new RuntimeException(
            new StringBuilder()
               .insert(
                  0,
                  sprniy.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0002.\u001f=\u000e$\u0015#Z*\u001f9\u000e$\u0014*Z(\u0014.\b4\n9\u0013\"\u0014m\n,\b,\u0017(\u000e(\b>Z")
               )
               .append(exception)
               .toString()
         );
      }
   }

   public sprlem spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u2026_.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3;
      int k1 = 5 << 4 ^ 2 ^ 5;
      int l1 = 1 << 3 ^ 3 ^ 5;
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

   public String spr_u2535__u21A1_/* $VF was: spr┵↡ */() {
      return this.spr_u203C_.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   public spryil spr_u258F__u21A0_/* $VF was: spr▏↠ */() {
      return this.spr_u2031_;
   }

   public byte[] spr_u250D__u21A0_/* $VF was: spr┍↠ */() {
      return this.spr_u2026_ instanceof sprwpl ? ((sprwpl)this.spr_u2026_).spr_u2525_/* $VF was: spr┥ */() : null;
   }

   public byte[] spr_u06E9__u246B_/* $VF was: spr۩⑫ */(sprlz sprlz) throws sprlyl {
      try {
         return spreul.spr_u2550__u21A1_/* $VF was: spr═↡ */(this.spr_u2533__u246B_/* $VF was: spr┳⑫ */(sprlz).spr_u232D__u21A0_/* $VF was: spr⌭↠ */());
      } catch (IOException ioexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(
                  0,
                  sprnzha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001k\u0015g\u0018`Tq\u001b%\u0004d\u0006v\u0011%\u001dk\u0000`\u0006k\u0015iTv\u0000w\u0011d\u0019?T")
               )
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public sprhql spr_u2533__u246B_/* $VF was: spr┳⑫ */(sprlz sprlz) throws sprlyl, IOException {
      this.spr_u2020_ = this.spr_u00A7__u246B_/* $VF was: spr§⑫ */(sprlz);
      if (this.spr_u2018_ != null) {
         if (this.spr_u2018_.spr_u2242__u00AC_/* $VF was: spr≂¬ */()) {
            this.spr_u2020_.spr_u21C7__u2013_/* $VF was: spr⇇– */().write(this.spr_u2018_.spr_u2554__uFEFF__u2014_/* $VF was: spr╔﻿— */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
            return new sprhql(this.spr_u2026_.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */(), this.spr_u2020_.spr_u2508_/* $VF was: spr┈ */(this.spr_u2026_.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */()));
         } else {
            return new sprhql(this.spr_u2026_.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */(), this.spr_u2026_.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */());
         }
      } else {
         return new sprhql(this.spr_u2026_.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */(), this.spr_u2020_.spr_u2508_/* $VF was: spr┈ */(this.spr_u2026_.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */()));
      }
   }

   public abstract sprmtl spr_u00A7__u246B_/* $VF was: spr§⑫ */(sprlz sprlz) throws sprlyl, IOException;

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
