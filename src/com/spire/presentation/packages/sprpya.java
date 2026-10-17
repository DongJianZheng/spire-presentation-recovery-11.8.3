package com.spire.presentation.packages;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.Arrays;

public class sprpya extends sprccb implements Cloneable {
   public int spr_u2339_;
   public int spr_u21A0_;
   public int spr_u233B_;
   public boolean spr_u224C_;
   public int spr_u232D_;
   public int spr_u222E_;
   public int spr_u232C_;
   public int spr_u224B_;
   public static final sprpya spr_uFE34_;
   public static final sprpya spr_u2042_;
   public int spr_u2030_;
   public int spr_uFE3C_;
   public int spr_u2023_;
   public int spr_u2013_;
   public boolean spr_uFEFF__u2014_;
   public sprlc spr_u00AC_;
   public static final sprpya spr_uFE3B_;
   public int spr_u203B_;
   public int spr_u00A7_;
   public int spr_u2046_;
   public int spr_u2122_;
   public int spr_u2021_;
   public int spr_u2022_;
   public static final sprpya spr_u00AE_;
   public int spr_u00A9_;
   public int spr_u2019_;
   public int spr_u00B6_;
   public int spr_u201C_;
   public int spr_u2018_;
   public static final sprpya spr_u2020_;
   public static final sprpya spr_u2026_;
   public byte[] spr_u203C_;
   public static final sprpya spr_u201D_;
   public boolean spr_u2031_;

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder(
         new StringBuilder()
            .insert(0, sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("jJLVVT[M@J\u007fE]EBA[A]W\u0007j\u0012"))
            .append(this.spr_u2339_)
            .append(sprsph.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u0005u"))
            .append(this.spr_u232C_)
            .toString()
      );
      StringBuilder stringbuilder1;
      if (this.spr_u2021_ == 0) {
         stringbuilder1 = stringbuilder;
         stringbuilder.append(sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004_KC]{]_A\u0012wfi\u007fhj\u0004KB\u0012") + this.spr_u201C_);
      } else {
         stringbuilder1 = stringbuilder;
         stringbuilder.append(
            new StringBuilder()
               .insert(0, sprsph.spr_u2156__u201C_/* $VF was: spr⅖“ */("T8\u001b$\r\u001c\r8\u0011u$\u001a;\f!\u000b h\u0010.Eu"))
               .append(this.spr_u21A0_)
               .append(sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f@I\u0016\u0012"))
               .append(this.spr_u222E_)
               .append(sprsph.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u0010.Gu"))
               .append(this.spr_u00B6_)
               .toString()
         );
      }

      stringbuilder1.append(
         new StringBuilder()
            .insert(0, sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f@B\u0014\u0012"))
            .append(this.spr_u203B_)
            .append(sprsph.spr_u2156__u201C_/* $VF was: spr⅖“ */("T,\u0016u"))
            .append(this.spr_uFE3C_)
            .append(sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fG\u0012"))
            .append(this.spr_u2013_)
            .append(sprsph.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u0019!\u001a\u000b\u0015$\u0018;&u"))
            .append(this.spr_u233B_)
            .append(sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004BMAgNHCWbE\\O\u0012"))
            .append(this.spr_u2022_)
            .append(sprsph.spr_u2156__u201C_/* $VF was: spr⅖“ */("T \u0015;\u001c\u001b\u0011-\u0010u"))
            .append(this.spr_u224C_)
            .append(sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fLNWGeCC\u0012"))
            .append(this.spr_u00AC_)
            .append(sprsph.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u001b!\u0010u"))
            .append(Arrays.toString(this.spr_u203C_))
            .append(sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\\TNV\\A\u0012"))
            .append(this.spr_uFEFF__u2014_)
            .append(")")
            .toString()
      );
      return stringbuilder.toString();
   }

   public sprheb spr_u21A0__u203B_/* $VF was: spr↠※ */() {
      return this.spr_u2021_ == 0
         ? new sprheb(
            this.spr_u2339_, this.spr_u232C_, this.spr_u201C_, this.spr_u203B_, this.spr_uFE3C_, this.spr_u2013_, this.spr_u233B_, this.spr_u2022_, this.spr_u224C_, this.spr_u203C_, this.spr_uFEFF__u2014_, this.spr_u2031_, this.spr_u00AC_
         )
         : new sprheb(
            this.spr_u2339_,
            this.spr_u232C_,
            this.spr_u21A0_,
            this.spr_u222E_,
            this.spr_u00B6_,
            this.spr_u203B_,
            this.spr_uFE3C_,
            this.spr_u2013_,
            this.spr_u233B_,
            this.spr_u2022_,
            this.spr_u224C_,
            this.spr_u203C_,
            this.spr_uFEFF__u2014_,
            this.spr_u2031_,
            this.spr_u00AC_
         );
   }

   public void spr_u215C__u2020_/* $VF was: spr⅜† */(OutputStream outputstream) throws IOException {
      DataOutputStream dataoutputstream = new DataOutputStream(outputstream);
      dataoutputstream.writeInt(this.spr_u2339_);
      dataoutputstream.writeInt(this.spr_u232C_);
      dataoutputstream.writeInt(this.spr_u201C_);
      dataoutputstream.writeInt(this.spr_u21A0_);
      dataoutputstream.writeInt(this.spr_u222E_);
      dataoutputstream.writeInt(this.spr_u00B6_);
      dataoutputstream.writeInt(this.spr_uFE3C_);
      dataoutputstream.writeInt(this.spr_u203B_);
      dataoutputstream.writeInt(this.spr_u2013_);
      dataoutputstream.writeInt(this.spr_u233B_);
      dataoutputstream.writeInt(this.spr_u2022_);
      dataoutputstream.writeBoolean(this.spr_u224C_);
      dataoutputstream.write(this.spr_u203C_);
      dataoutputstream.writeBoolean(this.spr_uFEFF__u2014_);
      dataoutputstream.writeBoolean(this.spr_u2031_);
      dataoutputstream.write(this.spr_u2021_);
      dataoutputstream.writeUTF(this.spr_u00AC_.spr_u2589_/* $VF was: spr▉ */());
   }

   public sprpya(int i, int j, int k, int l, int i1, int j1, int k1, int l1, int i2, int j2, boolean k2, byte[] abyte, boolean l2, boolean i3, sprlc sprlc) {
      super(new SecureRandom(), k1);
      this.spr_u2339_ = i;
      this.spr_u232C_ = j;
      this.spr_u21A0_ = k;
      this.spr_u222E_ = l;
      this.spr_u00B6_ = i1;
      this.spr_uFE3C_ = k1;
      this.spr_u203B_ = j1;
      this.spr_u2013_ = l1;
      this.spr_u233B_ = i2;
      this.spr_u2022_ = j2;
      this.spr_u224C_ = (boolean)k2;
      this.spr_u203C_ = abyte;
      this.spr_uFEFF__u2014_ = (boolean)l2;
      this.spr_u2031_ = (boolean)i3;
      this.spr_u2021_ = 1;
      this.spr_u00AC_ = sprlc;
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   public int spr_u2021__u203B_/* $VF was: spr‡※ */() {
      return this.spr_u2019_;
   }

   public sprpya spr_u2122__u2042_/* $VF was: spr™⁂ */() {
      return this.spr_u2021_ == 0
         ? new sprpya(
            this.spr_u2339_, this.spr_u232C_, this.spr_u201C_, this.spr_u203B_, this.spr_uFE3C_, this.spr_u2013_, this.spr_u233B_, this.spr_u2022_, this.spr_u224C_, this.spr_u203C_, this.spr_uFEFF__u2014_, this.spr_u2031_, this.spr_u00AC_
         )
         : new sprpya(
            this.spr_u2339_,
            this.spr_u232C_,
            this.spr_u21A0_,
            this.spr_u222E_,
            this.spr_u00B6_,
            this.spr_u203B_,
            this.spr_uFE3C_,
            this.spr_u2013_,
            this.spr_u233B_,
            this.spr_u2022_,
            this.spr_u224C_,
            this.spr_u203C_,
            this.spr_uFEFF__u2014_,
            this.spr_u2031_,
            this.spr_u00AC_
         );
   }

   public sprpya(InputStream inputstream) throws IOException {
      super(new SecureRandom(), -1);
      DataInputStream datainputstream;
      this.spr_u2339_ = (datainputstream = new DataInputStream(inputstream)).readInt();
      this.spr_u232C_ = datainputstream.readInt();
      this.spr_u201C_ = datainputstream.readInt();
      this.spr_u21A0_ = datainputstream.readInt();
      this.spr_u222E_ = datainputstream.readInt();
      this.spr_u00B6_ = datainputstream.readInt();
      this.spr_uFE3C_ = datainputstream.readInt();
      this.spr_u203B_ = datainputstream.readInt();
      this.spr_u2013_ = datainputstream.readInt();
      this.spr_u233B_ = datainputstream.readInt();
      this.spr_u2022_ = datainputstream.readInt();
      this.spr_u224C_ = datainputstream.readBoolean();
      byte[] abyte = new byte[3];
      boolean flag = true;
      this.spr_u203C_ = abyte;
      datainputstream.read(this.spr_u203C_);
      this.spr_uFEFF__u2014_ = datainputstream.readBoolean();
      this.spr_u2031_ = datainputstream.readBoolean();
      this.spr_u2021_ = datainputstream.read();
      String s = datainputstream.readUTF();
      sprpya sprpya;
      if ("SHA-512".equals(s)) {
         sprpya = this;
         this.spr_u00AC_ = new sprvhd();
      } else {
         if ("SHA-256".equals(s)) {
            this.spr_u00AC_ = new sprtfd();
         }

         sprpya = this;
      }

      sprpya.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object == null) {
         return false;
      }

      if (this.getClass() != object.getClass()) {
         return false;
      }

      sprpya sprpya = (sprpya)object;
      if (this.spr_u2339_ != sprpya.spr_u2339_) {
         return false;
      }

      if (this.spr_u2018_ != sprpya.spr_u2018_) {
         return false;
      }

      if (this.spr_u2030_ != sprpya.spr_u2030_) {
         return false;
      }

      if (this.spr_u2013_ != sprpya.spr_u2013_) {
         return false;
      }

      if (this.spr_uFE3C_ != sprpya.spr_uFE3C_) {
         return false;
      }

      if (this.spr_u201C_ != sprpya.spr_u201C_) {
         return false;
      }

      if (this.spr_u21A0_ != sprpya.spr_u21A0_) {
         return false;
      }

      if (this.spr_u222E_ != sprpya.spr_u222E_) {
         return false;
      }

      if (this.spr_u00B6_ != sprpya.spr_u00B6_) {
         return false;
      }

      if (this.spr_u232D_ != sprpya.spr_u232D_) {
         return false;
      }

      if (this.spr_u203B_ != sprpya.spr_u203B_) {
         return false;
      }

      if (this.spr_u2023_ != sprpya.spr_u2023_) {
         return false;
      }

      if (this.spr_u2122_ != sprpya.spr_u2122_) {
         return false;
      }

      if (this.spr_u2046_ != sprpya.spr_u2046_) {
         return false;
      }

      if (this.spr_u224B_ != sprpya.spr_u224B_) {
         return false;
      }

      if (this.spr_u2031_ != sprpya.spr_u2031_) {
         return false;
      }

      if (this.spr_u00AC_ == null) {
         if (sprpya.spr_u00AC_ != null) {
            return false;
         }
      } else if (!this.spr_u00AC_.spr_u2589_/* $VF was: spr▉ */().equals(sprpya.spr_u00AC_.spr_u2589_/* $VF was: spr▉ */())) {
         return false;
      }

      if (this.spr_u224C_ != sprpya.spr_u224C_) {
         return false;
      } else if (this.spr_u00A7_ != sprpya.spr_u00A7_) {
         return false;
      } else if (this.spr_u2019_ != sprpya.spr_u2019_) {
         return false;
      } else if (this.spr_u2022_ != sprpya.spr_u2022_) {
         return false;
      } else if (this.spr_u233B_ != sprpya.spr_u233B_) {
         return false;
      } else if (!Arrays.equals(this.spr_u203C_, sprpya.spr_u203C_)) {
         return false;
      } else if (this.spr_u00A9_ != sprpya.spr_u00A9_) {
         return false;
      } else if (this.spr_u2021_ != sprpya.spr_u2021_) {
         return false;
      } else {
         return this.spr_u232C_ != sprpya.spr_u232C_ ? false : this.spr_uFEFF__u2014_ == sprpya.spr_uFEFF__u2014_;
      }
   }

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + this.spr_u2339_;
      i = 31 * i + this.spr_u2018_;
      i = 31 * i + this.spr_u2030_;
      i = 31 * i + this.spr_u2013_;
      i = 31 * i + this.spr_uFE3C_;
      i = 31 * i + this.spr_u201C_;
      i = 31 * i + this.spr_u21A0_;
      i = 31 * i + this.spr_u222E_;
      i = 31 * i + this.spr_u00B6_;
      i = 31 * i + this.spr_u232D_;
      i = 31 * i + this.spr_u203B_;
      i = 31 * i + this.spr_u2023_;
      i = 31 * i + this.spr_u2122_;
      i = 31 * i + this.spr_u2046_;
      i = 31 * i + this.spr_u224B_;
      i = 31 * i + (this.spr_u2031_ ? 1231 : 1237);
      i = 31 * i + (this.spr_u00AC_ == null ? 0 : this.spr_u00AC_.spr_u2589_/* $VF was: spr▉ */().hashCode());
      i = 31 * i + (this.spr_u224C_ ? 1231 : 1237);
      i = 31 * i + this.spr_u00A7_;
      i = 31 * i + this.spr_u2019_;
      i = 31 * i + this.spr_u2022_;
      i = 31 * i + this.spr_u233B_;
      i = 31 * i + Arrays.hashCode(this.spr_u203C_);
      i = 31 * i + this.spr_u00A9_;
      i = 31 * i + this.spr_u2021_;
      i = 31 * i + this.spr_u232C_;
      return 31 * i + (this.spr_uFEFF__u2014_ ? 1231 : 1237);
   }

   public sprpya(int i, int j, int k, int l, int i1, int j1, int k1, int l1, boolean i2, byte[] abyte, boolean j2, boolean k2, sprlc sprlc) {
      super(new SecureRandom(), i1);
      this.spr_u2339_ = i;
      this.spr_u232C_ = j;
      this.spr_u201C_ = k;
      this.spr_uFE3C_ = i1;
      this.spr_u203B_ = l;
      this.spr_u2013_ = j1;
      this.spr_u233B_ = k1;
      this.spr_u2022_ = l1;
      this.spr_u224C_ = (boolean)i2;
      this.spr_u203C_ = abyte;
      this.spr_uFEFF__u2014_ = (boolean)j2;
      this.spr_u2031_ = (boolean)k2;
      this.spr_u2021_ = 0;
      this.spr_u00AC_ = sprlc;
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   static {
      byte[] abyte2 = new byte[3];
      boolean flag = true;
      abyte2[0] = 0;
      abyte2[1] = 6;
      abyte2[2] = 3;
      boolean flag2 = false;
      spr_u2026_ = new sprpya(1087, 2048, 120, 120, 256, 13, 25, 14, true, abyte2, true, false, new sprvhd());
      abyte2 = new byte[3];
      flag = true;
      abyte2[0] = 0;
      abyte2[1] = 6;
      abyte2[2] = 4;
      spr_uFE3B_ = new sprpya(1171, 2048, 106, 106, 256, 13, 20, 15, true, abyte2, true, false, new sprvhd());
      abyte2 = new byte[3];
      flag = true;
      abyte2[0] = 0;
      abyte2[1] = 6;
      abyte2[2] = 5;
      spr_u201D_ = new sprpya(1499, 2048, 79, 79, 256, 13, 17, 19, true, abyte2, true, false, new sprvhd());
      abyte2 = new byte[3];
      flag = true;
      abyte2[0] = 0;
      abyte2[1] = 7;
      abyte2[2] = 101;
      spr_u00AE_ = new sprpya(439, 2048, 146, 130, 128, 9, 32, 9, true, abyte2, true, false, new sprtfd());
      byte[] abyte = new byte[3];
      boolean flag1 = true;
      abyte[0] = 0;
      abyte[1] = 7;
      abyte[2] = 101;
      spr_uFE34_ = new sprpya(439, 2048, 9, 8, 5, 130, 128, 9, 32, 9, true, abyte, true, true, new sprtfd());
      abyte2 = new byte[3];
      flag = true;
      abyte2[0] = 0;
      abyte2[1] = 7;
      abyte2[2] = 105;
      spr_u2042_ = new sprpya(743, 2048, 248, 220, 256, 10, 27, 14, true, abyte2, false, false, new sprvhd());
      byte[] abyte1 = new byte[3];
      flag1 = true;
      abyte1[0] = 0;
      abyte1[1] = 7;
      abyte1[2] = 105;
      spr_u2020_ = new sprpya(743, 2048, 11, 11, 15, 220, 256, 10, 27, 14, true, abyte1, false, true, new sprvhd());
   }

   
       private /* synthetic */ void spr_u2523__u2013_() {
           sprpya sprpya2 = this;
           sprpya sprpya3 = this;
           sprpya3.spr_u2023_ = sprpya3.spr_u201C_;
           sprpya3.spr_u2122_ = sprpya3.spr_u21A0_;
           sprpya3.spr_u2046_ = sprpya3.spr_u222E_;
           sprpya3.spr_u224B_ = sprpya3.spr_u00B6_;
           this.spr_u232D_ = this.spr_u2339_ / 3;
           this.spr_u00A7_ = 1;
           this.spr_u2019_ = sprpya2.spr_u2339_ * 3 / 2 / 8 - this.spr_u00A7_ - this.spr_uFE3C_ / 8 - 1;
           sprpya2.spr_u2018_ = (sprpya2.spr_u2339_ * 3 / 2 + 7) / 8 * 8 + 1;
           sprpya2.spr_u2030_ = sprpya2.spr_u2339_ - 1;
           sprpya2.spr_u00A9_ = sprpya2.spr_uFE3C_;
       }

   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.sprpya recoveredValue0 = ((com.spire.presentation.packages.sprpya)(this)).spr_u2122__u2042_();
      return (java.lang.Object)(recoveredValue0);
   }

}
