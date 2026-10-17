package com.spire.presentation.packages;

public class sprpgfa {
   private int spr_u2026_;
   private byte spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public void spr_u2586__u00B6__uFEFF__u2014_/* $VF was: spr▆¶﻿— */(byte i) {
      this.spr_u203C_ = (byte)i;
   }

   public static void spr_u2521__u2026__uFEFF__u2014_/* $VF was: spr┡…﻿— */(spreen spreen, sprpgfa sprpgfa) {
      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-1);
      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-18);
      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)0);
      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)14);
      byte[] abyte1 = new byte[12];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = 65;
      abyte[1] = 100;
      abyte[2] = 111;
      abyte[3] = 98;
      abyte[4] = 101;
      abyte[5] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(sprpgfa.spr_u201D_ >> 8, 9);
      abyte[6] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(sprpgfa.spr_u201D_ & 0xFF, 9);
      abyte[7] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(sprpgfa.spr_u2026_ >> 8, 9);
      abyte[8] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(sprpgfa.spr_u2026_ & 0xFF, 9);
      abyte[9] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(sprpgfa.spr_u2031_ >> 8, 9);
      abyte[10] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(sprpgfa.spr_u2031_ & 8, 9);
      abyte[11] = sprpgfa.spr_u203C_;
      spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
   }

   public int spr_u250C__u2026__uFEFF__u2014_/* $VF was: spr┌…﻿— */() {
      return this.spr_u2026_;
   }

   public void spr_u257E__u00B6__uFEFF__u2014_/* $VF was: spr╾¶﻿— */(int i) {
      this.spr_u2031_ = i;
   }

   public static sprpgfa spr_u2590__u00A7__uFEFF__u2014_/* $VF was: spr▐§﻿— */(spregfa spregfa) {
      sprpgfa sprpgfa = new sprpgfa();
      int i = 0;
      int[] aint1 = new int[1];
      boolean flag = true;
      aint1[0] = i;
      int[] aint = aint1;
      spregfa.spr_u2440__u00B6__uFEFF__u2014_/* $VF was: spr⑀¶﻿— */(aint);
      byte[] abyte1 = new byte[(i = aint[0]) - 2];
      boolean flag1 = true;
      byte[] abyte = abyte1;
      spregfa.spr_u2511__u00A7__uFEFF__u2014_/* $VF was: spr┑§﻿— */(abyte, abyte.length);
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[0], 6) == 65
         && spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[1], 6) == 100
         && spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[2], 6) == 111
         && spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[3], 6) == 98
         && spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[4], 6) == 101) {
         sprpgfa.spr_u2554__u21C7_/* $VF was: spr╔⇇ */((spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[5], 6) << 8) + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[6], 6));
         sprpgfa.spr_u2440__u2026__uFEFF__u2014_/* $VF was: spr⑀…﻿— */((spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[7], 6) << 8) + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[8], 6));
         sprpgfa.spr_u257E__u00B6__uFEFF__u2014_/* $VF was: spr╾¶﻿— */((spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[9], 6) << 8) + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[10], 6));
         sprpgfa.spr_u2586__u00B6__uFEFF__u2014_/* $VF was: spr▆¶﻿— */(abyte[11]);
         return sprpgfa;
      } else {
         return null;
      }
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u201D_;
   }

   public void spr_u2554__u21C7_/* $VF was: spr╔⇇ */(int i) {
      this.spr_u201D_ = i;
   }

   public int spr_u215C__u2026__uFEFF__u2014_/* $VF was: spr⅜…﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u2440__u2026__uFEFF__u2014_/* $VF was: spr⑀…﻿— */(int i) {
      this.spr_u2026_ = i;
   }

   public byte spr_u203B__u2122_/* $VF was: spr※™ */() {
      return this.spr_u203C_;
   }
}
