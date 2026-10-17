package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbzo;
import com.spire.presentation.packages.spreah;
import com.spire.presentation.packages.spreg;
import com.spire.presentation.packages.sprfdm;
import com.spire.presentation.packages.sprid;
import com.spire.presentation.packages.sprjah;
import com.spire.presentation.packages.sprmam;
import com.spire.presentation.packages.sprqj;
import com.spire.presentation.packages.sprtqg;
import com.spire.presentation.packages.sprtzl;
import com.spire.presentation.packages.sprujha;
import com.spire.presentation.packages.sprvbh;
import com.spire.presentation.packages.sprzcm;
import com.spire.presentation.packages.sprzyg;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class sprpqg {
   private sprfdm spr_u2020_;
   private byte spr_u2026_;
   private int spr_u203C_;
   private OutputStream spr_u201D_;
   private spreg spr_u2031_;

   public sprpqg(sprfdm sprfdm) throws sprtqg {
      this.spr_u2020_ = sprfdm;
      this.spr_u203C_ = sprfdm.spr_u2447__u2013_/* $VF was: spr⑇– */();
   }

   public void spr_u25A2__u2046_/* $VF was: spr▢⁆ */(byte[] abyte) {
      int i;
      if (this.spr_u203C_ == 1) {
         for (int j = i = 0; j != abyte.length; j = i) {
            this.spr_u244A_/* $VF was: spr⑊ */(abyte[i++]);
         }
      } else {
         this.spr_u21C7__u00A9_/* $VF was: spr⇇© */(abyte, 0, abyte.length);
      }
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      this.spr_u251C__u2023_/* $VF was: spr├‣ */(bytearrayoutputstream);
      return bytearrayoutputstream.toByteArray();
   }

   public int spr_u2541__u2013_/* $VF was: spr╁– */() {
      return this.spr_u2020_.spr_u2541__u2013_/* $VF was: spr╁– */();
   }

   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (this.spr_u203C_ == 1) {
         int k = i + j;

         int l;
         for (int i1 = l = i; i1 != k; i1 = l) {
            this.spr_u244A_/* $VF was: spr⑊ */(abyte[l++]);
         }
      } else {
         this.spr_u21C7__u00A9_/* $VF was: spr⇇© */(abyte, i, j);
      }
   }

   public sprpqg(sprmam sprmam) throws IOException, sprtqg {
      this(spr_u25CD__u232C_/* $VF was: spr◍⌬ */(sprmam.spr_u2446__u2476_/* $VF was: spr⑆⑶ */()));
   }

   public boolean spr_u00AC__u232C_/* $VF was: spr¬⌬ */() {
      return this.spr_u2020_.spr_u00AC__u232C_/* $VF was: spr¬⌬ */();
   }

   public int spr_u2446__u2013_/* $VF was: spr⑆– */() {
      return this.spr_u2020_.spr_u2446__u2013_/* $VF was: spr⑆– */();
   }

   public void spr_u322E__u20DE__u232B_/* $VF was: spr㈮⃞⌫ */(sprqj sprqj, sprvbh sprvbh) throws sprtqg {
      sprid sprid = sprqj.spr_u21AE__u2013_/* $VF was: spr↮– */(this.spr_u2020_.spr_u2446__u2013_/* $VF was: spr⑆– */(), this.spr_u2020_.spr_u2541__u2013_/* $VF was: spr╁– */());
      this.spr_u2031_ = sprid.spr_u2020__u2013_/* $VF was: spr†– */(sprvbh);
      this.spr_u2026_ = 0;
      this.spr_u201D_ = this.spr_u2031_.spr_u233C_/* $VF was: spr⌼ */();
   }

   public long spr_u2595__u2013_/* $VF was: spr▕– */() {
      return this.spr_u2020_.spr_u2595__u2013_/* $VF was: spr▕– */();
   }

   public int spr_u2447__u2013_/* $VF was: spr⑇– */() {
      return this.spr_u2020_.spr_u2447__u2013_/* $VF was: spr⑇– */();
   }

   public boolean spr_u252F__u232C_/* $VF was: spr┯⌬ */(sprzyg sprzyg) throws sprtqg {
      try {
         this.spr_u201D_.write(sprzyg.spr_u2022__u232C_/* $VF was: spr•⌬ */());
         this.spr_u201D_.close();
      } catch (IOException ioexception) {
         throw new sprtqg(
            new StringBuilder().insert(0, sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("c?w3z46%yqw5rqb#w8z4dk6")).append(ioexception.getMessage()).toString(),
            ioexception
         );
      }

      return this.spr_u2031_.spr_u2519_/* $VF was: spr┙ */(sprzyg.spr_u2046_/* $VF was: spr⁆ */());
   }

   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      sprjah.spr_u252B__u232C_/* $VF was: spr┫⌬ */(outputstream).spr_u2595__u232B_/* $VF was: spr▕⌫ */(this.spr_u2020_);
   }

   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u203C_ != 1) {
         this.spr_u2524__u2326_/* $VF was: spr┤⌦ */((byte)i);
      } else {
         sprpqg sprpqg;
         if (i == 13) {
            sprpqg = this;
            this.spr_u2524__u2326_/* $VF was: spr┤⌦ */((byte)13);
            this.spr_u2524__u2326_/* $VF was: spr┤⌦ */((byte)10);
         } else {
            label20: {
               if (i == 10) {
                  if (this.spr_u2026_ != 13) {
                     sprpqg = this;
                     this.spr_u2524__u2326_/* $VF was: spr┤⌦ */((byte)13);
                     this.spr_u2524__u2326_/* $VF was: spr┤⌦ */((byte)10);
                     break label20;
                  }
               } else {
                  this.spr_u2524__u2326_/* $VF was: spr┤⌦ */((byte)i);
               }

               sprpqg = this;
            }
         }

         sprpqg.spr_u2026_ = (byte)i;
      }
   }

   private void spr_u2524__u2326_(byte arg0) {
      try {
         this.spr_u201D_.write(arg0);
      } catch (IOException var3) {
         throw new spreah(var3.getMessage(), var3);
      }
   }

   private /* synthetic */ void spr_u21C7__u00A9_(byte[] arg0, int arg1, int arg2) {
        try {
            this.spr_u201D_.write(arg0, arg1, arg2);
            return;
        }
        catch (IOException iOException) {
            throw new spreah(iOException.getMessage(), (Throwable)iOException);
        }
    }

   private static com.spire.presentation.packages.sprfdm spr_u25CD__u232C_(com.spire.presentation.packages.sprtzl arg0) throws java.io.IOException {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprfdm);
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.io.IOException recoveredValue9 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprbzo.spr_u2156__u201C_((java.lang.String)(("|\\lJyWjFlV)BhQbW}\u0012`\\)A}@lSd\b)"))))))))).append((java.lang.Object)(arg0))))).toString())));
         throw recoveredValue9;
      }
      com.spire.presentation.packages.sprfdm recoveredValue10 = (com.spire.presentation.packages.sprfdm)((java.lang.Object)(arg0));
      return (com.spire.presentation.packages.sprfdm)(recoveredValue10);
   }
}
