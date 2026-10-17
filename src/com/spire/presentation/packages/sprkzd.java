package com.spire.presentation.packages;


import com.spire.presentation.packages.spraa;
import com.spire.presentation.packages.sprbod;
import com.spire.presentation.packages.sprcyd;
import com.spire.presentation.packages.sprem;
import com.spire.presentation.packages.sprfya;
import com.spire.presentation.packages.sprlqe;
import com.spire.presentation.packages.sprn;
import com.spire.presentation.packages.sprqa;
import com.spire.presentation.packages.sprqqd;
import com.spire.presentation.packages.sprvre;
import com.spire.presentation.packages.sprwme;
import com.spire.presentation.packages.sprwxd;
import com.spire.presentation.packages.sprxue;
public class sprkzd {
   private boolean spr_u2020_;
   private sprem spr_u2026_;
   private spraa spr_u203C_;
   private sprn spr_u201D_;
   private sprn spr_u2031_;

   public sprkzd spr_u2536__u21A1_/* $VF was: spr┶↡ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
      return this;
   }

   public sprkzd spr_u2513__u21A0_/* $VF was: spr┓↠ */(sprn sprn) {
      this.spr_u201D_ = sprn;
      return this;
   }

   public sprkzd spr_u2523__u21A0_/* $VF was: spr┣↠ */(sprn sprn) {
      this.spr_u2031_ = sprn;
      return this;
   }

   public sprbod spr_uFE3C__u21A0_/* $VF was: spr︼↠ */(sprqa sprqa, sprcyd sprcyd) throws sprfya {
      sprwme sprwme = new sprwme(new sprvre(sprcyd.spr_u2509__u201D_/* $VF was: spr┉” */()));
      sprbod sprbod = this.spr_u2547__u21A1_/* $VF was: spr╇↡ */(sprqa, sprwme);
      sprbod.spr_u2578__u21A1_/* $VF was: spr╸↡ */(sprcyd);
      return sprbod;
   }

   public sprkzd(spraa spraa, sprem sprem) {
      this.spr_u203C_ = spraa;
      this.spr_u2026_ = sprem;
   }

   public sprkzd(spraa spraa) {
      this(spraa, new sprwxd());
   }

   public sprbod spr_u257D__u21A0_/* $VF was: spr╽↠ */(sprqa sprqa, byte[] abyte) throws sprfya {
      sprwme sprwme = new sprwme(new sprlqe(abyte));
      return this.spr_u2547__u21A1_/* $VF was: spr╇↡ */(sprqa, sprwme);
   }

   private /* synthetic */ sprbod spr_u2547__u21A1_(sprqa arg0, sprwme arg1) throws sprfya {
        if (this.spr_u2020_) {
            sprkzd sprkzd2 = this;
            return new sprbod(arg1, arg0, sprkzd2.spr_u203C_, sprkzd2.spr_u2026_, true);
        }
        if (this.spr_u201D_ != null || this.spr_u2031_ != null) {
            if (this.spr_u201D_ == null) {
                sprkzd sprkzd3 = this;
                sprkzd3.spr_u201D_ = new sprqqd();
            }
            sprkzd sprkzd4 = this;
            sprkzd sprkzd5 = this;
            return new sprbod(arg1, arg0, sprkzd4.spr_u203C_, sprkzd4.spr_u2026_, sprkzd5.spr_u201D_, sprkzd5.spr_u2031_);
        }
        sprkzd sprkzd6 = this;
        return new sprbod(arg1, arg0, sprkzd6.spr_u203C_, sprkzd6.spr_u2026_);
    }
}
