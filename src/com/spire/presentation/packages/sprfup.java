package com.spire.presentation.packages;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

public final class sprfup extends ThreadLocal<DateFormat> {
   public DateFormat spr_u258B__u250F_/* $VF was: spr▋┏ */() {
      SimpleDateFormat simpledateformat = new SimpleDateFormat(
         sprgeh.spr_u2156__u201C_/* $VF was: spr⅖“ */("~Z~3\u001b{_?vRv?BfBf\u001bWs%Vr\u0001lH?\u001cXvK\u001c"), Locale.US
      );
      simpledateformat.setLenient(false);
      simpledateformat.setTimeZone(sprdvp.spr_u2584__u2022_/* $VF was: spr▄• */());
      return simpledateformat;
   }

   public java.lang.Object recoveryBridge$3bdcfd546990() {
      java.text.DateFormat recoveredValue0 = ((com.spire.presentation.packages.sprfup)(this)).spr_u258B__u250F_();
      return (java.lang.Object)(recoveredValue0);
   }

}
