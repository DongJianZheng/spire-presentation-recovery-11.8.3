package com.spire.presentation.packages;


import com.spire.presentation.packages.spreah;
import com.spire.presentation.packages.sprevy;
import com.spire.presentation.packages.sprfdm;
import com.spire.presentation.packages.sprghm;
import com.spire.presentation.packages.sprli;
import com.spire.presentation.packages.sprmah;
import com.spire.presentation.packages.sprmxg;
import com.spire.presentation.packages.sprpqg;
import com.spire.presentation.packages.sprtaz;
import com.spire.presentation.packages.sprtm;
import com.spire.presentation.packages.sprtqg;
import com.spire.presentation.packages.sprxcm;
import com.spire.presentation.packages.sprzyg;
import java.io.IOException;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.Date;

public class sprzug {
   private int spr_u2018_;
   private sprtm spr_u2020_;
   private OutputStream spr_u2026_;
   private byte spr_u203C_;
   private int spr_u201D_ = -1;
   private sprli spr_u2031_;

   public void spr_u25A2__u2046_/* $VF was: spr▢⁆ */(byte[] abyte) {
      this.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
   }

   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u2018_ != 1) {
         this.spr_u2524__u2326_/* $VF was: spr┤⌦ */((byte)i);
      } else {
         sprzug sprzug;
         if (i == 13) {
            sprzug = this;
            this.spr_u2524__u2326_/* $VF was: spr┤⌦ */((byte)13);
            this.spr_u2524__u2326_/* $VF was: spr┤⌦ */((byte)10);
         } else {
            label20: {
               if (i == 10) {
                  if (this.spr_u203C_ != 13) {
                     sprzug = this;
                     this.spr_u2524__u2326_/* $VF was: spr┤⌦ */((byte)13);
                     this.spr_u2524__u2326_/* $VF was: spr┤⌦ */((byte)10);
                     break label20;
                  }
               } else {
                  this.spr_u2524__u2326_/* $VF was: spr┤⌦ */((byte)i);
               }

               sprzug = this;
            }
         }

         sprzug.spr_u203C_ = (byte)i;
      }
   }

   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (this.spr_u2018_ == 1) {
         int k = i + j;

         int l;
         for (int i1 = l = i; i1 != k; i1 = l) {
            this.spr_u244A_/* $VF was: spr⑊ */(abyte[l++]);
         }
      } else {
         this.spr_u21C7__u00A9_/* $VF was: spr⇇© */(abyte, i, j);
      }
   }

   public void spr_u251C__u232B_/* $VF was: spr├⌫ */(int i, sprmah sprmah) throws sprtqg {
      this.spr_u2031_ = this.spr_u2020_.spr_u25A0__u2013_/* $VF was: spr■– */(i, sprmah);
      this.spr_u2026_ = this.spr_u2031_.spr_u233C_/* $VF was: spr⌼ */();
      this.spr_u2018_ = this.spr_u2031_.spr_u2583_/* $VF was: spr▃ */();
      this.spr_u203C_ = 0;
      if (this.spr_u201D_ >= 0 && this.spr_u201D_ != this.spr_u2031_.spr_u2446__u2013_/* $VF was: spr⑆– */()) {
         throw new sprtqg(sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("a_s\u001akVmUxS~Rg\u001agSyWkNiR"));
      }
   }

   public sprzug(sprtm sprtm) {
      this.spr_u2020_ = sprtm;
   }

   public sprzyg spr_u2023_/* $VF was: spr‣ */() throws sprtqg {
      long i = new Date().getTime() / 1000L;
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      bytearrayoutputstream.write(this.spr_u2018_);
      bytearrayoutputstream.write((byte)(i >> 24));
      bytearrayoutputstream.write((byte)(i >> 16));
      bytearrayoutputstream.write((byte)(i >> 8));
      bytearrayoutputstream.write((byte)i);
      byte[] abyte = bytearrayoutputstream.toByteArray();
      this.spr_u21C7__u00A9_/* $VF was: spr⇇© */(abyte, 0, abyte.length);
      sprghm[] asprghm;
      sprzug sprzug;
      if (this.spr_u2031_.spr_u2446__u2013_/* $VF was: spr⑆– */() != 3 && this.spr_u2031_.spr_u2446__u2013_/* $VF was: spr⑆– */() != 1) {
         sprzug = this;
         asprghm = sprmxg.spr_u257F__u2326_/* $VF was: spr╿⌦ */(this.spr_u2031_.spr_u2046_/* $VF was: spr⁆ */());
      } else {
         sprghm[] asprghm1 = new sprghm[1];
         boolean flag1 = true;
         asprghm = asprghm1;
         sprzug = this;
         boolean flag2 = false;
         asprghm[0] = new sprghm(new BigInteger(1, this.spr_u2031_.spr_u2046_/* $VF was: spr⁆ */()));
      }

      byte[] abyte1 = sprzug.spr_u2031_.spr_u2525_/* $VF was: spr┥ */();
      byte[] abyte3 = new byte[2];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      abyte2[0] = abyte1[0];
      abyte2[1] = abyte1[1];
      return new sprzyg(
         new sprxcm(
            3,
            this.spr_u2031_.spr_u2583_/* $VF was: spr▃ */(),
            this.spr_u2031_.spr_u2595__u2013_/* $VF was: spr▕– */(),
            this.spr_u2031_.spr_u2446__u2013_/* $VF was: spr⑆– */(),
            this.spr_u2031_.spr_u2541__u2013_/* $VF was: spr╁– */(),
            i * 1000L,
            abyte2,
            asprghm
         )
      );
   }

   public sprpqg spr_u2501__u2326_/* $VF was: spr━⌦ */(boolean i) throws sprtqg {
      return new sprpqg(
         new sprfdm(this.spr_u2018_, this.spr_u2031_.spr_u2541__u2013_/* $VF was: spr╁– */(), this.spr_u2031_.spr_u2446__u2013_/* $VF was: spr⑆– */(), this.spr_u2031_.spr_u2595__u2013_/* $VF was: spr▕– */(), (boolean)i)
      );
   }

   private void spr_u2524__u2326_(byte arg0) {
      try {
         this.spr_u2026_.write(arg0);
      } catch (IOException var3) {
         throw new spreah((new StringBuilder()).insert(0, sprevy.spr_u2156__u201C_("H\u000e\\\u0002Q\u0005\u001d\u0014R@H\u0010Y\u0001I\u0005\u001d\u0013T\u0007S\u0001I\u0015O\u0005\u0007@")).append(var3.getMessage()).toString(), var3);
      }
   }

   private /* synthetic */ void spr_u21C7__u00A9_(byte[] arg0, int arg1, int arg2) {
        try {
            this.spr_u2026_.write(arg0, arg1, arg2);
            return;
        }
        catch (IOException iOException) {
            throw new spreah(new StringBuilder().insert(0, sprtaz.spr_u2156__u201C_((String)"\u007fTkXf_*Ne\u001a\u007fJn[~_*Ic]d[~Ox_0\u001a")).append(iOException.getMessage()).toString(), (Throwable)iOException);
        }
    }
}
