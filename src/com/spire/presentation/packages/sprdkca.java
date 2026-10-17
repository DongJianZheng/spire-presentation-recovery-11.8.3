package com.spire.presentation.packages;

public class sprdkca {
   private static sprowha spr_u2026_ = new sprowha();
   private spritha spr_u203C_;
   private static spriaia spr_u201D_ = new spriaia();
   private static sprwaia spr_u2031_ = new sprwaia();

   public String spr_u201D__u2158_/* $VF was: spr”⅘ */() {
      return this.spr_u203C_.spr_u322E__u20DE__u222C__uFEFF__u2014_/* $VF was: spr㈮⃞∬﻿— */().spr_u2447_/* $VF was: spr⑇ */().spr_u2122__u215F_/* $VF was: spr™⅟ */(false);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] spr_u257E__u2157_/* $VF was: spr╾⅗ */(byte[] abyte, spraqca spraqca) {
      switch (sprspca.spr_u2031_[spraqca.ordinal()]) {
         case 1:

            return spr_u201D_.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte);
         case 2:
            return spr_u2026_.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte);
         case 3:
            return spr_u2031_.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte);
         default:
            return spr_u201D_.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte);
      }
   }

   public sprdkca(spritha spritha) {
      this.spr_u203C_ = spritha;
   }

   public Boolean spr_u2026__u2158_/* $VF was: spr…⅘ */(byte[] abyte, byte[] abyte1, spraqca spraqca) {
      sprpsha a;
      if ((a = (sprpsha)this.spr_u203C_.spr_u322E__u20DE__u222C__uFEFF__u2014_/* $VF was: spr㈮⃞∬﻿— */().spr_u2447_/* $VF was: spr⑇ */()) == null) {
         return false;
      }

      String s = this.spr_u21AE__u2158_/* $VF was: spr↮⅘ */(spraqca);
      return a.spr_u2545__u222D__uFEFF__u2014_/* $VF was: spr╅∭﻿— */(abyte, s, abyte1);
   }

   public sprdkca(byte[] abyte) {
      this.spr_u203C_ = new spritha(abyte);
   }

   public spritha spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u2556__u00A9_/* $VF was: spr╖© */() {
      return this.spr_u203C_.spr_u2556__u00A9_/* $VF was: spr╖© */();
   }

   public static byte[] spr_u2520__u2158_/* $VF was: spr┠⅘ */(String s) {
      return sprheia.spr_u2520__u2158_/* $VF was: spr┠⅘ */(s);
   }

   public byte[] spr_u2507__u2157_/* $VF was: spr┇⅗ */(byte[] abyte, spraqca spraqca) {
      sprpsha sprpsha = (sprpsha)this.spr_u203C_.spr_u25D1__u2042_/* $VF was: spr◑⁂ */();
      String s = this.spr_u21AE__u2158_/* $VF was: spr↮⅘ */(spraqca);
      sprwrha a = new sprwrha(sprpsha);
      a.spr_u2500__u215F_/* $VF was: spr─⅟ */(s);
      return a.spr_uFE3B__u215E_/* $VF was: spr︻⅞ */(spr_u257E__u2157_/* $VF was: spr╾⅗ */(abyte, spraqca));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] spr_u2542__u2157_/* $VF was: spr╂⅗ */(spreen spreen, spraqca spraqca) {
      switch (sprspca.spr_u2031_[spraqca.ordinal()]) {
         case 1:

            return spr_u201D_.spr_u2538__u215B_/* $VF was: spr┸⅛ */(spreen);
         case 2:
            return spr_u2026_.spr_u2538__u215B_/* $VF was: spr┸⅛ */(spreen);
         case 3:
            return spr_u2031_.spr_u2538__u215B_/* $VF was: spr┸⅛ */(spreen);
         default:
            return spr_u201D_.spr_u2538__u215B_/* $VF was: spr┸⅛ */(spreen);
      }
   }

   private String spr_u21AE__u2158_(spraqca type) {
      switch (sprspca.spr_u2031_[type.ordinal()]) {
         case 1:

            return "SHA1";
         case 2:
            return "SHA256";
         case 3:
            return "MD5";
         default:
            return "SHA1";
      }
   }
}
