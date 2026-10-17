package com.spire.presentation.packages;

import java.io.IOException;

public class sprlpd {
   public static byte[] spr_u2551__u21A0_/* $VF was: spr║↠ */(sprdce sprdce) {
      sprood sprood;
      byte[] abyte2 = new byte[(sprood = new sprood()).spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte2;
      abyte2 = new byte[0];
      flag = true;

      byte[] abyte1;
      try {
         abyte1 = sprdce.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         abyte2 = new byte[0];
         flag = true;
         return abyte2;
      }

      sprood.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      sprood.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      return abyte;
   }
}
