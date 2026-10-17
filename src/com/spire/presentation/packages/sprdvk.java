package com.spire.presentation.packages;

import java.security.SecureRandom;

/** @deprecated */
public class sprdvk implements sprkv {
   private sprjs spr_u2018_;
   private boolean spr_u2020_;
   private boolean spr_u2026_;
   private sprmuk spr_u203C_;
   private SecureRandom spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) throws IllegalArgumentException {
      if (!(sprbj instanceof sprmuk)) {
         throw new IllegalArgumentException(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0014\u000f<J.\u000f%J&Z>]2K"));
      }

      this.spr_u203C_ = (sprmuk)sprbj;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(
         new sprfdl(
            sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015*\u0019,\u0003\"5\u0004"),
            sprrkl.spr_u2587__u244A_/* $VF was: spr▇⑊ */(this.spr_u203C_.spr_u25D1_/* $VF was: spr◑ */().spr_u00AC__u203C_/* $VF was: spr¬‼ */()),
            sprbj,
            spriil.spr_u2020_
         )
      );
   }

   /** @deprecated */
   public sprbj spr_u25CF__uFE3B_/* $VF was: spr●︻ */(byte[] abyte, int i) {
      return this.spr_u253A__uFEFF__u2014_/* $VF was: spr┺﻿— */(abyte, 0, i);
   }

   /** @deprecated */
   public sprbj spr_u2103__uFE3B_/* $VF was: spr℃︻ */(byte[] abyte, int i) {
      return this.spr_u2504__uFEFF__u2014_/* $VF was: spr┄﻿— */(abyte, 0, abyte.length, i);
   }

   /** @deprecated */
   @Override
   public sprbj spr_u253A__uFEFF__u2014_/* $VF was: spr┺﻿— */(byte[] abyte, int i, int j) throws IllegalArgumentException {
      if (!(this.spr_u203C_ instanceof sprnzk)) {
         throw new IllegalArgumentException(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007Z5C>LwD2Vw]2^\"F%J3\u000f1@%\u000f2A4]._#F8A"));
      }

      sprki sprki;
      byte[] abyte1;
      System.arraycopy(
         abyte1 = (sprki = new spryzk(j, this.spr_u2018_, this.spr_u201D_, this.spr_u2031_, this.spr_u2026_, this.spr_u2020_).spr_u2247__u00AC_/* $VF was: spr≇¬ */(this.spr_u203C_))
            .spr_u2525__u2013_/* $VF was: spr┥– */(),
         0,
         abyte,
         i,
         abyte1.length
      );
      return new sprtpk(sprki.spr_u2519__u2013_/* $VF was: spr┙– */());
   }

   public sprdvk(sprjs sprjs, SecureRandom securerandom, boolean i, boolean j, boolean k) {
      this.spr_u2018_ = sprjs;
      this.spr_u201D_ = securerandom;
      this.spr_u2031_ = (boolean)i;
      sprdvk sprdvk;
      if (i) {
         sprdvk = this;
         this.spr_u2026_ = false;
      } else {
         sprdvk = this;
         this.spr_u2026_ = (boolean)j;
      }

      sprdvk.spr_u2020_ = (boolean)k;
   }

   public sprdvk(sprjs sprjs, SecureRandom securerandom) {
      this.spr_u2018_ = sprjs;
      this.spr_u201D_ = securerandom;
      this.spr_u2031_ = false;
      this.spr_u2026_ = false;
      this.spr_u2020_ = false;
   }

   /** @deprecated */
   @Override
   public sprbj spr_u2504__uFEFF__u2014_/* $VF was: spr┄﻿— */(byte[] abyte, int i, int j, int k) throws IllegalArgumentException {
      if (!(this.spr_u203C_ instanceof sprzuk)) {
         throw new IllegalArgumentException(
            sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\"\u0000&\b$\fp\u00025\u0010p\u001b5\u0018%\u0000\"\f4I6\u0006\"I5\u00073\u001b)\u0019$\u0000?\u0007")
         );
      }

      sprzuk sprzuk = (sprzuk)this.spr_u203C_;
      byte[] abyte1 = new sprlbl(sprzuk, k, this.spr_u2018_, this.spr_u2031_, this.spr_u2026_, this.spr_u2020_)
         .spr_u00AC__u00AC_/* $VF was: spr¬¬ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, i, i + j));
      return new sprtpk(abyte1);
   }
}
