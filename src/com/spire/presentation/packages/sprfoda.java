package com.spire.presentation.packages;

public class sprfoda extends sprpnda {
   private String spr_u203C_;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) {
      byte[] abyte2;
      label21: {
         super.spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(abyte);
         this.spr_u2247__u2507_/* $VF was: spr≇┇ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte, 20), 10));
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 24, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, 8);
         int i = sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte, 12);
         int j = sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte, 16);
         if (spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(i, 8) > 0) {
            if ((this.spr_u2528__u21C7_/* $VF was: spr┨⇇ */() & 2) != 0) {
               sprszca sprszca = com.spire.presentation.packages.sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */();
               abyte2 = abyte;
               this.spr_u203C_ = sprszca.spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte, spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(j, 8), spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(i, 8));
               break label21;
            }

            this.spr_u203C_ = sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */()
               .spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte, spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(j, 8), spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(i, 8));
         }

         abyte2 = abyte;
      }

      if (abyte2.length >= 48) {
         int k = sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte, 40);
         int l = sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte, 44);
         if (spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(k, 8) > 0) {
            byte[] abyte1 = new byte[spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(k, 8)];
            boolean flag = true;
            this.spr_u201D_ = abyte1;
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte),
               spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(l, 8),
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_),
               0,
               spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(k, 8)
            );
         }
      }
   }

   @Override
   public void finalize() throws Throwable {
      if (this.spr_u2031_ != null) {
         sprvvja.spr_u246B__u2447__uFEFF__u2014_/* $VF was: spr⑫⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, this.spr_u2031_.length);
      }

      super.finalize();
   }

   public String spr_u2536__u21AE_/* $VF was: spr┶↮ */() {
      return this.spr_u203C_;
   }

   public void spr_u251F__u2031_/* $VF was: spr┟‱ */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprwgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u001ai\u0016b"));
      }

      if (abyte.length != 8) {
         String s = sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "8L\u0007C\u001dK\u0015\u0002?M\u001fA\u0014\u0002=G\u001fE\u0005JQ\n\u0002J\u001eW\u001dFQ@\u0014\u0002I\u0002\u0013[\u0005G\u0002\u000b_"
         );
         throw new sprquha(s, sprwgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u001ai\u0016b"));
      }

      this.spr_u2031_ = spresca.spr_u2502__u2158_/* $VF was: spr│⅘ */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte).spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */(), byte[].class);
   }

   @Override
   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      byte[] abyte;
      short short1 = spresca.spr_u2158__u2157_/* $VF was: spr⅘⅗ */((abyte = this.spr_u257B__u215C_/* $VF was: spr╻⅜ */(40)).length, 9);
      abyte[16] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(short1, 7);
      abyte[17] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(short1 >> 8, 9);
      abyte[20] = (byte)this.spr_u2528__u21C7_/* $VF was: spr┨⇇ */();
      abyte[21] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */((long)this.spr_u2528__u21C7_/* $VF was: spr┨⇇ */(), 10) >> 8, 10), 10
      );
      abyte[22] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */((long)this.spr_u2528__u21C7_/* $VF was: spr┨⇇ */(), 10) >> 16, 10), 10
      );
      abyte[23] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */((long)this.spr_u2528__u21C7_/* $VF was: spr┨⇇ */(), 10) >> 24, 10), 10
      );
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 24, this.spr_u2031_.length);
      return abyte;
   }

   public sprfoda(byte[] abyte) {
      super(2);
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      this.spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(abyte);
   }

   public byte[] spr_u3004__u215C_/* $VF was: spr〄⅜ */() {
      return spresca.spr_u2502__u2158_/* $VF was: spr│⅘ */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_).spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */(), byte[].class);
   }

   public sprfoda() {
      super(2);
      byte[] abyte = new byte[8];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      sprhaia.spr_u2447__u203B_/* $VF was: spr⑇※ */().spr_u2503__u222D__uFEFF__u2014_/* $VF was: spr┃∭﻿— */(this.spr_u2031_);
      this.spr_u2247__u2507_/* $VF was: spr≇┇ */(33281);
   }

   public byte[] spr_u2587__u2013_/* $VF was: spr▇– */() {
      return spresca.spr_u2502__u2158_/* $VF was: spr│⅘ */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_).spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */(), byte[].class);
   }
}
