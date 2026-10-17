package com.spire.presentation.packages;


import com.spire.presentation.packages.sprfqn;
import com.spire.presentation.packages.sprlsn;
import com.spire.presentation.packages.sprngp;
import com.spire.presentation.packages.sprsmn;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprvjn;
import com.spire.presentation.packages.sprxln;
import com.spire.presentation.packages.sprxnn;
@sprtea
public class sprbko extends sprsmn {
   private sprsuja spr_u2020_;
   private sprxln spr_u2026_;
   private sprlsn spr_u203C_;
   private boolean spr_u201D_;
   private sprsuja spr_u2031_ = sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */();

   @sprtea
   public static sprxln spr_u2503__u2519_/* $VF was: spr┃┙ */(sprxln sprxln) {
      return new sprbko().spr_u2543__u2519_/* $VF was: spr╃┙ */(sprxln);
   }

   @Override
   public void spr_u2510__u2508_/* $VF was: spr┐┈ */(sprxnn sprxnn) {
      if (!this.spr_u201D_) {
         this.spr_u2031_ = sprxnn.spr_u3004__u2509_/* $VF was: spr〄┉ */();
         this.spr_u201D_ = true;
      }

      this.spr_u203C_.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprxnn);
      this.spr_u2020_ = sprxnn.spr_u2525__u250A_/* $VF was: spr┥┊ */();
      super.spr_u2510__u2508_/* $VF was: spr┐┈ */(sprxnn);
   }

   @Override
   public void spr_u232B__u2508_/* $VF was: spr⌫┈ */(sprlsn sprlsn) {
      if (this.spr_u203C_.spr_u21C6__u2509_/* $VF was: spr⇆┉ */() && this.spr_u201D_) {
         this.spr_u203C_.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(this.spr_u2018__u2516_/* $VF was: spr‘┖ */(this.spr_u2020_, this.spr_u2031_));
      }

      this.spr_u2026_.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(this.spr_u203C_);
      super.spr_u232B__u2508_/* $VF was: spr⌫┈ */(sprlsn);
   }

   @Override
   public void spr_u253E__u2507_/* $VF was: spr┾┇ */(sprlsn sprlsn) {
      this.spr_u203C_ = new sprlsn();
      this.spr_u203C_.spr_u2476__u2509_/* $VF was: spr⑶┉ */(sprlsn.spr_u21C6__u2509_/* $VF was: spr⇆┉ */());
      this.spr_u201D_ = false;
      super.spr_u253E__u2507_/* $VF was: spr┾┇ */(sprlsn);
   }

   @Override
   public void spr_u251C__u2508_/* $VF was: spr├┈ */(sprfqn sprfqn) {
      if (sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0) {
         sprsuja sprsujax = sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2534_/* $VF was: spr┴ */(0);
         if (!this.spr_u201D_) {
            this.spr_u2031_ = sprsujax;
            this.spr_u201D_ = true;
         }

         int i;
         for (int j = i = 1; j < sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = i) {
            sprsuja sprsujax__local57_21 = sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2534_/* $VF was: spr┴ */(i);
            sprlsn sprlsn = this.spr_u203C_;
            sprxnn sprxnn = this.spr_u2018__u2516_/* $VF was: spr‘┖ */(sprsujax__local57_21, sprsujax__local57_21);
            i++;
            sprlsn.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprxnn);
            sprsujax__local57_21 = sprsujax__local57_21;
         }

         this.spr_u2020_ = sprsujax;
         super.spr_u251C__u2508_/* $VF was: spr├┈ */(sprfqn);
      }
   }

   public sprbko() {
      this.spr_u2020_ = sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */();
   }

   private /* synthetic */ sprxnn spr_u2018__u2516_(sprsuja arg0, sprsuja arg1) {
        sprsuja sprsuja2;
        sprngp sprngp2;
        sprngp sprngp3 = sprngp2 = new sprngp(arg0, arg1);
        sprsuja sprsuja3 = sprsuja2 = sprngp3.spr_u2557__u2520_(0.5f * sprngp3.spr_u2031__u2013_());
        return new sprxnn(arg0, sprsuja3, sprsuja3, arg1);
    }


    private  sprxln spr_u2543__u2519_(sprxln arg0) {
        sprbko sprbko2 = this;
        sprbko sprbko3 = this;
        sprbko sprbko4 = this;
        sprbko4.spr_u2026_ = new sprxln();
        arg0.spr_u2591__u2509_(sprbko3);
        sprbko2.spr_u2026_.spr_u3028__u2508_(arg0.spr_u253F__u2509_());
        sprbko3.spr_u2026_.spr_u2502__u2013_(arg0.spr_u2120__u2013_());
        return sprbko2.spr_u2026_;
    }
}
