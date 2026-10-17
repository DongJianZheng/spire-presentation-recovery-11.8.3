package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class sprrpd {
   public static final String spr_u2031_ = "1.2.840.113549.1.9.16.3.8";

   public sprwud spr_u2544__u21A0_/* $VF was: spr╄↠ */(sprql sprql, sprmk sprmk) throws sprlqd {
      sprije sprije;
      sprnle sprnle;
      try {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         OutputStream outputstream = sprmk.spr_u2440_/* $VF was: spr⑀ */(bytearrayoutputstream);
         sprql.spr_u21AE__uFEFF__u2014_/* $VF was: spr↮﻿— */(outputstream);
         outputstream.close();
         sprije = sprmk.spr_u250C_/* $VF was: spr┌ */();
         sprnle = new sprnle(bytearrayoutputstream.toByteArray());
      } catch (IOException ioexception) {
         throw new sprlqd(sprbly.spr_u2156__u201C_/* $VF was: spr⅖“ */("1,71$ =;:t1:7;0=:3t05 5z"), ioexception);
      }

      sprnte sprntex = new sprnte(sprql.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */(), sprnle);
      sprnte sprntex__local25_14 = new sprnte(sprgl.spr_u00B6_, new sprmre(sprije, sprntex));
      return new sprwud(sprntex__local25_14);
   }
}
