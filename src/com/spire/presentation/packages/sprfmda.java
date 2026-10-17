package com.spire.presentation.packages;

public class sprfmda extends sprsnda {
   private Object spr_u203C_ = new Object();
   private static final int spr_u201D_ = 13;
   private byte[] spr_u2031_;

   @Override
   public byte[] spr_u2542__u215B_/* $VF was: spr╂⅛ */(byte i, byte[] abyte) {
      synchronized (this.spr_u203C_) {
         if (this.spr_u2031_ == null) {
            byte[] abyte1 = new byte[13];
            boolean flag = true;
            this.spr_u2031_ = abyte1;
         }

         long j = spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */(), sprvida.class)
            ? this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_uFE3B__u215D_/* $VF was: spr︻⅝ */()
            : this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2530__u215D_/* $VF was: spr┰⅝ */();
         this.spr_u2109__u215B_/* $VF was: spr℉⅛ */(this.spr_u2031_, 0, j);
         this.spr_u2031_[8] = (byte)i;
         this.spr_u00AE__u215C_/* $VF was: spr®⅜ */(this.spr_u2031_, 9, this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u3004__u00A9_/* $VF was: spr〄© */());
         this.spr_u00AE__u215C_/* $VF was: spr®⅜ */(this.spr_u2031_, 11, spresca.spr_u2158__u2157_/* $VF was: spr⅘⅗ */(abyte.length, 9));
         sprzuda sprzuda;
         (sprzuda = this.spr_u224B__u215C_/* $VF was: spr≋⅜ */()).spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u2031_, 0, this.spr_u2031_.length, this.spr_u2031_, 0);
         sprzuda.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte, 0, abyte.length, abyte, 0);
         sprzuda.spr_u222D__u2019_/* $VF was: spr∭’ */(sprsnda.spr_u2026_, 0, 0);
         return sprzuda.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */();
      }
   }

   @Override
   public void spr_u2581__u215B_/* $VF was: spr▁⅛ */() {
      sprhlda sprhlda = new sprhlda(
         this.spr_u2449__u215B_/* $VF was: spr⑉⅛ */(
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u215E__uFE34_/* $VF was: spr⅞︴ */(),
            "key expansion",
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u00AE__u215E_/* $VF was: spr®⅞ */(),
            this.spr_u250A__u215C_/* $VF was: spr┊⅜ */()
         )
      );
      this.spr_u2531__u00AC_/* $VF was: spr┱¬ */()
         .spr_u252C__u215D_/* $VF was: spr┬⅝ */()
         .spr_u2507__u215D_/* $VF was: spr┇⅝ */(sprhlda.spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u2122__u2446_/* $VF was: spr™⑆ */()));
      this.spr_u2531__u00AC_/* $VF was: spr┱¬ */()
         .spr_u252C__u215D_/* $VF was: spr┬⅝ */()
         .spr_u222F__u215D_/* $VF was: spr∯⅝ */(sprhlda.spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u2122__u2446_/* $VF was: spr™⑆ */()));
      this.spr_u2531__u00AC_/* $VF was: spr┱¬ */()
         .spr_u2580__u215D_/* $VF was: spr▀⅝ */(sprhlda.spr_u2046__u2514_/* $VF was: spr⁆└ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_uFEFF__u2014__u215C_/* $VF was: spr﻿—⅜ */(), 6)));
      this.spr_u2531__u00AC_/* $VF was: spr┱¬ */()
         .spr_u2588__u215C_/* $VF was: spr█⅜ */(sprhlda.spr_u2046__u2514_/* $VF was: spr⁆└ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_uFEFF__u2014__u215C_/* $VF was: spr﻿—⅜ */(), 6)));
      sprfmda sprfmda;
      if (!this.spr_uFEFF__u2014__u232C_/* $VF was: spr﻿—⌬ */()) {
         if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u215C__u2031_/* $VF was: spr⅜‱ */(), 6) != 0) {
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */()
               .spr_u2541__u215D_/* $VF was: spr╁⅝ */(sprhlda.spr_u2046__u2514_/* $VF was: spr⁆└ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u215C__u2031_/* $VF was: spr⅜‱ */(), 6)));
            sprmqda sprmqda = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */();
            sprfmda = this;
            sprmqda.spr_u222B__u215D_/* $VF was: spr∫⅝ */(sprhlda.spr_u2046__u2514_/* $VF was: spr⁆└ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u215C__u2031_/* $VF was: spr⅜‱ */(), 6)));
         } else {
            sprfmda = this;
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2541__u215D_/* $VF was: spr╁⅝ */(sprsnda.spr_u2026_);
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u222B__u215D_/* $VF was: spr∫⅝ */(sprsnda.spr_u2026_);
         }
      } else {
         byte[] abyte = this.spr_u2449__u215B_/* $VF was: spr⑉⅛ */(
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u322F__u20E0__u215D_/* $VF was: spr㈯⃠⅝ */(),
            sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\n\u0012\u0003\u0015\u0012[\u0011\t\u000f\u000f\u0003[\r\u001e\u001f"),
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2590__u215C_/* $VF was: spr▐⅜ */(),
            spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2020__u215C_/* $VF was: spr†⅜ */(), 6)
         );
         byte[] abyte1 = this.spr_u2449__u215B_/* $VF was: spr⑉⅛ */(
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2157__u215D_/* $VF was: spr⅗⅝ */(),
            sprueaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("?l>\u007f){l~>`8llb)p"),
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2590__u215C_/* $VF was: spr▐⅜ */(),
            spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2020__u215C_/* $VF was: spr†⅜ */(), 6)
         );
         this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2580__u215D_/* $VF was: spr▀⅝ */(abyte);
         this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2588__u215C_/* $VF was: spr█⅜ */(abyte1);
         if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u215C__u2031_/* $VF was: spr⅜‱ */(), 6) > 0) {
            byte[] abyte2;
            byte[] abyte3 = abyte2 = this.spr_u2449__u215B_/* $VF was: spr⑉⅛ */(
               sprsnda.spr_u2026_,
               sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("20[\u0004\u0017\t\u0018\r"),
               this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2590__u215C_/* $VF was: spr▐⅜ */(),
               spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u215C__u2031_/* $VF was: spr⅜‱ */(), 6) * 2
            );
            sprmqda sprmqdax = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */();
            byte[] abyte4 = new byte[this.spr_u215C__u2031_/* $VF was: spr⅜‱ */()];
            boolean flag = true;
            sprmqdax.spr_u2541__u215D_/* $VF was: spr╁⅝ */(abyte4);
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte3),
               0,
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u215E__u215C_/* $VF was: spr⅞⅜ */()),
               0,
               this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u215E__u215C_/* $VF was: spr⅞⅜ */().length
            );
            sprmqdax = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */();
            abyte4 = new byte[this.spr_u215C__u2031_/* $VF was: spr⅜‱ */()];
            flag = true;
            sprmqdax.spr_u222B__u215D_/* $VF was: spr∫⅝ */(abyte4);
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2),
               spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u215C__u2031_/* $VF was: spr⅜‱ */(), 6),
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u3028__u215D_/* $VF was: spr〨⅝ */()),
               0,
               this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u3028__u215D_/* $VF was: spr〨⅝ */().length
            );
            sprfmda = this;
         } else {
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2541__u215D_/* $VF was: spr╁⅝ */(sprsnda.spr_u2026_);
            sprfmda = this;
            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u222B__u215D_/* $VF was: spr∫⅝ */(sprsnda.spr_u2026_);
         }
      }

      sprrkda.spr_u233A__u215D_/* $VF was: spr⌺⅝ */(sprfmda.spr_u2531__u00AC_/* $VF was: spr┱¬ */());
      sprhlda.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u322D__u20DF__u215B_/* $VF was: spr㈭⃟⅛ */(byte[] abyte) {
      sprmqda sprmqda = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */();
      byte[] abyte1 = new byte[abyte.length];
      boolean flag = true;
      sprmqda.spr_u2026__uFE3B_/* $VF was: spr…︻ */(abyte1);
      this.spr_u2531__u00AC_/* $VF was: spr┱¬ */()
         .spr_u2026__uFE3B_/* $VF was: spr…︻ */(this.spr_u2449__u215B_/* $VF was: spr⑉⅛ */(abyte, "master secret", this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2590__u215C_/* $VF was: spr▐⅜ */(), 48));
   }

   public sprfmda(short i, String s, int j, int k, int l, boolean i1, boolean j1, byte k1, byte l1, short i2, byte j2, byte k2) {
      super((short)i, s, j, k, l, (boolean)i1, (boolean)j1, (byte)k1, (byte)l1, (short)i2, (byte)j2, (byte)k2);
   }

   @Override
   public byte[] spr_u232C__u215C_/* $VF was: spr⌬⅜ */(byte i, byte[] abyte) {
      synchronized (this.spr_u203C_) {
         if (this.spr_u2031_ == null) {
            byte[] abyte1 = new byte[13];
            boolean flag = true;
            this.spr_u2031_ = abyte1;
         }

         long j = spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */(), sprvida.class)
            ? this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2530__u215D_/* $VF was: spr┰⅝ */()
            : this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_uFE3B__u215D_/* $VF was: spr︻⅝ */();
         this.spr_u2109__u215B_/* $VF was: spr℉⅛ */(this.spr_u2031_, 0, j);
         this.spr_u2031_[8] = (byte)i;
         this.spr_u00AE__u215C_/* $VF was: spr®⅜ */(this.spr_u2031_, 9, this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u3004__u00A9_/* $VF was: spr〄© */());
         this.spr_u00AE__u215C_/* $VF was: spr®⅜ */(this.spr_u2031_, 11, spresca.spr_u2158__u2157_/* $VF was: spr⅘⅗ */(abyte.length, 9));
         sprzuda sprzuda;
         (sprzuda = this.spr_u2514__u215B_/* $VF was: spr└⅛ */()).spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u2031_, 0, this.spr_u2031_.length, this.spr_u2031_, 0);
         sprzuda.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte, 0, abyte.length, abyte, 0);
         sprzuda.spr_u222D__u2019_/* $VF was: spr∭’ */(sprsnda.spr_u2026_, 0, 0);
         return sprzuda.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */();
      }
   }
}
