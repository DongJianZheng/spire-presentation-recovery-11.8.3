package com.spire.presentation.packages;

@sprtea
public class sprmzn {
   private sprzyn spr_u2031_;

   private /* synthetic */ sprzyn spr_u258E__u2507_() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 4;
      int l1 = 1 << 3 ^ 4;
      int i2 = (3 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @sprtea
   public void spr_u322B__u20E1__u250D_/* $VF was: spr㈫⃡┍ */(sprson sprson) {
      sprnwn sprnwnx = new sprnwn(this.spr_u2031_);
      sprnwnx.spr_u25A6__u250D_/* $VF was: spr▦┍ */(sprson.spr_u2013__u2508_/* $VF was: spr–┈ */(), sprson.spr_u222C__u2509_/* $VF was: spr∬┉ */(), sprson.spr_u252F__u2013_/* $VF was: spr┯– */());
      if (sprnwnx.spr_u203C__u2242_/* $VF was: spr‼≂ */()) {
         this.spr_u2507__u2511_/* $VF was: spr┇┑ */();
         sprnwnx.spr_u252B__u250D_/* $VF was: spr┫┍ */();
         this.spr_u258E__u2507_/* $VF was: spr▎┇ */().spr_u2588__u250D_/* $VF was: spr█┍ */((byte)-80);
         sprnwnx.spr_u2514__u2511_/* $VF was: spr└┑ */();
         this.spr_u258E__u2507_/* $VF was: spr▎┇ */().spr_u2588__u250D_/* $VF was: spr█┍ */((byte)-79);
         sprnwnx.spr_u2510__u2511_/* $VF was: spr┐┑ */();
         this.spr_u258E__u2507_/* $VF was: spr▎┇ */().spr_u2588__u250D_/* $VF was: spr█┍ */((byte)-78);
      }
   }

   @sprtea
   public sprmzn(sprzyn sprzyn) {
      this.spr_u2031_ = sprzyn;
   }

   private /* synthetic */ void spr_u2507__u2511_() {
      this.spr_u258E__u2507_().spr_u224C__u2511_((byte)2);
      this.spr_u258E__u2507_().spr_u25A5__u250D_((byte)3);
      this.spr_u258E__u2507_().spr_u2588__u250D_((byte)106);
   }
}
