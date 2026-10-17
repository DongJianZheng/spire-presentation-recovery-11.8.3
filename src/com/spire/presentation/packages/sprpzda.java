package com.spire.presentation.packages;

public abstract class sprpzda implements sprxt {
   public byte[] spr_u00A9_;
   public sprfuha[] spr_u2019_;
   public sprfuha[] spr_u00B6_;
   private boolean spr_u201C_;
   public byte[] spr_u2018_;
   public int spr_u2020_ = 1;
   public int spr_u2026_;
   public int spr_u203C_ = 2;
   public int spr_u201D_;
   public int spr_u2031_;

   public static sprpzda spr_u252D__u215B_/* $VF was: spr┭⅛ */(String s) {
      return (sprpzda)sprheia.spr_u224C__u222D__uFEFF__u2014_/* $VF was: spr≌∭﻿— */(s);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   @Override
   public void dispose() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
      sprxcja.spr_u2526__u232C__uFEFF__u2014_/* $VF was: spr┦⌬﻿— */(this);
   }

   public void spr_u21A1__u215F_/* $VF was: spr↡⅟ */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja("value");
      }

      if (abyte.length << 3 != this.spr_u2026_) {
         throw new sprlcia(
            sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(
               sprjxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("(UAo\u0004m\u0006w\t#\bpAg\be\u0007f\u0013f\u000fwAw\tb\u000f#\u0003o\u000e`\n#\u0012j\u001bf")
            )
         );
      }

      this.spr_u2018_ = (byte[])abyte.clone();
   }

   public abstract void spr_u258B__uFE3C_/* $VF was: spr▋︼ */();

   public void spr_u2339__u215F_/* $VF was: spr⌹⅟ */(int i) {
      if (!sprfuha.spr_u2538__u222E__uFEFF__u2014_/* $VF was: spr┸∮﻿— */(this.spr_u2019_, i)) {
         throw new sprlcia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("I#{fq/x#\"(m2\"5w6r)p2g\"\"${fc*e)p/v.o")));
      }

      this.spr_u201D_ = i;
      this.spr_u00A9_ = null;
   }

   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2026_;
   }

   public void spr_u2501__u2022_/* $VF was: spr━• */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja("value");
      }

      int i = abyte.length << 3;
      if (!sprfuha.spr_u2538__u222E__uFEFF__u2014_/* $VF was: spr┸∮﻿— */(this.spr_u2019_, i)) {
         throw new sprlcia(
            sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(
               sprjxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\u0004zAp\by\u0004#\u000fl\u0015#\u0012v\u0011s\u000eq\u0015f\u0005#\u0003zAb\rd\u000eq\bw\tn")
            )
         );
      }

      this.spr_u201D_ = i;
      this.spr_u00A9_ = (byte[])abyte.clone();
   }

   public static sprpzda spr_u2447__u203B_/* $VF was: spr⑇※ */() {
      return spr_u252D__u215B_/* $VF was: spr┭⅛ */("System.Security.Cryptography.SymmetricAlgorithm");
   }

   public abstract void spr_u251F__u215E_/* $VF was: spr┟⅞ */();

   public abstract sprzea spr_u2519__u215E_/* $VF was: spr┙⅞ */(byte[] abyte, byte[] abyte1);

   public int spr_u251B__u2022_/* $VF was: spr┛• */() {
      return this.spr_u201D_;
   }

   public sprzea spr_u2156__u250B_/* $VF was: spr⅖┋ */() {
      return this.spr_u2519__u215E_/* $VF was: spr┙⅞ */(this.spr_u2447_/* $VF was: spr⑇ */(), this.spr_u252A_/* $VF was: spr┪ */());
   }

   public int spr_u21C7__u215E_/* $VF was: spr⇇⅞ */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      String s = sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this)
         .spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
         .substring(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().lastIndexOf(46) + 1);
      return new StringBuilder().insert(0, "System.Security.Cryptography.").append(s).toString();
   }

   public sprpzda() {
      this.spr_u201C_ = false;
   }

   public int spr_u322C__u20DD__u222F_/* $VF was: spr㈬⃝∯ */() {
      return this.spr_u203C_;
   }

   public abstract sprzea spr_u251C__u215F_/* $VF was: spr├⅟ */(byte[] abyte, byte[] abyte1);

   public int spr_u253A__uFE34_/* $VF was: spr┺︴ */() {
      return this.spr_u2020_;
   }

   public void spr_u21A1__u215E_/* $VF was: spr↡⅞ */(int i) {
      if (i > 0 && i <= this.spr_u2026_) {
         this.spr_u2031_ = i;
      } else {
         throw new sprlcia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */(" g#f$c%ifq/x#\"*c4e#pfv.c(\"$n)a-\"5k<g")));
      }
   }

   public void spr_u2243__u2517_/* $VF was: spr≃┗ */(int i) {
      if (!sprjeq.spr_u258A__u2530_/* $VF was: spr▊┰ */(sprcjia.class, i)) {
         throw new sprlcia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprjxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\bs\tf\u0013#\fl\u0005fAm\u000ewAb\u0017b\bo\u0000a\rf")));
      }

      this.spr_u2020_ = i;
   }

   public sprzea spr_u2500__u215E_/* $VF was: spr─⅞ */() {
      return this.spr_u251C__u215F_/* $VF was: spr├⅟ */(this.spr_u2447_/* $VF was: spr⑇ */(), this.spr_u252A_/* $VF was: spr┪ */());
   }

   public boolean spr_u2018__u215F_/* $VF was: spr‘⅟ */(int i) {
      return sprfuha.spr_u2538__u222E__uFEFF__u2014_/* $VF was: spr┸∮﻿— */(this.spr_u2019_, i);
   }

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u201C_) {
         if (this.spr_u00A9_ != null) {
            sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(this.spr_u00A9_, 0, this.spr_u00A9_.length);
            this.spr_u00A9_ = null;
         }

         if (i) {
         }

         this.spr_u201C_ = true;
      }
   }

   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      if (this.spr_u00A9_ == null) {
         this.spr_u258B__uFE3C_/* $VF was: spr▋︼ */();
      }

      return (byte[])this.spr_u00A9_.clone();
   }

   public void spr_u2242__u2592_/* $VF was: spr≂▒ */(int i) {
      if (!sprjeq.spr_u258A__u2530_/* $VF was: spr▊┰ */(sprhwha.class, i)) {
         throw new sprlcia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016c\"f/l!\"+m\"gfl)vfc0c/n'`*g")));
      }

      this.spr_u203C_ = i;
   }

   public sprfuha[] spr_u2533__u215E_/* $VF was: spr┳⅞ */() {
      return this.spr_u2019_;
   }

   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      if (this.spr_u2018_ == null) {
         this.spr_u251F__u215E_/* $VF was: spr┟⅞ */();
      }

      return (byte[])this.spr_u2018_.clone();
   }

   public sprfuha[] spr_u2534__u215E_/* $VF was: spr┴⅞ */() {
      return this.spr_u00B6_;
   }

   public void spr_u2512__u215E_/* $VF was: spr┒⅞ */(int i) {
      if (!sprfuha.spr_u2538__u222E__uFEFF__u2014_/* $VF was: spr┸∮﻿— */(this.spr_u00B6_, i)) {
         throw new sprlcia(
            sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(
               sprjxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\rl\u0002hAp\by\u0004#\u000fl\u0015#\u0012v\u0011s\u000eq\u0015f\u0005#\u0003zAb\rd\u000eq\bw\tn")
            )
         );
      }

      if (this.spr_u2026_ != i) {
         this.spr_u2026_ = i;
         this.spr_u2018_ = null;
      }
   }
}
