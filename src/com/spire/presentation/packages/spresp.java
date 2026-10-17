package com.spire.presentation.packages;

import java.net.Proxy.Type;

public final class spresp {
   public static String spr_u2557__u2536_/* $VF was: spr╗┶ */(sprecq sprecq, Type type) {
      StringBuilder stringbuilder = new StringBuilder();
      stringbuilder.append(sprecq.spr_u2539__u2534_/* $VF was: spr┹┴ */());
      stringbuilder.append(' ');
      StringBuilder stringbuilder1;
      if (spr_u2103__u2536_/* $VF was: spr℃┶ */(sprecq, type)) {
         stringbuilder1 = stringbuilder;
         stringbuilder.append(sprecq.spr_u258C__u2533_/* $VF was: spr▌┳ */());
      } else {
         stringbuilder1 = stringbuilder;
         stringbuilder.append(spr_u2521__u2536_/* $VF was: spr┡┶ */(sprecq.spr_u258C__u2533_/* $VF was: spr▌┳ */()));
      }

      stringbuilder1.append(sprzuo.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0018:\u0004>\u007f_~_"));
      return stringbuilder.toString();
   }

   public static String spr_u2521__u2536_/* $VF was: spr┡┶ */(sprehq sprehq) {
      String s = sprehq.spr_u250B__u2533_/* $VF was: spr┋┳ */();
      String s1;
      return (s1 = sprehq.spr_u258C__u2534_/* $VF was: spr▌┴ */()) != null ? new StringBuilder().insert(0, s).append('?').append(s1).toString() : s;
   }


    private static  boolean spr_u2103__u2536_(sprecq arg0, Type arg1) {
        return !arg0.spr_u203B__u2533_() && arg1 == Type.HTTP;
    }
}
