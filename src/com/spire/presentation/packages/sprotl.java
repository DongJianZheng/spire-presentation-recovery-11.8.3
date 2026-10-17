package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class sprotl {
   public static final String spr_u2031_ = sprgz.spr_u00B6_.spr_u2539__u2018_/* $VF was: spr┹‘ */();

   public sprvnl spr_u252C__u246B_/* $VF was: spr┬⑫ */(sprsv sprsv, sprzt sprzt) throws sprlyl {
      sprddm sprddm;
      sprfwm sprfwm;
      try {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         OutputStream outputstream = sprzt.spr_u2440_/* $VF was: spr⑀ */(bytearrayoutputstream);
         sprsv.spr_u21AE__uFEFF__u2014_/* $VF was: spr↮﻿— */(outputstream);
         outputstream.close();
         sprddm = sprzt.spr_u250C_/* $VF was: spr┌ */();
         sprfwm = new sprfwm(bytearrayoutputstream.toByteArray());
      } catch (IOException ioexception) {
         throw new sprlyl(sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010$\u00169\u0005(\u001c3\u001b|\u00102\u00163\u00115\u001b;U8\u0014(\u0014r"), ioexception);
      }

      sprlvm sprlvmx = new sprlvm(sprsv.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */(), sprfwm);
      sprlvm sprlvmx__local25_14 = new sprlvm(sprgz.spr_u2018_, new sprhpm(sprddm, sprlvmx));
      return new sprvnl(sprlvmx__local25_14);
   }
}
