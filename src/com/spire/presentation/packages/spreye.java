package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;

public class spreye implements sprhm {
   private sprsxe spr_u203C_;
   private sprsxe spr_u201D_;
   private sprsxe spr_u2031_;

   public static spreye spr_u257B__u2020_/* $VF was: spr╻† */(InputStream inputstream, int i, int j, int k, int l, int i1) throws IOException {
      sprsxe sprsxexx = sprsxe.spr_u2581__u2021_/* $VF was: spr▁‡ */(inputstream, i, j, j);
      sprsxe sprsxex = sprsxe.spr_u2581__u2021_/* $VF was: spr▁‡ */(inputstream, i, k, k);
      sprsxe sprsxexx__local16_14 = sprsxe.spr_u2581__u2021_/* $VF was: spr▁‡ */(inputstream, i, l, i1);
      return new spreye(sprsxexx__local16_14, sprsxex, sprsxexx__local16_14);
   }

   public static spreye spr_u2592__u2020_/* $VF was: spr▒† */(byte[] abyte, int i, int j, int k, int l, int i1) throws IOException {
      return spr_u257B__u2020_/* $VF was: spr╻† */(new ByteArrayInputStream(abyte), i, j, k, l, i1);
   }

      public spreye(com.spire.presentation.packages.sprsxe arg0, com.spire.presentation.packages.sprsxe arg1, com.spire.presentation.packages.sprsxe arg2) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u203C_ = arg2;
      return;
   }


   @Override
   public sprhgf spr_u2247_/* $VF was: spr≇ */() {
      sprhgf sprhgf = this.spr_u2031_.spr_u215C_/* $VF was: spr⅜ */(this.spr_u201D_.spr_u2247_/* $VF was: spr≇ */());
      sprhgf.spr_u322D__u20DF__u222D_/* $VF was: spr㈭⃟∭ */(this.spr_u203C_.spr_u2247_/* $VF was: spr≇ */());
      return sprhgf;
   }

   @Override
   public sprsgf spr_u2541_/* $VF was: spr╁ */(sprsgf sprsgf) {
      sprsgf sprsgfx = this.spr_u2031_.spr_u2541_/* $VF was: spr╁ */(sprsgf);
      sprsgf sprsgfxx = this.spr_u201D_.spr_u2541_/* $VF was: spr╁ */(sprsgfx);
      sprsgfxx.spr_u2555__u222D_/* $VF was: spr╕∭ */(this.spr_u203C_.spr_u2541_/* $VF was: spr╁ */(sprsgf));
      return sprsgfxx;
   }

   @Override
   public sprhgf spr_u222E__uFEFF__u2014_/* $VF was: spr∮﻿— */(sprhgf sprhgf, int i) {
      sprhgf sprhgfx = this.spr_u215C_/* $VF was: spr⅜ */(sprhgf);
      sprhgfx.spr_u2507__u2020_/* $VF was: spr┇† */(i);
      return sprhgfx;
   }

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + (this.spr_u2031_ == null ? 0 : this.spr_u2031_.hashCode());
      i = 31 * i + (this.spr_u201D_ == null ? 0 : this.spr_u201D_.hashCode());
      return 31 * i + (this.spr_u203C_ == null ? 0 : this.spr_u203C_.hashCode());
   }

   @Override
   public sprhgf spr_u215C_/* $VF was: spr⅜ */(sprhgf sprhgf) {
      sprhgf sprhgfx = this.spr_u2031_.spr_u215C_/* $VF was: spr⅜ */(sprhgf);
      sprhgf sprhgfxx = this.spr_u201D_.spr_u215C_/* $VF was: spr⅜ */(sprhgfx);
      sprhgfxx.spr_u322D__u20DF__u222D_/* $VF was: spr㈭⃟∭ */(this.spr_u203C_.spr_u215C_/* $VF was: spr⅜ */(sprhgf));
      return sprhgfxx;
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object == null) {
         return false;
      }

      if (this.getClass() != object.getClass()) {
         return false;
      }

      spreye spreye = (spreye)object;
      if (this.spr_u2031_ == null) {
         if (spreye.spr_u2031_ != null) {
            return false;
         }
      } else if (!this.spr_u2031_.equals(spreye.spr_u2031_)) {
         return false;
      }

      if (this.spr_u201D_ == null) {
         if (spreye.spr_u201D_ != null) {
            return false;
         }
      } else if (!this.spr_u201D_.equals(spreye.spr_u201D_)) {
         return false;
      }

      if (this.spr_u203C_ == null) {
         if (spreye.spr_u203C_ != null) {
            return false;
         }
      } else if (!this.spr_u203C_.equals(spreye.spr_u203C_)) {
         return false;
      }

      return true;
   }

   public static spreye spr_u2543__u2020_/* $VF was: spr╃† */(int i, int j, int k, int l, int i1, SecureRandom securerandom) {
      sprsxe sprsxexx = sprsxe.spr_u2440__u2020_/* $VF was: spr⑀† */(i, j, j, securerandom);
      sprsxe sprsxex = sprsxe.spr_u2440__u2020_/* $VF was: spr⑀† */(i, k, k, securerandom);
      sprsxe sprsxexx__local113_14 = sprsxe.spr_u2440__u2020_/* $VF was: spr⑀† */(i, l, i1, securerandom);
      return new spreye(sprsxexx__local113_14, sprsxex, sprsxexx__local113_14);
   }

   public byte[] spr_u25A9__u2021_/* $VF was: spr▩‡ */() {
      byte[] abyte = this.spr_u2031_.spr_u25A9__u2021_/* $VF was: spr▩‡ */();
      byte[] abyte1 = this.spr_u201D_.spr_u25A9__u2021_/* $VF was: spr▩‡ */();
      byte[] abyte2 = this.spr_u203C_.spr_u25A9__u2021_/* $VF was: spr▩‡ */();
      byte[] abyte3 = sproze.spr_u2023__u201D_/* $VF was: spr‣” */(abyte, abyte.length + abyte1.length + abyte2.length);
      System.arraycopy(abyte1, 0, abyte3, abyte.length, abyte1.length);
      System.arraycopy(abyte2, 0, abyte3, abyte.length + abyte1.length, abyte2.length);
      return abyte3;
   }
}
