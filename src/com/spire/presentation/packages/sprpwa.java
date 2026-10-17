package com.spire.presentation.packages;


import com.spire.presentation.packages.spraa;
import com.spire.presentation.packages.sprbio;
import com.spire.presentation.packages.sprbva;
import com.spire.presentation.packages.sprdve;
import com.spire.presentation.packages.sprdwe;
import com.spire.presentation.packages.spreta;
import com.spire.presentation.packages.sprfya;
import com.spire.presentation.packages.sprhsa;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprjua;
import com.spire.presentation.packages.sprlqd;
import com.spire.presentation.packages.sprmoo;
import com.spire.presentation.packages.sprnte;
import com.spire.presentation.packages.sprpa;
import com.spire.presentation.packages.sprrua;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.sprvpe;
import com.spire.presentation.packages.sprvte;
import com.spire.presentation.packages.sprzra;
import java.io.IOException;
import java.io.OutputStream;

public class sprpwa {
   private final sprdwe[] spr_u201D_;
   private final spreta spr_u2031_;

   public sprvte spr_u2159__u201D_/* $VF was: spr⅙” */() {
      return new sprvte(this.spr_u2031_.spr_u2159__u201D_/* $VF was: spr⅙” */());
   }

   public void spr_u2339__u201D_/* $VF was: spr⌹” */(spraa spraa, byte[] abyte) throws sprjua, sprlqd {
      byte[] abyte1 = abyte;

      int i;
      for (int j = i = 0; j < this.spr_u201D_.length; j = ++i) {
         try {
            sprbva sprbva = this.spr_u3180__u201D_/* $VF was: sprㆀ” */(this.spr_u201D_[i]);
            if (i > 0) {
               sprhsa sprhsa = sprbva.spr_u222C__u201D_/* $VF was: spr∬” */();
               sprpa sprpa = spraa.spr_u2446_/* $VF was: spr⑆ */(sprhsa.spr_u2541__u2013_/* $VF was: spr╁– */());
               sprpa.spr_u233C_/* $VF was: spr⌼ */().write(this.spr_u201D_[i - 1].spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
               abyte1 = sprpa.spr_u2525_/* $VF was: spr┥ */();
            }

            this.spr_u251B__u201D_/* $VF was: spr┛” */(sprbva, abyte1);
         } catch (IOException ioexception) {
            throw new sprlqd(
               new StringBuilder()
                  .insert(0, sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0018a\u0005r\u0014k\u000fl@a\u0001n\u0003w\fc\u0014k\u000ee@j\u0001q\b8@"))
                  .append(ioexception.getMessage())
                  .toString(),
               ioexception
            );
         } catch (sprfya sprfya) {
            throw new sprlqd(
               new StringBuilder()
                  .insert(0, sprmoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016B\u001bM\u001aWU@\u0007F\u0014W\u0010\u0003\u0011J\u0012F\u0006WO\u0003"))
                  .append(sprfya.getMessage())
                  .toString(),
               sprfya
            );
         }
      }
   }

   public String spr_u257F__u201D_/* $VF was: spr╿” */() {
      return this.spr_u2031_.spr_u257F__u201D_/* $VF was: spr╿” */();
   }

   public sprbva spr_u3180__u201D_/* $VF was: sprㆀ” */(sprdwe sprdwe) throws sprlqd {
      sprnte sprnte = sprdwe.spr_u250A__u2021_/* $VF was: spr┊‡ */();

      try {
         return new sprbva(sprnte);
      } catch (IOException ioexception) {
         throw new sprlqd(
            new StringBuilder()
               .insert(0, sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u000ec\u0002n\u0005\"\u0014m@r\u0001p\u0013g@v\u000fi\u0005l@f\u0001v\u00018@"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      } catch (sprrua sprrua) {
         if (sprrua.getCause() instanceof sprlqd) {
            throw (sprlqd)sprrua.getCause();
         } else {
            throw new sprlqd(
               new StringBuilder()
                  .insert(0, sprmoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001L\u001eF\u001b\u0003\u0011B\u0001BUJ\u001bU\u0014O\u001cGO\u0003"))
                  .append(sprrua.getMessage())
                  .toString(),
               sprrua
            );
         }
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new sprlqd(
            new StringBuilder()
               .insert(0, sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u000fi\u0005l@f\u0001v\u0001\"\tl\u0016c\fk\u00048@"))
               .append(illegalargumentexception.getMessage())
               .toString(),
            illegalargumentexception
         );
      }
   }

   public sprdwe[] spr_u2545__u201D_/* $VF was: spr╅” */() {
      return this.spr_u201D_;
   }

   public void spr_u2328__u2021_/* $VF was: spr⌨‡ */(sprpa sprpa) throws sprlqd {
      this.spr_u2031_.spr_u2328__u2021_/* $VF was: spr⌨‡ */(sprpa);
   }

   public String spr_u2509__u2021_/* $VF was: spr┉‡ */() {
      return this.spr_u2031_.spr_u2509__u2021_/* $VF was: spr┉‡ */();
   }

   public byte[] spr_u21AE__u201D_/* $VF was: spr↮” */(sprpa sprpa) throws sprlqd {
      sprdwe sprdwe = this.spr_u201D_[this.spr_u201D_.length - 1];
      OutputStream outputstream = sprpa.spr_u233C_/* $VF was: spr⌼ */();

      try {
         outputstream.write(sprdwe.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         outputstream.close();
         return sprpa.spr_u2525_/* $VF was: spr┥ */();
      } catch (IOException ioexception) {
         throw new sprlqd(
            new StringBuilder()
               .insert(
                  0,
                  sprmoo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0010[\u0016F\u0005W\u001cL\u001b\u0003\u0016B\u0019@\u0000O\u0014W\u001cM\u0012\u0003\u001dB\u0006KO\u0003"
                  )
               )
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public sprpa spr_u2517__u2021_/* $VF was: spr┗‡ */(spraa spraa) throws sprfya {
      try {
         sprtzd sprtzd = this.spr_u3180__u201D_/* $VF was: sprㆀ” */(this.spr_u201D_[0]).spr_u222C__u201D_/* $VF was: spr∬” */().spr_u2580__u201D_/* $VF was: spr▀” */();
         sprpa sprpa;
         this.spr_u2328__u2021_/* $VF was: spr⌨‡ */(sprpa = spraa.spr_u2446_/* $VF was: spr⑆ */(new sprije(sprtzd)));
         return sprpa;
      } catch (sprlqd sprlqd) {
         throw new sprfya(
            new StringBuilder()
               .insert(0, sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u000ec\u0002n\u0005\"\u0014m@g\u0018v\u0012c\u0003v@c\fe\u000fp\tv\bo@K$8@"))
               .append(sprlqd.getMessage())
               .toString(),
            sprlqd
         );
      }
   }

   public sprbva[] spr_u257B__u201D_/* $VF was: spr╻” */() throws sprlqd {
      sprbva[] asprbva1 = new sprbva[this.spr_u201D_.length];
      boolean flag = true;
      sprbva[] asprbva = asprbva1;

      int i;
      for (int j = i = 0; j < this.spr_u201D_.length; j = i) {
         int k = i;
         sprbva sprbva = this.spr_u3180__u201D_/* $VF was: sprㆀ” */(this.spr_u201D_[i]);
         i++;
         asprbva[k] = sprbva;
      }

      return asprbva;
   }

   public void spr_u2031__u2021_/* $VF was: spr‱‡ */(spraa spraa, byte[] abyte, sprbva sprbva) throws sprjua, sprlqd {
      byte[] abyte1 = abyte;

      byte[] abyte2;
      try {
         abyte2 = sprbva.spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         throw new sprlqd(
            new StringBuilder()
               .insert(
                  0,
                  sprmoo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "F\r@\u0010S\u0001J\u001aMUF\u001b@\u001aG\u001cM\u0012\u0003\u0001J\u0018F&W\u0014N\u0005w\u001aH\u0010MO\u0003"
                  )
               )
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }

      int i;
      for (int j = i = 0; j < this.spr_u201D_.length; j = ++i) {
         try {
            sprbva sprbvax = this.spr_u3180__u201D_/* $VF was: sprㆀ” */(this.spr_u201D_[i]);
            if (i > 0) {
               sprhsa sprhsa = sprbvax.spr_u222C__u201D_/* $VF was: spr∬” */();
               sprpa sprpa = spraa.spr_u2446_/* $VF was: spr⑆ */(sprhsa.spr_u2541__u2013_/* $VF was: spr╁– */());
               sprpa.spr_u233C_/* $VF was: spr⌼ */().write(this.spr_u201D_[i - 1].spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
               abyte1 = sprpa.spr_u2525_/* $VF was: spr┥ */();
            }

            this.spr_u251B__u201D_/* $VF was: spr┛” */(sprbvax, abyte1);
            if (sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(sprbvax.spr_u2018_/* $VF was: spr‘ */(), abyte2)) {
               return;
            }
         } catch (IOException ioexception1) {
            throw new sprlqd(
               new StringBuilder()
                  .insert(0, sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0018a\u0005r\u0014k\u000fl@a\u0001n\u0003w\fc\u0014k\u000ee@j\u0001q\b8@"))
                  .append(ioexception1.getMessage())
                  .toString(),
               ioexception1
            );
         } catch (sprfya sprfya) {
            throw new sprlqd(
               new StringBuilder()
                  .insert(0, sprmoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016B\u001bM\u001aWU@\u0007F\u0014W\u0010\u0003\u0011J\u0012F\u0006WO\u0003"))
                  .append(sprfya.getMessage())
                  .toString(),
               sprfya
            );
         }
      }

      throw new sprjua(
         sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "r\u0001q\u0013g\u0004\"\tl@v\u000fi\u0005l@l\u000fv@c\u0013q\u000fa\tc\u0014g\u0004\"\u0017k\u0014j@v\to\u0005q\u0014c\rr\u0013\"\u0010p\u0005q\u0005l\u0014"
         ),
         sprbva
      );
   }

   public sprpwa(sprdve sprdve) {
      this.spr_u2031_ = new spreta(sprdve.spr_u215B__u222B_/* $VF was: spr⅛∫ */());
      this.spr_u201D_ = sprdve.spr_u258A__u222B_/* $VF was: spr▊∫ */().spr_u215D__u21C6_/* $VF was: spr⅝⇆ */().spr_u2588__u222B_/* $VF was: spr█∫ */();
   }

   public sprpwa(sprvpe sprvpe) throws IOException {
      this.spr_u2031_ = new spreta(sprvpe.spr_u215B__u222B_/* $VF was: spr⅛∫ */());
      this.spr_u201D_ = sprvpe.spr_u258A__u222B_/* $VF was: spr▊∫ */().spr_u215D__u21C6_/* $VF was: spr⅝⇆ */().spr_u2588__u222B_/* $VF was: spr█∫ */();
   }

   private /* synthetic */ void spr_u251B__u201D_(sprbva arg0, byte[] arg1) throws sprjua {
        byte[] byArray = arg0.spr_u222C__u201D_().spr_u2518__u201D_();
        if (!sprzra.spr_u2520__u201D_((byte[])arg1, (byte[])byArray)) {
            throw new sprjua(sprmoo.spr_u2156__u201C_((String)"\u001dB\u0006KU@\u0014O\u0016V\u0019B\u0001F\u0011\u0003\u001cPUG\u001cE\u0013F\u0007F\u001bWUE\u0007L\u0018\u00038F\u0006P\u0014D\u0010j\u0018S\u0007J\u001bW1J\u0012F\u0006WUE\u001aV\u001bGUJ\u001b\u0003!J\u0018F&W\u0014N\u0005w\u001aH\u0010M"), arg0);
        }
    }
}
