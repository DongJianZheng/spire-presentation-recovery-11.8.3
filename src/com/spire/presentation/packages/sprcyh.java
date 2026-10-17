package com.spire.presentation.packages;

public abstract class sprcyh extends sprlsh {
   public int spr_u2157__u2021_/* $VF was: spr⅗‡ */() {
      int i = this.spr_u2588_/* $VF was: spr█ */();
      int j = 31 - spruaf.spr_u2444__u222C_/* $VF was: spr⑄∬ */(i);
      int k = 1;
      sprlsh sprlshx = this;

      label27:
      while (true) {
         for (int l = j; l > 0; l = j) {
            sprlsh sprlshx__local13_20 = sprlshx.spr_u2538__u233C_/* $VF was: spr┸⌼ */(k);
            j--;
            sprlshx__local13_20 = sprlshx__local13_20.spr_u2020__u233C_/* $VF was: spr†⌼ */(sprlshx__local13_20);
            k = i >>> j;
            if (0 == (k & 1)) {
               continue label27;
            }

            sprlshx__local13_20 = sprlshx__local13_20.spr_u2584__u2021_/* $VF was: spr▄‡ */().spr_u2020__u233C_/* $VF was: spr†⌼ */(this);
         }

         if (sprlshx.spr_u21AE_/* $VF was: spr↮ */()) {
            return 0;
         }

         if (sprlshx.spr_u224C_/* $VF was: spr≌ */()) {
            return 1;
         }

         throw new IllegalStateException(
            sprdso.spr_u2156__u201C_/* $VF was: spr⅖“ */("%x\u0018s\u001ex\rzLs\u001ed\u0003dL\u007f\u00026\u0018d\ru\t6\u000fw\u0000u\u0019z\rb\u0005y\u0002")
         );
      }
   }

   public sprlsh spr_u25CF__u2020_/* $VF was: spr●† */() {
      int i;
      if (((i = this.spr_u2588_/* $VF was: spr█ */()) & 1) == 0) {
         throw new IllegalStateException(sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("J'n /2p'a#\")l*{ff#d/l#ffd)pfm\"ffo"));
      }

      int j = i + 1 >>> 1;
      int k = 31 - spruaf.spr_u2444__u222C_/* $VF was: spr⑄∬ */(j);
      int l = 1;
      sprlsh sprlshx = this;

      label22:
      while (true) {
         for (int i1 = k; i1 > 0; i1 = k) {
            sprlsh sprlshx__local52_20 = sprlshx.spr_u2538__u233C_/* $VF was: spr┸⌼ */(l << 1);
            k--;
            sprlshx__local52_20 = sprlshx__local52_20.spr_u2020__u233C_/* $VF was: spr†⌼ */(sprlshx__local52_20);
            l = j >>> k;
            if (0 == (l & 1)) {
               continue label22;
            }

            sprlshx__local52_20 = sprlshx__local52_20.spr_u2538__u233C_/* $VF was: spr┸⌼ */(2).spr_u2020__u233C_/* $VF was: spr†⌼ */(this);
         }

         return sprlshx;
      }
   }

   public boolean spr_u2580__u233B_/* $VF was: spr▀⌻ */() {
      return false;
   }
}
