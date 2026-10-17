package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprkrl {
   public static final int spr_u201C_ = 5;
   public static final int spr_u2018_ = 0;
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 6;
   public static final int spr_u201D_ = 2;
   private sprmom spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprkrl)) {
         return false;
      }

      sprkrl sprkrl = (sprkrl)object;
      return this.spr_u2031_.equals(sprkrl.spr_u2031_);
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 4 << 1;
      int k1 = 5 << 4 ^ 1 << 1;
      int l1 = 4 << 4;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprmom spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }

   public Object spr_u25A5__u21AE_/* $VF was: spr▥↮ */() throws sprzwl {
      sprlom sprlom;
      if ((sprlom = this.spr_u2031_.spr_u252C__u21C7_/* $VF was: spr┬⇇ */()) == null) {
         return null;
      }

      if (sprlom.spr_u2595__u21C7_/* $VF was: spr▕⇇ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(spriu.spr_u00B6_)) {
         try {
            sprxgf sprxgf = com.spire.presentation.packages.sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(sprlom.spr_u2502__uFE34_/* $VF was: spr│︴ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
            return new sprrtl(sprzmm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf));
         } catch (Exception exception) {
            throw new sprzwl(
               new StringBuilder()
                  .insert(0, sprqld.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017f\bv\u000bq\n4\u0003q\u0004{\u0003}\tsG{\u0005~\u0002w\u0013.G"))
                  .append(exception)
                  .toString(),
               exception
            );
         }
      } else {
         return sprlom.spr_u2502__uFE34_/* $VF was: spr│︴ */();
      }
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
   }

   public int spr_u2591__u201D_/* $VF was: spr░” */() {
      return this.spr_u2031_.spr_u2529__u21C6_/* $VF was: spr┩⇆ */().spr_u25A9__u2500_/* $VF was: spr▩─ */();
   }

   

   


   private sprkrl(com.spire.presentation.packages.sprrzm arg0) throws java.io.IOException {
      super();
      tryExitrecoveredValue0: {
try {
         com.spire.presentation.packages.sprxgf recoveredValue1 = ((com.spire.presentation.packages.sprrzm)(arg0)).spr_u2500__uFEFF__u2014_();
         com.spire.presentation.packages.sprmom recoveredValue2 = com.spire.presentation.packages.sprmom.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
         this.spr_u2031_ = recoveredValue2;
         
         break tryExitrecoveredValue0;
      } catch (java.lang.IllegalArgumentException recoveredValue4) {
         com.spire.presentation.packages.sprznl recoveredValue14 = new com.spire.presentation.packages.sprznl((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqld.spr_u2156__u201C_((java.lang.String)(("y\u0006x\u0001{\u0015y\u0002pGf\u0002g\u0017{\tg\u0002.G"))))))))).append((java.lang.String)((((java.lang.IllegalArgumentException)(recoveredValue4)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue4));
         throw recoveredValue14;
      } catch (java.lang.ClassCastException recoveredValue15) {
         com.spire.presentation.packages.sprznl recoveredValue25 = new com.spire.presentation.packages.sprznl((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)((".\\/[,O.X'\u001d1X0M,S0Xy\u001d"))))))))).append((java.lang.String)((((java.lang.ClassCastException)(recoveredValue15)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue15));
         throw recoveredValue25;
      } catch (com.spire.presentation.packages.sprign recoveredValue26) {
         com.spire.presentation.packages.sprznl recoveredValue36 = new com.spire.presentation.packages.sprznl((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqld.spr_u2156__u201C_((java.lang.String)(("y\u0006x\u0001{\u0015y\u0002pGf\u0002g\u0017{\tg\u0002.G"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprign)(recoveredValue26)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue26));
         throw recoveredValue36;
      }
      }
      com.spire.presentation.packages.sprmom recoveredValue37 = ((com.spire.presentation.packages.sprkrl)(this)).spr_u2031_;
      if (!(recoveredValue37 != null)) {
         com.spire.presentation.packages.sprznl recoveredValue41 = new com.spire.presentation.packages.sprznl((java.lang.String)((com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)((".\\/[,O.X'\u001d1X0M,S0Xy\u001d-RcO&N3R-N&\u001d'\\7\\c[,H-Y"))))));
         throw recoveredValue41;
      }
      return;
   }

   public sprkrl(com.spire.presentation.packages.sprmom arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }

   public sprkrl(java.io.InputStream arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprrzm recoveredValue1 = new com.spire.presentation.packages.sprrzm((java.io.InputStream)(arg0));
      this((com.spire.presentation.packages.sprrzm)(recoveredValue1));
      return;
   }

   public sprkrl(byte[] arg0) throws java.io.IOException {
      java.io.ByteArrayInputStream recoveredValue1 = new java.io.ByteArrayInputStream((byte[])(arg0));
      this((java.io.InputStream)(recoveredValue1));
      return;
   }
}
