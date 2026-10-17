package com.spire.presentation.packages;

public class sprref {
   public static sprgf spr_u2121__u222F_/* $VF was: spr℡∯ */(sprlem sprlem) {
      if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u233B_)) {
         return new sprohl();
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u2013_)) {
         return new sprocl();
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u2026_)) {
         return new sprnil(128);
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_uFE34_)) {
         return new sprnil(256);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprjto.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u001d`\u0016q\u001cu\u001d{\tw\u00172\u0017{\u0014w\u0000fS]:VI2"))
               .append(sprlem)
               .toString()
         );
      }
   }

   public static sprlem spr_u00A9__u2242_/* $VF was: spr©≂ */(String s) {
      if (s.equals("SHA-256")) {
         return sprwr.spr_u233B_;
      } else if (s.equals("SHA-512")) {
         return sprwr.spr_u2013_;
      } else if (s.equals("SHAKE128")) {
         return sprwr.spr_u2026_;
      } else if (s.equals("SHAKE256")) {
         return sprwr.spr_uFE34_;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprqbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dc\u001ah\u000bb\u000fc\u0001w\riHi\u0001j\r~\u001c7H")).append(s).toString()
         );
      }
   }

   public static String spr_u00AC__u2242_/* $VF was: spr¬≂ */(sprlem sprlem) {
      if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u233B_)) {
         return "SHA256";
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u2013_)) {
         return "SHA512";
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u2026_)) {
         return "SHAKE128";
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_uFE34_)) {
         return "SHAKE256";
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprjto.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u001d`\u0016q\u001cu\u001d{\tw\u00172\u0017{\u0014w\u0000fS]:VI2"))
               .append(sprlem)
               .toString()
         );
      }
   }

   public static int spr_u2122__u2242_/* $VF was: spr™≂ */(sprgf sprgf) {
      return sprgf instanceof sprud ? sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() * 2 : sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   public static byte[] spr_u322E__u20DE__u222F_/* $VF was: spr㈮⃞∯ */(sprgf sprgf) {
      byte[] abyte1 = new byte[spr_u2122__u2242_/* $VF was: spr™≂ */(sprgf)];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (sprgf instanceof sprud) {
         ((sprud)sprgf).spr_u2543__u2013_/* $VF was: spr╃– */(abyte, 0, abyte.length);
         return abyte;
      } else {
         sprgf.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
         return abyte;
      }
   }
}
