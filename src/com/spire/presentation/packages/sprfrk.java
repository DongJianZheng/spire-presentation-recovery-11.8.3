package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;

public class sprfrk implements sprbj {
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private static final int spr_u2031_ = 32;

   public void spr_u2503__u2447_/* $VF was: spr┃⑇ */() {
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u201D_, (byte)0);
   }

   public byte[] spr_u2531__u00AC_/* $VF was: spr┱¬ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   public static sprfrk spr_u201C__u2447_/* $VF was: spr“⑇ */(byte[] abyte) {
      if (abyte == null) {
         throw new IllegalArgumentException(DocumentEditException.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\b]\u0007G\u000fOFH\tE\u0012N\u001e_"));
      }

      sprfrk sprfrk = new sprfrk();
      sprfrk.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      return sprfrk;
   }

   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public static sprfrk spr_u322E__u20DE__u2447_/* $VF was: spr㈮⃞⑇ */(byte[] abyte) {
      if (abyte != null && abyte.length == 32) {
         sprfrk sprfrk = new sprfrk();
         sprfrk.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
         return sprfrk;
      } else {
         throw new IllegalArgumentException(sprgpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016M)B3J;\u00034F&o:M8W7"));
      }
   }
}
