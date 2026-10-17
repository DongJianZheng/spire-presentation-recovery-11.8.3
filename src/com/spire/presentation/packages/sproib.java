package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AlgorithmParameters;

public class sproib {
   public static String spr_u224C__u2030_/* $VF was: spr≌‰ */(sprtzd sprtzd) {
      if (sprm.spr_u2022_.equals(sprtzd)) {
         return "MD5";
      } else if (sprdh.spr_u00A9_.equals(sprtzd)) {
         return "SHA1";
      } else if (sprdg.spr_uFE34_.equals(sprtzd)) {
         return sprhno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016<\u0004Fw@");
      } else if (sprdg.spr_u201C_.equals(sprtzd)) {
         return "SHA256";
      } else if (sprdg.spr_u00B6_.equals(sprtzd)) {
         return "SHA384";
      } else if (sprdg.spr_u2122_.equals(sprtzd)) {
         return "SHA512";
      } else if (spryk.spr_u2030_.equals(sprtzd)) {
         return sprsly.spr_u2156__u201C_/* $VF was: spr⅖“ */(" >\"2?3CEJ");
      } else if (spryk.spr_u2018_.equals(sprtzd)) {
         return "RIPEMD160";
      } else if (spryk.spr_u201D_.equals(sprtzd)) {
         return sprhno.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\f$\u00009\u0001FpB");
      } else {
         return sprji.spr_u2023_.equals(sprtzd) ? sprsly.spr_u2156__u201C_/* $VF was: spr⅖“ */("0=$&DFFC") : sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */();
      }
   }

   public static spra spr_u25A2__u2031_/* $VF was: spr▢‱ */(AlgorithmParameters algorithmparameters) throws IOException {
      try {
         return sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(algorithmparameters.getEncoded("ASN.1"));
      } catch (Exception exception) {
         return sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(algorithmparameters.getEncoded());
      }
   }

   public static void spr_u203C__u2022_/* $VF was: spr‼• */(AlgorithmParameters algorithmparameters, spra spra) throws IOException {
      try {
         algorithmparameters.init(spra.spr_u201C_/* $VF was: spr“ */().spr_u2018_/* $VF was: spr‘ */(), "ASN.1");
      } catch (Exception exception) {
         algorithmparameters.init(spra.spr_u201C_/* $VF was: spr“ */().spr_u2018_/* $VF was: spr‘ */());
      }
   }
}
