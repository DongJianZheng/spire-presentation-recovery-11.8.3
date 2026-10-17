package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbyk;
import com.spire.presentation.packages.sprcom;
import com.spire.presentation.packages.sprev;
import com.spire.presentation.packages.sprfnj;
import com.spire.presentation.packages.sprhzk;
import com.spire.presentation.packages.spridn;
import com.spire.presentation.packages.sprjcf;
import com.spire.presentation.packages.sprnjk;
import com.spire.presentation.packages.sprnuk;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpsh;
import com.spire.presentation.packages.sprpxk;
import com.spire.presentation.packages.sprqx;
import com.spire.presentation.packages.sprtu;
import com.spire.presentation.packages.sprucq;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxkj;
import com.spire.presentation.packages.spryye;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.security.PrivateKey;

public class sprcjj implements sprev {
   public transient spryye spr_u2018_;
   private final byte[] spr_u2020_;
   private final boolean spr_u2026_;
   public transient int spr_u203C_;
   public transient spryye spr_u201D_;
   public static final long spr_u2031_ = 1L;

   @Override
   public sprqx spr_u2157_/* $VF was: spr⅗ */() {
      return new sprxkj(this.spr_u2018_);
   }

   @Override
   public String toString() {
      return sprfnj.spr_u222B__u2440_/* $VF was: spr∫⑀ */(sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("i.P*X(\\|r9@"), this.getAlgorithm(), this.spr_u2018_);
   }

   @Override
   public byte[] getEncoded() {
      try {
         sprcom sprcom;
         return (sprcom = this.spr_u2508__u203B_/* $VF was: spr┈※ */()) == null ? null : sprcom.spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   public spryye spr_u2158__u233C_/* $VF was: spr⅘⌼ */() {
      return this.spr_u201D_;
   }

   @Override
   public int hashCode() {
      return this.spr_u203C_;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof PrivateKey)) {
         return false;
      }

      PrivateKey privatekey = (PrivateKey)object;
      sprcom sprcomx = this.spr_u2508__u203B_/* $VF was: spr┈※ */();
      sprcom sprcomx__local55_14 = privatekey instanceof sprcjj
         ? ((sprcjj)privatekey).spr_u2508__u203B_/* $VF was: spr┈※ */()
         : sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(privatekey.getEncoded());
      if (sprcomx__local55_14 != null && sprcomx__local55_14 != null) {
         try {
            boolean flag = sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(
               sprcomx__local55_14.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u2018_/* $VF was: spr‘ */(), sprcomx__local55_14.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u2018_/* $VF was: spr‘ */()
            );
            boolean flag1 = sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(
               sprcomx__local55_14.spr_u25D1__u2042_/* $VF was: spr◑⁂ */().spr_u2018_/* $VF was: spr‘ */(), sprcomx__local55_14.spr_u25D1__u2042_/* $VF was: spr◑⁂ */().spr_u2018_/* $VF was: spr‘ */()
            );
            return flag & flag1;
         } catch (IOException ioexception) {
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public String getFormat() {
      return sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fr\u001fj\u007f\u0001");
   }

   @Override
   public String getAlgorithm() {
      if (sprjcf.spr_u2042__u222D_/* $VF was: spr⁂∭ */("com.spire.psmodel.security.emulate.oracle")) {
         return sprpsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("3o2X7");
      } else {
         return this.spr_u201D_ instanceof sprhzk ? "Ed448" : "Ed25519";
      }
   }

   public sprcjj(spryye spryye) {
      this.spr_u2026_ = true;
      this.spr_u2020_ = null;
      this.spr_u201D_ = spryye;
      sprcjj sprcjj;
      if (this.spr_u201D_ instanceof sprhzk) {
         this.spr_u2018_ = ((sprhzk)this.spr_u201D_).spr_u00A9__u2446_/* $VF was: spr©⑆ */();
         sprcjj = this;
      } else {
         this.spr_u2018_ = ((sprbyk)this.spr_u201D_).spr_u00A9__u2446_/* $VF was: spr©⑆ */();
         sprcjj = this;
      }

      sprcjj.spr_u203C_ = this.spr_u257C__u2030_/* $VF was: spr╼‰ */();
   }

   public sprcjj(sprcom sprcom) throws IOException {
      this.spr_u2026_ = sprcom.spr_u2535__u2500_/* $VF was: spr┵─ */();
      this.spr_u2020_ = sprcom.spr_u2042_/* $VF was: spr⁂ */() != null ? sprcom.spr_u2042_/* $VF was: spr⁂ */().spr_u2018_/* $VF was: spr‘ */() : null;
      this.spr_u2018__u2440_/* $VF was: spr‘⑀ */(sprcom);
   }

   private /* synthetic */ sprcom spr_u2508__u203B_() {
        try {
            sprcjj sprcjj2 = this;
            spridn spridn2 = spridn.spr_u2531__u201C_((Object)sprcjj2.spr_u2020_);
            sprcom sprcom2 = sprnjk.spr_u2522__u222F_((spryye)sprcjj2.spr_u201D_, (spridn)spridn2);
            if (!sprcjj2.spr_u2026_ || sprjcf.spr_u2042__u222D_((String)sprpsh.spr_u2156__u201C_((String)"\u0015d\u001b%\u0005{\u001fy\u0013%\u0006x\u001bd\u0012n\u001a%\u0005n\u0015~\u0004b\u0002rX{\u001dh\u00053X}GT\u001fe\u0010d)d\u0018g\u000f"))) return new sprcom(sprcom2.spr_u25D1__u21C7_(), sprcom2.spr_u2518__u21C7_(), spridn2);
            return sprcom2;
        }
        catch (IOException iOException) {
            return null;
        }
    }

   private int spr_u257C__u2030_() {
      com.spire.presentation.packages.spryye recoveredValue0 = this.spr_u2018_;
      boolean recoveredValue1 = (recoveredValue0 instanceof com.spire.presentation.packages.sprpxk);
      if ((recoveredValue1 ? 1 : 0) == 0) {
         com.spire.presentation.packages.spryye recoveredValue2 = this.spr_u2018_;
         com.spire.presentation.packages.sprnuk recoveredValue3 = (com.spire.presentation.packages.sprnuk)(recoveredValue2);
         byte[] recoveredValue4 = ((com.spire.presentation.packages.sprnuk)(recoveredValue3)).spr_u2018_();
         byte[] recoveredValue5 = recoveredValue4;
         java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprcjj)(this)).getAlgorithm();
         int recoveredValue7 = ((java.lang.String)(recoveredValue6)).hashCode();
         int recoveredValue8 = recoveredValue7;
         int recoveredValue9 = (31 * recoveredValue8);
         int recoveredValue10 = com.spire.presentation.packages.sproze.spr_u06E9__u2021_((byte[])(recoveredValue5));
         int recoveredValue11 = (recoveredValue9 + recoveredValue10);
         int recoveredValue12 = recoveredValue11;
         return (int)(recoveredValue11);
      } else {
         com.spire.presentation.packages.spryye recoveredValue13 = this.spr_u2018_;
         com.spire.presentation.packages.sprpxk recoveredValue14 = (com.spire.presentation.packages.sprpxk)(recoveredValue13);
         byte[] recoveredValue15 = ((com.spire.presentation.packages.sprpxk)(recoveredValue14)).spr_u2018_();
         byte[] recoveredValue16 = recoveredValue15;
         java.lang.String recoveredValue17 = ((com.spire.presentation.packages.sprcjj)(this)).getAlgorithm();
         int recoveredValue18 = ((java.lang.String)(recoveredValue17)).hashCode();
         int recoveredValue19 = recoveredValue18;
         int recoveredValue20 = (31 * recoveredValue19);
         int recoveredValue21 = com.spire.presentation.packages.sproze.spr_u06E9__u2021_((byte[])(recoveredValue16));
         int recoveredValue22 = (recoveredValue20 + recoveredValue21);
         int recoveredValue23 = recoveredValue22;
         return (int)(recoveredValue22);
      }
   }

   private void spr_u2018__u2440_(com.spire.presentation.packages.sprcom arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
      com.spire.presentation.packages.sproug recoveredValue1 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sproug)(recoveredValue1)).spr_u222D__u21C6_();
      byte[] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprlem recoveredValue4 = com.spire.presentation.packages.sprtu.spr_u203C_;
      com.spire.presentation.packages.sprddm recoveredValue5 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u25D1__u21C7_();
      com.spire.presentation.packages.sprlem recoveredValue6 = ((com.spire.presentation.packages.sprddm)(recoveredValue5)).spr_u250F_();
      boolean recoveredValue7 = ((com.spire.presentation.packages.sprlem)(recoveredValue4)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue6));
      if ((recoveredValue7 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprbyk recoveredValue9 = new com.spire.presentation.packages.sprbyk((byte[])(recoveredValue3));
         ((com.spire.presentation.packages.sprcjj)(this)).spr_u201D_ = recoveredValue9;
         com.spire.presentation.packages.spryye recoveredValue10 = ((com.spire.presentation.packages.sprcjj)(this)).spr_u201D_;
         com.spire.presentation.packages.sprbyk recoveredValue11 = (com.spire.presentation.packages.sprbyk)(recoveredValue10);
         com.spire.presentation.packages.sprnuk recoveredValue12 = ((com.spire.presentation.packages.sprbyk)(recoveredValue11)).spr_u00A9__u2446_();
         ((com.spire.presentation.packages.sprcjj)(this)).spr_u2018_ = recoveredValue12;
         int recoveredValue13 = this.spr_u257C__u2030_();
         ((com.spire.presentation.packages.sprcjj)(this)).spr_u203C_ = recoveredValue13;
         return;
      } else {
         com.spire.presentation.packages.sprhzk recoveredValue15 = new com.spire.presentation.packages.sprhzk((byte[])(recoveredValue3));
         ((com.spire.presentation.packages.sprcjj)(this)).spr_u201D_ = recoveredValue15;
         com.spire.presentation.packages.spryye recoveredValue16 = ((com.spire.presentation.packages.sprcjj)(this)).spr_u201D_;
         com.spire.presentation.packages.sprhzk recoveredValue17 = (com.spire.presentation.packages.sprhzk)(recoveredValue16);
         com.spire.presentation.packages.sprpxk recoveredValue18 = ((com.spire.presentation.packages.sprhzk)(recoveredValue17)).spr_u00A9__u2446_();
         ((com.spire.presentation.packages.sprcjj)(this)).spr_u2018_ = recoveredValue18;
         int recoveredValue19 = this.spr_u257C__u2030_();
         ((com.spire.presentation.packages.sprcjj)(this)).spr_u203C_ = recoveredValue19;
         return;
      }
   }
}
