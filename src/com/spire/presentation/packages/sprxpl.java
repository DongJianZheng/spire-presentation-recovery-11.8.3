package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprxpl implements sprjn {
   private byte[] spr_u201C_;
   public sprbyl spr_u2018_;
   private spridn spr_u2020_;
   private sprddm spr_u2026_;
   private sprnpl spr_u203C_;
   public sprlvm spr_u201D_;
   private spridn spr_u2031_;

   public sprxpl(InputStream inputstream) throws sprlyl {
      this(spreul.spr_u2532__u21A0_/* $VF was: spr┲↠ */(inputstream));
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */();
   }

   public sprjpm spr_u253D__u21A0_/* $VF was: spr┽↠ */() {
      return this.spr_u2031_ == null ? null : new sprjpm(this.spr_u2031_);
   }

   public sprxpl(sprlvm sprlvm) throws sprlyl {
      this.spr_u201D_ = sprlvm;
      sprtqm sprtqm;
      if ((sprtqm = com.spire.presentation.packages.sprtqm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprlvm.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */())).spr_u2595__u21A0_/* $VF was: spr▕↠ */() != null) {
         this.spr_u203C_ = new sprnpl(sprtqm.spr_u2595__u21A0_/* $VF was: spr▕↠ */());
      }

      spridn spridn = sprtqm.spr_u06E9__u21A0_/* $VF was: spr۩↠ */();
      sprnum sprnum = sprtqm.spr_u2530__u222B_/* $VF was: spr┰∫ */();
      this.spr_u2026_ = sprnum.spr_u252A__u21A1_/* $VF was: spr┪↡ */();
      this.spr_u201C_ = sprtqm.spr_u2444_/* $VF was: spr⑄ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
      sprhol sprhol = new sprhol(this, sprnum);
      this.spr_u2031_ = sprtqm.spr_u253D__u21A0_/* $VF was: spr┽↠ */();
      this.spr_u2020_ = sprtqm.spr_u2023__u21A0_/* $VF was: spr‣↠ */();
      if (this.spr_u2031_ != null) {
         this.spr_u2018_ = sprvwl.spr_u2500__u246B_/* $VF was: spr─⑫ */(spridn, this.spr_u2026_, sprhol, new spresl(this));
      } else {
         this.spr_u2018_ = sprvwl.spr_u257B__u244A_/* $VF was: spr╻⑊ */(spridn, this.spr_u2026_, sprhol);
      }
   }

   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201C_);
   }

   public sprxpl(byte[] abyte) throws sprlyl {
      this(spreul.spr_u2327__u21A0_/* $VF was: spr⌧↠ */(abyte));
   }

   public sprlvm spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u201D_;
   }

   public sprnpl spr_u2595__u21A0_/* $VF was: spr▕↠ */() {
      return this.spr_u203C_;
   }

   public sprbyl spr_u06E9__u21A0_/* $VF was: spr۩↠ */() {
      return this.spr_u2018_;
   }

   public sprjpm spr_u2023__u21A0_/* $VF was: spr‣↠ */() {
      return this.spr_u2020_ == null ? null : new sprjpm(this.spr_u2020_);
   }

   public static com.spire.presentation.packages.spridn spr_u2326__u2500_(com.spire.presentation.packages.sprxpl arg0) {
      com.spire.presentation.packages.spridn recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   public static byte[] spr_u2502__u2476_(com.spire.presentation.packages.sprxpl arg0) {
      byte[] recoveredValue0 = arg0.spr_u201C_;
      return recoveredValue0;
   }
}
