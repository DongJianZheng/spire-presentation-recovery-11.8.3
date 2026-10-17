package com.spire.presentation.packages;


import com.spire.presentation.packages.sprczo;
import com.spire.presentation.packages.sprgdo;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprjlp;
import com.spire.presentation.packages.sprlfja;
import com.spire.presentation.packages.sprpip;
import com.spire.presentation.packages.sprqgp;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprsto;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprtaz;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprzjn;
import com.spire.presentation.packages.sprzlp;
@sprtea
public class sprmin extends sprzjn {
   private sprgeja spr_u00B6_;
   private sprlfja spr_u201C_ = sprlfja.spr_u2518__u25A0_/* $VF was: spr┘■ */();
   private boolean spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private byte[] spr_u203C_;
   private int spr_u201D_;
   private sprqgp spr_u2031_;

   @Override
   public void spr_u2516__u250C_/* $VF was: spr┖┌ */() {
      switch (this.spr_u2020_) {
         case 0:
         case 4:

            this.spr_u25CD__u250C_/* $VF was: spr◍┌ */(this.spr_u2547__u250B_/* $VF was: spr╇┋ */());
            return;
         case 1:
            this.spr_u25CD__u250C_/* $VF was: spr◍┌ */(this.spr_u2547__u250B_/* $VF was: spr╇┋ */());
            this.spr_u25CD__u250C_/* $VF was: spr◍┌ */(this.spr_u246B__u250C_/* $VF was: spr⑫┌ */());
            return;
         case 2:
            this.spr_u25CD__u250C_/* $VF was: spr◍┌ */(this.spr_u2547__u250B_/* $VF was: spr╇┋ */());
            this.spr_u25CD__u250C_/* $VF was: spr◍┌ */(this.spr_u2557__u250C_/* $VF was: spr╗┌ */());
            return;
         case 3:
            this.spr_u25CD__u250C_/* $VF was: spr◍┌ */(this.spr_u2547__u250B_/* $VF was: spr╇┋ */());
            this.spr_u25CD__u250C_/* $VF was: spr◍┌ */(this.spr_u246B__u250C_/* $VF was: spr⑫┌ */());
            this.spr_u25CD__u250C_/* $VF was: spr◍┌ */(this.spr_u2557__u250C_/* $VF was: spr╗┌ */());
            this.spr_u25CD__u250C_/* $VF was: spr◍┌ */(this.spr_u257B__u250B_/* $VF was: spr╻┋ */());
            return;
         default:
            throw new IllegalStateException(sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("DU~\u001ayOzJeH~_n\u001ahH\u007fIb\u001a}HkJ*We^o\u0014"));
      }
   }

   @Override
   public int spr_u2103__u250C_/* $VF was: spr℃┌ */() {
      switch (this.spr_u2020_) {
         case 0:
         case 2:

            return this.spr_u201D_;
         case 1:
         case 3:
            return this.spr_u201D_ * 2;
         case 4:
            return this.spr_u322F__u20E0__u250B_/* $VF was: spr㈯⃠┋ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         default:
            throw new IllegalStateException(sprjlp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00191#~$+'.8,#;3~5,\"-?~ ,6.w38:2p"));
      }
   }

   @Override
   public int spr_u25A5__u250C_/* $VF was: spr▥┌ */() {
      switch (this.spr_u2020_) {
         case 0:
         case 1:

            return this.spr_u2026_;
         case 2:
         case 3:
            return this.spr_u2026_ * 2;
         case 4:
            return this.spr_u322F__u20E0__u250B_/* $VF was: spr㈯⃠┋ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         default:
            throw new IllegalStateException(sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("DU~\u001ayOzJeH~_n\u001ahH\u007fIb\u001a}HkJ*We^o\u0014"));
      }
   }

   public sprmin(sprgdo sprgdo, sprpip sprpip, sprgeja sprgeja, sprqgp sprqgp) {
      super(sprgdo, sprqgp);
      this.spr_u2031_ = sprpip.spr_u203B__u2122_/* $VF was: spr※™ */();
      this.spr_u2020_ = sprpip.spr_u2013__u250B_/* $VF was: spr–┋ */();
      this.spr_u00B6_ = sprgeja;
      this.spr_u203C_ = sprpip.spr_u2013__u2508_/* $VF was: spr–┈ */();
      sprczo sprczo;
      this.spr_u201D_ = (sprczo = sprsto.spr_u215A__u251B_/* $VF was: spr⅚┛ */(sprpip.spr_u2013__u2508_/* $VF was: spr–┈ */())).spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      this.spr_u2026_ = sprczo.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   private sprqgp spr_u2547__u250B_() {
      return new sprqgp((float)this.spr_u201D_, 0.0F, 0.0F, (float)(-this.spr_u2026_), 0.0F, (float)this.spr_u2026_);
   }

   private void spr_u25CD__u250C_(sprqgp arg0) {
      this.spr_u2513__u250C_().spr_u250C__u250C_(this.spr_u203C_, arg0, (sprtqo)null, this.spr_u222B__u250C_());
   }

   private /* synthetic */ sprqgp spr_u246B__u250C_() {
        return new sprqgp((float)(-this.spr_u201D_), 0.0f, 0.0f, (float)(-this.spr_u2026_), (float)(2 * this.spr_u201D_), (float)this.spr_u2026_);
    }

   private /* synthetic */ sprqgp spr_u2557__u250C_() {
        return new sprqgp((float)this.spr_u201D_, 0.0f, 0.0f, (float)this.spr_u2026_, 0.0f, (float)this.spr_u2026_);
    }

   private /* synthetic */ sprlfja spr_u322F__u20E0__u250B_() {
        if (!this.spr_u2018_) {
            this.spr_u201C_ = this.spr_u2585__u250B_();
        }
        this.spr_u2018_ = true;
        return this.spr_u201C_;
    }

   private com.spire.presentation.packages.sprqgp spr_u257B__u250B_() {
      com.spire.presentation.packages.sprqgp recoveredValue11 = new com.spire.presentation.packages.sprqgp((float)(((float)((-((this.spr_u201D_)))))), (float)(0.0F), (float)(0.0F), (float)(((float)((this.spr_u2026_)))), (float)(((float)(((2 * (this.spr_u201D_)))))), (float)(((float)((this.spr_u2026_)))));
      return (com.spire.presentation.packages.sprqgp)(recoveredValue11);
   }

   private com.spire.presentation.packages.sprlfja spr_u2585__u250B_() {
      com.spire.presentation.packages.sprqgp recoveredValue0 = this.spr_u2031_;
      com.spire.presentation.packages.sprqgp recoveredValue1 = ((com.spire.presentation.packages.sprqgp)(recoveredValue0)).spr_u215E__u2527_();
      com.spire.presentation.packages.sprgeja recoveredValue2 = this.spr_u00B6_;
      com.spire.presentation.packages.sprsuja[] recoveredValue3 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1)).spr_u250A__u2520_((com.spire.presentation.packages.sprgeja)(recoveredValue2));
      com.spire.presentation.packages.sprgeja recoveredValue4 = com.spire.presentation.packages.sprzlp.spr_u25A4__u2527_((com.spire.presentation.packages.sprsuja[])(recoveredValue3));
      com.spire.presentation.packages.sprgeja recoveredValue5 = recoveredValue4;
      float recoveredValue6 = ((com.spire.presentation.packages.sprgeja)(recoveredValue4)).spr_u2580__u2509_();
      int recoveredValue7 = (recoveredValue6 < 0.0F ? -1 : recoveredValue6 == 0.0F ? 0 : 1);
      if (recoveredValue7 >= 0) {
         float recoveredValue8 = ((com.spire.presentation.packages.sprgeja)(recoveredValue5)).spr_u2580__u2509_();
         float recoveredValue9 = ((com.spire.presentation.packages.sprgeja)(recoveredValue5)).spr_u2109__u2513_();
         float recoveredValue10 = com.spire.presentation.packages.sprrgga.spr_u2019__u203B__uFEFF__u2014_((float)(recoveredValue8), (float)(recoveredValue9));
         float recoveredValue11 = recoveredValue10;
         float recoveredValue12 = ((com.spire.presentation.packages.sprgeja)(recoveredValue5)).spr_u250E__u250A_();
         int recoveredValue13 = (recoveredValue12 < 0.0F ? -1 : recoveredValue12 == 0.0F ? 0 : 1);
         if (recoveredValue13 >= 0) {
            float recoveredValue14 = ((com.spire.presentation.packages.sprgeja)(recoveredValue5)).spr_u250E__u250A_();
            float recoveredValue15 = ((com.spire.presentation.packages.sprgeja)(recoveredValue5)).spr_u2518__u250A_();
            float recoveredValue16 = com.spire.presentation.packages.sprrgga.spr_u2019__u203B__uFEFF__u2014_((float)(recoveredValue14), (float)(recoveredValue15));
            float recoveredValue17 = recoveredValue16;
            int recoveredValue18 = 5;
            float recoveredValue19 = (float)(recoveredValue18);
            float recoveredValue20 = (recoveredValue11 + recoveredValue19);
            float recoveredValue21 = recoveredValue20;
            float recoveredValue22 = (float)(recoveredValue18);
            float recoveredValue23 = (recoveredValue17 + recoveredValue22);
            float recoveredValue24 = recoveredValue23;
            com.spire.presentation.packages.sprlfja recoveredValue28 = new com.spire.presentation.packages.sprlfja((int)(((int)(recoveredValue21))), (int)(((int)(recoveredValue24))));
            return (com.spire.presentation.packages.sprlfja)(recoveredValue28);
         } else {
            float recoveredValue29 = ((com.spire.presentation.packages.sprgeja)(recoveredValue5)).spr_u250E__u250A_();
            float recoveredValue30 = -(recoveredValue29);
            int recoveredValue31 = this.spr_u2026_;
            float recoveredValue32 = (float)(recoveredValue31);
            float recoveredValue33 = (recoveredValue30 + recoveredValue32);
            float recoveredValue34 = ((com.spire.presentation.packages.sprgeja)(recoveredValue5)).spr_u2518__u250A_();
            float recoveredValue35 = com.spire.presentation.packages.sprrgga.spr_u2019__u203B__uFEFF__u2014_((float)(recoveredValue33), (float)(recoveredValue34));
            float recoveredValue36 = recoveredValue35;
            int recoveredValue37 = 5;
            float recoveredValue38 = (float)(recoveredValue37);
            float recoveredValue39 = (recoveredValue11 + recoveredValue38);
            float recoveredValue40 = recoveredValue39;
            float recoveredValue41 = (float)(recoveredValue37);
            float recoveredValue42 = (recoveredValue36 + recoveredValue41);
            float recoveredValue43 = recoveredValue42;
            com.spire.presentation.packages.sprlfja recoveredValue47 = new com.spire.presentation.packages.sprlfja((int)(((int)(recoveredValue40))), (int)(((int)(recoveredValue43))));
            return (com.spire.presentation.packages.sprlfja)(recoveredValue47);
         }
      } else {
         float recoveredValue48 = ((com.spire.presentation.packages.sprgeja)(recoveredValue5)).spr_u2580__u2509_();
         float recoveredValue49 = -(recoveredValue48);
         int recoveredValue50 = this.spr_u201D_;
         float recoveredValue51 = (float)(recoveredValue50);
         float recoveredValue52 = (recoveredValue49 + recoveredValue51);
         float recoveredValue53 = ((com.spire.presentation.packages.sprgeja)(recoveredValue5)).spr_u2109__u2513_();
         float recoveredValue54 = com.spire.presentation.packages.sprrgga.spr_u2019__u203B__uFEFF__u2014_((float)(recoveredValue52), (float)(recoveredValue53));
         float recoveredValue55 = recoveredValue54;
         float recoveredValue56 = ((com.spire.presentation.packages.sprgeja)(recoveredValue5)).spr_u250E__u250A_();
         int recoveredValue57 = (recoveredValue56 < 0.0F ? -1 : recoveredValue56 == 0.0F ? 0 : 1);
         if (recoveredValue57 >= 0) {
            float recoveredValue58 = ((com.spire.presentation.packages.sprgeja)(recoveredValue5)).spr_u250E__u250A_();
            float recoveredValue59 = ((com.spire.presentation.packages.sprgeja)(recoveredValue5)).spr_u2518__u250A_();
            float recoveredValue60 = com.spire.presentation.packages.sprrgga.spr_u2019__u203B__uFEFF__u2014_((float)(recoveredValue58), (float)(recoveredValue59));
            float recoveredValue61 = recoveredValue60;
            int recoveredValue62 = 5;
            float recoveredValue63 = (float)(recoveredValue62);
            float recoveredValue64 = (recoveredValue55 + recoveredValue63);
            float recoveredValue65 = recoveredValue64;
            float recoveredValue66 = (float)(recoveredValue62);
            float recoveredValue67 = (recoveredValue61 + recoveredValue66);
            float recoveredValue68 = recoveredValue67;
            com.spire.presentation.packages.sprlfja recoveredValue72 = new com.spire.presentation.packages.sprlfja((int)(((int)(recoveredValue65))), (int)(((int)(recoveredValue68))));
            return (com.spire.presentation.packages.sprlfja)(recoveredValue72);
         } else {
            float recoveredValue73 = ((com.spire.presentation.packages.sprgeja)(recoveredValue5)).spr_u250E__u250A_();
            float recoveredValue74 = -(recoveredValue73);
            int recoveredValue75 = this.spr_u2026_;
            float recoveredValue76 = (float)(recoveredValue75);
            float recoveredValue77 = (recoveredValue74 + recoveredValue76);
            float recoveredValue78 = ((com.spire.presentation.packages.sprgeja)(recoveredValue5)).spr_u2518__u250A_();
            float recoveredValue79 = com.spire.presentation.packages.sprrgga.spr_u2019__u203B__uFEFF__u2014_((float)(recoveredValue77), (float)(recoveredValue78));
            float recoveredValue80 = recoveredValue79;
            int recoveredValue81 = 5;
            float recoveredValue82 = (float)(recoveredValue81);
            float recoveredValue83 = (recoveredValue55 + recoveredValue82);
            float recoveredValue84 = recoveredValue83;
            float recoveredValue85 = (float)(recoveredValue81);
            float recoveredValue86 = (recoveredValue80 + recoveredValue85);
            float recoveredValue87 = recoveredValue86;
            com.spire.presentation.packages.sprlfja recoveredValue91 = new com.spire.presentation.packages.sprlfja((int)(((int)(recoveredValue84))), (int)(((int)(recoveredValue87))));
            return (com.spire.presentation.packages.sprlfja)(recoveredValue91);
         }
      }
   }
}
