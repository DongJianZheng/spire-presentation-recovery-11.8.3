package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbcq;
import com.spire.presentation.packages.sprcom;
import com.spire.presentation.packages.sprdrc;
import com.spire.presentation.packages.sprfnj;
import com.spire.presentation.packages.spridn;
import com.spire.presentation.packages.sprjcf;
import com.spire.presentation.packages.sprlnk;
import com.spire.presentation.packages.sprnjk;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprsfk;
import com.spire.presentation.packages.sprtu;
import com.spire.presentation.packages.spruek;
import com.spire.presentation.packages.sprvs;
import com.spire.presentation.packages.sprvy;
import com.spire.presentation.packages.sprwgk;
import com.spire.presentation.packages.sprwpj;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.spryye;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.security.PrivateKey;

public class sprrnj implements sprvy {
   public transient int spr_u2018_;
   public transient spryye spr_u2020_;
   public transient spryye spr_u2026_;
   private final boolean spr_u203C_;
   private final byte[] spr_u201D_;
   public static final long spr_u2031_ = 1L;

   @Override
   public byte[] getEncoded() {
      try {
         sprcom sprcom;
         return (sprcom = this.spr_u2508__u203B_/* $VF was: spr┈※ */()) == null ? null : sprcom.spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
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
      sprcom sprcomx__local36_14 = privatekey instanceof sprrnj
         ? ((sprrnj)privatekey).spr_u2508__u203B_/* $VF was: spr┈※ */()
         : sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(privatekey.getEncoded());
      if (sprcomx__local36_14 != null && sprcomx__local36_14 != null) {
         try {
            boolean flag = sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(
               sprcomx__local36_14.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u2018_/* $VF was: spr‘ */(), sprcomx__local36_14.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u2018_/* $VF was: spr‘ */()
            );
            boolean flag1 = sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(
               sprcomx__local36_14.spr_u25D1__u2042_/* $VF was: spr◑⁂ */().spr_u2018_/* $VF was: spr‘ */(), sprcomx__local36_14.spr_u25D1__u2042_/* $VF was: spr◑⁂ */().spr_u2018_/* $VF was: spr‘ */()
            );
            return flag & flag1;
         } catch (IOException ioexception) {
            return false;
         }
      } else {
         return false;
      }
   }

   public spryye spr_u2158__u233C_/* $VF was: spr⅘⌼ */() {
      return this.spr_u2026_;
   }

   @Override
   public sprvs spr_u2157_/* $VF was: spr⅗ */() {
      return new sprwpj(this.spr_u2020_);
   }

   @Override
   public String getAlgorithm() {
      if (sprjcf.spr_u2042__u222D_/* $VF was: spr⁂∭ */("com.spire.psmodel.security.emulate.oracle")) {
         return sprdrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u0016-");
      } else {
         return this.spr_u2026_ instanceof sprsfk ? "X448" : "X25519";
      }
   }

   @Override
   public String toString() {
      return sprfnj.spr_u222B__u2440_/* $VF was: spr∫⑀ */(sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\"\u001e&\u0016$\u0012p<5\u000e"), this.getAlgorithm(), this.spr_u2020_);
   }

   public sprrnj(spryye spryye) {
      this.spr_u203C_ = true;
      this.spr_u201D_ = null;
      this.spr_u2026_ = spryye;
      sprrnj sprrnj;
      if (this.spr_u2026_ instanceof sprsfk) {
         this.spr_u2020_ = ((sprsfk)this.spr_u2026_).spr_u00A9__u2446_/* $VF was: spr©⑆ */();
         sprrnj = this;
      } else {
         this.spr_u2020_ = ((spruek)this.spr_u2026_).spr_u00A9__u2446_/* $VF was: spr©⑆ */();
         sprrnj = this;
      }

      sprrnj.spr_u2018_ = this.spr_u257C__u2030_/* $VF was: spr╼‰ */();
   }

   public sprrnj(sprcom sprcom) throws IOException {
      this.spr_u203C_ = sprcom.spr_u2535__u2500_/* $VF was: spr┵─ */();
      this.spr_u201D_ = sprcom.spr_u2042_/* $VF was: spr⁂ */() != null ? sprcom.spr_u2042_/* $VF was: spr⁂ */().spr_u2018_/* $VF was: spr‘ */() : null;
      this.spr_u2018__u2440_/* $VF was: spr‘⑀ */(sprcom);
   }

   @Override
   public String getFormat() {
      return sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000<\u0013$sO");
   }

   @Override
   public int hashCode() {
      return this.spr_u2018_;
   }

   private /* synthetic */ sprcom spr_u2508__u203B_() {
        try {
            sprrnj sprrnj2 = this;
            spridn spridn2 = spridn.spr_u2531__u201C_((Object)sprrnj2.spr_u201D_);
            sprcom sprcom2 = sprnjk.spr_u2522__u222F_((spryye)sprrnj2.spr_u2026_, (spridn)spridn2);
            if (!sprrnj2.spr_u203C_ || sprjcf.spr_u2042__u222D_((String)sprdrc.spr_u2156__u201C_((String)"\u0006=\b|\u0016\"\f \u0000|\u0015!\b=\u00017\t|\u00167\u0006'\u0017;\u0011+K\"\u000e1\u0016jK$T\r\f<\u0003=:=\u000b>\u001c"))) return new sprcom(sprcom2.spr_u25D1__u21C7_(), sprcom2.spr_u2518__u21C7_(), spridn2);
            return sprcom2;
        }
        catch (IOException iOException) {
            return null;
        }
    }

   private int spr_u257C__u2030_() {
      com.spire.presentation.packages.spryye recoveredValue0 = this.spr_u2020_;
      boolean recoveredValue1 = (recoveredValue0 instanceof com.spire.presentation.packages.sprlnk);
      if ((recoveredValue1 ? 1 : 0) == 0) {
         com.spire.presentation.packages.spryye recoveredValue2 = this.spr_u2020_;
         com.spire.presentation.packages.sprwgk recoveredValue3 = (com.spire.presentation.packages.sprwgk)(recoveredValue2);
         byte[] recoveredValue4 = ((com.spire.presentation.packages.sprwgk)(recoveredValue3)).spr_u2018_();
         byte[] recoveredValue5 = recoveredValue4;
         java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprrnj)(this)).getAlgorithm();
         int recoveredValue7 = ((java.lang.String)(recoveredValue6)).hashCode();
         int recoveredValue8 = recoveredValue7;
         int recoveredValue9 = (31 * recoveredValue8);
         int recoveredValue10 = com.spire.presentation.packages.sproze.spr_u06E9__u2021_((byte[])(recoveredValue5));
         int recoveredValue11 = (recoveredValue9 + recoveredValue10);
         int recoveredValue12 = recoveredValue11;
         return (int)(recoveredValue11);
      } else {
         com.spire.presentation.packages.spryye recoveredValue13 = this.spr_u2020_;
         com.spire.presentation.packages.sprlnk recoveredValue14 = (com.spire.presentation.packages.sprlnk)(recoveredValue13);
         byte[] recoveredValue15 = ((com.spire.presentation.packages.sprlnk)(recoveredValue14)).spr_u2018_();
         byte[] recoveredValue16 = recoveredValue15;
         java.lang.String recoveredValue17 = ((com.spire.presentation.packages.sprrnj)(this)).getAlgorithm();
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
      com.spire.presentation.packages.sproug recoveredValue0 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u25D1__u2042_();
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sproug)(recoveredValue0)).spr_u222D__u21C6_();
      byte[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = recoveredValue1.length;
      if (recoveredValue3 == 32) {
         com.spire.presentation.packages.sprlem recoveredValue4 = com.spire.presentation.packages.sprtu.spr_u2031_;
         com.spire.presentation.packages.sprddm recoveredValue5 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u25D1__u21C7_();
         com.spire.presentation.packages.sprlem recoveredValue6 = ((com.spire.presentation.packages.sprddm)(recoveredValue5)).spr_u250F_();
         boolean recoveredValue7 = ((com.spire.presentation.packages.sprlem)(recoveredValue4)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue6));
         if ((recoveredValue7 ? 1 : 0) == 0) {
            com.spire.presentation.packages.spruek recoveredValue9 = new com.spire.presentation.packages.spruek((byte[])(recoveredValue2));
            ((com.spire.presentation.packages.sprrnj)(this)).spr_u2026_ = recoveredValue9;
            com.spire.presentation.packages.spryye recoveredValue10 = ((com.spire.presentation.packages.sprrnj)(this)).spr_u2026_;
            com.spire.presentation.packages.spruek recoveredValue11 = (com.spire.presentation.packages.spruek)(recoveredValue10);
            com.spire.presentation.packages.sprwgk recoveredValue12 = ((com.spire.presentation.packages.spruek)(recoveredValue11)).spr_u00A9__u2446_();
            ((com.spire.presentation.packages.sprrnj)(this)).spr_u2020_ = recoveredValue12;
            int recoveredValue13 = this.spr_u257C__u2030_();
            ((com.spire.presentation.packages.sprrnj)(this)).spr_u2018_ = recoveredValue13;
            return;
         } else {
            com.spire.presentation.packages.sprsfk recoveredValue15 = new com.spire.presentation.packages.sprsfk((byte[])(recoveredValue2));
            ((com.spire.presentation.packages.sprrnj)(this)).spr_u2026_ = recoveredValue15;
            com.spire.presentation.packages.spryye recoveredValue16 = ((com.spire.presentation.packages.sprrnj)(this)).spr_u2026_;
            com.spire.presentation.packages.sprsfk recoveredValue17 = (com.spire.presentation.packages.sprsfk)(recoveredValue16);
            com.spire.presentation.packages.sprlnk recoveredValue18 = ((com.spire.presentation.packages.sprsfk)(recoveredValue17)).spr_u00A9__u2446_();
            ((com.spire.presentation.packages.sprrnj)(this)).spr_u2020_ = recoveredValue18;
            int recoveredValue19 = this.spr_u257C__u2030_();
            ((com.spire.presentation.packages.sprrnj)(this)).spr_u2018_ = recoveredValue19;
            return;
         }
      } else {
         int recoveredValue20 = recoveredValue2.length;
         if (recoveredValue20 == 56) {
            com.spire.presentation.packages.sprlem recoveredValue21 = com.spire.presentation.packages.sprtu.spr_u2031_;
            com.spire.presentation.packages.sprddm recoveredValue22 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u25D1__u21C7_();
            com.spire.presentation.packages.sprlem recoveredValue23 = ((com.spire.presentation.packages.sprddm)(recoveredValue22)).spr_u250F_();
            boolean recoveredValue24 = ((com.spire.presentation.packages.sprlem)(recoveredValue21)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue23));
            if ((recoveredValue24 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spruek recoveredValue26 = new com.spire.presentation.packages.spruek((byte[])(recoveredValue2));
               ((com.spire.presentation.packages.sprrnj)(this)).spr_u2026_ = recoveredValue26;
               com.spire.presentation.packages.spryye recoveredValue27 = ((com.spire.presentation.packages.sprrnj)(this)).spr_u2026_;
               com.spire.presentation.packages.spruek recoveredValue28 = (com.spire.presentation.packages.spruek)(recoveredValue27);
               com.spire.presentation.packages.sprwgk recoveredValue29 = ((com.spire.presentation.packages.spruek)(recoveredValue28)).spr_u00A9__u2446_();
               ((com.spire.presentation.packages.sprrnj)(this)).spr_u2020_ = recoveredValue29;
               int recoveredValue30 = this.spr_u257C__u2030_();
               ((com.spire.presentation.packages.sprrnj)(this)).spr_u2018_ = recoveredValue30;
               return;
            } else {
               com.spire.presentation.packages.sprsfk recoveredValue32 = new com.spire.presentation.packages.sprsfk((byte[])(recoveredValue2));
               ((com.spire.presentation.packages.sprrnj)(this)).spr_u2026_ = recoveredValue32;
               com.spire.presentation.packages.spryye recoveredValue33 = ((com.spire.presentation.packages.sprrnj)(this)).spr_u2026_;
               com.spire.presentation.packages.sprsfk recoveredValue34 = (com.spire.presentation.packages.sprsfk)(recoveredValue33);
               com.spire.presentation.packages.sprlnk recoveredValue35 = ((com.spire.presentation.packages.sprsfk)(recoveredValue34)).spr_u00A9__u2446_();
               ((com.spire.presentation.packages.sprrnj)(this)).spr_u2020_ = recoveredValue35;
               int recoveredValue36 = this.spr_u257C__u2030_();
               ((com.spire.presentation.packages.sprrnj)(this)).spr_u2018_ = recoveredValue36;
               return;
            }
         } else {
            com.spire.presentation.packages.sprco recoveredValue37 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.sproug recoveredValue38 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue37));
            byte[] recoveredValue39 = ((com.spire.presentation.packages.sproug)(recoveredValue38)).spr_u222D__u21C6_();
            byte[] recoveredValue40 = recoveredValue39;
            com.spire.presentation.packages.sprlem recoveredValue41 = com.spire.presentation.packages.sprtu.spr_u2031_;
            com.spire.presentation.packages.sprddm recoveredValue42 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u25D1__u21C7_();
            com.spire.presentation.packages.sprlem recoveredValue43 = ((com.spire.presentation.packages.sprddm)(recoveredValue42)).spr_u250F_();
            boolean recoveredValue44 = ((com.spire.presentation.packages.sprlem)(recoveredValue41)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue43));
            if ((recoveredValue44 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spruek recoveredValue46 = new com.spire.presentation.packages.spruek((byte[])(recoveredValue40));
               ((com.spire.presentation.packages.sprrnj)(this)).spr_u2026_ = recoveredValue46;
               com.spire.presentation.packages.spryye recoveredValue47 = ((com.spire.presentation.packages.sprrnj)(this)).spr_u2026_;
               com.spire.presentation.packages.spruek recoveredValue48 = (com.spire.presentation.packages.spruek)(recoveredValue47);
               com.spire.presentation.packages.sprwgk recoveredValue49 = ((com.spire.presentation.packages.spruek)(recoveredValue48)).spr_u00A9__u2446_();
               ((com.spire.presentation.packages.sprrnj)(this)).spr_u2020_ = recoveredValue49;
               int recoveredValue50 = this.spr_u257C__u2030_();
               ((com.spire.presentation.packages.sprrnj)(this)).spr_u2018_ = recoveredValue50;
               return;
            } else {
               com.spire.presentation.packages.sprsfk recoveredValue52 = new com.spire.presentation.packages.sprsfk((byte[])(recoveredValue40));
               ((com.spire.presentation.packages.sprrnj)(this)).spr_u2026_ = recoveredValue52;
               com.spire.presentation.packages.spryye recoveredValue53 = ((com.spire.presentation.packages.sprrnj)(this)).spr_u2026_;
               com.spire.presentation.packages.sprsfk recoveredValue54 = (com.spire.presentation.packages.sprsfk)(recoveredValue53);
               com.spire.presentation.packages.sprlnk recoveredValue55 = ((com.spire.presentation.packages.sprsfk)(recoveredValue54)).spr_u00A9__u2446_();
               ((com.spire.presentation.packages.sprrnj)(this)).spr_u2020_ = recoveredValue55;
               int recoveredValue56 = this.spr_u257C__u2030_();
               ((com.spire.presentation.packages.sprrnj)(this)).spr_u2018_ = recoveredValue56;
               return;
            }
         }
      }
   }
}
