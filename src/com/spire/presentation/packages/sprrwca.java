package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprrwca implements sprsja {
   private String spr_u2026_;
   private sprije spr_u203C_;
   private static final sprmada spr_u201D_ = sprmada.spr_u2031_;
   private sprnld spr_u2031_;

   public void spr_u2588__u215A_/* $VF was: spr█⅚ */(sprije sprije) {
      this.spr_u203C_ = sprije;
   }

   public void spr_u25CD__u215A_/* $VF was: spr◍⅚ */(sprnld sprnld) {
      this.spr_u2031_ = sprnld;
   }

   public void spr_u322D__u20DF__u215A_/* $VF was: spr㈭⃟⅚ */(String s) {
      this.spr_u2026_ = s;
   }

   @Override
   public sprnue spr_u2519__u2018_/* $VF was: spr┙‘ */(sprnld sprnld, SecureRandom securerandom) {
      byte[] abyte = sprnld.spr_u2447_/* $VF was: spr⑇ */();
      String s = spr_u201D_.spr_u253C__u215A_/* $VF was: spr┼⅚ */(this.spr_u2026_);
      spryn spryn = spr_u201D_.spr_u2120__u2159_/* $VF was: spr℠⅙ */(s);
      int i = sprraia.spr_u2521__u21C6__uFEFF__u2014_/* $VF was: spr┡⇆﻿— */(s, sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u000e\"\u000e5\u000e")) ? 8 : 16;
      byte[] abyte2 = new byte[i];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      securerandom.nextBytes(abyte1);
      sprnjd sprnjd = new sprnjd(this.spr_u2031_, abyte1);
      boolean flag1 = true;
      spryn.spr_u2510_/* $VF was: spr┐ */(true, new spraed(sprnjd, securerandom));
      sprlqe sprlqe = new sprlqe(spryn.spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(abyte, 0, abyte.length));
      spra[] aspra = new spra[2];
      flag1 = true;
      aspra[0] = new sprtzd(this.spr_u2026_);
      aspra[1] = new sprlqe(abyte1);
      sprpse sprpse = new sprpse(aspra);
      sprije sprije = new sprije(sprm.spr_u233C_, sprpse);
      return new sprnue(new sprdqe(this.spr_u203C_, sprije, sprlqe));
   }
}
