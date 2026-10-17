package com.spire.presentation.packages;

import java.io.OutputStream;

public class sprhsd {
   private sprzle spr_u2031_;

   public sprhsd(sprzle sprzle) {
      if (sprzle.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2542__u222B_/* $VF was: spr╂∫ */() == null) {
         throw new IllegalArgumentException(sprmmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("yI`OLqZcNg\tlFv\tr[m]gJvLf"));
      }

      this.spr_u2031_ = sprzle;
   }

   public boolean spr_u2328__u21C7_/* $VF was: spr⌨⇇ */(sprja sprja) throws spryvd {
      try {
         sprga sprga = sprja.spr_u2446_/* $VF was: spr⑆ */(this.spr_u2031_.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2542__u222B_/* $VF was: spr╂∫ */());
         return this.spr_u25A4__u21AE_/* $VF was: spr▤↮ */(this.spr_u2031_.spr_u251E__u222B_/* $VF was: spr┞∫ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */(), sprga);
      } catch (Exception exception) {
         throw new spryvd(
            new StringBuilder()
               .insert(0, sprcmfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u001bg\u0017j\u0010&\u0001iUp\u0010t\u001c`\f&\u0006o\u0012h\u0014r\u0000t\u0010<U"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   public sprcyd[] spr_u233B__u2021_/* $VF was: spr⌻‡ */() {
      sprtne[] asprtne;
      if ((asprtne = this.spr_u2031_.spr_u2587__u21C6_/* $VF was: spr▇⇆ */()) == null) {
         sprcyd[] asprcyd1 = new sprcyd[0];
         boolean flag = true;
         return asprcyd1;
      }

      sprcyd[] asprcyd2 = new sprcyd[asprtne.length];
      boolean flag1 = true;
      sprcyd[] asprcyd = asprcyd2;

      int i;
      for (int j = i = 0; j != asprtne.length; j = i) {
         int k = i;
         sprcyd sprcyd = new sprcyd(asprtne[i].spr_u25A1__u21C6_/* $VF was: spr□⇆ */());
         i++;
         asprcyd[k] = sprcyd;
      }

      return asprcyd;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 3 << 1;
      int l1 = 4 << 3 ^ 2;
      int i2 = 5 << 4 ^ (3 ^ 5) << 1;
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

   public sprzle spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }

   public sprlue spr_u224B__uFE3B_/* $VF was: spr≋︻ */() {
      return this.spr_u2031_.spr_u224B__uFE3B_/* $VF was: spr≋︻ */();
   }

   public boolean spr_u2584__u21AE_/* $VF was: spr▄↮ */() {
      return this.spr_u2031_.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2542__u222B_/* $VF was: spr╂∫ */().spr_u250F_/* $VF was: spr┏ */().equals(sprsd.spr_u2046_);
   }

   public boolean spr_u252B__u21AE_/* $VF was: spr┫↮ */(sprsxd sprsxd, char[] achar) throws spryvd {
      if (!sprsd.spr_u2046_.equals(this.spr_u2031_.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2542__u222B_/* $VF was: spr╂∫ */().spr_u250F_/* $VF was: spr┏ */())) {
         throw new spryvd(sprmmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("YpFvLa]kFl\tcEeFp@vAo\tlFv\toHa\t`HqLf"));
      }

      try {
         sprsxd.spr_u251C__u21AE_/* $VF was: spr├↮ */(
            sprgse.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2542__u222B_/* $VF was: spr╂∫ */().spr_u25D1_/* $VF was: spr◑ */())
         );
         sprha sprha;
         OutputStream outputstream = (sprha = sprsxd.spr_u2513_/* $VF was: spr┓ */(achar)).spr_u233C_/* $VF was: spr⌼ */();
         sprlre sprlre = new sprlre();
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_.spr_u2530__u2122_/* $VF was: spr┰™ */());
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_.spr_u224B__uFE3B_/* $VF was: spr≋︻ */());
         outputstream.write(new sprpse(sprlre).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         outputstream.close();
         return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(sprha.spr_u2444_/* $VF was: spr⑄ */(), this.spr_u2031_.spr_u251E__u222B_/* $VF was: spr┞∫ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */());
      } catch (Exception exception) {
         throw new spryvd(
            new StringBuilder()
               .insert(0, sprcmfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u001bg\u0017j\u0010&\u0001iUp\u0010t\u001c`\f&8G6<U"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   public sprhsd(sprnqd sprnqd) {
      if (!sprnqd.spr_u25A6__u21AE_/* $VF was: spr▦↮ */()) {
         throw new IllegalArgumentException(sprmmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("yI`OLqZcNg\tlFv\tr[m]gJvLf"));
      }

      this.spr_u2031_ = sprnqd.spr_u2509__u201D_/* $VF was: spr┉” */();
   }

   public sprdne spr_u2530__u2122_/* $VF was: spr┰™ */() {
      return this.spr_u2031_.spr_u2530__u2122_/* $VF was: spr┰™ */();
   }

   private boolean spr_u25A4__u21AE_(byte[] arg0, com.spire.presentation.packages.sprga arg1) throws java.io.IOException {
      com.spire.presentation.packages.sprlre recoveredValue1 = new com.spire.presentation.packages.sprlre();
      com.spire.presentation.packages.sprlre recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprzle recoveredValue3 = ((com.spire.presentation.packages.sprhsd)(this)).spr_u2031_;
      com.spire.presentation.packages.sprdne recoveredValue4 = ((com.spire.presentation.packages.sprzle)(recoveredValue3)).spr_u2530__u2122_();
      ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue4));
      com.spire.presentation.packages.sprzle recoveredValue5 = ((com.spire.presentation.packages.sprhsd)(this)).spr_u2031_;
      com.spire.presentation.packages.sprlue recoveredValue6 = ((com.spire.presentation.packages.sprzle)(recoveredValue5)).spr_u224B__uFE3B_();
      ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue6));
      java.io.OutputStream recoveredValue7 = ((com.spire.presentation.packages.sprga)(arg1)).spr_u233C_();
      java.io.OutputStream recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprpse recoveredValue10 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue2));
      java.lang.String recoveredValue11 = "DER";
      byte[] recoveredValue12 = ((com.spire.presentation.packages.sprpse)(recoveredValue10)).spr_u2339__u201C_((java.lang.String)(recoveredValue11));
      ((java.io.OutputStream)(recoveredValue8)).write((byte[])(recoveredValue12));
      ((java.io.OutputStream)(recoveredValue8)).close();
      boolean recoveredValue13 = ((com.spire.presentation.packages.sprga)(arg1)).spr_u2519_((byte[])(arg0));
      return recoveredValue13;
   }
}
