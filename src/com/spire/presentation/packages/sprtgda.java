package com.spire.presentation.packages;

public class sprtgda extends sprsnda {
   private byte[] spr_u2020_;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private static final int spr_u2031_ = 11;

   public sprtgda(short i, String s, int j, int k, int l, boolean i1, boolean j1, byte k1, byte l1, short i2, byte j2, byte k2) {
      super((short)i, s, j, k, l, (boolean)i1, (boolean)j1, (byte)k1, (byte)l1, (short)i2, (byte)j2, (byte)k2);
      int l2 = k == 0 ? 48 : 40;
      int j3 = 0;
      byte[] abyte1 = new byte[l2];
      boolean flag1 = true;
      this.spr_u2020_ = abyte1;
      byte[] abyte = new byte[l2];
      boolean flag = true;
      this.spr_u201D_ = abyte;

      for (int i3 = 0; j3 < l2; j3 = i3) {
         this.spr_u2020_[i3] = 54;
         this.spr_u201D_[i3++] = 92;
      }
   }

   @Override
   public void spr_u322D__u20DF__u215B_/* $VF was: spr㈭⃟⅛ */(byte[] abyte) {
      sprhlda sprhldax;
      sprhlda sprhldax__local29_15 = sprhldax = new sprhlda();
      sprhldax__local29_15.spr_u25A1__u00A9_/* $VF was: spr□© */(
         this.spr_u2581__u215C_/* $VF was: spr▁⅜ */(abyte, sprpsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d"), this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2590__u215C_/* $VF was: spr▐⅜ */())
      );
      sprhldax__local29_15.spr_u25A1__u00A9_/* $VF was: spr□© */(
         this.spr_u2581__u215C_/* $VF was: spr▁⅜ */(abyte, sprabz.spr_u2156__u201C_/* $VF was: spr⅖“ */("_w"), this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2590__u215C_/* $VF was: spr▐⅜ */())
      );
      sprhldax__local29_15.spr_u25A1__u00A9_/* $VF was: spr□© */(
         this.spr_u2581__u215C_/* $VF was: spr▁⅜ */(abyte, sprpsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fI\u001f"), this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2590__u215C_/* $VF was: spr▐⅜ */())
      );
      this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2026__uFE3B_/* $VF was: spr…︻ */(sprhldax__local29_15.spr_u2584__u222B_/* $VF was: spr▄∫ */());
   }

   @Override
   public void spr_u2581__u215B_/* $VF was: spr▁⅛ */() {
      sprhlda sprhlda = new sprhlda();
      char c0 = 'A';
      int i = 1;

      for (sprhlda sprhldax = sprhlda; sprhldax.spr_u2031__u2013_/* $VF was: spr‱– */() < this.spr_u250A__u215C_/* $VF was: spr┊⅜ */(); c0++) {
         String s = sprraia.spr_u201D_;

         int j;
         for (int l = j = 0; l < i; l = j) {
            j++;
            s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, sprmbka.spr_u00A9__u2447__uFEFF__u2014_/* $VF was: spr©⑇﻿— */(c0));
         }

         byte[] abyte3 = this.spr_u2581__u215C_/* $VF was: spr▁⅜ */(
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u215E__uFE34_/* $VF was: spr⅞︴ */(), s.toString(), this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u00AE__u215E_/* $VF was: spr®⅞ */()
         );
         int k = sprhlda.spr_u2031__u2013_/* $VF was: spr‱– */() + abyte3.length > this.spr_u250A__u215C_/* $VF was: spr┊⅜ */()
            ? this.spr_u250A__u215C_/* $VF was: spr┊⅜ */() - spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprhlda.spr_u2031__u2013_/* $VF was: spr‱– */(), 11)
            : abyte3.length;
         sprhldax = sprhlda;
         sprhlda.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte3, 0, k);
         i++;
      }

      sprhlda sprhldax = new sprhlda(sprhlda.spr_u2584__u222B_/* $VF was: spr▄∫ */());
      this.spr_u2531__u00AC_/* $VF was: spr┱¬ */()
         .spr_u252C__u215D_/* $VF was: spr┬⅝ */()
         .spr_u2507__u215D_/* $VF was: spr┇⅝ */(sprhldax.spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u2122__u2446_/* $VF was: spr™⑆ */()));
      this.spr_u2531__u00AC_/* $VF was: spr┱¬ */()
         .spr_u252C__u215D_/* $VF was: spr┬⅝ */()
         .spr_u222F__u215D_/* $VF was: spr∯⅝ */(sprhldax.spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u2122__u2446_/* $VF was: spr™⑆ */()));
      this.spr_u2531__u00AC_/* $VF was: spr┱¬ */()
         .spr_u2580__u215D_/* $VF was: spr▀⅝ */(sprhldax.spr_u2046__u2514_/* $VF was: spr⁆└ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_uFEFF__u2014__u215C_/* $VF was: spr﻿—⅜ */(), 6)));
      this.spr_u2531__u00AC_/* $VF was: spr┱¬ */()
         .spr_u2588__u215C_/* $VF was: spr█⅜ */(sprhldax.spr_u2046__u2514_/* $VF was: spr⁆└ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_uFEFF__u2014__u215C_/* $VF was: spr﻿—⅜ */(), 6)));
      sprtgda sprtgda;
      if (!this.spr_uFEFF__u2014__u232C_/* $VF was: spr﻿—⌬ */()) {
         if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u215C__u2031_/* $VF was: spr⅜‱ */(), 6) != 0) {
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */()
               .spr_u2541__u215D_/* $VF was: spr╁⅝ */(sprhldax.spr_u2046__u2514_/* $VF was: spr⁆└ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u215C__u2031_/* $VF was: spr⅜‱ */(), 6)));
            sprmqda sprmqda = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */();
            sprtgda = this;
            sprmqda.spr_u222B__u215D_/* $VF was: spr∫⅝ */(sprhldax.spr_u2046__u2514_/* $VF was: spr⁆└ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u215C__u2031_/* $VF was: spr⅜‱ */(), 6)));
         } else {
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2541__u215D_/* $VF was: spr╁⅝ */(sprsnda.spr_u2026_);
            sprtgda = this;
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u222B__u215D_/* $VF was: spr∫⅝ */(sprsnda.spr_u2026_);
         }
      } else {
         sprbbia sprbbiax;
         sprbbia sprbbiax__local94_18 = sprbbiax = sprbbia.spr_u2447__u203B_/* $VF was: spr⑇※ */();
         byte[] abyte6 = new byte[sprbbiax__local94_18.spr_u2122__u2446_/* $VF was: spr™⑆ */() >> 3];
         boolean flag = true;
         byte[] abyte = abyte6;
         sprbbiax__local94_18.spr_u2555__u2019_/* $VF was: spr╕’ */(
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u322F__u20E0__u215D_/* $VF was: spr㈯⃠⅝ */(), 0, this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u322F__u20E0__u215D_/* $VF was: spr㈯⃠⅝ */().length, abyte, 0
         );
         sprbbiax__local94_18.spr_u222D__u2019_/* $VF was: spr∭’ */(
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2590__u215C_/* $VF was: spr▐⅜ */(), 0, this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2590__u215C_/* $VF was: spr▐⅜ */().length
         );
         abyte6 = new byte[this.spr_u2020__u215C_/* $VF was: spr†⅜ */()];
         flag = true;
         byte[] abyte1 = abyte6;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprbbiax__local94_18.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */()),
            0,
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1),
            0,
            spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2020__u215C_/* $VF was: spr†⅜ */(), 6)
         );
         sprbbiax__local94_18.spr_u250A__u2018_/* $VF was: spr┊‘ */();
         sprbbiax__local94_18.spr_u2555__u2019_/* $VF was: spr╕’ */(
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2157__u215D_/* $VF was: spr⅗⅝ */(), 0, this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2157__u215D_/* $VF was: spr⅗⅝ */().length, abyte, 0
         );
         sprbbiax__local94_18.spr_u222D__u2019_/* $VF was: spr∭’ */(
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u00AE__u215E_/* $VF was: spr®⅞ */(), 0, this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u00AE__u215E_/* $VF was: spr®⅞ */().length
         );
         byte[] abyte7 = new byte[this.spr_u2020__u215C_/* $VF was: spr†⅜ */()];
         boolean flag1 = true;
         byte[] abyte2 = abyte7;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprbbiax__local94_18.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */()),
            0,
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2),
            0,
            spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2020__u215C_/* $VF was: spr†⅜ */(), 6)
         );
         this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2580__u215D_/* $VF was: spr▀⅝ */(abyte1);
         this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2588__u215C_/* $VF was: spr█⅜ */(abyte2);
         if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u215C__u2031_/* $VF was: spr⅜‱ */(), 6) > 0) {
            sprbbiax__local94_18.spr_u250A__u2018_/* $VF was: spr┊‘ */();
            byte[] abyte4 = sprbbiax__local94_18.spr_u2159__u215B_/* $VF was: spr⅙⅛ */(
               this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2590__u215C_/* $VF was: spr▐⅜ */(), 0, this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2590__u215C_/* $VF was: spr▐⅜ */().length
            );
            sprmqda sprmqdax = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */();
            byte[] abyte8 = new byte[this.spr_u215C__u2031_/* $VF was: spr⅜‱ */()];
            flag1 = true;
            sprmqdax.spr_u2541__u215D_/* $VF was: spr╁⅝ */(abyte8);
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte4),
               0,
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u215E__u215C_/* $VF was: spr⅞⅜ */()),
               0,
               spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u215C__u2031_/* $VF was: spr⅜‱ */(), 6)
            );
            sprbbiax__local94_18.spr_u250A__u2018_/* $VF was: spr┊‘ */();
            byte[] abyte5 = sprbbiax__local94_18.spr_u2159__u215B_/* $VF was: spr⅙⅛ */(
               this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u00AE__u215E_/* $VF was: spr®⅞ */(), 0, this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u00AE__u215E_/* $VF was: spr®⅞ */().length
            );
            sprmqdax = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */();
            sprtgda = this;
            byte[] abyte9 = new byte[this.spr_u215C__u2031_/* $VF was: spr⅜‱ */()];
            flag1 = true;
            sprmqdax.spr_u222B__u215D_/* $VF was: spr∫⅝ */(abyte9);
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte5),
               0,
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u3028__u215D_/* $VF was: spr〨⅝ */()),
               0,
               spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u215C__u2031_/* $VF was: spr⅜‱ */(), 6)
            );
         } else {
            sprtgda = this;
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2541__u215D_/* $VF was: spr╁⅝ */(sprsnda.spr_u2026_);
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u222B__u215D_/* $VF was: spr∫⅝ */(sprsnda.spr_u2026_);
         }
      }

      sprrkda.spr_u233A__u215D_/* $VF was: spr⌺⅝ */(sprtgda.spr_u2531__u00AC_/* $VF was: spr┱¬ */());
      sprhldax.spr_u2504_/* $VF was: spr┄ */();
      sprhlda.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public byte[] spr_u232C__u215C_/* $VF was: spr⌬⅜ */(byte i, byte[] abyte) {
      spryhda spryhda = this.spr_u2154__u215B_/* $VF was: spr⅔⅛ */();
      byte[] abyte1 = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u2593__u215D_/* $VF was: spr▓⅝ */();
      spryhda.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte1, 0, abyte1.length, abyte1, 0);
      spryhda.spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u2020_, 0, this.spr_u2020_.length, this.spr_u2020_, 0);
      if (this.spr_u203C_ == null) {
         byte[] abyte3 = new byte[11];
         boolean flag = true;
         this.spr_u203C_ = abyte3;
      }

      long j = spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */(), sprvida.class)
         ? this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2530__u215D_/* $VF was: spr┰⅝ */()
         : this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_uFE3B__u215D_/* $VF was: spr︻⅝ */();
      this.spr_u2109__u215B_/* $VF was: spr℉⅛ */(this.spr_u203C_, 0, j);
      this.spr_u203C_[8] = (byte)i;
      this.spr_u00AE__u215C_/* $VF was: spr®⅜ */(this.spr_u203C_, 9, spresca.spr_u2158__u2157_/* $VF was: spr⅘⅗ */(abyte.length, 9));
      spryhda.spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u203C_, 0, this.spr_u203C_.length, this.spr_u203C_, 0);
      spryhda.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte, 0, abyte.length, abyte, 0);
      spryhda.spr_u222D__u2019_/* $VF was: spr∭’ */(sprsnda.spr_u2026_, 0, 0);
      byte[] abyte2 = spryhda.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */();
      spryhda.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      spryhda.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte1, 0, abyte1.length, abyte1, 0);
      spryhda.spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u201D_, 0, this.spr_u201D_.length, this.spr_u201D_, 0);
      spryhda.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte2, 0, abyte2.length, abyte2, 0);
      spryhda.spr_u222D__u2019_/* $VF was: spr∭’ */(sprsnda.spr_u2026_, 0, 0);
      return spryhda.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */();
   }

   @Override
   public byte[] spr_u2542__u215B_/* $VF was: spr╂⅛ */(byte i, byte[] abyte) {
      spryhda spryhda = this.spr_u2154__u215B_/* $VF was: spr⅔⅛ */();
      byte[] abyte1 = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u25A1__u215C_/* $VF was: spr□⅜ */().spr_u2153__u215D_/* $VF was: spr⅓⅝ */();
      spryhda.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte1, 0, abyte1.length, abyte1, 0);
      spryhda.spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u2020_, 0, this.spr_u2020_.length, this.spr_u2020_, 0);
      if (this.spr_u203C_ == null) {
         byte[] abyte3 = new byte[11];
         boolean flag = true;
         this.spr_u203C_ = abyte3;
      }

      long j = spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */(), sprvida.class)
         ? this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_uFE3B__u215D_/* $VF was: spr︻⅝ */()
         : this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2530__u215D_/* $VF was: spr┰⅝ */();
      this.spr_u2109__u215B_/* $VF was: spr℉⅛ */(this.spr_u203C_, 0, j);
      this.spr_u203C_[8] = (byte)i;
      this.spr_u00AE__u215C_/* $VF was: spr®⅜ */(this.spr_u203C_, 9, spresca.spr_u2158__u2157_/* $VF was: spr⅘⅗ */(abyte.length, 9));
      spryhda.spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u203C_, 0, this.spr_u203C_.length, this.spr_u203C_, 0);
      spryhda.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte, 0, abyte.length, abyte, 0);
      spryhda.spr_u222D__u2019_/* $VF was: spr∭’ */(sprsnda.spr_u2026_, 0, 0);
      byte[] abyte2 = spryhda.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */();
      spryhda.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      spryhda.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte1, 0, abyte1.length, abyte1, 0);
      spryhda.spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u201D_, 0, this.spr_u201D_.length, this.spr_u201D_, 0);
      spryhda.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte2, 0, abyte2.length, abyte2, 0);
      spryhda.spr_u222D__u2019_/* $VF was: spr∭’ */(sprsnda.spr_u2026_, 0, 0);
      return spryhda.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */();
   }

   private byte[] spr_u2581__u215C_(byte[] arg0, String arg1, byte[] arg2) {
      sprbbia var4 = sprbbia.spr_u2447__u203B_();
      sprwtha var5 = sprwtha.spr_u2447__u203B_();
      sprhlda var6;
      sprhlda var10000 = var6 = new sprhlda();
      var6.spr_u25A1__u00A9_(sprszca.spr_u2536__u215B_().spr_u2557__u2513_(arg1));
      var6.spr_u25A1__u00A9_(arg0);
      var6.spr_u25A1__u00A9_(arg2);
      byte[] var7 = ((spryhda)var5).spr_u2159__u215B_(var6.spr_u2584__u222B_(), 0, spresca.spr_u232E__u2158_(var6.spr_u2031__u2013_(), 11));
      var10000.spr_u2504_();
      var6.spr_u25A1__u00A9_(arg0);
      var10000.spr_u25A1__u00A9_(var7);
      byte[] var8 = ((spryhda)var4).spr_u2159__u215B_(var6.spr_u2584__u222B_(), 0, spresca.spr_u232E__u2158_(var6.spr_u2031__u2013_(), 11));
      var10000.spr_u2504_();
      return var8;
   }
}
