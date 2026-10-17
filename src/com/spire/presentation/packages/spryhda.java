package com.spire.presentation.packages;

public abstract class spryhda implements sprzea {
   private boolean spr_u2026_ = false;
   public int spr_u203C_;
   public byte[] spr_u201D_;
   public int spr_u2031_;

   public abstract void spr_u250A__u2018_/* $VF was: spr┊‘ */();

   public byte[] spr_u2538__u215B_/* $VF was: spr┸⅛ */(spreen spreen) {
      if (this.spr_u2026_) {
         throw new sprofia(sprvwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("ARz[H_n\\{Z}[d"));
      }

      byte[] abyte1 = new byte[4096];
      boolean flag = true;
      byte[] abyte = abyte1;

      int i;
      for (int j = i = spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, 4096); j > 0; j = i = spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, 4096)) {
         this.spr_u2504__u215C_/* $VF was: spr┄⅜ */(abyte, 0, i);
      }

      this.spr_u201D_ = this.spr_u2524__u215B_/* $VF was: spr┤⅛ */();
      this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      return this.spr_u201D_;
   }

   public abstract byte[] spr_u2524__u215B_/* $VF was: spr┤⅛ */();

   @Override
   public boolean spr_u25A4__u2018_/* $VF was: spr▤‘ */() {
      return true;
   }

   public int spr_u2122__u2446_/* $VF was: spr™⑆ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u2555__u2019_/* $VF was: spr╕’ */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      if (abyte == null) {
         throw new sprkyja(spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("@TYO]x\\\\O_["));
      }

      if (i < 0) {
         throw new sprawja(sprvwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("`]yF}|oUzV}"), spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u001a\u0019"));
      }

      if (j < 0) {
         throw new sprquha(sprvwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZgC|GJ\\|]}"));
      }

      if (i >= 0 && i <= abyte.length - j) {
         if (abyte1 != null) {
            if (k < 0) {
               throw new sprawja(sprvwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\|GyF}|oUzV}"), spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u001a\u0019"));
            }

            if (k > abyte1.length - j) {
               throw new sprquha(
                  sprvwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("fF}C|GFUo@lG)\u0018)ZgC|GJ\\|]}"),
                  sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("u__[\\EU^"))
               );
            }
         }

         this.spr_u2504__u215C_/* $VF was: spr┄⅜ */(abyte, i, j);
         if (abyte1 != null) {
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), k, j);
         }

         return j;
      } else {
         throw new sprquha(spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("@TYO]x\\\\O_["));
      }
   }

   @Override
   public String toString() {
      String s = sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this)
         .spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
         .substring(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().lastIndexOf(46) + 1);
      return new StringBuilder().insert(0, "System.Security.Cryptography.").append(s).toString();
   }

   public byte[] spr_u2159__u215B_/* $VF was: spr⅙⅛ */(byte[] abyte, int i, int j) {
      if (this.spr_u2026_) {
         throw new sprofia(sprvwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("ARz[H_n\\{Z}[d"));
      }

      if (abyte == null) {
         throw new sprkyja(spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\\\\O_["));
      }

      if (i < 0) {
         throw new sprawja("offset", sprvwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u00139"));
      }

      if (j < 0) {
         throw new sprquha("count", spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u001a\u0019"));
      }

      if (i > abyte.length - j) {
         throw new sprquha(
            sprvwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\oUzV}\u0013\"\u0013j\\|]}"), sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("u__[\\EU^"))
         );
      }

      this.spr_u2504__u215C_/* $VF was: spr┄⅜ */(abyte, i, j);
      this.spr_u201D_ = this.spr_u2524__u215B_/* $VF was: spr┤⅛ */();
      this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      return this.spr_u201D_;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   @Override
   public int spr_u2502_/* $VF was: spr│ */() {
      return 1;
   }

   @Override
   public int spr_u2507_/* $VF was: spr┇ */() {
      return 1;
   }

   @Override
   public void dispose() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
      sprxcja.spr_u2526__u232C__uFEFF__u2014_/* $VF was: spr┦⌬﻿— */(this);
   }

   public byte[] spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */() {
      if (this.spr_u201D_ == null) {
         throw new sprvlia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprvwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\\)[h@a\u0013\u007fReFl\u0013j\\dC|GlW'")));
      } else {
         return this.spr_u201D_;
      }
   }

   public static spryhda spr_u2447__u203B_/* $VF was: spr⑇※ */() {
      return spr_u252D__u215B_/* $VF was: spr┭⅛ */("System.Security.Cryptography.HashAlgorithm");
   }

   public static spryhda spr_u252D__u215B_/* $VF was: spr┭⅛ */(String s) {
      return (spryhda)sprheia.spr_u224C__u222D__uFEFF__u2014_/* $VF was: spr≌∭﻿— */(s);
   }

   @Override
   public boolean spr_u2500__u2018_/* $VF was: spr─‘ */() {
      return true;
   }

   @Override
   public byte[] spr_u222D__u2019_/* $VF was: spr∭’ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja(spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("@TYO]x\\\\O_["));
      }

      if (j < 0) {
         throw new sprquha(sprvwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZgC|GJ\\|]}"));
      }

      if (i > abyte.length - j) {
         throw new sprquha(
            spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("SGJ\\Nf\\OILN\t\u0011\tSGJ\\NjU\\T]"),
            sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprvwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u007fV{Ue\\~"))
         );
      }

      byte[] abyte2 = new byte[j];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, j);
      this.spr_u2504__u215C_/* $VF was: spr┄⅜ */(abyte, i, j);
      this.spr_u201D_ = this.spr_u2524__u215B_/* $VF was: spr┤⅛ */();
      this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      return abyte2;
   }

   public abstract void spr_u2504__u215C_/* $VF was: spr┄⅜ */(byte[] abyte, int i, int j);

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      this.spr_u2026_ = true;
   }

   public byte[] spr_u2518__u215C_/* $VF was: spr┘⅜ */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\\\\O_["));
      } else {
         return this.spr_u2159__u215B_/* $VF was: spr⅙⅛ */(abyte, 0, abyte.length);
      }
   }
}
