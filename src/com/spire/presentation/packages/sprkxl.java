package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprkxl implements sprjn {
   private spridn spr_u2020_;
   private sprnpl spr_u2026_;
   public sprlvm spr_u203C_;
   private sprddm spr_u201D_;
   public sprbyl spr_u2031_;

   public sprnpl spr_u2595__u21A0_/* $VF was: spr▕↠ */() {
      return this.spr_u2026_;
   }

   public sprlvm spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u203C_;
   }

   public sprjpm spr_u254B__u21A1_/* $VF was: spr╋↡ */() {
      return this.spr_u2020_ == null ? null : new sprjpm(this.spr_u2020_);
   }

   public byte[] spr_u2122__u21A1_/* $VF was: spr™↡ */() {
      try {
         return this.spr_u2592__u246B_/* $VF was: spr▒⑫ */(this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */());
      } catch (Exception exception) {
         throw new RuntimeException(
            new StringBuilder()
               .insert(
                  0,
                  sprsqr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0007f\u0001{\u0012j\u000bq\f>\u0005{\u0016j\u000bp\u0005>\u0007p\u0001l\u001bn\u0016w\rpBn\u0003l\u0003s\u0007j\u0007l\u0011>"
                  )
               )
               .append(exception)
               .toString()
         );
      }
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u203C_.spr_u2018_/* $VF was: spr‘ */();
   }

   public sprbyl spr_u06E9__u21A0_/* $VF was: spr۩↠ */() {
      return this.spr_u2031_;
   }

   public sprkxl(InputStream inputstream) throws sprlyl {
      this(spreul.spr_u2532__u21A0_/* $VF was: spr┲↠ */(inputstream));
   }

   public sprkxl(sprlvm sprlvm) throws sprlyl {
      this.spr_u203C_ = sprlvm;

      try {
         sprjtm sprjtm;
         if ((sprjtm = com.spire.presentation.packages.sprjtm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprlvm.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */())).spr_u2595__u21A0_/* $VF was: spr▕↠ */() != null) {
            this.spr_u2026_ = new sprnpl(sprjtm.spr_u2595__u21A0_/* $VF was: spr▕↠ */());
         }

         spridn spridn = sprjtm.spr_u06E9__u21A0_/* $VF was: spr۩↠ */();
         sprnum sprnum = sprjtm.spr_u233E__u222B_/* $VF was: spr⌾∫ */();
         this.spr_u201D_ = sprnum.spr_u252A__u21A1_/* $VF was: spr┪↡ */();
         spraql spraql = new spraql(sprnum.spr_u2586__u222B_/* $VF was: spr▆∫ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
         sprhvl sprhvl = new sprhvl(this.spr_u201D_, sprnum.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */(), spraql);
         this.spr_u2031_ = sprvwl.spr_u257B__u244A_/* $VF was: spr╻⑊ */(spridn, this.spr_u201D_, sprhvl);
         this.spr_u2020_ = sprjtm.spr_u25A5__u222B_/* $VF was: spr▥∫ */();
      } catch (ClassCastException classcastexception) {
         throw new sprlyl(sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014%5\"664!=d:+70<*-j"), classcastexception);
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new sprlyl(sprsqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u007f\u000ex\rl\u000f{\u0006>\u0001q\fj\u0007p\u00160"), illegalargumentexception);
      }
   }

   public sprddm spr_u252A__u21A1_/* $VF was: spr┪↡ */() {
      return this.spr_u201D_;
   }

   public String spr_u2583__u21A1_/* $VF was: spr▃↡ */() {
      return this.spr_u201D_.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   public sprkxl(byte[] abyte) throws sprlyl {
      this(spreul.spr_u2327__u21A0_/* $VF was: spr⌧↠ */(abyte));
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
