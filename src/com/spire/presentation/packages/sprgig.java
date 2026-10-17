package com.spire.presentation.packages;


import com.spire.presentation.packages.spraql;
import com.spire.presentation.packages.sprcen;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprcpm;
import com.spire.presentation.packages.sprdkg;
import com.spire.presentation.packages.sprdl;
import com.spire.presentation.packages.sprelm;
import com.spire.presentation.packages.sprfdn;
import com.spire.presentation.packages.sprfqg;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprgmg;
import com.spire.presentation.packages.sprgxl;
import com.spire.presentation.packages.sprhng;
import com.spire.presentation.packages.sprljg;
import com.spire.presentation.packages.sprlyl;
import com.spire.presentation.packages.sprmh;
import com.spire.presentation.packages.sprpd;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprsv;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.spruom;
import com.spire.presentation.packages.sprypg;
import com.spire.presentation.packages.sprysm;
import java.io.IOException;

public class sprgig {
   private sprrvm spr_u2031_ = new sprrvm();

   public sprgig spr_u215D__u2328_/* $VF was: spr⅝⌨ */(sprypg sprypg) throws IOException {
      this.spr_u2031_.spr_u2153__u2502_/* $VF was: spr⅓│ */(new spruom(sprdl.spr_u224C_, new sprfvg(new sprfdn(sprypg.spr_u2509__u201D_/* $VF was: spr┉” */()).spr_u2018_/* $VF was: spr‘ */())));
      return this;
   }

   public sprgig spr_u2326__u2327_/* $VF was: spr⌦⌧ */(sprmh sprmh, sprypg sprypg) throws IOException {
      return this.spr_u2530__u2327_/* $VF was: spr┰⌧ */(sprmh, new sprcen(sprypg.spr_u2509__u201D_/* $VF was: spr┉” */()));
   }

   public sprgmg spr_u2042__u2326_/* $VF was: spr⁂⌦ */(sprpd sprpd, char[] achar) throws sprhng {
      sprelm sprelm = com.spire.presentation.packages.sprelm.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprfdn(this.spr_u2031_));

      byte[] abyte;
      try {
         abyte = sprelm.spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         throw new sprhng(
            new StringBuilder()
               .insert(0, sprljg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Iv]zP}\u001clS8Yv_wX}\u001cYIlT}RlU{]lY|oyZ}\u00068"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }

      spruom spruom = new spruom(sprdl.spr_u224C_, new sprfvg(abyte));
      sprcpm sprcpm = null;
      if (sprpd != null) {
         sprcpm = new sprfqg(sprpd).spr_u2516__u2042_/* $VF was: spr┖⁂ */(achar, abyte);
      }

      sprysm sprysm = new sprysm(spruom, sprcpm);
      return new sprgmg(sprysm);
   }

   public sprgig spr_u2243__u2327_/* $VF was: spr≃⌧ */(sprmh sprmh, sprypg[] asprypg) throws IOException {
      sprrvm sprrvm = new sprrvm();

      int i;
      for (int j = i = 0; j != asprypg.length; j = i) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(asprypg[i++].spr_u2509__u201D_/* $VF was: spr┉” */());
      }

      return this.spr_u2530__u2327_/* $VF was: spr┰⌧ */(sprmh, new sprfdn(sprrvm));
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 1;
      int l1 = 4 << 4 ^ (3 ^ 5) << 1;
      int i2 = 4 << 4 ^ 2 << 2 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   private /* synthetic */ sprgig spr_u2530__u2327_(sprmh arg0, sprszm arg1) throws IOException {
        sprgxl sprgxl2 = new sprgxl();
        try {
            this.spr_u2031_.spr_u2153__u2502_((sprco)sprgxl2.spr_u2594__u244A_((sprsv)new spraql(arg1.spr_u2018_()), arg0).spr_u2509__u201D_());
            return this;
        }
        catch (sprlyl sprlyl2) {
            throw new sprdkg(sprlyl2.getMessage(), sprlyl2.getCause());
        }
    }
}
