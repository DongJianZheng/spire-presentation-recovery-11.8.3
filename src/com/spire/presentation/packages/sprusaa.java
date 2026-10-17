package com.spire.presentation.packages;

public class sprusaa {
   public int spr_u2022_;
   public int spr_u00AE_;
   public int spr_u00A9_;
   public int spr_u2019_;
   public byte[] spr_u00B6_;
   public int spr_u201C_;
   public int spr_u2018_;
   public int spr_u2020_;
   public int spr_u2026_;
   public int spr_u203C_;
   public int spr_u201D_;
   public static final int spr_u2031_ = 36;

   public void spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)this.spr_u201D_);
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)this.spr_u00AE_);
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u00B6_);
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)this.spr_u2019_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u00A9_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2020_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2018_);
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)this.spr_u2026_);
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)this.spr_u203C_);
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)this.spr_u2022_);
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)this.spr_u201C_);
   }

   public void spr_u322B__u20E1__u2515_/* $VF was: spr㈫⃡┕ */(sprujo sprujo) throws Exception {
      this.spr_u201D_ = sprujo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255;
      this.spr_u00AE_ = sprujo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255;
      this.spr_u00B6_ = sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(16);
      this.spr_u2019_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      this.spr_u00A9_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2020_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2018_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2026_ = sprujo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255;
      this.spr_u203C_ = sprujo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255;
      this.spr_u2022_ = sprujo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255;
      this.spr_u201C_ = sprujo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255;
      if (this.spr_u203C_ > 0) {
         throw new Exception(
            spruns.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\t\f:\r+C.C\r/\u00063o\u0014&\u0017'C.C!\u0002\"\u0006o\u0002!\u0007o\u0017'\n<C&\u0010o\r \u0017o\u001a*\u0017o\u0010:\u0013?\f=\u0017*\u0007a"
            )
         );
      }
   }

   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 2 + this.spr_u00B6_.length + 18;
   }
}
