package com.spire.presentation.packages;


import com.spire.presentation.packages.spraaf;
import com.spire.presentation.packages.sprahf;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprhjg;
import com.spire.presentation.packages.spridf;
import com.spire.presentation.packages.sprjj;
import com.spire.presentation.packages.sprjpm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprlj;
import com.spire.presentation.packages.sprlmm;
import com.spire.presentation.packages.sprlvm;
import com.spire.presentation.packages.sprlyl;
import com.spire.presentation.packages.sprmip;
import com.spire.presentation.packages.sprmvm;
import com.spire.presentation.packages.sprnsm;
import com.spire.presentation.packages.sprnxe;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprqxe;
import com.spire.presentation.packages.sprwob;
import java.io.IOException;
import java.io.OutputStream;

public class sproye {
   private final spraaf spr_u201D_;
   private final sprmvm[] spr_u2031_;

   public void spr_u203B__u222C_/* $VF was: spr※∬ */(sprjj sprjj) throws sprlyl {
      this.spr_u201D_.spr_u203B__u222C_/* $VF was: spr※∬ */(sprjj);
   }

   public byte[] spr_u244A__u222D_/* $VF was: spr⑊∭ */(sprjj sprjj) throws sprlyl {
      sprmvm sprmvm = this.spr_u2031_[this.spr_u2031_.length - 1];
      OutputStream outputstream = sprjj.spr_u233C_/* $VF was: spr⌼ */();

      try {
         outputstream.write(sprmvm.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         outputstream.close();
         return sprjj.spr_u2525_/* $VF was: spr┥ */();
      } catch (IOException ioexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(0, sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("%N#S0B)Y.\u0016#W,U5Z!B)X'\u0016(W3^z\u0016"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public String spr_u2509__u2021_/* $VF was: spr┉‡ */() {
      return this.spr_u201D_.spr_u2509__u2021_/* $VF was: spr┉‡ */();
   }

   public sprqxe[] spr_u257B__u201D_/* $VF was: spr╻” */() throws sprlyl {
      sprqxe[] asprqxe1 = new sprqxe[this.spr_u2031_.length];
      boolean flag = true;
      sprqxe[] asprqxe = asprqxe1;

      int i;
      for (int j = i = 0; j < this.spr_u2031_.length; j = i) {
         int k = i;
         sprqxe sprqxe = this.spr_u222E__u222C_/* $VF was: spr∮∬ */(this.spr_u2031_[i]);
         i++;
         asprqxe[k] = sprqxe;
      }

      return asprqxe;
   }

   public sprqxe spr_u222E__u222C_/* $VF was: spr∮∬ */(sprmvm sprmvm) throws sprlyl {
      sprlvm sprlvm = sprmvm.spr_u250A__u2021_/* $VF was: spr┊‡ */();

      try {
         return new sprqxe(sprlvm);
      } catch (IOException ioexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(0, sprmip.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u000f0\u0003=\u0004q\u0015>A!\u0000#\u00124A%\u000e:\u0004?A5\u0000%\u0000kA"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      } catch (sprahf sprahf) {
         if (sprahf.getCause() instanceof sprlyl) {
            throw (sprlyl)sprahf.getCause();
         } else {
            throw new sprlyl(
               new StringBuilder().insert(0, sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("4Y+S.\u0016$W4W`_.@!Z)Rz\u0016")).append(sprahf.getMessage()).toString(), sprahf
            );
         }
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(0, sprmip.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\u000e:\u0004?A5\u0000%\u0000q\b?\u00170\r8\u0005kA"))
               .append(illegalargumentexception.getMessage())
               .toString(),
            illegalargumentexception
         );
      }
   }

   public sprmvm[] spr_u2545__u201D_/* $VF was: spr╅” */() {
      return this.spr_u2031_;
   }

   public String spr_u257F__u201D_/* $VF was: spr╿” */() {
      return this.spr_u201D_.spr_u257F__u201D_/* $VF was: spr╿” */();
   }

   public sproye(sprnsm sprnsm) throws IOException {
      this.spr_u201D_ = new spraaf(sprnsm.spr_u215B__u222B_/* $VF was: spr⅛∫ */());
      this.spr_u2031_ = sprnsm.spr_u258A__u222B_/* $VF was: spr▊∫ */().spr_u215D__u21C6_/* $VF was: spr⅝⇆ */().spr_u2588__u222B_/* $VF was: spr█∫ */();
   }

   public sprjj spr_u2542__u222C_/* $VF was: spr╂∬ */(sprlj sprlj) throws sprhjg {
      try {
         sprlem sprlem = this.spr_u222E__u222C_/* $VF was: spr∮∬ */(this.spr_u2031_[0]).spr_u222C__u201D_/* $VF was: spr∬” */().spr_u2580__u201D_/* $VF was: spr▀” */();
         sprjj sprjj;
         this.spr_u203B__u222C_/* $VF was: spr※∬ */(sprjj = sprlj.spr_u2013__u00AC_/* $VF was: spr–¬ */(new sprddm(sprlem)));
         return sprjj;
      } catch (sprlyl sprlyl) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("5X!T,S`B/\u0016%N4D!U4\u0016!Z'Y2_4^-\u0016\trz\u0016"))
               .append(sprlyl.getMessage())
               .toString(),
            sprlyl
         );
      }
   }

   public sprjpm spr_u2159__u201D_/* $VF was: spr⅙” */() {
      return new sprjpm(this.spr_u201D_.spr_u2159__u201D_/* $VF was: spr⅙” */());
   }

   public void spr_u2501__u222C_/* $VF was: spr━∬ */(sprlj sprlj, byte[] abyte) throws sprnxe, sprlyl {
      byte[] abyte1 = abyte;

      int i;
      for (int j = i = 0; j < this.spr_u2031_.length; j = ++i) {
         try {
            sprqxe sprqxe = this.spr_u222E__u222C_/* $VF was: spr∮∬ */(this.spr_u2031_[i]);
            if (i > 0) {
               spridf spridf = sprqxe.spr_u222C__u201D_/* $VF was: spr∬” */();
               sprjj sprjj = sprlj.spr_u2013__u00AC_/* $VF was: spr–¬ */(spridf.spr_u2541__u2013_/* $VF was: spr╁– */());
               sprjj.spr_u233C_/* $VF was: spr⌼ */().write(this.spr_u2031_[i - 1].spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
               abyte1 = sprjj.spr_u2525_/* $VF was: spr┥ */();
            }

            this.spr_u2153__u222C_/* $VF was: spr⅓∬ */(sprqxe, abyte1);
         } catch (IOException ioexception) {
            throw new sprlyl(
               new StringBuilder()
                  .insert(0, sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("%N#S0B)Y.\u0016#W,U5Z!B)X'\u0016(W3^z\u0016"))
                  .append(ioexception.getMessage())
                  .toString(),
               ioexception
            );
         } catch (sprhjg sprhjg) {
            throw new sprlyl(
               new StringBuilder()
                  .insert(0, sprmip.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u0000?\u000f>\u0015q\u0002#\u00040\u00154A5\b6\u0004\"\u0015kA"))
                  .append(sprhjg.getMessage())
                  .toString(),
               sprhjg
            );
         }
      }
   }

   public void spr_u2449__u222C_/* $VF was: spr⑉∬ */(sprlj sprlj, byte[] abyte, sprqxe sprqxe) throws sprnxe, sprlyl {
      byte[] abyte1 = abyte;

      byte[] abyte2;
      try {
         abyte2 = sprqxe.spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(0, sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("S8U%F4_/X`S.U/R)X'\u00164_-S\u0013B![0b/]%Xz\u0016"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }

      int i;
      for (int j = i = 0; j < this.spr_u2031_.length; j = ++i) {
         try {
            sprqxe sprqxex = this.spr_u222E__u222C_/* $VF was: spr∮∬ */(this.spr_u2031_[i]);
            if (i > 0) {
               spridf spridf = sprqxex.spr_u222C__u201D_/* $VF was: spr∬” */();
               sprjj sprjj = sprlj.spr_u2013__u00AC_/* $VF was: spr–¬ */(spridf.spr_u2541__u2013_/* $VF was: spr╁– */());
               sprjj.spr_u233C_/* $VF was: spr⌼ */().write(this.spr_u2031_[i - 1].spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
               abyte1 = sprjj.spr_u2525_/* $VF was: spr┥ */();
            }

            this.spr_u2153__u222C_/* $VF was: spr⅓∬ */(sprqxex, abyte1);
            if (sproze.spr_u2520__u201D_/* $VF was: spr┠” */(sprqxex.spr_u2018_/* $VF was: spr‘ */(), abyte2)) {
               return;
            }
         } catch (IOException ioexception1) {
            throw new sprlyl(
               new StringBuilder()
                  .insert(0, sprmip.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u00192\u0004!\u00158\u000e?A2\u0000=\u0002$\r0\u00158\u000f6A9\u0000\"\tkA"))
                  .append(ioexception1.getMessage())
                  .toString(),
               ioexception1
            );
         } catch (sprhjg sprhjg) {
            throw new sprlyl(
               new StringBuilder().insert(0, sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("#W.X/B`U2S!B%\u0016$_'S3Bz\u0016")).append(sprhjg.getMessage()).toString(),
               sprhjg
            );
         }
      }

      throw new sprnxe(
         sprmip.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "!\u0000\"\u00124\u0005q\b?A%\u000e:\u0004?A?\u000e%A0\u0012\"\u000e2\b0\u00154\u0005q\u00168\u00159A%\b<\u0004\"\u00150\f!\u0012q\u0011#\u0004\"\u0004?\u0015"
         ),
         sprqxe
      );
   }

   public sproye(sprlmm sprlmm) {
      this.spr_u201D_ = new spraaf(sprlmm.spr_u215B__u222B_/* $VF was: spr⅛∫ */());
      this.spr_u2031_ = sprlmm.spr_u258A__u222B_/* $VF was: spr▊∫ */().spr_u215D__u21C6_/* $VF was: spr⅝⇆ */().spr_u2588__u222B_/* $VF was: spr█∫ */();
   }

   private /* synthetic */ void spr_u2153__u222C_(sprqxe arg0, byte[] arg1) throws sprnxe {
        byte[] byArray = arg0.spr_u222C__u201D_().spr_u2518__u201D_();
        if (!sproze.spr_u2520__u201D_((byte[])arg1, (byte[])byArray)) {
            throw new sprnxe(sprmip.spr_u2156__u201C_((String)"9\u0000\"\tq\u00020\r2\u0014=\u0000%\u00045A8\u0012q\u00058\u00077\u0004#\u0004?\u0015q\u0007#\u000e<A\u001c\u0004\"\u00120\u00064(<\u0011#\b?\u0015\u0015\b6\u0004\"\u0015q\u0007>\u0014?\u0005q\b?A\u0005\b<\u0004\u0002\u00150\f!5>\n4\u000f"), arg0);
        }
    }
}
