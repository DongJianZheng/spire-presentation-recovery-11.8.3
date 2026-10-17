package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;

public class sprpqa implements sprk {
   private sproqa spr_u203C_;
   private sproqa spr_u201D_;
   private sproqa spr_u2031_;

   @Override
   public sprama spr_u2247_/* $VF was: spr≇ */() {
      sprama sprama = this.spr_u203C_.spr_u21A0_/* $VF was: spr↠ */(this.spr_u201D_.spr_u2247_/* $VF was: spr≇ */());
      sprama.spr_u2528__u2020_/* $VF was: spr┨† */(this.spr_u2031_.spr_u2247_/* $VF was: spr≇ */());
      return sprama;
   }

   @Override
   public sprama spr_u222C_/* $VF was: spr∬ */(sprama sprama, int i) {
      sprama spramax = this.spr_u21A0_/* $VF was: spr↠ */(sprama);
      spramax.spr_u2507__u2020_/* $VF was: spr┇† */(i);
      return spramax;
   }

   public static sprpqa spr_u257B__u2020_/* $VF was: spr╻† */(InputStream inputstream, int i, int j, int k, int l, int i1) throws IOException {
      sproqa sproqaxx = sproqa.spr_u2581__u2021_/* $VF was: spr▁‡ */(inputstream, i, j, j);
      sproqa sproqax = sproqa.spr_u2581__u2021_/* $VF was: spr▁‡ */(inputstream, i, k, k);
      sproqa sproqaxx__local30_14 = sproqa.spr_u2581__u2021_/* $VF was: spr▁‡ */(inputstream, i, l, i1);
      return new sprpqa(sproqaxx__local30_14, sproqax, sproqaxx__local30_14);
   }

   public static sprpqa spr_u2592__u2020_/* $VF was: spr▒† */(byte[] abyte, int i, int j, int k, int l, int i1) throws IOException {
      return spr_u257B__u2020_/* $VF was: spr╻† */(new ByteArrayInputStream(abyte), i, j, k, l, i1);
   }

   @Override
   public sprwna spr_u222F_/* $VF was: spr∯ */(sprwna sprwna) {
      sprwna sprwnax = this.spr_u203C_.spr_u222F_/* $VF was: spr∯ */(sprwna);
      sprwna sprwnaxx = this.spr_u201D_.spr_u222F_/* $VF was: spr∯ */(sprwnax);
      sprwnaxx.spr_u2546__u2021_/* $VF was: spr╆‡ */(this.spr_u2031_.spr_u222F_/* $VF was: spr∯ */(sprwna));
      return sprwnaxx;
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

      sprpqa sprpqa = (sprpqa)object;
      if (this.spr_u203C_ == null) {
         if (sprpqa.spr_u203C_ != null) {
            return false;
         }
      } else if (!this.spr_u203C_.equals(sprpqa.spr_u203C_)) {
         return false;
      }

      if (this.spr_u201D_ == null) {
         if (sprpqa.spr_u201D_ != null) {
            return false;
         }
      } else if (!this.spr_u201D_.equals(sprpqa.spr_u201D_)) {
         return false;
      }

      if (this.spr_u2031_ == null) {
         if (sprpqa.spr_u2031_ != null) {
            return false;
         }
      } else if (!this.spr_u2031_.equals(sprpqa.spr_u2031_)) {
         return false;
      }

      return true;
   }

      public sprpqa(com.spire.presentation.packages.sproqa arg0, com.spire.presentation.packages.sproqa arg1, com.spire.presentation.packages.sproqa arg2) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u2031_ = arg2;
      return;
   }


   public static sprpqa spr_u2543__u2020_/* $VF was: spr╃† */(int i, int j, int k, int l, int i1, SecureRandom securerandom) {
      sproqa sproqaxx = sproqa.spr_u2440__u2020_/* $VF was: spr⑀† */(i, j, j, securerandom);
      sproqa sproqax = sproqa.spr_u2440__u2020_/* $VF was: spr⑀† */(i, k, k, securerandom);
      sproqa sproqaxx__local97_14 = sproqa.spr_u2440__u2020_/* $VF was: spr⑀† */(i, l, i1, securerandom);
      return new sprpqa(sproqaxx__local97_14, sproqax, sproqaxx__local97_14);
   }

   public byte[] spr_u25A9__u2021_/* $VF was: spr▩‡ */() {
      byte[] abyte = this.spr_u203C_.spr_u25A9__u2021_/* $VF was: spr▩‡ */();
      byte[] abyte1 = this.spr_u201D_.spr_u25A9__u2021_/* $VF was: spr▩‡ */();
      byte[] abyte2 = this.spr_u2031_.spr_u25A9__u2021_/* $VF was: spr▩‡ */();
      byte[] abyte3 = sprzra.spr_u2023__u201D_/* $VF was: spr‣” */(abyte, abyte.length + abyte1.length + abyte2.length);
      System.arraycopy(abyte1, 0, abyte3, abyte.length, abyte1.length);
      System.arraycopy(abyte2, 0, abyte3, abyte.length + abyte1.length, abyte2.length);
      return abyte3;
   }

   @Override
   public sprama spr_u21A0_/* $VF was: spr↠ */(sprama sprama) {
      sprama spramax = this.spr_u203C_.spr_u21A0_/* $VF was: spr↠ */(sprama);
      sprama spramaxx = this.spr_u201D_.spr_u21A0_/* $VF was: spr↠ */(spramax);
      spramaxx.spr_u2528__u2020_/* $VF was: spr┨† */(this.spr_u2031_.spr_u21A0_/* $VF was: spr↠ */(sprama));
      return spramaxx;
   }

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + (this.spr_u203C_ == null ? 0 : this.spr_u203C_.hashCode());
      i = 31 * i + (this.spr_u201D_ == null ? 0 : this.spr_u201D_.hashCode());
      return 31 * i + (this.spr_u2031_ == null ? 0 : this.spr_u2031_.hashCode());
   }
}
