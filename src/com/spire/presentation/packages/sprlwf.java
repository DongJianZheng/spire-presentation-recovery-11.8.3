package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgdg;
import com.spire.presentation.packages.sprgye;
import com.spire.presentation.packages.sprii;
import com.spire.presentation.packages.sprmag;
import com.spire.presentation.packages.sprsil;
import com.spire.presentation.packages.sprtxf;
import com.spire.presentation.packages.sprwxf;
import com.spire.presentation.packages.spryye;
import java.security.SecureRandom;

public class sprlwf implements sprii {
   private int spr_u2019_;
   private sprtxf spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private SecureRandom spr_u201D_;
   private int spr_u2031_;

   @Override
   public sprsil spr_u2503_/* $VF was: spr┃ */() {
      byte[] abyte1 = new byte[48];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u201D_.nextBytes(abyte);
      return this.spr_u21A0__u224C_/* $VF was: spr↠≌ */(abyte1);
   }

   @Override
   public void spr_u253A_/* $VF was: spr┺ */(sprgye sprgye) {
      this.spr_u00B6_ = (sprtxf)sprgye;
      this.spr_u201D_ = sprgye.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      this.spr_u2018_ = this.spr_u00B6_.spr_u25D1_/* $VF was: spr◑ */().spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      this.spr_u201C_ = this.spr_u00B6_.spr_u25D1_/* $VF was: spr◑ */().spr_u2522__u2046_/* $VF was: spr┢⁆ */();
      this.spr_u2020_ = this.spr_u00B6_.spr_u25D1_/* $VF was: spr◑ */().spr_u2542__u224B_/* $VF was: spr╂≋ */();
      this.spr_u2019_ = this.spr_u00B6_.spr_u25D1_/* $VF was: spr◑ */().spr_u2521__u203B_/* $VF was: spr┡※ */();
      this.spr_u2026_ = this.spr_u00B6_.spr_u25D1_/* $VF was: spr◑ */().spr_u2512__u224C_/* $VF was: spr┒≌ */();
      this.spr_u203C_ = this.spr_u00B6_.spr_u25D1_/* $VF was: spr◑ */().spr_u2506__u2247_/* $VF was: spr┆≇ */();
      this.spr_u2031_ = (this.spr_u2018_ + 7) / 8;
   }

   public sprsil spr_u2446__u2247_/* $VF was: spr⑆≇ */(byte[] abyte) {
      return this.spr_u21A0__u224C_/* $VF was: spr↠≌ */(abyte);
   }

   private /* synthetic */ sprsil spr_u21A0__u224C_(byte[] arg0) {
        sprwxf sprwxf2 = this.spr_u00B6_.spr_u25D1_().spr_u2541__u201C_();
        byte[] byArray = new byte[40 + this.spr_u2031_];
        byte[] byArray2 = new byte[80 + this.spr_u2031_];
        sprwxf2.spr_u233C__u224C_(byArray, byArray2, arg0);
        sprgdg sprgdg2 = new sprgdg(this.spr_u00B6_.spr_u25D1_(), byArray);
        sprmag sprmag2 = new sprmag(this.spr_u00B6_.spr_u25D1_(), byArray2);
        return new sprsil((spryye)sprgdg2, (spryye)sprmag2);
    }
}
