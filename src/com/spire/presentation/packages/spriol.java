package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbtm;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprgt;
import com.spire.presentation.packages.sprhjg;
import com.spire.presentation.packages.sprjj;
import com.spire.presentation.packages.sprksa;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprlj;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sprpen;
import com.spire.presentation.packages.sprssm;
import com.spire.presentation.packages.sprtpl;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprzwl;
import java.io.OutputStream;
import java.math.BigInteger;

public class spriol {
   private final sprssm spr_u201D_;
   public static final sprddm spr_u2031_ = new sprddm(sprgt.spr_u2020_, sprpen.spr_u2031_);

   @Override
   public int hashCode() {
      return this.spr_u201D_.spr_u201C_/* $VF was: spr“ */().hashCode();
   }

   public byte[] spr_u258E__u21A0_/* $VF was: spr▎↠ */() {
      return this.spr_u201D_.spr_u258E__u21A0_/* $VF was: spr▎↠ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof spriol)) {
         return false;
      }

      spriol spriol = (spriol)object;
      return this.spr_u201D_.spr_u201C_/* $VF was: spr“ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(spriol.spr_u201D_.spr_u201C_/* $VF was: spr“ */());
   }

   public static spriol spr_u2339__u2476_/* $VF was: spr⌹⑶ */(spriol spriol, BigInteger biginteger) {
      return new spriol(
         new sprssm(
            spriol.spr_u201D_.spr_u2541__u2013_/* $VF was: spr╁– */(), spriol.spr_u201D_.spr_u2580__u21A0_/* $VF was: spr▀↠ */(), spriol.spr_u201D_.spr_u258E__u21A0_/* $VF was: spr▎↠ */(), new sprktm(biginteger)
         )
      );
   }

   public spriol(sprjj sprjj, sprtpl sprtpl, BigInteger biginteger) throws sprzwl {
      this.spr_u201D_ = spr_u25A5__u2476_/* $VF was: spr▥⑶ */(sprjj, sprtpl, new sprktm(biginteger));
   }

   public boolean spr_u2154__u2476_/* $VF was: spr⅔⑶ */(sprtpl sprtpl, sprlj sprlj) throws sprzwl {
      try {
         return spr_u25A5__u2476_/* $VF was: spr▥⑶ */(sprlj.spr_u2013__u00AC_/* $VF was: spr–¬ */(this.spr_u201D_.spr_u2541__u2013_/* $VF was: spr╁– */()), sprtpl, this.spr_u201D_.spr_u00AC_/* $VF was: spr¬ */())
            .equals(this.spr_u201D_);
      } catch (sprhjg sprhjg) {
         throw new sprzwl(
            new StringBuilder()
               .insert(0, sprksa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010D\u0004H\tOE^\n\n\u0006X\u0000K\u0011OEN\fM\u0000Y\u0011\n\u0006K\tI\u0010F\u0004^\nX_\n"))
               .append(sprhjg.getMessage())
               .toString(),
            sprhjg
         );
      }
   }

   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u201D_.spr_u00AC_/* $VF was: spr¬ */().spr_u2540_/* $VF was: spr╀ */();
   }

   public byte[] spr_u2580__u21A0_/* $VF was: spr▀↠ */() {
      return this.spr_u201D_.spr_u2580__u21A0_/* $VF was: spr▀↠ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }

   public sprlem spr_u232B__u21A0_/* $VF was: spr⌫↠ */() {
      return this.spr_u201D_.spr_u2541__u2013_/* $VF was: spr╁– */().spr_u250F_/* $VF was: spr┏ */();
   }

   public sprssm spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_;
   }

   public spriol(sprssm sprssm) {
      if (sprssm == null) {
         throw new IllegalArgumentException(sprksa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\fNB\n\u0006K\u000bD\n^EH\u0000\n\u000b_\tF"));
      }

      this.spr_u201D_ = sprssm;
   }

   private static /* synthetic */ sprssm spr_u25A5__u2476_(sprjj arg0, sprtpl arg1, sprktm arg2) throws sprzwl {
        try {
            sprjj sprjj2 = arg0;
            OutputStream outputStream = sprjj2.spr_u233C_();
            outputStream.write(arg1.spr_u2509__u201D_().spr_u2019__u203B_().spr_u2339__u201C_("DER"));
            outputStream.close();
            sprfvg sprfvg2 = new sprfvg(arg0.spr_u2525_());
            sprvhm sprvhm2 = arg1.spr_u2503__u203B_();
            outputStream = sprjj2.spr_u233C_();
            outputStream.write(sprvhm2.spr_u2153__u21A0_().spr_u00A7__u00AC_());
            outputStream.close();
            sprfvg sprfvg3 = new sprfvg(arg0.spr_u2525_());
            return new sprssm(arg0.spr_u250C_(), (sproug)sprfvg2, (sproug)sprfvg3, arg2);
        }
        catch (Exception exception) {
            throw new sprzwl(new StringBuilder().insert(0, sprbtm.spr_u2156__u201C_((String)"\u0015&\n6\t1\bt\u0006&\u00005\u0011=\u000b3E\u001d!nE")).append(exception).toString(), (Throwable)exception);
        }
    }
}
