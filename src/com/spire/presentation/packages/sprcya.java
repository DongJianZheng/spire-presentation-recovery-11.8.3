package com.spire.presentation.packages;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.text.DecimalFormat;

public class sprcya extends sprccb implements Cloneable {
   public static final sprcya spr_u224C_ = new sprcya(439, 2048, 9, 8, 5, 1, 1, 0.165, 490.0, 280.0, false, true, 0, new sprtfd());
   public static final int spr_u232D_ = 1;
   public int spr_u222E_;
   public sprlc spr_u232C_;
   public static final int spr_u224B_ = 0;
   public boolean spr_uFE34_;
   public double spr_u2042_;
   public int spr_u2030_;
   public int spr_uFE3C_;
   public int spr_u2023_;
   public int spr_u2013_;
   public static final int spr_uFEFF__u2014_ = 1;
   public static final sprcya spr_u00AC_ = new sprcya(439, 2048, 146, 1, 1, 0.165, 490.0, 280.0, false, true, 0, new sprtfd());
   public static final sprcya spr_uFE3B_ = new sprcya(157, 256, 29, 1, 1, 0.38, 200.0, 80.0, false, false, 0, new sprtfd());
   public double spr_u203B_;
   public int spr_u00A7_;
   public static final sprcya spr_u2046_ = new sprcya(743, 2048, 11, 11, 15, 1, 1, 0.127, 560.0, 360.0, true, false, 0, new sprvhd());
   public boolean spr_u2122_;
   public int spr_u2021_;
   public int spr_u2022_ = 100;
   public static final sprcya spr_u00AE_ = new sprcya(157, 256, 5, 5, 8, 1, 1, 0.38, 200.0, 80.0, false, false, 0, new sprtfd());
   public double spr_u00A9_;
   public int spr_u2019_;
   public static final sprcya spr_u00B6_ = new sprcya(743, 2048, 248, 1, 1, 0.127, 560.0, 360.0, true, false, 0, new sprvhd());
   public static final int spr_u201C_ = 0;
   public double spr_u2018_;
   public int spr_u2020_;
   public double spr_u2026_;
   public int spr_u203C_;
   public double spr_u201D_;
   public int spr_u2031_;

   public sprcya(int i, int j, int k, int l, int i1, double d0, double d1, double d2, boolean j1, boolean k1, int l1, sprlc sprlc) {
      super(new SecureRandom(), i);
      this.spr_u2013_ = 6;
      this.spr_uFE3C_ = i;
      this.spr_u222E_ = j;
      this.spr_u2023_ = k;
      this.spr_u2021_ = l;
      this.spr_u2031_ = i1;
      this.spr_u00A9_ = d0;
      this.spr_u2042_ = d1;
      this.spr_u2018_ = d2;
      this.spr_uFE34_ = (boolean)j1;
      this.spr_u2122_ = (boolean)k1;
      this.spr_u203C_ = l1;
      this.spr_u232C_ = sprlc;
      this.spr_u00A7_ = 0;
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + this.spr_u2021_;
      i = 31 * i + this.spr_uFE3C_;
      i = 31 * i + this.spr_u2031_;
      long j = Double.doubleToLongBits(this.spr_u00A9_);
      i = 31 * i + (int)(j ^ j >>> 32);
      j = Double.doubleToLongBits(this.spr_u2026_);
      i = 31 * i + (int)(j ^ j >>> 32);
      i = 31 * i + this.spr_u2013_;
      i = 31 * i + this.spr_u2023_;
      i = 31 * i + this.spr_u2019_;
      i = 31 * i + this.spr_u2030_;
      i = 31 * i + this.spr_u2020_;
      i = 31 * i + (this.spr_u232C_ == null ? 0 : this.spr_u232C_.spr_u2589_/* $VF was: spr▉ */().hashCode());
      i = 31 * i + this.spr_u203C_;
      j = Double.doubleToLongBits(this.spr_u2018_);
      i = 31 * i + (int)(j ^ j >>> 32);
      j = Double.doubleToLongBits(this.spr_u201D_);
      i = 31 * i + (int)(j ^ j >>> 32);
      j = Double.doubleToLongBits(this.spr_u2042_);
      i = 31 * i + (int)(j ^ j >>> 32);
      j = Double.doubleToLongBits(this.spr_u203B_);
      i = 31 * i + (int)(j ^ j >>> 32);
      i = 31 * i + this.spr_u00A7_;
      i = 31 * i + (this.spr_uFE34_ ? 1231 : 1237);
      i = 31 * i + this.spr_u222E_;
      i = 31 * i + this.spr_u2022_;
      return 31 * i + (this.spr_u2122_ ? 1231 : 1237);
   }

   @Override
   public String toString() {
      DecimalFormat decimalformat = new DecimalFormat(sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000p\u0000n"));
      StringBuilder stringbuilder = new StringBuilder(
         new StringBuilder()
            .insert(0, sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("pBDEB_VYF{BYBFF_FYP\u0003m\u0016"))
            .append(this.spr_uFE3C_)
            .append(sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("~Ac"))
            .append(this.spr_u222E_)
            .toString()
      );
      StringBuilder stringbuilder1;
      if (this.spr_u00A7_ == 0) {
         stringbuilder1 = stringbuilder;
         stringbuilder.append(sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bSDORwRSN\u001exjfsgf\u000bG\u0016") + this.spr_u2023_);
      } else {
         stringbuilder1 = stringbuilder;
         stringbuilder.append(
            new StringBuilder()
               .insert(0, sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("~@1\\'d'@;\r\u000eb\u0011t\u000bs\n\u0010:\u0001c"))
               .append(this.spr_u2019_)
               .append(sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003O\u0011\u0016"))
               .append(this.spr_u2030_)
               .append(sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010:\u0003c"))
               .append(this.spr_u2020_)
               .toString()
         );
      }

      stringbuilder1.append(
         new StringBuilder()
            .insert(0, sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ba\u0016"))
            .append(this.spr_u2021_)
            .append(sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("~R?C7C\nI.Uc"))
            .append(this.spr_u2031_)
            .append(sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003IF_B\u0016"))
            .append(decimalformat.format(this.spr_u00A9_))
            .append(sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("~^1B3r1E0Tc"))
            .append(decimalformat.format(this.spr_u2042_))
            .append(sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003@FRmDQFaDVEG\u0016"))
            .append(decimalformat.format(this.spr_u2018_))
            .append(sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("~@,Y3Uc"))
            .append(this.spr_uFE34_)
            .append(sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003XSJQXF\u0016"))
            .append(this.spr_u2122_)
            .append(sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("~[;I\u0019U0q2Wc"))
            .append(this.spr_u203C_)
            .append(sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bKJPCbGD\u0016"))
            .append(this.spr_u232C_)
            .append(")")
            .toString()
      );
      return stringbuilder.toString();
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object == null) {
         return false;
      }

      if (!(object instanceof sprcya)) {
         return false;
      }

      sprcya sprcya = (sprcya)object;
      if (this.spr_u2021_ != sprcya.spr_u2021_) {
         return false;
      }

      if (this.spr_uFE3C_ != sprcya.spr_uFE3C_) {
         return false;
      }

      if (this.spr_u2031_ != sprcya.spr_u2031_) {
         return false;
      }

      if (Double.doubleToLongBits(this.spr_u00A9_) != Double.doubleToLongBits(sprcya.spr_u00A9_)) {
         return false;
      }

      if (Double.doubleToLongBits(this.spr_u2026_) != Double.doubleToLongBits(sprcya.spr_u2026_)) {
         return false;
      }

      if (this.spr_u2013_ != sprcya.spr_u2013_) {
         return false;
      }

      if (this.spr_u2023_ != sprcya.spr_u2023_) {
         return false;
      }

      if (this.spr_u2019_ != sprcya.spr_u2019_) {
         return false;
      }

      if (this.spr_u2030_ != sprcya.spr_u2030_) {
         return false;
      }

      if (this.spr_u2020_ != sprcya.spr_u2020_) {
         return false;
      }

      if (this.spr_u232C_ == null) {
         if (sprcya.spr_u232C_ != null) {
            return false;
         }
      } else if (!this.spr_u232C_.spr_u2589_/* $VF was: spr▉ */().equals(sprcya.spr_u232C_.spr_u2589_/* $VF was: spr▉ */())) {
         return false;
      }

      if (this.spr_u203C_ != sprcya.spr_u203C_) {
         return false;
      } else if (Double.doubleToLongBits(this.spr_u2018_) != Double.doubleToLongBits(sprcya.spr_u2018_)) {
         return false;
      } else if (Double.doubleToLongBits(this.spr_u201D_) != Double.doubleToLongBits(sprcya.spr_u201D_)) {
         return false;
      } else if (Double.doubleToLongBits(this.spr_u2042_) != Double.doubleToLongBits(sprcya.spr_u2042_)) {
         return false;
      } else if (Double.doubleToLongBits(this.spr_u203B_) != Double.doubleToLongBits(sprcya.spr_u203B_)) {
         return false;
      } else if (this.spr_u00A7_ != sprcya.spr_u00A7_) {
         return false;
      } else if (this.spr_uFE34_ != sprcya.spr_uFE34_) {
         return false;
      } else if (this.spr_u222E_ != sprcya.spr_u222E_) {
         return false;
      } else {
         return this.spr_u2022_ != sprcya.spr_u2022_ ? false : this.spr_u2122_ == sprcya.spr_u2122_;
      }
   }

   public sprnbb spr_u2594__u2046_/* $VF was: spr▔⁆ */() {
      return new sprnbb(this.spr_uFE3C_, this.spr_u222E_, this.spr_u2023_, this.spr_u2021_, this.spr_u00A9_, this.spr_u2042_, this.spr_u232C_);
   }

   public void spr_u215C__u2020_/* $VF was: spr⅜† */(OutputStream outputstream) throws IOException {
      DataOutputStream dataoutputstream = new DataOutputStream(outputstream);
      dataoutputstream.writeInt(this.spr_uFE3C_);
      dataoutputstream.writeInt(this.spr_u222E_);
      dataoutputstream.writeInt(this.spr_u2023_);
      dataoutputstream.writeInt(this.spr_u2019_);
      dataoutputstream.writeInt(this.spr_u2030_);
      dataoutputstream.writeInt(this.spr_u2020_);
      dataoutputstream.writeInt(this.spr_u2021_);
      dataoutputstream.writeInt(this.spr_u2031_);
      dataoutputstream.writeDouble(this.spr_u00A9_);
      dataoutputstream.writeDouble(this.spr_u2042_);
      dataoutputstream.writeDouble(this.spr_u2018_);
      dataoutputstream.writeInt(this.spr_u2022_);
      dataoutputstream.writeBoolean(this.spr_uFE34_);
      dataoutputstream.writeBoolean(this.spr_u2122_);
      dataoutputstream.writeInt(this.spr_u2013_);
      dataoutputstream.write(this.spr_u203C_);
      dataoutputstream.writeUTF(this.spr_u232C_.spr_u2589_/* $VF was: spr▉ */());
      dataoutputstream.write(this.spr_u00A7_);
   }

   static {
      boolean flag = false;
   }

   public sprcya(InputStream inputstream) throws IOException {
      super(new SecureRandom(), 0);
      this.spr_u2013_ = 6;
      DataInputStream datainputstream;
      this.spr_uFE3C_ = (datainputstream = new DataInputStream(inputstream)).readInt();
      this.spr_u222E_ = datainputstream.readInt();
      this.spr_u2023_ = datainputstream.readInt();
      this.spr_u2019_ = datainputstream.readInt();
      this.spr_u2030_ = datainputstream.readInt();
      this.spr_u2020_ = datainputstream.readInt();
      this.spr_u2021_ = datainputstream.readInt();
      this.spr_u2031_ = datainputstream.readInt();
      this.spr_u00A9_ = datainputstream.readDouble();
      this.spr_u2042_ = datainputstream.readDouble();
      this.spr_u2018_ = datainputstream.readDouble();
      this.spr_u2022_ = datainputstream.readInt();
      this.spr_uFE34_ = datainputstream.readBoolean();
      this.spr_u2122_ = datainputstream.readBoolean();
      this.spr_u2013_ = datainputstream.readInt();
      this.spr_u203C_ = datainputstream.read();
      String s = datainputstream.readUTF();
      sprcya sprcya;
      if ("SHA-512".equals(s)) {
         sprcya = this;
         this.spr_u232C_ = new sprvhd();
      } else {
         if ("SHA-256".equals(s)) {
            this.spr_u232C_ = new sprtfd();
         }

         sprcya = this;
      }

      sprcya.spr_u00A7_ = datainputstream.read();
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   public sprcya(int i, int j, int k, int l, int i1, int j1, int k1, double d0, double d1, double d2, boolean l1, boolean i2, int j2, sprlc sprlc) {
      super(new SecureRandom(), i);
      this.spr_u2013_ = 6;
      this.spr_uFE3C_ = i;
      this.spr_u222E_ = j;
      this.spr_u2019_ = k;
      this.spr_u2030_ = l;
      this.spr_u2020_ = i1;
      this.spr_u2021_ = j1;
      this.spr_u2031_ = k1;
      this.spr_u00A9_ = d0;
      this.spr_u2042_ = d1;
      this.spr_u2018_ = d2;
      this.spr_uFE34_ = (boolean)l1;
      this.spr_u2122_ = (boolean)i2;
      this.spr_u203C_ = j2;
      this.spr_u232C_ = sprlc;
      this.spr_u00A7_ = 1;
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   public sprcya spr_u2122__u2042_/* $VF was: spr™⁂ */() {
      return this.spr_u00A7_ == 0
         ? new sprcya(this.spr_uFE3C_, this.spr_u222E_, this.spr_u2023_, this.spr_u2021_, this.spr_u2031_, this.spr_u00A9_, this.spr_u2042_, this.spr_u2018_, this.spr_uFE34_, this.spr_u2122_, this.spr_u203C_, this.spr_u232C_)
         : new sprcya(
            this.spr_uFE3C_,
            this.spr_u222E_,
            this.spr_u2019_,
            this.spr_u2030_,
            this.spr_u2020_,
            this.spr_u2021_,
            this.spr_u2031_,
            this.spr_u00A9_,
            this.spr_u2042_,
            this.spr_u2018_,
            this.spr_uFE34_,
            this.spr_u2122_,
            this.spr_u203C_,
            this.spr_u232C_
         );
   }

   
       private /* synthetic */ void spr_u2523__u2013_() {
           sprcya sprcya2 = this;
           this.spr_u2026_ = sprcya2.spr_u00A9_ * this.spr_u00A9_;
           sprcya2.spr_u203B_ = sprcya2.spr_u2042_ * this.spr_u2042_;
           sprcya2.spr_u201D_ = sprcya2.spr_u2018_ * this.spr_u2018_;
       }

   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.sprcya recoveredValue0 = ((com.spire.presentation.packages.sprcya)(this)).spr_u2122__u2042_();
      return (java.lang.Object)(recoveredValue0);
   }

}
