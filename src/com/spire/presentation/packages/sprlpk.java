package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class sprlpk extends sprxnk {
   private sprlpk() { super(null); }

   public sprlpk(sprhkk ignored) { this(); }

   @Override
   public spryye spr_u2158__u222F_/* $VF was: spr⅘∯ */(sprvhm sprvhm, Object object) throws IOException {
      sprddm sprddm = sprvhm.spr_u250F_/* $VF was: spr┏ */();
      sprlem sprlem = sprddm.spr_u250F_/* $VF was: spr┏ */();
      sprxzl sprxzl = com.spire.presentation.packages.sprxzl.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */());

      sproug sproug;
      try {
         sproug = (sproug)sprvhm.spr_u2156__u21A0_/* $VF was: spr⅖↠ */();
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(sprvuca.spr_u2156__u201C_/* $VF was: spr⅖“ */("j2}/}`}%l/y%})a'/\u0004\\\u0014Z`\u007f5m,f#/+j9"));
      }

      byte[] abyte = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sproug.spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
      if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprcr.spr_u2030_)) {
         this.spr_u25A4__u2031_/* $VF was: spr▤‱ */(abyte);
      }

      sprqxk sprqxkx;
      sprqxk sprqxkx__local26_14;
      if (sprxzl.spr_u258C__u21AE_/* $VF was: spr▌↮ */()) {
         sprqxkx__local26_14 = sprqxkx__local26_14 = sprwim.spr_u2510__u2449_/* $VF was: spr┐⑉ */(sprxzl.spr_u2544__u21C6_/* $VF was: spr╄⇆ */());
      } else {
         spryfm spryfm;
         byte[] abyte1 = (spryfm = sprxzl.spr_u2447__u21C6_/* $VF was: spr⑇⇆ */()).spr_u2512__u00AC_/* $VF was: spr┒¬ */();
         if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprcr.spr_u2030_)) {
            this.spr_u25A4__u2031_/* $VF was: spr▤‱ */(abyte1);
         }

         BigInteger biginteger = new BigInteger(1, abyte1);
         sprzgm sprzgm = spryfm.spr_u2580__u2020_/* $VF was: spr▀† */();
         sprgoh sprgoh = new sprgoh(
            sprzgm.spr_u21AE__u2042_/* $VF was: spr↮⁂ */(),
            sprzgm.spr_u244A__u2030_/* $VF was: spr⑊‰ */(),
            sprzgm.spr_uFE3B__u2031_/* $VF was: spr︻‱ */(),
            sprzgm.spr_u2585__u2030_/* $VF was: spr▅‰ */(),
            spryfm.spr_u2026__u00A9_/* $VF was: spr…© */(),
            biginteger,
            null,
            null
         );
         byte[] abyte2 = spryfm.spr_u2584__u2020_/* $VF was: spr▄† */();
         if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprcr.spr_u2030_)) {
            this.spr_u25A4__u2031_/* $VF was: spr▤‱ */(abyte2);
         }

         spreuh spreuhx = spruhm.spr_u2586__u2501_/* $VF was: spr▆━ */(sprgoh, abyte2);
         sprqxkx__local26_14 = sprqxkx__local26_14 = new sprqxk(sprgoh, spreuhx, spryfm.spr_u2444__u00AC_/* $VF was: spr⑄¬ */());
      }

      spreuh spreuh = spruhm.spr_u2586__u2501_/* $VF was: spr▆━ */(sprqxkx__local26_14.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), abyte);
      return new sprnzk(spreuh, sprqxkx__local26_14);
   }

   private void spr_u25A4__u2031_(byte[] arg0) {
      int var3;
      for(int var10000 = var3 = 0; var10000 < arg0.length / 2; var10000 = var3) {
         byte var2 = arg0[var3];
         arg0[var3] = arg0[arg0.length - 1 - var3];
         int var10001 = arg0.length - 1 - var3;
         ++var3;
         arg0[var10001] = var2;
      }

   }
}
