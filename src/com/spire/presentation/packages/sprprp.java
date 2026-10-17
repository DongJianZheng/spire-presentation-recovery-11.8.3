package com.spire.presentation.packages;

@sprtea
public class sprprp {
   private int spr_u203C_;
   private int spr_u201D_;
   private sprenp spr_u2031_;

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();
      this.spr_u201D_ = -1;
   }

   public String spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprenp.spr_uFE3B__u2529_/* $VF was: spr︻┩ */(this.spr_u2031_)[this.spr_u201D_];
   }

   @sprtea
   public sprprp(sprenp sprenp) {
      this.spr_u2031_ = sprenp;
      this.spr_u203C_ = sprenp.spr_u2541__u2521_/* $VF was: spr╁┡ */(sprenp);
      this.spr_u201D_ = -1;
   }

   public char spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprenp.spr_u2154__u2521_/* $VF was: spr⅔┡ */(this.spr_u2031_)[this.spr_u201D_];
   }

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();

      while (++this.spr_u201D_ < sprenp.spr_u2243__u2529_/* $VF was: spr≃┩ */(this.spr_u2031_)) {
         if (sprenp.spr_u2046__u2529_/* $VF was: spr⁆┩ */(this.spr_u2031_)[this.spr_u201D_] >= 0) {
            return true;
         }
      }

      this.spr_u201D_ = -1;
      return false;
   }


   private /* synthetic */ void spr_u253B__u2521_() {
           sprprp sprprp2 = this;
           if (sprprp2.spr_u203C_ != sprenp.spr_u2541__u2521_((sprenp)sprprp2.spr_u2031_)) {
               throw new IllegalStateException(sprhzz.spr_u2156__u201C_((String)"hwY?Xv_kUpR~Nf\u001cw]l\u001c}YzR?_w]q[zX3\u001ckTz\u001czRjQzN~HvSq\u001c|]q\u001cqSk\u001coNp_zY{\u0012"));
           }
       }


   private /* synthetic */ void spr_u2539__u2521_() {
           if (this.spr_u201D_ == -1) {
               throw new IllegalStateException(sprndz.spr_u2156__u201C_((String)"l3\r8C(@8_<Y4B3\r.E2X1I}O8\r.Y<_)H9\r?H;B/H}L>N8^.D3J}N(_/H3Y}F8T}B/\r+L1X8\u0003"));
           }
       }
}
