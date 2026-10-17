package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprmjm {
   private final int spr_u2026_;
   private final int spr_u203C_;
   private final byte[] spr_u201D_;
   private final int spr_u2031_;

   public sprmjm() {
      this(sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */());
   }

   public sprmjm(byte[] abyte, int i, int j, int k) {
      if (abyte.length != 16) {
         throw new IllegalArgumentException(sprqnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u0001b\u001ckA%\u0006v\u0016vS4E%\u0011|\u0007`\u0000%\u001ccSv\u0012i\u0007"));
      }

      this.spr_u201D_ = abyte;
      if (i < 1) {
         throw new IllegalArgumentException(sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("i~JiBy\u0007dA+WjTxBx\u0007FrXs+En\u0007{HxN\u007fN}B'\u0007eHe\nqByH"));
      }

      this.spr_u2031_ = i;
      if (j < 1) {
         throw new IllegalArgumentException(
            sprqnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("#d\u0001d\u001fi\u0016i\u001av\u001e%>P QSg\u0016%\u0003j\u0000l\u0007l\u0005`_%\u001dj\u001d(\t`\u0001j]")
         );
      }

      this.spr_u203C_ = j;
      double d0 = Math.log(j) / Math.log(2.0);
      if (!(k < 3.0 + Math.ceil(d0)) && k <= 31) {
         this.spr_u2026_ = k;
      } else {
         throw new IllegalArgumentException(
            sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "FBfHy^+Tb]n\u0007n_{HeBeS+j^t_\u0007iB+EnS|BnI+\u0014 DnNg\u000fgHlx9\u000f{FyFgKnKbTf\u000e\"\u0007jIo\u00078\u0016"
            )
         );
      }
   }

   public int spr_u222F__u2440_/* $VF was: spr∯⑀ */() {
      return this.spr_u203C_;
   }

   public static sprmjm spr_u2440__u2476_/* $VF was: spr⑀⑶ */() {
      return new sprmjm(1, 4, 21, new SecureRandom());
   }

   public int spr_u222E__u2476_/* $VF was: spr∮⑶ */() {
      return this.spr_u2026_;
   }

   public byte[] spr_u2501__u2031_/* $VF was: spr━‱ */() {
      return this.spr_u201D_;
   }

   public sprmjm(SecureRandom securerandom) {
      this(1, 4, 21, securerandom);
   }

   public static sprmjm spr_u253F__u2476_/* $VF was: spr┿⑶ */() {
      return new sprmjm(3, 4, 16, new SecureRandom());
   }

   public int spr_u21C7__u2444_/* $VF was: spr⇇⑄ */() {
      return this.spr_u2031_;
   }

   public sprmjm(int i, int j, int k, SecureRandom securerandom) {
      this(spr_u2122__u246B_/* $VF was: spr™⑫ */(securerandom), i, j, k);
   }

   private static byte[] spr_u2122__u246B_(java.security.SecureRandom arg0) {
      byte[] recoveredValue0 = new byte[16];
      byte[] recoveredValue1 = recoveredValue0;
      ((java.security.SecureRandom)(arg0)).nextBytes((byte[])(recoveredValue1));
      return (byte[])(recoveredValue1);
   }
}
